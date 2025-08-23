package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingClientActionFragment.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001:\f&%'+1$\".69;)Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0019R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b&\u0010\u0019R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b\"\u0010-R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b%\u00100R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b'\u00103R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b$\u00104\u001a\u0004\b.\u00105R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b1\u00108R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b+\u0010?¨\u0006@"}, m122960d2 = {"Lre/g3;", "Lma/m0;", "", "__typename", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "Lre/g3$a;", "analyticsList", "Lre/g3$e;", "onBookingServicingCancellationAction", "Lre/g3$f;", "onBookingServicingChangeRedirectAction", "Lre/g3$g;", "onBookingServicingCloseAction", "Lre/g3$i;", "onBookingServicingRefetch", "Lre/g3$j;", "onBookingServicingResourceLinkAction", "Lre/g3$d;", "onBookingServicingAppNavigation", "Lre/g3$h;", "onBookingServicingDeeplinkAction", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lre/g3$e;Lre/g3$f;Lre/g3$g;Lre/g3$i;Lre/g3$j;Lre/g3$d;Lre/g3$h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "j", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "Ljava/util/List;", "b", "()Ljava/util/List;", "g", "Lre/g3$e;", "()Lre/g3$e;", "h", "Lre/g3$f;", "()Lre/g3$f;", "i", "Lre/g3$g;", "()Lre/g3$g;", "Lre/g3$i;", "()Lre/g3$i;", "k", "Lre/g3$j;", "()Lre/g3$j;", "l", "Lre/g3$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/g3$d;", "m", "Lre/g3$h;", "()Lre/g3$h;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.g3, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BookingServicingClientActionFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AnalyticsList> analyticsList;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final OnBookingServicingCancellationAction onBookingServicingCancellationAction;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final OnBookingServicingChangeRedirectAction onBookingServicingChangeRedirectAction;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final OnBookingServicingCloseAction onBookingServicingCloseAction;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final OnBookingServicingRefetch onBookingServicingRefetch;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final OnBookingServicingResourceLinkAction onBookingServicingResourceLinkAction;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final OnBookingServicingAppNavigation onBookingServicingAppNavigation;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final OnBookingServicingDeeplinkAction onBookingServicingDeeplinkAction;

    /* compiled from: BookingServicingClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/g3$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.g3$a, reason: from toString */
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

    /* compiled from: BookingServicingClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lre/g3$b;", "", "", "value", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.g3$b, reason: from toString */
    public static final /* data */ class Deeplink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public Deeplink(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Deeplink) && Intrinsics.m123810e(this.value, ((Deeplink) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "Deeplink(value=" + this.value + ")";
        }
    }

    /* compiled from: BookingServicingClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b!\u0010'R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b#\u0010(\u001a\u0004\b\u001b\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u001d\u0010-\u001a\u0004\b%\u0010.¨\u0006/"}, m122960d2 = {"Lre/g3$c;", "", "", "__typename", "Lre/i1;", "bookingServicingCancelView", "Lre/x9;", "bookingServicingPreviousView", "Lre/z2;", "bookingServicingChangeView", "Lre/k0;", "bookingServicingAcceptView", "Lre/qc;", "bookingServicingSearchView", "Lre/d8;", "bookingServicingHeadsUpView", "<init>", "(Ljava/lang/String;Lre/i1;Lre/x9;Lre/z2;Lre/k0;Lre/qc;Lre/d8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "b", "Lre/i1;", "()Lre/i1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lre/x9;", "e", "()Lre/x9;", "d", "Lre/z2;", "()Lre/z2;", "Lre/k0;", "()Lre/k0;", PhoneLaunchActivity.TAG, "Lre/qc;", "()Lre/qc;", "Lre/d8;", "()Lre/d8;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.g3$c, reason: from toString */
    public static final /* data */ class Destination {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final BookingServicingCancelView bookingServicingCancelView;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final BookingServicingPreviousView bookingServicingPreviousView;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final BookingServicingChangeView bookingServicingChangeView;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final BookingServicingAcceptView bookingServicingAcceptView;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final BookingServicingSearchView bookingServicingSearchView;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final BookingServicingHeadsUpView bookingServicingHeadsUpView;

        public Destination(@NotNull String __typename, BookingServicingCancelView c64453i1, BookingServicingPreviousView bookingServicingPreviousView, BookingServicingChangeView c65246z2, BookingServicingAcceptView c64535k0, BookingServicingSearchView c64861qc, BookingServicingHeadsUpView c64225d8) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.bookingServicingCancelView = c64453i1;
            this.bookingServicingPreviousView = bookingServicingPreviousView;
            this.bookingServicingChangeView = c65246z2;
            this.bookingServicingAcceptView = c64535k0;
            this.bookingServicingSearchView = c64861qc;
            this.bookingServicingHeadsUpView = c64225d8;
        }

        /* renamed from: a, reason: from getter */
        public final BookingServicingAcceptView getBookingServicingAcceptView() {
            return this.bookingServicingAcceptView;
        }

        /* renamed from: b, reason: from getter */
        public final BookingServicingCancelView getBookingServicingCancelView() {
            return this.bookingServicingCancelView;
        }

        /* renamed from: c, reason: from getter */
        public final BookingServicingChangeView getBookingServicingChangeView() {
            return this.bookingServicingChangeView;
        }

        /* renamed from: d, reason: from getter */
        public final BookingServicingHeadsUpView getBookingServicingHeadsUpView() {
            return this.bookingServicingHeadsUpView;
        }

        /* renamed from: e, reason: from getter */
        public final BookingServicingPreviousView getBookingServicingPreviousView() {
            return this.bookingServicingPreviousView;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Destination)) {
                return false;
            }
            Destination destination = (Destination) other;
            return Intrinsics.m123810e(this.__typename, destination.__typename) && Intrinsics.m123810e(this.bookingServicingCancelView, destination.bookingServicingCancelView) && Intrinsics.m123810e(this.bookingServicingPreviousView, destination.bookingServicingPreviousView) && Intrinsics.m123810e(this.bookingServicingChangeView, destination.bookingServicingChangeView) && Intrinsics.m123810e(this.bookingServicingAcceptView, destination.bookingServicingAcceptView) && Intrinsics.m123810e(this.bookingServicingSearchView, destination.bookingServicingSearchView) && Intrinsics.m123810e(this.bookingServicingHeadsUpView, destination.bookingServicingHeadsUpView);
        }

        /* renamed from: f, reason: from getter */
        public final BookingServicingSearchView getBookingServicingSearchView() {
            return this.bookingServicingSearchView;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            BookingServicingCancelView c64453i1 = this.bookingServicingCancelView;
            int iHashCode2 = (iHashCode + (c64453i1 == null ? 0 : c64453i1.hashCode())) * 31;
            BookingServicingPreviousView bookingServicingPreviousView = this.bookingServicingPreviousView;
            int iHashCode3 = (iHashCode2 + (bookingServicingPreviousView == null ? 0 : bookingServicingPreviousView.hashCode())) * 31;
            BookingServicingChangeView c65246z2 = this.bookingServicingChangeView;
            int iHashCode4 = (iHashCode3 + (c65246z2 == null ? 0 : c65246z2.hashCode())) * 31;
            BookingServicingAcceptView c64535k0 = this.bookingServicingAcceptView;
            int iHashCode5 = (iHashCode4 + (c64535k0 == null ? 0 : c64535k0.hashCode())) * 31;
            BookingServicingSearchView c64861qc = this.bookingServicingSearchView;
            int iHashCode6 = (iHashCode5 + (c64861qc == null ? 0 : c64861qc.hashCode())) * 31;
            BookingServicingHeadsUpView c64225d8 = this.bookingServicingHeadsUpView;
            return iHashCode6 + (c64225d8 != null ? c64225d8.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Destination(__typename=" + this.__typename + ", bookingServicingCancelView=" + this.bookingServicingCancelView + ", bookingServicingPreviousView=" + this.bookingServicingPreviousView + ", bookingServicingChangeView=" + this.bookingServicingChangeView + ", bookingServicingAcceptView=" + this.bookingServicingAcceptView + ", bookingServicingSearchView=" + this.bookingServicingSearchView + ", bookingServicingHeadsUpView=" + this.bookingServicingHeadsUpView + ")";
        }
    }

    /* compiled from: BookingServicingClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lre/g3$d;", "", "", "__typename", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lre/g3$c;", "destination", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lre/g3$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lre/g3$c;", "()Lre/g3$c;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.g3$d, reason: from toString */
    public static final /* data */ class OnBookingServicingAppNavigation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Destination destination;

        public OnBookingServicingAppNavigation(@NotNull String __typename, String str, @NotNull Destination destination) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(destination, "destination");
            this.__typename = __typename;
            this.accessibility = str;
            this.destination = destination;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Destination getDestination() {
            return this.destination;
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
            if (!(other instanceof OnBookingServicingAppNavigation)) {
                return false;
            }
            OnBookingServicingAppNavigation onBookingServicingAppNavigation = (OnBookingServicingAppNavigation) other;
            return Intrinsics.m123810e(this.__typename, onBookingServicingAppNavigation.__typename) && Intrinsics.m123810e(this.accessibility, onBookingServicingAppNavigation.accessibility) && Intrinsics.m123810e(this.destination, onBookingServicingAppNavigation.destination);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            String str = this.accessibility;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.destination.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnBookingServicingAppNavigation(__typename=" + this.__typename + ", accessibility=" + this.accessibility + ", destination=" + this.destination + ")";
        }
    }

    /* compiled from: BookingServicingClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lre/g3$e;", "", "", "__typename", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.g3$e, reason: from toString */
    public static final /* data */ class OnBookingServicingCancellationAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public OnBookingServicingCancellationAction(@NotNull String __typename) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnBookingServicingCancellationAction) && Intrinsics.m123810e(this.__typename, ((OnBookingServicingCancellationAction) other).__typename);
        }

        public int hashCode() {
            return this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnBookingServicingCancellationAction(__typename=" + this.__typename + ")";
        }
    }

    /* compiled from: BookingServicingClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lre/g3$f;", "", "Lre/g3$k;", "redirectURI", "<init>", "(Lre/g3$k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lre/g3$k;", "()Lre/g3$k;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.g3$f, reason: from toString */
    public static final /* data */ class OnBookingServicingChangeRedirectAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final RedirectURI redirectURI;

        public OnBookingServicingChangeRedirectAction(@NotNull RedirectURI redirectURI) {
            Intrinsics.checkNotNullParameter(redirectURI, "redirectURI");
            this.redirectURI = redirectURI;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final RedirectURI getRedirectURI() {
            return this.redirectURI;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnBookingServicingChangeRedirectAction) && Intrinsics.m123810e(this.redirectURI, ((OnBookingServicingChangeRedirectAction) other).redirectURI);
        }

        public int hashCode() {
            return this.redirectURI.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnBookingServicingChangeRedirectAction(redirectURI=" + this.redirectURI + ")";
        }
    }

    /* compiled from: BookingServicingClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lre/g3$g;", "", "", "__typename", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.g3$g, reason: from toString */
    public static final /* data */ class OnBookingServicingCloseAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public OnBookingServicingCloseAction(@NotNull String __typename) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnBookingServicingCloseAction) && Intrinsics.m123810e(this.__typename, ((OnBookingServicingCloseAction) other).__typename);
        }

        public int hashCode() {
            return this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnBookingServicingCloseAction(__typename=" + this.__typename + ")";
        }
    }

    /* compiled from: BookingServicingClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lre/g3$h;", "", "", "__typename", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lre/g3$b;", "deeplink", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lre/g3$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lre/g3$b;", "()Lre/g3$b;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.g3$h, reason: from toString */
    public static final /* data */ class OnBookingServicingDeeplinkAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Deeplink deeplink;

        public OnBookingServicingDeeplinkAction(@NotNull String __typename, String str, @NotNull Deeplink deeplink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            this.__typename = __typename;
            this.accessibility = str;
            this.deeplink = deeplink;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Deeplink getDeeplink() {
            return this.deeplink;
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
            if (!(other instanceof OnBookingServicingDeeplinkAction)) {
                return false;
            }
            OnBookingServicingDeeplinkAction onBookingServicingDeeplinkAction = (OnBookingServicingDeeplinkAction) other;
            return Intrinsics.m123810e(this.__typename, onBookingServicingDeeplinkAction.__typename) && Intrinsics.m123810e(this.accessibility, onBookingServicingDeeplinkAction.accessibility) && Intrinsics.m123810e(this.deeplink, onBookingServicingDeeplinkAction.deeplink);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            String str = this.accessibility;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.deeplink.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnBookingServicingDeeplinkAction(__typename=" + this.__typename + ", accessibility=" + this.accessibility + ", deeplink=" + this.deeplink + ")";
        }
    }

    /* compiled from: BookingServicingClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lre/g3$i;", "", "", "__typename", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.g3$i, reason: from toString */
    public static final /* data */ class OnBookingServicingRefetch {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public OnBookingServicingRefetch(@NotNull String __typename) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnBookingServicingRefetch) && Intrinsics.m123810e(this.__typename, ((OnBookingServicingRefetch) other).__typename);
        }

        public int hashCode() {
            return this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnBookingServicingRefetch(__typename=" + this.__typename + ")";
        }
    }

    /* compiled from: BookingServicingClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/g3$j;", "", "", "__typename", "Lre/g3$l;", "resource", "<init>", "(Ljava/lang/String;Lre/g3$l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/g3$l;", "()Lre/g3$l;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.g3$j, reason: from toString */
    public static final /* data */ class OnBookingServicingResourceLinkAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Resource resource;

        public OnBookingServicingResourceLinkAction(@NotNull String __typename, @NotNull Resource resource) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(resource, "resource");
            this.__typename = __typename;
            this.resource = resource;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Resource getResource() {
            return this.resource;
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
            if (!(other instanceof OnBookingServicingResourceLinkAction)) {
                return false;
            }
            OnBookingServicingResourceLinkAction onBookingServicingResourceLinkAction = (OnBookingServicingResourceLinkAction) other;
            return Intrinsics.m123810e(this.__typename, onBookingServicingResourceLinkAction.__typename) && Intrinsics.m123810e(this.resource, onBookingServicingResourceLinkAction.resource);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.resource.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnBookingServicingResourceLinkAction(__typename=" + this.__typename + ", resource=" + this.resource + ")";
        }
    }

    /* compiled from: BookingServicingClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/g3$k;", "", "", "__typename", "Lke/p4;", "uri", "<init>", "(Ljava/lang/String;Lke/p4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/p4;", "()Lke/p4;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.g3$k, reason: from toString */
    public static final /* data */ class RedirectURI {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Uri uri;

        public RedirectURI(@NotNull String __typename, @NotNull Uri uri) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.__typename = __typename;
            this.uri = uri;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Uri getUri() {
            return this.uri;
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
            if (!(other instanceof RedirectURI)) {
                return false;
            }
            RedirectURI redirectURI = (RedirectURI) other;
            return Intrinsics.m123810e(this.__typename, redirectURI.__typename) && Intrinsics.m123810e(this.uri, redirectURI.uri);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uri.hashCode();
        }

        @NotNull
        public String toString() {
            return "RedirectURI(__typename=" + this.__typename + ", uri=" + this.uri + ")";
        }
    }

    /* compiled from: BookingServicingClientActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/g3$l;", "", "", "__typename", "Lke/p4;", "uri", "<init>", "(Ljava/lang/String;Lke/p4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/p4;", "()Lke/p4;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.g3$l, reason: from toString */
    public static final /* data */ class Resource {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Uri uri;

        public Resource(@NotNull String __typename, @NotNull Uri uri) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.__typename = __typename;
            this.uri = uri;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Uri getUri() {
            return this.uri;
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
            if (!(other instanceof Resource)) {
                return false;
            }
            Resource resource = (Resource) other;
            return Intrinsics.m123810e(this.__typename, resource.__typename) && Intrinsics.m123810e(this.uri, resource.uri);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uri.hashCode();
        }

        @NotNull
        public String toString() {
            return "Resource(__typename=" + this.__typename + ", uri=" + this.uri + ")";
        }
    }

    public BookingServicingClientActionFragment(@NotNull String __typename, String str, @NotNull List<AnalyticsList> analyticsList, OnBookingServicingCancellationAction onBookingServicingCancellationAction, OnBookingServicingChangeRedirectAction onBookingServicingChangeRedirectAction, OnBookingServicingCloseAction onBookingServicingCloseAction, OnBookingServicingRefetch onBookingServicingRefetch, OnBookingServicingResourceLinkAction onBookingServicingResourceLinkAction, OnBookingServicingAppNavigation onBookingServicingAppNavigation, OnBookingServicingDeeplinkAction onBookingServicingDeeplinkAction) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(analyticsList, "analyticsList");
        this.__typename = __typename;
        this.accessibility = str;
        this.analyticsList = analyticsList;
        this.onBookingServicingCancellationAction = onBookingServicingCancellationAction;
        this.onBookingServicingChangeRedirectAction = onBookingServicingChangeRedirectAction;
        this.onBookingServicingCloseAction = onBookingServicingCloseAction;
        this.onBookingServicingRefetch = onBookingServicingRefetch;
        this.onBookingServicingResourceLinkAction = onBookingServicingResourceLinkAction;
        this.onBookingServicingAppNavigation = onBookingServicingAppNavigation;
        this.onBookingServicingDeeplinkAction = onBookingServicingDeeplinkAction;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b */
    public final List<AnalyticsList> m200379b() {
        return this.analyticsList;
    }

    /* renamed from: c, reason: from getter */
    public final OnBookingServicingAppNavigation getOnBookingServicingAppNavigation() {
        return this.onBookingServicingAppNavigation;
    }

    /* renamed from: d, reason: from getter */
    public final OnBookingServicingCancellationAction getOnBookingServicingCancellationAction() {
        return this.onBookingServicingCancellationAction;
    }

    /* renamed from: e, reason: from getter */
    public final OnBookingServicingChangeRedirectAction getOnBookingServicingChangeRedirectAction() {
        return this.onBookingServicingChangeRedirectAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingClientActionFragment)) {
            return false;
        }
        BookingServicingClientActionFragment bookingServicingClientActionFragment = (BookingServicingClientActionFragment) other;
        return Intrinsics.m123810e(this.__typename, bookingServicingClientActionFragment.__typename) && Intrinsics.m123810e(this.accessibility, bookingServicingClientActionFragment.accessibility) && Intrinsics.m123810e(this.analyticsList, bookingServicingClientActionFragment.analyticsList) && Intrinsics.m123810e(this.onBookingServicingCancellationAction, bookingServicingClientActionFragment.onBookingServicingCancellationAction) && Intrinsics.m123810e(this.onBookingServicingChangeRedirectAction, bookingServicingClientActionFragment.onBookingServicingChangeRedirectAction) && Intrinsics.m123810e(this.onBookingServicingCloseAction, bookingServicingClientActionFragment.onBookingServicingCloseAction) && Intrinsics.m123810e(this.onBookingServicingRefetch, bookingServicingClientActionFragment.onBookingServicingRefetch) && Intrinsics.m123810e(this.onBookingServicingResourceLinkAction, bookingServicingClientActionFragment.onBookingServicingResourceLinkAction) && Intrinsics.m123810e(this.onBookingServicingAppNavigation, bookingServicingClientActionFragment.onBookingServicingAppNavigation) && Intrinsics.m123810e(this.onBookingServicingDeeplinkAction, bookingServicingClientActionFragment.onBookingServicingDeeplinkAction);
    }

    /* renamed from: f, reason: from getter */
    public final OnBookingServicingCloseAction getOnBookingServicingCloseAction() {
        return this.onBookingServicingCloseAction;
    }

    /* renamed from: g, reason: from getter */
    public final OnBookingServicingDeeplinkAction getOnBookingServicingDeeplinkAction() {
        return this.onBookingServicingDeeplinkAction;
    }

    /* renamed from: h, reason: from getter */
    public final OnBookingServicingRefetch getOnBookingServicingRefetch() {
        return this.onBookingServicingRefetch;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        String str = this.accessibility;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.analyticsList.hashCode()) * 31;
        OnBookingServicingCancellationAction onBookingServicingCancellationAction = this.onBookingServicingCancellationAction;
        int iHashCode3 = (iHashCode2 + (onBookingServicingCancellationAction == null ? 0 : onBookingServicingCancellationAction.hashCode())) * 31;
        OnBookingServicingChangeRedirectAction onBookingServicingChangeRedirectAction = this.onBookingServicingChangeRedirectAction;
        int iHashCode4 = (iHashCode3 + (onBookingServicingChangeRedirectAction == null ? 0 : onBookingServicingChangeRedirectAction.hashCode())) * 31;
        OnBookingServicingCloseAction onBookingServicingCloseAction = this.onBookingServicingCloseAction;
        int iHashCode5 = (iHashCode4 + (onBookingServicingCloseAction == null ? 0 : onBookingServicingCloseAction.hashCode())) * 31;
        OnBookingServicingRefetch onBookingServicingRefetch = this.onBookingServicingRefetch;
        int iHashCode6 = (iHashCode5 + (onBookingServicingRefetch == null ? 0 : onBookingServicingRefetch.hashCode())) * 31;
        OnBookingServicingResourceLinkAction onBookingServicingResourceLinkAction = this.onBookingServicingResourceLinkAction;
        int iHashCode7 = (iHashCode6 + (onBookingServicingResourceLinkAction == null ? 0 : onBookingServicingResourceLinkAction.hashCode())) * 31;
        OnBookingServicingAppNavigation onBookingServicingAppNavigation = this.onBookingServicingAppNavigation;
        int iHashCode8 = (iHashCode7 + (onBookingServicingAppNavigation == null ? 0 : onBookingServicingAppNavigation.hashCode())) * 31;
        OnBookingServicingDeeplinkAction onBookingServicingDeeplinkAction = this.onBookingServicingDeeplinkAction;
        return iHashCode8 + (onBookingServicingDeeplinkAction != null ? onBookingServicingDeeplinkAction.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final OnBookingServicingResourceLinkAction getOnBookingServicingResourceLinkAction() {
        return this.onBookingServicingResourceLinkAction;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "BookingServicingClientActionFragment(__typename=" + this.__typename + ", accessibility=" + this.accessibility + ", analyticsList=" + this.analyticsList + ", onBookingServicingCancellationAction=" + this.onBookingServicingCancellationAction + ", onBookingServicingChangeRedirectAction=" + this.onBookingServicingChangeRedirectAction + ", onBookingServicingCloseAction=" + this.onBookingServicingCloseAction + ", onBookingServicingRefetch=" + this.onBookingServicingRefetch + ", onBookingServicingResourceLinkAction=" + this.onBookingServicingResourceLinkAction + ", onBookingServicingAppNavigation=" + this.onBookingServicingAppNavigation + ", onBookingServicingDeeplinkAction=" + this.onBookingServicingDeeplinkAction + ")";
    }
}
