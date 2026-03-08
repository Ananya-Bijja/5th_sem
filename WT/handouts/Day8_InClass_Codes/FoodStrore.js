/* FoodStore
1. Create a javascript object that represents a food store product.
The item should contain a name, description, bulk price, and consumer price.

2. Create another javascript object that contains a single method for printing the above object's name and description.

3. Create another method on the object from step 2 that returns a product's price with a discount applied on consumer price.
Supposing the product's price is 5, calling the discount method with a discount of 15% (0.15) will return 4.25.

Consider the food product with below data:
name: Apple
description: Fresh and juicy apple
bulkPrice: 1.50
consumerPrice: 2.00

Expected Output:
----------------
Name: Apple                                                                                                             
Description: Fresh and juicy apple                                                                                      
Discounted Price: $1.70

*/

const foodProduct = {
    name: "Apple",
    description: "Fresh and juicy apple",
    bulkPrice: 1.50,
    consumerPrice: 2.00
};

const productPrinter = {
    printInfo: function(product) {
        console.log(`Name: ${product.name}`);
        console.log(`Description: ${product.description}`);
    },
    calculateDiscountedPrice: function(product, discount) {
        const discountedPrice = product.consumerPrice - (product.consumerPrice * discount);
        return discountedPrice;
    }
};

// Using the productPrinter to print product information
productPrinter.printInfo(foodProduct);

// Calculating and printing the discounted price
const discount = 0.15; // 15%
const discountedPrice = productPrinter.calculateDiscountedPrice(foodProduct, discount);
console.log(`Discounted Price: $${discountedPrice.toFixed(2)}`);

/*
Test Case:
case = 1
output =Name: Apple
Description: Fresh and juicy apple
Discounted Price: $1.70

*/
