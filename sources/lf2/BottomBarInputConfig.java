package lf2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: BottomBar.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u0015¨\u0006\u001a"}, m122960d2 = {"Llf2/c;", "", "", "animatedVisibilityEnabled", "handleEtpDialog", "isLoyaltyActive", "requestLodgingPrepareCheckoutFromSharedUi", "shouldShowCoachMark", "<init>", "(ZZZZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "d", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lf2.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class BottomBarInputConfig {

    /* renamed from: f */
    public static final int f175377f = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean animatedVisibilityEnabled;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean handleEtpDialog;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isLoyaltyActive;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean requestLodgingPrepareCheckoutFromSharedUi;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean shouldShowCoachMark;

    public BottomBarInputConfig() {
        this(false, false, false, false, false, 31, null);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getAnimatedVisibilityEnabled() {
        return this.animatedVisibilityEnabled;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getHandleEtpDialog() {
        return this.handleEtpDialog;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getRequestLodgingPrepareCheckoutFromSharedUi() {
        return this.requestLodgingPrepareCheckoutFromSharedUi;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getShouldShowCoachMark() {
        return this.shouldShowCoachMark;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsLoyaltyActive() {
        return this.isLoyaltyActive;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BottomBarInputConfig)) {
            return false;
        }
        BottomBarInputConfig bottomBarInputConfig = (BottomBarInputConfig) other;
        return this.animatedVisibilityEnabled == bottomBarInputConfig.animatedVisibilityEnabled && this.handleEtpDialog == bottomBarInputConfig.handleEtpDialog && this.isLoyaltyActive == bottomBarInputConfig.isLoyaltyActive && this.requestLodgingPrepareCheckoutFromSharedUi == bottomBarInputConfig.requestLodgingPrepareCheckoutFromSharedUi && this.shouldShowCoachMark == bottomBarInputConfig.shouldShowCoachMark;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.animatedVisibilityEnabled) * 31) + Boolean.hashCode(this.handleEtpDialog)) * 31) + Boolean.hashCode(this.isLoyaltyActive)) * 31) + Boolean.hashCode(this.requestLodgingPrepareCheckoutFromSharedUi)) * 31) + Boolean.hashCode(this.shouldShowCoachMark);
    }

    @NotNull
    public String toString() {
        return "BottomBarInputConfig(animatedVisibilityEnabled=" + this.animatedVisibilityEnabled + ", handleEtpDialog=" + this.handleEtpDialog + ", isLoyaltyActive=" + this.isLoyaltyActive + ", requestLodgingPrepareCheckoutFromSharedUi=" + this.requestLodgingPrepareCheckoutFromSharedUi + ", shouldShowCoachMark=" + this.shouldShowCoachMark + ")";
    }

    public BottomBarInputConfig(boolean z14, boolean z15, boolean z16, boolean z17, boolean z18) {
        this.animatedVisibilityEnabled = z14;
        this.handleEtpDialog = z15;
        this.isLoyaltyActive = z16;
        this.requestLodgingPrepareCheckoutFromSharedUi = z17;
        this.shouldShowCoachMark = z18;
    }

    public /* synthetic */ BottomBarInputConfig(boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? false : z15, (i14 & 4) != 0 ? false : z16, (i14 & 8) != 0 ? false : z17, (i14 & 16) != 0 ? false : z18);
    }
}
