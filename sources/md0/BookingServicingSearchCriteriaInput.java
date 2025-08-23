package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingSearchCriteriaInput.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\u0017R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, m122960d2 = {"Lmd0/ct;", "", "Lma/w0;", "Lmd0/sq;", "flightCriteriaInput", "Lmd0/tq;", "flightInput", "Lmd0/as;", "lodgingInput", "<init>", "(Lma/w0;Lma/w0;Lma/w0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.ct, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class BookingServicingSearchCriteriaInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<BookingServicingFlightSearchCriteriaInput> flightCriteriaInput;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<BookingServicingFlightSearchInput> flightInput;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<BookingServicingLodgingSearchInput> lodgingInput;

    public BookingServicingSearchCriteriaInput() {
        this(null, null, null, 7, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<BookingServicingFlightSearchCriteriaInput> m148497a() {
        return this.flightCriteriaInput;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<BookingServicingFlightSearchInput> m148498b() {
        return this.flightInput;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<BookingServicingLodgingSearchInput> m148499c() {
        return this.lodgingInput;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingSearchCriteriaInput)) {
            return false;
        }
        BookingServicingSearchCriteriaInput bookingServicingSearchCriteriaInput = (BookingServicingSearchCriteriaInput) other;
        return Intrinsics.m123810e(this.flightCriteriaInput, bookingServicingSearchCriteriaInput.flightCriteriaInput) && Intrinsics.m123810e(this.flightInput, bookingServicingSearchCriteriaInput.flightInput) && Intrinsics.m123810e(this.lodgingInput, bookingServicingSearchCriteriaInput.lodgingInput);
    }

    public int hashCode() {
        return (((this.flightCriteriaInput.hashCode() * 31) + this.flightInput.hashCode()) * 31) + this.lodgingInput.hashCode();
    }

    @NotNull
    public String toString() {
        return "BookingServicingSearchCriteriaInput(flightCriteriaInput=" + this.flightCriteriaInput + ", flightInput=" + this.flightInput + ", lodgingInput=" + this.lodgingInput + ")";
    }

    public BookingServicingSearchCriteriaInput(@NotNull AbstractC46506w0<BookingServicingFlightSearchCriteriaInput> flightCriteriaInput, @NotNull AbstractC46506w0<BookingServicingFlightSearchInput> flightInput, @NotNull AbstractC46506w0<BookingServicingLodgingSearchInput> lodgingInput) {
        Intrinsics.checkNotNullParameter(flightCriteriaInput, "flightCriteriaInput");
        Intrinsics.checkNotNullParameter(flightInput, "flightInput");
        Intrinsics.checkNotNullParameter(lodgingInput, "lodgingInput");
        this.flightCriteriaInput = flightCriteriaInput;
        this.flightInput = flightInput;
        this.lodgingInput = lodgingInput;
    }

    public /* synthetic */ BookingServicingSearchCriteriaInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03);
    }
}
