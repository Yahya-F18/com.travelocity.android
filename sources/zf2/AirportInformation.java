package zf2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mk.ProductShoppingCrossSellDetailsQuery;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: GTInterceptUiState.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ*\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lzf2/a;", "", "", PillElement.JSON_PROPERTY_LABEL, "Luz2/d;", "Lmk/b$b;", "productShoppingDataResponse", "<init>", "(Ljava/lang/String;Luz2/d;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Luz2/d;)Lzf2/a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Luz2/d;", "d", "()Luz2/d;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zf2.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class AirportInformation {

    /* renamed from: c */
    public static final int f360917c = AbstractC76863d.f311893d;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC76863d<ProductShoppingCrossSellDetailsQuery.Data> productShoppingDataResponse;

    public AirportInformation(@NotNull String label, @NotNull AbstractC76863d<ProductShoppingCrossSellDetailsQuery.Data> productShoppingDataResponse) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(productShoppingDataResponse, "productShoppingDataResponse");
        this.label = label;
        this.productShoppingDataResponse = productShoppingDataResponse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ AirportInformation m273913b(AirportInformation airportInformation, String str, AbstractC76863d abstractC76863d, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = airportInformation.label;
        }
        if ((i14 & 2) != 0) {
            abstractC76863d = airportInformation.productShoppingDataResponse;
        }
        return airportInformation.m273914a(str, abstractC76863d);
    }

    @NotNull
    /* renamed from: a */
    public final AirportInformation m273914a(@NotNull String label, @NotNull AbstractC76863d<ProductShoppingCrossSellDetailsQuery.Data> productShoppingDataResponse) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(productShoppingDataResponse, "productShoppingDataResponse");
        return new AirportInformation(label, productShoppingDataResponse);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC76863d<ProductShoppingCrossSellDetailsQuery.Data> m273916d() {
        return this.productShoppingDataResponse;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AirportInformation)) {
            return false;
        }
        AirportInformation airportInformation = (AirportInformation) other;
        return Intrinsics.m123810e(this.label, airportInformation.label) && Intrinsics.m123810e(this.productShoppingDataResponse, airportInformation.productShoppingDataResponse);
    }

    public int hashCode() {
        return (this.label.hashCode() * 31) + this.productShoppingDataResponse.hashCode();
    }

    @NotNull
    public String toString() {
        return "AirportInformation(label=" + this.label + ", productShoppingDataResponse=" + this.productShoppingDataResponse + ")";
    }
}
