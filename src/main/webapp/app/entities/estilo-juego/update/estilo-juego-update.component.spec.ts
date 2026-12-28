import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse } from '@angular/common/http';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { RouterTestingModule } from '@angular/router/testing';
import { of, Subject, from } from 'rxjs';

import { EstiloJuegoService } from '../service/estilo-juego.service';
import { IEstiloJuego } from '../estilo-juego.model';
import { EstiloJuegoFormService } from './estilo-juego-form.service';

import { EstiloJuegoUpdateComponent } from './estilo-juego-update.component';

describe('EstiloJuego Management Update Component', () => {
  let comp: EstiloJuegoUpdateComponent;
  let fixture: ComponentFixture<EstiloJuegoUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let estiloJuegoFormService: EstiloJuegoFormService;
  let estiloJuegoService: EstiloJuegoService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule, RouterTestingModule.withRoutes([]), EstiloJuegoUpdateComponent],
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
      .overrideTemplate(EstiloJuegoUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(EstiloJuegoUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    estiloJuegoFormService = TestBed.inject(EstiloJuegoFormService);
    estiloJuegoService = TestBed.inject(EstiloJuegoService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('Should update editForm', () => {
      const estiloJuego: IEstiloJuego = { id: 456 };

      activatedRoute.data = of({ estiloJuego });
      comp.ngOnInit();

      expect(comp.estiloJuego).toEqual(estiloJuego);
    });
  });

  describe('save', () => {
    it('Should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEstiloJuego>>();
      const estiloJuego = { id: 123 };
      jest.spyOn(estiloJuegoFormService, 'getEstiloJuego').mockReturnValue(estiloJuego);
      jest.spyOn(estiloJuegoService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ estiloJuego });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: estiloJuego }));
      saveSubject.complete();

      // THEN
      expect(estiloJuegoFormService.getEstiloJuego).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(estiloJuegoService.update).toHaveBeenCalledWith(expect.objectContaining(estiloJuego));
      expect(comp.isSaving).toEqual(false);
    });

    it('Should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEstiloJuego>>();
      const estiloJuego = { id: 123 };
      jest.spyOn(estiloJuegoFormService, 'getEstiloJuego').mockReturnValue({ id: null });
      jest.spyOn(estiloJuegoService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ estiloJuego: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: estiloJuego }));
      saveSubject.complete();

      // THEN
      expect(estiloJuegoFormService.getEstiloJuego).toHaveBeenCalled();
      expect(estiloJuegoService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('Should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IEstiloJuego>>();
      const estiloJuego = { id: 123 };
      jest.spyOn(estiloJuegoService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ estiloJuego });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(estiloJuegoService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
