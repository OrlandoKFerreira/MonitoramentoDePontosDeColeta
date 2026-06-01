package com.monitoramento_agua.App;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class MonitoramentoRunner implements CommandLineRunner {

    private final menuConsole menuConsole;

    public MonitoramentoRunner(menuConsole menuConsole) {
        this.menuConsole = menuConsole;
    }

    @Override
    public void run(String... args) throws Exception {
        menuConsole.executar();
    }
}
