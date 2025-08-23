package p475of;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityAnalytics;

/* compiled from: ActivityAssortedComponentsTile.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0004\u0011\u0015\u0016\u0013B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m122960d2 = {"Lof/b;", "Lma/m0;", "Lof/b$d;", "sortDisclaimer", "<init>", "(Lof/b$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lof/b$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lof/b$d;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: of.b, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ActivityAssortedComponentsTile implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final SortDisclaimer sortDisclaimer;

    /* compiled from: ActivityAssortedComponentsTile.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lof/b$a;", "", "", "__typename", "Lwk/i;", "activityAnalytics", "<init>", "(Ljava/lang/String;Lwk/i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwk/i;", "()Lwk/i;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: of.b$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ActivityAnalytics activityAnalytics;

        public Analytics(@NotNull String __typename, @NotNull ActivityAnalytics activityAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(activityAnalytics, "activityAnalytics");
            this.__typename = __typename;
            this.activityAnalytics = activityAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ActivityAnalytics getActivityAnalytics() {
            return this.activityAnalytics;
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
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.activityAnalytics, analytics.activityAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.activityAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", activityAnalytics=" + this.activityAnalytics + ")";
        }
    }

    /* compiled from: ActivityAssortedComponentsTile.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lof/b$b;", "", "", "__typename", "Lof/b$c;", "onActivityLinkClickAction", "<init>", "(Ljava/lang/String;Lof/b$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lof/b$c;", "()Lof/b$c;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: of.b$b, reason: from toString */
    public static final /* data */ class ClickAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnActivityLinkClickAction onActivityLinkClickAction;

        public ClickAction(@NotNull String __typename, OnActivityLinkClickAction onActivityLinkClickAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onActivityLinkClickAction = onActivityLinkClickAction;
        }

        /* renamed from: a, reason: from getter */
        public final OnActivityLinkClickAction getOnActivityLinkClickAction() {
            return this.onActivityLinkClickAction;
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
            if (!(other instanceof ClickAction)) {
                return false;
            }
            ClickAction clickAction = (ClickAction) other;
            return Intrinsics.m123810e(this.__typename, clickAction.__typename) && Intrinsics.m123810e(this.onActivityLinkClickAction, clickAction.onActivityLinkClickAction);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnActivityLinkClickAction onActivityLinkClickAction = this.onActivityLinkClickAction;
            return iHashCode + (onActivityLinkClickAction == null ? 0 : onActivityLinkClickAction.hashCode());
        }

        @NotNull
        public String toString() {
            return "ClickAction(__typename=" + this.__typename + ", onActivityLinkClickAction=" + this.onActivityLinkClickAction + ")";
        }
    }

    /* compiled from: ActivityAssortedComponentsTile.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lof/b$c;", "", "", "anchorTagUrl", "Lof/b$a;", "analytics", "<init>", "(Ljava/lang/String;Lof/b$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lof/b$a;", "()Lof/b$a;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: of.b$c, reason: from toString */
    public static final /* data */ class OnActivityLinkClickAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String anchorTagUrl;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Analytics analytics;

        public OnActivityLinkClickAction(String str, Analytics analytics) {
            this.anchorTagUrl = str;
            this.analytics = analytics;
        }

        /* renamed from: a, reason: from getter */
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        /* renamed from: b, reason: from getter */
        public final String getAnchorTagUrl() {
            return this.anchorTagUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnActivityLinkClickAction)) {
                return false;
            }
            OnActivityLinkClickAction onActivityLinkClickAction = (OnActivityLinkClickAction) other;
            return Intrinsics.m123810e(this.anchorTagUrl, onActivityLinkClickAction.anchorTagUrl) && Intrinsics.m123810e(this.analytics, onActivityLinkClickAction.analytics);
        }

        public int hashCode() {
            String str = this.anchorTagUrl;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Analytics analytics = this.analytics;
            return iHashCode + (analytics != null ? analytics.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnActivityLinkClickAction(anchorTagUrl=" + this.anchorTagUrl + ", analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: ActivityAssortedComponentsTile.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lof/b$d;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lof/b$b;", "clickAction", "<init>", "(Ljava/lang/String;Lof/b$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lof/b$b;", "()Lof/b$b;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: of.b$d, reason: from toString */
    public static final /* data */ class SortDisclaimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ClickAction clickAction;

        public SortDisclaimer(String str, ClickAction clickAction) {
            this.text = str;
            this.clickAction = clickAction;
        }

        /* renamed from: a, reason: from getter */
        public final ClickAction getClickAction() {
            return this.clickAction;
        }

        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SortDisclaimer)) {
                return false;
            }
            SortDisclaimer sortDisclaimer = (SortDisclaimer) other;
            return Intrinsics.m123810e(this.text, sortDisclaimer.text) && Intrinsics.m123810e(this.clickAction, sortDisclaimer.clickAction);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            ClickAction clickAction = this.clickAction;
            return iHashCode + (clickAction != null ? clickAction.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SortDisclaimer(text=" + this.text + ", clickAction=" + this.clickAction + ")";
        }
    }

    public ActivityAssortedComponentsTile(SortDisclaimer sortDisclaimer) {
        this.sortDisclaimer = sortDisclaimer;
    }

    /* renamed from: a, reason: from getter */
    public final SortDisclaimer getSortDisclaimer() {
        return this.sortDisclaimer;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ActivityAssortedComponentsTile) && Intrinsics.m123810e(this.sortDisclaimer, ((ActivityAssortedComponentsTile) other).sortDisclaimer);
    }

    public int hashCode() {
        SortDisclaimer sortDisclaimer = this.sortDisclaimer;
        if (sortDisclaimer == null) {
            return 0;
        }
        return sortDisclaimer.hashCode();
    }

    @NotNull
    public String toString() {
        return "ActivityAssortedComponentsTile(sortDisclaimer=" + this.sortDisclaimer + ")";
    }
}
