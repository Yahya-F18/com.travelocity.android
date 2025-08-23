package al2;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p724x1.C81400d;

/* compiled from: PriceAffirmMessagingViewModel.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0010\b\u0081\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, m122960d2 = {"Lal2/f;", "", "Lx1/d;", "primaryText", "", "linkText", "", "showPrequal", AppsFlyerConstants.PRICE, "<init>", "(Lx1/d;Ljava/lang/String;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lx1/d;", "b", "()Lx1/d;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "d", "getPrice", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: al2.f, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class PriceAffirmMessagingData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final C81400d primaryText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String linkText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean showPrequal;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String price;

    public PriceAffirmMessagingData(C81400d c81400d, String str, boolean z14, String str2) {
        this.primaryText = c81400d;
        this.linkText = str;
        this.showPrequal = z14;
        this.price = str2;
    }

    /* renamed from: a, reason: from getter */
    public final String getLinkText() {
        return this.linkText;
    }

    /* renamed from: b, reason: from getter */
    public final C81400d getPrimaryText() {
        return this.primaryText;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getShowPrequal() {
        return this.showPrequal;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceAffirmMessagingData)) {
            return false;
        }
        PriceAffirmMessagingData priceAffirmMessagingData = (PriceAffirmMessagingData) other;
        return Intrinsics.m123810e(this.primaryText, priceAffirmMessagingData.primaryText) && Intrinsics.m123810e(this.linkText, priceAffirmMessagingData.linkText) && this.showPrequal == priceAffirmMessagingData.showPrequal && Intrinsics.m123810e(this.price, priceAffirmMessagingData.price);
    }

    public int hashCode() {
        C81400d c81400d = this.primaryText;
        int iHashCode = (c81400d == null ? 0 : c81400d.hashCode()) * 31;
        String str = this.linkText;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.showPrequal)) * 31;
        String str2 = this.price;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        C81400d c81400d = this.primaryText;
        return "PriceAffirmMessagingData(primaryText=" + ((Object) c81400d) + ", linkText=" + this.linkText + ", showPrequal=" + this.showPrequal + ", price=" + this.price + ")";
    }
}
