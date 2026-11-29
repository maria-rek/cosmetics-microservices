import { ChangeDetectionStrategy, Component, OnInit } from '@angular/core';
import { BrandService } from '../../service/brand.service';
import { GetBrandsResponse } from '../../model/get-brands-response';

@Component({
  selector: 'app-brand-list',
  standalone: false,
  changeDetection: ChangeDetectionStrategy.Eager,
  styleUrl: './brand-list.component.css',
  templateUrl: './brand-list.component.html',
})
export class BrandListComponent implements OnInit {
  brands?: GetBrandsResponse;

  errorMessage = '';

  constructor(private service: BrandService) {}

  ngOnInit(): void {
    this.loadBrands();
  }

  loadBrands(): void {
    this.service.getBrands().subscribe({
      next: (response) => (this.brands = response),
      error: () => (this.errorMessage = 'Could not load the brands.'),
    });
  }

  onDelete(id: string, name: string): void {
    if (!confirm(`Delete brand ${name} and all its cosmetics?`)) {
      return;
    }
    this.errorMessage = '';
    this.service.deleteBrand(id).subscribe({
      next: () => this.loadBrands(),
      error: () => {
        this.errorMessage = 'Could not delete the brand.';
        this.loadBrands();
      },
    });
  }
}
