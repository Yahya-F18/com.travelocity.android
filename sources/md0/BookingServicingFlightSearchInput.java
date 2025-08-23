package md0;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingFlightSearchInput.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR%\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00110\f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0004¨\u0006\u0018"}, m122960d2 = {"Lmd0/tq;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "jcid", "", "Lmd0/j51;", "b", "journeyCriteriaInput", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", CancelUrlParams.obid, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.tq, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class BookingServicingFlightSearchInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> jcid;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<FlightsJourneyCriteriaInput>> journeyCriteriaInput;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String obid;

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m158719a() {
        return this.jcid;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<List<FlightsJourneyCriteriaInput>> m158720b() {
        return this.journeyCriteriaInput;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getObid() {
        return this.obid;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingFlightSearchInput)) {
            return false;
        }
        BookingServicingFlightSearchInput bookingServicingFlightSearchInput = (BookingServicingFlightSearchInput) other;
        return Intrinsics.m123810e(this.jcid, bookingServicingFlightSearchInput.jcid) && Intrinsics.m123810e(this.journeyCriteriaInput, bookingServicingFlightSearchInput.journeyCriteriaInput) && Intrinsics.m123810e(this.obid, bookingServicingFlightSearchInput.obid);
    }

    public int hashCode() {
        return (((this.jcid.hashCode() * 31) + this.journeyCriteriaInput.hashCode()) * 31) + this.obid.hashCode();
    }

    @NotNull
    public String toString() {
        return "BookingServicingFlightSearchInput(jcid=" + this.jcid + ", journeyCriteriaInput=" + this.journeyCriteriaInput + ", obid=" + this.obid + ")";
    }
}
