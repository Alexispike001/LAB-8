import java.awt.*;  
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

// ------------------ MODELO ------------------
class Tarea {
    private int id;
    private String nombre;
    private boolean completada;

    public Tarea(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.completada = false;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public boolean isCompletada() { return completada; }
    public void setCompletada(boolean completada) { this.completada = completada; }

    @Override
    public String toString() {
        return id + " - " + nombre + (completada ? " ✔" : "");
    }
}

class GestorTareas {
    private List<Tarea> tareas = new ArrayList<>();
    private int contadorId = 1;

    public void agregarTarea(String nombre) {
        tareas.add(new Tarea(contadorId++, nombre));
    }

    public void eliminarTarea(int id) {
        tareas.removeIf(t -> t.getId() == id);
    }

    public List<Tarea> getTareas() {
        return tareas;
    }
}

// ------------------ VISTA ------------------
class TareaView extends JFrame {
    private JTextField txtNombre;
    private JButton btnAgregar, btnEliminar;
    private DefaultListModel<String> listaModel;
    private JList<String> listaTareas;

    public TareaView() {
        setTitle("Gestor de Tareas");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel panelSuperior = new JPanel();
        txtNombre = new JTextField(15);
        btnAgregar = new JButton("Agregar");
        panelSuperior.add(new JLabel("Tarea:"));
        panelSuperior.add(txtNombre);
        panelSuperior.add(btnAgregar);

        listaModel = new DefaultListModel<>();
        listaTareas = new JList<>(listaModel);
        JScrollPane scrollPane = new JScrollPane(listaTareas);

        btnEliminar = new JButton("Eliminar");

        add(panelSuperior, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(btnEliminar, BorderLayout.SOUTH);
    }

    public String getNombreTarea() { return txtNombre.getText(); }
    public void limpiarCampo() { txtNombre.setText(""); }
    public JButton getBtnAgregar() { return btnAgregar; }
    public JButton getBtnEliminar() { return btnEliminar; }
    public JList<String> getListaTareas() { return listaTareas; }
    public DefaultListModel<String> getListaModel() { return listaModel; }
}

// ------------------ CONTROLADOR ------------------
class TareaController {
    private GestorTareas modelo;
    private TareaView vista;

    public TareaController(GestorTareas modelo, TareaView vista) {
        this.modelo = modelo;
        this.vista = vista;

        vista.getBtnAgregar().addActionListener(e -> {
            String nombre = vista.getNombreTarea().trim();
            if (!nombre.isEmpty()) {
                modelo.agregarTarea(nombre);
                actualizarVista();
                vista.limpiarCampo();
            } else {
                JOptionPane.showMessageDialog(vista, "Ingrese un nombre de tarea.");
            }
        });

        vista.getBtnEliminar().addActionListener(e -> {
            int indice = vista.getListaTareas().getSelectedIndex();
            if (indice != -1) {
                int id = modelo.getTareas().get(indice).getId();
                modelo.eliminarTarea(id);
                actualizarVista();
            } else {
                JOptionPane.showMessageDialog(vista, "Seleccione una tarea para eliminar.");
            }
        });
    }

    public void actualizarVista() {
        vista.getListaModel().clear();
        for (Tarea tarea : modelo.getTareas()) {
            vista.getListaModel().addElement(tarea.toString());
        }
    }
}

// ------------------ MAIN ------------------
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GestorTareas modelo = new GestorTareas();
            TareaView vista = new TareaView();
            new TareaController(modelo, vista);
            vista.setVisible(true);
        });
    }
}
