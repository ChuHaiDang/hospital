import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { Doctor } from '../shared/models/doctor.model';

@Injectable({ providedIn: 'root' })
export class DoctorService {

    constructor(private http: HttpClient) {}

    getAll(): Observable<Doctor[]> {
        return this.http.get<Doctor[]>(`${environment.apiUrl}/admin/doctors`);
    }

    getById(id: number): Observable<Doctor> {
        return this.http.get<Doctor>(`${environment.apiUrl}/admin/doctors/${id}`);
    }

    create(doc: Doctor): Observable<Doctor> {
        return this.http.post<Doctor>(`${environment.apiUrl}/admin/doctors`, doc);
    }

    update(id: number, doc: Doctor): Observable<Doctor> {
        return this.http.put<Doctor>(`${environment.apiUrl}/admin/doctors/${id}`, doc);
    }

    delete(id: number): Observable<void> {
        return this.http.delete<void>(`${environment.apiUrl}/admin/doctors/${id}`);
    }
}
