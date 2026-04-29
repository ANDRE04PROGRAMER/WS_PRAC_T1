package caso1;

import java.util.ArrayList;

public class ArregloTaxis {
	private ArrayList<taxi> tax;

	public ArregloTaxis() {
        tax = new ArrayList<>();

        // Autogenerar 3 taxis
        tax.add(new taxi(101, "Toyota", "Corolla", 12000));
        tax.add(new taxi(102, "Hyundai", "Accent", 18000));
        tax.add(new taxi(103, "Kia", "Rio", 15000));
    }
	
	public void adicionar(taxi t) {
		tax.add(t);
	}
	
	public int tamaño() {
        return tax.size();
    }
	
	public taxi obtener(int pos) {
        return tax.get(pos);
    }
	
	public taxi buscar(int placa) {
		for (taxi t : tax) {
            if (t.getPlaca() == placa) {
                return t;
            }
        }
        return null;
	}
	
	public void eliminar(taxi t) {
		tax.remove(t);
	}
	
	public double PromedioKilometraje() {
		double suma = 0;

	    for (taxi t : tax) {
	        suma += t.getKilometraje();
	    }
/*
	    if (tax.size() == 0) {
	        return 0;
	    }
*/
	    return suma / tax.size();
	}
}
