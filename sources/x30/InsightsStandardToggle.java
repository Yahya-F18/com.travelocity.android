package x30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClickStreamEventFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.xc0;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsightsStandardToggle.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001:\u0006\u001e\"$\u001c, BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001c\u0010)R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b \u00100¨\u00061"}, m122960d2 = {"Lx30/o;", "Lma/m0;", "Lx30/o$b;", "actionData", "Lx30/o$c;", "actionTrigger", "Lx30/o$f;", "toggle", "", "Lx30/o$d;", "displayAnalytics", "Lx30/o$a;", "actionAnalytics", "Lmd0/xc0;", "errorStateId", "<init>", "(Lx30/o$b;Lx30/o$c;Lx30/o$f;Ljava/util/List;Lx30/o$a;Lmd0/xc0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lx30/o$b;", "b", "()Lx30/o$b;", "e", "Lx30/o$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lx30/o$c;", PhoneLaunchActivity.TAG, "Lx30/o$f;", "()Lx30/o$f;", "g", "Ljava/util/List;", "()Ljava/util/List;", "h", "Lx30/o$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lx30/o$a;", "i", "Lmd0/xc0;", "()Lmd0/xc0;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x30.o, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class InsightsStandardToggle implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ActionData actionData;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final ActionTrigger actionTrigger;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Toggle toggle;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<DisplayAnalytic> displayAnalytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final ActionAnalytics actionAnalytics;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final xc0 errorStateId;

    /* compiled from: InsightsStandardToggle.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx30/o$a;", "", "", "__typename", "Lx30/a;", "dealsClickstreamAnalytics", "<init>", "(Ljava/lang/String;Lx30/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lx30/a;", "()Lx30/a;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x30.o$a, reason: from toString */
    public static final /* data */ class ActionAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DealsClickstreamAnalytics dealsClickstreamAnalytics;

        public ActionAnalytics(@NotNull String __typename, @NotNull DealsClickstreamAnalytics dealsClickstreamAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dealsClickstreamAnalytics, "dealsClickstreamAnalytics");
            this.__typename = __typename;
            this.dealsClickstreamAnalytics = dealsClickstreamAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DealsClickstreamAnalytics getDealsClickstreamAnalytics() {
            return this.dealsClickstreamAnalytics;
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
            if (!(other instanceof ActionAnalytics)) {
                return false;
            }
            ActionAnalytics actionAnalytics = (ActionAnalytics) other;
            return Intrinsics.m123810e(this.__typename, actionAnalytics.__typename) && Intrinsics.m123810e(this.dealsClickstreamAnalytics, actionAnalytics.dealsClickstreamAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dealsClickstreamAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActionAnalytics(__typename=" + this.__typename + ", dealsClickstreamAnalytics=" + this.dealsClickstreamAnalytics + ")";
        }
    }

    /* compiled from: InsightsStandardToggle.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx30/o$b;", "", "", "__typename", "Lx30/o$e;", "onDealsToggleActionData", "<init>", "(Ljava/lang/String;Lx30/o$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lx30/o$e;", "()Lx30/o$e;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x30.o$b, reason: from toString */
    public static final /* data */ class ActionData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnDealsToggleActionData onDealsToggleActionData;

        public ActionData(@NotNull String __typename, OnDealsToggleActionData onDealsToggleActionData) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onDealsToggleActionData = onDealsToggleActionData;
        }

        /* renamed from: a, reason: from getter */
        public final OnDealsToggleActionData getOnDealsToggleActionData() {
            return this.onDealsToggleActionData;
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
            if (!(other instanceof ActionData)) {
                return false;
            }
            ActionData actionData = (ActionData) other;
            return Intrinsics.m123810e(this.__typename, actionData.__typename) && Intrinsics.m123810e(this.onDealsToggleActionData, actionData.onDealsToggleActionData);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnDealsToggleActionData onDealsToggleActionData = this.onDealsToggleActionData;
            return iHashCode + (onDealsToggleActionData == null ? 0 : onDealsToggleActionData.hashCode());
        }

        @NotNull
        public String toString() {
            return "ActionData(__typename=" + this.__typename + ", onDealsToggleActionData=" + this.onDealsToggleActionData + ")";
        }
    }

    /* compiled from: InsightsStandardToggle.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lx30/o$c;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "actionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x30.o$c, reason: from toString */
    public static final /* data */ class ActionTrigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String actionId;

        public ActionTrigger(String str, @NotNull String actionId) {
            Intrinsics.checkNotNullParameter(actionId, "actionId");
            this.accessibility = str;
            this.actionId = actionId;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getActionId() {
            return this.actionId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionTrigger)) {
                return false;
            }
            ActionTrigger actionTrigger = (ActionTrigger) other;
            return Intrinsics.m123810e(this.accessibility, actionTrigger.accessibility) && Intrinsics.m123810e(this.actionId, actionTrigger.actionId);
        }

        public int hashCode() {
            String str = this.accessibility;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.actionId.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActionTrigger(accessibility=" + this.accessibility + ", actionId=" + this.actionId + ")";
        }
    }

    /* compiled from: InsightsStandardToggle.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx30/o$d;", "", "", "__typename", "Lke/a;", "clickStreamEventFragment", "<init>", "(Ljava/lang/String;Lke/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/a;", "()Lke/a;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x30.o$d, reason: from toString */
    public static final /* data */ class DisplayAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClickStreamEventFragment clickStreamEventFragment;

        public DisplayAnalytic(@NotNull String __typename, @NotNull ClickStreamEventFragment clickStreamEventFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clickStreamEventFragment, "clickStreamEventFragment");
            this.__typename = __typename;
            this.clickStreamEventFragment = clickStreamEventFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClickStreamEventFragment getClickStreamEventFragment() {
            return this.clickStreamEventFragment;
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
            if (!(other instanceof DisplayAnalytic)) {
                return false;
            }
            DisplayAnalytic displayAnalytic = (DisplayAnalytic) other;
            return Intrinsics.m123810e(this.__typename, displayAnalytic.__typename) && Intrinsics.m123810e(this.clickStreamEventFragment, displayAnalytic.clickStreamEventFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clickStreamEventFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayAnalytic(__typename=" + this.__typename + ", clickStreamEventFragment=" + this.clickStreamEventFragment + ")";
        }
    }

    /* compiled from: InsightsStandardToggle.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lx30/o$e;", "", "", "__typename", "subscriptionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x30.o$e, reason: from toString */
    public static final /* data */ class OnDealsToggleActionData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String subscriptionId;

        public OnDealsToggleActionData(@NotNull String __typename, @NotNull String subscriptionId) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
            this.__typename = __typename;
            this.subscriptionId = subscriptionId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getSubscriptionId() {
            return this.subscriptionId;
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
            if (!(other instanceof OnDealsToggleActionData)) {
                return false;
            }
            OnDealsToggleActionData onDealsToggleActionData = (OnDealsToggleActionData) other;
            return Intrinsics.m123810e(this.__typename, onDealsToggleActionData.__typename) && Intrinsics.m123810e(this.subscriptionId, onDealsToggleActionData.subscriptionId);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.subscriptionId.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnDealsToggleActionData(__typename=" + this.__typename + ", subscriptionId=" + this.subscriptionId + ")";
        }
    }

    /* compiled from: InsightsStandardToggle.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001b\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001c\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001d\u0010\u0018R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001e\u0010\u000fR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b\u001f\u0010\u000fR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b \u0010\u000f¨\u0006!"}, m122960d2 = {"Lx30/o$f;", "", "", "checked", "", "checkedAccessibilityLabel", "checkedDescription", "checkedLabel", "enabled", "uncheckedAccessibilityLabel", "uncheckedDescription", "uncheckedLabel", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "h", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x30.o$f, reason: from toString */
    public static final /* data */ class Toggle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean checked;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String checkedAccessibilityLabel;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String checkedDescription;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String checkedLabel;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean enabled;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final String uncheckedAccessibilityLabel;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final String uncheckedDescription;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final String uncheckedLabel;

        public Toggle(boolean z14, String str, String str2, @NotNull String checkedLabel, boolean z15, String str3, String str4, @NotNull String uncheckedLabel) {
            Intrinsics.checkNotNullParameter(checkedLabel, "checkedLabel");
            Intrinsics.checkNotNullParameter(uncheckedLabel, "uncheckedLabel");
            this.checked = z14;
            this.checkedAccessibilityLabel = str;
            this.checkedDescription = str2;
            this.checkedLabel = checkedLabel;
            this.enabled = z15;
            this.uncheckedAccessibilityLabel = str3;
            this.uncheckedDescription = str4;
            this.uncheckedLabel = uncheckedLabel;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getChecked() {
            return this.checked;
        }

        /* renamed from: b, reason: from getter */
        public final String getCheckedAccessibilityLabel() {
            return this.checkedAccessibilityLabel;
        }

        /* renamed from: c, reason: from getter */
        public final String getCheckedDescription() {
            return this.checkedDescription;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getCheckedLabel() {
            return this.checkedLabel;
        }

        /* renamed from: e, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Toggle)) {
                return false;
            }
            Toggle toggle = (Toggle) other;
            return this.checked == toggle.checked && Intrinsics.m123810e(this.checkedAccessibilityLabel, toggle.checkedAccessibilityLabel) && Intrinsics.m123810e(this.checkedDescription, toggle.checkedDescription) && Intrinsics.m123810e(this.checkedLabel, toggle.checkedLabel) && this.enabled == toggle.enabled && Intrinsics.m123810e(this.uncheckedAccessibilityLabel, toggle.uncheckedAccessibilityLabel) && Intrinsics.m123810e(this.uncheckedDescription, toggle.uncheckedDescription) && Intrinsics.m123810e(this.uncheckedLabel, toggle.uncheckedLabel);
        }

        /* renamed from: f, reason: from getter */
        public final String getUncheckedAccessibilityLabel() {
            return this.uncheckedAccessibilityLabel;
        }

        /* renamed from: g, reason: from getter */
        public final String getUncheckedDescription() {
            return this.uncheckedDescription;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final String getUncheckedLabel() {
            return this.uncheckedLabel;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.checked) * 31;
            String str = this.checkedAccessibilityLabel;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.checkedDescription;
            int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.checkedLabel.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31;
            String str3 = this.uncheckedAccessibilityLabel;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.uncheckedDescription;
            return ((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.uncheckedLabel.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toggle(checked=" + this.checked + ", checkedAccessibilityLabel=" + this.checkedAccessibilityLabel + ", checkedDescription=" + this.checkedDescription + ", checkedLabel=" + this.checkedLabel + ", enabled=" + this.enabled + ", uncheckedAccessibilityLabel=" + this.uncheckedAccessibilityLabel + ", uncheckedDescription=" + this.uncheckedDescription + ", uncheckedLabel=" + this.uncheckedLabel + ")";
        }
    }

    public InsightsStandardToggle(ActionData actionData, @NotNull ActionTrigger actionTrigger, @NotNull Toggle toggle, List<DisplayAnalytic> list, @NotNull ActionAnalytics actionAnalytics, xc0 xc0Var) {
        Intrinsics.checkNotNullParameter(actionTrigger, "actionTrigger");
        Intrinsics.checkNotNullParameter(toggle, "toggle");
        Intrinsics.checkNotNullParameter(actionAnalytics, "actionAnalytics");
        this.actionData = actionData;
        this.actionTrigger = actionTrigger;
        this.toggle = toggle;
        this.displayAnalytics = list;
        this.actionAnalytics = actionAnalytics;
        this.errorStateId = xc0Var;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ActionAnalytics getActionAnalytics() {
        return this.actionAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final ActionData getActionData() {
        return this.actionData;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ActionTrigger getActionTrigger() {
        return this.actionTrigger;
    }

    /* renamed from: d */
    public final List<DisplayAnalytic> m258148d() {
        return this.displayAnalytics;
    }

    /* renamed from: e, reason: from getter */
    public final xc0 getErrorStateId() {
        return this.errorStateId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsightsStandardToggle)) {
            return false;
        }
        InsightsStandardToggle insightsStandardToggle = (InsightsStandardToggle) other;
        return Intrinsics.m123810e(this.actionData, insightsStandardToggle.actionData) && Intrinsics.m123810e(this.actionTrigger, insightsStandardToggle.actionTrigger) && Intrinsics.m123810e(this.toggle, insightsStandardToggle.toggle) && Intrinsics.m123810e(this.displayAnalytics, insightsStandardToggle.displayAnalytics) && Intrinsics.m123810e(this.actionAnalytics, insightsStandardToggle.actionAnalytics) && this.errorStateId == insightsStandardToggle.errorStateId;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final Toggle getToggle() {
        return this.toggle;
    }

    public int hashCode() {
        ActionData actionData = this.actionData;
        int iHashCode = (((((actionData == null ? 0 : actionData.hashCode()) * 31) + this.actionTrigger.hashCode()) * 31) + this.toggle.hashCode()) * 31;
        List<DisplayAnalytic> list = this.displayAnalytics;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.actionAnalytics.hashCode()) * 31;
        xc0 xc0Var = this.errorStateId;
        return iHashCode2 + (xc0Var != null ? xc0Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InsightsStandardToggle(actionData=" + this.actionData + ", actionTrigger=" + this.actionTrigger + ", toggle=" + this.toggle + ", displayAnalytics=" + this.displayAnalytics + ", actionAnalytics=" + this.actionAnalytics + ", errorStateId=" + this.errorStateId + ")";
    }
}
