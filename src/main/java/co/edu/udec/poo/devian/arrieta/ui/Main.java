package co.edu.udec.poo.devian.arrieta.ui;

import co.edu.udec.poo.devian.arrieta.domain.model.*;
import co.edu.udec.poo.devian.arrieta.domain.service.ConsultasEmpleados;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    Scanner sc = new Scanner(System.in);
    List<Empleado> empleados = new ArrayList<Empleado>();
    List<Deduccion> deduccionesDeLey = new ArrayList<Deduccion>();
    ConsultasEmpleados consultas;

    final String[] MESES = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};
    final int[] ANIOS = {2025, 2026, 2027};
    final String[] TIPOS_NOVEDAD = {"NOCTURNIDAD", "FESTIVO", "PREMIO", "REEMBOLSO"};
    final String[] TIPOS_EVENTO = {"ADELANTO", "PRESTAMO", "SEGURO", "BENEFICIO", "CAPACITACION", "PROYECTO", "INVESTIGACION", "SOLICITUD_JORNADA", "PENALIZACION"};
    final int IMPORTE_MAXIMO = 10000000;
    final String[] NOMBRES_CONSULTAS = {
            "Empleados con el salario base mas alto",
            "Empleados con bonificacion por antiguedad",
            "Empleados con aumento salarial en el ultimo trimestre",
            "Empleados en un cargo de jefatura o gerencia",
            "Empleados con compensacion por turnos nocturnos o festivos",
            "Empleados promovidos en los ultimos seis meses",
            "Empleados con adelantos de sueldo o prestamos",
            "Empleados con premios o incentivos por desempeno",
            "Empleados con descuentos por errores administrativos",
            "Empleados con reembolsos por viajes de negocios",
            "Empleados con seguro de salud o de vida",
            "Empleados con capacitacion financiada",
            "Empleados en proyectos especiales con compensacion",
            "Empleados proximos a jubilarse",
            "Empleados con cambio salarial por legislacion",
            "Empleados transferidos a otra sede",
            "Empleados con beneficios adicionales",
            "Empleados con investigaciones internas",
            "Empleados que solicitaron cambio de jornada",
            "Empleados en periodo de prueba"};


    // PROGRAMA PRINCIPAL
    public static void main(String[] args){
        Main app = new Main();
        app.iniciar();
    }


    public void iniciar(){
        cargarDatosDePrueba();
        consultas = new ConsultasEmpleados(empleados);
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n SISTEMA DE NOMINA"
                    + "\n1. Ver empleados"
                    + "\n2. Generar nomina"
                    + "\n3. Ver nominas emitidas"
                    + "\n4. Registrar evento laboral"
                    + "\n5. Consultas"
                    + "\n0. Salir"
            );
            opcion = leerNumero("Elige una opcion ", 0, 5);

            switch (opcion) {
                case 1:
                    verEmpleados();
                    break;
                case 2:
                    generarNomina();
                    break;
                case 3:
                    verNominas();
                    break;
                case 4:
                    registrarEvento();
                    break;
                case 5:
                    menuConsultas();
                    break;
            }
        }

        System.out.println("Hasta luego, gracias por usar el programa");
    }

    // metodo que solo acepta numeros dentro del rango permitido
    int leerNumero(String mensaje, int minimo, int maximo){
        while (true) {
            System.out.print(mensaje + " (" + minimo + "-" + maximo + "): ");
            String texto = sc.nextLine().trim();

            try {
                int numero = Integer.parseInt(texto);
                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }
            }
            catch (NumberFormatException e) {
                // si lo digitado no es un numero se vuelve a pedir
            }
            System.out.println("Opcion no valida, escribe solo un numero entre " + minimo + " y " + maximo + ".");
        }
    }

    // Muestra una lista numerada y devuelve la posicion elegida (0, 1, 2...) o -1 si elige la opcion 0
    int elegirDeLista(String titulo, String[] opciones, String textoCero){

        String texto = "\n" + titulo;

        for(int i=0;i<opciones.length;i++){
            texto = texto + "\n" + (i + 1) + ". " + opciones[i];
        }

        texto = texto + "\n0. " + textoCero;
        System.out.println(texto);
        return leerNumero("Elige una opcion", 0, opciones.length) - 1;
    }

    Empleado elegirEmpleado(){
        String[] nombres = new String[empleados.size()];

        for (int i = 0; i < empleados.size(); i++) {
            nombres[i] = empleados.get(i).getNombre() + " " + empleados.get(i).getApellidos();
        }

        int posicion = elegirDeLista("EMPLEADOS:", nombres, "Volver");

        if (posicion == -1) {
            return null;
        }
        return empleados.get(posicion);
    }

    String dinero(double valor){
        return String.format("$ %,.2f", valor);
    }

    String linea(String texto, double valor){
        return String.format("  %-36s %16s", texto, dinero(valor));
    }


    // 1. VER EMPLEADOS -------------------------------------------------------------------------
    void verEmpleados(){
        Empleado e = elegirEmpleado();

        if (e == null) return;
        LocalDate hoy = LocalDate.now();

        String texto = "\n" + e.getNombre().toUpperCase() + " " + e.getApellidos().toUpperCase()
                + "\nID: " + e.getNumeroId() + " | Telefono: " + e.getTelefono()
                + "\nDireccion: " + e.getDireccion() + " | Cuenta: " + e.getNumeroCuenta()
                + "\nEdad: " + Period.between(e.getFechaNacimiento(), hoy).getYears()
                + " anios | Antiguedad: " + e.calcularAntiguedadEmpleado() + " anios";

        texto = texto + "\n\nCONTRATOS:"
                + "\n  ID | VIGENCIA | CATEGORIA | PUESTO | SEDE | JORNADA | PRUEBA    1| ESTADO";

        for (Contrato c : e.getContratos()){
            String baja = "Indefinido";

            if (c.getFechaBaja() != null){
                baja = c.getFechaBaja().toString();
            }

            String estado = "Terminado";

            if (c.estaVigente(hoy)){
                estado = "Vigente";
            }

            String prueba = "no";

            if (c.getEnPeriodoPrueba() == true) {
                prueba = "si";
            }

            texto = texto + "\n  #" + c.getIdContrato() + " | " + c.getFechaAlta() + " a " + baja
                    + " | " + c.getCategoria().getNombreCategoria()
                    + " | " + c.getPuestoDestino().getNombrePuesto()
                    + " | " + c.getSedeTrabajo()
                    + " | jornada " + c.getPorcentajeJornadaLaboral() + "%"
                    + " | prueba: " + prueba
                    + " | " + estado;
        }

        texto = texto + "\n\nCARGOS:"
                + "\n  CARGO | DESDE a HASTA";;

        if (e.getOcupaciones().isEmpty()) {
            texto = texto + "\n  (ninguno)";
        }
        for (OcupacionCargo o : e.getOcupaciones()){
            String fin = "actualmente";

            if (o.getFechaFin() != null) {
                fin = o.getFechaFin().toString();
            }
            texto = texto + "\n  " + o.getCargo().getNombre() + " | " + o.getFechaInicio() + " a " + fin;
        }

        texto = texto + "\n\nHISTORIAL SALARIAL:"
                + "\n  FECHA | MOTIVO | SALARIO ANTERIOR -> SALARIO NUEVO";

        if (e.getHistorial().isEmpty()) {
            texto = texto + "\n  (sin cambios)";
        }

        for (HistorialSalarial h : e.getHistorial()) {
            texto = texto + "\n  " + h.getFechaCambioSalarial() + " | " + h.getMotivoCambioSalarial()
                    + " | " + dinero(h.getSalarioAnterior()) + " -> " + dinero(h.getSalarioNuevo());
        }

        texto = texto + "\n\nEVENTOS LABORALES:"
                + "\n  FECHA | TIPO | DESCRIPCION | IMPORTE | ESTADO";

        if (e.getEventos().isEmpty()) {
            texto = texto + "\n  (ninguno)";
        }
        for (EventoLaboral ev : e.getEventos()) {
            texto = texto + "\n  " + ev.getFecha() + " | " + ev.getTipo() + " | " + ev.getDescripcion()
                    + " | " + dinero(ev.getImporte()) + " | " + ev.getEstado();
        }
        texto = texto + "\n\nNominas emitidas: " + e.getNominas().size();

        System.out.println(texto);
    }

    // 2. GENERAR NOMINA ----------------------------------------------------------------------------
    void generarNomina(){
        Empleado e = elegirEmpleado();

        if (e == null) {
            return;
        }
        int posMes = elegirDeLista("MES DE LA NOMINA:", MESES, "Cancelar");
        if (posMes == -1) {
            return;
        }

        String[] textosAnios = new String[ANIOS.length];
        for (int i = 0; i < ANIOS.length; i++) {
            textosAnios[i] = String.valueOf(ANIOS[i]);
        }

        int posAnio = elegirDeLista("AÑO DE LA NOMINA:", textosAnios, "Cancelar");
        if (posAnio == -1) {
            return;
        }
        int mes = posMes + 1;
        int anio = ANIOS[posAnio];

        for (Nomina existente : e.getNominas()) {
            if (existente.getMesNomina() == mes && existente.getAnioNomina() == anio) {
                System.out.println("\nYa existe una nomina de " + MESES[posMes] + " " + anio + " para este empleado.");
                return;
            }
        }

        LocalDate finDeMes = LocalDate.of(anio, mes, 1);
        finDeMes = finDeMes.withDayOfMonth(finDeMes.lengthOfMonth());

        Contrato actual = e.obtenerContratoActual(finDeMes);
        if (actual == null) {
            System.out.println("\nEl empleado no tiene contrato vigente en " + MESES[posMes] + " " + anio + ".");
            return;
        }

        Nomina nomina = new Nomina(mes, anio);


        // Sueldo base (suma de los contratos vigentes segun su jornada)
        PercepcionSueldoBase sueldo = new PercepcionSueldoBase("Sueldo base");
        sueldo.calcular(e.calcularSueldoBaseActual(finDeMes));
        nomina.agregarPercepcion(sueldo);

        // Complementos del puesto (segun la jornada de cada contrato vigente)
        for (Contrato c : e.getContratos()) {
            if (c.estaVigente(finDeMes)) {
                for (ComplementoSalarial comp : c.getPuestoDestino().getComplementos()) {
                    PercepcionComplemento pc = new PercepcionComplemento(comp.getNombre(), "PUESTO");
                    pc.calcular(comp.getImporte() * c.getPorcentajeJornadaLaboral() / 100);
                    nomina.agregarPercepcion(pc);
                }
            }
        }

        // Trienios
        int trienios = e.calcularNumTrienios(finDeMes);
        if (trienios > 0) {
            PercepcionTrienio pt = new PercepcionTrienio("Trienios (" + trienios + ")", trienios);
            pt.calcular(actual.getCategoria().getImporteTrienio());
            nomina.agregarPercepcion(pt);
        }

        // Complemento por cargo, prorrateado por los dias ocupados en el mes
        for (OcupacionCargo o : e.getOcupaciones()) {
            double valor = o.calcularComplementoEnMes(mes, anio);
            if (valor > 0) {
                PercepcionComplemento pc = new PercepcionComplemento("Cargo: " + o.getCargo().getNombre(), "CARGO");
                pc.calcular(valor);
                nomina.agregarPercepcion(pc);
            }
        }

        // Eventos aprobados del mes: proyectos suman; adelantos, prestamos y penalizaciones restan
        List<Deduccion> deduccionesDelMes = new ArrayList<Deduccion>(deduccionesDeLey);
        for (EventoLaboral ev : e.getEventos()) {
            boolean esDelMes = ev.getFecha().getMonthValue() == mes && ev.getFecha().getYear() == anio;
            if (esDelMes && ev.getEstado().equals("Aprobado") && ev.getImporte() > 0) {
                if (ev.getTipo().equals("PROYECTO")) {
                    PercepcionNovedad pn = new PercepcionNovedad("Compensacion por proyecto", "PROYECTO",
                            ev.getFecha(), ev.getDescripcion());
                    pn.calcular(ev.getImporte());
                    nomina.agregarPercepcion(pn);
                } else if (ev.getTipo().equals("ADELANTO") || ev.getTipo().equals("PRESTAMO")
                        || ev.getTipo().equals("PENALIZACION")) {
                    deduccionesDelMes.add(new DeduccionPorMonto(ev.getTipo() + ": " + ev.getDescripcion(),
                            ev.getImporte()));
                }
            }
        }

        // Novedades que el usuario quiera agregar (nocturnidad, festivos, premios, reembolsos)
        int posNovedad = elegirDeLista("AGREGAR UNA NOVEDAD A LA NOMINA:", TIPOS_NOVEDAD, "Continuar sin agregar mas");
        while (posNovedad != -1) {
            int importe = leerNumero("Importe de la novedad", 1, IMPORTE_MAXIMO);
            String tipo = TIPOS_NOVEDAD[posNovedad];
            PercepcionNovedad pn = new PercepcionNovedad(tipo, tipo, finDeMes, "Registrada al generar la nomina");
            pn.calcular(importe);
            nomina.agregarPercepcion(pn);
            System.out.println("Novedad agregada: " + tipo + " " + dinero(importe));
            posNovedad = elegirDeLista("AGREGAR OTRA NOVEDAD:", TIPOS_NOVEDAD, "Continuar sin agregar mas");
        }

        // Deducciones
        for (Deduccion d : deduccionesDelMes) {
            nomina.agregarDeduccion(new DetalleDeduccion(d));
        }
        nomina.generarNomina();

        imprimirNomina(e, nomina);

        if (nomina.getLiquidoAPagar() < 0) {
            System.out.println("\nEl liquido es negativo. La nomina no se puede emitir y se descarta.");
            return;
        }

        String[] decision = {"Aprobar y emitir"};
        int op = elegirDeLista("REVISION DE LA NOMINA:", decision, "Descartar");
        if (op == 0) {
            nomina.aprobar();
            nomina.emitir(LocalDate.now());
            e.agregarNomina(nomina);
            System.out.println("\nNomina emitida y guardada.");
        }
        else {
            System.out.println("\nNomina descartada.");
        }
    }

    void imprimirNomina(Empleado e, Nomina n){
        String texto = "\nNOMINA " + MESES[n.getMesNomina() - 1].toUpperCase() + " " + n.getAnioNomina()
                + "\nEmpleado: " + e.getNombre() + " " + e.getApellidos() + " (ID " + e.getNumeroId() + ")"
                + "\nCuenta: " + e.getNumeroCuenta() + " | Estado: " + n.getEstado();
        if (n.getFechaEmision() != null) {
            texto = texto + "\nFecha de emision: " + n.getFechaEmision();
        }
        texto = texto + "\n\nPERCEPCIONES";
        for (PercepcionSalarial p : n.getPercepciones()) {
            texto = texto + "\n" + linea(p.getDescripcion(), p.getImporte());
        }
        texto = texto + "\n" + linea("TOTAL PERCEPCIONES", n.calcularTotalPercepciones());
        texto = texto + "\n\nDEDUCCIONES";
        for (DetalleDeduccion d : n.getDeducciones()) {
            texto = texto + "\n" + linea(d.getDeduccion().getNombre(), d.getImporte());
        }
        texto = texto + "\n" + linea("TOTAL DEDUCCIONES", n.calcularTotalDeducciones());
        texto = texto + "\n\n" + linea("LIQUIDO A PAGAR", n.getLiquidoAPagar());
        System.out.println(texto);
    }

    // 3. VER NOMINAS EMITIDAS -------------------------------------------------------------------------
    void verNominas(){
        Empleado e = elegirEmpleado();
        if (e == null) {
            return;
        }
        if (e.getNominas().isEmpty()) {
            System.out.println("\nEste empleado aun no tiene nominas emitidas.");
            return;
        }
        String[] textos = new String[e.getNominas().size()];
        for (int i = 0; i < textos.length; i++) {
            Nomina n = e.getNominas().get(i);
            textos[i] = MESES[n.getMesNomina() - 1] + " " + n.getAnioNomina() + " | " + n.getEstado()
                    + " | " + dinero(n.getLiquidoAPagar());
        }
        int pos = elegirDeLista("NOMINAS DE " + e.getNombre().toUpperCase() + ":"
                + "\n   MES AÑO | ESTADO | LIQUIDO A PAGAR", textos, "Volver");

        if (pos != -1) {
            imprimirNomina(e, e.getNominas().get(pos));
        }
    }

    // 4. REGISTRAR EVENTO LABORAL -------------------------------------------------------------------------
    void registrarEvento(){
        Empleado e = elegirEmpleado();
        if (e == null) {
            return;
        }
        int pos = elegirDeLista("TIPO DE EVENTO:", TIPOS_EVENTO, "Cancelar");
        if (pos == -1) return;
        String tipo = TIPOS_EVENTO[pos];
        double importe = 0;
        boolean llevaDinero = tipo.equals("ADELANTO") || tipo.equals("PRESTAMO")
                || tipo.equals("PROYECTO") || tipo.equals("PENALIZACION");
        if (llevaDinero) {
            importe = leerNumero("Importe", 1, IMPORTE_MAXIMO);
        }
        String[] estados = {"Pendiente", "Aprobado"};
        int posEstado = elegirDeLista("ESTADO DEL EVENTO:", estados, "Cancelar");
        if (posEstado == -1) {
            return;
        }
        EventoLaboral ev = new EventoLaboral(tipo, LocalDate.now(), "Registrado desde el menu", importe);
        ev.setEstado(estados[posEstado]);
        e.agregarEvento(ev);
        System.out.println("\nEvento registrado: " + tipo + " | " + ev.getFecha() + " | " + ev.getEstado());
    }

    // 5. CONSULTAS -------------------------------------------------------------------------------------------
    void menuConsultas(){
        int pos = elegirDeLista("CONSULTAS:", NOMBRES_CONSULTAS, "Volver");
        while (pos != -1) {
            List<Empleado> resultado = new ArrayList<Empleado>();

            switch (pos) {
                case 0:
                    resultado = consultas.consultarSalarioBaseMasAlto();
                    break;
                case 1:
                    resultado = consultas.consultarConBonificacionAntiguedad();
                    break;
                case 2:
                    resultado = consultas.consultarConAumentoUltimoTrimestre();
                    break;
                case 3:
                    resultado = consultas.consultarConCargoDeJefatura();
                    break;
                case 4:
                    resultado = consultas.consultarConCompensacionCondicionesEspeciales();
                    break;
                case 5:
                    resultado = consultas.consultarPromovidosUltimosSeisMeses();
                    break;
                case 6:
                    resultado = consultas.consultarConAdelantosOPrestamos();
                    break;
                case 7:
                    resultado = consultas.consultarConPremiosOIncentivos();
                    break;
                case 8:
                    resultado = consultas.consultarConDescuentosPorErrorAdministrativo();
                    break;
                case 9:
                    resultado = consultas.consultarConReembolsosDeViaje();
                    break;
                case 10:
                    resultado = consultas.consultarConSeguros();
                    break;
                case 11:
                    resultado = consultas.consultarConCapacitacion();
                    break;
                case 12:
                    resultado = consultas.consultarConProyectosEspeciales();
                    break;
                case 13:
                    resultado = consultas.consultarProximosAJubilarse();
                    break;
                case 14:
                    resultado = consultas.consultarConCambioPorLegislacion();
                    break;
                case 15:
                    resultado = consultas.consultarTransferidosDeSede();
                    break;
                case 16:
                    resultado = consultas.consultarConBeneficiosAdicionales();
                    break;
                case 17:
                    resultado = consultas.consultarConInvestigaciones();
                    break;
                case 18:
                    resultado = consultas.consultarConSolicitudDeJornada();
                    break;
                case 19:
                    resultado = consultas.consultarEnPeriodoDePrueba();
                    break;
            }
            mostrarResultado(NOMBRES_CONSULTAS[pos], resultado);
            pos = elegirDeLista("CONSULTAS:", NOMBRES_CONSULTAS, "Volver");
        }
    }

    void mostrarResultado(String titulo, List<Empleado> resultado){
        String texto = "\n" + titulo.toUpperCase();

        if (resultado.isEmpty()) {
            texto = texto + "\nNingun empleado cumple esta consulta.";
        }
        for (int i = 0; i < resultado.size(); i++) {
            Empleado e = resultado.get(i);
            texto = texto + "\n" + (i + 1) + ". " + e.getNombre() + " " + e.getApellidos() + " (ID " + e.getNumeroId() + ")";
        }
        System.out.println(texto);
    }

    // DATOS DE PRUEBA
    void cargarDatosDePrueba(){
        CategoriaContractual junior = new CategoriaContractual("Junior", 2500000, 80000, 8);
        CategoriaContractual senior = new CategoriaContractual("Senior", 4500000, 150000, 8);
        CategoriaContractual gerencia = new CategoriaContractual("Gerencia", 7000000, 250000, 6);

        PuestoDestino soporte = new PuestoDestino("Soporte tecnico");
        soporte.agregarComplemento(new ComplementoSalarial("Transporte", 140000, "Todos"));
        PuestoDestino analista = new PuestoDestino("Analista de sistemas");
        analista.agregarComplemento(new ComplementoSalarial("Transporte", 140000, "Todos"));
        analista.agregarComplemento(new ComplementoSalarial("Disponibilidad", 200000, "Turnos de guardia"));
        PuestoDestino direccion = new PuestoDestino("Direccion general");
        direccion.agregarComplemento(new ComplementoSalarial("Transporte", 140000, "Todos"));
        direccion.agregarComplemento(new ComplementoSalarial("Responsabilidad", 500000, "Cargo directivo"));

        Cargo coordinador = new Cargo("Coordinador de area", false, 250000);
        Cargo jefe = new Cargo("Jefe de area", true, 600000);
        Cargo gerente = new Cargo("Gerente general", true, 1200000);

        // Ana: dos contratos con un hueco entre ellos y un cargo que empieza el 20 de noviembre de 2026
        Empleado ana = new Empleado("1001", "Ana", "Perez Gomez", "3001112233",
                "Cra 5 # 10-20, Cartagena", "0011-2233-01", LocalDate.of(1985, 6, 15));
        ana.agregarContrato(new Contrato(1, LocalDate.of(2015, 3, 1), LocalDate.of(2018, 12, 31),
                "Cartagena", 100, false, junior, soporte));
        ana.agregarContrato(new Contrato(2, LocalDate.of(2021, 2, 1), null,
                "Cartagena", 100, false, senior, analista));
        ana.agregarOcupacion(new OcupacionCargo(coordinador, LocalDate.of(2023, 1, 1), LocalDate.of(2024, 6, 30)));
        ana.agregarOcupacion(new OcupacionCargo(jefe, LocalDate.of(2026, 11, 20), null));
        ana.agregarHistorial(new HistorialSalarial(LocalDate.of(2021, 2, 1), 2500000, 4000000, "PROMOCION"));
        ana.agregarHistorial(new HistorialSalarial(LocalDate.of(2026, 10, 1), 4000000, 4500000, "AUMENTO"));
        agregarEvento(ana, "CAPACITACION", LocalDate.of(2026, 9, 10), "Curso de Java", 0, "Aprobado");
        agregarEvento(ana, "PRESTAMO", LocalDate.of(2026, 11, 5), "Prestamo de vivienda", 1000000, "Aprobado");
        agregarEvento(ana, "SEGURO", LocalDate.of(2026, 1, 15), "Seguro de salud", 0, "Aprobado");

        // Luis: dos contratos de medio tiempo al mismo tiempo
        Empleado luis = new Empleado("1002", "Luis", "Rojas Diaz", "3004445566",
                "Calle 8 # 3-15, Barranquilla", "0022-3344-02", LocalDate.of(1990, 1, 20));
        luis.agregarContrato(new Contrato(3, LocalDate.of(2022, 5, 1), null,
                "Cartagena", 50, false, junior, soporte));
        luis.agregarContrato(new Contrato(4, LocalDate.of(2022, 5, 1), null,
                "Barranquilla", 50, false, junior, analista));
        agregarEvento(luis, "PROYECTO", LocalDate.of(2026, 11, 12), "Migracion de sistema", 400000, "Aprobado");
        agregarEvento(luis, "SOLICITUD_JORNADA", LocalDate.of(2026, 10, 20), "Pide reducir jornada", 0, "Pendiente");
        luis.agregarHistorial(new HistorialSalarial(LocalDate.of(2026, 8, 1), 2500000, 4500000, "PROMOCION"));
        agregarEvento(luis, "PENALIZACION", LocalDate.of(2026, 9, 5), "Error administrativo en horas", 50000, "Aprobado");

        // Marta: ingreso reciente, en periodo de prueba
        Empleado marta = new Empleado("1003", "Marta", "Diaz Castro", "3007778899",
                "Av. Pedro de Heredia # 30-40, Cartagena", "0033-4455-03", LocalDate.of(1998, 9, 3));
        marta.agregarContrato(new Contrato(5, LocalDate.of(2026, 9, 1), null,
                "Medellin", 100, true, junior, soporte));
        agregarEvento(marta, "INVESTIGACION", LocalDate.of(2026, 11, 25), "Revision de su nomina", 0, "Pendiente");
        agregarEvento(marta, "ADELANTO", LocalDate.of(2026, 12, 1), "Adelanto de sueldo", 500000, "Pendiente");

        // Carlos: cerca de jubilarse, muchos trienios, traslado de sede
        Empleado carlos = new Empleado("1004", "Carlos", "Gomez Ruiz", "3101234567",
                "Cra 20 # 5-10, Cartagena", "0044-5566-04", LocalDate.of(1963, 4, 8));
        carlos.agregarContrato(new Contrato(6, LocalDate.of(2000, 1, 10), LocalDate.of(2019, 12, 31),
                "Bogota", 100, false, gerencia, direccion));
        carlos.agregarContrato(new Contrato(7, LocalDate.of(2020, 1, 1), null,
                "Cartagena", 100, false, gerencia, direccion));
        carlos.agregarOcupacion(new OcupacionCargo(gerente, LocalDate.of(2018, 1, 1), null));
        carlos.agregarHistorial(new HistorialSalarial(LocalDate.of(2025, 1, 1), 6500000, 7000000, "LEGISLACION"));
        agregarEvento(carlos, "BENEFICIO", LocalDate.of(2026, 3, 1), "Vales de alimentacion", 0, "Aprobado");

        empleados.add(ana);
        empleados.add(luis);
        empleados.add(marta);
        empleados.add(carlos);

        // Deducciones de ley (valores de ejemplo)
        deduccionesDeLey.add(new DeduccionFija("Contingencias comunes", 4.7));
        deduccionesDeLey.add(new DeduccionFija("Desempleo", 1.55));
        deduccionesDeLey.add(new DeduccionFija("Formacion profesional", 0.1));
        DeduccionPorTramos irpf = new DeduccionPorTramos("IRPF");
        irpf.agregarTramo(new TramoDeduccion(0, 1700000, 24));
        irpf.agregarTramo(new TramoDeduccion(1700000, 3200000, 28));
        irpf.agregarTramo(new TramoDeduccion(3200000, 5200000, 37));
        irpf.agregarTramo(new TramoDeduccion(5200000, Double.MAX_VALUE, 43));
        deduccionesDeLey.add(irpf);
    }

    void agregarEvento(Empleado e, String tipo, LocalDate fecha, String descripcion,
                       double importe, String estado){
        EventoLaboral ev = new EventoLaboral(tipo, fecha, descripcion, importe);
        ev.setEstado(estado);
        e.agregarEvento(ev);
    }
}