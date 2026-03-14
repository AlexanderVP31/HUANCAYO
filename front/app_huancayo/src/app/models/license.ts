import { Category } from "./category";
import { Customer } from "./customer";

export class License {
  id: string = '';
  licenseNumber: string = '';
  expeditionDate: string | Date = '';
  revalidationDate: string | Date = '';
  expedientNumber: string | null = null;
  dateCreated: string = '';
  dateUpdated: string = '';
  urlImage: string | null = null;
  image: File | null = null;
  primigenousNumber: string = '';
  serv: string = '';
  restrictions: string = '';
  customerId: string = '';
  userId: string = '1';  // ✅ Default a '1'
  categoryId: string = '';

  customer: Customer = new Customer();
  category: Category = new Category();
}