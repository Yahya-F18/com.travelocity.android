package md0;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingFlightSearchCriteriaInput.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R%\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\f¨\u0006\u001a"}, m122960d2 = {"Lmd0/sq;", "", "Lma/w0;", "", "jcid", "", "Lmd0/j51;", "journeyCriteriaInput", CancelUrlParams.obid, "<init>", "(Lma/w0;Lma/w0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.sq, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class BookingServicingFlightSearchCriteriaInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> jcid;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<FlightsJourneyCriteriaInput>> journeyCriteriaInput;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String obid;

    /* JADX WARN: Multi-variable type inference failed */
    public BookingServicingFlightSearchCriteriaInput(@NotNull AbstractC46506w0<String> jcid, @NotNull AbstractC46506w0<? extends List<FlightsJourneyCriteriaInput>> journeyCriteriaInput, @NotNull String obid) {
        Intrinsics.checkNotNullParameter(jcid, "jcid");
        Intrinsics.checkNotNullParameter(journeyCriteriaInput, "journeyCriteriaInput");
        Intrinsics.checkNotNullParameter(obid, "obid");
        this.jcid = jcid;
        this.journeyCriteriaInput = journeyCriteriaInput;
        this.obid = obid;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m158137a() {
        return this.jcid;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<List<FlightsJourneyCriteriaInput>> m158138b() {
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
        if (!(other instanceof BookingServicingFlightSearchCriteriaInput)) {
            return false;
        }
        BookingServicingFlightSearchCriteriaInput bookingServicingFlightSearchCriteriaInput = (BookingServicingFlightSearchCriteriaInput) other;
        return Intrinsics.m123810e(this.jcid, bookingServicingFlightSearchCriteriaInput.jcid) && Intrinsics.m123810e(this.journeyCriteriaInput, bookingServicingFlightSearchCriteriaInput.journeyCriteriaInput) && Intrinsics.m123810e(this.obid, bookingServicingFlightSearchCriteriaInput.obid);
    }

    public int hashCode() {
        return (((this.jcid.hashCode() * 31) + this.journeyCriteriaInput.hashCode()) * 31) + this.obid.hashCode();
    }

    @NotNull
    public String toString() {
        return "BookingServicingFlightSearchCriteriaInput(jcid=" + this.jcid + ", journeyCriteriaInput=" + this.journeyCriteriaInput + ", obid=" + this.obid + ")";
    }
}
