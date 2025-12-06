import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { Appointment } from '../shared/models/appointment.model';

export interface AppointmentRequest {
  patientId: number;
  doctorId: number;
  examPackageId: number;
  appointmentDate: string;
  appointmentTime: string;
  paymentMethod: 'CASH' | 'BANK_TRANSFER' | 'ONLINE';
  note?: string;
}

@Injectable({ providedIn: 'root' })
export class AppointmentService {

  constructor(private http: HttpClient) {}

  create(req: AppointmentRequest): Observable<Appointment> {
    return this.http.post<Appointment>(`${environment.apiUrl}/appointments`, req);
  }

  getHistoryByPatient(patientId: number): Observable<Appointment[]> {
    return this.http.get<Appointment[]>(`${environment.apiUrl}/appointments/history/${patientId}`);
  }

  getScheduleForDoctorToday(doctorId: number): Observable<Appointment[]> {
    return this.http.get<Appointment[]>(`${environment.apiUrl}/appointments/schedule/doctor/${doctorId}`);
  }

    updateStatus(id: number, status: string) {
        return this.http.put<Appointment>(`${environment.apiUrl}/appointments/${id}/status?status=${status}`, {});
    }
}
