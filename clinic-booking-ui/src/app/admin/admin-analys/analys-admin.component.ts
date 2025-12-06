import {
    AfterViewInit,
    Component,
    ElementRef,
    OnInit,
    ViewChild
} from '@angular/core';
import {
    Chart,
    ChartConfiguration,
    ChartType,
    registerables
} from 'chart.js';
import {
    DashboardService,
    DashboardSummary,
    RevenueChartItem
} from '../../services/dashboard.service';

Chart.register(...registerables);

@Component({
    selector: 'app-analys-admin',
    templateUrl: './analys-admin.component.html',
    styleUrls: ['./analys-admin.component.scss']
})
export class AnalysAdminComponent implements OnInit, AfterViewInit {

    summary?: DashboardSummary;
    loadingSummary = false;
    loadingChart = false;

    @ViewChild('revenueChartCanvas') revenueChartCanvas!: ElementRef<HTMLCanvasElement>;
    @ViewChild('statusChartCanvas') statusChartCanvas!: ElementRef<HTMLCanvasElement>;

    private revenueChart?: Chart<'line', number[], string>;
    private statusChart?: Chart<'doughnut', number[], string>;

    private revenueData: RevenueChartItem[] = [];

    months = [1,2,3,4,5,6,7,8,9,10,11,12];
    years: number[] = [];
    selectedMonth = new Date().getMonth() + 1;
    selectedYear = new Date().getFullYear();

    constructor(private dashboardService: DashboardService) {
        const currentYear = new Date().getFullYear();
        for (let i = 0; i < 5; i++) {
            this.years.push(currentYear - i);
        }
    }

    ngOnInit(): void {
        this.loadSummary();
        this.loadRevenueChart();
    }

    ngAfterViewInit(): void {
        if (this.revenueData.length > 0) {
            this.buildRevenueChart(this.revenueData);
        }
        if (this.summary) {
            this.buildStatusChart();
        }
    }

    reloadChart() {
        this.loadRevenueChart();
    }

    loadSummary(): void {
        this.loadingSummary = true;
        this.dashboardService.getSummary().subscribe({
            next: (res) => {
                this.summary = res;
                this.loadingSummary = false;
                this.buildStatusChart();
            },
            error: () => {
                this.loadingSummary = false;
            }
        });
    }

    loadRevenueChart(): void {
        this.loadingChart = true;

        this.dashboardService.getRevenueChartByMonth(this.selectedMonth, this.selectedYear)
            .subscribe({
                next: (res) => {
                    this.revenueData = res;
                    this.loadingChart = false;
                    this.buildRevenueChart(res);
                },
                error: () => {
                    this.loadingChart = false;
                }
            });
    }

    private buildRevenueChart(items: RevenueChartItem[]): void {
        if (!this.revenueChartCanvas) return;

        const labels = items.map(i => i.date);
        const data = items.map(i => i.revenue);

        if (this.revenueChart) this.revenueChart.destroy();

        const ctx = this.revenueChartCanvas.nativeElement.getContext('2d');
        if (!ctx) return;

        this.revenueChart = new Chart<'line', number[], string>(ctx, {
            type: 'line',
            data: {
                labels,
                datasets: [
                    {
                        label: `Doanh thu tháng ${this.selectedMonth}/${this.selectedYear}`,
                        data,
                        fill: true,
                        tension: 0.3,
                        borderWidth: 2,
                        pointRadius: 3,
                        backgroundColor: 'rgba(54,162,235,0.2)',
                        borderColor: '#0d6efd'
                    }
                ]
            },
            options: {
                responsive: true,
                plugins: { legend: { display: true } },
                scales: {
                    x: { ticks: { maxRotation: 45 } },
                    y: { beginAtZero: true }
                }
            } as ChartConfiguration<'line'>['options']
        });
    }

    private buildStatusChart(): void {
        if (!this.statusChartCanvas || !this.summary) return;

        const completed = this.summary.totalAppointments - this.summary.canceledAppointments;
        const canceled = this.summary.canceledAppointments;

        if (this.statusChart) this.statusChart.destroy();

        const ctx = this.statusChartCanvas.nativeElement.getContext('2d');
        if (!ctx) return;

        this.statusChart = new Chart<'doughnut', number[], string>(ctx, {
            type: 'doughnut',
            data: {
                labels: ['Hoàn thành', 'Đã hủy'],
                datasets: [
                    {
                        data: [completed, canceled],
                        backgroundColor: ['#198754', '#dc3545']
                    }
                ]
            },
            options: {
                responsive: true,
                plugins: { legend: { position: 'bottom' } }
            } as ChartConfiguration<'doughnut'>['options']
        });
    }

    formatCurrency(value?: number): string {
        if (value == null) return '0 ₫';
        return value.toLocaleString('vi-VN') + ' ₫';
    }

    formatPercent(value?: number): string {
        if (value == null) return '0%';
        return value.toFixed(2) + '%';
    }
}
