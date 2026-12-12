import { KpiActiveStatus, KpiStatus } from './kpi.models';

export type KpiSortDirection = 'asc' | 'desc';

export interface KpiFilters {
  search: string;
  category: string | null;
  department: string | null;
  ownerId: string | null;
  status: KpiActiveStatus | null;
  performanceStatus: KpiStatus | null;
  sortBy: string;
  sortDirection: KpiSortDirection;
  page: number;
  size: number;
}

export const DEFAULT_KPI_FILTERS: KpiFilters = {
  search: '',
  category: null,
  department: null,
  ownerId: null,
  status: null,
  performanceStatus: null,
  sortBy: 'updatedAt',
  sortDirection: 'desc',
  page: 0,
  size: 20
};
