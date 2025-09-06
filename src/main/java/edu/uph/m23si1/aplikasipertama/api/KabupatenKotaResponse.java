package edu.uph.m23si1.aplikasipertama.api;

import java.util.List;

import edu.uph.m23si1.aplikasipertama.model.KabupatenKota;

public class KabupatenKotaResponse {
    private List<KabupatenKota> data;

    public List<KabupatenKota> getData() {
        return data;
    }

    public void setData(List<KabupatenKota> data) {
        this.data = data;
    }
}
