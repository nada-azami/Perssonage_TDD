package com.pantxi.Perssonage;

import static org.assertj.core.api.Assertions.assertThat;


class PersonnageTest {

    void nord_tourner1_vers_est(){

        Personnage P = new Perssonage();

        String result =P.tourner(1);
        assertThat(result).isEqualsTo(EST);

}