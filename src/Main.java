import models.Phone;
import service.PhoneService;
import service.serviceImpl.PhoneServiceImpl;

void main() {
    Scanner scanner=new Scanner(System.in);
    PhoneService phoneService=new PhoneServiceImpl();


    boolean isTrue=true;
    while (true){
        System.out.println("""
                
                1. addPhone(Phone phone);
                2. getPhoneById
                3. updatePhoneNameById              
                4. getAllPhones               
                5. getAllPhonesByBrand;               
                6. deletePhoneById;               
                7. addContactToPhone;     
                8.   Contact findContactByName;               
                9.  findContactByPhoneNumber;                           
                10. sortContactsByName;               
                11.  deleteContactByNameFromPhone;
                """);
        System.out.println(" add phone ");
        int choice=scanner.nextInt();
        scanner.nextLine();
        switch (choice){
            case 1-> {

                Phone phone = new Phone();

                System.out.println("Write id:");
                Long id = scanner.nextLong();
                scanner.nextLine();

                System.out.println("Write name:");
                String name = scanner.nextLine();

                System.out.println("Write brand:");
                String brand = scanner.nextLine();

                phone.setId(id);
                phone.setName(name);
                phone.setBand(brand);
                phone.setContacts(new ArrayList<>());

                System.out.println(phoneService.addPhone(phone));

            }
        }

    }

    }

