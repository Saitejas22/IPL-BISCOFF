import { ComponentFixture, TestBed } from '@angular/core/testing';
import { CricketerArrayComponent } from './cricketerarray.component';
import { CommonModule } from '@angular/common';

describe('CricketerArrayComponent', () => {

  let component: CricketerArrayComponent;
  let fixture: ComponentFixture<CricketerArrayComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [CricketerArrayComponent],
      imports: [CommonModule]
    }).compileComponents();

    fixture = TestBed.createComponent(CricketerArrayComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should load three cricketers into the cricketers array', () => {
    expect(component.cricketers.length).toBe(3);
    expect(component.cricketers[0].cricketerName).toBe('Virat Kohli');
    expect(component.cricketers[1].cricketerName).toBe('Rohit Sharma');
    expect(component.cricketers[2].cricketerName).toBe('Jasprit Bumrah');
  });

  it('should hide and show cricketer list when toggle button is clicked', () => {
    const button: HTMLButtonElement =
      fixture.nativeElement.querySelector('button');

    expect(component.showCricketers).toBeTrue();

    button.click();
    fixture.detectChanges();

    expect(component.showCricketers).toBeFalse();
    expect(fixture.nativeElement.textContent)
      .toContain('Cricketer list is hidden.');

    button.click();
    fixture.detectChanges();

    expect(component.showCricketers).toBeTrue();
    expect(fixture.nativeElement.textContent)
      .toContain('VIRAT KOHLI');
  });

});