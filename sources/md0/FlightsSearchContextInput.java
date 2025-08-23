package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSearchContextInput.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b0\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0092\u0001\u0010\u0012\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00022\u0016\b\u0002\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00022\u0016\b\u0002\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b0\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b!\u0010\u001eR%\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b\"\u0010\u001eR\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b#\u0010\u001eR%\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b$\u0010\u001eR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b#\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Lmd0/o91;", "", "Lma/w0;", "", "hasCreditRedemptionIntent", "", UrlParamsAndKeys.jcidParam, UrlParamsAndKeys.obidParam, "", "Lmd0/hx1;", "previousFlightSelections", "previousOriginalBookingId", "Lmd0/p91;", "searchCriteriaMismatch", "Lmd0/ud1;", "tripType", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lmd0/ud1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lmd0/ud1;)Lmd0/o91;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lma/w0;", "b", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "Lmd0/ud1;", "i", "()Lmd0/ud1;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.o91, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class FlightsSearchContextInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> hasCreditRedemptionIntent;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> journeysContinuationId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> originalBookingId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<JourneyFlightSelectionInput>> previousFlightSelections;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> previousOriginalBookingId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<p91>> searchCriteriaMismatch;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final ud1 tripType;

    /* JADX WARN: Multi-variable type inference failed */
    public FlightsSearchContextInput(@NotNull AbstractC46506w0<Boolean> hasCreditRedemptionIntent, @NotNull AbstractC46506w0<String> journeysContinuationId, @NotNull AbstractC46506w0<String> originalBookingId, @NotNull AbstractC46506w0<? extends List<JourneyFlightSelectionInput>> previousFlightSelections, @NotNull AbstractC46506w0<String> previousOriginalBookingId, @NotNull AbstractC46506w0<? extends List<? extends p91>> searchCriteriaMismatch, @NotNull ud1 tripType) {
        Intrinsics.checkNotNullParameter(hasCreditRedemptionIntent, "hasCreditRedemptionIntent");
        Intrinsics.checkNotNullParameter(journeysContinuationId, "journeysContinuationId");
        Intrinsics.checkNotNullParameter(originalBookingId, "originalBookingId");
        Intrinsics.checkNotNullParameter(previousFlightSelections, "previousFlightSelections");
        Intrinsics.checkNotNullParameter(previousOriginalBookingId, "previousOriginalBookingId");
        Intrinsics.checkNotNullParameter(searchCriteriaMismatch, "searchCriteriaMismatch");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        this.hasCreditRedemptionIntent = hasCreditRedemptionIntent;
        this.journeysContinuationId = journeysContinuationId;
        this.originalBookingId = originalBookingId;
        this.previousFlightSelections = previousFlightSelections;
        this.previousOriginalBookingId = previousOriginalBookingId;
        this.searchCriteriaMismatch = searchCriteriaMismatch;
        this.tripType = tripType;
    }

    /* renamed from: b */
    public static /* synthetic */ FlightsSearchContextInput m154920b(FlightsSearchContextInput flightsSearchContextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, ud1 ud1Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC46506w0 = flightsSearchContextInput.hasCreditRedemptionIntent;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w02 = flightsSearchContextInput.journeysContinuationId;
        }
        if ((i14 & 4) != 0) {
            abstractC46506w03 = flightsSearchContextInput.originalBookingId;
        }
        if ((i14 & 8) != 0) {
            abstractC46506w04 = flightsSearchContextInput.previousFlightSelections;
        }
        if ((i14 & 16) != 0) {
            abstractC46506w05 = flightsSearchContextInput.previousOriginalBookingId;
        }
        if ((i14 & 32) != 0) {
            abstractC46506w06 = flightsSearchContextInput.searchCriteriaMismatch;
        }
        if ((i14 & 64) != 0) {
            ud1Var = flightsSearchContextInput.tripType;
        }
        AbstractC46506w0 abstractC46506w07 = abstractC46506w06;
        ud1 ud1Var2 = ud1Var;
        AbstractC46506w0 abstractC46506w08 = abstractC46506w05;
        AbstractC46506w0 abstractC46506w09 = abstractC46506w03;
        return flightsSearchContextInput.m154921a(abstractC46506w0, abstractC46506w02, abstractC46506w09, abstractC46506w04, abstractC46506w08, abstractC46506w07, ud1Var2);
    }

    @NotNull
    /* renamed from: a */
    public final FlightsSearchContextInput m154921a(@NotNull AbstractC46506w0<Boolean> hasCreditRedemptionIntent, @NotNull AbstractC46506w0<String> journeysContinuationId, @NotNull AbstractC46506w0<String> originalBookingId, @NotNull AbstractC46506w0<? extends List<JourneyFlightSelectionInput>> previousFlightSelections, @NotNull AbstractC46506w0<String> previousOriginalBookingId, @NotNull AbstractC46506w0<? extends List<? extends p91>> searchCriteriaMismatch, @NotNull ud1 tripType) {
        Intrinsics.checkNotNullParameter(hasCreditRedemptionIntent, "hasCreditRedemptionIntent");
        Intrinsics.checkNotNullParameter(journeysContinuationId, "journeysContinuationId");
        Intrinsics.checkNotNullParameter(originalBookingId, "originalBookingId");
        Intrinsics.checkNotNullParameter(previousFlightSelections, "previousFlightSelections");
        Intrinsics.checkNotNullParameter(previousOriginalBookingId, "previousOriginalBookingId");
        Intrinsics.checkNotNullParameter(searchCriteriaMismatch, "searchCriteriaMismatch");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        return new FlightsSearchContextInput(hasCreditRedemptionIntent, journeysContinuationId, originalBookingId, previousFlightSelections, previousOriginalBookingId, searchCriteriaMismatch, tripType);
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<Boolean> m154922c() {
        return this.hasCreditRedemptionIntent;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m154923d() {
        return this.journeysContinuationId;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m154924e() {
        return this.originalBookingId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsSearchContextInput)) {
            return false;
        }
        FlightsSearchContextInput flightsSearchContextInput = (FlightsSearchContextInput) other;
        return Intrinsics.m123810e(this.hasCreditRedemptionIntent, flightsSearchContextInput.hasCreditRedemptionIntent) && Intrinsics.m123810e(this.journeysContinuationId, flightsSearchContextInput.journeysContinuationId) && Intrinsics.m123810e(this.originalBookingId, flightsSearchContextInput.originalBookingId) && Intrinsics.m123810e(this.previousFlightSelections, flightsSearchContextInput.previousFlightSelections) && Intrinsics.m123810e(this.previousOriginalBookingId, flightsSearchContextInput.previousOriginalBookingId) && Intrinsics.m123810e(this.searchCriteriaMismatch, flightsSearchContextInput.searchCriteriaMismatch) && this.tripType == flightsSearchContextInput.tripType;
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<List<JourneyFlightSelectionInput>> m154925f() {
        return this.previousFlightSelections;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<String> m154926g() {
        return this.previousOriginalBookingId;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<List<p91>> m154927h() {
        return this.searchCriteriaMismatch;
    }

    public int hashCode() {
        return (((((((((((this.hasCreditRedemptionIntent.hashCode() * 31) + this.journeysContinuationId.hashCode()) * 31) + this.originalBookingId.hashCode()) * 31) + this.previousFlightSelections.hashCode()) * 31) + this.previousOriginalBookingId.hashCode()) * 31) + this.searchCriteriaMismatch.hashCode()) * 31) + this.tripType.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final ud1 getTripType() {
        return this.tripType;
    }

    @NotNull
    public String toString() {
        return "FlightsSearchContextInput(hasCreditRedemptionIntent=" + this.hasCreditRedemptionIntent + ", journeysContinuationId=" + this.journeysContinuationId + ", originalBookingId=" + this.originalBookingId + ", previousFlightSelections=" + this.previousFlightSelections + ", previousOriginalBookingId=" + this.previousOriginalBookingId + ", searchCriteriaMismatch=" + this.searchCriteriaMismatch + ", tripType=" + this.tripType + ")";
    }

    public /* synthetic */ FlightsSearchContextInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, ud1 ud1Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, ud1Var);
    }
}
