package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsTextWrapper;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingChangePresentation.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001:\u0007&\"!(\u001f1$Bi\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0016R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b&\u0010%R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b$\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b\u001f\u0010,R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b\"\u0010/R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b0\u0010#\u001a\u0004\b1\u0010%R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b*\u00104¨\u00065"}, m122960d2 = {"Lre/l2;", "Lma/m0;", "", "heading", "", "Lre/l2$f;", "subText", "Lre/l2$e;", "sections", "Lre/l2$b;", "immediateSheetAction", "Lre/l2$c;", "primaryButton", "Lre/l2$d;", "secondaryButton", "Lre/l2$a;", "displayAnalytics", "Lre/l2$g;", "toolbar", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lre/l2$b;Lre/l2$c;Lre/l2$d;Ljava/util/List;Lre/l2$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", "Ljava/util/List;", "g", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lre/l2$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/l2$b;", "h", "Lre/l2$c;", "()Lre/l2$c;", "i", "Lre/l2$d;", "()Lre/l2$d;", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "k", "Lre/l2$g;", "()Lre/l2$g;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.l2, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BookingServicingChangePresentation implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<SubText> subText;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<Section> sections;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final ImmediateSheetAction immediateSheetAction;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final PrimaryButton primaryButton;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final SecondaryButton secondaryButton;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final List<DisplayAnalytic> displayAnalytics;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final Toolbar toolbar;

    /* compiled from: BookingServicingChangePresentation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/l2$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.l2$a, reason: from toString */
    public static final /* data */ class DisplayAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public DisplayAnalytic(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof DisplayAnalytic)) {
                return false;
            }
            DisplayAnalytic displayAnalytic = (DisplayAnalytic) other;
            return Intrinsics.m123810e(this.__typename, displayAnalytic.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, displayAnalytic.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayAnalytic(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: BookingServicingChangePresentation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/l2$b;", "", "", "__typename", "Lre/wc;", "bookingServicingSheetActionFragment", "<init>", "(Ljava/lang/String;Lre/wc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/wc;", "()Lre/wc;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.l2$b, reason: from toString */
    public static final /* data */ class ImmediateSheetAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingSheetActionFragment bookingServicingSheetActionFragment;

        public ImmediateSheetAction(@NotNull String __typename, @NotNull BookingServicingSheetActionFragment bookingServicingSheetActionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingSheetActionFragment, "bookingServicingSheetActionFragment");
            this.__typename = __typename;
            this.bookingServicingSheetActionFragment = bookingServicingSheetActionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingSheetActionFragment getBookingServicingSheetActionFragment() {
            return this.bookingServicingSheetActionFragment;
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
            if (!(other instanceof ImmediateSheetAction)) {
                return false;
            }
            ImmediateSheetAction immediateSheetAction = (ImmediateSheetAction) other;
            return Intrinsics.m123810e(this.__typename, immediateSheetAction.__typename) && Intrinsics.m123810e(this.bookingServicingSheetActionFragment, immediateSheetAction.bookingServicingSheetActionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingSheetActionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImmediateSheetAction(__typename=" + this.__typename + ", bookingServicingSheetActionFragment=" + this.bookingServicingSheetActionFragment + ")";
        }
    }

    /* compiled from: BookingServicingChangePresentation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/l2$c;", "", "", "__typename", "Lre/w0;", "bookingServicingButtonFragment", "<init>", "(Ljava/lang/String;Lre/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/w0;", "()Lre/w0;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.l2$c, reason: from toString */
    public static final /* data */ class PrimaryButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingButtonFragment bookingServicingButtonFragment;

        public PrimaryButton(@NotNull String __typename, @NotNull BookingServicingButtonFragment bookingServicingButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingButtonFragment, "bookingServicingButtonFragment");
            this.__typename = __typename;
            this.bookingServicingButtonFragment = bookingServicingButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingButtonFragment getBookingServicingButtonFragment() {
            return this.bookingServicingButtonFragment;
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
            if (!(other instanceof PrimaryButton)) {
                return false;
            }
            PrimaryButton primaryButton = (PrimaryButton) other;
            return Intrinsics.m123810e(this.__typename, primaryButton.__typename) && Intrinsics.m123810e(this.bookingServicingButtonFragment, primaryButton.bookingServicingButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrimaryButton(__typename=" + this.__typename + ", bookingServicingButtonFragment=" + this.bookingServicingButtonFragment + ")";
        }
    }

    /* compiled from: BookingServicingChangePresentation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/l2$d;", "", "", "__typename", "Lre/w0;", "bookingServicingButtonFragment", "<init>", "(Ljava/lang/String;Lre/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/w0;", "()Lre/w0;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.l2$d, reason: from toString */
    public static final /* data */ class SecondaryButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingButtonFragment bookingServicingButtonFragment;

        public SecondaryButton(@NotNull String __typename, @NotNull BookingServicingButtonFragment bookingServicingButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingButtonFragment, "bookingServicingButtonFragment");
            this.__typename = __typename;
            this.bookingServicingButtonFragment = bookingServicingButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingButtonFragment getBookingServicingButtonFragment() {
            return this.bookingServicingButtonFragment;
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
            if (!(other instanceof SecondaryButton)) {
                return false;
            }
            SecondaryButton secondaryButton = (SecondaryButton) other;
            return Intrinsics.m123810e(this.__typename, secondaryButton.__typename) && Intrinsics.m123810e(this.bookingServicingButtonFragment, secondaryButton.bookingServicingButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SecondaryButton(__typename=" + this.__typename + ", bookingServicingButtonFragment=" + this.bookingServicingButtonFragment + ")";
        }
    }

    /* compiled from: BookingServicingChangePresentation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/l2$e;", "", "", "__typename", "Lre/k4;", "bookingServicingElement", "<init>", "(Ljava/lang/String;Lre/k4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/k4;", "()Lre/k4;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.l2$e, reason: from toString */
    public static final /* data */ class Section {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingElement bookingServicingElement;

        public Section(@NotNull String __typename, @NotNull BookingServicingElement bookingServicingElement) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingElement, "bookingServicingElement");
            this.__typename = __typename;
            this.bookingServicingElement = bookingServicingElement;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingElement getBookingServicingElement() {
            return this.bookingServicingElement;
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
            if (!(other instanceof Section)) {
                return false;
            }
            Section section = (Section) other;
            return Intrinsics.m123810e(this.__typename, section.__typename) && Intrinsics.m123810e(this.bookingServicingElement, section.bookingServicingElement);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingElement.hashCode();
        }

        @NotNull
        public String toString() {
            return "Section(__typename=" + this.__typename + ", bookingServicingElement=" + this.bookingServicingElement + ")";
        }
    }

    /* compiled from: BookingServicingChangePresentation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/l2$f;", "", "", "__typename", "Lge/sa;", "egdsTextWrapper", "<init>", "(Ljava/lang/String;Lge/sa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/sa;", "()Lge/sa;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.l2$f, reason: from toString */
    public static final /* data */ class SubText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTextWrapper egdsTextWrapper;

        public SubText(@NotNull String __typename, @NotNull EgdsTextWrapper egdsTextWrapper) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsTextWrapper, "egdsTextWrapper");
            this.__typename = __typename;
            this.egdsTextWrapper = egdsTextWrapper;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsTextWrapper getEgdsTextWrapper() {
            return this.egdsTextWrapper;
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
            if (!(other instanceof SubText)) {
                return false;
            }
            SubText subText = (SubText) other;
            return Intrinsics.m123810e(this.__typename, subText.__typename) && Intrinsics.m123810e(this.egdsTextWrapper, subText.egdsTextWrapper);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsTextWrapper.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubText(__typename=" + this.__typename + ", egdsTextWrapper=" + this.egdsTextWrapper + ")";
        }
    }

    /* compiled from: BookingServicingChangePresentation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/l2$g;", "", "", "__typename", "Lre/pe;", "bookingServicingToolbarFragment", "<init>", "(Ljava/lang/String;Lre/pe;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/pe;", "()Lre/pe;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.l2$g, reason: from toString */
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

    public BookingServicingChangePresentation(String str, List<SubText> list, List<Section> list2, ImmediateSheetAction immediateSheetAction, PrimaryButton primaryButton, SecondaryButton secondaryButton, List<DisplayAnalytic> list3, Toolbar toolbar) {
        this.heading = str;
        this.subText = list;
        this.sections = list2;
        this.immediateSheetAction = immediateSheetAction;
        this.primaryButton = primaryButton;
        this.secondaryButton = secondaryButton;
        this.displayAnalytics = list3;
        this.toolbar = toolbar;
    }

    /* renamed from: a */
    public final List<DisplayAnalytic> m201392a() {
        return this.displayAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: c, reason: from getter */
    public final ImmediateSheetAction getImmediateSheetAction() {
        return this.immediateSheetAction;
    }

    /* renamed from: d, reason: from getter */
    public final PrimaryButton getPrimaryButton() {
        return this.primaryButton;
    }

    /* renamed from: e, reason: from getter */
    public final SecondaryButton getSecondaryButton() {
        return this.secondaryButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingChangePresentation)) {
            return false;
        }
        BookingServicingChangePresentation bookingServicingChangePresentation = (BookingServicingChangePresentation) other;
        return Intrinsics.m123810e(this.heading, bookingServicingChangePresentation.heading) && Intrinsics.m123810e(this.subText, bookingServicingChangePresentation.subText) && Intrinsics.m123810e(this.sections, bookingServicingChangePresentation.sections) && Intrinsics.m123810e(this.immediateSheetAction, bookingServicingChangePresentation.immediateSheetAction) && Intrinsics.m123810e(this.primaryButton, bookingServicingChangePresentation.primaryButton) && Intrinsics.m123810e(this.secondaryButton, bookingServicingChangePresentation.secondaryButton) && Intrinsics.m123810e(this.displayAnalytics, bookingServicingChangePresentation.displayAnalytics) && Intrinsics.m123810e(this.toolbar, bookingServicingChangePresentation.toolbar);
    }

    /* renamed from: f */
    public final List<Section> m201397f() {
        return this.sections;
    }

    /* renamed from: g */
    public final List<SubText> m201398g() {
        return this.subText;
    }

    /* renamed from: h, reason: from getter */
    public final Toolbar getToolbar() {
        return this.toolbar;
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<SubText> list = this.subText;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Section> list2 = this.sections;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        ImmediateSheetAction immediateSheetAction = this.immediateSheetAction;
        int iHashCode4 = (iHashCode3 + (immediateSheetAction == null ? 0 : immediateSheetAction.hashCode())) * 31;
        PrimaryButton primaryButton = this.primaryButton;
        int iHashCode5 = (iHashCode4 + (primaryButton == null ? 0 : primaryButton.hashCode())) * 31;
        SecondaryButton secondaryButton = this.secondaryButton;
        int iHashCode6 = (iHashCode5 + (secondaryButton == null ? 0 : secondaryButton.hashCode())) * 31;
        List<DisplayAnalytic> list3 = this.displayAnalytics;
        int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Toolbar toolbar = this.toolbar;
        return iHashCode7 + (toolbar != null ? toolbar.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BookingServicingChangePresentation(heading=" + this.heading + ", subText=" + this.subText + ", sections=" + this.sections + ", immediateSheetAction=" + this.immediateSheetAction + ", primaryButton=" + this.primaryButton + ", secondaryButton=" + this.secondaryButton + ", displayAnalytics=" + this.displayAnalytics + ", toolbar=" + this.toolbar + ")";
    }
}
