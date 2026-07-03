package one.digitalinovation;

import one.digitalinovation.facade.Facade;
import one.digitalinovation.gof.strategy.*;
import one.digitalinovation.got.singleton.SingletonEager;
import one.digitalinovation.got.singleton.SingletonLazy;
import one.digitalinovation.got.singleton.SingletonLazyHolder;

public class Test {

    public static void main(String[] args) {

        // Testes relacionados ao Design Pattern Singleton:

        SingletonLazy lazy = SingletonLazy.GetInstancia();
        System.out.println(lazy);
        lazy = SingletonLazy.GetInstancia();
        System.out.println(lazy);

        SingletonEager eager = SingletonEager.GetInstancia();
        System.out.println(eager);
        eager = SingletonEager.GetInstancia();
        System.out.println(eager);

        SingletonLazyHolder holder = SingletonLazyHolder.GetInstancia();
        System.out.println(holder);
        holder = SingletonLazyHolder.GetInstancia();
        System.out.println(holder);

        // Strategy

        Comportamento normal = new ComportamentoNormal();
        Comportamento defensivo = new ComportamentoDefensivo();
        Comportamento agressivo = new ComportamentoAgressivo();

        Robo robo = new Robo();
        robo.setComportamento(normal);
        robo.mover();
        robo.mover();
        robo.setComportamento(defensivo);
        robo.mover();
        robo.setComportamento(agressivo);
        robo.mover();
        robo.mover();
        robo.mover();

        // Facade

        Facade facade = new Facade();
        facade.migrarCliente("Antonio" , "14801788");


    }
}
