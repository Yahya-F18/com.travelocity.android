package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsCarryOnBagBasedFilterValueInput.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u001f\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lmd0/w11;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/vy;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/vy;", "()Lmd0/vy;", "carryOnBag", "Lma/w0;", "b", "Lma/w0;", "()Lma/w0;", "displayToast", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.w11, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class FlightsCarryOnBagBasedFilterValueInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC51194vy carryOnBag;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> displayToast;

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC51194vy getCarryOnBag() {
        return this.carryOnBag;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<Boolean> m161513b() {
        return this.displayToast;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsCarryOnBagBasedFilterValueInput)) {
            return false;
        }
        FlightsCarryOnBagBasedFilterValueInput flightsCarryOnBagBasedFilterValueInput = (FlightsCarryOnBagBasedFilterValueInput) other;
        return this.carryOnBag == flightsCarryOnBagBasedFilterValueInput.carryOnBag && Intrinsics.m123810e(this.displayToast, flightsCarryOnBagBasedFilterValueInput.displayToast);
    }

    public int hashCode() {
        return (this.carryOnBag.hashCode() * 31) + this.displayToast.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsCarryOnBagBasedFilterValueInput(carryOnBag=" + this.carryOnBag + ", displayToast=" + this.displayToast + ")";
    }
}
