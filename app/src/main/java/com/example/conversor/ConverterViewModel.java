package com.example.conversor;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class ConverterViewModel extends ViewModel {

    private final MutableLiveData<String> resultado = new MutableLiveData<>("Resultado:");
    private final MutableLiveData<String> error = new MutableLiveData<>();

    // habilitación de inputs
    private final MutableLiveData<Boolean> habilitarPesos = new MutableLiveData<>(true);
    private final MutableLiveData<Boolean> habilitarDolares = new MutableLiveData<>(false);

    private boolean pesosADolares = true;

    private static final double CAMBIO = 1460.0;

    public LiveData<String> getResultado() { return resultado; }
    public LiveData<String> getError() { return error; }
    public LiveData<Boolean> getHabilitarPesos() { return habilitarPesos; }
    public LiveData<Boolean> getHabilitarDolares() { return habilitarDolares; }

    public void setModoPesosADolares() {
        pesosADolares = true;
        resultado.setValue("Resultado:");
        error.setValue(null);
        habilitarPesos.setValue(true);
        habilitarDolares.setValue(false);
    }

    public void setModoDolaresAPesos() {
        pesosADolares = false;
        resultado.setValue("Resultado:");
        error.setValue(null);
        habilitarPesos.setValue(false);
        habilitarDolares.setValue(true);
    }

    public void convertir(String pesosStr, String dolaresStr) {
        error.setValue(null);

        try {
            if (pesosADolares) {
                if (pesosStr.isEmpty()) {
                    error.setValue("Ingrese un monto en pesos");
                    return;
                }
                double pesos = Double.parseDouble(pesosStr);
                double dolares = pesos / CAMBIO;
                resultado.setValue("Resultado: " + dolares + " USD");
            } else {
                if (dolaresStr.isEmpty()) {
                    error.setValue("Ingrese un monto en dólares");
                    return;
                }
                double dolares = Double.parseDouble(dolaresStr);
                double pesos = dolares * CAMBIO;
                resultado.setValue("Resultado: " + pesos + " ARS");
            }
        } catch (NumberFormatException e) {
            error.setValue("Formato inválido");
        }
    }
}
