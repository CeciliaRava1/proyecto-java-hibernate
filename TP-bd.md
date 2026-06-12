https://github.com/CeciliaRava1/proyecto-java-hibernate

## Requisitos
1. PgAdmin: Gestor bd
2. PosgreSQL: Base de datos
3. Maven: Gestor de dependencias
4. Eclipse: Editor de codigo

## Pasos
PgAdmin: Crear base de datos "proyectodb" 
Eclipse: 
1. Crear proyecto Maven
	1. File -> New -> Project -> Maven Project
	2. "Create a simple project (skip archetype selection)"
	3. Group Id (com.proyecto) y Artifact Id (proyecto-hibernate)

2. Crear Archivo pom.xml en la raiz del proyecto. Configuracion de dependencias
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>com.proyecto</groupId>
    <artifactId>proyecto-hibernate</artifactId>
    <version>1.0-SNAPSHOT</version>

    <properties>
        <maven.compiler.source>17</maven.compiler.source>
        <maven.compiler.target>17</maven.compiler.target>
    </properties>

    <dependencies>
    	<properties>
    		<maven.compiler.source>17</maven.compiler.source>
    		<maven.compiler.target>17</maven.compiler.target>
    		<project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
		</properties>
    
        <dependency>
            <groupId>org.hibernate.orm</groupId>
            <artifactId>hibernate-core</artifactId>
            <version>6.4.4.Final</version>
        </dependency>

        <dependency>
            <groupId>org.postgresql</groupId>
            <artifactId>postgresql</artifactId>
            <version>42.7.2</version>
        </dependency>
    </dependencies>

</project>

3. Crear archivo configuracion src/main/resources/hibernate.cfg.xml
Cambiar usuario, clave y puerto por valores reales de pgAdmin
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE hibernate-configuration PUBLIC
        "-//Hibernate/Hibernate Configuration DTD 3.0//EN"
        "http://www.hibernate.org/dtd/hibernate-configuration-3.0.dtd">

<hibernate-configuration>
    <session-factory>
        <property name="hibernate.connection.driver_class">org.postgresql.Driver</property>
        <property name="hibernate.connection.url">jdbc:postgresql://localhost:5432/proyectodb</property>
        <property name="hibernate.connection.username">administrador</property>
        <property name="hibernate.connection.password">admin</property>

        <property name="hibernate.dialect">org.hibernate.dialect.PostgreSQLDialect</property>

        <property name="hibernate.hbm2ddl.auto">update</property>

        <property name="hibernate.show_sql">true</property>
        <property name="hibernate.format_sql">true</property>

        <mapping class="com.modelo.Provincia"/>

    </session-factory>
</hibernate-configuration>


4. Crear paquete com..model en src/main/java
5. En este paquete, crear las clases
![[Screenshot from 2026-06-12 14-09-55 1.png]]
6. Ejecutar Main.java

### Prueba de cambios en tiempo real

#### Agregado de columnas
(COMPLETAR)
#### Insercion de registros
(COMPLETAR)
#### Eliminacion de registros
(COMPLETAR)
        