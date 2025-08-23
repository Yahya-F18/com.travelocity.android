package p358jt;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lt.BookingDetailFragment;
import lt.UnSupportedBookingFragment;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p389kt.C41741k0;
import p389kt.C41756p0;
import p454nt.C56014i;
import qa.InterfaceC62145g;
import re.UiTertiaryButtonFragment;

/* compiled from: HelpCenterBookingViewQuery.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0006'*+),$B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\nJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001c\u0010\nJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010\n¨\u0006-"}, m122960d2 = {"Ljt/i;", "Lma/y0;", "Ljt/i$b;", "Lmd0/u40;", "context", "", "tripId", "<init>", "(Lmd0/u40;Ljava/lang/String;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "d", PhoneLaunchActivity.TAG, "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jt.i, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class HelpCenterBookingViewQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f146112d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* compiled from: HelpCenterBookingViewQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ljt/i$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.i$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m113889a() {
            return "query HelpCenterBookingView($context: ContextInput!, $tripId: String!) { helpCenterPersonalization(context: $context, tripId: $tripId) { helpCenterBookingView { header timePeriod goToTrips { __typename ...uiTertiaryButtonFragment } tripBookings { __typename ...bookingDetailFragment ...unSupportedBookingFragment } } } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment egdsButtonFragment on EGDSButton { accessibility disabled primary icon { __typename ...iconFragment } }  fragment uiTertiaryButtonFragment on UITertiaryButton { __typename egdsElementId ... on EGDSButton { __typename ...egdsButtonFragment } }  fragment BookingActionFragment on HelpCenterIntentButtons { skillName payload name { primary } vaText }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment bookingDetailFragment on BookingDetail { bookingActions { __typename ...BookingActionFragment } bookingBadges { __typename ...egdsStandardBadge } helpCenterIntentButton { __typename ...BookingActionFragment } icon { __typename ...iconFragment } image { __typename ...image } isDisable itineraryNumber itineraryNumberText orderItemUuid product timePeriod title viewMoreOptionsText bookingActions { __typename ...BookingActionFragment } }  fragment uiSecondaryButtonFragment on UISecondaryButton { __typename egdsElementId ... on EGDSButton { __typename ...egdsButtonFragment } }  fragment unSupportedBookingFragment on UnSupportedBooking { description goToTrips { __typename ...uiSecondaryButtonFragment } heading }";
        }

        public Companion() {
        }
    }

    /* compiled from: HelpCenterBookingViewQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ljt/i$b;", "Lma/y0$a;", "Ljt/i$e;", "helpCenterPersonalization", "<init>", "(Ljt/i$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljt/i$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljt/i$e;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.i$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final HelpCenterPersonalization helpCenterPersonalization;

        public Data(@NotNull HelpCenterPersonalization helpCenterPersonalization) {
            Intrinsics.checkNotNullParameter(helpCenterPersonalization, "helpCenterPersonalization");
            this.helpCenterPersonalization = helpCenterPersonalization;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final HelpCenterPersonalization getHelpCenterPersonalization() {
            return this.helpCenterPersonalization;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.helpCenterPersonalization, ((Data) other).helpCenterPersonalization);
        }

        public int hashCode() {
            return this.helpCenterPersonalization.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(helpCenterPersonalization=" + this.helpCenterPersonalization + ")";
        }
    }

    /* compiled from: HelpCenterBookingViewQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljt/i$c;", "", "", "__typename", "Lre/ef0;", "uiTertiaryButtonFragment", "<init>", "(Ljava/lang/String;Lre/ef0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/ef0;", "()Lre/ef0;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.i$c, reason: from toString */
    public static final /* data */ class GoToTrips {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiTertiaryButtonFragment uiTertiaryButtonFragment;

        public GoToTrips(@NotNull String __typename, @NotNull UiTertiaryButtonFragment uiTertiaryButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uiTertiaryButtonFragment, "uiTertiaryButtonFragment");
            this.__typename = __typename;
            this.uiTertiaryButtonFragment = uiTertiaryButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiTertiaryButtonFragment getUiTertiaryButtonFragment() {
            return this.uiTertiaryButtonFragment;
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
            if (!(other instanceof GoToTrips)) {
                return false;
            }
            GoToTrips goToTrips = (GoToTrips) other;
            return Intrinsics.m123810e(this.__typename, goToTrips.__typename) && Intrinsics.m123810e(this.uiTertiaryButtonFragment, goToTrips.uiTertiaryButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uiTertiaryButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "GoToTrips(__typename=" + this.__typename + ", uiTertiaryButtonFragment=" + this.uiTertiaryButtonFragment + ")";
        }
    }

    /* compiled from: HelpCenterBookingViewQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Ljt/i$d;", "", "", "header", "timePeriod", "Ljt/i$c;", "goToTrips", "", "Ljt/i$f;", "tripBookings", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljt/i$c;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljt/i$c;", "()Ljt/i$c;", "d", "Ljava/util/List;", "()Ljava/util/List;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.i$d, reason: from toString */
    public static final /* data */ class HelpCenterBookingView {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String header;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String timePeriod;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final GoToTrips goToTrips;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final List<TripBooking> tripBookings;

        public HelpCenterBookingView(String str, String str2, GoToTrips goToTrips, List<TripBooking> list) {
            this.header = str;
            this.timePeriod = str2;
            this.goToTrips = goToTrips;
            this.tripBookings = list;
        }

        /* renamed from: a, reason: from getter */
        public final GoToTrips getGoToTrips() {
            return this.goToTrips;
        }

        /* renamed from: b, reason: from getter */
        public final String getHeader() {
            return this.header;
        }

        /* renamed from: c, reason: from getter */
        public final String getTimePeriod() {
            return this.timePeriod;
        }

        /* renamed from: d */
        public final List<TripBooking> m113896d() {
            return this.tripBookings;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HelpCenterBookingView)) {
                return false;
            }
            HelpCenterBookingView helpCenterBookingView = (HelpCenterBookingView) other;
            return Intrinsics.m123810e(this.header, helpCenterBookingView.header) && Intrinsics.m123810e(this.timePeriod, helpCenterBookingView.timePeriod) && Intrinsics.m123810e(this.goToTrips, helpCenterBookingView.goToTrips) && Intrinsics.m123810e(this.tripBookings, helpCenterBookingView.tripBookings);
        }

        public int hashCode() {
            String str = this.header;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.timePeriod;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            GoToTrips goToTrips = this.goToTrips;
            int iHashCode3 = (iHashCode2 + (goToTrips == null ? 0 : goToTrips.hashCode())) * 31;
            List<TripBooking> list = this.tripBookings;
            return iHashCode3 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HelpCenterBookingView(header=" + this.header + ", timePeriod=" + this.timePeriod + ", goToTrips=" + this.goToTrips + ", tripBookings=" + this.tripBookings + ")";
        }
    }

    /* compiled from: HelpCenterBookingViewQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ljt/i$e;", "", "Ljt/i$d;", "helpCenterBookingView", "<init>", "(Ljt/i$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljt/i$d;", "()Ljt/i$d;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.i$e, reason: from toString */
    public static final /* data */ class HelpCenterPersonalization {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final HelpCenterBookingView helpCenterBookingView;

        public HelpCenterPersonalization(HelpCenterBookingView helpCenterBookingView) {
            this.helpCenterBookingView = helpCenterBookingView;
        }

        /* renamed from: a, reason: from getter */
        public final HelpCenterBookingView getHelpCenterBookingView() {
            return this.helpCenterBookingView;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HelpCenterPersonalization) && Intrinsics.m123810e(this.helpCenterBookingView, ((HelpCenterPersonalization) other).helpCenterBookingView);
        }

        public int hashCode() {
            HelpCenterBookingView helpCenterBookingView = this.helpCenterBookingView;
            if (helpCenterBookingView == null) {
                return 0;
            }
            return helpCenterBookingView.hashCode();
        }

        @NotNull
        public String toString() {
            return "HelpCenterPersonalization(helpCenterBookingView=" + this.helpCenterBookingView + ")";
        }
    }

    /* compiled from: HelpCenterBookingViewQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ljt/i$f;", "", "", "__typename", "Llt/o0;", "bookingDetailFragment", "Llt/j3;", "unSupportedBookingFragment", "<init>", "(Ljava/lang/String;Llt/o0;Llt/j3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Llt/o0;", "()Llt/o0;", "Llt/j3;", "()Llt/j3;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jt.i$f, reason: from toString */
    public static final /* data */ class TripBooking {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final BookingDetailFragment bookingDetailFragment;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final UnSupportedBookingFragment unSupportedBookingFragment;

        public TripBooking(@NotNull String __typename, BookingDetailFragment bookingDetailFragment, UnSupportedBookingFragment unSupportedBookingFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.bookingDetailFragment = bookingDetailFragment;
            this.unSupportedBookingFragment = unSupportedBookingFragment;
        }

        /* renamed from: a, reason: from getter */
        public final BookingDetailFragment getBookingDetailFragment() {
            return this.bookingDetailFragment;
        }

        /* renamed from: b, reason: from getter */
        public final UnSupportedBookingFragment getUnSupportedBookingFragment() {
            return this.unSupportedBookingFragment;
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
            if (!(other instanceof TripBooking)) {
                return false;
            }
            TripBooking tripBooking = (TripBooking) other;
            return Intrinsics.m123810e(this.__typename, tripBooking.__typename) && Intrinsics.m123810e(this.bookingDetailFragment, tripBooking.bookingDetailFragment) && Intrinsics.m123810e(this.unSupportedBookingFragment, tripBooking.unSupportedBookingFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            BookingDetailFragment bookingDetailFragment = this.bookingDetailFragment;
            int iHashCode2 = (iHashCode + (bookingDetailFragment == null ? 0 : bookingDetailFragment.hashCode())) * 31;
            UnSupportedBookingFragment unSupportedBookingFragment = this.unSupportedBookingFragment;
            return iHashCode2 + (unSupportedBookingFragment != null ? unSupportedBookingFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TripBooking(__typename=" + this.__typename + ", bookingDetailFragment=" + this.bookingDetailFragment + ", unSupportedBookingFragment=" + this.unSupportedBookingFragment + ")";
        }
    }

    public HelpCenterBookingViewQuery(@NotNull ContextInput context, @NotNull String tripId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        this.context = context;
        this.tripId = tripId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C41741k0.f165827a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m113889a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HelpCenterBookingViewQuery)) {
            return false;
        }
        HelpCenterBookingViewQuery helpCenterBookingViewQuery = (HelpCenterBookingViewQuery) other;
        return Intrinsics.m123810e(this.context, helpCenterBookingViewQuery.context) && Intrinsics.m123810e(this.tripId, helpCenterBookingViewQuery.tripId);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.tripId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "aac7e826e8781835722b0e3546bf511995bdd3d9a98e418a3e7ea9b8d50cbd2d";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "HelpCenterBookingView";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C56014i.f222375a.m174804a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C41756p0.f165868a.m131542a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "HelpCenterBookingViewQuery(context=" + this.context + ", tripId=" + this.tripId + ")";
    }
}
