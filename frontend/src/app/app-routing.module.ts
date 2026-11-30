import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { BrandListComponent } from './component/brand-list/brand-list.component';
import { BrandFormComponent } from './component/brand-form/brand-form.component';
import { BrandDetailsComponent } from './component/brand-details/brand-details.component';
import { CosmeticFormComponent } from './component/cosmetic-form/cosmetic-form.component';
import { CosmeticDetailsComponent } from './component/cosmetic-details/cosmetic-details.component';

const routes: Routes = [
  { path: '', redirectTo: 'brands', pathMatch: 'full' },
  { path: 'brands', component: BrandListComponent },
  { path: 'brands/new', component: BrandFormComponent },
  { path: 'brands/:id', component: BrandDetailsComponent },
  { path: 'brands/:id/edit', component: BrandFormComponent },
  { path: 'brands/:brandId/cosmetics/new', component: CosmeticFormComponent },
  { path: 'brands/:brandId/cosmetics/:cosmeticId', component: CosmeticDetailsComponent },
  { path: 'brands/:brandId/cosmetics/:cosmeticId/edit', component: CosmeticFormComponent },
  { path: '**', redirectTo: 'brands' },
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule],
})
export class AppRoutingModule {}
