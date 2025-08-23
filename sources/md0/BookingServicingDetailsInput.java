package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingDetailsInput.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lmd0/dq;", "", "Lma/w0;", "Lmd0/cq;", "flightsCriteriaInput", "<init>", "(Lma/w0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.dq, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class BookingServicingDetailsInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<BookingServicingDetailsFlightInput> flightsCriteriaInput;

    /* JADX WARN: Multi-variable type inference failed */
    public BookingServicingDetailsInput() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<BookingServicingDetailsFlightInput> m149004a() {
        return this.flightsCriteriaInput;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof BookingServicingDetailsInput) && Intrinsics.m123810e(this.flightsCriteriaInput, ((BookingServicingDetailsInput) other).flightsCriteriaInput);
    }

    public int hashCode() {
        return this.flightsCriteriaInput.hashCode();
    }

    @NotNull
    public String toString() {
        return "BookingServicingDetailsInput(flightsCriteriaInput=" + this.flightsCriteriaInput + ")";
    }

    public BookingServicingDetailsInput(@NotNull AbstractC46506w0<BookingServicingDetailsFlightInput> flightsCriteriaInput) {
        Intrinsics.checkNotNullParameter(flightsCriteriaInput, "flightsCriteriaInput");
        this.flightsCriteriaInput = flightsCriteriaInput;
    }

    public /* synthetic */ BookingServicingDetailsInput(AbstractC46506w0 abstractC46506w0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0);
    }
}
