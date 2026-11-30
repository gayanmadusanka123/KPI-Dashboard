import { Injectable } from "@angular/core";
import { HttpClient } from "@angular/common/http";
import { Observable } from "rxjs";

import { API_URL } from "../../../../core/http/api-url";
import { ForecastResponseDto } from "../dto/forecast-response.dto";

@Injectable({
    providedIn: 'root'
})
export class ForecastApiService{

    private readonly endpoint = `${API_URL}/api/forecasts`;

    constructor(private readonly http: HttpClient){ }

    getByKpiId(kpiId: string): Observable<ForecastResponseDto[]>{
        return this.http.get<ForecastResponseDto[]>(
            `${this.endpoint}/${kpiId}`
        );
    }
}