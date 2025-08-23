package p587rx;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: APIPriceInsightsTrackingToggle.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001:\u0004#!54B\u0083\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010&\u001a\u0004\b)\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b+\u0010\u0019R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010&\u001a\u0004\b%\u0010\u0019R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b!\u0010/R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b2\u0010&\u001a\u0004\b4\u0010\u0019R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b5\u0010\u0019R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b-\u0010\u0019R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b6\u0010&\u001a\u0004\b0\u0010\u0019R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b,\u00109R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b*\u0010<¨\u0006="}, m122960d2 = {"Lrx/r5;", "Lma/m0;", "", "checked", "", "checkedLabel", "enabled", "uncheckedLabel", "uncheckedDescription", "checkedDescription", "Lrx/r5$a;", "checkedAnalytics", "Lrx/r5$d;", "uncheckedAnalytics", "checkedAccessibilityDescription", "checkedAccessibilityLabel", "uncheckedAccessibilityDescription", "uncheckedAccessibilityLabel", "Lrx/r5$c;", "toggleOnAction", "Lrx/r5$b;", "toggleOffAction", "<init>", "(ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lrx/r5$a;Lrx/r5$d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lrx/r5$c;Lrx/r5$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "e", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "g", "n", "h", "m", "i", "j", "Lrx/r5$a;", "()Lrx/r5$a;", "k", "Lrx/r5$d;", "l", "()Lrx/r5$d;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "o", "p", "Lrx/r5$c;", "()Lrx/r5$c;", "q", "Lrx/r5$b;", "()Lrx/r5$b;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx.r5, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class APIPriceInsightsTrackingToggle implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean checked;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String checkedLabel;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean enabled;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String uncheckedLabel;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String uncheckedDescription;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String checkedDescription;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final CheckedAnalytics checkedAnalytics;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final UncheckedAnalytics uncheckedAnalytics;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final String checkedAccessibilityDescription;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final String checkedAccessibilityLabel;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final String uncheckedAccessibilityDescription;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final String uncheckedAccessibilityLabel;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @NotNull
    public final ToggleOnAction toggleOnAction;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    @NotNull
    public final ToggleOffAction toggleOffAction;

    /* compiled from: APIPriceInsightsTrackingToggle.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lrx/r5$a;", "", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.r5$a, reason: from toString */
    public static final /* data */ class CheckedAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String linkName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        public CheckedAnalytics(@NotNull String linkName, @NotNull String referrerId) {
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
            if (!(other instanceof CheckedAnalytics)) {
                return false;
            }
            CheckedAnalytics checkedAnalytics = (CheckedAnalytics) other;
            return Intrinsics.m123810e(this.linkName, checkedAnalytics.linkName) && Intrinsics.m123810e(this.referrerId, checkedAnalytics.referrerId);
        }

        public int hashCode() {
            return (this.linkName.hashCode() * 31) + this.referrerId.hashCode();
        }

        @NotNull
        public String toString() {
            return "CheckedAnalytics(linkName=" + this.linkName + ", referrerId=" + this.referrerId + ")";
        }
    }

    /* compiled from: APIPriceInsightsTrackingToggle.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/r5$b;", "", "", "__typename", "Lrx/n5;", "aPIPriceInsightsToggleOffAction", "<init>", "(Ljava/lang/String;Lrx/n5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/n5;", "()Lrx/n5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.r5$b, reason: from toString */
    public static final /* data */ class ToggleOffAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIPriceInsightsToggleOffAction aPIPriceInsightsToggleOffAction;

        public ToggleOffAction(@NotNull String __typename, @NotNull APIPriceInsightsToggleOffAction aPIPriceInsightsToggleOffAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aPIPriceInsightsToggleOffAction, "aPIPriceInsightsToggleOffAction");
            this.__typename = __typename;
            this.aPIPriceInsightsToggleOffAction = aPIPriceInsightsToggleOffAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final APIPriceInsightsToggleOffAction getAPIPriceInsightsToggleOffAction() {
            return this.aPIPriceInsightsToggleOffAction;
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
            if (!(other instanceof ToggleOffAction)) {
                return false;
            }
            ToggleOffAction toggleOffAction = (ToggleOffAction) other;
            return Intrinsics.m123810e(this.__typename, toggleOffAction.__typename) && Intrinsics.m123810e(this.aPIPriceInsightsToggleOffAction, toggleOffAction.aPIPriceInsightsToggleOffAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPIPriceInsightsToggleOffAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "ToggleOffAction(__typename=" + this.__typename + ", aPIPriceInsightsToggleOffAction=" + this.aPIPriceInsightsToggleOffAction + ")";
        }
    }

    /* compiled from: APIPriceInsightsTrackingToggle.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lrx/r5$c;", "", "", "__typename", "Lrx/q;", "aPICreatePriceInsightsTrackingAction", "Lrx/m6;", "aPIValidateTravelerLoggedInAction", "<init>", "(Ljava/lang/String;Lrx/q;Lrx/m6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lrx/q;", "()Lrx/q;", "Lrx/m6;", "()Lrx/m6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.r5$c, reason: from toString */
    public static final /* data */ class ToggleOnAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final APICreatePriceInsightsTrackingAction aPICreatePriceInsightsTrackingAction;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final APIValidateTravelerLoggedInAction aPIValidateTravelerLoggedInAction;

        public ToggleOnAction(@NotNull String __typename, APICreatePriceInsightsTrackingAction aPICreatePriceInsightsTrackingAction, APIValidateTravelerLoggedInAction aPIValidateTravelerLoggedInAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.aPICreatePriceInsightsTrackingAction = aPICreatePriceInsightsTrackingAction;
            this.aPIValidateTravelerLoggedInAction = aPIValidateTravelerLoggedInAction;
        }

        /* renamed from: a, reason: from getter */
        public final APICreatePriceInsightsTrackingAction getAPICreatePriceInsightsTrackingAction() {
            return this.aPICreatePriceInsightsTrackingAction;
        }

        /* renamed from: b, reason: from getter */
        public final APIValidateTravelerLoggedInAction getAPIValidateTravelerLoggedInAction() {
            return this.aPIValidateTravelerLoggedInAction;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToggleOnAction)) {
                return false;
            }
            ToggleOnAction toggleOnAction = (ToggleOnAction) other;
            return Intrinsics.m123810e(this.__typename, toggleOnAction.__typename) && Intrinsics.m123810e(this.aPICreatePriceInsightsTrackingAction, toggleOnAction.aPICreatePriceInsightsTrackingAction) && Intrinsics.m123810e(this.aPIValidateTravelerLoggedInAction, toggleOnAction.aPIValidateTravelerLoggedInAction);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            APICreatePriceInsightsTrackingAction aPICreatePriceInsightsTrackingAction = this.aPICreatePriceInsightsTrackingAction;
            int iHashCode2 = (iHashCode + (aPICreatePriceInsightsTrackingAction == null ? 0 : aPICreatePriceInsightsTrackingAction.hashCode())) * 31;
            APIValidateTravelerLoggedInAction aPIValidateTravelerLoggedInAction = this.aPIValidateTravelerLoggedInAction;
            return iHashCode2 + (aPIValidateTravelerLoggedInAction != null ? aPIValidateTravelerLoggedInAction.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ToggleOnAction(__typename=" + this.__typename + ", aPICreatePriceInsightsTrackingAction=" + this.aPICreatePriceInsightsTrackingAction + ", aPIValidateTravelerLoggedInAction=" + this.aPIValidateTravelerLoggedInAction + ")";
        }
    }

    /* compiled from: APIPriceInsightsTrackingToggle.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lrx/r5$d;", "", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.r5$d, reason: from toString */
    public static final /* data */ class UncheckedAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String linkName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        public UncheckedAnalytics(@NotNull String linkName, @NotNull String referrerId) {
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
            if (!(other instanceof UncheckedAnalytics)) {
                return false;
            }
            UncheckedAnalytics uncheckedAnalytics = (UncheckedAnalytics) other;
            return Intrinsics.m123810e(this.linkName, uncheckedAnalytics.linkName) && Intrinsics.m123810e(this.referrerId, uncheckedAnalytics.referrerId);
        }

        public int hashCode() {
            return (this.linkName.hashCode() * 31) + this.referrerId.hashCode();
        }

        @NotNull
        public String toString() {
            return "UncheckedAnalytics(linkName=" + this.linkName + ", referrerId=" + this.referrerId + ")";
        }
    }

    public APIPriceInsightsTrackingToggle(boolean z14, @NotNull String checkedLabel, boolean z15, @NotNull String uncheckedLabel, @NotNull String uncheckedDescription, @NotNull String checkedDescription, CheckedAnalytics checkedAnalytics, UncheckedAnalytics uncheckedAnalytics, String str, String str2, String str3, String str4, @NotNull ToggleOnAction toggleOnAction, @NotNull ToggleOffAction toggleOffAction) {
        Intrinsics.checkNotNullParameter(checkedLabel, "checkedLabel");
        Intrinsics.checkNotNullParameter(uncheckedLabel, "uncheckedLabel");
        Intrinsics.checkNotNullParameter(uncheckedDescription, "uncheckedDescription");
        Intrinsics.checkNotNullParameter(checkedDescription, "checkedDescription");
        Intrinsics.checkNotNullParameter(toggleOnAction, "toggleOnAction");
        Intrinsics.checkNotNullParameter(toggleOffAction, "toggleOffAction");
        this.checked = z14;
        this.checkedLabel = checkedLabel;
        this.enabled = z15;
        this.uncheckedLabel = uncheckedLabel;
        this.uncheckedDescription = uncheckedDescription;
        this.checkedDescription = checkedDescription;
        this.checkedAnalytics = checkedAnalytics;
        this.uncheckedAnalytics = uncheckedAnalytics;
        this.checkedAccessibilityDescription = str;
        this.checkedAccessibilityLabel = str2;
        this.uncheckedAccessibilityDescription = str3;
        this.uncheckedAccessibilityLabel = str4;
        this.toggleOnAction = toggleOnAction;
        this.toggleOffAction = toggleOffAction;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getChecked() {
        return this.checked;
    }

    /* renamed from: b, reason: from getter */
    public final String getCheckedAccessibilityDescription() {
        return this.checkedAccessibilityDescription;
    }

    /* renamed from: c, reason: from getter */
    public final String getCheckedAccessibilityLabel() {
        return this.checkedAccessibilityLabel;
    }

    /* renamed from: d, reason: from getter */
    public final CheckedAnalytics getCheckedAnalytics() {
        return this.checkedAnalytics;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getCheckedDescription() {
        return this.checkedDescription;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof APIPriceInsightsTrackingToggle)) {
            return false;
        }
        APIPriceInsightsTrackingToggle aPIPriceInsightsTrackingToggle = (APIPriceInsightsTrackingToggle) other;
        return this.checked == aPIPriceInsightsTrackingToggle.checked && Intrinsics.m123810e(this.checkedLabel, aPIPriceInsightsTrackingToggle.checkedLabel) && this.enabled == aPIPriceInsightsTrackingToggle.enabled && Intrinsics.m123810e(this.uncheckedLabel, aPIPriceInsightsTrackingToggle.uncheckedLabel) && Intrinsics.m123810e(this.uncheckedDescription, aPIPriceInsightsTrackingToggle.uncheckedDescription) && Intrinsics.m123810e(this.checkedDescription, aPIPriceInsightsTrackingToggle.checkedDescription) && Intrinsics.m123810e(this.checkedAnalytics, aPIPriceInsightsTrackingToggle.checkedAnalytics) && Intrinsics.m123810e(this.uncheckedAnalytics, aPIPriceInsightsTrackingToggle.uncheckedAnalytics) && Intrinsics.m123810e(this.checkedAccessibilityDescription, aPIPriceInsightsTrackingToggle.checkedAccessibilityDescription) && Intrinsics.m123810e(this.checkedAccessibilityLabel, aPIPriceInsightsTrackingToggle.checkedAccessibilityLabel) && Intrinsics.m123810e(this.uncheckedAccessibilityDescription, aPIPriceInsightsTrackingToggle.uncheckedAccessibilityDescription) && Intrinsics.m123810e(this.uncheckedAccessibilityLabel, aPIPriceInsightsTrackingToggle.uncheckedAccessibilityLabel) && Intrinsics.m123810e(this.toggleOnAction, aPIPriceInsightsTrackingToggle.toggleOnAction) && Intrinsics.m123810e(this.toggleOffAction, aPIPriceInsightsTrackingToggle.toggleOffAction);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getCheckedLabel() {
        return this.checkedLabel;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final ToggleOffAction getToggleOffAction() {
        return this.toggleOffAction;
    }

    public int hashCode() {
        int iHashCode = ((((((((((Boolean.hashCode(this.checked) * 31) + this.checkedLabel.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + this.uncheckedLabel.hashCode()) * 31) + this.uncheckedDescription.hashCode()) * 31) + this.checkedDescription.hashCode()) * 31;
        CheckedAnalytics checkedAnalytics = this.checkedAnalytics;
        int iHashCode2 = (iHashCode + (checkedAnalytics == null ? 0 : checkedAnalytics.hashCode())) * 31;
        UncheckedAnalytics uncheckedAnalytics = this.uncheckedAnalytics;
        int iHashCode3 = (iHashCode2 + (uncheckedAnalytics == null ? 0 : uncheckedAnalytics.hashCode())) * 31;
        String str = this.checkedAccessibilityDescription;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.checkedAccessibilityLabel;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.uncheckedAccessibilityDescription;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.uncheckedAccessibilityLabel;
        return ((((iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.toggleOnAction.hashCode()) * 31) + this.toggleOffAction.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final ToggleOnAction getToggleOnAction() {
        return this.toggleOnAction;
    }

    /* renamed from: j, reason: from getter */
    public final String getUncheckedAccessibilityDescription() {
        return this.uncheckedAccessibilityDescription;
    }

    /* renamed from: k, reason: from getter */
    public final String getUncheckedAccessibilityLabel() {
        return this.uncheckedAccessibilityLabel;
    }

    /* renamed from: l, reason: from getter */
    public final UncheckedAnalytics getUncheckedAnalytics() {
        return this.uncheckedAnalytics;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final String getUncheckedDescription() {
        return this.uncheckedDescription;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final String getUncheckedLabel() {
        return this.uncheckedLabel;
    }

    @NotNull
    public String toString() {
        return "APIPriceInsightsTrackingToggle(checked=" + this.checked + ", checkedLabel=" + this.checkedLabel + ", enabled=" + this.enabled + ", uncheckedLabel=" + this.uncheckedLabel + ", uncheckedDescription=" + this.uncheckedDescription + ", checkedDescription=" + this.checkedDescription + ", checkedAnalytics=" + this.checkedAnalytics + ", uncheckedAnalytics=" + this.uncheckedAnalytics + ", checkedAccessibilityDescription=" + this.checkedAccessibilityDescription + ", checkedAccessibilityLabel=" + this.checkedAccessibilityLabel + ", uncheckedAccessibilityDescription=" + this.uncheckedAccessibilityDescription + ", uncheckedAccessibilityLabel=" + this.uncheckedAccessibilityLabel + ", toggleOnAction=" + this.toggleOnAction + ", toggleOffAction=" + this.toggleOffAction + ")";
    }
}
