import { TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness, RouterTestingModule } from '@angular/router/testing';
import { of } from 'rxjs';

import { NombreDetailComponent } from './nombre-detail.component';

describe('Nombre Management Detail Component', () => {
  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [NombreDetailComponent, RouterTestingModule.withRoutes([], { bindToComponentInputs: true })],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              component: NombreDetailComponent,
              resolve: { nombre: () => of({ id: 123 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(NombreDetailComponent, '')
      .compileComponents();
  });

  describe('OnInit', () => {
    it('Should load nombre on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', NombreDetailComponent);

      // THEN
      expect(instance.nombre).toEqual(expect.objectContaining({ id: 123 }));
    });
  });
});
