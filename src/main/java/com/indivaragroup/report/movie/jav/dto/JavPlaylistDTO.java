package com.indivaragroup.report.movie.jav.dto;

import java.time.LocalDate;

    /*
    1. Disini saya punya list kode JAV dari actor remu rezmori
    2. Masukan list tersebut kedalam array list kalau tanggal dibawah 2026 masuk ke list
       udah ngga update

    3. List kan kode filenya dideklarasi
        releaseCode : "STAR-4124"
        releaseDate : "2025-05-04";
    */

public class JavPlaylistDTO {
    private String releaseCode;
    private LocalDate releaseDate;

    public JavPlaylistDTO(String releaseCode, String releaseDateString) {
        this.releaseCode = releaseCode;
        this.releaseDate = LocalDate.parse(releaseDateString);
    }

    public String getReleaseCode() {
        return releaseCode;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }
}
