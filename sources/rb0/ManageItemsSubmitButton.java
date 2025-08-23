package rb0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import t50.TripsUIPrimaryButton;
import t50.TripsUIToast;

/* compiled from: ManageItemsSubmitButton.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\n!\u0019B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ.\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001b\u0010 ¨\u0006\""}, m122960d2 = {"Lrb0/l2;", "Lma/m0;", "Lrb0/l2$a;", "button", "Lrb0/l2$b;", "errorToast", "Lrb0/l2$c;", "primer", "<init>", "(Lrb0/l2$a;Lrb0/l2$b;Lrb0/l2$c;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lrb0/l2$a;Lrb0/l2$b;Lrb0/l2$c;)Lrb0/l2;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lrb0/l2$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lrb0/l2$a;", "e", "Lrb0/l2$b;", "()Lrb0/l2$b;", PhoneLaunchActivity.TAG, "Lrb0/l2$c;", "()Lrb0/l2$c;", "b", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rb0.l2, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ManageItemsSubmitButton implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Button button;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final ErrorToast errorToast;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Primer primer;

    /* compiled from: ManageItemsSubmitButton.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lrb0/l2$a;", "", "", "__typename", "Lt50/c4;", "tripsUIPrimaryButton", "<init>", "(Ljava/lang/String;Lt50/c4;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lt50/c4;)Lrb0/l2$a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Lt50/c4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lt50/c4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rb0.l2$a, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIPrimaryButton tripsUIPrimaryButton;

        public Button(@NotNull String __typename, @NotNull TripsUIPrimaryButton tripsUIPrimaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIPrimaryButton, "tripsUIPrimaryButton");
            this.__typename = __typename;
            this.tripsUIPrimaryButton = tripsUIPrimaryButton;
        }

        /* renamed from: b */
        public static /* synthetic */ Button m198978b(Button button, String str, TripsUIPrimaryButton tripsUIPrimaryButton, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = button.__typename;
            }
            if ((i14 & 2) != 0) {
                tripsUIPrimaryButton = button.tripsUIPrimaryButton;
            }
            return button.m198979a(str, tripsUIPrimaryButton);
        }

        @NotNull
        /* renamed from: a */
        public final Button m198979a(@NotNull String __typename, @NotNull TripsUIPrimaryButton tripsUIPrimaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIPrimaryButton, "tripsUIPrimaryButton");
            return new Button(__typename, tripsUIPrimaryButton);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final TripsUIPrimaryButton getTripsUIPrimaryButton() {
            return this.tripsUIPrimaryButton;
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
            if (!(other instanceof Button)) {
                return false;
            }
            Button button = (Button) other;
            return Intrinsics.m123810e(this.__typename, button.__typename) && Intrinsics.m123810e(this.tripsUIPrimaryButton, button.tripsUIPrimaryButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIPrimaryButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "Button(__typename=" + this.__typename + ", tripsUIPrimaryButton=" + this.tripsUIPrimaryButton + ")";
        }
    }

    /* compiled from: ManageItemsSubmitButton.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrb0/l2$b;", "", "", "__typename", "Lt50/r4;", "tripsUIToast", "<init>", "(Ljava/lang/String;Lt50/r4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/r4;", "()Lt50/r4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rb0.l2$b, reason: from toString */
    public static final /* data */ class ErrorToast {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIToast tripsUIToast;

        public ErrorToast(@NotNull String __typename, @NotNull TripsUIToast tripsUIToast) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIToast, "tripsUIToast");
            this.__typename = __typename;
            this.tripsUIToast = tripsUIToast;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIToast getTripsUIToast() {
            return this.tripsUIToast;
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
            if (!(other instanceof ErrorToast)) {
                return false;
            }
            ErrorToast errorToast = (ErrorToast) other;
            return Intrinsics.m123810e(this.__typename, errorToast.__typename) && Intrinsics.m123810e(this.tripsUIToast, errorToast.tripsUIToast);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIToast.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorToast(__typename=" + this.__typename + ", tripsUIToast=" + this.tripsUIToast + ")";
        }
    }

    /* compiled from: ManageItemsSubmitButton.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrb0/l2$c;", "", "", "__typename", "Lrb0/t2;", "saveExternalItemsPrimer", "<init>", "(Ljava/lang/String;Lrb0/t2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrb0/t2;", "()Lrb0/t2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rb0.l2$c, reason: from toString */
    public static final /* data */ class Primer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SaveExternalItemsPrimer saveExternalItemsPrimer;

        public Primer(@NotNull String __typename, @NotNull SaveExternalItemsPrimer saveExternalItemsPrimer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(saveExternalItemsPrimer, "saveExternalItemsPrimer");
            this.__typename = __typename;
            this.saveExternalItemsPrimer = saveExternalItemsPrimer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SaveExternalItemsPrimer getSaveExternalItemsPrimer() {
            return this.saveExternalItemsPrimer;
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
            if (!(other instanceof Primer)) {
                return false;
            }
            Primer primer = (Primer) other;
            return Intrinsics.m123810e(this.__typename, primer.__typename) && Intrinsics.m123810e(this.saveExternalItemsPrimer, primer.saveExternalItemsPrimer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.saveExternalItemsPrimer.hashCode();
        }

        @NotNull
        public String toString() {
            return "Primer(__typename=" + this.__typename + ", saveExternalItemsPrimer=" + this.saveExternalItemsPrimer + ")";
        }
    }

    public ManageItemsSubmitButton(@NotNull Button button, @NotNull ErrorToast errorToast, @NotNull Primer primer) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(errorToast, "errorToast");
        Intrinsics.checkNotNullParameter(primer, "primer");
        this.button = button;
        this.errorToast = errorToast;
        this.primer = primer;
    }

    /* renamed from: b */
    public static /* synthetic */ ManageItemsSubmitButton m198973b(ManageItemsSubmitButton manageItemsSubmitButton, Button button, ErrorToast errorToast, Primer primer, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            button = manageItemsSubmitButton.button;
        }
        if ((i14 & 2) != 0) {
            errorToast = manageItemsSubmitButton.errorToast;
        }
        if ((i14 & 4) != 0) {
            primer = manageItemsSubmitButton.primer;
        }
        return manageItemsSubmitButton.m198974a(button, errorToast, primer);
    }

    @NotNull
    /* renamed from: a */
    public final ManageItemsSubmitButton m198974a(@NotNull Button button, @NotNull ErrorToast errorToast, @NotNull Primer primer) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(errorToast, "errorToast");
        Intrinsics.checkNotNullParameter(primer, "primer");
        return new ManageItemsSubmitButton(button, errorToast, primer);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Button getButton() {
        return this.button;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final ErrorToast getErrorToast() {
        return this.errorToast;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Primer getPrimer() {
        return this.primer;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManageItemsSubmitButton)) {
            return false;
        }
        ManageItemsSubmitButton manageItemsSubmitButton = (ManageItemsSubmitButton) other;
        return Intrinsics.m123810e(this.button, manageItemsSubmitButton.button) && Intrinsics.m123810e(this.errorToast, manageItemsSubmitButton.errorToast) && Intrinsics.m123810e(this.primer, manageItemsSubmitButton.primer);
    }

    public int hashCode() {
        return (((this.button.hashCode() * 31) + this.errorToast.hashCode()) * 31) + this.primer.hashCode();
    }

    @NotNull
    public String toString() {
        return "ManageItemsSubmitButton(button=" + this.button + ", errorToast=" + this.errorToast + ", primer=" + this.primer + ")";
    }
}
