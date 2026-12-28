import { TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness, RouterTestingModule } from '@angular/router/testing';
import { of } from 'rxjs';

import { ArquetipoJugadorDetailComponent } from './arquetipo-jugador-detail.component';

describe('ArquetipoJugador Management Detail Component', () => {
  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ArquetipoJugadorDetailComponent, RouterTestingModule.withRoutes([], { bindToComponentInputs: true })],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              component: ArquetipoJugadorDetailComponent,
              resolve: { arquetipoJugador: () => of({ id: 123 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(ArquetipoJugadorDetailComponent, '')
      .compileComponents();
  });

  describe('OnInit', () => {
    it('Should load arquetipoJugador on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', ArquetipoJugadorDetailComponent);

      // THEN
      expect(instance.arquetipoJugador).toEqual(expect.objectContaining({ id: 123 }));
    });
  });
});
