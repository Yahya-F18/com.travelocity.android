package p415lq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsFullScreenDialog;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSDialogFragment.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001aB-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Llq/h0;", "Lma/m0;", "", "__typename", "Llq/h0$a;", "closeAnalytics", "Llq/b0;", "eGDSActionDialogFragment", "Lge/v3;", "egdsFullScreenDialog", "<init>", "(Ljava/lang/String;Llq/h0$a;Llq/b0;Lge/v3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Llq/h0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Llq/h0$a;", PhoneLaunchActivity.TAG, "Llq/b0;", "b", "()Llq/b0;", "g", "Lge/v3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lge/v3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.h0, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class EGDSDialogFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final CloseAnalytics closeAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final EGDSActionDialogFragment eGDSActionDialogFragment;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final EgdsFullScreenDialog egdsFullScreenDialog;

    /* compiled from: EGDSDialogFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/h0$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.h0$a, reason: from toString */
    public static final /* data */ class CloseAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public CloseAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof CloseAnalytics)) {
                return false;
            }
            CloseAnalytics closeAnalytics = (CloseAnalytics) other;
            return Intrinsics.m123810e(this.__typename, closeAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, closeAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "CloseAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    public EGDSDialogFragment(@NotNull String __typename, CloseAnalytics closeAnalytics, EGDSActionDialogFragment eGDSActionDialogFragment, EgdsFullScreenDialog egdsFullScreenDialog) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.closeAnalytics = closeAnalytics;
        this.eGDSActionDialogFragment = eGDSActionDialogFragment;
        this.egdsFullScreenDialog = egdsFullScreenDialog;
    }

    /* renamed from: a, reason: from getter */
    public final CloseAnalytics getCloseAnalytics() {
        return this.closeAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final EGDSActionDialogFragment getEGDSActionDialogFragment() {
        return this.eGDSActionDialogFragment;
    }

    /* renamed from: c, reason: from getter */
    public final EgdsFullScreenDialog getEgdsFullScreenDialog() {
        return this.egdsFullScreenDialog;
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
        if (!(other instanceof EGDSDialogFragment)) {
            return false;
        }
        EGDSDialogFragment eGDSDialogFragment = (EGDSDialogFragment) other;
        return Intrinsics.m123810e(this.__typename, eGDSDialogFragment.__typename) && Intrinsics.m123810e(this.closeAnalytics, eGDSDialogFragment.closeAnalytics) && Intrinsics.m123810e(this.eGDSActionDialogFragment, eGDSDialogFragment.eGDSActionDialogFragment) && Intrinsics.m123810e(this.egdsFullScreenDialog, eGDSDialogFragment.egdsFullScreenDialog);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        CloseAnalytics closeAnalytics = this.closeAnalytics;
        int iHashCode2 = (iHashCode + (closeAnalytics == null ? 0 : closeAnalytics.hashCode())) * 31;
        EGDSActionDialogFragment eGDSActionDialogFragment = this.eGDSActionDialogFragment;
        int iHashCode3 = (iHashCode2 + (eGDSActionDialogFragment == null ? 0 : eGDSActionDialogFragment.hashCode())) * 31;
        EgdsFullScreenDialog egdsFullScreenDialog = this.egdsFullScreenDialog;
        return iHashCode3 + (egdsFullScreenDialog != null ? egdsFullScreenDialog.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGDSDialogFragment(__typename=" + this.__typename + ", closeAnalytics=" + this.closeAnalytics + ", eGDSActionDialogFragment=" + this.eGDSActionDialogFragment + ", egdsFullScreenDialog=" + this.egdsFullScreenDialog + ")";
    }
}
