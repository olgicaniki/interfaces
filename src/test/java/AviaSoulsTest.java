import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Comparator;

public class AviaSoulsTest {

    @Test
    public void shouldCompareWhenFirstTicketIsCheaper() {
        Ticket ticket1 = new Ticket("Москва", "Белград", 33000, 14, 17);
        Ticket ticket2 = new Ticket("Белград", "Москва", 45000, 15, 18);
        int actual = ticket1.compareTo(ticket2);
        int expected = -1;

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldCompareWhenFirstTicketIsMoreExpensive() {
        Ticket ticket1 = new Ticket("Москва", "Белград", 55000, 14, 17);
        Ticket ticket2 = new Ticket("Белград", "Москва", 37000, 15, 18);
        int actual = ticket1.compareTo(ticket2);
        int expected = 1;

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldCompareWhenPricesAreEqual() {
        Ticket ticket1 = new Ticket("Москва", "Белград", 33000, 14, 17);
        Ticket ticket2 = new Ticket("Белград", "Москва", 33000, 15, 18);
        int actual = ticket1.compareTo(ticket2);
        int expected = 0;

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSearchAndSortByPriceWhenSeveralTicketsAreFound_UsingSearchMethod() {
        AviaSouls manager = new AviaSouls();
        Ticket ticket1 = new Ticket("Москва", "Белград", 45000, 15, 18);
        Ticket ticket2 = new Ticket("Москва", "Белград", 28000, 10, 13);
        Ticket ticket3 = new Ticket("Будапешт", "Белград", 3000, 10, 11);
        Ticket ticket4 = new Ticket("Белград", "Будапешт", 5000, 12, 14);
        Ticket ticket5 = new Ticket("Москва", "Белград", 55000, 2, 4);

        manager.add(ticket1);
        manager.add(ticket2);
        manager.add(ticket3);
        manager.add(ticket4);
        manager.add(ticket5);

        Ticket[] actual = manager.search("Москва", "Белград");
        Ticket[] expected = {ticket2, ticket1, ticket5};

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldSearchAndSortByPriceWhenOneTicketIsFound_UsingSearchMethod() {
        AviaSouls manager = new AviaSouls();
        Ticket ticket1 = new Ticket("Москва", "Белград", 45000, 15, 18);
        Ticket ticket2 = new Ticket("Будапешт", "Белград", 3000, 10, 11);
        Ticket ticket3 = new Ticket("Белград", "Будапешт", 5000, 12, 14);

        manager.add(ticket1);
        manager.add(ticket2);
        manager.add(ticket3);

        Ticket[] actual = manager.search("Москва", "Белград");
        Ticket[] expected = {ticket1};

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldSearchWhenNoTicketsAreFound_UsingSearchMethod() {
        AviaSouls manager = new AviaSouls();
        Ticket ticket1 = new Ticket("Москва", "Белград", 45000, 15, 18);

        manager.add(ticket1);

        Ticket[] actual = manager.search("Москва", "Афины");
        Ticket[] expected = {};

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldCompareTicketsWhenFirstIsFaster_UsingComparator() {
        Comparator<Ticket> comparator = new TicketTimeComparator();

        Ticket fasterTicket = new Ticket("Москва", "Белград", 70000, 12, 14); // длительность: 2
        Ticket slowerTicket = new Ticket("Москва", "Белград", 50000, 12, 15); // длительность: 3

        int actual = comparator.compare(fasterTicket, slowerTicket);
        int expected = -1;

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldCompareTicketsWhenFirstIsSlower_UsingComparator() {
        Comparator<Ticket> comparator = new TicketTimeComparator();

        Ticket slowerTicket = new Ticket("Москва", "Белград", 50000, 10, 15); // длительность: 5
        Ticket fasterTicket = new Ticket("Москва", "Белград", 70000, 12, 14); // длительность: 2

        int actual = comparator.compare(slowerTicket, fasterTicket);
        int expected = 1;

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldCompareTicketsWhenFlightTimeIsEqual_UsingComparator() {
        Comparator<Ticket> comparator = new TicketTimeComparator();

        Ticket ticket1 = new Ticket("Москва", "Белград", 50000, 10, 13); // длительность: 3
        Ticket ticket2 = new Ticket("Москва", "Белград", 70000, 15, 18); // длительность: 3

        int actual = comparator.compare(ticket1, ticket2);
        int expected = 0;

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSearchAndSortByFlightTimeWhenSeveralTicketsAreFound_UsingSearchAndSortByMethod() {
        AviaSouls manager = new AviaSouls();
        Ticket ticket1 = new Ticket("Москва", "Белград", 45000, 10, 14); // 4
        Ticket ticket2 = new Ticket("Москва", "Белград", 70000, 12, 14); // 2
        Ticket ticket3 = new Ticket("Будапешт", "Белград", 3000, 10, 11); // другой маршрут
        Ticket ticket4 = new Ticket("Москва", "Белград", 50000, 8, 13);  // 5

        manager.add(ticket1);
        manager.add(ticket2);
        manager.add(ticket3);
        manager.add(ticket4);

        Comparator<Ticket> comparator = new TicketTimeComparator();
        Ticket[] actual = manager.searchAndSortBy("Москва", "Белград", comparator);
        Ticket[] expected = {ticket2, ticket1, ticket4};

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldSearchAndSortByFlightTimeWhenOneTicketIsFound_UsingSearchAndSortByMethod() {
        AviaSouls manager = new AviaSouls();
        Ticket ticket1 = new Ticket("Москва", "Белград", 45000, 10, 14);
        Ticket ticket2 = new Ticket("Будапешт", "Белград", 3000, 10, 11);

        manager.add(ticket1);
        manager.add(ticket2);

        Comparator<Ticket> comparator = new TicketTimeComparator();
        Ticket[] actual = manager.searchAndSortBy("Москва", "Белград", comparator);
        Ticket[] expected = {ticket1};

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldSearchAndSortByFlightTimeWhenNoTicketsAreFound_UsingSearchAndSortByMethod() {
        AviaSouls manager = new AviaSouls();
        Ticket ticket1 = new Ticket("Москва", "Белград", 45000, 10, 14);

        manager.add(ticket1);

        Comparator<Ticket> comparator = new TicketTimeComparator();
        Ticket[] actual = manager.searchAndSortBy("Москва", "Афины", comparator);
        Ticket[] expected = {};

        Assertions.assertArrayEquals(expected, actual);
    }
}
