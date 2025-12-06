import { RoleName } from './role-name';

export interface User {
  id: number;
  fullName: string;
  email: string;
  phone?: string;
  address?: string;
  role: RoleName;
  token?: string;
}
