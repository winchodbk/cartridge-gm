import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse } from '@angular/common/http';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { RouterTestingModule } from '@angular/router/testing';
import { of, Subject, from } from 'rxjs';

import { NombreService } from '../service/nombre.service';
import { INombre } from '../nombre.model';
import { NombreFormService } from './nombre-form.service';

import { NombreUpdateComponent } from './nombre-update.component';

describe('Nombre Management Update Component', () => {
  let comp: NombreUpdateComponent;
  let fixture: ComponentFixture<NombreUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let nombreFormService: NombreFormService;
  let nombreService: NombreService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule, RouterTestingModule.withRoutes([]), NombreUpdateComponent],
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
      .overrideTemplate(NombreUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(NombreUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    nombreFormService = TestBed.inject(NombreFormService);
    nombreService = TestBed.inject(NombreService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('Should update editForm', () => {
      const nombre: INombre = { id: 456 };

      activatedRoute.data = of({ nombre });
      comp.ngOnInit();

      expect(comp.nombre).toEqual(nombre);
    });
  });

  describe('save', () => {
    it('Should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<INombre>>();
      const nombre = { id: 123 };
      jest.spyOn(nombreFormService, 'getNombre').mockReturnValue(nombre);
      jest.spyOn(nombreService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ nombre });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: nombre }));
      saveSubject.complete();

      // THEN
      expect(nombreFormService.getNombre).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(nombreService.update).toHaveBeenCalledWith(expect.objectContaining(nombre));
      expect(comp.isSaving).toEqual(false);
    });

    it('Should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<INombre>>();
      const nombre = { id: 123 };
      jest.spyOn(nombreFormService, 'getNombre').mockReturnValue({ id: null });
      jest.spyOn(nombreService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ nombre: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: nombre }));
      saveSubject.complete();

      // THEN
      expect(nombreFormService.getNombre).toHaveBeenCalled();
      expect(nombreService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('Should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<INombre>>();
      const nombre = { id: 123 };
      jest.spyOn(nombreService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ nombre });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(nombreService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
