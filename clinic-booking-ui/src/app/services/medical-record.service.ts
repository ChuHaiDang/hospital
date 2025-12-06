import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { MedicalRecord } from '../shared/models/medical-record.model';

@Injectable({ providedIn: 'root' })
export class MedicalRecordService {

  constructor(private http: HttpClient) {}

  getByPatient(patientId: number): Observable<MedicalRecord[]> {
    return this.http.get<MedicalRecord[]>(`${environment.apiUrl}/medical-records/patient/${patientId}`);
  }
}
