package as;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.c93;
import md0.pa1;
import md0.qz0;
import mp.FlightsClickStreamAnalyticsFragment;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsDialogFragment;

/* compiled from: FlightsSeatCellFragment.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b*\b\u0087\b\u0018\u00002\u00020\u0001:\t(/)6-4+&1B\u0093\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001b\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b&\u00103R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b6\u00108\u001a\u0004\b)\u00109R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b:\u0010'\u001a\u0004\b-\u0010\u001fR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b?\u0010'\u001a\u0004\b4\u0010\u001fR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b;\u0010BR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b=\u0010C\u001a\u0004\b1\u0010DR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\b:\u0010GR\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\b?\u0010JR\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bK\u0010'\u001a\u0004\b@\u0010\u001f¨\u0006L"}, m122960d2 = {"Las/g3;", "Lma/m0;", "", "accessibilityMessage", "Las/g3$a;", "action", "", "Las/g3$c;", "clickAnalytics", "Las/g3$e;", "exitRowDialog", "Las/g3$i;", "selectedSeatAccessibility", "Las/g3$f;", IconElement.JSON_PROPERTY_ICON, "id", "", "isEmpty", "name", "Lmd0/pa1;", "theme", "Las/g3$h;", "info", "", "span", "Lmd0/c93;", "variant", "__typename", "<init>", "(Ljava/lang/String;Las/g3$a;Ljava/util/List;Las/g3$e;Las/g3$i;Las/g3$f;Ljava/lang/String;ZLjava/lang/String;Lmd0/pa1;Las/g3$h;Ljava/lang/Integer;Lmd0/c93;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Las/g3$a;", "b", "()Las/g3$a;", PhoneLaunchActivity.TAG, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "g", "Las/g3$e;", "()Las/g3$e;", "h", "Las/g3$i;", "i", "()Las/g3$i;", "Las/g3$f;", "()Las/g3$f;", "j", "k", "Z", "n", "()Z", "l", "m", "Lmd0/pa1;", "()Lmd0/pa1;", "Las/g3$h;", "()Las/g3$h;", "o", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "p", "Lmd0/c93;", "()Lmd0/c93;", "q", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: as.g3, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsSeatCellFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibilityMessage;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Action action;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<ClickAnalytic> clickAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final ExitRowDialog exitRowDialog;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final SelectedSeatAccessibility selectedSeatAccessibility;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Icon1 icon;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String id;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final boolean isEmpty;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final String name;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final pa1 theme;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final Info info;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final Integer span;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @NotNull
    public final c93 variant;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* compiled from: FlightsSeatCellFragment.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R&\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001a\u0010\u001cR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\"\u0010*\u001a\u0004\b\u001f\u0010\u0013R\u0017\u0010\u000f\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b+\u0010*\u001a\u0004\b+\u0010\u0013¨\u0006,"}, m122960d2 = {"Las/g3$a;", "", "", "Las/g3$b;", "analyticsList", "Las/g3$d;", "egcsOnClickAnalytics", "Lmd0/qz0;", "type", "", "enable", "Las/g3$g;", IconElement.JSON_PROPERTY_ICON, "", "displayAction", "__typename", "<init>", "(Ljava/util/List;Ljava/util/List;Lmd0/qz0;Ljava/lang/Boolean;Las/g3$g;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "getAnalyticsList$annotations", "()V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/qz0;", PhoneLaunchActivity.TAG, "()Lmd0/qz0;", "d", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "e", "Las/g3$g;", "()Las/g3$g;", "Ljava/lang/String;", "g", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.g3$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<AnalyticsList> analyticsList;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<EgcsOnClickAnalytic> egcsOnClickAnalytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final qz0 type;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Boolean enable;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Icon icon;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String displayAction;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public Action(@NotNull List<AnalyticsList> analyticsList, @NotNull List<EgcsOnClickAnalytic> egcsOnClickAnalytics, @NotNull qz0 type, Boolean bool, Icon icon, @NotNull String displayAction, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(analyticsList, "analyticsList");
            Intrinsics.checkNotNullParameter(egcsOnClickAnalytics, "egcsOnClickAnalytics");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(displayAction, "displayAction");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.analyticsList = analyticsList;
            this.egcsOnClickAnalytics = egcsOnClickAnalytics;
            this.type = type;
            this.enable = bool;
            this.icon = icon;
            this.displayAction = displayAction;
            this.__typename = __typename;
        }

        @NotNull
        /* renamed from: a */
        public final List<AnalyticsList> m24455a() {
            return this.analyticsList;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getDisplayAction() {
            return this.displayAction;
        }

        @NotNull
        /* renamed from: c */
        public final List<EgcsOnClickAnalytic> m24457c() {
            return this.egcsOnClickAnalytics;
        }

        /* renamed from: d, reason: from getter */
        public final Boolean getEnable() {
            return this.enable;
        }

        /* renamed from: e, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.analyticsList, action.analyticsList) && Intrinsics.m123810e(this.egcsOnClickAnalytics, action.egcsOnClickAnalytics) && this.type == action.type && Intrinsics.m123810e(this.enable, action.enable) && Intrinsics.m123810e(this.icon, action.icon) && Intrinsics.m123810e(this.displayAction, action.displayAction) && Intrinsics.m123810e(this.__typename, action.__typename);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final qz0 getType() {
            return this.type;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = ((((this.analyticsList.hashCode() * 31) + this.egcsOnClickAnalytics.hashCode()) * 31) + this.type.hashCode()) * 31;
            Boolean bool = this.enable;
            int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
            Icon icon = this.icon;
            return ((((iHashCode2 + (icon != null ? icon.hashCode() : 0)) * 31) + this.displayAction.hashCode()) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(analyticsList=" + this.analyticsList + ", egcsOnClickAnalytics=" + this.egcsOnClickAnalytics + ", type=" + this.type + ", enable=" + this.enable + ", icon=" + this.icon + ", displayAction=" + this.displayAction + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: FlightsSeatCellFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/g3$b;", "", "", "__typename", "Las/o0;", "flightsAnalyticsFragment", "<init>", "(Ljava/lang/String;Las/o0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/o0;", "()Las/o0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.g3$b, reason: from toString */
    public static final /* data */ class AnalyticsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAnalyticsFragment flightsAnalyticsFragment;

        public AnalyticsList(@NotNull String __typename, @NotNull FlightsAnalyticsFragment flightsAnalyticsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAnalyticsFragment, "flightsAnalyticsFragment");
            this.__typename = __typename;
            this.flightsAnalyticsFragment = flightsAnalyticsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAnalyticsFragment getFlightsAnalyticsFragment() {
            return this.flightsAnalyticsFragment;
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
            if (!(other instanceof AnalyticsList)) {
                return false;
            }
            AnalyticsList analyticsList = (AnalyticsList) other;
            return Intrinsics.m123810e(this.__typename, analyticsList.__typename) && Intrinsics.m123810e(this.flightsAnalyticsFragment, analyticsList.flightsAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "AnalyticsList(__typename=" + this.__typename + ", flightsAnalyticsFragment=" + this.flightsAnalyticsFragment + ")";
        }
    }

    /* compiled from: FlightsSeatCellFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/g3$c;", "", "", "__typename", "Las/o0;", "flightsAnalyticsFragment", "<init>", "(Ljava/lang/String;Las/o0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/o0;", "()Las/o0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.g3$c, reason: from toString */
    public static final /* data */ class ClickAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAnalyticsFragment flightsAnalyticsFragment;

        public ClickAnalytic(@NotNull String __typename, @NotNull FlightsAnalyticsFragment flightsAnalyticsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAnalyticsFragment, "flightsAnalyticsFragment");
            this.__typename = __typename;
            this.flightsAnalyticsFragment = flightsAnalyticsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAnalyticsFragment getFlightsAnalyticsFragment() {
            return this.flightsAnalyticsFragment;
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
            if (!(other instanceof ClickAnalytic)) {
                return false;
            }
            ClickAnalytic clickAnalytic = (ClickAnalytic) other;
            return Intrinsics.m123810e(this.__typename, clickAnalytic.__typename) && Intrinsics.m123810e(this.flightsAnalyticsFragment, clickAnalytic.flightsAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClickAnalytic(__typename=" + this.__typename + ", flightsAnalyticsFragment=" + this.flightsAnalyticsFragment + ")";
        }
    }

    /* compiled from: FlightsSeatCellFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/g3$d;", "", "", "__typename", "Lmp/s4;", "flightsClickStreamAnalyticsFragment", "<init>", "(Ljava/lang/String;Lmp/s4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/s4;", "()Lmp/s4;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.g3$d, reason: from toString */
    public static final /* data */ class EgcsOnClickAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsClickStreamAnalyticsFragment flightsClickStreamAnalyticsFragment;

        public EgcsOnClickAnalytic(@NotNull String __typename, @NotNull FlightsClickStreamAnalyticsFragment flightsClickStreamAnalyticsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsClickStreamAnalyticsFragment, "flightsClickStreamAnalyticsFragment");
            this.__typename = __typename;
            this.flightsClickStreamAnalyticsFragment = flightsClickStreamAnalyticsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsClickStreamAnalyticsFragment getFlightsClickStreamAnalyticsFragment() {
            return this.flightsClickStreamAnalyticsFragment;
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
            if (!(other instanceof EgcsOnClickAnalytic)) {
                return false;
            }
            EgcsOnClickAnalytic egcsOnClickAnalytic = (EgcsOnClickAnalytic) other;
            return Intrinsics.m123810e(this.__typename, egcsOnClickAnalytic.__typename) && Intrinsics.m123810e(this.flightsClickStreamAnalyticsFragment, egcsOnClickAnalytic.flightsClickStreamAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsClickStreamAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "EgcsOnClickAnalytic(__typename=" + this.__typename + ", flightsClickStreamAnalyticsFragment=" + this.flightsClickStreamAnalyticsFragment + ")";
        }
    }

    /* compiled from: FlightsSeatCellFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/g3$e;", "", "", "__typename", "Llq/a5;", "flightsDialogFragment", "<init>", "(Ljava/lang/String;Llq/a5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/a5;", "()Llq/a5;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.g3$e, reason: from toString */
    public static final /* data */ class ExitRowDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsDialogFragment flightsDialogFragment;

        public ExitRowDialog(@NotNull String __typename, @NotNull FlightsDialogFragment flightsDialogFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsDialogFragment, "flightsDialogFragment");
            this.__typename = __typename;
            this.flightsDialogFragment = flightsDialogFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsDialogFragment getFlightsDialogFragment() {
            return this.flightsDialogFragment;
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
            if (!(other instanceof ExitRowDialog)) {
                return false;
            }
            ExitRowDialog exitRowDialog = (ExitRowDialog) other;
            return Intrinsics.m123810e(this.__typename, exitRowDialog.__typename) && Intrinsics.m123810e(this.flightsDialogFragment, exitRowDialog.flightsDialogFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsDialogFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExitRowDialog(__typename=" + this.__typename + ", flightsDialogFragment=" + this.flightsDialogFragment + ")";
        }
    }

    /* compiled from: FlightsSeatCellFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/g3$f;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.g3$f, reason: from toString */
    public static final /* data */ class Icon1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Icon1(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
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
            if (!(other instanceof Icon1)) {
                return false;
            }
            Icon1 icon1 = (Icon1) other;
            return Intrinsics.m123810e(this.__typename, icon1.__typename) && Intrinsics.m123810e(this.icon, icon1.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon1(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: FlightsSeatCellFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/g3$g;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.g3$g, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Icon(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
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
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.__typename, icon.__typename) && Intrinsics.m123810e(this.icon, icon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: FlightsSeatCellFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/g3$h;", "", "", "__typename", "Las/k4;", "flightsSeatInfoFragment", "<init>", "(Ljava/lang/String;Las/k4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/k4;", "()Las/k4;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.g3$h, reason: from toString */
    public static final /* data */ class Info {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSeatInfoFragment flightsSeatInfoFragment;

        public Info(@NotNull String __typename, @NotNull FlightsSeatInfoFragment flightsSeatInfoFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsSeatInfoFragment, "flightsSeatInfoFragment");
            this.__typename = __typename;
            this.flightsSeatInfoFragment = flightsSeatInfoFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsSeatInfoFragment getFlightsSeatInfoFragment() {
            return this.flightsSeatInfoFragment;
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
            if (!(other instanceof Info)) {
                return false;
            }
            Info info = (Info) other;
            return Intrinsics.m123810e(this.__typename, info.__typename) && Intrinsics.m123810e(this.flightsSeatInfoFragment, info.flightsSeatInfoFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsSeatInfoFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Info(__typename=" + this.__typename + ", flightsSeatInfoFragment=" + this.flightsSeatInfoFragment + ")";
        }
    }

    /* compiled from: FlightsSeatCellFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/g3$i;", "", "", "__typename", "Las/f;", "eGDSLocalizedTextFragment", "<init>", "(Ljava/lang/String;Las/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/f;", "()Las/f;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.g3$i, reason: from toString */
    public static final /* data */ class SelectedSeatAccessibility {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSLocalizedTextFragment eGDSLocalizedTextFragment;

        public SelectedSeatAccessibility(@NotNull String __typename, @NotNull EGDSLocalizedTextFragment eGDSLocalizedTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSLocalizedTextFragment, "eGDSLocalizedTextFragment");
            this.__typename = __typename;
            this.eGDSLocalizedTextFragment = eGDSLocalizedTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSLocalizedTextFragment getEGDSLocalizedTextFragment() {
            return this.eGDSLocalizedTextFragment;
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
            if (!(other instanceof SelectedSeatAccessibility)) {
                return false;
            }
            SelectedSeatAccessibility selectedSeatAccessibility = (SelectedSeatAccessibility) other;
            return Intrinsics.m123810e(this.__typename, selectedSeatAccessibility.__typename) && Intrinsics.m123810e(this.eGDSLocalizedTextFragment, selectedSeatAccessibility.eGDSLocalizedTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSLocalizedTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectedSeatAccessibility(__typename=" + this.__typename + ", eGDSLocalizedTextFragment=" + this.eGDSLocalizedTextFragment + ")";
        }
    }

    public FlightsSeatCellFragment(String str, Action action, List<ClickAnalytic> list, ExitRowDialog exitRowDialog, SelectedSeatAccessibility selectedSeatAccessibility, Icon1 icon1, String str2, boolean z14, String str3, pa1 pa1Var, Info info, Integer num, @NotNull c93 variant, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.accessibilityMessage = str;
        this.action = action;
        this.clickAnalytics = list;
        this.exitRowDialog = exitRowDialog;
        this.selectedSeatAccessibility = selectedSeatAccessibility;
        this.icon = icon1;
        this.id = str2;
        this.isEmpty = z14;
        this.name = str3;
        this.theme = pa1Var;
        this.info = info;
        this.span = num;
        this.variant = variant;
        this.__typename = __typename;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibilityMessage() {
        return this.accessibilityMessage;
    }

    /* renamed from: b, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    /* renamed from: c */
    public final List<ClickAnalytic> m24443c() {
        return this.clickAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final ExitRowDialog getExitRowDialog() {
        return this.exitRowDialog;
    }

    /* renamed from: e, reason: from getter */
    public final Icon1 getIcon() {
        return this.icon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsSeatCellFragment)) {
            return false;
        }
        FlightsSeatCellFragment flightsSeatCellFragment = (FlightsSeatCellFragment) other;
        return Intrinsics.m123810e(this.accessibilityMessage, flightsSeatCellFragment.accessibilityMessage) && Intrinsics.m123810e(this.action, flightsSeatCellFragment.action) && Intrinsics.m123810e(this.clickAnalytics, flightsSeatCellFragment.clickAnalytics) && Intrinsics.m123810e(this.exitRowDialog, flightsSeatCellFragment.exitRowDialog) && Intrinsics.m123810e(this.selectedSeatAccessibility, flightsSeatCellFragment.selectedSeatAccessibility) && Intrinsics.m123810e(this.icon, flightsSeatCellFragment.icon) && Intrinsics.m123810e(this.id, flightsSeatCellFragment.id) && this.isEmpty == flightsSeatCellFragment.isEmpty && Intrinsics.m123810e(this.name, flightsSeatCellFragment.name) && this.theme == flightsSeatCellFragment.theme && Intrinsics.m123810e(this.info, flightsSeatCellFragment.info) && Intrinsics.m123810e(this.span, flightsSeatCellFragment.span) && this.variant == flightsSeatCellFragment.variant && Intrinsics.m123810e(this.__typename, flightsSeatCellFragment.__typename);
    }

    /* renamed from: f, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: g, reason: from getter */
    public final Info getInfo() {
        return this.info;
    }

    /* renamed from: h, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        String str = this.accessibilityMessage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Action action = this.action;
        int iHashCode2 = (iHashCode + (action == null ? 0 : action.hashCode())) * 31;
        List<ClickAnalytic> list = this.clickAnalytics;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        ExitRowDialog exitRowDialog = this.exitRowDialog;
        int iHashCode4 = (iHashCode3 + (exitRowDialog == null ? 0 : exitRowDialog.hashCode())) * 31;
        SelectedSeatAccessibility selectedSeatAccessibility = this.selectedSeatAccessibility;
        int iHashCode5 = (iHashCode4 + (selectedSeatAccessibility == null ? 0 : selectedSeatAccessibility.hashCode())) * 31;
        Icon1 icon1 = this.icon;
        int iHashCode6 = (iHashCode5 + (icon1 == null ? 0 : icon1.hashCode())) * 31;
        String str2 = this.id;
        int iHashCode7 = (((iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.isEmpty)) * 31;
        String str3 = this.name;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        pa1 pa1Var = this.theme;
        int iHashCode9 = (iHashCode8 + (pa1Var == null ? 0 : pa1Var.hashCode())) * 31;
        Info info = this.info;
        int iHashCode10 = (iHashCode9 + (info == null ? 0 : info.hashCode())) * 31;
        Integer num = this.span;
        return ((((iHashCode10 + (num != null ? num.hashCode() : 0)) * 31) + this.variant.hashCode()) * 31) + this.__typename.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final SelectedSeatAccessibility getSelectedSeatAccessibility() {
        return this.selectedSeatAccessibility;
    }

    /* renamed from: j, reason: from getter */
    public final Integer getSpan() {
        return this.span;
    }

    /* renamed from: k, reason: from getter */
    public final pa1 getTheme() {
        return this.theme;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final c93 getVariant() {
        return this.variant;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    /* renamed from: n, reason: from getter */
    public final boolean getIsEmpty() {
        return this.isEmpty;
    }

    @NotNull
    public String toString() {
        return "FlightsSeatCellFragment(accessibilityMessage=" + this.accessibilityMessage + ", action=" + this.action + ", clickAnalytics=" + this.clickAnalytics + ", exitRowDialog=" + this.exitRowDialog + ", selectedSeatAccessibility=" + this.selectedSeatAccessibility + ", icon=" + this.icon + ", id=" + this.id + ", isEmpty=" + this.isEmpty + ", name=" + this.name + ", theme=" + this.theme + ", info=" + this.info + ", span=" + this.span + ", variant=" + this.variant + ", __typename=" + this.__typename + ")";
    }
}
