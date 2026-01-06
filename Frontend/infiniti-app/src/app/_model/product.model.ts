import { FileHandle } from "./file_handle.model";

export interface Product{
    productId: string,
    productName: string,
    productPrice: number,
    productQuantity: number,
    productCategory: string,
    productDescription: string,
    productImages: FileHandle[],
    imageTypes: String[],
    images: any []
}