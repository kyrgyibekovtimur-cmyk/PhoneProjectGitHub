package service.serviceImpl;

import database.Database;
import models.Contact;
import service.ContactService;

import java.util.List;

public class ContactServiceImpl implements ContactService {


    @Override
    public String addContactToPhone(int phoneId, Contact contact) {
        return "";
    }

    @Override
    public Contact findContactByName(int phoneId, String contactName) {
        return null;
    }

    @Override
    public Contact findContactByPhoneNumber(int phoneId, String phoneNumber) {
        return null;
    }

    @Override
    public List<Contact> sortContactsByName(int phoneId) {
        return List.of();
    }

    @Override
    public void deleteContactByNameFromPhone(int phoneId, String contactName) {

    }
}
