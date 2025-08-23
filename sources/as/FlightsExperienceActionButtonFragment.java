package as;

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
import mp.FlightsClickStreamAnalyticsFragment;
import org.jetbrains.annotations.NotNull;
import p185dq.FlightClickActionFragment;
import p185dq.FlightResourceLinkActionFragment;
import p185dq.FlightsStepperActionFragment;
import p415lq.ClientSideAnalyticsFragment;
import p415lq.FlightsSelectionActionFragment;
import p714wr.FlightsClientActionFragment;

/* compiled from: FlightsExperienceActionButtonFragment.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001:\u0004#&!*Bi\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b!\u0010.R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b(\u00101R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b,\u00104R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b$\u00107R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b8\u0010\"\u001a\u0004\b/\u0010\u0019R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b2\u0010;R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b5\u0010>¨\u0006?"}, m122960d2 = {"Las/x0;", "Lma/m0;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Las/x0$a;", "analytics", "Las/x0$b;", "clientAction", "", "disabled", "Las/x0$d;", IconElement.JSON_PROPERTY_ICON, "Lmd0/u41;", "iconPosition", "", "Las/x0$c;", "egcsOnClickAnalytics", "primary", "Lmd0/cl0;", "style", "Lmd0/s11;", OTUXParamsKeys.OT_UX_WIDTH, "<init>", "(Ljava/lang/String;Las/x0$a;Las/x0$b;ZLas/x0$d;Lmd0/u41;Ljava/util/List;Ljava/lang/String;Lmd0/cl0;Lmd0/s11;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Las/x0$a;", "b", "()Las/x0$a;", PhoneLaunchActivity.TAG, "Las/x0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Las/x0$b;", "g", "Z", "()Z", "h", "Las/x0$d;", "()Las/x0$d;", "i", "Lmd0/u41;", "()Lmd0/u41;", "j", "Ljava/util/List;", "()Ljava/util/List;", "k", "l", "Lmd0/cl0;", "()Lmd0/cl0;", "m", "Lmd0/s11;", "()Lmd0/s11;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: as.x0, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsExperienceActionButtonFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Analytics analytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientAction clientAction;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean disabled;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Icon icon;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final u41 iconPosition;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EgcsOnClickAnalytic> egcsOnClickAnalytics;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final String primary;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final cl0 style;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final s11 width;

    /* compiled from: FlightsExperienceActionButtonFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/x0$a;", "", "", "__typename", "Llq/m;", "clientSideAnalyticsFragment", "<init>", "(Ljava/lang/String;Llq/m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/m;", "()Llq/m;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.x0$a, reason: from toString */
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

    /* compiled from: FlightsExperienceActionButtonFragment.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b#\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b\u001e\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u001d\u0010-\u001a\u0004\b\u001b\u0010.¨\u0006/"}, m122960d2 = {"Las/x0$b;", "", "", "__typename", "Lwr/j5;", "flightsClientActionFragment", "Llq/lf;", "flightsSelectionActionFragment", "Ldq/a1;", "flightsStepperActionFragment", "Ldq/b0;", "flightResourceLinkActionFragment", "Las/t5;", "flightsTriggerDialogOrSheetAction", "Ldq/e;", "flightClickActionFragment", "<init>", "(Ljava/lang/String;Lwr/j5;Llq/lf;Ldq/a1;Ldq/b0;Las/t5;Ldq/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "b", "Lwr/j5;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwr/j5;", "Llq/lf;", "d", "()Llq/lf;", "Ldq/a1;", "e", "()Ldq/a1;", "Ldq/b0;", "()Ldq/b0;", PhoneLaunchActivity.TAG, "Las/t5;", "()Las/t5;", "Ldq/e;", "()Ldq/e;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.x0$b, reason: from toString */
    public static final /* data */ class ClientAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsClientActionFragment flightsClientActionFragment;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final FlightsSelectionActionFragment flightsSelectionActionFragment;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final FlightsStepperActionFragment flightsStepperActionFragment;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final FlightResourceLinkActionFragment flightResourceLinkActionFragment;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final FlightsTriggerDialogOrSheetAction flightsTriggerDialogOrSheetAction;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final FlightClickActionFragment flightClickActionFragment;

        public ClientAction(@NotNull String __typename, @NotNull FlightsClientActionFragment flightsClientActionFragment, FlightsSelectionActionFragment flightsSelectionActionFragment, FlightsStepperActionFragment c22899a1, FlightResourceLinkActionFragment c22901b0, FlightsTriggerDialogOrSheetAction c5312t5, FlightClickActionFragment c22909e) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsClientActionFragment, "flightsClientActionFragment");
            this.__typename = __typename;
            this.flightsClientActionFragment = flightsClientActionFragment;
            this.flightsSelectionActionFragment = flightsSelectionActionFragment;
            this.flightsStepperActionFragment = c22899a1;
            this.flightResourceLinkActionFragment = c22901b0;
            this.flightsTriggerDialogOrSheetAction = c5312t5;
            this.flightClickActionFragment = c22909e;
        }

        /* renamed from: a, reason: from getter */
        public final FlightClickActionFragment getFlightClickActionFragment() {
            return this.flightClickActionFragment;
        }

        /* renamed from: b, reason: from getter */
        public final FlightResourceLinkActionFragment getFlightResourceLinkActionFragment() {
            return this.flightResourceLinkActionFragment;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final FlightsClientActionFragment getFlightsClientActionFragment() {
            return this.flightsClientActionFragment;
        }

        /* renamed from: d, reason: from getter */
        public final FlightsSelectionActionFragment getFlightsSelectionActionFragment() {
            return this.flightsSelectionActionFragment;
        }

        /* renamed from: e, reason: from getter */
        public final FlightsStepperActionFragment getFlightsStepperActionFragment() {
            return this.flightsStepperActionFragment;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClientAction)) {
                return false;
            }
            ClientAction clientAction = (ClientAction) other;
            return Intrinsics.m123810e(this.__typename, clientAction.__typename) && Intrinsics.m123810e(this.flightsClientActionFragment, clientAction.flightsClientActionFragment) && Intrinsics.m123810e(this.flightsSelectionActionFragment, clientAction.flightsSelectionActionFragment) && Intrinsics.m123810e(this.flightsStepperActionFragment, clientAction.flightsStepperActionFragment) && Intrinsics.m123810e(this.flightResourceLinkActionFragment, clientAction.flightResourceLinkActionFragment) && Intrinsics.m123810e(this.flightsTriggerDialogOrSheetAction, clientAction.flightsTriggerDialogOrSheetAction) && Intrinsics.m123810e(this.flightClickActionFragment, clientAction.flightClickActionFragment);
        }

        /* renamed from: f, reason: from getter */
        public final FlightsTriggerDialogOrSheetAction getFlightsTriggerDialogOrSheetAction() {
            return this.flightsTriggerDialogOrSheetAction;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = ((this.__typename.hashCode() * 31) + this.flightsClientActionFragment.hashCode()) * 31;
            FlightsSelectionActionFragment flightsSelectionActionFragment = this.flightsSelectionActionFragment;
            int iHashCode2 = (iHashCode + (flightsSelectionActionFragment == null ? 0 : flightsSelectionActionFragment.hashCode())) * 31;
            FlightsStepperActionFragment c22899a1 = this.flightsStepperActionFragment;
            int iHashCode3 = (iHashCode2 + (c22899a1 == null ? 0 : c22899a1.hashCode())) * 31;
            FlightResourceLinkActionFragment c22901b0 = this.flightResourceLinkActionFragment;
            int iHashCode4 = (iHashCode3 + (c22901b0 == null ? 0 : c22901b0.hashCode())) * 31;
            FlightsTriggerDialogOrSheetAction c5312t5 = this.flightsTriggerDialogOrSheetAction;
            int iHashCode5 = (iHashCode4 + (c5312t5 == null ? 0 : c5312t5.hashCode())) * 31;
            FlightClickActionFragment c22909e = this.flightClickActionFragment;
            return iHashCode5 + (c22909e != null ? c22909e.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ClientAction(__typename=" + this.__typename + ", flightsClientActionFragment=" + this.flightsClientActionFragment + ", flightsSelectionActionFragment=" + this.flightsSelectionActionFragment + ", flightsStepperActionFragment=" + this.flightsStepperActionFragment + ", flightResourceLinkActionFragment=" + this.flightResourceLinkActionFragment + ", flightsTriggerDialogOrSheetAction=" + this.flightsTriggerDialogOrSheetAction + ", flightClickActionFragment=" + this.flightClickActionFragment + ")";
        }
    }

    /* compiled from: FlightsExperienceActionButtonFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/x0$c;", "", "", "__typename", "Lmp/s4;", "flightsClickStreamAnalyticsFragment", "<init>", "(Ljava/lang/String;Lmp/s4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmp/s4;", "()Lmp/s4;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.x0$c, reason: from toString */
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

    /* compiled from: FlightsExperienceActionButtonFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/x0$d;", "", "", "__typename", "Las/d1;", "flightsIconFragment", "<init>", "(Ljava/lang/String;Las/d1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/d1;", "()Las/d1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.x0$d, reason: from toString */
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

    public FlightsExperienceActionButtonFragment(String str, Analytics analytics, @NotNull ClientAction clientAction, boolean z14, Icon icon, u41 u41Var, @NotNull List<EgcsOnClickAnalytic> egcsOnClickAnalytics, String str2, @NotNull cl0 style, s11 s11Var) {
        Intrinsics.checkNotNullParameter(clientAction, "clientAction");
        Intrinsics.checkNotNullParameter(egcsOnClickAnalytics, "egcsOnClickAnalytics");
        Intrinsics.checkNotNullParameter(style, "style");
        this.accessibility = str;
        this.analytics = analytics;
        this.clientAction = clientAction;
        this.disabled = z14;
        this.icon = icon;
        this.iconPosition = u41Var;
        this.egcsOnClickAnalytics = egcsOnClickAnalytics;
        this.primary = str2;
        this.style = style;
        this.width = s11Var;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ClientAction getClientAction() {
        return this.clientAction;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getDisabled() {
        return this.disabled;
    }

    @NotNull
    /* renamed from: e */
    public final List<EgcsOnClickAnalytic> m24906e() {
        return this.egcsOnClickAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsExperienceActionButtonFragment)) {
            return false;
        }
        FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment = (FlightsExperienceActionButtonFragment) other;
        return Intrinsics.m123810e(this.accessibility, flightsExperienceActionButtonFragment.accessibility) && Intrinsics.m123810e(this.analytics, flightsExperienceActionButtonFragment.analytics) && Intrinsics.m123810e(this.clientAction, flightsExperienceActionButtonFragment.clientAction) && this.disabled == flightsExperienceActionButtonFragment.disabled && Intrinsics.m123810e(this.icon, flightsExperienceActionButtonFragment.icon) && this.iconPosition == flightsExperienceActionButtonFragment.iconPosition && Intrinsics.m123810e(this.egcsOnClickAnalytics, flightsExperienceActionButtonFragment.egcsOnClickAnalytics) && Intrinsics.m123810e(this.primary, flightsExperienceActionButtonFragment.primary) && this.style == flightsExperienceActionButtonFragment.style && this.width == flightsExperienceActionButtonFragment.width;
    }

    /* renamed from: f, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: g, reason: from getter */
    public final u41 getIconPosition() {
        return this.iconPosition;
    }

    /* renamed from: h, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Analytics analytics = this.analytics;
        int iHashCode2 = (((((iHashCode + (analytics == null ? 0 : analytics.hashCode())) * 31) + this.clientAction.hashCode()) * 31) + Boolean.hashCode(this.disabled)) * 31;
        Icon icon = this.icon;
        int iHashCode3 = (iHashCode2 + (icon == null ? 0 : icon.hashCode())) * 31;
        u41 u41Var = this.iconPosition;
        int iHashCode4 = (((iHashCode3 + (u41Var == null ? 0 : u41Var.hashCode())) * 31) + this.egcsOnClickAnalytics.hashCode()) * 31;
        String str2 = this.primary;
        int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.style.hashCode()) * 31;
        s11 s11Var = this.width;
        return iHashCode5 + (s11Var != null ? s11Var.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final cl0 getStyle() {
        return this.style;
    }

    /* renamed from: j, reason: from getter */
    public final s11 getWidth() {
        return this.width;
    }

    @NotNull
    public String toString() {
        return "FlightsExperienceActionButtonFragment(accessibility=" + this.accessibility + ", analytics=" + this.analytics + ", clientAction=" + this.clientAction + ", disabled=" + this.disabled + ", icon=" + this.icon + ", iconPosition=" + this.iconPosition + ", egcsOnClickAnalytics=" + this.egcsOnClickAnalytics + ", primary=" + this.primary + ", style=" + this.style + ", width=" + this.width + ")";
    }
}
