package w32;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.FlightsDetailAncillaryUpdateCriteriaInput;
import md0.ShoppingContextInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: BagDetailsUpdateInput.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lw32/d;", "", "Lmd0/u21;", "detailAncillaryUpdateCriteriaInput", "Lma/w0;", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Lmd0/u21;Lma/w0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u21;", "()Lmd0/u21;", "setDetailAncillaryUpdateCriteriaInput", "(Lmd0/u21;)V", "b", "Lma/w0;", "()Lma/w0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w32.d, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class BagDetailsUpdateInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public FlightsDetailAncillaryUpdateCriteriaInput detailAncillaryUpdateCriteriaInput;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    public BagDetailsUpdateInput(@NotNull FlightsDetailAncillaryUpdateCriteriaInput detailAncillaryUpdateCriteriaInput, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext) {
        Intrinsics.checkNotNullParameter(detailAncillaryUpdateCriteriaInput, "detailAncillaryUpdateCriteriaInput");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        this.detailAncillaryUpdateCriteriaInput = detailAncillaryUpdateCriteriaInput;
        this.shoppingContext = shoppingContext;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final FlightsDetailAncillaryUpdateCriteriaInput getDetailAncillaryUpdateCriteriaInput() {
        return this.detailAncillaryUpdateCriteriaInput;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<ShoppingContextInput> m247484b() {
        return this.shoppingContext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BagDetailsUpdateInput)) {
            return false;
        }
        BagDetailsUpdateInput bagDetailsUpdateInput = (BagDetailsUpdateInput) other;
        return Intrinsics.m123810e(this.detailAncillaryUpdateCriteriaInput, bagDetailsUpdateInput.detailAncillaryUpdateCriteriaInput) && Intrinsics.m123810e(this.shoppingContext, bagDetailsUpdateInput.shoppingContext);
    }

    public int hashCode() {
        return (this.detailAncillaryUpdateCriteriaInput.hashCode() * 31) + this.shoppingContext.hashCode();
    }

    @NotNull
    public String toString() {
        return "BagDetailsUpdateInput(detailAncillaryUpdateCriteriaInput=" + this.detailAncillaryUpdateCriteriaInput + ", shoppingContext=" + this.shoppingContext + ")";
    }

    public /* synthetic */ BagDetailsUpdateInput(FlightsDetailAncillaryUpdateCriteriaInput flightsDetailAncillaryUpdateCriteriaInput, AbstractC46506w0 abstractC46506w0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(flightsDetailAncillaryUpdateCriteriaInput, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0);
    }
}
