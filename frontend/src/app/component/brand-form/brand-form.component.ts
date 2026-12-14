import { ChangeDetectionStrategy, Component, OnInit } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { ActivatedRoute, Router } from '@angular/router';
import { BrandService } from '../../service/brand.service';
import { PutBrandRequest } from '../../model/put-brand-request';

@Component({
  selector: 'app-brand-form',
  standalone: false,
  changeDetection: ChangeDetectionStrategy.Eager,
  styleUrl: './brand-form.component.css',
  templateUrl: './brand-form.component.html',
})
export class BrandFormComponent implements OnInit {
  id: string | null = null;

  readonly currentYear = new Date().getFullYear();

  brand: PutBrandRequest = { name: '', foundedYear: this.currentYear, country: '' };

  saving = false;

  loadError = '';

  errorMessage = '';

  constructor(
    private service: BrandService,
    private route: ActivatedRoute,
    private router: Router,
  ) {}

  ngOnInit(): void {
    this.id = this.route.snapshot.paramMap.get('id');
    if (this.id != null) {
      this.service.getBrand(this.id).subscribe({
        next: (response) => {
          this.brand = {
            name: response.name,
            foundedYear: response.foundedYear,
            country: response.country,
          };
        },
        error: (error: HttpErrorResponse) =>
          (this.loadError =
            error.status === 404 ? 'Brand not found.' : 'Could not load the brand.'),
      });
    }
  }

  onSubmit(): void {
    if (this.saving) {
      return;
    }
    this.saving = true;
    this.errorMessage = '';
    const id = this.id ?? crypto.randomUUID();
    this.service.putBrand(id, this.brand).subscribe({
      next: () => this.router.navigateByUrl('/brands'),
      error: (error: HttpErrorResponse) => {
        this.errorMessage = this.saveErrorMessage(error.status);
        this.saving = false;
      },
    });
  }

  private saveErrorMessage(status: number): string {
    if (status === 400) {
      return 'Could not save the brand. Check the entered data.';
    }
    if (status === 503) {
      return 'Could not save the brand because the cosmetic service is unavailable. Try again later.';
    }
    return 'Could not save the brand. Try again later.';
  }
}
