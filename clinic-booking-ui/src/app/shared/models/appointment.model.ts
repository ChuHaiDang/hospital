export type PaymentMethod = 'CASH' | 'BANK_TRANSFER' | 'ONLINE';
export type AppointmentStatus = 'PENDING' | 'CONFIRMED' | 'CANCELLED';

export interface Appointment {
  id: number;
  appointmentDate: string;
  appointmentTime: string;
  paymentMethod: PaymentMethod;
  note?: string;
  status: AppointmentStatus;
  createdAt: string;
  patientId?: number;
  patientName?: string;
  patientPhone?: string;
  doctorId?: number;
  doctorName?: string;
  examPackageId?: number;
  examPackageName?: string;
}
