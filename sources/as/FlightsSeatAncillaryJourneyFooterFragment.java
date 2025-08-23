package as;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.EGDSTextFragment;
import p415lq.FlightsActionButtonFragment;

/* compiled from: FlightsSeatAncillaryJourneyFooterFragment.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001:\u0006\u0019\u001d\u001b!\u0017\u001fB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u0017\u0010\u000e¨\u0006%"}, m122960d2 = {"Las/b2;", "Lma/m0;", "Las/b2$b;", "buttonAction", "", "Las/b2$a;", "analyticsList", "Las/b2$e;", "selectedSeatsSummary", "", "__typename", "<init>", "(Las/b2$b;Ljava/util/List;Las/b2$e;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Las/b2$b;", "b", "()Las/b2$b;", "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Las/b2$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Las/b2$e;", "g", "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: as.b2, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsSeatAncillaryJourneyFooterFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final ButtonAction buttonAction;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<AnalyticsList> analyticsList;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final SelectedSeatsSummary selectedSeatsSummary;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* compiled from: FlightsSeatAncillaryJourneyFooterFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/b2$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.b2$a, reason: from toString */
    public static final /* data */ class AnalyticsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public AnalyticsList(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            return Intrinsics.m123810e(this.__typename, analyticsList.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, analyticsList.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "AnalyticsList(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: FlightsSeatAncillaryJourneyFooterFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/b2$b;", "", "", "__typename", "Llq/q1;", "flightsActionButtonFragment", "<init>", "(Ljava/lang/String;Llq/q1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/q1;", "()Llq/q1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.b2$b, reason: from toString */
    public static final /* data */ class ButtonAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsActionButtonFragment flightsActionButtonFragment;

        public ButtonAction(@NotNull String __typename, @NotNull FlightsActionButtonFragment flightsActionButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsActionButtonFragment, "flightsActionButtonFragment");
            this.__typename = __typename;
            this.flightsActionButtonFragment = flightsActionButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsActionButtonFragment getFlightsActionButtonFragment() {
            return this.flightsActionButtonFragment;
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
            if (!(other instanceof ButtonAction)) {
                return false;
            }
            ButtonAction buttonAction = (ButtonAction) other;
            return Intrinsics.m123810e(this.__typename, buttonAction.__typename) && Intrinsics.m123810e(this.flightsActionButtonFragment, buttonAction.flightsActionButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsActionButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ButtonAction(__typename=" + this.__typename + ", flightsActionButtonFragment=" + this.flightsActionButtonFragment + ")";
        }
    }

    /* compiled from: FlightsSeatAncillaryJourneyFooterFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/b2$c;", "", "", "__typename", "Llq/x0;", "eGDSTextFragment", "<init>", "(Ljava/lang/String;Llq/x0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/x0;", "()Llq/x0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.b2$c, reason: from toString */
    public static final /* data */ class Label {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSTextFragment eGDSTextFragment;

        public Label(@NotNull String __typename, @NotNull EGDSTextFragment eGDSTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSTextFragment, "eGDSTextFragment");
            this.__typename = __typename;
            this.eGDSTextFragment = eGDSTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSTextFragment getEGDSTextFragment() {
            return this.eGDSTextFragment;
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
            if (!(other instanceof Label)) {
                return false;
            }
            Label label = (Label) other;
            return Intrinsics.m123810e(this.__typename, label.__typename) && Intrinsics.m123810e(this.eGDSTextFragment, label.eGDSTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Label(__typename=" + this.__typename + ", eGDSTextFragment=" + this.eGDSTextFragment + ")";
        }
    }

    /* compiled from: FlightsSeatAncillaryJourneyFooterFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/b2$d;", "", "", "__typename", "Llq/x0;", "eGDSTextFragment", "<init>", "(Ljava/lang/String;Llq/x0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/x0;", "()Llq/x0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.b2$d, reason: from toString */
    public static final /* data */ class Message {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSTextFragment eGDSTextFragment;

        public Message(@NotNull String __typename, @NotNull EGDSTextFragment eGDSTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSTextFragment, "eGDSTextFragment");
            this.__typename = __typename;
            this.eGDSTextFragment = eGDSTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSTextFragment getEGDSTextFragment() {
            return this.eGDSTextFragment;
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
            if (!(other instanceof Message)) {
                return false;
            }
            Message message = (Message) other;
            return Intrinsics.m123810e(this.__typename, message.__typename) && Intrinsics.m123810e(this.eGDSTextFragment, message.eGDSTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Message(__typename=" + this.__typename + ", eGDSTextFragment=" + this.eGDSTextFragment + ")";
        }
    }

    /* compiled from: FlightsSeatAncillaryJourneyFooterFragment.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b!\u0010\u000e¨\u0006\""}, m122960d2 = {"Las/b2$e;", "", "", "accessibilityMessage", "Las/b2$c;", PillElement.JSON_PROPERTY_LABEL, "Las/b2$d;", GrowthMobileProviderImpl.MESSAGE, "Las/b2$f;", "totalPrice", "__typename", "<init>", "(Ljava/lang/String;Las/b2$c;Las/b2$d;Las/b2$f;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/b2$c;", "()Las/b2$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Las/b2$d;", "()Las/b2$d;", "d", "Las/b2$f;", "()Las/b2$f;", "e", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.b2$e, reason: from toString */
    public static final /* data */ class SelectedSeatsSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String accessibilityMessage;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Label label;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Message message;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final TotalPrice totalPrice;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public SelectedSeatsSummary(@NotNull String accessibilityMessage, @NotNull Label label, @NotNull Message message, @NotNull TotalPrice totalPrice, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(accessibilityMessage, "accessibilityMessage");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.accessibilityMessage = accessibilityMessage;
            this.label = label;
            this.message = message;
            this.totalPrice = totalPrice;
            this.__typename = __typename;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getAccessibilityMessage() {
            return this.accessibilityMessage;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Label getLabel() {
            return this.label;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Message getMessage() {
            return this.message;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final TotalPrice getTotalPrice() {
            return this.totalPrice;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SelectedSeatsSummary)) {
                return false;
            }
            SelectedSeatsSummary selectedSeatsSummary = (SelectedSeatsSummary) other;
            return Intrinsics.m123810e(this.accessibilityMessage, selectedSeatsSummary.accessibilityMessage) && Intrinsics.m123810e(this.label, selectedSeatsSummary.label) && Intrinsics.m123810e(this.message, selectedSeatsSummary.message) && Intrinsics.m123810e(this.totalPrice, selectedSeatsSummary.totalPrice) && Intrinsics.m123810e(this.__typename, selectedSeatsSummary.__typename);
        }

        public int hashCode() {
            return (((((((this.accessibilityMessage.hashCode() * 31) + this.label.hashCode()) * 31) + this.message.hashCode()) * 31) + this.totalPrice.hashCode()) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectedSeatsSummary(accessibilityMessage=" + this.accessibilityMessage + ", label=" + this.label + ", message=" + this.message + ", totalPrice=" + this.totalPrice + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: FlightsSeatAncillaryJourneyFooterFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Las/b2$f;", "", "", "__typename", "Las/m;", "eGDSPriceLockupFragment", "<init>", "(Ljava/lang/String;Las/m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/m;", "()Las/m;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: as.b2$f, reason: from toString */
    public static final /* data */ class TotalPrice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSPriceLockupFragment eGDSPriceLockupFragment;

        public TotalPrice(@NotNull String __typename, @NotNull EGDSPriceLockupFragment eGDSPriceLockupFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSPriceLockupFragment, "eGDSPriceLockupFragment");
            this.__typename = __typename;
            this.eGDSPriceLockupFragment = eGDSPriceLockupFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSPriceLockupFragment getEGDSPriceLockupFragment() {
            return this.eGDSPriceLockupFragment;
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
            if (!(other instanceof TotalPrice)) {
                return false;
            }
            TotalPrice totalPrice = (TotalPrice) other;
            return Intrinsics.m123810e(this.__typename, totalPrice.__typename) && Intrinsics.m123810e(this.eGDSPriceLockupFragment, totalPrice.eGDSPriceLockupFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSPriceLockupFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "TotalPrice(__typename=" + this.__typename + ", eGDSPriceLockupFragment=" + this.eGDSPriceLockupFragment + ")";
        }
    }

    public FlightsSeatAncillaryJourneyFooterFragment(@NotNull ButtonAction buttonAction, List<AnalyticsList> list, @NotNull SelectedSeatsSummary selectedSeatsSummary, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(buttonAction, "buttonAction");
        Intrinsics.checkNotNullParameter(selectedSeatsSummary, "selectedSeatsSummary");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.buttonAction = buttonAction;
        this.analyticsList = list;
        this.selectedSeatsSummary = selectedSeatsSummary;
        this.__typename = __typename;
    }

    /* renamed from: a */
    public final List<AnalyticsList> m24296a() {
        return this.analyticsList;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ButtonAction getButtonAction() {
        return this.buttonAction;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final SelectedSeatsSummary getSelectedSeatsSummary() {
        return this.selectedSeatsSummary;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsSeatAncillaryJourneyFooterFragment)) {
            return false;
        }
        FlightsSeatAncillaryJourneyFooterFragment flightsSeatAncillaryJourneyFooterFragment = (FlightsSeatAncillaryJourneyFooterFragment) other;
        return Intrinsics.m123810e(this.buttonAction, flightsSeatAncillaryJourneyFooterFragment.buttonAction) && Intrinsics.m123810e(this.analyticsList, flightsSeatAncillaryJourneyFooterFragment.analyticsList) && Intrinsics.m123810e(this.selectedSeatsSummary, flightsSeatAncillaryJourneyFooterFragment.selectedSeatsSummary) && Intrinsics.m123810e(this.__typename, flightsSeatAncillaryJourneyFooterFragment.__typename);
    }

    public int hashCode() {
        int iHashCode = this.buttonAction.hashCode() * 31;
        List<AnalyticsList> list = this.analyticsList;
        return ((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.selectedSeatsSummary.hashCode()) * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsSeatAncillaryJourneyFooterFragment(buttonAction=" + this.buttonAction + ", analyticsList=" + this.analyticsList + ", selectedSeatsSummary=" + this.selectedSeatsSummary + ", __typename=" + this.__typename + ")";
    }
}
