package ga2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PostPurchaseUI.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lga2/a;", "", "", "showBanner", "", "uiBannerId", "<init>", "(ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "b", "Ljava/lang/String;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ga2.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PostPurchaseBannerData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean showBanner;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String uiBannerId;

    /* JADX WARN: Multi-variable type inference failed */
    public PostPurchaseBannerData() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getShowBanner() {
        return this.showBanner;
    }

    /* renamed from: b, reason: from getter */
    public final String getUiBannerId() {
        return this.uiBannerId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostPurchaseBannerData)) {
            return false;
        }
        PostPurchaseBannerData postPurchaseBannerData = (PostPurchaseBannerData) other;
        return this.showBanner == postPurchaseBannerData.showBanner && Intrinsics.m123810e(this.uiBannerId, postPurchaseBannerData.uiBannerId);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.showBanner) * 31;
        String str = this.uiBannerId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "PostPurchaseBannerData(showBanner=" + this.showBanner + ", uiBannerId=" + this.uiBannerId + ")";
    }

    public PostPurchaseBannerData(boolean z14, String str) {
        this.showBanner = z14;
        this.uiBannerId = str;
    }

    public /* synthetic */ PostPurchaseBannerData(boolean z14, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? null : str);
    }
}
