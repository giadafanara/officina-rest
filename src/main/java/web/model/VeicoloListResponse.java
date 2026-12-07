package web.model;

import persistence.entity.Veicolo;

import java.util.List;

public class VeicoloListResponse {
    public List<VeicoloResponse> veicoli;

    public VeicoloListResponse() {
    }

    public VeicoloListResponse(List<VeicoloResponse> veicoli) {
        this.veicoli = veicoli;
    }
}
