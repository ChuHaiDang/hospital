import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { HttpClientModule, HTTP_INTERCEPTORS } from '@angular/common/http';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { LoginComponent } from './auth/login/login.component';
import { HomeComponent } from './home/home.component';

import { AdminDashboardComponent } from './admin/admin-dashboard/admin-dashboard.component';
import { AdminAccountsComponent } from './admin/admin-accounts/admin-accounts.component';
import { AdminDepartmentsComponent } from './admin/admin-departments/admin-departments.component';
import { AdminDoctorsComponent } from './admin/admin-doctors/admin-doctors.component';
import { AdminExamPackagesComponent } from './admin/admin-exam-packages/admin-exam-packages.component';

import { CustomerHomeComponent } from './customer/customer-home/customer-home.component';
import { CustomerDepartmentDetailComponent } from './customer/customer-department-detail/customer-department-detail.component';
import { CustomerAppointmentBookComponent } from './customer/customer-appointment-book/customer-appointment-book.component';
import { CustomerAppointmentHistoryComponent } from './customer/customer-appointment-history/customer-appointment-history.component';
import { CustomerMedicalRecordsComponent } from './customer/customer-medical-records/customer-medical-records.component';

import { DoctorScheduleComponent } from './doctor/doctor-schedule/doctor-schedule.component';
import { AuthInterceptor } from './services/auth.interceptor';
import {AnalysAdminComponent} from "./admin/admin-analys/analys-admin.component";


@NgModule({
  declarations: [
    AppComponent,
    LoginComponent,
    HomeComponent,
    AdminDashboardComponent,
    AdminAccountsComponent,
    AdminDepartmentsComponent,
    AdminDoctorsComponent,
    AdminExamPackagesComponent,
    CustomerHomeComponent,
    CustomerDepartmentDetailComponent,
    CustomerAppointmentBookComponent,
    CustomerAppointmentHistoryComponent,
    CustomerMedicalRecordsComponent,
    DoctorScheduleComponent,
      AnalysAdminComponent
  ],
  imports: [
    BrowserModule,
    HttpClientModule,
    FormsModule,
    ReactiveFormsModule,
    AppRoutingModule
  ],
  providers: [
    { provide: HTTP_INTERCEPTORS, useClass: AuthInterceptor, multi: true }
  ],
  bootstrap: [AppComponent]
})
export class AppModule { }
