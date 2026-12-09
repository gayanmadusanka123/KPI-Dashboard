from app.core.external_data.external_data_client import(
    fetch_economic_indicators,
    fetch_scenario_preset
)

START_DATE = "2020-01-01"
END_DATE = "2025-12-31"
COUNTRY = "LKA"


indicators = {
    "GDP Growth": "NY.GDP.MKTP.KD.ZG",
    "Inflation": "FP.CPI.TOTL.ZG",
    "Unemployment": "SL.UEM.TOTL.ZS"
}

for name, code in indicators.items():

    print(f"\nFetching {name}...")

    df = fetch_economic_indicators(
        provider="WORLD_BANK",
        indicator_code=code,
        country_code=COUNTRY,
        start_date=START_DATE,
        end_date=END_DATE
    )

    print(df.to_string(index=False))


print("\nFetching FAVOURABLE scenario...")

scenario = fetch_scenario_preset("FAVOURABLE")

print(scenario)
