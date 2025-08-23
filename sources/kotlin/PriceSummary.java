package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p755xw.PackageUIDisclaimerDialog;

/* compiled from: PackageSeachVO.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u000b¨\u0006\u001e"}, m122960d2 = {"Ldh1/y;", "Ljava/io/Serializable;", "", "mainPrice", "strikeThroughPrice", "Lxw/l2;", "disclaimer", Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lxw/l2;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", PhoneLaunchActivity.TAG, "Lxw/l2;", "b", "()Lxw/l2;", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dh1.y, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class PriceSummary implements Serializable {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String mainPrice;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String strikeThroughPrice;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final PackageUIDisclaimerDialog disclaimer;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String accessibility;

    public PriceSummary() {
        this(null, null, null, null, 15, null);
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final PackageUIDisclaimerDialog getDisclaimer() {
        return this.disclaimer;
    }

    /* renamed from: c, reason: from getter */
    public final String getMainPrice() {
        return this.mainPrice;
    }

    /* renamed from: d, reason: from getter */
    public final String getStrikeThroughPrice() {
        return this.strikeThroughPrice;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceSummary)) {
            return false;
        }
        PriceSummary priceSummary = (PriceSummary) other;
        return Intrinsics.m123810e(this.mainPrice, priceSummary.mainPrice) && Intrinsics.m123810e(this.strikeThroughPrice, priceSummary.strikeThroughPrice) && Intrinsics.m123810e(this.disclaimer, priceSummary.disclaimer) && Intrinsics.m123810e(this.accessibility, priceSummary.accessibility);
    }

    public int hashCode() {
        String str = this.mainPrice;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.strikeThroughPrice;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        PackageUIDisclaimerDialog packageUIDisclaimerDialog = this.disclaimer;
        int iHashCode3 = (iHashCode2 + (packageUIDisclaimerDialog == null ? 0 : packageUIDisclaimerDialog.hashCode())) * 31;
        String str3 = this.accessibility;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PriceSummary(mainPrice=" + this.mainPrice + ", strikeThroughPrice=" + this.strikeThroughPrice + ", disclaimer=" + this.disclaimer + ", accessibility=" + this.accessibility + ")";
    }

    public PriceSummary(String str, String str2, PackageUIDisclaimerDialog packageUIDisclaimerDialog, String str3) {
        this.mainPrice = str;
        this.strikeThroughPrice = str2;
        this.disclaimer = packageUIDisclaimerDialog;
        this.accessibility = str3;
    }

    public /* synthetic */ PriceSummary(String str, String str2, PackageUIDisclaimerDialog packageUIDisclaimerDialog, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : packageUIDisclaimerDialog, (i14 & 8) != 0 ? null : str3);
    }
}
