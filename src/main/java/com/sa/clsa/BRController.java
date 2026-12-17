package com.sa.clsa;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BRController {

    BooksRepository brepo;

    RetvalsRepository rrepo;

    public BRController(BooksRepository brepo, RetvalsRepository rrepo) {

        this.brepo = brepo;

        this.rrepo = rrepo;

    }

    @GetMapping("/send")
    public Retvals sendVal() {

        int id = 1001;

        int ida = 1;

        Retvals r = new Retvals();

        Books b = brepo.findById(id).get();

        Retvals rv = rrepo.findById(ida).get();

        String aa = b.toString();

        rv.setValsent(aa);
        rv.setSname("service");
        rrepo.save(rv);
        r=rv;
        return r;

    }

}