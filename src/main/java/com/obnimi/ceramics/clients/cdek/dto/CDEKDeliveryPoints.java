package com.obnimi.ceramics.clients.cdek.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class CDEKDeliveryPoints {

    private String code;
    private String uuid;
    @JsonProperty("work_time_list")
    private List<WorkTime> workTimeList;
    private List<Phone> phones;
    private String type;
    private Location location;

    @Data
    public static class Phone {
        private String number;
    }

    @Data
    public static class WorkTime {
        private Integer day;
        private String time;
    }

    @Data
    public static class Location {
        @JsonProperty("country_code")
        private String countryCode;
        @JsonProperty("region_code")
        private String regionCode;
        private String region;
        @JsonProperty("city_code")
        private String cityCode;
        private String city;
        @JsonProperty("postal_code")
        private String postalCode;
        private Double longitude;
        private Double latitude;
        private String address;
        @JsonProperty("address_full")
        private String addressFull;
    }
}
