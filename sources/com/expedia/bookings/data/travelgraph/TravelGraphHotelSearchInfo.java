package com.expedia.bookings.data.travelgraph;

import com.expedia.bookings.data.SuggestionBuilder;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelGraphHotelSearchInfo.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0004\u001d\u001e\u001f B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelSearchInfo;", "", "<init>", "()V", "numberOfRooms", "", "getNumberOfRooms", "()I", "setNumberOfRooms", "(I)V", "numberOfTravelers", "getNumberOfTravelers", "setNumberOfTravelers", "searchRegion", "Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelSearchInfo$TravelGraphSearchRegion;", "getSearchRegion", "()Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelSearchInfo$TravelGraphSearchRegion;", "setSearchRegion", "(Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelSearchInfo$TravelGraphSearchRegion;)V", "allRegions", "", "getAllRegions", "()Ljava/util/List;", "setAllRegions", "(Ljava/util/List;)V", "roomList", "Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelSearchInfo$TravelGraphHotelRoom;", "getRoomList", "setRoomList", "TravelGraphSearchRegion", "TravelGraphHotelRoom", "TravelGraphTravelerDetails", "TravelGraphRegionType", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TravelGraphHotelSearchInfo {
    private int numberOfRooms;
    private int numberOfTravelers;
    private TravelGraphSearchRegion searchRegion;
    private List<TravelGraphSearchRegion> allRegions = C41063f.m123527n();

    @NotNull
    private List<TravelGraphHotelRoom> roomList = C41063f.m123527n();

    /* compiled from: TravelGraphHotelSearchInfo.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelSearchInfo$TravelGraphHotelRoom;", "", "<init>", "()V", "roomOccupants", "Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelSearchInfo$TravelGraphTravelerDetails;", "getRoomOccupants", "()Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelSearchInfo$TravelGraphTravelerDetails;", "setRoomOccupants", "(Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelSearchInfo$TravelGraphTravelerDetails;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class TravelGraphHotelRoom {
        private TravelGraphTravelerDetails roomOccupants;

        public final TravelGraphTravelerDetails getRoomOccupants() {
            return this.roomOccupants;
        }

        public final void setRoomOccupants(TravelGraphTravelerDetails travelGraphTravelerDetails) {
            this.roomOccupants = travelGraphTravelerDetails;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: TravelGraphHotelSearchInfo.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelSearchInfo$TravelGraphRegionType;", "", "<init>", "(Ljava/lang/String;I)V", "NEIGHBORHOOD", "CITY", "MULTI_CITY", "AIRPORT_METRO_CODE", ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class TravelGraphRegionType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TravelGraphRegionType[] $VALUES;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;
        public static final TravelGraphRegionType NEIGHBORHOOD = new TravelGraphRegionType("NEIGHBORHOOD", 0);
        public static final TravelGraphRegionType CITY = new TravelGraphRegionType("CITY", 1);
        public static final TravelGraphRegionType MULTI_CITY = new TravelGraphRegionType("MULTI_CITY", 2);
        public static final TravelGraphRegionType AIRPORT_METRO_CODE = new TravelGraphRegionType("AIRPORT_METRO_CODE", 3);
        public static final TravelGraphRegionType NONE = new TravelGraphRegionType(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 4);

        /* compiled from: TravelGraphHotelSearchInfo.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelSearchInfo$TravelGraphRegionType$Companion;", "", "<init>", "()V", "toEnum", "Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelSearchInfo$TravelGraphRegionType;", "value", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @NotNull
            public final TravelGraphRegionType toEnum(String value) {
                if (value != null) {
                    switch (value.hashCode()) {
                        case -307261657:
                            if (value.equals("multi_city_vicinity")) {
                                return TravelGraphRegionType.MULTI_CITY;
                            }
                            break;
                        case 3053931:
                            if (value.equals("city")) {
                                return TravelGraphRegionType.CITY;
                            }
                            break;
                        case 476945735:
                            if (value.equals("airport_metro_code")) {
                                return TravelGraphRegionType.AIRPORT_METRO_CODE;
                            }
                            break;
                        case 498460430:
                            if (value.equals(PlaceTypes.NEIGHBORHOOD)) {
                                return TravelGraphRegionType.NEIGHBORHOOD;
                            }
                            break;
                    }
                }
                return TravelGraphRegionType.NONE;
            }

            private Companion() {
            }
        }

        private static final /* synthetic */ TravelGraphRegionType[] $values() {
            return new TravelGraphRegionType[]{NEIGHBORHOOD, CITY, MULTI_CITY, AIRPORT_METRO_CODE, NONE};
        }

        static {
            TravelGraphRegionType[] travelGraphRegionTypeArr$values = $values();
            $VALUES = travelGraphRegionTypeArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(travelGraphRegionTypeArr$values);
            INSTANCE = new Companion(null);
        }

        private TravelGraphRegionType(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<TravelGraphRegionType> getEntries() {
            return $ENTRIES;
        }

        public static TravelGraphRegionType valueOf(String str) {
            return (TravelGraphRegionType) Enum.valueOf(TravelGraphRegionType.class, str);
        }

        public static TravelGraphRegionType[] values() {
            return (TravelGraphRegionType[]) $VALUES.clone();
        }
    }

    /* compiled from: TravelGraphHotelSearchInfo.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelSearchInfo$TravelGraphSearchRegion;", "", "<init>", "()V", "id", "", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "type", "getType", "setType", "name", "getName", "setName", "shortName", "getShortName", "setShortName", "imageURL", "getImageURL", "setImageURL", "regionType", "Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelSearchInfo$TravelGraphRegionType;", "getRegionType", "()Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelSearchInfo$TravelGraphRegionType;", "toSuggestionV4", "Lcom/expedia/bookings/data/SuggestionV4;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class TravelGraphSearchRegion {
        private String id;
        private String imageURL;

        @NotNull
        private String name = "";

        @NotNull
        private String shortName = "";
        private String type;

        public final String getId() {
            return this.id;
        }

        public final String getImageURL() {
            return this.imageURL;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final TravelGraphRegionType getRegionType() {
            return TravelGraphRegionType.INSTANCE.toEnum(this.type);
        }

        @NotNull
        public final String getShortName() {
            return this.shortName;
        }

        public final String getType() {
            return this.type;
        }

        public final void setId(String str) {
            this.id = str;
        }

        public final void setImageURL(String str) {
            this.imageURL = str;
        }

        public final void setName(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.name = str;
        }

        public final void setShortName(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.shortName = str;
        }

        public final void setType(String str) {
            this.type = str;
        }

        public final SuggestionV4 toSuggestionV4() {
            if (this.id != null) {
                return new SuggestionBuilder().gaiaId(this.id).iconType(SuggestionV4.IconType.RECENT_SEARCH_ICON).displayName(this.shortName).shortName(this.shortName).fullName(this.name).isChild(Boolean.FALSE).build();
            }
            return null;
        }
    }

    /* compiled from: TravelGraphHotelSearchInfo.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelSearchInfo$TravelGraphTravelerDetails;", "", "<init>", "()V", "numberOfAdults", "", "getNumberOfAdults", "()I", "setNumberOfAdults", "(I)V", "numberOfOccupants", "getNumberOfOccupants", "setNumberOfOccupants", "agesOfChildren", "", "getAgesOfChildren", "()Ljava/util/List;", "setAgesOfChildren", "(Ljava/util/List;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class TravelGraphTravelerDetails {
        private List<Integer> agesOfChildren = C41063f.m123527n();
        private int numberOfAdults;
        private int numberOfOccupants;

        public final List<Integer> getAgesOfChildren() {
            return this.agesOfChildren;
        }

        public final int getNumberOfAdults() {
            return this.numberOfAdults;
        }

        public final int getNumberOfOccupants() {
            return this.numberOfOccupants;
        }

        public final void setAgesOfChildren(List<Integer> list) {
            this.agesOfChildren = list;
        }

        public final void setNumberOfAdults(int i14) {
            this.numberOfAdults = i14;
        }

        public final void setNumberOfOccupants(int i14) {
            this.numberOfOccupants = i14;
        }
    }

    public final List<TravelGraphSearchRegion> getAllRegions() {
        return this.allRegions;
    }

    public final int getNumberOfRooms() {
        return this.numberOfRooms;
    }

    public final int getNumberOfTravelers() {
        return this.numberOfTravelers;
    }

    @NotNull
    public final List<TravelGraphHotelRoom> getRoomList() {
        return this.roomList;
    }

    public final TravelGraphSearchRegion getSearchRegion() {
        return this.searchRegion;
    }

    public final void setAllRegions(List<TravelGraphSearchRegion> list) {
        this.allRegions = list;
    }

    public final void setNumberOfRooms(int i14) {
        this.numberOfRooms = i14;
    }

    public final void setNumberOfTravelers(int i14) {
        this.numberOfTravelers = i14;
    }

    public final void setRoomList(@NotNull List<TravelGraphHotelRoom> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.roomList = list;
    }

    public final void setSearchRegion(TravelGraphSearchRegion travelGraphSearchRegion) {
        this.searchRegion = travelGraphSearchRegion;
    }
}
