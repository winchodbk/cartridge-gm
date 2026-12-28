import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse } from '@angular/common/http';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { RouterTestingModule } from '@angular/router/testing';
import { of, Subject, from } from 'rxjs';

import { ApodoEquipoService } from '../service/apodo-equipo.service';
import { IApodoEquipo } from '../apodo-equipo.model';
import { ApodoEquipoFormService } from './apodo-equipo-form.service';

import { ApodoEquipoUpdateComponent } from './apodo-equipo-update.component';

describe('ApodoEquipo Management Update Component', () => {
  let comp: ApodoEquipoUpdateComponent;
  let fixture: ComponentFixture<ApodoEquipoUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let apodoEquipoFormService: ApodoEquipoFormService;
  let apodoEquipoService: ApodoEquipoService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule, RouterTestingModule.withRoutes([]), ApodoEquipoUpdateComponent],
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
      .overrideTemplate(ApodoEquipoUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(ApodoEquipoUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    apodoEquipoFormService = TestBed.inject(ApodoEquipoFormService);
    apodoEquipoService = TestBed.inject(ApodoEquipoService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('Should update editForm', () => {
      const apodoEquipo: IApodoEquipo = { id: 456 };

      activatedRoute.data = of({ apodoEquipo });
      comp.ngOnInit();

      expect(comp.apodoEquipo).toEqual(apodoEquipo);
    });
  });

  describe('save', () => {
    it('Should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IApodoEquipo>>();
      const apodoEquipo = { id: 123 };
      jest.spyOn(apodoEquipoFormService, 'getApodoEquipo').mockReturnValue(apodoEquipo);
      jest.spyOn(apodoEquipoService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ apodoEquipo });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: apodoEquipo }));
      saveSubject.complete();

      // THEN
      expect(apodoEquipoFormService.getApodoEquipo).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(apodoEquipoService.update).toHaveBeenCalledWith(expect.objectContaining(apodoEquipo));
      expect(comp.isSaving).toEqual(false);
    });

    it('Should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IApodoEquipo>>();
      const apodoEquipo = { id: 123 };
      jest.spyOn(apodoEquipoFormService, 'getApodoEquipo').mockReturnValue({ id: null });
      jest.spyOn(apodoEquipoService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ apodoEquipo: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: apodoEquipo }));
      saveSubject.complete();

      // THEN
      expect(apodoEquipoFormService.getApodoEquipo).toHaveBeenCalled();
      expect(apodoEquipoService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('Should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IApodoEquipo>>();
      const apodoEquipo = { id: 123 };
      jest.spyOn(apodoEquipoService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ apodoEquipo });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(apodoEquipoService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
