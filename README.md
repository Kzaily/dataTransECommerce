# Getting Started

DataTrans ECommerce Simplified 

This is a simple Prototype for the DataTrans Ecommerce System

it is Made of 3 main table (User - Product - Order) each having it is own Data
 
spring boot security was used to insure safe using and Authentication 

if the application is run for the first time it would create a user 
following this structure
			admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123")); // encode the password!
            admin.setUserType(UserType.ADMIN);
            admin.setMobile("777777777");
            admin.setStatus(eCommerceStatus.OPEN);
            
then it would be up to the user to create more it was not made into deeper with the authorsation for the tight time scheduale 

it was made so that only admins can operate on the user table ( which is not practical becuase users should create there own but this was just to show control over user types) products can only be add/edit/delete by admin or merchent and order can be added by customer only and edit/delete by admin merchent
the apis are stored in the resouces file under the name apis
