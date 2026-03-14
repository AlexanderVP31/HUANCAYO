import { ComponentFixture, TestBed } from '@angular/core/testing';

import { LicenseAdminComponent } from './license-admin.component';

describe('LicenseAdminComponent', () => {
  let component: LicenseAdminComponent;
  let fixture: ComponentFixture<LicenseAdminComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [LicenseAdminComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(LicenseAdminComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
