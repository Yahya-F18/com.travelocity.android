package mb0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import k50.TripsUIClickstreamAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import re.IconFragment;
import t50.TripsUiLinkAction;

/* compiled from: TripsUIItemCardLinkContextualContent.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001:\u0004\u0018\u001f#'B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lmb0/t;", "Lma/m0;", "", "primary", "Lmb0/t$d;", "trailingIcon", "Lmb0/t$c;", "linkAction", "Lmb0/t$b;", "leadingGraphic", "Lmb0/t$a;", "clickstreamAnalytics", "<init>", "(Ljava/lang/String;Lmb0/t$d;Lmb0/t$c;Lmb0/t$b;Lmb0/t$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lmb0/t$d;", "()Lmb0/t$d;", PhoneLaunchActivity.TAG, "Lmb0/t$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmb0/t$c;", "g", "Lmb0/t$b;", "b", "()Lmb0/t$b;", "h", "Lmb0/t$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmb0/t$a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mb0.t, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIItemCardLinkContextualContent implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primary;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final TrailingIcon trailingIcon;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final LinkAction linkAction;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final LeadingGraphic leadingGraphic;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClickstreamAnalytics clickstreamAnalytics;

    /* compiled from: TripsUIItemCardLinkContextualContent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmb0/t$a;", "", "", "__typename", "Lk50/c;", "tripsUIClickstreamAnalytics", "<init>", "(Ljava/lang/String;Lk50/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lk50/c;", "()Lk50/c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mb0.t$a, reason: from toString */
    public static final /* data */ class ClickstreamAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;

        public ClickstreamAnalytics(@NotNull String __typename, @NotNull TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIClickstreamAnalytics, "tripsUIClickstreamAnalytics");
            this.__typename = __typename;
            this.tripsUIClickstreamAnalytics = tripsUIClickstreamAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIClickstreamAnalytics getTripsUIClickstreamAnalytics() {
            return this.tripsUIClickstreamAnalytics;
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
            if (!(other instanceof ClickstreamAnalytics)) {
                return false;
            }
            ClickstreamAnalytics clickstreamAnalytics = (ClickstreamAnalytics) other;
            return Intrinsics.m123810e(this.__typename, clickstreamAnalytics.__typename) && Intrinsics.m123810e(this.tripsUIClickstreamAnalytics, clickstreamAnalytics.tripsUIClickstreamAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIClickstreamAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClickstreamAnalytics(__typename=" + this.__typename + ", tripsUIClickstreamAnalytics=" + this.tripsUIClickstreamAnalytics + ")";
        }
    }

    /* compiled from: TripsUIItemCardLinkContextualContent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmb0/t$b;", "", "", "__typename", "Llq/fi;", "uIGraphicFragment", "<init>", "(Ljava/lang/String;Llq/fi;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/fi;", "()Llq/fi;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mb0.t$b, reason: from toString */
    public static final /* data */ class LeadingGraphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UIGraphicFragment uIGraphicFragment;

        public LeadingGraphic(@NotNull String __typename, @NotNull UIGraphicFragment uIGraphicFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uIGraphicFragment, "uIGraphicFragment");
            this.__typename = __typename;
            this.uIGraphicFragment = uIGraphicFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UIGraphicFragment getUIGraphicFragment() {
            return this.uIGraphicFragment;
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
            if (!(other instanceof LeadingGraphic)) {
                return false;
            }
            LeadingGraphic leadingGraphic = (LeadingGraphic) other;
            return Intrinsics.m123810e(this.__typename, leadingGraphic.__typename) && Intrinsics.m123810e(this.uIGraphicFragment, leadingGraphic.uIGraphicFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uIGraphicFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "LeadingGraphic(__typename=" + this.__typename + ", uIGraphicFragment=" + this.uIGraphicFragment + ")";
        }
    }

    /* compiled from: TripsUIItemCardLinkContextualContent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmb0/t$c;", "", "", "__typename", "Lt50/h5;", "tripsUiLinkAction", "<init>", "(Ljava/lang/String;Lt50/h5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/h5;", "()Lt50/h5;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mb0.t$c, reason: from toString */
    public static final /* data */ class LinkAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUiLinkAction tripsUiLinkAction;

        public LinkAction(@NotNull String __typename, @NotNull TripsUiLinkAction tripsUiLinkAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUiLinkAction, "tripsUiLinkAction");
            this.__typename = __typename;
            this.tripsUiLinkAction = tripsUiLinkAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUiLinkAction getTripsUiLinkAction() {
            return this.tripsUiLinkAction;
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
            if (!(other instanceof LinkAction)) {
                return false;
            }
            LinkAction linkAction = (LinkAction) other;
            return Intrinsics.m123810e(this.__typename, linkAction.__typename) && Intrinsics.m123810e(this.tripsUiLinkAction, linkAction.tripsUiLinkAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUiLinkAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "LinkAction(__typename=" + this.__typename + ", tripsUiLinkAction=" + this.tripsUiLinkAction + ")";
        }
    }

    /* compiled from: TripsUIItemCardLinkContextualContent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmb0/t$d;", "", "", "__typename", "Lre/kx;", "iconFragment", "<init>", "(Ljava/lang/String;Lre/kx;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/kx;", "()Lre/kx;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mb0.t$d, reason: from toString */
    public static final /* data */ class TrailingIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IconFragment iconFragment;

        public TrailingIcon(@NotNull String __typename, @NotNull IconFragment iconFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(iconFragment, "iconFragment");
            this.__typename = __typename;
            this.iconFragment = iconFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IconFragment getIconFragment() {
            return this.iconFragment;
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
            if (!(other instanceof TrailingIcon)) {
                return false;
            }
            TrailingIcon trailingIcon = (TrailingIcon) other;
            return Intrinsics.m123810e(this.__typename, trailingIcon.__typename) && Intrinsics.m123810e(this.iconFragment, trailingIcon.iconFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.iconFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrailingIcon(__typename=" + this.__typename + ", iconFragment=" + this.iconFragment + ")";
        }
    }

    public TripsUIItemCardLinkContextualContent(@NotNull String primary, TrailingIcon trailingIcon, @NotNull LinkAction linkAction, LeadingGraphic leadingGraphic, @NotNull ClickstreamAnalytics clickstreamAnalytics) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(linkAction, "linkAction");
        Intrinsics.checkNotNullParameter(clickstreamAnalytics, "clickstreamAnalytics");
        this.primary = primary;
        this.trailingIcon = trailingIcon;
        this.linkAction = linkAction;
        this.leadingGraphic = leadingGraphic;
        this.clickstreamAnalytics = clickstreamAnalytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ClickstreamAnalytics getClickstreamAnalytics() {
        return this.clickstreamAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final LeadingGraphic getLeadingGraphic() {
        return this.leadingGraphic;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final LinkAction getLinkAction() {
        return this.linkAction;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    /* renamed from: e, reason: from getter */
    public final TrailingIcon getTrailingIcon() {
        return this.trailingIcon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIItemCardLinkContextualContent)) {
            return false;
        }
        TripsUIItemCardLinkContextualContent tripsUIItemCardLinkContextualContent = (TripsUIItemCardLinkContextualContent) other;
        return Intrinsics.m123810e(this.primary, tripsUIItemCardLinkContextualContent.primary) && Intrinsics.m123810e(this.trailingIcon, tripsUIItemCardLinkContextualContent.trailingIcon) && Intrinsics.m123810e(this.linkAction, tripsUIItemCardLinkContextualContent.linkAction) && Intrinsics.m123810e(this.leadingGraphic, tripsUIItemCardLinkContextualContent.leadingGraphic) && Intrinsics.m123810e(this.clickstreamAnalytics, tripsUIItemCardLinkContextualContent.clickstreamAnalytics);
    }

    public int hashCode() {
        int iHashCode = this.primary.hashCode() * 31;
        TrailingIcon trailingIcon = this.trailingIcon;
        int iHashCode2 = (((iHashCode + (trailingIcon == null ? 0 : trailingIcon.hashCode())) * 31) + this.linkAction.hashCode()) * 31;
        LeadingGraphic leadingGraphic = this.leadingGraphic;
        return ((iHashCode2 + (leadingGraphic != null ? leadingGraphic.hashCode() : 0)) * 31) + this.clickstreamAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUIItemCardLinkContextualContent(primary=" + this.primary + ", trailingIcon=" + this.trailingIcon + ", linkAction=" + this.linkAction + ", leadingGraphic=" + this.leadingGraphic + ", clickstreamAnalytics=" + this.clickstreamAnalytics + ")";
    }
}
