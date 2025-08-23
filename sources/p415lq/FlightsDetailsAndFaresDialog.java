package p415lq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.j31;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsDetailsAndFaresDialog.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u0018\u001c B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0016\u0010\r¨\u0006$"}, m122960d2 = {"Llq/p4;", "Lma/m0;", "Llq/p4$a;", "dialog", "Lmd0/j31;", "dialogId", "Llq/p4$b;", "displayAnalytics", "", "dynamicDialogId", "<init>", "(Llq/p4$a;Lmd0/j31;Llq/p4$b;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Llq/p4$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Llq/p4$a;", "e", "Lmd0/j31;", "b", "()Lmd0/j31;", PhoneLaunchActivity.TAG, "Llq/p4$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Llq/p4$b;", "g", "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.p4, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsDetailsAndFaresDialog implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Dialog dialog;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final j31 dialogId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final DisplayAnalytics displayAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String dynamicDialogId;

    /* compiled from: FlightsDetailsAndFaresDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/p4$a;", "", "", "__typename", "Llq/p4$c;", "onEGDSDialog", "<init>", "(Ljava/lang/String;Llq/p4$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/p4$c;", "()Llq/p4$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.p4$a, reason: from toString */
    public static final /* data */ class Dialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnEGDSDialog onEGDSDialog;

        public Dialog(@NotNull String __typename, @NotNull OnEGDSDialog onEGDSDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onEGDSDialog, "onEGDSDialog");
            this.__typename = __typename;
            this.onEGDSDialog = onEGDSDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnEGDSDialog getOnEGDSDialog() {
            return this.onEGDSDialog;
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
            return Intrinsics.m123810e(this.__typename, dialog.__typename) && Intrinsics.m123810e(this.onEGDSDialog, dialog.onEGDSDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onEGDSDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "Dialog(__typename=" + this.__typename + ", onEGDSDialog=" + this.onEGDSDialog + ")";
        }
    }

    /* compiled from: FlightsDetailsAndFaresDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/p4$b;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.p4$b, reason: from toString */
    public static final /* data */ class DisplayAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public DisplayAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof DisplayAnalytics)) {
                return false;
            }
            DisplayAnalytics displayAnalytics = (DisplayAnalytics) other;
            return Intrinsics.m123810e(this.__typename, displayAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, displayAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: FlightsDetailsAndFaresDialog.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/p4$c;", "", "", "__typename", "Llq/l4;", "flightsDetailEGDSFullScreenDialog", "<init>", "(Ljava/lang/String;Llq/l4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/l4;", "()Llq/l4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.p4$c, reason: from toString */
    public static final /* data */ class OnEGDSDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FlightsDetailEGDSFullScreenDialog flightsDetailEGDSFullScreenDialog;

        public OnEGDSDialog(@NotNull String __typename, FlightsDetailEGDSFullScreenDialog flightsDetailEGDSFullScreenDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.flightsDetailEGDSFullScreenDialog = flightsDetailEGDSFullScreenDialog;
        }

        /* renamed from: a, reason: from getter */
        public final FlightsDetailEGDSFullScreenDialog getFlightsDetailEGDSFullScreenDialog() {
            return this.flightsDetailEGDSFullScreenDialog;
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
            if (!(other instanceof OnEGDSDialog)) {
                return false;
            }
            OnEGDSDialog onEGDSDialog = (OnEGDSDialog) other;
            return Intrinsics.m123810e(this.__typename, onEGDSDialog.__typename) && Intrinsics.m123810e(this.flightsDetailEGDSFullScreenDialog, onEGDSDialog.flightsDetailEGDSFullScreenDialog);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            FlightsDetailEGDSFullScreenDialog flightsDetailEGDSFullScreenDialog = this.flightsDetailEGDSFullScreenDialog;
            return iHashCode + (flightsDetailEGDSFullScreenDialog == null ? 0 : flightsDetailEGDSFullScreenDialog.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnEGDSDialog(__typename=" + this.__typename + ", flightsDetailEGDSFullScreenDialog=" + this.flightsDetailEGDSFullScreenDialog + ")";
        }
    }

    public FlightsDetailsAndFaresDialog(@NotNull Dialog dialog, @NotNull j31 dialogId, DisplayAnalytics displayAnalytics, String str) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(dialogId, "dialogId");
        this.dialog = dialog;
        this.dialogId = dialogId;
        this.displayAnalytics = displayAnalytics;
        this.dynamicDialogId = str;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Dialog getDialog() {
        return this.dialog;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final j31 getDialogId() {
        return this.dialogId;
    }

    /* renamed from: c, reason: from getter */
    public final DisplayAnalytics getDisplayAnalytics() {
        return this.displayAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final String getDynamicDialogId() {
        return this.dynamicDialogId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsDetailsAndFaresDialog)) {
            return false;
        }
        FlightsDetailsAndFaresDialog flightsDetailsAndFaresDialog = (FlightsDetailsAndFaresDialog) other;
        return Intrinsics.m123810e(this.dialog, flightsDetailsAndFaresDialog.dialog) && this.dialogId == flightsDetailsAndFaresDialog.dialogId && Intrinsics.m123810e(this.displayAnalytics, flightsDetailsAndFaresDialog.displayAnalytics) && Intrinsics.m123810e(this.dynamicDialogId, flightsDetailsAndFaresDialog.dynamicDialogId);
    }

    public int hashCode() {
        int iHashCode = ((this.dialog.hashCode() * 31) + this.dialogId.hashCode()) * 31;
        DisplayAnalytics displayAnalytics = this.displayAnalytics;
        int iHashCode2 = (iHashCode + (displayAnalytics == null ? 0 : displayAnalytics.hashCode())) * 31;
        String str = this.dynamicDialogId;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsDetailsAndFaresDialog(dialog=" + this.dialog + ", dialogId=" + this.dialogId + ", displayAnalytics=" + this.displayAnalytics + ", dynamicDialogId=" + this.dynamicDialogId + ")";
    }
}
