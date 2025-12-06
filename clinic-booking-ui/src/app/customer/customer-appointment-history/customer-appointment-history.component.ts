import { Component, OnInit } from '@angular/core';
import { Appointment } from '../../shared/models/appointment.model';
import { AppointmentService } from '../../services/appointment.service';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-customer-appointment-history',
  templateUrl: './customer-appointment-history.component.html'
})
export class CustomerAppointmentHistoryComponent implements OnInit {

  appointments: Appointment[] = [];
  loading = false;

  constructor(
    private appointmentService: AppointmentService,
    private authService: AuthService
  ) {}

  ngOnInit(): void {
    const patientId = this.authService.currentUserId;
    if (!patientId) return;

    this.loading = true;
    this.appointmentService.getHistoryByPatient(patientId).subscribe({
      next: res => { this.appointments = res; this.loading = false; },
      error: () => { this.loading = false; }
    });
  }
}
