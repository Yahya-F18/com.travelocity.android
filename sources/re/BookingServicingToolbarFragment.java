package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.EnumC51792yt;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingToolbarFragment.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001:\u0002 $B7\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0017\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001d\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lre/pe;", "Lma/m0;", "Lmd0/yt;", "type", "", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "Lre/pe$a;", "dialog", "Lre/pe$b;", "navigation", "<init>", "(Lmd0/yt;Ljava/lang/String;Ljava/lang/String;Lre/pe$a;Lre/pe$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmd0/yt;", "e", "()Lmd0/yt;", "Ljava/lang/String;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Lre/pe$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/pe$a;", "h", "Lre/pe$b;", "b", "()Lre/pe$b;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.pe, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BookingServicingToolbarFragment implements InterfaceC46486m0 {

    /* renamed from: i */
    public static final int f259198i = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final EnumC51792yt type;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String title;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String subtitle;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Dialog dialog;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final Navigation navigation;

    /* compiled from: BookingServicingToolbarFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/pe$a;", "", "", "__typename", "Lre/ne;", "bookingServicingToolbarDialogFragment", "<init>", "(Ljava/lang/String;Lre/ne;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/ne;", "()Lre/ne;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.pe$a, reason: from toString */
    public static final /* data */ class Dialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingToolbarDialogFragment bookingServicingToolbarDialogFragment;

        public Dialog(@NotNull String __typename, @NotNull BookingServicingToolbarDialogFragment bookingServicingToolbarDialogFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingToolbarDialogFragment, "bookingServicingToolbarDialogFragment");
            this.__typename = __typename;
            this.bookingServicingToolbarDialogFragment = bookingServicingToolbarDialogFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingToolbarDialogFragment getBookingServicingToolbarDialogFragment() {
            return this.bookingServicingToolbarDialogFragment;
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
            if (!(other instanceof Dialog)) {
                return false;
            }
            Dialog dialog = (Dialog) other;
            return Intrinsics.m123810e(this.__typename, dialog.__typename) && Intrinsics.m123810e(this.bookingServicingToolbarDialogFragment, dialog.bookingServicingToolbarDialogFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingToolbarDialogFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Dialog(__typename=" + this.__typename + ", bookingServicingToolbarDialogFragment=" + this.bookingServicingToolbarDialogFragment + ")";
        }
    }

    /* compiled from: BookingServicingToolbarFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/pe$b;", "", "", "__typename", "Lre/te;", "bookingServicingToolbarNavigationFragment", "<init>", "(Ljava/lang/String;Lre/te;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/te;", "()Lre/te;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.pe$b, reason: from toString */
    public static final /* data */ class Navigation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingToolbarNavigationFragment bookingServicingToolbarNavigationFragment;

        public Navigation(@NotNull String __typename, @NotNull BookingServicingToolbarNavigationFragment bookingServicingToolbarNavigationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingToolbarNavigationFragment, "bookingServicingToolbarNavigationFragment");
            this.__typename = __typename;
            this.bookingServicingToolbarNavigationFragment = bookingServicingToolbarNavigationFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingToolbarNavigationFragment getBookingServicingToolbarNavigationFragment() {
            return this.bookingServicingToolbarNavigationFragment;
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
            if (!(other instanceof Navigation)) {
                return false;
            }
            Navigation navigation = (Navigation) other;
            return Intrinsics.m123810e(this.__typename, navigation.__typename) && Intrinsics.m123810e(this.bookingServicingToolbarNavigationFragment, navigation.bookingServicingToolbarNavigationFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingToolbarNavigationFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Navigation(__typename=" + this.__typename + ", bookingServicingToolbarNavigationFragment=" + this.bookingServicingToolbarNavigationFragment + ")";
        }
    }

    public BookingServicingToolbarFragment(EnumC51792yt enumC51792yt, String str, String str2, Dialog dialog, @NotNull Navigation navigation) {
        Intrinsics.checkNotNullParameter(navigation, "navigation");
        this.type = enumC51792yt;
        this.title = str;
        this.subtitle = str2;
        this.dialog = dialog;
        this.navigation = navigation;
    }

    /* renamed from: a, reason: from getter */
    public final Dialog getDialog() {
        return this.dialog;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Navigation getNavigation() {
        return this.navigation;
    }

    /* renamed from: c, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: e, reason: from getter */
    public final EnumC51792yt getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingToolbarFragment)) {
            return false;
        }
        BookingServicingToolbarFragment bookingServicingToolbarFragment = (BookingServicingToolbarFragment) other;
        return this.type == bookingServicingToolbarFragment.type && Intrinsics.m123810e(this.title, bookingServicingToolbarFragment.title) && Intrinsics.m123810e(this.subtitle, bookingServicingToolbarFragment.subtitle) && Intrinsics.m123810e(this.dialog, bookingServicingToolbarFragment.dialog) && Intrinsics.m123810e(this.navigation, bookingServicingToolbarFragment.navigation);
    }

    public int hashCode() {
        EnumC51792yt enumC51792yt = this.type;
        int iHashCode = (enumC51792yt == null ? 0 : enumC51792yt.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Dialog dialog = this.dialog;
        return ((iHashCode3 + (dialog != null ? dialog.hashCode() : 0)) * 31) + this.navigation.hashCode();
    }

    @NotNull
    public String toString() {
        return "BookingServicingToolbarFragment(type=" + this.type + ", title=" + this.title + ", subtitle=" + this.subtitle + ", dialog=" + this.dialog + ", navigation=" + this.navigation + ")";
    }
}
