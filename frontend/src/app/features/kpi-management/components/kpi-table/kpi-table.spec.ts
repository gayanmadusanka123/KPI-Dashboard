import { ComponentFixture, TestBed } from '@angular/core/testing';
import { of } from 'rxjs';

import { KpiTable } from './kpi-table';
import { KpiLookupApiService } from '../../data-access/api/kpi-lookup-api.service';

describe('KpiTable', () => {
  let component: KpiTable;
  let fixture: ComponentFixture<KpiTable>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [KpiTable],
      providers: [{
        provide: KpiLookupApiService,
        useValue: {
          getCategories: () => of(['FINANCE']),
          getDepartments: () => of(['Sales'])
        }
      }]
    }).compileComponents();

    fixture = TestBed.createComponent(KpiTable);
    component = fixture.componentInstance;
    fixture.detectChanges();
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('loads category and department filter options from the lookup API', () => {
    const categoryOption = fixture.nativeElement.querySelector('option[value="FINANCE"]');
    const departmentOption = fixture.nativeElement.querySelector('option[value="Sales"]');

    expect(categoryOption).toBeTruthy();
    expect(departmentOption).toBeTruthy();
  });
});
