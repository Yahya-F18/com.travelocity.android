package vb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStylizedText;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ly.LodgingPriceInsightTrackingAction;
import ly.LodgingPriceInsightTrackingView;
import md0.m22;
import md0.p32;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPriceAlertsState.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J<\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b#\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010$\u001a\u0004\b%\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"Lvb2/k1;", "", "", "showBottomSheet", "", "subscriptionId", "Lmd0/p32;", "subscriptionStatusType", "Lvb2/l1;", "analytics", "<init>", "(ZLjava/lang/String;Lmd0/p32;Lvb2/l1;)V", "j", "()Z", "Lly/g;", "view", "Lge/c9;", PhoneLaunchActivity.TAG, "(Lly/g;)Lge/c9;", "other", "equals", "(Ljava/lang/Object;)Z", "b", "(ZLjava/lang/String;Lmd0/p32;Lvb2/l1;)Lvb2/k1;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "Lly/a;", "d", "(Lly/g;)Lly/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lvb2/k1;)Z", "Z", "g", "Ljava/lang/String;", "h", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/p32;", "i", "()Lmd0/p32;", "Lvb2/l1;", "e", "()Lvb2/l1;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vb2.k1, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LodgingPriceAlertsState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean showBottomSheet;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String subscriptionId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final p32 subscriptionStatusType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final PriceAlertsAnalytics analytics;

    public LodgingPriceAlertsState(boolean z14, String str, @NotNull p32 subscriptionStatusType, PriceAlertsAnalytics priceAlertsAnalytics) {
        Intrinsics.checkNotNullParameter(subscriptionStatusType, "subscriptionStatusType");
        this.showBottomSheet = z14;
        this.subscriptionId = str;
        this.subscriptionStatusType = subscriptionStatusType;
        this.analytics = priceAlertsAnalytics;
    }

    /* renamed from: c */
    public static /* synthetic */ LodgingPriceAlertsState m243390c(LodgingPriceAlertsState lodgingPriceAlertsState, boolean z14, String str, p32 p32Var, PriceAlertsAnalytics priceAlertsAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = lodgingPriceAlertsState.showBottomSheet;
        }
        if ((i14 & 2) != 0) {
            str = lodgingPriceAlertsState.subscriptionId;
        }
        if ((i14 & 4) != 0) {
            p32Var = lodgingPriceAlertsState.subscriptionStatusType;
        }
        if ((i14 & 8) != 0) {
            priceAlertsAnalytics = lodgingPriceAlertsState.analytics;
        }
        return lodgingPriceAlertsState.m243392b(z14, str, p32Var, priceAlertsAnalytics);
    }

    /* renamed from: a */
    public final boolean m243391a(LodgingPriceAlertsState other) {
        return other != null && Intrinsics.m123810e(other.toString(), toString());
    }

    @NotNull
    /* renamed from: b */
    public final LodgingPriceAlertsState m243392b(boolean showBottomSheet, String subscriptionId, @NotNull p32 subscriptionStatusType, PriceAlertsAnalytics analytics) {
        Intrinsics.checkNotNullParameter(subscriptionStatusType, "subscriptionStatusType");
        return new LodgingPriceAlertsState(showBottomSheet, subscriptionId, subscriptionStatusType, analytics);
    }

    /* renamed from: d */
    public final LodgingPriceInsightTrackingAction m243393d(LodgingPriceInsightTrackingView view) {
        List<LodgingPriceInsightTrackingView.Action> listM143580a;
        Object next;
        if (view != null && (listM143580a = view.m143580a()) != null) {
            Iterator<T> it = listM143580a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                LodgingPriceInsightTrackingView.Action action = (LodgingPriceInsightTrackingView.Action) next;
                if (this.subscriptionStatusType == p32.f197466g) {
                    if (action.getLodgingPriceInsightTrackingAction().getActionType() == m22.f195443h) {
                        break;
                    }
                } else if (action.getLodgingPriceInsightTrackingAction().getActionType() == m22.f195442g) {
                    break;
                }
            }
            LodgingPriceInsightTrackingView.Action action2 = (LodgingPriceInsightTrackingView.Action) next;
            if (action2 != null) {
                return action2.getLodgingPriceInsightTrackingAction();
            }
        }
        return null;
    }

    /* renamed from: e, reason: from getter */
    public final PriceAlertsAnalytics getAnalytics() {
        return this.analytics;
    }

    public boolean equals(Object other) {
        return other instanceof LodgingPriceAlertsState ? m243391a((LodgingPriceAlertsState) other) : super.equals(other);
    }

    /* renamed from: f */
    public final EgdsStylizedText m243395f(LodgingPriceInsightTrackingView view) {
        LodgingPriceInsightTrackingAction.Description description;
        LodgingPriceInsightTrackingAction lodgingPriceInsightTrackingActionM243393d = m243393d(view);
        if (lodgingPriceInsightTrackingActionM243393d == null || (description = lodgingPriceInsightTrackingActionM243393d.getDescription()) == null) {
            return null;
        }
        return description.getEgdsStylizedText();
    }

    /* renamed from: g, reason: from getter */
    public final boolean getShowBottomSheet() {
        return this.showBottomSheet;
    }

    /* renamed from: h, reason: from getter */
    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.showBottomSheet) * 31;
        String str = this.subscriptionId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.subscriptionStatusType.hashCode()) * 31;
        PriceAlertsAnalytics priceAlertsAnalytics = this.analytics;
        return iHashCode2 + (priceAlertsAnalytics != null ? priceAlertsAnalytics.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final p32 getSubscriptionStatusType() {
        return this.subscriptionStatusType;
    }

    /* renamed from: j */
    public final boolean m243399j() {
        return this.subscriptionStatusType == p32.f197466g;
    }

    @NotNull
    public String toString() {
        return "LodgingPriceAlertsState(showBottomSheet=" + this.showBottomSheet + ", subscriptionId=" + this.subscriptionId + ", subscriptionStatusType=" + this.subscriptionStatusType + ", analytics=" + this.analytics + ")";
    }
}
