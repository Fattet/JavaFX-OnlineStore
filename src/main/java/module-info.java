module h2cn.javafxh2cn {
    requires javafx.controls;
    requires javafx.fxml;


    requires com.dlsc.formsfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires java.sql;
    requires java.persistence;
    requires org.hibernate.orm.core;
    opens model to org.hibernate.orm.core;

    opens view to javafx.fxml;
    opens controller to javafx.fxml;
    exports view;
    exports controller;
}