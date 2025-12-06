import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface DashboardSummary {
    totalRevenue: number;
    totalAppointments: number;
    totalUsers: number;
    canceledAppointments: number;
    cancelRate: number;
}

export interface RevenueChartItem {
    date: string;  // YYYY-MM-DD
    revenue: number;
}

@Injectable({
    providedIn: 'root'
})
export class DashboardService {

    private baseUrl = 'http://localhost:8080/api/admin/dashboard';

    constructor(private http: HttpClient) {}

    /**
     * Lấy tổng quan hệ thống
     */
    getSummary(): Observable<DashboardSummary> {
        return this.http.get<DashboardSummary>(`${this.baseUrl}/summary`);
    }

    /**
     * Lấy doanh thu theo tháng & năm
     * Ví dụ: GET /revenue-chart?month=12&year=2025
     */
    getRevenueChartByMonth(month: number, year: number): Observable<RevenueChartItem[]> {
        const params = new HttpParams()
            .set('month', month)
            .set('year', year);

        return this.http.get<RevenueChartItem[]>(`${this.baseUrl}/revenue-chart`, { params });
    }

    /**
     * API cũ – tùy bạn có dùng nữa hay không
     */
    getRevenueChartLast30Days(): Observable<RevenueChartItem[]> {
        return this.http.get<RevenueChartItem[]>(`${this.baseUrl}/revenue-chart/default`);
    }

    /**
     * Custom theo khoảng thời gian (nếu cần)
     */
    getRevenueChartCustom(start: string, end: string): Observable<RevenueChartItem[]> {
        const params = new HttpParams()
            .set('start', start)
            .set('end', end);

        return this.http.get<RevenueChartItem[]>(`${this.baseUrl}/revenue-chart/custom`, { params });
    }
}
