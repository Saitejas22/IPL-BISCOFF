import { ComponentFixture, TestBed } from '@angular/core/testing';
import { CricketerDetailsComponent } from './cricketerdetails.component';
import { ActivatedRoute } from '@angular/router';
import { CommonModule } from '@angular/common';

describe('CricketerDetailsComponent', () => {

  let component: CricketerDetailsComponent;
  let fixture: ComponentFixture<CricketerDetailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [CricketerDetailsComponent],
      imports: [CommonModule],
      providers: [
        {
          provide: ActivatedRoute,
          useValue: {
            snapshot: {
              paramMap: {
                get: (key: string) => key === 'id' ? '1' : null
              },
              queryParamMap: {
                get: (key: string) => key === 'role' ? 'Batsman' : null
              }
            }
          }
        }
      ]
    }).compileComponents();

    fixture = TestBed.createComponent(CricketerDetailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should read route parameter and query parameter', () => {
    expect(component.cricketerId).toBe('1');
    expect(component.role).toBe('Batsman');
  });

  it('should find and display cricketer based on route parameter', () => {
    expect(component.cricketer).toBeTruthy();
    expect(component.cricketer?.cricketerName).toBe('Virat Kohli');

    expect(fixture.nativeElement.textContent)
      .toContain('VIRAT KOHLI');

    expect(fixture.nativeElement.textContent)
      .toContain('Batsman');
  });

});