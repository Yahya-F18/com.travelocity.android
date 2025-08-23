package mp;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.cl0;
import md0.s11;
import md0.u41;
import org.jetbrains.annotations.NotNull;
import re.IconFragment;

/* compiled from: FlightsBagExperienceActionButtonFragment.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001f\b\u0087\b\u0018\u00002\u00020\u0001:\u0003!,&B_\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0017R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b#\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b#\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b,\u0010-R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b\u001f\u00100R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b\"\u00103R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b$\u00106R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b.\u00109¨\u0006:"}, m122960d2 = {"Lmp/x0;", "Lma/m0;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "primary", "", "disabled", "Lmd0/cl0;", "style", "Lmp/x0$a;", "clientAction", "", "Lmp/x0$b;", "egcsOnClickAnalytics", "Lmp/x0$c;", IconElement.JSON_PROPERTY_ICON, "Lmd0/u41;", "iconPosition", "Lmd0/s11;", OTUXParamsKeys.OT_UX_WIDTH, "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLmd0/cl0;Lmp/x0$a;Ljava/util/List;Lmp/x0$c;Lmd0/u41;Lmd0/s11;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "g", PhoneLaunchActivity.TAG, "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "Lmd0/cl0;", "h", "()Lmd0/cl0;", "Lmp/x0$a;", "b", "()Lmp/x0$a;", "i", "Ljava/util/List;", "()Ljava/util/List;", "j", "Lmp/x0$c;", "()Lmp/x0$c;", "k", "Lmd0/u41;", "()Lmd0/u41;", "l", "Lmd0/s11;", "()Lmd0/s11;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mp.x0, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsBagExperienceActionButtonFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String primary;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean disabled;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final cl0 style;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientAction clientAction;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EgcsOnClickAnalytic> egcsOnClickAnalytics;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Icon icon;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final u41 iconPosition;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final s11 width;

    /* compiled from: FlightsBagExperienceActionButtonFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/x0$a;", "", "", "__typename", "Lmp/a;", "bagsClientActionFragment", "<init>", "(Ljava/lang/String;Lmp/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/a;", "()Lmp/a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.x0$a, reason: from toString */
    public static final /* data */ class ClientAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BagsClientActionFragment bagsClientActionFragment;

        public ClientAction(@NotNull String __typename, @NotNull BagsClientActionFragment bagsClientActionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bagsClientActionFragment, "bagsClientActionFragment");
            this.__typename = __typename;
            this.bagsClientActionFragment = bagsClientActionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BagsClientActionFragment getBagsClientActionFragment() {
            return this.bagsClientActionFragment;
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
            if (!(other instanceof ClientAction)) {
                return false;
            }
            ClientAction clientAction = (ClientAction) other;
            return Intrinsics.m123810e(this.__typename, clientAction.__typename) && Intrinsics.m123810e(this.bagsClientActionFragment, clientAction.bagsClientActionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bagsClientActionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClientAction(__typename=" + this.__typename + ", bagsClientActionFragment=" + this.bagsClientActionFragment + ")";
        }
    }

    /* compiled from: FlightsBagExperienceActionButtonFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/x0$b;", "", "", "__typename", "Lmp/s4;", "flightsClickStreamAnalyticsFragment", "<init>", "(Ljava/lang/String;Lmp/s4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/s4;", "()Lmp/s4;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.x0$b, reason: from toString */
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

    /* compiled from: FlightsBagExperienceActionButtonFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/x0$c;", "", "", "__typename", "Lre/kx;", "iconFragment", "<init>", "(Ljava/lang/String;Lre/kx;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/kx;", "()Lre/kx;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.x0$c, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IconFragment iconFragment;

        public Icon(@NotNull String __typename, @NotNull IconFragment iconFragment) {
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
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.__typename, icon.__typename) && Intrinsics.m123810e(this.iconFragment, icon.iconFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.iconFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(__typename=" + this.__typename + ", iconFragment=" + this.iconFragment + ")";
        }
    }

    public FlightsBagExperienceActionButtonFragment(String str, String str2, boolean z14, @NotNull cl0 style, @NotNull ClientAction clientAction, @NotNull List<EgcsOnClickAnalytic> egcsOnClickAnalytics, Icon icon, u41 u41Var, s11 s11Var) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(clientAction, "clientAction");
        Intrinsics.checkNotNullParameter(egcsOnClickAnalytics, "egcsOnClickAnalytics");
        this.accessibility = str;
        this.primary = str2;
        this.disabled = z14;
        this.style = style;
        this.clientAction = clientAction;
        this.egcsOnClickAnalytics = egcsOnClickAnalytics;
        this.icon = icon;
        this.iconPosition = u41Var;
        this.width = s11Var;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ClientAction getClientAction() {
        return this.clientAction;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getDisabled() {
        return this.disabled;
    }

    @NotNull
    /* renamed from: d */
    public final List<EgcsOnClickAnalytic> m166230d() {
        return this.egcsOnClickAnalytics;
    }

    /* renamed from: e, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsBagExperienceActionButtonFragment)) {
            return false;
        }
        FlightsBagExperienceActionButtonFragment flightsBagExperienceActionButtonFragment = (FlightsBagExperienceActionButtonFragment) other;
        return Intrinsics.m123810e(this.accessibility, flightsBagExperienceActionButtonFragment.accessibility) && Intrinsics.m123810e(this.primary, flightsBagExperienceActionButtonFragment.primary) && this.disabled == flightsBagExperienceActionButtonFragment.disabled && this.style == flightsBagExperienceActionButtonFragment.style && Intrinsics.m123810e(this.clientAction, flightsBagExperienceActionButtonFragment.clientAction) && Intrinsics.m123810e(this.egcsOnClickAnalytics, flightsBagExperienceActionButtonFragment.egcsOnClickAnalytics) && Intrinsics.m123810e(this.icon, flightsBagExperienceActionButtonFragment.icon) && this.iconPosition == flightsBagExperienceActionButtonFragment.iconPosition && this.width == flightsBagExperienceActionButtonFragment.width;
    }

    /* renamed from: f, reason: from getter */
    public final u41 getIconPosition() {
        return this.iconPosition;
    }

    /* renamed from: g, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final cl0 getStyle() {
        return this.style;
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.primary;
        int iHashCode2 = (((((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.disabled)) * 31) + this.style.hashCode()) * 31) + this.clientAction.hashCode()) * 31) + this.egcsOnClickAnalytics.hashCode()) * 31;
        Icon icon = this.icon;
        int iHashCode3 = (iHashCode2 + (icon == null ? 0 : icon.hashCode())) * 31;
        u41 u41Var = this.iconPosition;
        int iHashCode4 = (iHashCode3 + (u41Var == null ? 0 : u41Var.hashCode())) * 31;
        s11 s11Var = this.width;
        return iHashCode4 + (s11Var != null ? s11Var.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final s11 getWidth() {
        return this.width;
    }

    @NotNull
    public String toString() {
        return "FlightsBagExperienceActionButtonFragment(accessibility=" + this.accessibility + ", primary=" + this.primary + ", disabled=" + this.disabled + ", style=" + this.style + ", clientAction=" + this.clientAction + ", egcsOnClickAnalytics=" + this.egcsOnClickAnalytics + ", icon=" + this.icon + ", iconPosition=" + this.iconPosition + ", width=" + this.width + ")";
    }
}
