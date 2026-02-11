package guru.springframework.spring7resttemplate.client;

import guru.springframework.spring7resttemplate.model.BeerDTO;
import guru.springframework.spring7resttemplate.model.BeerStyle;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.web.client.HttpClientErrorException;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BeerClientImplTest {

    @Autowired
    BeerClientImpl beerClient;

    @Test
    void deleteBeer() {
        BeerDTO newBeerDTO = BeerDTO.builder()
                .beerName("Beer Name")
                .price(new BigDecimal("12.21"))
                .beerStyle(BeerStyle.PALE_ALE)
                .quantityOnHand(3)
                .upc("323232232")
                .build();

        BeerDTO beerDTO = beerClient.createBeer(newBeerDTO);

        beerClient.deleteBeer(beerDTO.getId());

        assertThrows(HttpClientErrorException.class, () -> {
            beerClient.getBeerById(beerDTO.getId());
        });

    }

    @Test
    void updateBeer() {
        BeerDTO newBeerDTO = BeerDTO.builder()
                .beerName("Beer Name")
                .price(new BigDecimal("12.21"))
                .beerStyle(BeerStyle.PALE_ALE)
                .quantityOnHand(3)
                .upc("323232232")
                .build();

        BeerDTO beerDTO = beerClient.createBeer(newBeerDTO);

        final String newName = "Beer Name 2";
        beerDTO.setBeerName(newName);

        BeerDTO updatedBeerDTO = beerClient.updateBeer(beerDTO);

        assertEquals(newName, updatedBeerDTO.getBeerName());
    }

    @Test
    void createBeer() {
        BeerDTO newBeerDTO = BeerDTO.builder()
                .beerName("Beer Name")
                .price(new BigDecimal("12.21"))
                .beerStyle(BeerStyle.PALE_ALE)
                .quantityOnHand(3)
                .upc("323232232")
                .build();

        BeerDTO savedBeerDTO = beerClient.createBeer(newBeerDTO);
        assertNotNull(savedBeerDTO);
    }

    @Test
    void getBeerById() {
        Page<BeerDTO> beerDTOs = beerClient.listBeers();

        BeerDTO beerDTO = beerClient.getBeerById(beerDTOs.getContent().getFirst().getId());

        assertNotNull(beerDTO);
    }

    @Test
    void listBeersNoParams() {
        beerClient.listBeers();
    }

    @Test
    void listBeers() {
        beerClient.listBeers("ALE", BeerStyle.IPA, true, 0, 30);
    }
}