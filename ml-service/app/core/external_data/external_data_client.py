import os
import requests
import pandas as pd

EXTERNAL_DATA_SERVICE_URL = os.getenv(
    "EXTERNAL_DATA_SERVICE_URL",
    "http://localhost:8082"
)

TIMEOUT = 30

def fetch_economic_indicators(
    provider,
    indicator_code,
    country_code,
    start_date,
    end_date
):
    url = (
        f"{EXTERNAL_DATA_SERVICE_URL}"
        "/api/external-data/indicators/stored"
    )

    params = {
        "provider": provider,
        "indicatorCode": indicator_code,
        "countryCode": country_code,
        "startDate": start_date,
        "endDate": end_date
    }

    response = requests.get(
        url,
        params=params,
        timeout=TIMEOUT
    )

    print("REQUEST URL:", response.url)

    response.raise_for_status()

    observations = response.json()

    if not observations:
        raise ValueError(
            f"No observations found for {indicator_code}"
        )

    df = pd.DataFrame(observations)

    df["observationDate"] = pd.to_datetime(
        df["observationDate"]
    )

    print("RECORD COUNT:", len(df))
    print("EARLIEST DATE:", df["observationDate"].min())
    print("LATEST DATE:", df["observationDate"].max())

    df["value"] = pd.to_numeric(
        df["value"],
        errors="raise"
    )

    df = df.rename(columns={
        "observationDate": "date",
        "value": indicator_code
    })

    return df[["date", indicator_code]].sort_values("date")

def fetch_scenario_preset(scenario_code):
    """Retrieve a scenario preset and its adjustments."""

    url = (
        f"{EXTERNAL_DATA_SERVICE_URL}"
        f"/api/scenarios/{scenario_code.upper()}"
    )

    response = requests.get(
        url,
        timeout=TIMEOUT
    )

    response.raise_for_status()

    return response.json()
