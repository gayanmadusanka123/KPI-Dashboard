
import pandas as pd

from app.core.external_data.external_data_client import (
    fetch_economic_indicators,
    fetch_scenario_preset
)

from app.core.external_data.scenario_engine import (
    apply_scenario_adjustments
)


START_DATE = "1990-01-01"
END_DATE = "2025-12-31"

indicator_codes = [
    "NY.GDP.MKTP.KD.ZG",
    "FP.CPI.TOTL.ZG",
    "SL.UEM.TOTL.ZS"
]

dataframes = []

for code in indicator_codes:

    df = fetch_economic_indicators(
        provider="WORLD_BANK",
        indicator_code=code,
        country_code="LKA",
        start_date=START_DATE,
        end_date=END_DATE
    )

    dataframes.append(df)


historical_data = dataframes[0]

for df in dataframes[1:]:
    historical_data = historical_data.merge(
        df,
        on="date",
        how="outer"
    )

historical_data = historical_data.sort_values("date")

print("\n===== HISTORICAL DATA SUMMARY =====")
print("Total observations:", len(historical_data))
print("Date range:")
print(historical_data["date"].min(), "to", historical_data["date"].max())

print("\nMissing values:")
print(historical_data.isnull().sum())

print("\nLatest observations:")
print(historical_data.tail())

scenarios = ["FAVOURABLE", "STABLE", "ADVERSE"]

for scenario_code in scenarios:

    scenario = fetch_scenario_preset(scenario_code)

    results = apply_scenario_adjustments(
        historical_data,
        scenario
    )

    print(f"\n===== {scenario_code} =====")

    print(results.to_string(index=False))
