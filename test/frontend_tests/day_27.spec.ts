import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ReactiveFormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

import { CricketerCreateComponent } from './cricketercreate.component';
import { MatchCreateComponent } from './matchcreate.component';
import { TeamCreateComponent } from './teamcreate.component';
import { TicketBookingComponent } from './ticketbooking.component';
import { VoteComponent } from './vote.component';


describe('IPL Create Components', () => {


  describe('CricketerCreateComponent', () => {

    let component: CricketerCreateComponent;
    let fixture: ComponentFixture<CricketerCreateComponent>;

    beforeEach(async () => {
      await TestBed.configureTestingModule({
        declarations: [CricketerCreateComponent],
        imports: [
          ReactiveFormsModule,
          CommonModule
        ]
      }).compileComponents();

      fixture = TestBed.createComponent(CricketerCreateComponent);
      component = fixture.componentInstance;
      fixture.detectChanges();
    });

    it('should create the CricketerCreateComponent', () => {
      expect(component).toBeTruthy();
    });

    it('should make the cricketer form invalid when required fields are empty', () => {
      expect(component.cricketerForm.invalid).toBeTrue();
    });

    it('should create cricketer successfully when valid data is submitted', () => {

      component.cricketerForm.setValue({
        cricketerId: 1,
        teamId: 101,
        cricketerName: 'Virat Kohli',
        age: 32,
        nationality: 'Indian',
        experience: 12,
        role: 'Batsman',
        totalRuns: 12000,
        totalWickets: 4
      });

      component.onSubmit();

      expect(component.cricketer).toBeTruthy();

      expect(component.successMessage)
        .toBe('Cricketer created successfully!');
    });

  });


  describe('MatchCreateComponent', () => {

    let component: MatchCreateComponent;
    let fixture: ComponentFixture<MatchCreateComponent>;

    beforeEach(async () => {
      await TestBed.configureTestingModule({
        declarations: [MatchCreateComponent],
        imports: [
          ReactiveFormsModule,
          CommonModule
        ]
      }).compileComponents();

      fixture = TestBed.createComponent(MatchCreateComponent);
      component = fixture.componentInstance;
      fixture.detectChanges();
    });

    it('should create the MatchCreateComponent', () => {
      expect(component).toBeTruthy();
    });

    it('should make the match form invalid when required fields are empty', () => {
      expect(component.matchForm.invalid).toBeTrue();
    });

    it('should create match successfully when valid data is submitted', () => {

      component.matchForm.setValue({
        matchId: 1,
        firstTeamId: 101,
        secondTeamId: 102,
        matchDate: '2026-09-09',
        venue: 'Chennai',
        result: 'Team 101 won',
        status: 'Completed',
        winnerTeamId: 101
      });

      component.onSubmit();

      expect(component.match).toBeTruthy();

      expect(component.successMessage)
        .toBe('Match created successfully!');
    });

  });



  describe('TeamCreateComponent', () => {

    let component: TeamCreateComponent;
    let fixture: ComponentFixture<TeamCreateComponent>;

    beforeEach(async () => {
      await TestBed.configureTestingModule({
        declarations: [TeamCreateComponent],
        imports: [
          ReactiveFormsModule,
          CommonModule
        ]
      }).compileComponents();

      fixture = TestBed.createComponent(TeamCreateComponent);
      component = fixture.componentInstance;
      fixture.detectChanges();
    });

    it('should create the TeamCreateComponent', () => {
      expect(component).toBeTruthy();
    });

    it('should validate team name with minimum length of 2 characters', () => {

      const teamName =
        component.teamForm.get('teamName');

      teamName?.setValue('A');

      expect(teamName?.hasError('minlength'))
        .toBeTrue();
    });

    it('should display success message when valid team form is submitted', () => {

      component.teamForm.setValue({
        teamId: 101,
        teamName: 'CSK',
        location: 'Chennai',
        ownerName: 'Chennai Owner',
        establishmentYear: 2008
      });

      component.onSubmit();

      expect(component.successMessage)
        .toBe('Team has been successfully created!');
    });

  });



  describe('TicketBookingComponent', () => {

    let component: TicketBookingComponent;
    let fixture: ComponentFixture<TicketBookingComponent>;

    beforeEach(async () => {
      await TestBed.configureTestingModule({
        declarations: [TicketBookingComponent],
        imports: [
          ReactiveFormsModule,
          CommonModule
        ]
      }).compileComponents();

      fixture = TestBed.createComponent(TicketBookingComponent);
      component = fixture.componentInstance;
      fixture.detectChanges();
    });

    it('should create the TicketBookingComponent', () => {
      expect(component).toBeTruthy();
    });

    it('should validate email field correctly', () => {

      const email =
        component.ticketBookingForm.get('email');

      email?.setValue('invalid-email');

      expect(email?.hasError('email'))
        .toBeTrue();
    });

    it('should book tickets successfully with valid form data', () => {

      component.ticketBookingForm.setValue({
        bookingId: 1,
        email: 'user@example.com',
        matchId: 101,
        numberOfTickets: 2
      });

      component.onSubmit();

      expect(component.ticketBooking).toBeTruthy();

      expect(component.successMessage)
        .toBe('Tickets booked successfully!');
    });

  });


  describe('VoteComponent', () => {

    let component: VoteComponent;
    let fixture: ComponentFixture<VoteComponent>;

    beforeEach(async () => {
      await TestBed.configureTestingModule({
        declarations: [VoteComponent],
        imports: [
          ReactiveFormsModule,
          CommonModule
        ]
      }).compileComponents();

      fixture = TestBed.createComponent(VoteComponent);
      component = fixture.componentInstance;
      fixture.detectChanges();
    });

    it('should create the VoteComponent', () => {
      expect(component).toBeTruthy();
    });

    it('should make the vote form invalid when required fields are empty', () => {
      expect(component.voteForm.invalid).toBeTrue();
    });

    it('should submit vote successfully with valid form data', () => {

      component.voteForm.setValue({
        voteId: 1,
        email: 'user@example.com',
        category: 'Best Player',
        cricketerId: 101,
        teamId: 1
      });

      component.onSubmit();

      expect(component.vote).toBeTruthy();

      expect(component.successMessage)
        .toBe('Vote submitted successfully!');
    });

  });

});