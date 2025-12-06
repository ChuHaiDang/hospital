import { Component, OnInit } from '@angular/core';
import { Appointment } from '../../shared/models/appointment.model';
import { AppointmentService } from '../../services/appointment.service';
import { AuthService } from '../../services/auth.service';

@Component({
    selector: 'app-doctor-schedule',
    templateUrl: './doctor-schedule.component.html'
})
export class DoctorScheduleComponent implements OnInit {

    appointments: Appointment[] = [];
    loading = false;

    constructor(
        private appointmentService: AppointmentService,
        private authService: AuthService
    ) {}

    ngOnInit(): void {
        const doctorId = this.authService.currentUserId;
        if (!doctorId) return;

        this.loading = true;
        this.appointmentService.getScheduleForDoctorToday(doctorId).subscribe({
            next: res => {
                this.appointments = res;
                this.loading = false;
            },
            error: () => {
                this.loading = false;
            }
        });
    }

    // ⭐ Convert trạng thái sang tiếng Việt
    getStatusLabel(status: string): string {
        switch (status) {
            case 'PENDING':
                return 'Chờ xác nhận';
            case 'CONFIRMED':
                return 'Đã xác nhận';
            case 'CANCELLED':
                return 'Đã hủy';
            default:
                return status;
        }
    }

    // ⭐ Badge màu theo trạng thái
    getStatusClass(status: string): string {
        switch (status) {
            case 'PENDING':
                return 'bg-warning text-dark';
            case 'CONFIRMED':
                return 'bg-success';
            case 'CANCELLED':
                return 'bg-danger';
            default:
                return 'bg-secondary';
        }
    }

    // ⭐ Hàm thay đổi trạng thái
    changeStatus(id: number, status: string) {
        this.appointmentService.updateStatus(id, status).subscribe({
            next: updated => {
                const index = this.appointments.findIndex(a => a.id === id);
                if (index !== -1) {
                    this.appointments[index].status = updated.status;
                }

                // Thông báo nhỏ
                alert("Cập nhật trạng thái thành công!");
            },
            error: () => alert("Có lỗi xảy ra, vui lòng thử lại!")
        });
    }
}
