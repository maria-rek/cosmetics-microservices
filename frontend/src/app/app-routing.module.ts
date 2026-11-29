import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { BrandListComponent } from './component/brand-list/brand-list.component';
import { BrandFormComponent } from './component/brand-form/brand-form.component';
import { BrandDetailsComponent } from './component/brand-details/brand-details.component';

const routes: Routes = [
  { path: '', redirectTo: 'brands', pathMatch: 'full' },
  { path: 'brands', component: BrandListComponent },
  { path: 'brands/new', component: BrandFormComponent },
  { path: 'brands/:id', component: BrandDetailsComponent },
  { path: 'brands/:id/edit', component: BrandFormComponent },
  { path: '**', redirectTo: 'brands' },
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule],
})
export class AppRoutingModule {}
