package com.expedia.bookings.data;

import com.expedia.bookings.data.cars.LatLong;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: GaiaSuggestion.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u00049:;<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0086.¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010$\u001a\u00020%8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010&\"\u0004\b'\u0010(R \u0010)\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0007\"\u0004\b+\u0010\tR(\u0010,\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u00102\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001b\u00103\u001a\u0002048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b5\u00106¨\u0006="}, m122960d2 = {"Lcom/expedia/bookings/data/GaiaSuggestion;", "", "<init>", "()V", "gaiaID", "", "getGaiaID", "()Ljava/lang/String;", "setGaiaID", "(Ljava/lang/String;)V", "type", "getType", "setType", "name", "getName", "setName", "position", "Lcom/expedia/bookings/data/GaiaSuggestion$Position;", "getPosition", "()Lcom/expedia/bookings/data/GaiaSuggestion$Position;", "setPosition", "(Lcom/expedia/bookings/data/GaiaSuggestion$Position;)V", "localizedNames", "", "Lcom/expedia/bookings/data/GaiaSuggestion$LocalizedName;", "getLocalizedNames", "()[Lcom/expedia/bookings/data/GaiaSuggestion$LocalizedName;", "setLocalizedNames", "([Lcom/expedia/bookings/data/GaiaSuggestion$LocalizedName;)V", "[Lcom/expedia/bookings/data/GaiaSuggestion$LocalizedName;", "country", "Lcom/expedia/bookings/data/GaiaSuggestion$Country;", "getCountry", "()Lcom/expedia/bookings/data/GaiaSuggestion$Country;", "setCountry", "(Lcom/expedia/bookings/data/GaiaSuggestion$Country;)V", "isMajorAirport", "", "()Z", "setMajorAirport", "(Z)V", "airportCode", "getAirportCode", "setAirportCode", "regionId", "Lcom/expedia/bookings/data/GaiaSuggestion$RegionId;", "getRegionId", "()[Lcom/expedia/bookings/data/GaiaSuggestion$RegionId;", "setRegionId", "([Lcom/expedia/bookings/data/GaiaSuggestion$RegionId;)V", "[Lcom/expedia/bookings/data/GaiaSuggestion$RegionId;", ShoppingDeeplinkValues.PARAMS_COORDINATES, "Lcom/expedia/bookings/data/cars/LatLong;", "getLatLong", "()Lcom/expedia/bookings/data/cars/LatLong;", "latLong$delegate", "Lkotlin/Lazy;", "Position", "LocalizedName", "Country", "RegionId", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class GaiaSuggestion {

    @InterfaceC55851c("iataCode")
    private String airportCode;
    public Country country;

    @InterfaceC55851c("id")
    public String gaiaID;

    @InterfaceC55851c("isMajor")
    private boolean isMajorAirport;

    /* renamed from: latLong$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy latLong = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.data.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return GaiaSuggestion.latLong_delegate$lambda$0(this.f48280d);
        }
    });
    public LocalizedName[] localizedNames;
    public String name;
    public Position position;

    @InterfaceC55851c("ancestors")
    private RegionId[] regionId;
    public String type;

    /* compiled from: GaiaSuggestion.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ(\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/data/GaiaSuggestion$Position;", "", "type", "", "coordinates", "", "", "<init>", "(Ljava/lang/String;[Ljava/lang/Double;)V", "getType", "()Ljava/lang/String;", "getCoordinates", "()[Ljava/lang/Double;", "[Ljava/lang/Double;", "component1", "component2", "copy", "(Ljava/lang/String;[Ljava/lang/Double;)Lcom/expedia/bookings/data/GaiaSuggestion$Position;", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Position {

        @NotNull
        private final Double[] coordinates;

        @NotNull
        private final String type;

        public Position(@NotNull String type, @NotNull Double[] coordinates) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            this.type = type;
            this.coordinates = coordinates;
        }

        public static /* synthetic */ Position copy$default(Position position, String str, Double[] dArr, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = position.type;
            }
            if ((i14 & 2) != 0) {
                dArr = position.coordinates;
            }
            return position.copy(str, dArr);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final Double[] getCoordinates() {
            return this.coordinates;
        }

        @NotNull
        public final Position copy(@NotNull String type, @NotNull Double[] coordinates) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            return new Position(type, coordinates);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Position)) {
                return false;
            }
            Position position = (Position) other;
            return Intrinsics.m123810e(this.type, position.type) && Intrinsics.m123810e(this.coordinates, position.coordinates);
        }

        @NotNull
        public final Double[] getCoordinates() {
            return this.coordinates;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            return (this.type.hashCode() * 31) + Arrays.hashCode(this.coordinates);
        }

        @NotNull
        public String toString() {
            return "Position(type=" + this.type + ", coordinates=" + Arrays.toString(this.coordinates) + ")";
        }
    }

    /* compiled from: GaiaSuggestion.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/data/GaiaSuggestion$RegionId;", "", "id", "", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class RegionId {

        @NotNull
        private final String id;

        @NotNull
        private final String type;

        public RegionId(@NotNull String id4, @NotNull String type) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(type, "type");
            this.id = id4;
            this.type = type;
        }

        public static /* synthetic */ RegionId copy$default(RegionId regionId, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = regionId.id;
            }
            if ((i14 & 2) != 0) {
                str2 = regionId.type;
            }
            return regionId.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @NotNull
        public final RegionId copy(@NotNull String id4, @NotNull String type) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(type, "type");
            return new RegionId(id4, type);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RegionId)) {
                return false;
            }
            RegionId regionId = (RegionId) other;
            return Intrinsics.m123810e(this.id, regionId.id) && Intrinsics.m123810e(this.type, regionId.type);
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.type.hashCode();
        }

        @NotNull
        public String toString() {
            return "RegionId(id=" + this.id + ", type=" + this.type + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LatLong latLong_delegate$lambda$0(GaiaSuggestion gaiaSuggestion) {
        return new LatLong(gaiaSuggestion.getPosition().getCoordinates()[1].doubleValue(), gaiaSuggestion.getPosition().getCoordinates()[0].doubleValue());
    }

    public final String getAirportCode() {
        return this.airportCode;
    }

    @NotNull
    public final Country getCountry() {
        Country country = this.country;
        if (country != null) {
            return country;
        }
        Intrinsics.m123828w("country");
        return null;
    }

    @NotNull
    public final String getGaiaID() {
        String str = this.gaiaID;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("gaiaID");
        return null;
    }

    @NotNull
    public final LatLong getLatLong() {
        return (LatLong) this.latLong.getValue();
    }

    @NotNull
    public final LocalizedName[] getLocalizedNames() {
        LocalizedName[] localizedNameArr = this.localizedNames;
        if (localizedNameArr != null) {
            return localizedNameArr;
        }
        Intrinsics.m123828w("localizedNames");
        return null;
    }

    @NotNull
    public final String getName() {
        String str = this.name;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("name");
        return null;
    }

    @NotNull
    public final Position getPosition() {
        Position position = this.position;
        if (position != null) {
            return position;
        }
        Intrinsics.m123828w("position");
        return null;
    }

    public final RegionId[] getRegionId() {
        return this.regionId;
    }

    @NotNull
    public final String getType() {
        String str = this.type;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("type");
        return null;
    }

    /* renamed from: isMajorAirport, reason: from getter */
    public final boolean getIsMajorAirport() {
        return this.isMajorAirport;
    }

    public final void setAirportCode(String str) {
        this.airportCode = str;
    }

    public final void setCountry(@NotNull Country country) {
        Intrinsics.checkNotNullParameter(country, "<set-?>");
        this.country = country;
    }

    public final void setGaiaID(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.gaiaID = str;
    }

    public final void setLocalizedNames(@NotNull LocalizedName[] localizedNameArr) {
        Intrinsics.checkNotNullParameter(localizedNameArr, "<set-?>");
        this.localizedNames = localizedNameArr;
    }

    public final void setMajorAirport(boolean z14) {
        this.isMajorAirport = z14;
    }

    public final void setName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setPosition(@NotNull Position position) {
        Intrinsics.checkNotNullParameter(position, "<set-?>");
        this.position = position;
    }

    public final void setRegionId(RegionId[] regionIdArr) {
        this.regionId = regionIdArr;
    }

    public final void setType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    /* compiled from: GaiaSuggestion.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\b\"\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/data/GaiaSuggestion$Country;", "", "name", "", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getCode", "setCode", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Country {
        private String code;

        @NotNull
        private final String name;

        public Country(@NotNull String name, String str) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.code = str;
        }

        public static /* synthetic */ Country copy$default(Country country, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = country.name;
            }
            if ((i14 & 2) != 0) {
                str2 = country.code;
            }
            return country.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: component2, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        @NotNull
        public final Country copy(@NotNull String name, String code) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new Country(name, code);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Country)) {
                return false;
            }
            Country country = (Country) other;
            return Intrinsics.m123810e(this.name, country.name) && Intrinsics.m123810e(this.code, country.code);
        }

        public final String getCode() {
            return this.code;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            String str = this.code;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final void setCode(String str) {
            this.code = str;
        }

        @NotNull
        public String toString() {
            return "Country(name=" + this.name + ", code=" + this.code + ")";
        }

        public /* synthetic */ Country(String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? null : str2);
        }
    }

    /* compiled from: GaiaSuggestion.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/data/GaiaSuggestion$LocalizedName;", "", "languageIdentifier", "", "shortName", "", "fullName", "friendlyName", "airportName", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLanguageIdentifier", "()I", "getShortName", "()Ljava/lang/String;", "getFullName", "getFriendlyName", "getAirportName", "setAirportName", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class LocalizedName {
        private String airportName;

        @NotNull
        private final String friendlyName;

        @InterfaceC55851c("extendedValue")
        @NotNull
        private final String fullName;

        @InterfaceC55851c("lcid")
        private final int languageIdentifier;

        @InterfaceC55851c("value")
        @NotNull
        private final String shortName;

        public LocalizedName(int i14, @NotNull String shortName, @NotNull String fullName, @NotNull String friendlyName, String str) {
            Intrinsics.checkNotNullParameter(shortName, "shortName");
            Intrinsics.checkNotNullParameter(fullName, "fullName");
            Intrinsics.checkNotNullParameter(friendlyName, "friendlyName");
            this.languageIdentifier = i14;
            this.shortName = shortName;
            this.fullName = fullName;
            this.friendlyName = friendlyName;
            this.airportName = str;
        }

        public static /* synthetic */ LocalizedName copy$default(LocalizedName localizedName, int i14, String str, String str2, String str3, String str4, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                i14 = localizedName.languageIdentifier;
            }
            if ((i15 & 2) != 0) {
                str = localizedName.shortName;
            }
            if ((i15 & 4) != 0) {
                str2 = localizedName.fullName;
            }
            if ((i15 & 8) != 0) {
                str3 = localizedName.friendlyName;
            }
            if ((i15 & 16) != 0) {
                str4 = localizedName.airportName;
            }
            String str5 = str4;
            String str6 = str2;
            return localizedName.copy(i14, str, str6, str3, str5);
        }

        /* renamed from: component1, reason: from getter */
        public final int getLanguageIdentifier() {
            return this.languageIdentifier;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getShortName() {
            return this.shortName;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getFullName() {
            return this.fullName;
        }

        @NotNull
        /* renamed from: component4, reason: from getter */
        public final String getFriendlyName() {
            return this.friendlyName;
        }

        /* renamed from: component5, reason: from getter */
        public final String getAirportName() {
            return this.airportName;
        }

        @NotNull
        public final LocalizedName copy(int languageIdentifier, @NotNull String shortName, @NotNull String fullName, @NotNull String friendlyName, String airportName) {
            Intrinsics.checkNotNullParameter(shortName, "shortName");
            Intrinsics.checkNotNullParameter(fullName, "fullName");
            Intrinsics.checkNotNullParameter(friendlyName, "friendlyName");
            return new LocalizedName(languageIdentifier, shortName, fullName, friendlyName, airportName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LocalizedName)) {
                return false;
            }
            LocalizedName localizedName = (LocalizedName) other;
            return this.languageIdentifier == localizedName.languageIdentifier && Intrinsics.m123810e(this.shortName, localizedName.shortName) && Intrinsics.m123810e(this.fullName, localizedName.fullName) && Intrinsics.m123810e(this.friendlyName, localizedName.friendlyName) && Intrinsics.m123810e(this.airportName, localizedName.airportName);
        }

        public final String getAirportName() {
            return this.airportName;
        }

        @NotNull
        public final String getFriendlyName() {
            return this.friendlyName;
        }

        @NotNull
        public final String getFullName() {
            return this.fullName;
        }

        public final int getLanguageIdentifier() {
            return this.languageIdentifier;
        }

        @NotNull
        public final String getShortName() {
            return this.shortName;
        }

        public int hashCode() {
            int iHashCode = ((((((Integer.hashCode(this.languageIdentifier) * 31) + this.shortName.hashCode()) * 31) + this.fullName.hashCode()) * 31) + this.friendlyName.hashCode()) * 31;
            String str = this.airportName;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final void setAirportName(String str) {
            this.airportName = str;
        }

        @NotNull
        public String toString() {
            return "LocalizedName(languageIdentifier=" + this.languageIdentifier + ", shortName=" + this.shortName + ", fullName=" + this.fullName + ", friendlyName=" + this.friendlyName + ", airportName=" + this.airportName + ")";
        }

        public /* synthetic */ LocalizedName(int i14, String str, String str2, String str3, String str4, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this(i14, str, str2, str3, (i15 & 16) != 0 ? null : str4);
        }
    }
}
