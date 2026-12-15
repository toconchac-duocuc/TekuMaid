package com.example.tekumaid;

import com.example.tekumaid.controller.DatabaseConnection;
import com.example.tekumaid.model.*;
import javafx.application.Application;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class HelloApplication extends Application {

    // Login y Tienda ----------------------
    @Override
    public void start(Stage stage) {

        Label lblAdmin = new Label("------- Administrador -------");
        Label lblUsuario = new Label("Usuario");
        TextField txtUsuario = new TextField();

        Label lblPassword = new Label("Contraseña");
        PasswordField txtPassword = new PasswordField();

        Button btnLogin = new Button("Iniciar sesión");
        Label lblMensaje = new Label();

        btnLogin.setOnAction(event -> {
            try (Connection con = DatabaseConnection.getConnection()) {
                String sql = "select * from Usuario where nombre = ? and PASSWORD = ?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, txtUsuario.getText());
                pst.setString(2, txtPassword.getText());
                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    stage.close();
                    abrirForm();
                } else {
                    lblMensaje.setText("Usuario o contraseña incorrectos");
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
        });

        VBox boxLogin = new VBox(10,
                lblAdmin,
                lblUsuario,
                txtUsuario,
                lblPassword,
                txtPassword,
                btnLogin,
                lblMensaje);
        boxLogin.setPadding(new Insets(20));
        boxLogin.setAlignment(Pos.CENTER);
        boxLogin.setPrefWidth(280);

        Label lblCliente = new Label("Cliente");
        Button btnTienda = new Button("Acceder a tienda");

        btnTienda.setOnAction(event -> {
            stage.close();
            abrirTienda();
        });

        VBox boxTienda = new VBox(10, lblCliente, btnTienda);
        boxTienda.setPadding(new Insets(20));
        boxTienda.setAlignment(Pos.CENTER);
        boxTienda.setPrefWidth(280);

        HBox root = new HBox(boxLogin, boxTienda);
        stage.setScene(new Scene(root, 560, 300));
        stage.setTitle("Tekumaid");
        stage.show();
    }

    // INVENTARIO ----------------------
    private void abrirForm() {
        Stage stage = new Stage();

        ObservableList<Producto> listaProductos = FXCollections.observableArrayList();
        TableView<Producto> tablaProductos = new TableView<>();

        TableColumn<Producto, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getId()));

        TableColumn<Producto, String> colTipo = new TableColumn<>("Tipo");
        colTipo.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getTipo()));

        TableColumn<Producto, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getNombre()));

        TableColumn<Producto, String> colMarca = new TableColumn<>("Marca");
        colMarca.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getMarca()));

        TableColumn<Producto, Integer> colPrecio = new TableColumn<>("Precio");
        colPrecio.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getPrecio()));

        TableColumn<Producto, Integer> colStock = new TableColumn<>("Stock");
        colStock.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getStock()));

        TableColumn<Producto, String> colDetalle = new TableColumn<>("Detalle");
        colDetalle.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().obtenerDetalle()));

        tablaProductos.getColumns().addAll(
                colId,
                colTipo,
                colNombre,
                colMarca,
                colPrecio,
                colStock,
                colDetalle);

        tablaProductos.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tablaProductos.setItems(listaProductos);

        cargarTabla(listaProductos);

        Label lblId = new Label("ID");
        TextField txtId = new TextField();
        txtId.setDisable(true);

        Label lblTipo = new Label("Tipo (CPU, GPU, MoBo, RAM)");
        TextField txtTipo = new TextField();

        Label lblNombre = new Label("Nombre");
        TextField txtNombre = new TextField();

        Label lblMarca = new Label("Marca");
        TextField txtMarca = new TextField();

        Label lblPrecio = new Label("Precio");
        TextField txtPrecio = new TextField();

        Label lblStock = new Label("Stock");
        TextField txtStock = new TextField();

        Label lblExtra = new Label("Dato extra (CPU: socket, GPU: vram, MoBo: chipset, RAM: gb)");
        TextField txtExtra = new TextField();

        Button btnAdd = new Button("Agregar");
        Button btnUpdate = new Button("Actualizar");
        Button btnDelete = new Button("Eliminar");
        Label lblMensaje = new Label();

        VBox boxForm = new VBox(5,
                lblId,
                txtId,
                lblTipo,
                txtTipo,
                lblNombre,
                txtNombre,
                lblMarca,
                txtMarca,
                lblPrecio,
                txtPrecio,
                lblStock,
                txtStock,
                lblExtra,
                txtExtra,
                btnAdd,
                lblMensaje
        );
        boxForm.setPadding(new Insets(35));

        tablaProductos.setOnMouseClicked(event -> {
            Producto p = tablaProductos.getSelectionModel().getSelectedItem();
            if (p != null) {
                txtId.setText(String.valueOf(p.getId()));
                txtNombre.setText(p.getNombre());
                txtMarca.setText(p.getMarca());
                txtPrecio.setText(String.valueOf(p.getPrecio()));
                txtStock.setText(String.valueOf(p.getStock()));

                try (Connection con = DatabaseConnection.getConnection()) {
                    String sql = "select * from Producto where id = ?";
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setString(1, String.valueOf(p.getId()));
                    ResultSet rs = pst.executeQuery();
                    if (rs.next()) {
                        String tipo = rs.getString("tipo");
                        txtTipo.setText(tipo);
                        if (tipo.equals("CPU")) {
                            txtExtra.setText(rs.getString("socket"));
                        } else if (tipo.equals("GPU")) {
                            txtExtra.setText(rs.getString("vram"));
                        } else if (tipo.equals("MoBo")) {
                            txtExtra.setText(rs.getString("chipset"));
                        } else if (tipo.equals("RAM")) {
                            txtExtra.setText(rs.getString("gb"));
                        }
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        });

        //boton agregar
        btnAdd.setOnAction(event -> {
            String columna = "";
            if (txtTipo.getText().equals("CPU")) {
                columna = "socket";
            } else if (txtTipo.getText().equals("GPU")) {
                columna = "vram";
            } else if (txtTipo.getText().equals("MoBo")) {
                columna = "chipset";
            } else if (txtTipo.getText().equals("RAM")) {
                columna = "gb";
            }

            if (columna.equals("")) {
                lblMensaje.setText("Tipo no válido (CPU, GPU, MoBo o RAM)");
            } else {
                try (Connection con = DatabaseConnection.getConnection()) {
                    String sql = "insert into Producto(nombre, marca, precio, stock, tipo, " + columna + ") values(?, ?, ?, ?, ?, ?)";
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setString(1, txtNombre.getText());
                    pst.setString(2, txtMarca.getText());
                    pst.setString(3, txtPrecio.getText());
                    pst.setString(4, txtStock.getText());
                    pst.setString(5, txtTipo.getText());
                    pst.setString(6, txtExtra.getText());
                    pst.executeUpdate();

                    cargarTabla(listaProductos);
                    txtId.setText("");
                    txtTipo.setText("");
                    txtNombre.setText("");
                    txtMarca.setText("");
                    txtPrecio.setText("");
                    txtStock.setText("");
                    txtExtra.setText("");
                    lblMensaje.setText("Producto agregado");
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        });
         // boton actualizar
        btnUpdate.setOnAction(event -> {
            String columna = "";
            if (txtTipo.getText().equals("CPU")) {
                columna = "socket";
            } else if (txtTipo.getText().equals("GPU")) {
                columna = "vram";
            } else if (txtTipo.getText().equals("MoBo")) {
                columna = "chipset";
            } else if (txtTipo.getText().equals("RAM")) {
                columna = "gb";
            }

            if (columna.equals("")) {
                lblMensaje.setText("Tipo no válido (CPU, GPU, MoBo o RAM)");
            } else {
                try (Connection con = DatabaseConnection.getConnection()) {
                    String sql = "update Producto set nombre = ?, marca = ?, precio = ?, stock = ?, tipo = ?, " + columna + " = ? where id = ?";
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setString(1, txtNombre.getText());
                    pst.setString(2, txtMarca.getText());
                    pst.setString(3, txtPrecio.getText());
                    pst.setString(4, txtStock.getText());
                    pst.setString(5, txtTipo.getText());
                    pst.setString(6, txtExtra.getText());
                    pst.setString(7, txtId.getText());
                    pst.executeUpdate();

                    cargarTabla(listaProductos);
                    txtId.setText("");
                    txtTipo.setText("");
                    txtNombre.setText("");
                    txtMarca.setText("");
                    txtPrecio.setText("");
                    txtStock.setText("");
                    txtExtra.setText("");
                    lblMensaje.setText("Producto actualizado");
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        });

        //boton borrar
        btnDelete.setOnAction(event -> {
            try (Connection con = DatabaseConnection.getConnection()) {
                String sql = "delete from Producto where id = ?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, txtId.getText());
                pst.executeUpdate();

                cargarTabla(listaProductos);
                lblMensaje.setText("Producto eliminado");
            } catch (SQLException e) {
                System.out.println("Error");
            }
        });

        HBox boxBotones = new HBox(30, btnUpdate, btnDelete);
        boxBotones.setPadding(new Insets(20));
        VBox container = new VBox(10, tablaProductos, boxBotones);
        HBox root = new HBox(container, boxForm);
        Scene scene = new Scene(root, 1000, 500);
        stage.setTitle("Tekumaid - Inventario");
        stage.setScene(scene);
        stage.show();
    }

    private void cargarTabla(ObservableList<Producto> listaProductos) {
        listaProductos.clear();
        try (Connection con = DatabaseConnection.getConnection()) {
            String sql = "select * from Producto";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                String tipo = rs.getString("tipo");
                if (tipo.equals("CPU")) {
                    listaProductos.add(new CPU(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("marca"),
                            rs.getInt("precio"),
                            rs.getInt("stock"),
                            rs.getString("socket")
                    ));
                } else if (tipo.equals("GPU")) {
                    listaProductos.add(new GPU(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("marca"),
                            rs.getInt("precio"),
                            rs.getInt("stock"),
                            rs.getInt("vram")
                    ));
                } else if (tipo.equals("MoBo")) {
                    listaProductos.add(new MoBo(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("marca"),
                            rs.getInt("precio"),
                            rs.getInt("stock"),
                            rs.getString("chipset")
                    ));
                } else if (tipo.equals("RAM")) {
                    listaProductos.add(new RAM(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("marca"),
                            rs.getInt("precio"),
                            rs.getInt("stock"),
                            rs.getInt("gb")
                    ));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error");
        }
    }

    // TIENDA CON CARRITO ------------------------
    private void abrirTienda() {
        Stage stage = new Stage();

        ObservableList<Producto> listaProductos = FXCollections.observableArrayList();
        ObservableList<Carrito> carrito = FXCollections.observableArrayList();

        TableView<Producto> tablaProductos = new TableView<>();

        TableColumn<Producto, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getId()));

        TableColumn<Producto, String> colTipo = new TableColumn<>("Tipo");
        colTipo.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getTipo()));

        TableColumn<Producto, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getNombre()));

        TableColumn<Producto, Integer> colPrecio = new TableColumn<>("Precio");
        colPrecio.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getPrecio()));

        TableColumn<Producto, Integer> colStock = new TableColumn<>("Stock");
        colStock.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getStock()));

        TableColumn<Producto, String> colDetalle = new TableColumn<>("Detalle");
        colDetalle.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().obtenerDetalle()));

        tablaProductos.getColumns().addAll(colId, colTipo, colNombre, colPrecio, colStock, colDetalle);
        tablaProductos.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tablaProductos.setItems(listaProductos);
        cargarTabla(listaProductos);

        TableView<Carrito> tablaCarrito = new TableView<>();

        TableColumn<Carrito, String> colCarNombre = new TableColumn<>("Producto");
        colCarNombre.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getProducto().getNombre()));

        TableColumn<Carrito, Integer> colCarCantidad = new TableColumn<>("Cantidad");
        colCarCantidad.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getCantidad()));

        TableColumn<Carrito, Integer> colCarSubtotal = new TableColumn<>("Subtotal");
        colCarSubtotal.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getSubtotal()));

        tablaCarrito.getColumns().addAll(colCarNombre, colCarCantidad, colCarSubtotal);
        tablaCarrito.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tablaCarrito.setItems(carrito);

        Label lblCantidad = new Label("Cantidad");
        TextField txtCantidad = new TextField("1");
        Button btnAgregar = new Button("Agregar al carrito");
        Button btnQuitar = new Button("Quitar del carrito");
        Button btnComprar = new Button("Realizar compra");
        Label lblTotal = new Label("Total: $0");
        Label lblMensaje = new Label();

        //boton agregar
        btnAgregar.setOnAction(event -> {
            Producto p = tablaProductos.getSelectionModel().getSelectedItem();
            if (p == null) {
                lblMensaje.setText("Selecciona un producto de la tabla");
            } else {
                try {
                    int cantidad = Integer.parseInt(txtCantidad.getText());

                    // cuántas unidades de este producto ya están en el carrito
                    int enCarrito = 0;
                    for (Carrito item : carrito) {
                        if (item.getProducto().getId() == p.getId()) {
                            enCarrito = enCarrito + item.getCantidad();
                        }
                    }

                    if (cantidad <= 0) {
                        lblMensaje.setText("La cantidad debe ser mayor a 0");
                    } else if (!p.hayStock(cantidad + enCarrito)) {
                        lblMensaje.setText("Stock insuficiente");
                    } else {
                        carrito.add(new Carrito(p, cantidad));
                        actualizarTotal(carrito, lblTotal);
                        lblMensaje.setText("Producto agregado al carrito");
                    }
                } catch (NumberFormatException e) {
                    lblMensaje.setText("La cantidad debe ser un número");
                }
            }
        });

        //boton quitar
        btnQuitar.setOnAction(event -> {
            Carrito seleccionado = tablaCarrito.getSelectionModel().getSelectedItem();
            if (seleccionado == null) {
                lblMensaje.setText("Selecciona una línea del carrito");
            } else {
                carrito.remove(seleccionado);
                actualizarTotal(carrito, lblTotal);
            }
        });

        //boton compra
        btnComprar.setOnAction(event -> {
            if (carrito.isEmpty()) {
                lblMensaje.setText("El carrito está vacío");
            } else {
                try (Connection con = DatabaseConnection.getConnection()) {
                    String sql = "update Producto set stock = stock - ? where id = ?";
                    PreparedStatement pst = con.prepareStatement(sql);
                    for (Carrito item : carrito) {
                        pst.setString(1, String.valueOf(item.getCantidad()));
                        pst.setString(2, String.valueOf(item.getProducto().getId()));
                        pst.executeUpdate();
                    }

                    carrito.clear();
                    cargarTabla(listaProductos);
                    actualizarTotal(carrito, lblTotal);
                    lblMensaje.setText("Compra realizada");
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        });

        HBox boxAgregar = new HBox(10, lblCantidad, txtCantidad, btnAgregar);
        boxAgregar.setPadding(new Insets(10));
        VBox boxIzquierda = new VBox(10, tablaProductos, boxAgregar);

        HBox boxBotones = new HBox(10, btnQuitar, btnComprar);
        VBox boxDerecha = new VBox(10, tablaCarrito, lblTotal, boxBotones, lblMensaje);
        boxDerecha.setPadding(new Insets(10));

        HBox root = new HBox(boxIzquierda, boxDerecha);
        stage.setTitle("Tekumaid - Tienda");
        stage.setScene(new Scene(root, 800, 500));
        stage.show();
    }

    private void actualizarTotal(ObservableList<Carrito> carrito, Label lblTotal) {
        int total = 0;
        for (Carrito item : carrito) {
            total = total + item.getSubtotal();
        }
        lblTotal.setText("Total: $" + total);
    }
}