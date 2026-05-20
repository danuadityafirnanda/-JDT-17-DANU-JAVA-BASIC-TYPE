package com.indivaragroup.report.movie.jav.logic;

import com.indivaragroup.report.movie.jav.dto.JavPlaylistDTO;

import java.util.ArrayList;
import java.util.List;

public class JavPlaylist {

    private List<JavPlaylistDTO> listUdahNggaUpdate;
    private List<JavPlaylistDTO> listMasihUpdate;

    public JavPlaylist() {
        this.listUdahNggaUpdate = new ArrayList<>();
        this.listMasihUpdate = new ArrayList<>();
    }

    public void processData(List<JavPlaylistDTO> allReleases) {
        for (JavPlaylistDTO data : allReleases) {
            if (data.getReleaseDate().getYear() < 2026) {
                listUdahNggaUpdate.add(data);
            } else {
                listMasihUpdate.add(data);
            }
        }
    }

    public List<JavPlaylistDTO> getListUdahNggaUpdate() {
        return listUdahNggaUpdate;
    }

    public List<JavPlaylistDTO> getListMasihUpdate() {
        return listMasihUpdate;
    }
}