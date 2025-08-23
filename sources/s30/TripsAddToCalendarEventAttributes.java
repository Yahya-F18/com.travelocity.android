package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsAddToCalendarEventAttributes.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b\u0017\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0018\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0018\u001a\u0004\b \u0010\u000e¨\u0006$"}, m122960d2 = {"Ls30/p2;", "Lma/m0;", "", PlaceTypes.ADDRESS, "", "description", "endDateTime", "eventTimeZone", "productId", "startDateTime", "title", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "h", "i", "j", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.p2, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsAddToCalendarEventAttributes implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String address;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> description;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String endDateTime;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String eventTimeZone;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String productId;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String startDateTime;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    public TripsAddToCalendarEventAttributes(String str, @NotNull List<String> description, String str2, String str3, String str4, @NotNull String startDateTime, @NotNull String title) {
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

    /* renamed from: a, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    @NotNull
    /* renamed from: b */
    public final List<String> m212020b() {
        return this.description;
    }

    /* renamed from: c, reason: from getter */
    public final String getEndDateTime() {
        return this.endDateTime;
    }

    /* renamed from: d, reason: from getter */
    public final String getEventTimeZone() {
        return this.eventTimeZone;
    }

    /* renamed from: e, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsAddToCalendarEventAttributes)) {
            return false;
        }
        TripsAddToCalendarEventAttributes tripsAddToCalendarEventAttributes = (TripsAddToCalendarEventAttributes) other;
        return Intrinsics.m123810e(this.address, tripsAddToCalendarEventAttributes.address) && Intrinsics.m123810e(this.description, tripsAddToCalendarEventAttributes.description) && Intrinsics.m123810e(this.endDateTime, tripsAddToCalendarEventAttributes.endDateTime) && Intrinsics.m123810e(this.eventTimeZone, tripsAddToCalendarEventAttributes.eventTimeZone) && Intrinsics.m123810e(this.productId, tripsAddToCalendarEventAttributes.productId) && Intrinsics.m123810e(this.startDateTime, tripsAddToCalendarEventAttributes.startDateTime) && Intrinsics.m123810e(this.title, tripsAddToCalendarEventAttributes.title);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getStartDateTime() {
        return this.startDateTime;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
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
        return "TripsAddToCalendarEventAttributes(address=" + this.address + ", description=" + this.description + ", endDateTime=" + this.endDateTime + ", eventTimeZone=" + this.eventTimeZone + ", productId=" + this.productId + ", startDateTime=" + this.startDateTime + ", title=" + this.title + ")";
    }
}
