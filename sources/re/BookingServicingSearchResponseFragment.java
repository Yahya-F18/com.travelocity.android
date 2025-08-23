package re;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingSearchResponseFragment.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0015\u0019B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lre/jc;", "Lma/m0;", "Lre/jc$a;", ReqResponseLog.KEY_RESPONSE, "Lre/jc$b;", "toolbar", "<init>", "(Lre/jc$a;Lre/jc$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lre/jc$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/jc$a;", "e", "Lre/jc$b;", "b", "()Lre/jc$b;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.jc, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BookingServicingSearchResponseFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Response response;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Toolbar toolbar;

    /* compiled from: BookingServicingSearchResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lre/jc$a;", "", "", "__typename", "Lre/m4;", "bookingServicingErrorFragment", "Lre/nc;", "bookingServicingSearchSuccessFragment", "<init>", "(Ljava/lang/String;Lre/m4;Lre/nc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lre/m4;", "()Lre/m4;", "Lre/nc;", "()Lre/nc;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.jc$a, reason: from toString */
    public static final /* data */ class Response {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final BookingServicingErrorFragment bookingServicingErrorFragment;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final BookingServicingSearchSuccessFragment bookingServicingSearchSuccessFragment;

        public Response(@NotNull String __typename, BookingServicingErrorFragment bookingServicingErrorFragment, BookingServicingSearchSuccessFragment bookingServicingSearchSuccessFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.bookingServicingErrorFragment = bookingServicingErrorFragment;
            this.bookingServicingSearchSuccessFragment = bookingServicingSearchSuccessFragment;
        }

        /* renamed from: a, reason: from getter */
        public final BookingServicingErrorFragment getBookingServicingErrorFragment() {
            return this.bookingServicingErrorFragment;
        }

        /* renamed from: b, reason: from getter */
        public final BookingServicingSearchSuccessFragment getBookingServicingSearchSuccessFragment() {
            return this.bookingServicingSearchSuccessFragment;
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
            if (!(other instanceof Response)) {
                return false;
            }
            Response response = (Response) other;
            return Intrinsics.m123810e(this.__typename, response.__typename) && Intrinsics.m123810e(this.bookingServicingErrorFragment, response.bookingServicingErrorFragment) && Intrinsics.m123810e(this.bookingServicingSearchSuccessFragment, response.bookingServicingSearchSuccessFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            BookingServicingErrorFragment bookingServicingErrorFragment = this.bookingServicingErrorFragment;
            int iHashCode2 = (iHashCode + (bookingServicingErrorFragment == null ? 0 : bookingServicingErrorFragment.hashCode())) * 31;
            BookingServicingSearchSuccessFragment bookingServicingSearchSuccessFragment = this.bookingServicingSearchSuccessFragment;
            return iHashCode2 + (bookingServicingSearchSuccessFragment != null ? bookingServicingSearchSuccessFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Response(__typename=" + this.__typename + ", bookingServicingErrorFragment=" + this.bookingServicingErrorFragment + ", bookingServicingSearchSuccessFragment=" + this.bookingServicingSearchSuccessFragment + ")";
        }
    }

    /* compiled from: BookingServicingSearchResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/jc$b;", "", "", "__typename", "Lre/pe;", "bookingServicingToolbarFragment", "<init>", "(Ljava/lang/String;Lre/pe;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/pe;", "()Lre/pe;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.jc$b, reason: from toString */
    public static final /* data */ class Toolbar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingToolbarFragment bookingServicingToolbarFragment;

        public Toolbar(@NotNull String __typename, @NotNull BookingServicingToolbarFragment bookingServicingToolbarFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingToolbarFragment, "bookingServicingToolbarFragment");
            this.__typename = __typename;
            this.bookingServicingToolbarFragment = bookingServicingToolbarFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingToolbarFragment getBookingServicingToolbarFragment() {
            return this.bookingServicingToolbarFragment;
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
            if (!(other instanceof Toolbar)) {
                return false;
            }
            Toolbar toolbar = (Toolbar) other;
            return Intrinsics.m123810e(this.__typename, toolbar.__typename) && Intrinsics.m123810e(this.bookingServicingToolbarFragment, toolbar.bookingServicingToolbarFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingToolbarFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toolbar(__typename=" + this.__typename + ", bookingServicingToolbarFragment=" + this.bookingServicingToolbarFragment + ")";
        }
    }

    public BookingServicingSearchResponseFragment(Response response, Toolbar toolbar) {
        this.response = response;
        this.toolbar = toolbar;
    }

    /* renamed from: a, reason: from getter */
    public final Response getResponse() {
        return this.response;
    }

    /* renamed from: b, reason: from getter */
    public final Toolbar getToolbar() {
        return this.toolbar;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingSearchResponseFragment)) {
            return false;
        }
        BookingServicingSearchResponseFragment bookingServicingSearchResponseFragment = (BookingServicingSearchResponseFragment) other;
        return Intrinsics.m123810e(this.response, bookingServicingSearchResponseFragment.response) && Intrinsics.m123810e(this.toolbar, bookingServicingSearchResponseFragment.toolbar);
    }

    public int hashCode() {
        Response response = this.response;
        int iHashCode = (response == null ? 0 : response.hashCode()) * 31;
        Toolbar toolbar = this.toolbar;
        return iHashCode + (toolbar != null ? toolbar.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BookingServicingSearchResponseFragment(response=" + this.response + ", toolbar=" + this.toolbar + ")";
    }
}
