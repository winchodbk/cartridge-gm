import { TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness, RouterTestingModule } from '@angular/router/testing';
import { of } from 'rxjs';

import { ApodoEquipoDetailComponent } from './apodo-equipo-detail.component';

describe('ApodoEquipo Management Detail Component', () => {
  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ApodoEquipoDetailComponent, RouterTestingModule.withRoutes([], { bindToComponentInputs: true })],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              component: ApodoEquipoDetailComponent,
              resolve: { apodoEquipo: () => of({ id: 123 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(ApodoEquipoDetailComponent, '')
      .compileComponents();
  });

  describe('OnInit', () => {
    it('Should load apodoEquipo on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', ApodoEquipoDetailComponent);

      // THEN
      expect(instance.apodoEquipo).toEqual(expect.objectContaining({ id: 123 }));
    });
  });
});
