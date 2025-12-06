export interface MedicalRecord {
  id: number;
  patientId?: number;
  patientName?: string;
  visitDate: string;
  diagnosis?: string;
  treatment?: string;
  doctorNote?: string;
  prescription?: string;
}
