import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse } from '@angular/common/http';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { RouterTestingModule } from '@angular/router/testing';
import { of, Subject, from } from 'rxjs';

import { PresetLigaService } from '../service/preset-liga.service';
import { IPresetLiga } from '../preset-liga.model';
import { PresetLigaFormService } from './preset-liga-form.service';

import { PresetLigaUpdateComponent } from './preset-liga-update.component';

describe('PresetLiga Management Update Component', () => {
  let comp: PresetLigaUpdateComponent;
  let fixture: ComponentFixture<PresetLigaUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let presetLigaFormService: PresetLigaFormService;
  let presetLigaService: PresetLigaService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule, RouterTestingModule.withRoutes([]), PresetLigaUpdateComponent],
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
      .overrideTemplate(PresetLigaUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(PresetLigaUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    presetLigaFormService = TestBed.inject(PresetLigaFormService);
    presetLigaService = TestBed.inject(PresetLigaService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('Should update editForm', () => {
      const presetLiga: IPresetLiga = { id: 456 };

      activatedRoute.data = of({ presetLiga });
      comp.ngOnInit();

      expect(comp.presetLiga).toEqual(presetLiga);
    });
  });

  describe('save', () => {
    it('Should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IPresetLiga>>();
      const presetLiga = { id: 123 };
      jest.spyOn(presetLigaFormService, 'getPresetLiga').mockReturnValue(presetLiga);
      jest.spyOn(presetLigaService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ presetLiga });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: presetLiga }));
      saveSubject.complete();

      // THEN
      expect(presetLigaFormService.getPresetLiga).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(presetLigaService.update).toHaveBeenCalledWith(expect.objectContaining(presetLiga));
      expect(comp.isSaving).toEqual(false);
    });

    it('Should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IPresetLiga>>();
      const presetLiga = { id: 123 };
      jest.spyOn(presetLigaFormService, 'getPresetLiga').mockReturnValue({ id: null });
      jest.spyOn(presetLigaService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ presetLiga: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: presetLiga }));
      saveSubject.complete();

      // THEN
      expect(presetLigaFormService.getPresetLiga).toHaveBeenCalled();
      expect(presetLigaService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('Should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IPresetLiga>>();
      const presetLiga = { id: 123 };
      jest.spyOn(presetLigaService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ presetLiga });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(presetLigaService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
