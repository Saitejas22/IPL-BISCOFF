import { ComponentFixture, TestBed } from '@angular/core/testing';
import { CricketerArrayComponent } from '../app/ipl/components/cricketerarray/cricketerarray.component';

describe('CricketerArrayComponent', () => {

  let component: CricketerArrayComponent;
  let fixture: ComponentFixture<CricketerArrayComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [CricketerArrayComponent]
    }).compileComponents();

    fixture = TestBed.createComponent(CricketerArrayComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create the CricketerArrayComponent', () => {
    expect(component).toBeTruthy();
  });

  it('should toggle showCricketers value when toggleCricketers is called', () => {
    expect(component.showCricketers).toBeTrue();

    component.toggleCricketers();

    expect(component.showCricketers).toBeFalse();

    component.toggleCricketers();

    expect(component.showCricketers).toBeTrue();
  });

});
