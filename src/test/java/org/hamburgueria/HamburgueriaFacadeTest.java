package org.hamburgueria;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HamburgueriaFacadeTest {

    @Test
    void deveFazerPedidoCompleto() {

        HamburgueriaFacade facade = new HamburgueriaFacade();

        String resultado = facade.fazerPedido("X-Burguer", 20.0);

        assertEquals(
                "Preparando X-Burguer | Pagamento aprovado: R$ 20.0 | Pedido saiu para entrega",
                resultado
        );
    }
}