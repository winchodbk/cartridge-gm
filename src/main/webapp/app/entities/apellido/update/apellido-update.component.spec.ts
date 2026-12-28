import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse } from '@angular/common/http';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { RouterTestingModule } from '@angular/router/testing';
import { of, Subject, from } from 'rxjs';

import { ApellidoService } from '../service/apellido.service';
import { IApellido } from '../apellido.model';
import { ApellidoFormService } from './apellido-form.service';

import { ApellidoUpdateComponent } from './apellido-update.component';

describe('Apellido Management Update Component', () => {
  let comp: ApellidoUpdateComponent;
  let fixture: ComponentFixture<ApellidoUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let apellidoFormService: ApellidoFormService;
  let apellidoService: ApellidoService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule, RouterTestingModule.withRoutes([]), ApellidoUpdateComponent],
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
      .overrideTemplate(ApellidoUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(ApellidoUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    apellidoFormService = TestBed.inject(ApellidoFormService);
    apellidoService = TestBed.inject(ApellidoService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('Should update editForm', () => {
      const apellido: IApellido = { id: 456 };

      activatedRoute.data = of({ apellido });
      comp.ngOnInit();

      expect(comp.apellido).toEqual(apellido);
    });
  });

  describe('save', () => {
    it('Should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IApellido>>();
      const apellido = { id: 123 };
      jest.spyOn(apellidoFormService, 'getApellido').mockReturnValue(apellido);
      jest.spyOn(apellidoService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ apellido });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: apellido }));
      saveSubject.complete();

      // THEN
      expect(apellidoFormService.getApellido).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(apellidoService.update).toHaveBeenCalledWith(expect.objectContaining(apellido));
      expect(comp.isSaving).toEqual(false);
    });

    it('Should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IApellido>>();
      const apellido = { id: 123 };
      jest.spyOn(apellidoFormService, 'getApellido').mockReturnValue({ id: null });
      jest.spyOn(apellidoService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ apellido: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: apellido }));
      saveSubject.complete();

      // THEN
      expect(apellidoFormService.getApellido).toHaveBeenCalled();
      expect(apellidoService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('Should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IApellido>>();
      const apellido = { id: 123 };
      jest.spyOn(apellidoService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ apellido });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(apellidoService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
