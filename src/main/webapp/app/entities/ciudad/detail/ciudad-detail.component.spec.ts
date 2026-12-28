import { TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness, RouterTestingModule } from '@angular/router/testing';
import { of } from 'rxjs';

import { CiudadDetailComponent } from './ciudad-detail.component';

describe('Ciudad Management Detail Component', () => {
  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CiudadDetailComponent, RouterTestingModule.withRoutes([], { bindToComponentInputs: true })],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              component: CiudadDetailComponent,
              resolve: { ciudad: () => of({ id: 123 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(CiudadDetailComponent, '')
      .compileComponents();
  });

  describe('OnInit', () => {
    it('Should load ciudad on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', CiudadDetailComponent);

      // THEN
      expect(instance.ciudad).toEqual(expect.objectContaining({ id: 123 }));
    });
  });
});
