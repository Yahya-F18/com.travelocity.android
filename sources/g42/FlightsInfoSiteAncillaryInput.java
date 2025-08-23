package g42;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.FlightsAncillaryCriteriaInput;
import md0.ShoppingContextInput;
import md0.i91;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsInfoSiteAncillaryInput.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ>\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lg42/b;", "", "Lmd0/b01;", "ancillaryCriteria", "Lma/w0;", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/i91;", "queryState", "<init>", "(Lmd0/b01;Lma/w0;Lma/w0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/b01;Lma/w0;Lma/w0;)Lg42/b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/b01;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/b01;", "b", "Lma/w0;", "e", "()Lma/w0;", "d", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: g42.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsInfoSiteAncillaryInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsAncillaryCriteriaInput ancillaryCriteria;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<i91> queryState;

    /* JADX WARN: Multi-variable type inference failed */
    public FlightsInfoSiteAncillaryInput(@NotNull FlightsAncillaryCriteriaInput ancillaryCriteria, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, @NotNull AbstractC46506w0<? extends i91> queryState) {
        Intrinsics.checkNotNullParameter(ancillaryCriteria, "ancillaryCriteria");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(queryState, "queryState");
        this.ancillaryCriteria = ancillaryCriteria;
        this.shoppingContext = shoppingContext;
        this.queryState = queryState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ FlightsInfoSiteAncillaryInput m86000b(FlightsInfoSiteAncillaryInput flightsInfoSiteAncillaryInput, FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            flightsAncillaryCriteriaInput = flightsInfoSiteAncillaryInput.ancillaryCriteria;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w0 = flightsInfoSiteAncillaryInput.shoppingContext;
        }
        if ((i14 & 4) != 0) {
            abstractC46506w02 = flightsInfoSiteAncillaryInput.queryState;
        }
        return flightsInfoSiteAncillaryInput.m86001a(flightsAncillaryCriteriaInput, abstractC46506w0, abstractC46506w02);
    }

    @NotNull
    /* renamed from: a */
    public final FlightsInfoSiteAncillaryInput m86001a(@NotNull FlightsAncillaryCriteriaInput ancillaryCriteria, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, @NotNull AbstractC46506w0<? extends i91> queryState) {
        Intrinsics.checkNotNullParameter(ancillaryCriteria, "ancillaryCriteria");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(queryState, "queryState");
        return new FlightsInfoSiteAncillaryInput(ancillaryCriteria, shoppingContext, queryState);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final FlightsAncillaryCriteriaInput getAncillaryCriteria() {
        return this.ancillaryCriteria;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<i91> m86003d() {
        return this.queryState;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<ShoppingContextInput> m86004e() {
        return this.shoppingContext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsInfoSiteAncillaryInput)) {
            return false;
        }
        FlightsInfoSiteAncillaryInput flightsInfoSiteAncillaryInput = (FlightsInfoSiteAncillaryInput) other;
        return Intrinsics.m123810e(this.ancillaryCriteria, flightsInfoSiteAncillaryInput.ancillaryCriteria) && Intrinsics.m123810e(this.shoppingContext, flightsInfoSiteAncillaryInput.shoppingContext) && Intrinsics.m123810e(this.queryState, flightsInfoSiteAncillaryInput.queryState);
    }

    public int hashCode() {
        return (((this.ancillaryCriteria.hashCode() * 31) + this.shoppingContext.hashCode()) * 31) + this.queryState.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsInfoSiteAncillaryInput(ancillaryCriteria=" + this.ancillaryCriteria + ", shoppingContext=" + this.shoppingContext + ", queryState=" + this.queryState + ")";
    }

    public /* synthetic */ FlightsInfoSiteAncillaryInput(FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(flightsAncillaryCriteriaInput, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02);
    }
}
