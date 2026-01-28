package com.devsenior.cdiaz.httpcode.model;

public class House {
    private String color;
    private Integer numWindows;
    private String address;
    private Boolean haveGarage;

    public static HouseBuilder builder() {
        return new HouseBuilder();
    }

    public House(String color, Integer numWindows, String address, Boolean haveGarage) {
        this.color = color;
        this.numWindows = numWindows;
        this.address = address;
        this.haveGarage = haveGarage;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Integer getNumWindows() {
        return numWindows;
    }

    public void setNumWindows(Integer numWindows) {
        this.numWindows = numWindows;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Boolean getHaveGarage() {
        return haveGarage;
    }

    public void setHaveGarage(Boolean haveGarage) {
        this.haveGarage = haveGarage;
    }

    public static class HouseBuilder {
        private String color;
        private Integer numWindows;
        private String address;
        private Boolean haveGarage = Boolean.FALSE;

        public HouseBuilder color(String color) {
            this.color = color;
            return this;
        }

        public HouseBuilder numWindows(Integer numWindows) {
            this.numWindows = numWindows;
            return this;
        }

        public HouseBuilder address(String address) {
            this.address = address;
            return this;
        }

        public HouseBuilder haveGarage(Boolean haveGarage) {
            this.haveGarage = haveGarage;
            return this;
        }

        public House build() {
            return new House(color, numWindows, address, haveGarage);
        }

    }

}
