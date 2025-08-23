package gc2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.lodging.dynamicOffer.data.PropertyNaturalKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightDetailsCardData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, m122960d2 = {"Lgc2/f;", "", "", "misId", "priceToken", "Lcom/eg/shareduicomponents/lodging/dynamicOffer/data/PropertyNaturalKey;", "propertyNaturalKey", "action", "paramsId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/eg/shareduicomponents/lodging/dynamicOffer/data/PropertyNaturalKey;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lcom/eg/shareduicomponents/lodging/dynamicOffer/data/PropertyNaturalKey;", "d", "()Lcom/eg/shareduicomponents/lodging/dynamicOffer/data/PropertyNaturalKey;", "e", "getParamsId", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gc2.f, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ProductActionParamFragment {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String misId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String priceToken;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final PropertyNaturalKey propertyNaturalKey;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String action;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String paramsId;

    public ProductActionParamFragment(String str, String str2, PropertyNaturalKey propertyNaturalKey, String str3, String str4) {
        this.misId = str;
        this.priceToken = str2;
        this.propertyNaturalKey = propertyNaturalKey;
        this.action = str3;
        this.paramsId = str4;
    }

    /* renamed from: a, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* renamed from: b, reason: from getter */
    public final String getMisId() {
        return this.misId;
    }

    /* renamed from: c, reason: from getter */
    public final String getPriceToken() {
        return this.priceToken;
    }

    /* renamed from: d, reason: from getter */
    public final PropertyNaturalKey getPropertyNaturalKey() {
        return this.propertyNaturalKey;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductActionParamFragment)) {
            return false;
        }
        ProductActionParamFragment productActionParamFragment = (ProductActionParamFragment) other;
        return Intrinsics.m123810e(this.misId, productActionParamFragment.misId) && Intrinsics.m123810e(this.priceToken, productActionParamFragment.priceToken) && Intrinsics.m123810e(this.propertyNaturalKey, productActionParamFragment.propertyNaturalKey) && Intrinsics.m123810e(this.action, productActionParamFragment.action) && Intrinsics.m123810e(this.paramsId, productActionParamFragment.paramsId);
    }

    public int hashCode() {
        String str = this.misId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.priceToken;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        PropertyNaturalKey propertyNaturalKey = this.propertyNaturalKey;
        int iHashCode3 = (iHashCode2 + (propertyNaturalKey == null ? 0 : propertyNaturalKey.hashCode())) * 31;
        String str3 = this.action;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.paramsId;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProductActionParamFragment(misId=" + this.misId + ", priceToken=" + this.priceToken + ", propertyNaturalKey=" + this.propertyNaturalKey + ", action=" + this.action + ", paramsId=" + this.paramsId + ")";
    }
}
