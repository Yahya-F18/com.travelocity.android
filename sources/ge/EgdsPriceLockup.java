package ge;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsPriceLockup.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001e\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b\u001b\u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b$\u0010\u0013R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b \u0010'R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001c\u001a\u0004\b\u001f\u0010\u0013R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b\"\u0010'R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b%\u0010,R\u0017\u0010\u000f\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b-\u0010+\u001a\u0004\b(\u0010,¨\u0006."}, m122960d2 = {"Lge/r6;", "Lma/m0;", "", "leadingCaption", "lockupPrice", "lockupFormattedPoints", "strikeThroughPrice", "accessibilityPrice", "accessibilityStrikeThroughDialogTrigger", "", "priceSubtextFirst", "priceSubtextBold", "priceSubtextStandard", "", "isPointsFirst", "isStrikeThroughFirst", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;ZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", PhoneLaunchActivity.TAG, "g", "i", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "j", "Ljava/util/List;", "()Ljava/util/List;", "k", "l", "m", "Z", "()Z", "n", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ge.r6, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class EgdsPriceLockup implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String leadingCaption;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String lockupPrice;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String lockupFormattedPoints;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String strikeThroughPrice;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibilityPrice;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String accessibilityStrikeThroughDialogTrigger;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final List<String> priceSubtextFirst;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final String priceSubtextBold;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final List<String> priceSubtextStandard;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final boolean isPointsFirst;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final boolean isStrikeThroughFirst;

    public EgdsPriceLockup(String str, String str2, String str3, String str4, @NotNull String accessibilityPrice, String str5, List<String> list, String str6, List<String> list2, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(accessibilityPrice, "accessibilityPrice");
        this.leadingCaption = str;
        this.lockupPrice = str2;
        this.lockupFormattedPoints = str3;
        this.strikeThroughPrice = str4;
        this.accessibilityPrice = accessibilityPrice;
        this.accessibilityStrikeThroughDialogTrigger = str5;
        this.priceSubtextFirst = list;
        this.priceSubtextBold = str6;
        this.priceSubtextStandard = list2;
        this.isPointsFirst = z14;
        this.isStrikeThroughFirst = z15;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibilityPrice() {
        return this.accessibilityPrice;
    }

    /* renamed from: b, reason: from getter */
    public final String getAccessibilityStrikeThroughDialogTrigger() {
        return this.accessibilityStrikeThroughDialogTrigger;
    }

    /* renamed from: c, reason: from getter */
    public final String getLeadingCaption() {
        return this.leadingCaption;
    }

    /* renamed from: d, reason: from getter */
    public final String getLockupFormattedPoints() {
        return this.lockupFormattedPoints;
    }

    /* renamed from: e, reason: from getter */
    public final String getLockupPrice() {
        return this.lockupPrice;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsPriceLockup)) {
            return false;
        }
        EgdsPriceLockup egdsPriceLockup = (EgdsPriceLockup) other;
        return Intrinsics.m123810e(this.leadingCaption, egdsPriceLockup.leadingCaption) && Intrinsics.m123810e(this.lockupPrice, egdsPriceLockup.lockupPrice) && Intrinsics.m123810e(this.lockupFormattedPoints, egdsPriceLockup.lockupFormattedPoints) && Intrinsics.m123810e(this.strikeThroughPrice, egdsPriceLockup.strikeThroughPrice) && Intrinsics.m123810e(this.accessibilityPrice, egdsPriceLockup.accessibilityPrice) && Intrinsics.m123810e(this.accessibilityStrikeThroughDialogTrigger, egdsPriceLockup.accessibilityStrikeThroughDialogTrigger) && Intrinsics.m123810e(this.priceSubtextFirst, egdsPriceLockup.priceSubtextFirst) && Intrinsics.m123810e(this.priceSubtextBold, egdsPriceLockup.priceSubtextBold) && Intrinsics.m123810e(this.priceSubtextStandard, egdsPriceLockup.priceSubtextStandard) && this.isPointsFirst == egdsPriceLockup.isPointsFirst && this.isStrikeThroughFirst == egdsPriceLockup.isStrikeThroughFirst;
    }

    /* renamed from: f, reason: from getter */
    public final String getPriceSubtextBold() {
        return this.priceSubtextBold;
    }

    /* renamed from: g */
    public final List<String> m88148g() {
        return this.priceSubtextFirst;
    }

    /* renamed from: h */
    public final List<String> m88149h() {
        return this.priceSubtextStandard;
    }

    public int hashCode() {
        String str = this.leadingCaption;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.lockupPrice;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lockupFormattedPoints;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.strikeThroughPrice;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.accessibilityPrice.hashCode()) * 31;
        String str5 = this.accessibilityStrikeThroughDialogTrigger;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<String> list = this.priceSubtextFirst;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        String str6 = this.priceSubtextBold;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<String> list2 = this.priceSubtextStandard;
        return ((((iHashCode7 + (list2 != null ? list2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isPointsFirst)) * 31) + Boolean.hashCode(this.isStrikeThroughFirst);
    }

    /* renamed from: i, reason: from getter */
    public final String getStrikeThroughPrice() {
        return this.strikeThroughPrice;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getIsPointsFirst() {
        return this.isPointsFirst;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getIsStrikeThroughFirst() {
        return this.isStrikeThroughFirst;
    }

    @NotNull
    public String toString() {
        return "EgdsPriceLockup(leadingCaption=" + this.leadingCaption + ", lockupPrice=" + this.lockupPrice + ", lockupFormattedPoints=" + this.lockupFormattedPoints + ", strikeThroughPrice=" + this.strikeThroughPrice + ", accessibilityPrice=" + this.accessibilityPrice + ", accessibilityStrikeThroughDialogTrigger=" + this.accessibilityStrikeThroughDialogTrigger + ", priceSubtextFirst=" + this.priceSubtextFirst + ", priceSubtextBold=" + this.priceSubtextBold + ", priceSubtextStandard=" + this.priceSubtextStandard + ", isPointsFirst=" + this.isPointsFirst + ", isStrikeThroughFirst=" + this.isStrikeThroughFirst + ")";
    }
}
