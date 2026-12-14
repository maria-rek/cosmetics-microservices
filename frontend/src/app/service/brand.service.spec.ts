import { TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { BrandService } from './brand.service';

describe('BrandService', () => {
  let service: BrandService;
  let http: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [BrandService, provideHttpClient(), provideHttpClientTesting()],
    });
    service = TestBed.inject(BrandService);
    http = TestBed.inject(HttpTestingController);
  });

  afterEach(() => {
    http.verify();
  });

  it('should get brands from the API', () => {
    let names: string[] = [];
    service
      .getBrands()
      .subscribe((response) => (names = response.brands.map((brand) => brand.name)));

    const request = http.expectOne('api/brands');
    expect(request.request.method).toBe('GET');
    request.flush({ brands: [{ id: '1', name: 'Dior' }] });

    expect(names).toEqual(['Dior']);
  });

  it('should send a new brand with PUT', () => {
    const brand = { name: 'Dior', foundedYear: 1946, country: 'France' };
    service.putBrand('1', brand).subscribe();

    const request = http.expectOne('api/brands/1');
    expect(request.request.method).toBe('PUT');
    expect(request.request.body).toEqual(brand);
    request.flush(null, { status: 204, statusText: 'No Content' });
  });

  it('should delete a brand', () => {
    service.deleteBrand('1').subscribe();

    const request = http.expectOne('api/brands/1');
    expect(request.request.method).toBe('DELETE');
    request.flush(null, { status: 204, statusText: 'No Content' });
  });
});
