import { ChangeDetectionStrategy, Component, OnInit } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { ActivatedRoute, Router } from '@angular/router';
import { CosmeticService } from '../../service/cosmetic.service';
import { PutCosmeticRequest } from '../../model/put-cosmetic-request';

@Component({
  selector: 'app-cosmetic-form',
  standalone: false,
  changeDetection: ChangeDetectionStrategy.Eager,
  styleUrl: './cosmetic-form.component.css',
  templateUrl: './cosmetic-form.component.html',
})
export class CosmeticFormComponent implements OnInit {
  brandId = '';

  cosmeticId: string | null = null;

  cosmetic: PutCosmeticRequest = { name: '', price: 0, volume: 0 };

  saving = false;

  loadError = '';

  errorMessage = '';

  constructor(
    private service: CosmeticService,
    private route: ActivatedRoute,
    private router: Router,
  ) {}

  ngOnInit(): void {
    this.brandId = this.route.snapshot.paramMap.get('brandId')!;
    this.cosmeticId = this.route.snapshot.paramMap.get('cosmeticId');
    if (this.cosmeticId != null) {
      this.service.getCosmetic(this.cosmeticId).subscribe({
        next: (response) => {
          if (response.brand.id === this.brandId) {
            this.cosmetic = {
              name: response.name,
              price: response.price,
              volume: response.volume,
            };
          } else {
            this.loadError = 'Cosmetic not found.';
          }
        },
        error: (error: HttpErrorResponse) =>
          (this.loadError =
            error.status === 404 ? 'Cosmetic not found.' : 'Could not load the cosmetic.'),
      });
    }
  }

  onSubmit(): void {
    if (this.saving) {
      return;
    }
    this.saving = true;
    this.errorMessage = '';
    const cosmeticId = this.cosmeticId ?? crypto.randomUUID();
    this.service.putCosmetic(this.brandId, cosmeticId, this.cosmetic).subscribe({
      next: () => this.router.navigate(['/brands', this.brandId]),
      error: (error: HttpErrorResponse) => {
        this.errorMessage = this.saveErrorMessage(error.status);
        this.saving = false;
      },
    });
  }

  private saveErrorMessage(status: number): string {
    if (status === 400) {
      return 'Could not save the cosmetic. Check the entered data.';
    }
    if (status === 404) {
      return 'Brand not found.';
    }
    return 'Could not save the cosmetic. Try again later.';
  }
}
