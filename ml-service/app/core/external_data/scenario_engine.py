import pandas as pd

from app.core.external_data.indicator_mapping import(
    SRI_LANKA_INDICATORS
)

def apply_scenario_adjustments(
        historical_data,
        scenario
):
    results = []

    adjustments = scenario.get("adjustments", [])

    for adjustment in adjustments:

        indicator_name = adjustment["indicatorCode"]
        adjustment_type = adjustment["adjustmentType"]
        adjustment_value = adjustment["adjustmentValue"]

        mapping = SRI_LANKA_INDICATORS.get(indicator_name)

        if mapping is None:
            print(
                f"Skipping unsupported indicator: {indicator_name}"
            )
            continue

        indicator_code = mapping["indicator_code"]

        if indicator_code not in historical_data:
            print(
                f"Missing historical data for: {indicator_name}"
            )
            continue

        series = historical_data[indicator_code].dropna()

        if series.empty:
            continue

        baseline_value = float(series.iloc[-1])

        if adjustment_type == "PERCENT_CHANGE":

            adjusted_value = (
                baseline_value * (1 + adjustment_value)
            )

        elif adjustment_type == "ABSOLUTE_DELTA":

            adjusted_value = (
                baseline_value + adjustment_value
            )

        else:
            raise ValueError(
                f"Unsupported adjustment type: {adjustment_type}"
            )

        results.append({
            "indicator": indicator_name,
            "indicatorCode": indicator_code,
            "baselineValue": baseline_value,
            "adjustmentType": adjustment_type,
            "adjustmentValue": adjustment_value,
            "adjustedValue": adjusted_value
        })

    return pd.DataFrame(results)