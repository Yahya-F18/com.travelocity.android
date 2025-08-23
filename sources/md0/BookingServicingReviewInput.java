package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingReviewInput.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lmd0/xs;", "", "Lma/w0;", "Lmd0/oq;", "flightReviewInput", "Lmd0/yr;", "lodgingReviewInput", "<init>", "(Lma/w0;Lma/w0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.xs, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class BookingServicingReviewInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<BookingServicingFlightInput> flightReviewInput;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<BookingServicingLodgingReviewInput> lodgingReviewInput;

    /* JADX WARN: Multi-variable type inference failed */
    public BookingServicingReviewInput() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<BookingServicingFlightInput> m162462a() {
        return this.flightReviewInput;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<BookingServicingLodgingReviewInput> m162463b() {
        return this.lodgingReviewInput;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingReviewInput)) {
            return false;
        }
        BookingServicingReviewInput bookingServicingReviewInput = (BookingServicingReviewInput) other;
        return Intrinsics.m123810e(this.flightReviewInput, bookingServicingReviewInput.flightReviewInput) && Intrinsics.m123810e(this.lodgingReviewInput, bookingServicingReviewInput.lodgingReviewInput);
    }

    public int hashCode() {
        return (this.flightReviewInput.hashCode() * 31) + this.lodgingReviewInput.hashCode();
    }

    @NotNull
    public String toString() {
        return "BookingServicingReviewInput(flightReviewInput=" + this.flightReviewInput + ", lodgingReviewInput=" + this.lodgingReviewInput + ")";
    }

    public BookingServicingReviewInput(@NotNull AbstractC46506w0<BookingServicingFlightInput> flightReviewInput, @NotNull AbstractC46506w0<BookingServicingLodgingReviewInput> lodgingReviewInput) {
        Intrinsics.checkNotNullParameter(flightReviewInput, "flightReviewInput");
        Intrinsics.checkNotNullParameter(lodgingReviewInput, "lodgingReviewInput");
        this.flightReviewInput = flightReviewInput;
        this.lodgingReviewInput = lodgingReviewInput;
    }

    public /* synthetic */ BookingServicingReviewInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02);
    }
}
