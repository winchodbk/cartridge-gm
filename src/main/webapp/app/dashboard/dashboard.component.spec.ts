import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpClientTestingModule, HttpTestingController } from '@angular/common/http/testing';
import { RouterTestingModule } from '@angular/router/testing';
import { TranslateModule } from '@ngx-translate/core';
import { FaIconLibrary } from '@fortawesome/angular-fontawesome';

import { fontAwesomeIcons } from 'app/config/font-awesome-icons';
import entityRoutes from 'app/entities/entity.routes';
import DashboardComponent from './dashboard.component';
import { GRUPOS_MAESTROS } from './maestros';

describe('DashboardComponent', () => {
  let fixture: ComponentFixture<DashboardComponent>;
  let httpMock: HttpTestingController;
  const maestros = GRUPOS_MAESTROS.flatMap(grupo => grupo.maestros);

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [DashboardComponent, HttpClientTestingModule, RouterTestingModule, TranslateModule.forRoot()],
    });
    TestBed.inject(FaIconLibrary).addIcons(...fontAwesomeIcons);
    fixture = TestBed.createComponent(DashboardComponent);
    httpMock = TestBed.inject(HttpTestingController);
    fixture.detectChanges();
  });

  it('enlaza todas las entidades que tienen pantalla', () => {
    const rutas = entityRoutes.map(ruta => `/${ruta.path!}`);
    expect(maestros.map(maestro => maestro.ruta).sort()).toEqual(rutas.sort());

    const enlaces = Array.from<HTMLAnchorElement>(fixture.nativeElement.querySelectorAll('a.tarjeta'));
    expect(enlaces.map(enlace => enlace.getAttribute('href')).sort()).toEqual(rutas.sort());
  });

  it('muestra los totales y sigue funcionando si un recuento falla', () => {
    const [conError, ...resto] = maestros;
    httpMock.expectOne(`${conError.api}/count`).flush('', { status: 500, statusText: 'Error' });
    resto.forEach(maestro => httpMock.expectOne(`${maestro.api}/count`).flush(7));
    fixture.detectChanges();

    expect(fixture.nativeElement.querySelectorAll('a.tarjeta')).toHaveLength(maestros.length);
    expect(fixture.nativeElement.querySelectorAll('.total')).toHaveLength(resto.length);
  });
});
