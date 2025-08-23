package com.expedia.bookings.data.sdui.trips;

import com.google.android.libraries.places.api.model.PlaceTypes;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66213f;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: SDUITripsAddToCalendarEventAttributes.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 62\u00020\u0001:\u000276BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fBg\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001cJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001cJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001cJ\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001cJ\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001cJd\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u001cJ\u0010\u0010'\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010-\u001a\u0004\b.\u0010\u001cR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010/\u001a\u0004\b0\u0010\u001eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010-\u001a\u0004\b1\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b2\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b3\u0010\u001cR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b4\u0010\u001cR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010-\u001a\u0004\b5\u0010\u001c¨\u00068"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsAddToCalendarEventAttributes;", "", "", PlaceTypes.ADDRESS, "", "description", "endDateTime", "eventTimeZone", "productId", "startDateTime", "title", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsAddToCalendarEventAttributes;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsAddToCalendarEventAttributes;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAddress", "Ljava/util/List;", "getDescription", "getEndDateTime", "getEventTimeZone", "getProductId", "getStartDateTime", "getTitle", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsAddToCalendarEventAttributes {
    private final String address;

    @NotNull
    private final List<String> description;
    private final String endDateTime;
    private final String eventTimeZone;
    private final String productId;

    @NotNull
    private final String startDateTime;

    @NotNull
    private final String title;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, new C66213f(C66302x2.f265857a), null, null, null, null, null};

    /* compiled from: SDUITripsAddToCalendarEventAttributes.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsAddToCalendarEventAttributes$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAddToCalendarEventAttributes;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsAddToCalendarEventAttributes> serializer() {
            return SDUITripsAddToCalendarEventAttributes$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripsAddToCalendarEventAttributes(int i14, String str, List list, String str2, String str3, String str4, String str5, String str6, C66281s2 c66281s2) {
        if (127 != (i14 & 127)) {
            C66206d2.m207664a(i14, 127, SDUITripsAddToCalendarEventAttributes$$serializer.INSTANCE.getDescriptor());
        }
        this.address = str;
        this.description = list;
        this.endDateTime = str2;
        this.eventTimeZone = str3;
        this.productId = str4;
        this.startDateTime = str5;
        this.title = str6;
    }

    public static /* synthetic */ SDUITripsAddToCalendarEventAttributes copy$default(SDUITripsAddToCalendarEventAttributes sDUITripsAddToCalendarEventAttributes, String str, List list, String str2, String str3, String str4, String str5, String str6, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUITripsAddToCalendarEventAttributes.address;
        }
        if ((i14 & 2) != 0) {
            list = sDUITripsAddToCalendarEventAttributes.description;
        }
        if ((i14 & 4) != 0) {
            str2 = sDUITripsAddToCalendarEventAttributes.endDateTime;
        }
        if ((i14 & 8) != 0) {
            str3 = sDUITripsAddToCalendarEventAttributes.eventTimeZone;
        }
        if ((i14 & 16) != 0) {
            str4 = sDUITripsAddToCalendarEventAttributes.productId;
        }
        if ((i14 & 32) != 0) {
            str5 = sDUITripsAddToCalendarEventAttributes.startDateTime;
        }
        if ((i14 & 64) != 0) {
            str6 = sDUITripsAddToCalendarEventAttributes.title;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        String str10 = str2;
        return sDUITripsAddToCalendarEventAttributes.copy(str, list, str10, str3, str9, str7, str8);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsAddToCalendarEventAttributes self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        C66302x2 c66302x2 = C66302x2.f265857a;
        output.mo196987z(serialDesc, 0, c66302x2, self.address);
        output.mo196976o(serialDesc, 1, interfaceC56343dArr[1], self.description);
        output.mo196987z(serialDesc, 2, c66302x2, self.endDateTime);
        output.mo196987z(serialDesc, 3, c66302x2, self.eventTimeZone);
        output.mo196987z(serialDesc, 4, c66302x2, self.productId);
        output.mo196984w(serialDesc, 5, self.startDateTime);
        output.mo196984w(serialDesc, 6, self.title);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    @NotNull
    public final List<String> component2() {
        return this.description;
    }

    /* renamed from: component3, reason: from getter */
    public final String getEndDateTime() {
        return this.endDateTime;
    }

    /* renamed from: component4, reason: from getter */
    public final String getEventTimeZone() {
        return this.eventTimeZone;
    }

    /* renamed from: component5, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getStartDateTime() {
        return this.startDateTime;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final SDUITripsAddToCalendarEventAttributes copy(String address, @NotNull List<String> description, String endDateTime, String eventTimeZone, String productId, @NotNull String startDateTime, @NotNull String title) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
        Intrinsics.checkNotNullParameter(title, "title");
        return new SDUITripsAddToCalendarEventAttributes(address, description, endDateTime, eventTimeZone, productId, startDateTime, title);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsAddToCalendarEventAttributes)) {
            return false;
        }
        SDUITripsAddToCalendarEventAttributes sDUITripsAddToCalendarEventAttributes = (SDUITripsAddToCalendarEventAttributes) other;
        return Intrinsics.m123810e(this.address, sDUITripsAddToCalendarEventAttributes.address) && Intrinsics.m123810e(this.description, sDUITripsAddToCalendarEventAttributes.description) && Intrinsics.m123810e(this.endDateTime, sDUITripsAddToCalendarEventAttributes.endDateTime) && Intrinsics.m123810e(this.eventTimeZone, sDUITripsAddToCalendarEventAttributes.eventTimeZone) && Intrinsics.m123810e(this.productId, sDUITripsAddToCalendarEventAttributes.productId) && Intrinsics.m123810e(this.startDateTime, sDUITripsAddToCalendarEventAttributes.startDateTime) && Intrinsics.m123810e(this.title, sDUITripsAddToCalendarEventAttributes.title);
    }

    public final String getAddress() {
        return this.address;
    }

    @NotNull
    public final List<String> getDescription() {
        return this.description;
    }

    public final String getEndDateTime() {
        return this.endDateTime;
    }

    public final String getEventTimeZone() {
        return this.eventTimeZone;
    }

    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final String getStartDateTime() {
        return this.startDateTime;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.address;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.description.hashCode()) * 31;
        String str2 = this.endDateTime;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.eventTimeZone;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.productId;
        return ((((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.startDateTime.hashCode()) * 31) + this.title.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUITripsAddToCalendarEventAttributes(address=" + this.address + ", description=" + this.description + ", endDateTime=" + this.endDateTime + ", eventTimeZone=" + this.eventTimeZone + ", productId=" + this.productId + ", startDateTime=" + this.startDateTime + ", title=" + this.title + ")";
    }

    public SDUITripsAddToCalendarEventAttributes(String str, @NotNull List<String> description, String str2, String str3, String str4, @NotNull String startDateTime, @NotNull String title) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
        Intrinsics.checkNotNullParameter(title, "title");
        this.address = str;
        this.description = description;
        this.endDateTime = str2;
        this.eventTimeZone = str3;
        this.productId = str4;
        this.startDateTime = startDateTime;
        this.title = title;
    }
}
