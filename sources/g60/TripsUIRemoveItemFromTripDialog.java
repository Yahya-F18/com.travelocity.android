package g60;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import t50.TripsUIDialog;

/* compiled from: TripsUIRemoveItemFromTripDialog.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0018\u001cB/\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0016\u0010\r¨\u0006$"}, m122960d2 = {"Lg60/a2;", "Lma/m0;", "", "", "content", "Lg60/a2$a;", "dialog", "Lg60/a2$b;", "footer", "primary", "<init>", "(Ljava/util/List;Lg60/a2$a;Lg60/a2$b;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Lg60/a2$a;", "b", "()Lg60/a2$a;", PhoneLaunchActivity.TAG, "Lg60/a2$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lg60/a2$b;", "g", "Ljava/lang/String;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: g60.a2, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIRemoveItemFromTripDialog implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> content;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Dialog dialog;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Footer footer;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String primary;

    /* compiled from: TripsUIRemoveItemFromTripDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lg60/a2$a;", "", "", "__typename", "Lt50/j2;", "tripsUIDialog", "<init>", "(Ljava/lang/String;Lt50/j2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/j2;", "()Lt50/j2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: g60.a2$a, reason: from toString */
    public static final /* data */ class Dialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIDialog tripsUIDialog;

        public Dialog(@NotNull String __typename, @NotNull TripsUIDialog tripsUIDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIDialog, "tripsUIDialog");
            this.__typename = __typename;
            this.tripsUIDialog = tripsUIDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIDialog getTripsUIDialog() {
            return this.tripsUIDialog;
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
            return Intrinsics.m123810e(this.__typename, dialog.__typename) && Intrinsics.m123810e(this.tripsUIDialog, dialog.tripsUIDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "Dialog(__typename=" + this.__typename + ", tripsUIDialog=" + this.tripsUIDialog + ")";
        }
    }

    /* compiled from: TripsUIRemoveItemFromTripDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lg60/a2$b;", "", "", "__typename", "Lg60/b2;", "tripsUIRemoveItemFromTripDialogFooter", "<init>", "(Ljava/lang/String;Lg60/b2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lg60/b2;", "()Lg60/b2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: g60.a2$b, reason: from toString */
    public static final /* data */ class Footer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIRemoveItemFromTripDialogFooter tripsUIRemoveItemFromTripDialogFooter;

        public Footer(@NotNull String __typename, @NotNull TripsUIRemoveItemFromTripDialogFooter tripsUIRemoveItemFromTripDialogFooter) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIRemoveItemFromTripDialogFooter, "tripsUIRemoveItemFromTripDialogFooter");
            this.__typename = __typename;
            this.tripsUIRemoveItemFromTripDialogFooter = tripsUIRemoveItemFromTripDialogFooter;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIRemoveItemFromTripDialogFooter getTripsUIRemoveItemFromTripDialogFooter() {
            return this.tripsUIRemoveItemFromTripDialogFooter;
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
            if (!(other instanceof Footer)) {
                return false;
            }
            Footer footer = (Footer) other;
            return Intrinsics.m123810e(this.__typename, footer.__typename) && Intrinsics.m123810e(this.tripsUIRemoveItemFromTripDialogFooter, footer.tripsUIRemoveItemFromTripDialogFooter);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIRemoveItemFromTripDialogFooter.hashCode();
        }

        @NotNull
        public String toString() {
            return "Footer(__typename=" + this.__typename + ", tripsUIRemoveItemFromTripDialogFooter=" + this.tripsUIRemoveItemFromTripDialogFooter + ")";
        }
    }

    public TripsUIRemoveItemFromTripDialog(@NotNull List<String> content, @NotNull Dialog dialog, @NotNull Footer footer, String str) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(footer, "footer");
        this.content = content;
        this.dialog = dialog;
        this.footer = footer;
        this.primary = str;
    }

    @NotNull
    /* renamed from: a */
    public final List<String> m86093a() {
        return this.content;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Dialog getDialog() {
        return this.dialog;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Footer getFooter() {
        return this.footer;
    }

    /* renamed from: d, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIRemoveItemFromTripDialog)) {
            return false;
        }
        TripsUIRemoveItemFromTripDialog tripsUIRemoveItemFromTripDialog = (TripsUIRemoveItemFromTripDialog) other;
        return Intrinsics.m123810e(this.content, tripsUIRemoveItemFromTripDialog.content) && Intrinsics.m123810e(this.dialog, tripsUIRemoveItemFromTripDialog.dialog) && Intrinsics.m123810e(this.footer, tripsUIRemoveItemFromTripDialog.footer) && Intrinsics.m123810e(this.primary, tripsUIRemoveItemFromTripDialog.primary);
    }

    public int hashCode() {
        int iHashCode = ((((this.content.hashCode() * 31) + this.dialog.hashCode()) * 31) + this.footer.hashCode()) * 31;
        String str = this.primary;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "TripsUIRemoveItemFromTripDialog(content=" + this.content + ", dialog=" + this.dialog + ", footer=" + this.footer + ", primary=" + this.primary + ")";
    }
}
