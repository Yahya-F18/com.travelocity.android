package as;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.vd2;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientSideAnalyticsFragment;
import p714wr.EGDSSpannableTextFragment;

/* compiled from: FlightsToolbarActionItemFragment.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001c\u001e!BK\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001d\u0010(R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001f\u0010+R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b\u001a\u0010.¨\u0006/"}, m122960d2 = {"Las/o5;", "Lma/m0;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "clickAnalytics", "Las/o5$a;", "analytics", "", "isEnabled", "Lmd0/vd2;", "navigationType", "Las/o5$c;", "title", "Las/o5$b;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Ljava/lang/String;Las/o5$a;ZLmd0/vd2;Las/o5$c;Las/o5$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "Las/o5$a;", "b", "()Las/o5$a;", "g", "Z", "()Z", "h", "Lmd0/vd2;", "()Lmd0/vd2;", "i", "Las/o5$c;", "()Las/o5$c;", "j", "Las/o5$b;", "()Las/o5$b;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: as.o5, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsToolbarActionItemFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String clickAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Analytics analytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean isEnabled;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final vd2 navigationType;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Title title;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Icon icon;

    /* compiled from: FlightsToolbarActionItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/o5$a;", "", "", "__typename", "Llq/m;", "clientSideAnalyticsFragment", "<init>", "(Ljava/lang/String;Llq/m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/m;", "()Llq/m;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.o5$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalyticsFragment clientSideAnalyticsFragment;

        public Analytics(@NotNull String __typename, @NotNull ClientSideAnalyticsFragment clientSideAnalyticsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalyticsFragment, "clientSideAnalyticsFragment");
            this.__typename = __typename;
            this.clientSideAnalyticsFragment = clientSideAnalyticsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalyticsFragment getClientSideAnalyticsFragment() {
            return this.clientSideAnalyticsFragment;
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
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.clientSideAnalyticsFragment, analytics.clientSideAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", clientSideAnalyticsFragment=" + this.clientSideAnalyticsFragment + ")";
        }
    }

    /* compiled from: FlightsToolbarActionItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/o5$b;", "", "", "__typename", "Las/d1;", "flightsIconFragment", "<init>", "(Ljava/lang/String;Las/d1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/d1;", "()Las/d1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.o5$b, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsIconFragment flightsIconFragment;

        public Icon(@NotNull String __typename, @NotNull FlightsIconFragment flightsIconFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsIconFragment, "flightsIconFragment");
            this.__typename = __typename;
            this.flightsIconFragment = flightsIconFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsIconFragment getFlightsIconFragment() {
            return this.flightsIconFragment;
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
            return Intrinsics.m123810e(this.__typename, icon.__typename) && Intrinsics.m123810e(this.flightsIconFragment, icon.flightsIconFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsIconFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(__typename=" + this.__typename + ", flightsIconFragment=" + this.flightsIconFragment + ")";
        }
    }

    /* compiled from: FlightsToolbarActionItemFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/o5$c;", "", "", "__typename", "Lwr/k0;", "eGDSSpannableTextFragment", "<init>", "(Ljava/lang/String;Lwr/k0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/k0;", "()Lwr/k0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.o5$c, reason: from toString */
    public static final /* data */ class Title {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSSpannableTextFragment eGDSSpannableTextFragment;

        public Title(@NotNull String __typename, @NotNull EGDSSpannableTextFragment eGDSSpannableTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSSpannableTextFragment, "eGDSSpannableTextFragment");
            this.__typename = __typename;
            this.eGDSSpannableTextFragment = eGDSSpannableTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSSpannableTextFragment getEGDSSpannableTextFragment() {
            return this.eGDSSpannableTextFragment;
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
            if (!(other instanceof Title)) {
                return false;
            }
            Title title = (Title) other;
            return Intrinsics.m123810e(this.__typename, title.__typename) && Intrinsics.m123810e(this.eGDSSpannableTextFragment, title.eGDSSpannableTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSSpannableTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Title(__typename=" + this.__typename + ", eGDSSpannableTextFragment=" + this.eGDSSpannableTextFragment + ")";
        }
    }

    public FlightsToolbarActionItemFragment(String str, String str2, Analytics analytics, boolean z14, vd2 vd2Var, Title title, Icon icon) {
        this.accessibility = str;
        this.clickAnalytics = str2;
        this.analytics = analytics;
        this.isEnabled = z14;
        this.navigationType = vd2Var;
        this.title = title;
        this.icon = icon;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: c, reason: from getter */
    public final String getClickAnalytics() {
        return this.clickAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: e, reason: from getter */
    public final vd2 getNavigationType() {
        return this.navigationType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsToolbarActionItemFragment)) {
            return false;
        }
        FlightsToolbarActionItemFragment flightsToolbarActionItemFragment = (FlightsToolbarActionItemFragment) other;
        return Intrinsics.m123810e(this.accessibility, flightsToolbarActionItemFragment.accessibility) && Intrinsics.m123810e(this.clickAnalytics, flightsToolbarActionItemFragment.clickAnalytics) && Intrinsics.m123810e(this.analytics, flightsToolbarActionItemFragment.analytics) && this.isEnabled == flightsToolbarActionItemFragment.isEnabled && this.navigationType == flightsToolbarActionItemFragment.navigationType && Intrinsics.m123810e(this.title, flightsToolbarActionItemFragment.title) && Intrinsics.m123810e(this.icon, flightsToolbarActionItemFragment.icon);
    }

    /* renamed from: f, reason: from getter */
    public final Title getTitle() {
        return this.title;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.clickAnalytics;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Analytics analytics = this.analytics;
        int iHashCode3 = (((iHashCode2 + (analytics == null ? 0 : analytics.hashCode())) * 31) + Boolean.hashCode(this.isEnabled)) * 31;
        vd2 vd2Var = this.navigationType;
        int iHashCode4 = (iHashCode3 + (vd2Var == null ? 0 : vd2Var.hashCode())) * 31;
        Title title = this.title;
        int iHashCode5 = (iHashCode4 + (title == null ? 0 : title.hashCode())) * 31;
        Icon icon = this.icon;
        return iHashCode5 + (icon != null ? icon.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsToolbarActionItemFragment(accessibility=" + this.accessibility + ", clickAnalytics=" + this.clickAnalytics + ", analytics=" + this.analytics + ", isEnabled=" + this.isEnabled + ", navigationType=" + this.navigationType + ", title=" + this.title + ", icon=" + this.icon + ")";
    }
}
