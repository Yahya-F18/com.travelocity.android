package md0;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrimaryProductShoppingCriteriaInput.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001c\u0010\u001bR\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001d\u0010\u001bR\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001e\u0010\u001bR\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b\u001f\u0010\u001b¨\u0006 "}, m122960d2 = {"Lmd0/jw2;", "", "Lma/w0;", "Lmd0/wv2;", "car", "Lmd0/yv2;", "cruise", "Lmd0/dw2;", Constants.PRODUCT_FLIGHT, "Lmd0/hw2;", "groundTransportation", "Lmd0/lw2;", "property", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.jw2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class PrimaryProductShoppingCriteriaInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PrimaryCarCriteriaInput> car;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PrimaryCruiseCriteriaInput> cruise;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PrimaryFlightCriteriaInput> flight;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PrimaryGroundTransfersCriteriaInput> groundTransportation;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PrimaryPropertyCriteriaInput> property;

    public PrimaryProductShoppingCriteriaInput() {
        this(null, null, null, null, null, 31, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<PrimaryCarCriteriaInput> m152375a() {
        return this.car;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<PrimaryCruiseCriteriaInput> m152376b() {
        return this.cruise;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<PrimaryFlightCriteriaInput> m152377c() {
        return this.flight;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<PrimaryGroundTransfersCriteriaInput> m152378d() {
        return this.groundTransportation;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<PrimaryPropertyCriteriaInput> m152379e() {
        return this.property;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrimaryProductShoppingCriteriaInput)) {
            return false;
        }
        PrimaryProductShoppingCriteriaInput primaryProductShoppingCriteriaInput = (PrimaryProductShoppingCriteriaInput) other;
        return Intrinsics.m123810e(this.car, primaryProductShoppingCriteriaInput.car) && Intrinsics.m123810e(this.cruise, primaryProductShoppingCriteriaInput.cruise) && Intrinsics.m123810e(this.flight, primaryProductShoppingCriteriaInput.flight) && Intrinsics.m123810e(this.groundTransportation, primaryProductShoppingCriteriaInput.groundTransportation) && Intrinsics.m123810e(this.property, primaryProductShoppingCriteriaInput.property);
    }

    public int hashCode() {
        return (((((((this.car.hashCode() * 31) + this.cruise.hashCode()) * 31) + this.flight.hashCode()) * 31) + this.groundTransportation.hashCode()) * 31) + this.property.hashCode();
    }

    @NotNull
    public String toString() {
        return "PrimaryProductShoppingCriteriaInput(car=" + this.car + ", cruise=" + this.cruise + ", flight=" + this.flight + ", groundTransportation=" + this.groundTransportation + ", property=" + this.property + ")";
    }

    public PrimaryProductShoppingCriteriaInput(@NotNull AbstractC46506w0<PrimaryCarCriteriaInput> car, @NotNull AbstractC46506w0<PrimaryCruiseCriteriaInput> cruise, @NotNull AbstractC46506w0<PrimaryFlightCriteriaInput> flight, @NotNull AbstractC46506w0<PrimaryGroundTransfersCriteriaInput> groundTransportation, @NotNull AbstractC46506w0<PrimaryPropertyCriteriaInput> property) {
        Intrinsics.checkNotNullParameter(car, "car");
        Intrinsics.checkNotNullParameter(cruise, "cruise");
        Intrinsics.checkNotNullParameter(flight, "flight");
        Intrinsics.checkNotNullParameter(groundTransportation, "groundTransportation");
        Intrinsics.checkNotNullParameter(property, "property");
        this.car = car;
        this.cruise = cruise;
        this.flight = flight;
        this.groundTransportation = groundTransportation;
        this.property = property;
    }

    public /* synthetic */ PrimaryProductShoppingCriteriaInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05);
    }
}
