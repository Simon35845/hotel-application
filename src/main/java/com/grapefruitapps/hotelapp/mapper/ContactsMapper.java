package com.grapefruitapps.hotelapp.mapper;

import com.grapefruitapps.hotelapp.dto.ContactsDto;
import com.grapefruitapps.hotelapp.entity.Contacts;
import org.springframework.stereotype.Component;

@Component
public class ContactsMapper implements Mapper<Contacts, ContactsDto> {

    @Override
    public Contacts mapToEntity(ContactsDto contactsDto) {
        return new Contacts(contactsDto.phone(), contactsDto.email());
    }

    @Override
    public ContactsDto mapToDto(Contacts contacts) {
        return new ContactsDto(contacts.getPhone(), contacts.getEmail());
    }
}
