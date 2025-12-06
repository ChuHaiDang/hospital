import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { User } from '../shared/models/user.model';
import { RoleName } from '../shared/models/role-name';

export interface AccountRequest {
  id?: number;
  fullName: string;
  email: string;
  password?: string;
  phone?: string;
  address?: string;
  role: RoleName;
}

@Injectable({ providedIn: 'root' })
export class AccountService {

  constructor(private http: HttpClient) {}

  getAll(): Observable<User[]> {
    return this.http.get<User[]>(`${environment.apiUrl}/admin/accounts`);
  }

  create(req: AccountRequest): Observable<User> {
    return this.http.post<User>(`${environment.apiUrl}/admin/accounts`, req);
  }

  update(id: number, req: AccountRequest): Observable<User> {
    return this.http.put<User>(`${environment.apiUrl}/admin/accounts/${id}`, req);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${environment.apiUrl}/admin/accounts/${id}`);
  }
}
