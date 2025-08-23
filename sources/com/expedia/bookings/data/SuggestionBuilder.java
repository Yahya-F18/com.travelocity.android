package com.expedia.bookings.data;

import com.expedia.bookings.data.SuggestionV4;
import com.expedia.p125lx.common.MapConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TabElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SuggestionBuilder.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0006\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0007\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\b\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\t\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\n\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000b\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\f\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\"\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\u0010\u0010#\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005J\u0010\u0010$\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u0010\u0010%\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J\u0015\u0010\u0012\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010&J\u0010\u0010\u0014\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0015\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0016\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005J\u0015\u0010\u0017\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0002\u0010'J\u0015\u0010\u0019\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0002\u0010'J\u0015\u0010\u001c\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010&J\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001eJ\u0015\u0010\u001f\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010&J\u0010\u0010 \u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010!J\u0010\u0010\u001a\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\u0006\u0010(\u001a\u00020)J\b\u0010*\u001a\u00020+H\u0002J\n\u0010,\u001a\u0004\u0018\u00010-H\u0002J\n\u0010.\u001a\u0004\u0018\u00010/H\u0002J\n\u00100\u001a\u0004\u0018\u000101H\u0002J\n\u00102\u001a\u0004\u0018\u000103H\u0002J\b\u00104\u001a\u000205H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, m122960d2 = {"Lcom/expedia/bookings/data/SuggestionBuilder;", "", "<init>", "()V", "gaiaId", "", "type", "cityId", "fullName", TabElement.JSON_PROPERTY_DISPLAY_NAME, "shortName", "lastSearchName", "airportCode", "airportMulticity", "airportRegionId", "countryName", "countryCode", "railsStationCode", "isChild", "", "hotelId", "groupId", "filteredHotelId", "lat", "", "lng", "bounds", "Lcom/expedia/bookings/data/SuggestionV4$Bounds;", "isMinorAirport", "iconType", "Lcom/expedia/bookings/data/SuggestionV4$IconType;", "isSearchThisArea", "googlePrediction", "Lcom/expedia/bookings/data/GooglePrediction;", "multicity", "regionId", "name", "stationCode", "(Ljava/lang/Boolean;)Lcom/expedia/bookings/data/SuggestionBuilder;", "(Ljava/lang/Double;)Lcom/expedia/bookings/data/SuggestionBuilder;", "build", "Lcom/expedia/bookings/data/SuggestionV4;", "buildRegionName", "Lcom/expedia/bookings/data/SuggestionV4$RegionNames;", "buildHierarchyInfo", "Lcom/expedia/bookings/data/SuggestionV4$HierarchyInfo;", "buildAirport", "Lcom/expedia/bookings/data/SuggestionV4$Airport;", "buildCountry", "Lcom/expedia/bookings/data/SuggestionV4$Country;", "buildRails", "Lcom/expedia/bookings/data/SuggestionV4$Rails;", "buildLatLng", "Lcom/expedia/bookings/data/SuggestionV4$LatLng;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SuggestionBuilder {
    private String airportCode;
    private String airportMulticity;
    private String airportRegionId;
    private SuggestionV4.Bounds bounds;
    private String cityId;
    private String countryCode;
    private String countryName;
    private String displayName;
    private String filteredHotelId;
    private String fullName;
    private String gaiaId;
    private GooglePrediction googlePrediction;
    private String groupId;
    private String hotelId;

    @NotNull
    private SuggestionV4.IconType iconType = SuggestionV4.IconType.SEARCH_TYPE_ICON;
    private boolean isChild;
    private boolean isMinorAirport;
    private boolean isSearchThisArea;
    private String lastSearchName;
    private double lat;
    private double lng;
    private String railsStationCode;
    private String shortName;
    private String type;

    private final SuggestionV4.Airport buildAirport() {
        if (this.airportCode == null && this.airportMulticity == null && this.airportRegionId == null) {
            return null;
        }
        SuggestionV4.Airport airport = new SuggestionV4.Airport();
        airport.airportCode = this.airportCode;
        airport.multicity = this.airportMulticity;
        airport.regionId = this.airportRegionId;
        return airport;
    }

    private final SuggestionV4.Country buildCountry() {
        if (this.countryName == null && this.countryCode == null) {
            return null;
        }
        SuggestionV4.Country country = new SuggestionV4.Country();
        country.name = this.countryName;
        country.countryCode = this.countryCode;
        return country;
    }

    private final SuggestionV4.HierarchyInfo buildHierarchyInfo() {
        SuggestionV4.Airport airportBuildAirport = buildAirport();
        SuggestionV4.Country countryBuildCountry = buildCountry();
        SuggestionV4.Rails railsBuildRails = buildRails();
        if (airportBuildAirport == null && countryBuildCountry == null && railsBuildRails == null && !this.isChild) {
            return null;
        }
        SuggestionV4.HierarchyInfo hierarchyInfo = new SuggestionV4.HierarchyInfo();
        hierarchyInfo.airport = airportBuildAirport;
        hierarchyInfo.country = countryBuildCountry;
        hierarchyInfo.rails = railsBuildRails;
        hierarchyInfo.isChild = this.isChild;
        return hierarchyInfo;
    }

    private final SuggestionV4.LatLng buildLatLng() {
        SuggestionV4.LatLng latLng = new SuggestionV4.LatLng();
        latLng.lat = this.lat;
        latLng.lng = this.lng;
        return latLng;
    }

    private final SuggestionV4.Rails buildRails() {
        if (this.railsStationCode == null) {
            return null;
        }
        SuggestionV4.Rails rails = new SuggestionV4.Rails();
        rails.stationCode = this.railsStationCode;
        return rails;
    }

    private final SuggestionV4.RegionNames buildRegionName() {
        SuggestionV4.RegionNames regionNames = new SuggestionV4.RegionNames();
        regionNames.fullName = this.fullName;
        regionNames.displayName = this.displayName;
        regionNames.shortName = this.shortName;
        regionNames.lastSearchName = this.lastSearchName;
        return regionNames;
    }

    @NotNull
    public final SuggestionBuilder airportCode(String airportCode) {
        this.airportCode = airportCode;
        return this;
    }

    @NotNull
    public final SuggestionBuilder bounds(SuggestionV4.Bounds bounds) {
        this.bounds = bounds;
        return this;
    }

    @NotNull
    public final SuggestionV4 build() {
        SuggestionV4 suggestionV4 = new SuggestionV4();
        suggestionV4.gaiaId = this.gaiaId;
        suggestionV4.type = this.type;
        suggestionV4.cityId = this.cityId;
        suggestionV4.regionNames = buildRegionName();
        suggestionV4.hierarchyInfo = buildHierarchyInfo();
        suggestionV4.hotelId = this.hotelId;
        suggestionV4.filteredHotelId = this.filteredHotelId;
        suggestionV4.coordinates = buildLatLng();
        suggestionV4.isMinorAirport = this.isMinorAirport;
        suggestionV4.iconType = this.iconType;
        suggestionV4.isSearchThisArea = this.isSearchThisArea;
        suggestionV4.googlePrediction = this.googlePrediction;
        suggestionV4.bounds = this.bounds;
        suggestionV4.groupId = this.groupId;
        return suggestionV4;
    }

    @NotNull
    public final SuggestionBuilder cityId(String cityId) {
        this.cityId = cityId;
        return this;
    }

    @NotNull
    public final SuggestionBuilder countryCode(String countryCode) {
        this.countryCode = countryCode;
        return this;
    }

    @NotNull
    public final SuggestionBuilder displayName(String displayName) {
        this.displayName = displayName;
        return this;
    }

    @NotNull
    public final SuggestionBuilder filteredHotelId(String filteredHotelId) {
        this.filteredHotelId = filteredHotelId;
        return this;
    }

    @NotNull
    public final SuggestionBuilder fullName(String fullName) {
        this.fullName = fullName;
        return this;
    }

    @NotNull
    public final SuggestionBuilder gaiaId(String gaiaId) {
        this.gaiaId = gaiaId;
        return this;
    }

    @NotNull
    public final SuggestionBuilder googlePrediction(GooglePrediction googlePrediction) {
        this.googlePrediction = googlePrediction;
        return this;
    }

    @NotNull
    public final SuggestionBuilder groupId(String groupId) {
        this.groupId = groupId;
        return this;
    }

    @NotNull
    public final SuggestionBuilder hotelId(String hotelId) {
        this.hotelId = hotelId;
        return this;
    }

    @NotNull
    public final SuggestionBuilder iconType(@NotNull SuggestionV4.IconType iconType) {
        Intrinsics.checkNotNullParameter(iconType, "iconType");
        this.iconType = iconType;
        return this;
    }

    @NotNull
    public final SuggestionBuilder isChild(Boolean isChild) {
        this.isChild = isChild != null ? isChild.booleanValue() : false;
        return this;
    }

    @NotNull
    public final SuggestionBuilder isMinorAirport(Boolean isMinorAirport) {
        this.isMinorAirport = isMinorAirport != null ? isMinorAirport.booleanValue() : false;
        return this;
    }

    @NotNull
    public final SuggestionBuilder isSearchThisArea(Boolean isSearchThisArea) {
        this.isSearchThisArea = isSearchThisArea != null ? isSearchThisArea.booleanValue() : false;
        return this;
    }

    @NotNull
    public final SuggestionBuilder lastSearchName(String lastSearchName) {
        this.lastSearchName = lastSearchName;
        return this;
    }

    @NotNull
    public final SuggestionBuilder lat(Double lat) {
        this.lat = lat != null ? lat.doubleValue() : MapConstants.DEFAULT_COORDINATE;
        return this;
    }

    @NotNull
    public final SuggestionBuilder lng(Double lng) {
        this.lng = lng != null ? lng.doubleValue() : MapConstants.DEFAULT_COORDINATE;
        return this;
    }

    @NotNull
    public final SuggestionBuilder multicity(String airportMulticity) {
        this.airportMulticity = airportMulticity;
        return this;
    }

    @NotNull
    public final SuggestionBuilder name(String countryName) {
        this.countryName = countryName;
        return this;
    }

    @NotNull
    public final SuggestionBuilder regionId(String airportRegionId) {
        this.airportRegionId = airportRegionId;
        return this;
    }

    @NotNull
    public final SuggestionBuilder shortName(String shortName) {
        this.shortName = shortName;
        return this;
    }

    @NotNull
    public final SuggestionBuilder stationCode(String railsStationCode) {
        this.railsStationCode = railsStationCode;
        return this;
    }

    @NotNull
    public final SuggestionBuilder type(String type) {
        this.type = type;
        return this;
    }
}
