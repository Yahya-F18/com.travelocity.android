package jh1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityDisclaimerDialogObject;

/* compiled from: LXCarouselDataModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001f\u0010\u0010R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001b\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u0018\u0010\u0010R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u0019\u001a\u0004\b$\u0010\u0010R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u001e¨\u0006%"}, m122960d2 = {"Ljh1/l;", "", "", "lockupPrice", "", "priceSubtextFirst", "strikeThroughPrice", "header", "Lwk/v0;", "disclaimerMessage", Constants.HOTEL_FILTER_ACCESSIBILITY, "strikeThroughAccessibility", "priceSubTextStandard", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lwk/v0;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "e", "Lwk/v0;", "()Lwk/v0;", "g", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jh1.l, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class LXPrice {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String lockupPrice;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<String> priceSubtextFirst;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String strikeThroughPrice;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String header;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ActivityDisclaimerDialogObject disclaimerMessage;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String strikeThroughAccessibility;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<String> priceSubTextStandard;

    public LXPrice(String str, List<String> list, String str2, String str3, ActivityDisclaimerDialogObject activityDisclaimerDialogObject, String str4, String str5, List<String> list2) {
        this.lockupPrice = str;
        this.priceSubtextFirst = list;
        this.strikeThroughPrice = str2;
        this.header = str3;
        this.disclaimerMessage = activityDisclaimerDialogObject;
        this.accessibility = str4;
        this.strikeThroughAccessibility = str5;
        this.priceSubTextStandard = list2;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final ActivityDisclaimerDialogObject getDisclaimerMessage() {
        return this.disclaimerMessage;
    }

    /* renamed from: c, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* renamed from: d, reason: from getter */
    public final String getLockupPrice() {
        return this.lockupPrice;
    }

    /* renamed from: e */
    public final List<String> m109531e() {
        return this.priceSubTextStandard;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXPrice)) {
            return false;
        }
        LXPrice lXPrice = (LXPrice) other;
        return Intrinsics.m123810e(this.lockupPrice, lXPrice.lockupPrice) && Intrinsics.m123810e(this.priceSubtextFirst, lXPrice.priceSubtextFirst) && Intrinsics.m123810e(this.strikeThroughPrice, lXPrice.strikeThroughPrice) && Intrinsics.m123810e(this.header, lXPrice.header) && Intrinsics.m123810e(this.disclaimerMessage, lXPrice.disclaimerMessage) && Intrinsics.m123810e(this.accessibility, lXPrice.accessibility) && Intrinsics.m123810e(this.strikeThroughAccessibility, lXPrice.strikeThroughAccessibility) && Intrinsics.m123810e(this.priceSubTextStandard, lXPrice.priceSubTextStandard);
    }

    /* renamed from: f */
    public final List<String> m109532f() {
        return this.priceSubtextFirst;
    }

    /* renamed from: g, reason: from getter */
    public final String getStrikeThroughAccessibility() {
        return this.strikeThroughAccessibility;
    }

    /* renamed from: h, reason: from getter */
    public final String getStrikeThroughPrice() {
        return this.strikeThroughPrice;
    }

    public int hashCode() {
        String str = this.lockupPrice;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.priceSubtextFirst;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.strikeThroughPrice;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.header;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ActivityDisclaimerDialogObject activityDisclaimerDialogObject = this.disclaimerMessage;
        int iHashCode5 = (iHashCode4 + (activityDisclaimerDialogObject == null ? 0 : activityDisclaimerDialogObject.hashCode())) * 31;
        String str4 = this.accessibility;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.strikeThroughAccessibility;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<String> list2 = this.priceSubTextStandard;
        return iHashCode7 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LXPrice(lockupPrice=" + this.lockupPrice + ", priceSubtextFirst=" + this.priceSubtextFirst + ", strikeThroughPrice=" + this.strikeThroughPrice + ", header=" + this.header + ", disclaimerMessage=" + this.disclaimerMessage + ", accessibility=" + this.accessibility + ", strikeThroughAccessibility=" + this.strikeThroughAccessibility + ", priceSubTextStandard=" + this.priceSubTextStandard + ")";
    }
}
