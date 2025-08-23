package nh1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityDisclaimerDialogObject;

/* compiled from: LXPriceViewData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u001f\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b\u001e\u0010\u0010R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b\u0018\u0010\u0010R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b$\u0010\u0010R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u0019\u001a\u0004\b#\u0010\u001b¨\u0006&"}, m122960d2 = {"Lnh1/a;", "", "", "", "priceLabel", "leadPrice", "strikeOutPrice", "priceHeader", "Lwk/v0;", "priceMessage", "accessibilityPrice", "accessibilityStrikeThroughDialogTrigger", "priceSubTextStandard", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lwk/v0;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "d", "()Ljava/util/List;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "e", "Lwk/v0;", "()Lwk/v0;", PhoneLaunchActivity.TAG, "getAccessibilityStrikeThroughDialogTrigger", "h", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nh1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class LXPriceViewData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final List<String> priceLabel;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String leadPrice;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String strikeOutPrice;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String priceHeader;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ActivityDisclaimerDialogObject priceMessage;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String accessibilityPrice;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String accessibilityStrikeThroughDialogTrigger;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<String> priceSubTextStandard;

    public LXPriceViewData(List<String> list, String str, String str2, String str3, ActivityDisclaimerDialogObject activityDisclaimerDialogObject, String str4, String str5, List<String> list2) {
        this.priceLabel = list;
        this.leadPrice = str;
        this.strikeOutPrice = str2;
        this.priceHeader = str3;
        this.priceMessage = activityDisclaimerDialogObject;
        this.accessibilityPrice = str4;
        this.accessibilityStrikeThroughDialogTrigger = str5;
        this.priceSubTextStandard = list2;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibilityPrice() {
        return this.accessibilityPrice;
    }

    /* renamed from: b, reason: from getter */
    public final String getLeadPrice() {
        return this.leadPrice;
    }

    /* renamed from: c, reason: from getter */
    public final String getPriceHeader() {
        return this.priceHeader;
    }

    /* renamed from: d */
    public final List<String> m171584d() {
        return this.priceLabel;
    }

    /* renamed from: e, reason: from getter */
    public final ActivityDisclaimerDialogObject getPriceMessage() {
        return this.priceMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXPriceViewData)) {
            return false;
        }
        LXPriceViewData lXPriceViewData = (LXPriceViewData) other;
        return Intrinsics.m123810e(this.priceLabel, lXPriceViewData.priceLabel) && Intrinsics.m123810e(this.leadPrice, lXPriceViewData.leadPrice) && Intrinsics.m123810e(this.strikeOutPrice, lXPriceViewData.strikeOutPrice) && Intrinsics.m123810e(this.priceHeader, lXPriceViewData.priceHeader) && Intrinsics.m123810e(this.priceMessage, lXPriceViewData.priceMessage) && Intrinsics.m123810e(this.accessibilityPrice, lXPriceViewData.accessibilityPrice) && Intrinsics.m123810e(this.accessibilityStrikeThroughDialogTrigger, lXPriceViewData.accessibilityStrikeThroughDialogTrigger) && Intrinsics.m123810e(this.priceSubTextStandard, lXPriceViewData.priceSubTextStandard);
    }

    /* renamed from: f */
    public final List<String> m171586f() {
        return this.priceSubTextStandard;
    }

    /* renamed from: g, reason: from getter */
    public final String getStrikeOutPrice() {
        return this.strikeOutPrice;
    }

    public int hashCode() {
        List<String> list = this.priceLabel;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.leadPrice;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.strikeOutPrice;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.priceHeader;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ActivityDisclaimerDialogObject activityDisclaimerDialogObject = this.priceMessage;
        int iHashCode5 = (iHashCode4 + (activityDisclaimerDialogObject == null ? 0 : activityDisclaimerDialogObject.hashCode())) * 31;
        String str4 = this.accessibilityPrice;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.accessibilityStrikeThroughDialogTrigger;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<String> list2 = this.priceSubTextStandard;
        return iHashCode7 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LXPriceViewData(priceLabel=" + this.priceLabel + ", leadPrice=" + this.leadPrice + ", strikeOutPrice=" + this.strikeOutPrice + ", priceHeader=" + this.priceHeader + ", priceMessage=" + this.priceMessage + ", accessibilityPrice=" + this.accessibilityPrice + ", accessibilityStrikeThroughDialogTrigger=" + this.accessibilityStrikeThroughDialogTrigger + ", priceSubTextStandard=" + this.priceSubTextStandard + ")";
    }
}
