module springboot {

    requires cashking.core;
    requires cashking.persistance;

    requires java.net.http;
    requires spring.web;
    requires spring.beans;
    requires spring.boot;
    requires spring.context;
    requires spring.boot.autoconfigure;
    requires spring.webmvc;
    requires com.fasterxml.jackson.databind;

    opens cashking.springboot to spring.web, spring.beans, spring.context; 
}
