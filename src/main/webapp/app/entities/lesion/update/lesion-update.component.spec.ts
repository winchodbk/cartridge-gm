import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse } from '@angular/common/http';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { RouterTestingModule } from '@angular/router/testing';
import { of, Subject, from } from 'rxjs';

import { LesionService } from '../service/lesion.service';
import { ILesion } from '../lesion.model';
import { LesionFormService } from './lesion-form.service';

import { LesionUpdateComponent } from './lesion-update.component';

describe('Lesion Management Update Component', () => {
  let comp: LesionUpdateComponent;
  let fixture: ComponentFixture<LesionUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let lesionFormService: LesionFormService;
  let lesionService: LesionService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule, RouterTestingModule.withRoutes([]), LesionUpdateComponent],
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
      .overrideTemplate(LesionUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(LesionUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    lesionFormService = TestBed.inject(LesionFormService);
    lesionService = TestBed.inject(LesionService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('Should update editForm', () => {
      const lesion: ILesion = { id: 456 };

      activatedRoute.data = of({ lesion });
      comp.ngOnInit();

      expect(comp.lesion).toEqual(lesion);
    });
  });

  describe('save', () => {
    it('Should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ILesion>>();
      const lesion = { id: 123 };
      jest.spyOn(lesionFormService, 'getLesion').mockReturnValue(lesion);
      jest.spyOn(lesionService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ lesion });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: lesion }));
      saveSubject.complete();

      // THEN
      expect(lesionFormService.getLesion).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(lesionService.update).toHaveBeenCalledWith(expect.objectContaining(lesion));
      expect(comp.isSaving).toEqual(false);
    });

    it('Should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ILesion>>();
      const lesion = { id: 123 };
      jest.spyOn(lesionFormService, 'getLesion').mockReturnValue({ id: null });
      jest.spyOn(lesionService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ lesion: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: lesion }));
      saveSubject.complete();

      // THEN
      expect(lesionFormService.getLesion).toHaveBeenCalled();
      expect(lesionService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('Should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ILesion>>();
      const lesion = { id: 123 };
      jest.spyOn(lesionService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ lesion });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(lesionService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
