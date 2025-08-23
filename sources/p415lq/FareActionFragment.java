package p415lq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.cx0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FareActionFragment.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u001a\u001e\"B1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u0018\u0010&¨\u0006'"}, m122960d2 = {"Llq/h1;", "Lma/m0;", "Llq/h1$c;", "downgradeDialog", "Llq/h1$b;", "dialogTrigger", "Llq/h1$a;", "action", "", "Lmd0/cx0;", "states", "<init>", "(Llq/h1$c;Llq/h1$b;Llq/h1$a;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Llq/h1$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Llq/h1$c;", "e", "Llq/h1$b;", "b", "()Llq/h1$b;", PhoneLaunchActivity.TAG, "Llq/h1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Llq/h1$a;", "g", "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.h1, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FareActionFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final DowngradeDialog downgradeDialog;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final DialogTrigger dialogTrigger;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Action action;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<cx0> states;

    /* compiled from: FareActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/h1$a;", "", "", "__typename", "Llq/q1;", "flightsActionButtonFragment", "<init>", "(Ljava/lang/String;Llq/q1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/q1;", "()Llq/q1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.h1$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsActionButtonFragment flightsActionButtonFragment;

        public Action(@NotNull String __typename, @NotNull FlightsActionButtonFragment flightsActionButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsActionButtonFragment, "flightsActionButtonFragment");
            this.__typename = __typename;
            this.flightsActionButtonFragment = flightsActionButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsActionButtonFragment getFlightsActionButtonFragment() {
            return this.flightsActionButtonFragment;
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
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.flightsActionButtonFragment, action.flightsActionButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsActionButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", flightsActionButtonFragment=" + this.flightsActionButtonFragment + ")";
        }
    }

    /* compiled from: FareActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/h1$b;", "", "", "__typename", "Llq/j5;", "flightsDialogTriggerFragment", "<init>", "(Ljava/lang/String;Llq/j5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/j5;", "()Llq/j5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.h1$b, reason: from toString */
    public static final /* data */ class DialogTrigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsDialogTriggerFragment flightsDialogTriggerFragment;

        public DialogTrigger(@NotNull String __typename, @NotNull FlightsDialogTriggerFragment flightsDialogTriggerFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsDialogTriggerFragment, "flightsDialogTriggerFragment");
            this.__typename = __typename;
            this.flightsDialogTriggerFragment = flightsDialogTriggerFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsDialogTriggerFragment getFlightsDialogTriggerFragment() {
            return this.flightsDialogTriggerFragment;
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
            if (!(other instanceof DialogTrigger)) {
                return false;
            }
            DialogTrigger dialogTrigger = (DialogTrigger) other;
            return Intrinsics.m123810e(this.__typename, dialogTrigger.__typename) && Intrinsics.m123810e(this.flightsDialogTriggerFragment, dialogTrigger.flightsDialogTriggerFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsDialogTriggerFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "DialogTrigger(__typename=" + this.__typename + ", flightsDialogTriggerFragment=" + this.flightsDialogTriggerFragment + ")";
        }
    }

    /* compiled from: FareActionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/h1$c;", "", "", "__typename", "Llq/a5;", "flightsDialogFragment", "<init>", "(Ljava/lang/String;Llq/a5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/a5;", "()Llq/a5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.h1$c, reason: from toString */
    public static final /* data */ class DowngradeDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsDialogFragment flightsDialogFragment;

        public DowngradeDialog(@NotNull String __typename, @NotNull FlightsDialogFragment flightsDialogFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsDialogFragment, "flightsDialogFragment");
            this.__typename = __typename;
            this.flightsDialogFragment = flightsDialogFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsDialogFragment getFlightsDialogFragment() {
            return this.flightsDialogFragment;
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
            if (!(other instanceof DowngradeDialog)) {
                return false;
            }
            DowngradeDialog downgradeDialog = (DowngradeDialog) other;
            return Intrinsics.m123810e(this.__typename, downgradeDialog.__typename) && Intrinsics.m123810e(this.flightsDialogFragment, downgradeDialog.flightsDialogFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsDialogFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "DowngradeDialog(__typename=" + this.__typename + ", flightsDialogFragment=" + this.flightsDialogFragment + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FareActionFragment(DowngradeDialog downgradeDialog, DialogTrigger dialogTrigger, @NotNull Action action, @NotNull List<? extends cx0> states) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(states, "states");
        this.downgradeDialog = downgradeDialog;
        this.dialogTrigger = dialogTrigger;
        this.action = action;
        this.states = states;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    /* renamed from: b, reason: from getter */
    public final DialogTrigger getDialogTrigger() {
        return this.dialogTrigger;
    }

    /* renamed from: c, reason: from getter */
    public final DowngradeDialog getDowngradeDialog() {
        return this.downgradeDialog;
    }

    @NotNull
    /* renamed from: d */
    public final List<cx0> m140790d() {
        return this.states;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FareActionFragment)) {
            return false;
        }
        FareActionFragment fareActionFragment = (FareActionFragment) other;
        return Intrinsics.m123810e(this.downgradeDialog, fareActionFragment.downgradeDialog) && Intrinsics.m123810e(this.dialogTrigger, fareActionFragment.dialogTrigger) && Intrinsics.m123810e(this.action, fareActionFragment.action) && Intrinsics.m123810e(this.states, fareActionFragment.states);
    }

    public int hashCode() {
        DowngradeDialog downgradeDialog = this.downgradeDialog;
        int iHashCode = (downgradeDialog == null ? 0 : downgradeDialog.hashCode()) * 31;
        DialogTrigger dialogTrigger = this.dialogTrigger;
        return ((((iHashCode + (dialogTrigger != null ? dialogTrigger.hashCode() : 0)) * 31) + this.action.hashCode()) * 31) + this.states.hashCode();
    }

    @NotNull
    public String toString() {
        return "FareActionFragment(downgradeDialog=" + this.downgradeDialog + ", dialogTrigger=" + this.dialogTrigger + ", action=" + this.action + ", states=" + this.states + ")";
    }
}
