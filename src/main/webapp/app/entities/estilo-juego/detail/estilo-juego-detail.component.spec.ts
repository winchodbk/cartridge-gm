import { TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness, RouterTestingModule } from '@angular/router/testing';
import { of } from 'rxjs';

import { EstiloJuegoDetailComponent } from './estilo-juego-detail.component';

describe('EstiloJuego Management Detail Component', () => {
  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [EstiloJuegoDetailComponent, RouterTestingModule.withRoutes([], { bindToComponentInputs: true })],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              component: EstiloJuegoDetailComponent,
              resolve: { estiloJuego: () => of({ id: 123 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(EstiloJuegoDetailComponent, '')
      .compileComponents();
  });

  describe('OnInit', () => {
    it('Should load estiloJuego on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', EstiloJuegoDetailComponent);

      // THEN
      expect(instance.estiloJuego).toEqual(expect.objectContaining({ id: 123 }));
    });
  });
});
