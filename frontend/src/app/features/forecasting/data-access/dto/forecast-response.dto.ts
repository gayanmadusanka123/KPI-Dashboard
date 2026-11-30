export interface ForecastResponseDto{
    kpiId: string;
    forecastDate: string;
    forecastValue: number;
    lowerBound: number | null;
    upperBound: number | null;
    modelName: string;
    generatedAt: string | null;
}