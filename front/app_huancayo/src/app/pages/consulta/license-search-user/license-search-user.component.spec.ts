import { ComponentFixture, TestBed } from '@angular/core/testing';

import { LicenseSearchListComponent } from './license-search-user.component';

describe('LicenseSearchListComponent', () => {
  let component: LicenseSearchListComponent;
  let fixture: ComponentFixture<LicenseSearchListComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [LicenseSearchListComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(LicenseSearchListComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
