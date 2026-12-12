import { KpiActiveStatus } from '../../models/kpi.models';

export type KpiCategory = string;

export type Department = string;


export interface UserDto {
  id: string;
  userName: string;
  email: string;
  role: string | null;
  status: KpiActiveStatus | null;
  department: Department | null;
}
