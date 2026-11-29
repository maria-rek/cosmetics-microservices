import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { GetBrandsResponse } from '../model/get-brands-response';
import { GetBrandResponse } from '../model/get-brand-response';
import { PutBrandRequest } from '../model/put-brand-request';

@Injectable()
export class BrandService {
  constructor(private http: HttpClient) {}

  getBrands(): Observable<GetBrandsResponse> {
    return this.http.get<GetBrandsResponse>('api/brands');
  }

  getBrand(id: string): Observable<GetBrandResponse> {
    return this.http.get<GetBrandResponse>(`api/brands/${id}`);
  }

  putBrand(id: string, request: PutBrandRequest): Observable<any> {
    return this.http.put(`api/brands/${id}`, request);
  }

  deleteBrand(id: string): Observable<any> {
    return this.http.delete(`api/brands/${id}`);
  }
}
