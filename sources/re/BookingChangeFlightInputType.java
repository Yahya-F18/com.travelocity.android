package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.EnumC50532sp;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingChangeFlightInputType.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u001e!Be\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u001c\u0010'R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001d\u001a\u0004\b\u001f\u0010\u0013R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b#\u0010+R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\u001d\u001a\u0004\b%\u0010\u0013R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\u001d\u001a\u0004\b(\u0010\u0013R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b.\u0010\u001d\u001a\u0004\b)\u0010\u0013¨\u0006/"}, m122960d2 = {"Lre/y;", "Lma/m0;", "", CancelUrlParams.airRecordLocatorParam, "Lmd0/sp;", "client", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "Lre/y$a;", "flightSearchCriteria", "opaqueId", "", "Lre/y$b;", "selectedChanges", "tripId", "tripItemId", "tripViewId", "<init>", "(Ljava/lang/String;Lmd0/sp;Ljava/lang/String;Lre/y$a;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Lmd0/sp;", "b", "()Lmd0/sp;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Lre/y$a;", "()Lre/y$a;", "h", "i", "Ljava/util/List;", "()Ljava/util/List;", "j", "k", "l", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.y, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BookingChangeFlightInputType implements InterfaceC46486m0 {

    /* renamed from: m */
    public static final int f261109m = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String airRecordLocator;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EnumC50532sp client;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String conversationId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final FlightSearchCriteria flightSearchCriteria;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String opaqueId;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final List<SelectedChange> selectedChanges;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final String tripItemId;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final String tripViewId;

    /* compiled from: BookingChangeFlightInputType.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/y$a;", "", "", "__typename", "Lre/mv;", "flightSearchCriteriaInputType", "<init>", "(Ljava/lang/String;Lre/mv;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/mv;", "()Lre/mv;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.y$a, reason: from toString */
    public static final /* data */ class FlightSearchCriteria {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightSearchCriteriaInputType flightSearchCriteriaInputType;

        public FlightSearchCriteria(@NotNull String __typename, @NotNull FlightSearchCriteriaInputType flightSearchCriteriaInputType) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightSearchCriteriaInputType, "flightSearchCriteriaInputType");
            this.__typename = __typename;
            this.flightSearchCriteriaInputType = flightSearchCriteriaInputType;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightSearchCriteriaInputType getFlightSearchCriteriaInputType() {
            return this.flightSearchCriteriaInputType;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightSearchCriteria)) {
                return false;
            }
            FlightSearchCriteria flightSearchCriteria = (FlightSearchCriteria) other;
            return Intrinsics.m123810e(this.__typename, flightSearchCriteria.__typename) && Intrinsics.m123810e(this.flightSearchCriteriaInputType, flightSearchCriteria.flightSearchCriteriaInputType);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightSearchCriteriaInputType.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightSearchCriteria(__typename=" + this.__typename + ", flightSearchCriteriaInputType=" + this.flightSearchCriteriaInputType + ")";
        }
    }

    /* compiled from: BookingChangeFlightInputType.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lre/y$b;", "", "", "name", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.y$b, reason: from toString */
    public static final /* data */ class SelectedChange {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String name;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String value;

        public SelectedChange(String str, String str2) {
            this.name = str;
            this.value = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SelectedChange)) {
                return false;
            }
            SelectedChange selectedChange = (SelectedChange) other;
            return Intrinsics.m123810e(this.name, selectedChange.name) && Intrinsics.m123810e(this.value, selectedChange.value);
        }

        public int hashCode() {
            String str = this.name;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.value;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SelectedChange(name=" + this.name + ", value=" + this.value + ")";
        }
    }

    public BookingChangeFlightInputType(String str, EnumC50532sp enumC50532sp, String str2, FlightSearchCriteria flightSearchCriteria, String str3, List<SelectedChange> list, @NotNull String tripId, String str4, String str5) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        this.airRecordLocator = str;
        this.client = enumC50532sp;
        this.conversationId = str2;
        this.flightSearchCriteria = flightSearchCriteria;
        this.opaqueId = str3;
        this.selectedChanges = list;
        this.tripId = tripId;
        this.tripItemId = str4;
        this.tripViewId = str5;
    }

    /* renamed from: a, reason: from getter */
    public final String getAirRecordLocator() {
        return this.airRecordLocator;
    }

    /* renamed from: b, reason: from getter */
    public final EnumC50532sp getClient() {
        return this.client;
    }

    /* renamed from: c, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* renamed from: d, reason: from getter */
    public final FlightSearchCriteria getFlightSearchCriteria() {
        return this.flightSearchCriteria;
    }

    /* renamed from: e, reason: from getter */
    public final String getOpaqueId() {
        return this.opaqueId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingChangeFlightInputType)) {
            return false;
        }
        BookingChangeFlightInputType bookingChangeFlightInputType = (BookingChangeFlightInputType) other;
        return Intrinsics.m123810e(this.airRecordLocator, bookingChangeFlightInputType.airRecordLocator) && this.client == bookingChangeFlightInputType.client && Intrinsics.m123810e(this.conversationId, bookingChangeFlightInputType.conversationId) && Intrinsics.m123810e(this.flightSearchCriteria, bookingChangeFlightInputType.flightSearchCriteria) && Intrinsics.m123810e(this.opaqueId, bookingChangeFlightInputType.opaqueId) && Intrinsics.m123810e(this.selectedChanges, bookingChangeFlightInputType.selectedChanges) && Intrinsics.m123810e(this.tripId, bookingChangeFlightInputType.tripId) && Intrinsics.m123810e(this.tripItemId, bookingChangeFlightInputType.tripItemId) && Intrinsics.m123810e(this.tripViewId, bookingChangeFlightInputType.tripViewId);
    }

    /* renamed from: f */
    public final List<SelectedChange> m203875f() {
        return this.selectedChanges;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    /* renamed from: h, reason: from getter */
    public final String getTripItemId() {
        return this.tripItemId;
    }

    public int hashCode() {
        String str = this.airRecordLocator;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        EnumC50532sp enumC50532sp = this.client;
        int iHashCode2 = (iHashCode + (enumC50532sp == null ? 0 : enumC50532sp.hashCode())) * 31;
        String str2 = this.conversationId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        FlightSearchCriteria flightSearchCriteria = this.flightSearchCriteria;
        int iHashCode4 = (iHashCode3 + (flightSearchCriteria == null ? 0 : flightSearchCriteria.hashCode())) * 31;
        String str3 = this.opaqueId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<SelectedChange> list = this.selectedChanges;
        int iHashCode6 = (((iHashCode5 + (list == null ? 0 : list.hashCode())) * 31) + this.tripId.hashCode()) * 31;
        String str4 = this.tripItemId;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.tripViewId;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final String getTripViewId() {
        return this.tripViewId;
    }

    @NotNull
    public String toString() {
        return "BookingChangeFlightInputType(airRecordLocator=" + this.airRecordLocator + ", client=" + this.client + ", conversationId=" + this.conversationId + ", flightSearchCriteria=" + this.flightSearchCriteria + ", opaqueId=" + this.opaqueId + ", selectedChanges=" + this.selectedChanges + ", tripId=" + this.tripId + ", tripItemId=" + this.tripItemId + ", tripViewId=" + this.tripViewId + ")";
    }
}
