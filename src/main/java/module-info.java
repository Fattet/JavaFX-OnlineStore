module h2cn.javafxh2cn {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.dlsc.formsfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires java.sql;
    requires java.persistence;
    requires org.hibernate.orm.core;

    opens h2cn.javafxh2cn to javafx.fxml;
    exports h2cn.javafxh2cn;
}