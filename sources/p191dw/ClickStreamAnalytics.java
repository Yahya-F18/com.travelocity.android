package p191dw;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityAnalyticsOutcomeEvent;
import p251fw.LoginAnalyticsImpressionEvent;
import p251fw.LoginAnalyticsInteractionEvent;

/* compiled from: ClickStreamAnalytics.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Ldw/q;", "Lma/m0;", "", "__typename", "Lfw/t7;", "loginAnalyticsImpressionEvent", "Lfw/v7;", "loginAnalyticsInteractionEvent", "Lfw/u0;", "identityAnalyticsOutcomeEvent", "<init>", "(Ljava/lang/String;Lfw/t7;Lfw/v7;Lfw/u0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lfw/t7;", "b", "()Lfw/t7;", PhoneLaunchActivity.TAG, "Lfw/v7;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lfw/v7;", "g", "Lfw/u0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lfw/u0;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dw.q, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class ClickStreamAnalytics implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final LoginAnalyticsImpressionEvent loginAnalyticsImpressionEvent;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent;

    public ClickStreamAnalytics(@NotNull String __typename, LoginAnalyticsImpressionEvent loginAnalyticsImpressionEvent, LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent, IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.loginAnalyticsImpressionEvent = loginAnalyticsImpressionEvent;
        this.loginAnalyticsInteractionEvent = loginAnalyticsInteractionEvent;
        this.identityAnalyticsOutcomeEvent = identityAnalyticsOutcomeEvent;
    }

    /* renamed from: a, reason: from getter */
    public final IdentityAnalyticsOutcomeEvent getIdentityAnalyticsOutcomeEvent() {
        return this.identityAnalyticsOutcomeEvent;
    }

    /* renamed from: b, reason: from getter */
    public final LoginAnalyticsImpressionEvent getLoginAnalyticsImpressionEvent() {
        return this.loginAnalyticsImpressionEvent;
    }

    /* renamed from: c, reason: from getter */
    public final LoginAnalyticsInteractionEvent getLoginAnalyticsInteractionEvent() {
        return this.loginAnalyticsInteractionEvent;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClickStreamAnalytics)) {
            return false;
        }
        ClickStreamAnalytics clickStreamAnalytics = (ClickStreamAnalytics) other;
        return Intrinsics.m123810e(this.__typename, clickStreamAnalytics.__typename) && Intrinsics.m123810e(this.loginAnalyticsImpressionEvent, clickStreamAnalytics.loginAnalyticsImpressionEvent) && Intrinsics.m123810e(this.loginAnalyticsInteractionEvent, clickStreamAnalytics.loginAnalyticsInteractionEvent) && Intrinsics.m123810e(this.identityAnalyticsOutcomeEvent, clickStreamAnalytics.identityAnalyticsOutcomeEvent);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        LoginAnalyticsImpressionEvent loginAnalyticsImpressionEvent = this.loginAnalyticsImpressionEvent;
        int iHashCode2 = (iHashCode + (loginAnalyticsImpressionEvent == null ? 0 : loginAnalyticsImpressionEvent.hashCode())) * 31;
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent = this.loginAnalyticsInteractionEvent;
        int iHashCode3 = (iHashCode2 + (loginAnalyticsInteractionEvent == null ? 0 : loginAnalyticsInteractionEvent.hashCode())) * 31;
        IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent = this.identityAnalyticsOutcomeEvent;
        return iHashCode3 + (identityAnalyticsOutcomeEvent != null ? identityAnalyticsOutcomeEvent.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ClickStreamAnalytics(__typename=" + this.__typename + ", loginAnalyticsImpressionEvent=" + this.loginAnalyticsImpressionEvent + ", loginAnalyticsInteractionEvent=" + this.loginAnalyticsInteractionEvent + ", identityAnalyticsOutcomeEvent=" + this.identityAnalyticsOutcomeEvent + ")";
    }
}
