package lt;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import ge.EgdsStandardBadge;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import re.IconFragment;

/* compiled from: BookingDetailFragment.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001f\b\u0087\b\u0018\u00002\u00020\u0001:\u0005$'*\"&B\u0087\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u000f\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b'\u0010%R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b\"\u0010.R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b&\u00101R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b(\u0010\u001aR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b8\u00107\u001a\u0004\b,\u0010\u001aR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b9\u00107\u001a\u0004\b/\u0010\u001aR\u0017\u0010\u0013\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b4\u00107\u001a\u0004\b2\u0010\u001aR\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b:\u00107\u001a\u0004\b6\u0010\u001aR\u0017\u0010\u0015\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b;\u00107\u001a\u0004\b8\u0010\u001aR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b<\u00107\u001a\u0004\b9\u0010\u001a¨\u0006="}, m122960d2 = {"Llt/o0;", "Lma/m0;", "", "Llt/o0$a;", "bookingActions", "Llt/o0$b;", "bookingBadges", "Llt/o0$c;", "helpCenterIntentButton", "Llt/o0$d;", IconElement.JSON_PROPERTY_ICON, "Llt/o0$e;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "", "isDisable", "", "itineraryNumber", "itineraryNumberText", "orderItemUuid", "product", "timePeriod", "title", "viewMoreOptionsText", "<init>", "(Ljava/util/List;Ljava/util/List;Llt/o0$c;Llt/o0$d;Llt/o0$e;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "b", PhoneLaunchActivity.TAG, "Llt/o0$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Llt/o0$c;", "g", "Llt/o0$d;", "()Llt/o0$d;", "h", "Llt/o0$e;", "()Llt/o0$e;", "i", "Z", "m", "()Z", "j", "Ljava/lang/String;", "k", "l", "n", "o", "p", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lt.o0, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class BookingDetailFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<BookingAction> bookingActions;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<BookingBadge> bookingBadges;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final HelpCenterIntentButton helpCenterIntentButton;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Icon icon;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Image image;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean isDisable;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String itineraryNumber;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final String itineraryNumberText;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final String orderItemUuid;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final String product;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final String timePeriod;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final String viewMoreOptionsText;

    /* compiled from: BookingDetailFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llt/o0$a;", "", "", "__typename", "Llt/l0;", "bookingActionFragment", "<init>", "(Ljava/lang/String;Llt/l0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llt/l0;", "()Llt/l0;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt.o0$a, reason: from toString */
    public static final /* data */ class BookingAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final BookingActionFragment bookingActionFragment;

        public BookingAction(@NotNull String __typename, BookingActionFragment bookingActionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.bookingActionFragment = bookingActionFragment;
        }

        /* renamed from: a, reason: from getter */
        public final BookingActionFragment getBookingActionFragment() {
            return this.bookingActionFragment;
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
            if (!(other instanceof BookingAction)) {
                return false;
            }
            BookingAction bookingAction = (BookingAction) other;
            return Intrinsics.m123810e(this.__typename, bookingAction.__typename) && Intrinsics.m123810e(this.bookingActionFragment, bookingAction.bookingActionFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            BookingActionFragment bookingActionFragment = this.bookingActionFragment;
            return iHashCode + (bookingActionFragment == null ? 0 : bookingActionFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "BookingAction(__typename=" + this.__typename + ", bookingActionFragment=" + this.bookingActionFragment + ")";
        }
    }

    /* compiled from: BookingDetailFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llt/o0$b;", "", "", "__typename", "Lge/r7;", "egdsStandardBadge", "<init>", "(Ljava/lang/String;Lge/r7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/r7;", "()Lge/r7;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt.o0$b, reason: from toString */
    public static final /* data */ class BookingBadge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStandardBadge egdsStandardBadge;

        public BookingBadge(@NotNull String __typename, @NotNull EgdsStandardBadge egdsStandardBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStandardBadge, "egdsStandardBadge");
            this.__typename = __typename;
            this.egdsStandardBadge = egdsStandardBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStandardBadge getEgdsStandardBadge() {
            return this.egdsStandardBadge;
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
            if (!(other instanceof BookingBadge)) {
                return false;
            }
            BookingBadge bookingBadge = (BookingBadge) other;
            return Intrinsics.m123810e(this.__typename, bookingBadge.__typename) && Intrinsics.m123810e(this.egdsStandardBadge, bookingBadge.egdsStandardBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStandardBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "BookingBadge(__typename=" + this.__typename + ", egdsStandardBadge=" + this.egdsStandardBadge + ")";
        }
    }

    /* compiled from: BookingDetailFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llt/o0$c;", "", "", "__typename", "Llt/l0;", "bookingActionFragment", "<init>", "(Ljava/lang/String;Llt/l0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llt/l0;", "()Llt/l0;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt.o0$c, reason: from toString */
    public static final /* data */ class HelpCenterIntentButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingActionFragment bookingActionFragment;

        public HelpCenterIntentButton(@NotNull String __typename, @NotNull BookingActionFragment bookingActionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingActionFragment, "bookingActionFragment");
            this.__typename = __typename;
            this.bookingActionFragment = bookingActionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingActionFragment getBookingActionFragment() {
            return this.bookingActionFragment;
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
            if (!(other instanceof HelpCenterIntentButton)) {
                return false;
            }
            HelpCenterIntentButton helpCenterIntentButton = (HelpCenterIntentButton) other;
            return Intrinsics.m123810e(this.__typename, helpCenterIntentButton.__typename) && Intrinsics.m123810e(this.bookingActionFragment, helpCenterIntentButton.bookingActionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingActionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "HelpCenterIntentButton(__typename=" + this.__typename + ", bookingActionFragment=" + this.bookingActionFragment + ")";
        }
    }

    /* compiled from: BookingDetailFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llt/o0$d;", "", "", "__typename", "Lre/kx;", "iconFragment", "<init>", "(Ljava/lang/String;Lre/kx;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/kx;", "()Lre/kx;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt.o0$d, reason: from toString */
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

    /* compiled from: BookingDetailFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llt/o0$e;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt.o0$e, reason: from toString */
    public static final /* data */ class Image {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.Image image;

        public Image(@NotNull String __typename, @NotNull ke.Image image) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(image, "image");
            this.__typename = __typename;
            this.image = image;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ke.Image getImage() {
            return this.image;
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
            if (!(other instanceof Image)) {
                return false;
            }
            Image image = (Image) other;
            return Intrinsics.m123810e(this.__typename, image.__typename) && Intrinsics.m123810e(this.image, image.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "Image(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    public BookingDetailFragment(@NotNull List<BookingAction> bookingActions, List<BookingBadge> list, @NotNull HelpCenterIntentButton helpCenterIntentButton, @NotNull Icon icon, Image image, boolean z14, String str, String str2, String str3, @NotNull String product, @NotNull String timePeriod, @NotNull String title, String str4) {
        Intrinsics.checkNotNullParameter(bookingActions, "bookingActions");
        Intrinsics.checkNotNullParameter(helpCenterIntentButton, "helpCenterIntentButton");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(timePeriod, "timePeriod");
        Intrinsics.checkNotNullParameter(title, "title");
        this.bookingActions = bookingActions;
        this.bookingBadges = list;
        this.helpCenterIntentButton = helpCenterIntentButton;
        this.icon = icon;
        this.image = image;
        this.isDisable = z14;
        this.itineraryNumber = str;
        this.itineraryNumberText = str2;
        this.orderItemUuid = str3;
        this.product = product;
        this.timePeriod = timePeriod;
        this.title = title;
        this.viewMoreOptionsText = str4;
    }

    @NotNull
    /* renamed from: a */
    public final List<BookingAction> m142782a() {
        return this.bookingActions;
    }

    /* renamed from: b */
    public final List<BookingBadge> m142783b() {
        return this.bookingBadges;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final HelpCenterIntentButton getHelpCenterIntentButton() {
        return this.helpCenterIntentButton;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: e, reason: from getter */
    public final Image getImage() {
        return this.image;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingDetailFragment)) {
            return false;
        }
        BookingDetailFragment bookingDetailFragment = (BookingDetailFragment) other;
        return Intrinsics.m123810e(this.bookingActions, bookingDetailFragment.bookingActions) && Intrinsics.m123810e(this.bookingBadges, bookingDetailFragment.bookingBadges) && Intrinsics.m123810e(this.helpCenterIntentButton, bookingDetailFragment.helpCenterIntentButton) && Intrinsics.m123810e(this.icon, bookingDetailFragment.icon) && Intrinsics.m123810e(this.image, bookingDetailFragment.image) && this.isDisable == bookingDetailFragment.isDisable && Intrinsics.m123810e(this.itineraryNumber, bookingDetailFragment.itineraryNumber) && Intrinsics.m123810e(this.itineraryNumberText, bookingDetailFragment.itineraryNumberText) && Intrinsics.m123810e(this.orderItemUuid, bookingDetailFragment.orderItemUuid) && Intrinsics.m123810e(this.product, bookingDetailFragment.product) && Intrinsics.m123810e(this.timePeriod, bookingDetailFragment.timePeriod) && Intrinsics.m123810e(this.title, bookingDetailFragment.title) && Intrinsics.m123810e(this.viewMoreOptionsText, bookingDetailFragment.viewMoreOptionsText);
    }

    /* renamed from: f, reason: from getter */
    public final String getItineraryNumber() {
        return this.itineraryNumber;
    }

    /* renamed from: g, reason: from getter */
    public final String getItineraryNumberText() {
        return this.itineraryNumberText;
    }

    /* renamed from: h, reason: from getter */
    public final String getOrderItemUuid() {
        return this.orderItemUuid;
    }

    public int hashCode() {
        int iHashCode = this.bookingActions.hashCode() * 31;
        List<BookingBadge> list = this.bookingBadges;
        int iHashCode2 = (((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.helpCenterIntentButton.hashCode()) * 31) + this.icon.hashCode()) * 31;
        Image image = this.image;
        int iHashCode3 = (((iHashCode2 + (image == null ? 0 : image.hashCode())) * 31) + Boolean.hashCode(this.isDisable)) * 31;
        String str = this.itineraryNumber;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.itineraryNumberText;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.orderItemUuid;
        int iHashCode6 = (((((((iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.product.hashCode()) * 31) + this.timePeriod.hashCode()) * 31) + this.title.hashCode()) * 31;
        String str4 = this.viewMoreOptionsText;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getProduct() {
        return this.product;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String getTimePeriod() {
        return this.timePeriod;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: l, reason: from getter */
    public final String getViewMoreOptionsText() {
        return this.viewMoreOptionsText;
    }

    /* renamed from: m, reason: from getter */
    public final boolean getIsDisable() {
        return this.isDisable;
    }

    @NotNull
    public String toString() {
        return "BookingDetailFragment(bookingActions=" + this.bookingActions + ", bookingBadges=" + this.bookingBadges + ", helpCenterIntentButton=" + this.helpCenterIntentButton + ", icon=" + this.icon + ", image=" + this.image + ", isDisable=" + this.isDisable + ", itineraryNumber=" + this.itineraryNumber + ", itineraryNumberText=" + this.itineraryNumberText + ", orderItemUuid=" + this.orderItemUuid + ", product=" + this.product + ", timePeriod=" + this.timePeriod + ", title=" + this.title + ", viewMoreOptionsText=" + this.viewMoreOptionsText + ")";
    }
}
