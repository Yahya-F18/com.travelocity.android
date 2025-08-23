package m70;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import t50.TripsUIOpenMenuFragment;
import t50.TripsUiLinkAction;
import y40.TripsUIMapDirectionsActionFragment;
import y40.TripsVAInitAction;

/* compiled from: TripsUIBookingSummaryActionCardFragment.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u001d B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010\f¨\u0006!"}, m122960d2 = {"Lm70/j;", "Lma/m0;", "", "primary", "Lm70/j$b;", "graphic", "Lm70/j$a;", "action", Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljava/lang/String;Lm70/j$b;Lm70/j$a;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lm70/j$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lm70/j$b;", PhoneLaunchActivity.TAG, "Lm70/j$a;", "b", "()Lm70/j$a;", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m70.j, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIBookingSummaryActionCardFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primary;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Graphic graphic;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Action action;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibility;

    /* compiled from: TripsUIBookingSummaryActionCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010$\u001a\u0004\b\u0019\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\"\u0010&\u001a\u0004\b\u001c\u0010'R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010(\u001a\u0004\b \u0010)¨\u0006*"}, m122960d2 = {"Lm70/j$a;", "", "", "__typename", "Ly40/k0;", "tripsVAInitAction", "Lke/s3;", "uiLinkAction", "Ly40/z;", "tripsUIMapDirectionsActionFragment", "Lt50/n3;", "tripsUIOpenMenuFragment", "Lt50/h5;", "tripsUiLinkAction", "<init>", "(Ljava/lang/String;Ly40/k0;Lke/s3;Ly40/z;Lt50/n3;Lt50/h5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "Ly40/k0;", "d", "()Ly40/k0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lke/s3;", "e", "()Lke/s3;", "Ly40/z;", "()Ly40/z;", "Lt50/n3;", "()Lt50/n3;", "Lt50/h5;", "()Lt50/h5;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m70.j$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TripsVAInitAction tripsVAInitAction;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final UiLinkAction uiLinkAction;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final TripsUIMapDirectionsActionFragment tripsUIMapDirectionsActionFragment;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final TripsUIOpenMenuFragment tripsUIOpenMenuFragment;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final TripsUiLinkAction tripsUiLinkAction;

        public Action(@NotNull String __typename, TripsVAInitAction tripsVAInitAction, UiLinkAction uiLinkAction, TripsUIMapDirectionsActionFragment tripsUIMapDirectionsActionFragment, TripsUIOpenMenuFragment tripsUIOpenMenuFragment, TripsUiLinkAction tripsUiLinkAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.tripsVAInitAction = tripsVAInitAction;
            this.uiLinkAction = uiLinkAction;
            this.tripsUIMapDirectionsActionFragment = tripsUIMapDirectionsActionFragment;
            this.tripsUIOpenMenuFragment = tripsUIOpenMenuFragment;
            this.tripsUiLinkAction = tripsUiLinkAction;
        }

        /* renamed from: a, reason: from getter */
        public final TripsUIMapDirectionsActionFragment getTripsUIMapDirectionsActionFragment() {
            return this.tripsUIMapDirectionsActionFragment;
        }

        /* renamed from: b, reason: from getter */
        public final TripsUIOpenMenuFragment getTripsUIOpenMenuFragment() {
            return this.tripsUIOpenMenuFragment;
        }

        /* renamed from: c, reason: from getter */
        public final TripsUiLinkAction getTripsUiLinkAction() {
            return this.tripsUiLinkAction;
        }

        /* renamed from: d, reason: from getter */
        public final TripsVAInitAction getTripsVAInitAction() {
            return this.tripsVAInitAction;
        }

        /* renamed from: e, reason: from getter */
        public final UiLinkAction getUiLinkAction() {
            return this.uiLinkAction;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.tripsVAInitAction, action.tripsVAInitAction) && Intrinsics.m123810e(this.uiLinkAction, action.uiLinkAction) && Intrinsics.m123810e(this.tripsUIMapDirectionsActionFragment, action.tripsUIMapDirectionsActionFragment) && Intrinsics.m123810e(this.tripsUIOpenMenuFragment, action.tripsUIOpenMenuFragment) && Intrinsics.m123810e(this.tripsUiLinkAction, action.tripsUiLinkAction);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TripsVAInitAction tripsVAInitAction = this.tripsVAInitAction;
            int iHashCode2 = (iHashCode + (tripsVAInitAction == null ? 0 : tripsVAInitAction.hashCode())) * 31;
            UiLinkAction uiLinkAction = this.uiLinkAction;
            int iHashCode3 = (iHashCode2 + (uiLinkAction == null ? 0 : uiLinkAction.hashCode())) * 31;
            TripsUIMapDirectionsActionFragment tripsUIMapDirectionsActionFragment = this.tripsUIMapDirectionsActionFragment;
            int iHashCode4 = (iHashCode3 + (tripsUIMapDirectionsActionFragment == null ? 0 : tripsUIMapDirectionsActionFragment.hashCode())) * 31;
            TripsUIOpenMenuFragment tripsUIOpenMenuFragment = this.tripsUIOpenMenuFragment;
            int iHashCode5 = (iHashCode4 + (tripsUIOpenMenuFragment == null ? 0 : tripsUIOpenMenuFragment.hashCode())) * 31;
            TripsUiLinkAction tripsUiLinkAction = this.tripsUiLinkAction;
            return iHashCode5 + (tripsUiLinkAction != null ? tripsUiLinkAction.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", tripsVAInitAction=" + this.tripsVAInitAction + ", uiLinkAction=" + this.uiLinkAction + ", tripsUIMapDirectionsActionFragment=" + this.tripsUIMapDirectionsActionFragment + ", tripsUIOpenMenuFragment=" + this.tripsUIOpenMenuFragment + ", tripsUiLinkAction=" + this.tripsUiLinkAction + ")";
        }
    }

    /* compiled from: TripsUIBookingSummaryActionCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lm70/j$b;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m70.j$b, reason: from toString */
    public static final /* data */ class Graphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Icon icon;

        public Graphic(@NotNull String __typename, Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.icon = icon;
        }

        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof Graphic)) {
                return false;
            }
            Graphic graphic = (Graphic) other;
            return Intrinsics.m123810e(this.__typename, graphic.__typename) && Intrinsics.m123810e(this.icon, graphic.icon);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            Icon icon = this.icon;
            return iHashCode + (icon == null ? 0 : icon.hashCode());
        }

        @NotNull
        public String toString() {
            return "Graphic(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    public TripsUIBookingSummaryActionCardFragment(@NotNull String primary, @NotNull Graphic graphic, @NotNull Action action, @NotNull String accessibility) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(graphic, "graphic");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        this.primary = primary;
        this.graphic = graphic;
        this.action = action;
        this.accessibility = accessibility;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Graphic getGraphic() {
        return this.graphic;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIBookingSummaryActionCardFragment)) {
            return false;
        }
        TripsUIBookingSummaryActionCardFragment tripsUIBookingSummaryActionCardFragment = (TripsUIBookingSummaryActionCardFragment) other;
        return Intrinsics.m123810e(this.primary, tripsUIBookingSummaryActionCardFragment.primary) && Intrinsics.m123810e(this.graphic, tripsUIBookingSummaryActionCardFragment.graphic) && Intrinsics.m123810e(this.action, tripsUIBookingSummaryActionCardFragment.action) && Intrinsics.m123810e(this.accessibility, tripsUIBookingSummaryActionCardFragment.accessibility);
    }

    public int hashCode() {
        return (((((this.primary.hashCode() * 31) + this.graphic.hashCode()) * 31) + this.action.hashCode()) * 31) + this.accessibility.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUIBookingSummaryActionCardFragment(primary=" + this.primary + ", graphic=" + this.graphic + ", action=" + this.action + ", accessibility=" + this.accessibility + ")";
    }
}
