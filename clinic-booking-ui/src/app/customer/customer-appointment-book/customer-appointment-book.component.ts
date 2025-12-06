import { Component, OnInit } from '@angular/core';
import { Department } from '../../shared/models/department.model';
import { DepartmentService } from '../../services/department.service';
import { Doctor } from '../../shared/models/doctor.model';
import { ExamPackage } from '../../shared/models/exam-package.model';
import { AppointmentService, AppointmentRequest } from '../../services/appointment.service';
import { AuthService } from '../../services/auth.service';
import { ActivatedRoute } from '@angular/router';

@Component({
  selector: 'app-customer-appointment-book',
  templateUrl: './customer-appointment-book.component.html'
})
export class CustomerAppointmentBookComponent implements OnInit {

  departments: Department[] = [];
  doctors: Doctor[] = [];
  packages: ExamPackage[] = [];

  selectedDepartmentId?: number;
  selectedDoctorId?: number;
  selectedPackageId?: number;

  date: string = '';
  time: string = '';
  paymentMethod: 'CASH' | 'BANK_TRANSFER' | 'ONLINE' = 'CASH';
  note: string = '';

  loading = false;
  message: string | null = null;
  error: string | null = null;

  constructor(
    private deptService: DepartmentService,
    private appointmentService: AppointmentService,
    private authService: AuthService,
    private route: ActivatedRoute
  ) {}

  ngOnInit(): void {
    this.deptService.getAllPublic().subscribe(d => this.departments = d);

    const q = this.route.snapshot.queryParamMap;
    const deptId = q.get('departmentId');
    const doctorId = q.get('doctorId');
    const examPackageId = q.get('examPackageId');

    if (deptId) {
      this.selectedDepartmentId = Number(deptId);
      this.onDepartmentChange();
    }
    if (doctorId) {
      this.selectedDoctorId = Number(doctorId);
    }
    if (examPackageId) {
      this.selectedPackageId = Number(examPackageId);
    }
  }

  onDepartmentChange(): void {
    if (!this.selectedDepartmentId) return;
    this.deptService.getDoctorsByDepartment(this.selectedDepartmentId).subscribe(d => this.doctors = d);
    this.deptService.getExamPackagesByDepartment(this.selectedDepartmentId).subscribe(p => this.packages = p);
  }

  submit(): void {
    this.error = null;
    this.message = null;

    const patientId = this.authService.currentUserId;
    if (!patientId) {
      this.error = 'Vui lòng đăng nhập khách hàng';
      return;
    }
    if (!this.selectedDepartmentId || !this.selectedDoctorId || !this.selectedPackageId || !this.date || !this.time) {
      this.error = 'Vui lòng chọn đầy đủ thông tin';
      return;
    }

    const req: AppointmentRequest = {
      patientId,
      doctorId: this.selectedDoctorId,
      examPackageId: this.selectedPackageId,
      appointmentDate: this.date,
      appointmentTime: this.time + ':00',
      paymentMethod: this.paymentMethod,
      note: this.note
    };

    this.loading = true;
    this.appointmentService.create(req).subscribe({
      next: () => {
        this.loading = false;
        this.message = 'Đặt lịch khám thành công';
      },
      error: err => {
        this.loading = false;
        this.error = err?.error?.error || 'Đặt lịch thất bại';
      }
    });
  }
}
