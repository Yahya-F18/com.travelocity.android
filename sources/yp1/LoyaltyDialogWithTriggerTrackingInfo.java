package yp1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoyaltyDialogWithTriggerTrackingInfo.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001c\u0010\rR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001d\u0010\r¨\u0006\u001f"}, m122960d2 = {"Lyp1/b;", "", "", "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "eventCategory", "experiencePlatform", "pageName", "pageNameDetailed", "<init>", "(Ljava/lang/String;Lmd0/xx1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/xx1;", "getLineOfBusiness", "()Lmd0/xx1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yp1.b, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class LoyaltyDialogWithTriggerTrackingInfo {

    /* renamed from: g */
    public static final int f354154g = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String checkoutSessionId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final xx1 lineOfBusiness;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventCategory;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String experiencePlatform;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String pageName;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String pageNameDetailed;

    public LoyaltyDialogWithTriggerTrackingInfo(@NotNull String checkoutSessionId, @NotNull xx1 lineOfBusiness, @NotNull String eventCategory, @NotNull String experiencePlatform, @NotNull String pageName, @NotNull String pageNameDetailed) {
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(experiencePlatform, "experiencePlatform");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(pageNameDetailed, "pageNameDetailed");
        this.checkoutSessionId = checkoutSessionId;
        this.lineOfBusiness = lineOfBusiness;
        this.eventCategory = eventCategory;
        this.experiencePlatform = experiencePlatform;
        this.pageName = pageName;
        this.pageNameDetailed = pageNameDetailed;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCheckoutSessionId() {
        return this.checkoutSessionId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getEventCategory() {
        return this.eventCategory;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getExperiencePlatform() {
        return this.experiencePlatform;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getPageNameDetailed() {
        return this.pageNameDetailed;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoyaltyDialogWithTriggerTrackingInfo)) {
            return false;
        }
        LoyaltyDialogWithTriggerTrackingInfo loyaltyDialogWithTriggerTrackingInfo = (LoyaltyDialogWithTriggerTrackingInfo) other;
        return Intrinsics.m123810e(this.checkoutSessionId, loyaltyDialogWithTriggerTrackingInfo.checkoutSessionId) && this.lineOfBusiness == loyaltyDialogWithTriggerTrackingInfo.lineOfBusiness && Intrinsics.m123810e(this.eventCategory, loyaltyDialogWithTriggerTrackingInfo.eventCategory) && Intrinsics.m123810e(this.experiencePlatform, loyaltyDialogWithTriggerTrackingInfo.experiencePlatform) && Intrinsics.m123810e(this.pageName, loyaltyDialogWithTriggerTrackingInfo.pageName) && Intrinsics.m123810e(this.pageNameDetailed, loyaltyDialogWithTriggerTrackingInfo.pageNameDetailed);
    }

    public int hashCode() {
        return (((((((((this.checkoutSessionId.hashCode() * 31) + this.lineOfBusiness.hashCode()) * 31) + this.eventCategory.hashCode()) * 31) + this.experiencePlatform.hashCode()) * 31) + this.pageName.hashCode()) * 31) + this.pageNameDetailed.hashCode();
    }

    @NotNull
    public String toString() {
        return "LoyaltyDialogWithTriggerTrackingInfo(checkoutSessionId=" + this.checkoutSessionId + ", lineOfBusiness=" + this.lineOfBusiness + ", eventCategory=" + this.eventCategory + ", experiencePlatform=" + this.experiencePlatform + ", pageName=" + this.pageName + ", pageNameDetailed=" + this.pageNameDetailed + ")";
    }
}
