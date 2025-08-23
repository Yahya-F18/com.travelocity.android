package p587rx;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.uh1;
import md0.uq4;
import md0.wh1;
import org.jetbrains.annotations.NotNull;

/* compiled from: APIPriceInsightsSubscriptionDetail.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001:\n\"*1+7'(,$&By\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b'\u0010%R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u001aR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b+\u0010#\u001a\u0004\b,\u0010%R\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b-\u0010\u001aR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b*\u0010.\u001a\u0004\b\"\u0010/R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b,\u00100\u001a\u0004\b1\u00102R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b-\u00103\u001a\u0004\b(\u00104R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b+\u0010;R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b&\u0010>¨\u0006?"}, m122960d2 = {"Lrx/s4;", "Lma/m0;", "", "Lrx/s4$d;", "displayAnalyticsList", "Lrx/s4$i;", "onClickAnalyticsList", "", "primary", "secondaries", "subscriptionId", "", "displayIndex", "Lrx/s4$b;", "action", "Lrx/s4$g;", "livePriceUnavailableLabel", "Lrx/s4$a;", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lrx/s4$h;", "loadingLivePriceAccessibility", "Lrx/s4$f;", "livePriceUnavailableAccessibility", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Lrx/s4$b;Lrx/s4$g;Lrx/s4$a;Lrx/s4$h;Lrx/s4$f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "e", "h", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "i", "g", "j", "k", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "Lrx/s4$b;", "b", "()Lrx/s4$b;", "Lrx/s4$g;", "()Lrx/s4$g;", "l", "Lrx/s4$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrx/s4$a;", "m", "Lrx/s4$h;", "()Lrx/s4$h;", "n", "Lrx/s4$f;", "()Lrx/s4$f;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx.s4, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class APIPriceInsightsSubscriptionDetail implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<DisplayAnalyticsList> displayAnalyticsList;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<OnClickAnalyticsList> onClickAnalyticsList;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primary;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> secondaries;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String subscriptionId;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Integer displayIndex;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Action action;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final LivePriceUnavailableLabel livePriceUnavailableLabel;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final Accessibility accessibility;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final LoadingLivePriceAccessibility loadingLivePriceAccessibility;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final LivePriceUnavailableAccessibility livePriceUnavailableAccessibility;

    /* compiled from: APIPriceInsightsSubscriptionDetail.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/s4$a;", "", "", "__typename", "Lrx/a;", "aPIClientAccessibility", "<init>", "(Ljava/lang/String;Lrx/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/a;", "()Lrx/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.s4$a, reason: from toString */
    public static final /* data */ class Accessibility {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIClientAccessibility aPIClientAccessibility;

        public Accessibility(@NotNull String __typename, @NotNull APIClientAccessibility aPIClientAccessibility) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aPIClientAccessibility, "aPIClientAccessibility");
            this.__typename = __typename;
            this.aPIClientAccessibility = aPIClientAccessibility;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final APIClientAccessibility getAPIClientAccessibility() {
            return this.aPIClientAccessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Accessibility)) {
                return false;
            }
            Accessibility accessibility = (Accessibility) other;
            return Intrinsics.m123810e(this.__typename, accessibility.__typename) && Intrinsics.m123810e(this.aPIClientAccessibility, accessibility.aPIClientAccessibility);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPIClientAccessibility.hashCode();
        }

        @NotNull
        public String toString() {
            return "Accessibility(__typename=" + this.__typename + ", aPIClientAccessibility=" + this.aPIClientAccessibility + ")";
        }
    }

    /* compiled from: APIPriceInsightsSubscriptionDetail.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u0017\u0010\u001f¨\u0006 "}, m122960d2 = {"Lrx/s4$b;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lrx/s4$j;", "resource", "Lmd0/uq4;", "target", "Lrx/s4$c;", "analytics", "<init>", "(Ljava/lang/String;Lrx/s4$j;Lmd0/uq4;Lrx/s4$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/s4$j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lrx/s4$j;", "Lmd0/uq4;", "d", "()Lmd0/uq4;", "Lrx/s4$c;", "()Lrx/s4$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.s4$b, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Resource resource;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final uq4 target;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Analytics analytics;

        public Action(String str, @NotNull Resource resource, @NotNull uq4 target, @NotNull Analytics analytics) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.accessibility = str;
            this.resource = resource;
            this.target = target;
            this.analytics = analytics;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Resource getResource() {
            return this.resource;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final uq4 getTarget() {
            return this.target;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.accessibility, action.accessibility) && Intrinsics.m123810e(this.resource, action.resource) && this.target == action.target && Intrinsics.m123810e(this.analytics, action.analytics);
        }

        public int hashCode() {
            String str = this.accessibility;
            return ((((((str == null ? 0 : str.hashCode()) * 31) + this.resource.hashCode()) * 31) + this.target.hashCode()) * 31) + this.analytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(accessibility=" + this.accessibility + ", resource=" + this.resource + ", target=" + this.target + ", analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: APIPriceInsightsSubscriptionDetail.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lrx/s4$c;", "", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.s4$c, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String linkName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        public Analytics(@NotNull String linkName, @NotNull String referrerId) {
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.linkName = linkName;
            this.referrerId = referrerId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.linkName, analytics.linkName) && Intrinsics.m123810e(this.referrerId, analytics.referrerId);
        }

        public int hashCode() {
            return (this.linkName.hashCode() * 31) + this.referrerId.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(linkName=" + this.linkName + ", referrerId=" + this.referrerId + ")";
        }
    }

    /* compiled from: APIPriceInsightsSubscriptionDetail.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lrx/s4$d;", "", "", "event", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.s4$d, reason: from toString */
    public static final /* data */ class DisplayAnalyticsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String event;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        public DisplayAnalyticsList(@NotNull String event, @NotNull String referrerId) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.event = event;
            this.referrerId = referrerId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getEvent() {
            return this.event;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayAnalyticsList)) {
                return false;
            }
            DisplayAnalyticsList displayAnalyticsList = (DisplayAnalyticsList) other;
            return Intrinsics.m123810e(this.event, displayAnalyticsList.event) && Intrinsics.m123810e(this.referrerId, displayAnalyticsList.referrerId);
        }

        public int hashCode() {
            return (this.event.hashCode() * 31) + this.referrerId.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayAnalyticsList(event=" + this.event + ", referrerId=" + this.referrerId + ")";
        }
    }

    /* compiled from: APIPriceInsightsSubscriptionDetail.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0019\u0010\u001cR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u0017\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lrx/s4$e;", "", "", "id", "token", "title", "Lmd0/wh1;", "theme", "Lmd0/uh1;", "size", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/wh1;Lmd0/uh1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lmd0/wh1;", "()Lmd0/wh1;", "Lmd0/uh1;", "()Lmd0/uh1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.s4$e, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String token;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String title;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final wh1 theme;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final uh1 size;

        public Icon(@NotNull String id4, @NotNull String token, String str, wh1 wh1Var, uh1 uh1Var) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(token, "token");
            this.id = id4;
            this.token = token;
            this.title = str;
            this.theme = wh1Var;
            this.size = uh1Var;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: b, reason: from getter */
        public final uh1 getSize() {
            return this.size;
        }

        /* renamed from: c, reason: from getter */
        public final wh1 getTheme() {
            return this.theme;
        }

        /* renamed from: d, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.id, icon.id) && Intrinsics.m123810e(this.token, icon.token) && Intrinsics.m123810e(this.title, icon.title) && this.theme == icon.theme && this.size == icon.size;
        }

        public int hashCode() {
            int iHashCode = ((this.id.hashCode() * 31) + this.token.hashCode()) * 31;
            String str = this.title;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            wh1 wh1Var = this.theme;
            int iHashCode3 = (iHashCode2 + (wh1Var == null ? 0 : wh1Var.hashCode())) * 31;
            uh1 uh1Var = this.size;
            return iHashCode3 + (uh1Var != null ? uh1Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Icon(id=" + this.id + ", token=" + this.token + ", title=" + this.title + ", theme=" + this.theme + ", size=" + this.size + ")";
        }
    }

    /* compiled from: APIPriceInsightsSubscriptionDetail.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/s4$f;", "", "", "__typename", "Lrx/a;", "aPIClientAccessibility", "<init>", "(Ljava/lang/String;Lrx/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/a;", "()Lrx/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.s4$f, reason: from toString */
    public static final /* data */ class LivePriceUnavailableAccessibility {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIClientAccessibility aPIClientAccessibility;

        public LivePriceUnavailableAccessibility(@NotNull String __typename, @NotNull APIClientAccessibility aPIClientAccessibility) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aPIClientAccessibility, "aPIClientAccessibility");
            this.__typename = __typename;
            this.aPIClientAccessibility = aPIClientAccessibility;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final APIClientAccessibility getAPIClientAccessibility() {
            return this.aPIClientAccessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LivePriceUnavailableAccessibility)) {
                return false;
            }
            LivePriceUnavailableAccessibility livePriceUnavailableAccessibility = (LivePriceUnavailableAccessibility) other;
            return Intrinsics.m123810e(this.__typename, livePriceUnavailableAccessibility.__typename) && Intrinsics.m123810e(this.aPIClientAccessibility, livePriceUnavailableAccessibility.aPIClientAccessibility);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPIClientAccessibility.hashCode();
        }

        @NotNull
        public String toString() {
            return "LivePriceUnavailableAccessibility(__typename=" + this.__typename + ", aPIClientAccessibility=" + this.aPIClientAccessibility + ")";
        }
    }

    /* compiled from: APIPriceInsightsSubscriptionDetail.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/s4$g;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lrx/s4$e;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lrx/s4$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/s4$e;", "()Lrx/s4$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.s4$g, reason: from toString */
    public static final /* data */ class LivePriceUnavailableLabel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        public LivePriceUnavailableLabel(@NotNull String text, @NotNull Icon icon) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.text = text;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LivePriceUnavailableLabel)) {
                return false;
            }
            LivePriceUnavailableLabel livePriceUnavailableLabel = (LivePriceUnavailableLabel) other;
            return Intrinsics.m123810e(this.text, livePriceUnavailableLabel.text) && Intrinsics.m123810e(this.icon, livePriceUnavailableLabel.icon);
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "LivePriceUnavailableLabel(text=" + this.text + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: APIPriceInsightsSubscriptionDetail.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/s4$h;", "", "", "__typename", "Lrx/a;", "aPIClientAccessibility", "<init>", "(Ljava/lang/String;Lrx/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/a;", "()Lrx/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.s4$h, reason: from toString */
    public static final /* data */ class LoadingLivePriceAccessibility {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIClientAccessibility aPIClientAccessibility;

        public LoadingLivePriceAccessibility(@NotNull String __typename, @NotNull APIClientAccessibility aPIClientAccessibility) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aPIClientAccessibility, "aPIClientAccessibility");
            this.__typename = __typename;
            this.aPIClientAccessibility = aPIClientAccessibility;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final APIClientAccessibility getAPIClientAccessibility() {
            return this.aPIClientAccessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoadingLivePriceAccessibility)) {
                return false;
            }
            LoadingLivePriceAccessibility loadingLivePriceAccessibility = (LoadingLivePriceAccessibility) other;
            return Intrinsics.m123810e(this.__typename, loadingLivePriceAccessibility.__typename) && Intrinsics.m123810e(this.aPIClientAccessibility, loadingLivePriceAccessibility.aPIClientAccessibility);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPIClientAccessibility.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoadingLivePriceAccessibility(__typename=" + this.__typename + ", aPIClientAccessibility=" + this.aPIClientAccessibility + ")";
        }
    }

    /* compiled from: APIPriceInsightsSubscriptionDetail.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lrx/s4$i;", "", "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.s4$i, reason: from toString */
    public static final /* data */ class OnClickAnalyticsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String linkName;

        public OnClickAnalyticsList(@NotNull String referrerId, @NotNull String linkName) {
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            this.referrerId = referrerId;
            this.linkName = linkName;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnClickAnalyticsList)) {
                return false;
            }
            OnClickAnalyticsList onClickAnalyticsList = (OnClickAnalyticsList) other;
            return Intrinsics.m123810e(this.referrerId, onClickAnalyticsList.referrerId) && Intrinsics.m123810e(this.linkName, onClickAnalyticsList.linkName);
        }

        public int hashCode() {
            return (this.referrerId.hashCode() * 31) + this.linkName.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnClickAnalyticsList(referrerId=" + this.referrerId + ", linkName=" + this.linkName + ")";
        }
    }

    /* compiled from: APIPriceInsightsSubscriptionDetail.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lrx/s4$j;", "", "", "value", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.s4$j, reason: from toString */
    public static final /* data */ class Resource {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public Resource(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Resource) && Intrinsics.m123810e(this.value, ((Resource) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "Resource(value=" + this.value + ")";
        }
    }

    public APIPriceInsightsSubscriptionDetail(List<DisplayAnalyticsList> list, List<OnClickAnalyticsList> list2, @NotNull String primary, @NotNull List<String> secondaries, @NotNull String subscriptionId, Integer num, Action action, @NotNull LivePriceUnavailableLabel livePriceUnavailableLabel, @NotNull Accessibility accessibility, @NotNull LoadingLivePriceAccessibility loadingLivePriceAccessibility, @NotNull LivePriceUnavailableAccessibility livePriceUnavailableAccessibility) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
        Intrinsics.checkNotNullParameter(livePriceUnavailableLabel, "livePriceUnavailableLabel");
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(loadingLivePriceAccessibility, "loadingLivePriceAccessibility");
        Intrinsics.checkNotNullParameter(livePriceUnavailableAccessibility, "livePriceUnavailableAccessibility");
        this.displayAnalyticsList = list;
        this.onClickAnalyticsList = list2;
        this.primary = primary;
        this.secondaries = secondaries;
        this.subscriptionId = subscriptionId;
        this.displayIndex = num;
        this.action = action;
        this.livePriceUnavailableLabel = livePriceUnavailableLabel;
        this.accessibility = accessibility;
        this.loadingLivePriceAccessibility = loadingLivePriceAccessibility;
        this.livePriceUnavailableAccessibility = livePriceUnavailableAccessibility;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Accessibility getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    /* renamed from: c */
    public final List<DisplayAnalyticsList> m208909c() {
        return this.displayAnalyticsList;
    }

    /* renamed from: d, reason: from getter */
    public final Integer getDisplayIndex() {
        return this.displayIndex;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final LivePriceUnavailableAccessibility getLivePriceUnavailableAccessibility() {
        return this.livePriceUnavailableAccessibility;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof APIPriceInsightsSubscriptionDetail)) {
            return false;
        }
        APIPriceInsightsSubscriptionDetail aPIPriceInsightsSubscriptionDetail = (APIPriceInsightsSubscriptionDetail) other;
        return Intrinsics.m123810e(this.displayAnalyticsList, aPIPriceInsightsSubscriptionDetail.displayAnalyticsList) && Intrinsics.m123810e(this.onClickAnalyticsList, aPIPriceInsightsSubscriptionDetail.onClickAnalyticsList) && Intrinsics.m123810e(this.primary, aPIPriceInsightsSubscriptionDetail.primary) && Intrinsics.m123810e(this.secondaries, aPIPriceInsightsSubscriptionDetail.secondaries) && Intrinsics.m123810e(this.subscriptionId, aPIPriceInsightsSubscriptionDetail.subscriptionId) && Intrinsics.m123810e(this.displayIndex, aPIPriceInsightsSubscriptionDetail.displayIndex) && Intrinsics.m123810e(this.action, aPIPriceInsightsSubscriptionDetail.action) && Intrinsics.m123810e(this.livePriceUnavailableLabel, aPIPriceInsightsSubscriptionDetail.livePriceUnavailableLabel) && Intrinsics.m123810e(this.accessibility, aPIPriceInsightsSubscriptionDetail.accessibility) && Intrinsics.m123810e(this.loadingLivePriceAccessibility, aPIPriceInsightsSubscriptionDetail.loadingLivePriceAccessibility) && Intrinsics.m123810e(this.livePriceUnavailableAccessibility, aPIPriceInsightsSubscriptionDetail.livePriceUnavailableAccessibility);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final LivePriceUnavailableLabel getLivePriceUnavailableLabel() {
        return this.livePriceUnavailableLabel;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final LoadingLivePriceAccessibility getLoadingLivePriceAccessibility() {
        return this.loadingLivePriceAccessibility;
    }

    /* renamed from: h */
    public final List<OnClickAnalyticsList> m208914h() {
        return this.onClickAnalyticsList;
    }

    public int hashCode() {
        List<DisplayAnalyticsList> list = this.displayAnalyticsList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<OnClickAnalyticsList> list2 = this.onClickAnalyticsList;
        int iHashCode2 = (((((((iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31) + this.primary.hashCode()) * 31) + this.secondaries.hashCode()) * 31) + this.subscriptionId.hashCode()) * 31;
        Integer num = this.displayIndex;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Action action = this.action;
        return ((((((((iHashCode3 + (action != null ? action.hashCode() : 0)) * 31) + this.livePriceUnavailableLabel.hashCode()) * 31) + this.accessibility.hashCode()) * 31) + this.loadingLivePriceAccessibility.hashCode()) * 31) + this.livePriceUnavailableAccessibility.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    /* renamed from: j */
    public final List<String> m208916j() {
        return this.secondaries;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    @NotNull
    public String toString() {
        return "APIPriceInsightsSubscriptionDetail(displayAnalyticsList=" + this.displayAnalyticsList + ", onClickAnalyticsList=" + this.onClickAnalyticsList + ", primary=" + this.primary + ", secondaries=" + this.secondaries + ", subscriptionId=" + this.subscriptionId + ", displayIndex=" + this.displayIndex + ", action=" + this.action + ", livePriceUnavailableLabel=" + this.livePriceUnavailableLabel + ", accessibility=" + this.accessibility + ", loadingLivePriceAccessibility=" + this.loadingLivePriceAccessibility + ", livePriceUnavailableAccessibility=" + this.livePriceUnavailableAccessibility + ")";
    }
}
