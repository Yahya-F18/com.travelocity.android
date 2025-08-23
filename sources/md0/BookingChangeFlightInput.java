package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingChangeFlightInput.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B¥\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u001f\u0010\u001eR\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b \u0010\u001eR\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b!\u0010\u001eR\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b\"\u0010\u001eR%\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b#\u0010\u001eR\u0017\u0010\u000e\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010\u0014R\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001d\u001a\u0004\b&\u0010\u001eR\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001d\u001a\u0004\b'\u0010\u001e¨\u0006("}, m122960d2 = {"Lmd0/nn;", "", "Lma/w0;", "", CancelUrlParams.airRecordLocatorParam, "Lmd0/sp;", "client", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "Lmd0/uy0;", "flightSearchCriteria", "opaqueId", "", "Lmd0/np;", "selectedChanges", "tripId", "tripItemId", "tripViewId", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Ljava/lang/String;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "Ljava/lang/String;", "h", "i", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.nn, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class BookingChangeFlightInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> airRecordLocator;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<EnumC50532sp> client;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> conversationId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightSearchCriteriaInput> flightSearchCriteria;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> opaqueId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<BookingServicingChangeSelectionInput>> selectedChanges;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> tripItemId;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> tripViewId;

    /* JADX WARN: Multi-variable type inference failed */
    public BookingChangeFlightInput(@NotNull AbstractC46506w0<String> airRecordLocator, @NotNull AbstractC46506w0<? extends EnumC50532sp> client, @NotNull AbstractC46506w0<String> conversationId, @NotNull AbstractC46506w0<FlightSearchCriteriaInput> flightSearchCriteria, @NotNull AbstractC46506w0<String> opaqueId, @NotNull AbstractC46506w0<? extends List<BookingServicingChangeSelectionInput>> selectedChanges, @NotNull String tripId, @NotNull AbstractC46506w0<String> tripItemId, @NotNull AbstractC46506w0<String> tripViewId) {
        Intrinsics.checkNotNullParameter(airRecordLocator, "airRecordLocator");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(flightSearchCriteria, "flightSearchCriteria");
        Intrinsics.checkNotNullParameter(opaqueId, "opaqueId");
        Intrinsics.checkNotNullParameter(selectedChanges, "selectedChanges");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        this.airRecordLocator = airRecordLocator;
        this.client = client;
        this.conversationId = conversationId;
        this.flightSearchCriteria = flightSearchCriteria;
        this.opaqueId = opaqueId;
        this.selectedChanges = selectedChanges;
        this.tripId = tripId;
        this.tripItemId = tripItemId;
        this.tripViewId = tripViewId;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m154497a() {
        return this.airRecordLocator;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<EnumC50532sp> m154498b() {
        return this.client;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m154499c() {
        return this.conversationId;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<FlightSearchCriteriaInput> m154500d() {
        return this.flightSearchCriteria;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m154501e() {
        return this.opaqueId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingChangeFlightInput)) {
            return false;
        }
        BookingChangeFlightInput bookingChangeFlightInput = (BookingChangeFlightInput) other;
        return Intrinsics.m123810e(this.airRecordLocator, bookingChangeFlightInput.airRecordLocator) && Intrinsics.m123810e(this.client, bookingChangeFlightInput.client) && Intrinsics.m123810e(this.conversationId, bookingChangeFlightInput.conversationId) && Intrinsics.m123810e(this.flightSearchCriteria, bookingChangeFlightInput.flightSearchCriteria) && Intrinsics.m123810e(this.opaqueId, bookingChangeFlightInput.opaqueId) && Intrinsics.m123810e(this.selectedChanges, bookingChangeFlightInput.selectedChanges) && Intrinsics.m123810e(this.tripId, bookingChangeFlightInput.tripId) && Intrinsics.m123810e(this.tripItemId, bookingChangeFlightInput.tripItemId) && Intrinsics.m123810e(this.tripViewId, bookingChangeFlightInput.tripViewId);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<List<BookingServicingChangeSelectionInput>> m154502f() {
        return this.selectedChanges;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<String> m154504h() {
        return this.tripItemId;
    }

    public int hashCode() {
        return (((((((((((((((this.airRecordLocator.hashCode() * 31) + this.client.hashCode()) * 31) + this.conversationId.hashCode()) * 31) + this.flightSearchCriteria.hashCode()) * 31) + this.opaqueId.hashCode()) * 31) + this.selectedChanges.hashCode()) * 31) + this.tripId.hashCode()) * 31) + this.tripItemId.hashCode()) * 31) + this.tripViewId.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC46506w0<String> m154505i() {
        return this.tripViewId;
    }

    @NotNull
    public String toString() {
        return "BookingChangeFlightInput(airRecordLocator=" + this.airRecordLocator + ", client=" + this.client + ", conversationId=" + this.conversationId + ", flightSearchCriteria=" + this.flightSearchCriteria + ", opaqueId=" + this.opaqueId + ", selectedChanges=" + this.selectedChanges + ", tripId=" + this.tripId + ", tripItemId=" + this.tripItemId + ", tripViewId=" + this.tripViewId + ")";
    }

    public /* synthetic */ BookingChangeFlightInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, String str, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, str, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07, (i14 & 256) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w08);
    }
}
