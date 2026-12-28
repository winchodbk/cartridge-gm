import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse } from '@angular/common/http';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { RouterTestingModule } from '@angular/router/testing';
import { of, Subject, from } from 'rxjs';

import { ArquetipoJugadorService } from '../service/arquetipo-jugador.service';
import { IArquetipoJugador } from '../arquetipo-jugador.model';
import { ArquetipoJugadorFormService } from './arquetipo-jugador-form.service';

import { ArquetipoJugadorUpdateComponent } from './arquetipo-jugador-update.component';

describe('ArquetipoJugador Management Update Component', () => {
  let comp: ArquetipoJugadorUpdateComponent;
  let fixture: ComponentFixture<ArquetipoJugadorUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let arquetipoJugadorFormService: ArquetipoJugadorFormService;
  let arquetipoJugadorService: ArquetipoJugadorService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule, RouterTestingModule.withRoutes([]), ArquetipoJugadorUpdateComponent],
      providers: [
        FormBuilder,
        {
          provide: ActivatedRoute,
          useValue: {
            params: from([{}]),
          },
        },
      ],
    })
      .overrideTemplate(ArquetipoJugadorUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(ArquetipoJugadorUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    arquetipoJugadorFormService = TestBed.inject(ArquetipoJugadorFormService);
    arquetipoJugadorService = TestBed.inject(ArquetipoJugadorService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('Should update editForm', () => {
      const arquetipoJugador: IArquetipoJugador = { id: 456 };

      activatedRoute.data = of({ arquetipoJugador });
      comp.ngOnInit();

      expect(comp.arquetipoJugador).toEqual(arquetipoJugador);
    });
  });

  describe('save', () => {
    it('Should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IArquetipoJugador>>();
      const arquetipoJugador = { id: 123 };
      jest.spyOn(arquetipoJugadorFormService, 'getArquetipoJugador').mockReturnValue(arquetipoJugador);
      jest.spyOn(arquetipoJugadorService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ arquetipoJugador });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: arquetipoJugador }));
      saveSubject.complete();

      // THEN
      expect(arquetipoJugadorFormService.getArquetipoJugador).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(arquetipoJugadorService.update).toHaveBeenCalledWith(expect.objectContaining(arquetipoJugador));
      expect(comp.isSaving).toEqual(false);
    });

    it('Should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IArquetipoJugador>>();
      const arquetipoJugador = { id: 123 };
      jest.spyOn(arquetipoJugadorFormService, 'getArquetipoJugador').mockReturnValue({ id: null });
      jest.spyOn(arquetipoJugadorService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ arquetipoJugador: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: arquetipoJugador }));
      saveSubject.complete();

      // THEN
      expect(arquetipoJugadorFormService.getArquetipoJugador).toHaveBeenCalled();
      expect(arquetipoJugadorService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('Should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IArquetipoJugador>>();
      const arquetipoJugador = { id: 123 };
      jest.spyOn(arquetipoJugadorService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ arquetipoJugador });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(arquetipoJugadorService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
