package ru.chernyshoff.dddjava.services;
import ru.chernyshoff.dddjava.domain.Guest;

import java.util.List;

public interface GuestService {
    Guest createGuest(String name, String phone);

    Guest getGuestById(String guestId);
    List<Guest> getAllGuests();
    Guest getGuestByPhone(String phone);
    List<Guest> getGuestsByName(String name);

    Guest updateGuestInfo(String guestId, String name, String phone, String email);
    Guest updateGuestName(String guestId, String newName);
    Guest updateGuestPhone(String guestId, String newPhone);
    Guest updateGuestEmail(String guestId, String newEmail);
    Guest incrementGuestVisits(String guestId);

    void deleteGuest(String guestId);
}
