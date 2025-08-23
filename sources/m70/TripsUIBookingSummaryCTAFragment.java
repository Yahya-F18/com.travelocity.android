package m70;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import t50.TripsUIButton;
import t50.TripsUIOpenMenuFragment;

/* compiled from: TripsUIBookingSummaryCTAFragment.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0015\u0019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lm70/n;", "Lma/m0;", "Lm70/n$b;", "button", "Lm70/n$a;", "action", "<init>", "(Lm70/n$b;Lm70/n$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lm70/n$b;", "b", "()Lm70/n$b;", "e", "Lm70/n$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lm70/n$a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m70.n, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIBookingSummaryCTAFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Button button;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Action action;

    /* compiled from: TripsUIBookingSummaryCTAFragment.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u0015\u0010\u001f¨\u0006 "}, m122960d2 = {"Lm70/n$a;", "", "", "__typename", "Lke/s3;", "uiLinkAction", "Lm70/q0;", "tripsUIOpenSheetActionFragment", "Lt50/n3;", "tripsUIOpenMenuFragment", "<init>", "(Ljava/lang/String;Lke/s3;Lm70/q0;Lt50/n3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lke/s3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lke/s3;", "Lm70/q0;", "()Lm70/q0;", "Lt50/n3;", "()Lt50/n3;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m70.n$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UiLinkAction uiLinkAction;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final TripsUIOpenSheetActionFragment tripsUIOpenSheetActionFragment;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final TripsUIOpenMenuFragment tripsUIOpenMenuFragment;

        public Action(@NotNull String __typename, UiLinkAction uiLinkAction, TripsUIOpenSheetActionFragment tripsUIOpenSheetActionFragment, TripsUIOpenMenuFragment tripsUIOpenMenuFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.uiLinkAction = uiLinkAction;
            this.tripsUIOpenSheetActionFragment = tripsUIOpenSheetActionFragment;
            this.tripsUIOpenMenuFragment = tripsUIOpenMenuFragment;
        }

        /* renamed from: a, reason: from getter */
        public final TripsUIOpenMenuFragment getTripsUIOpenMenuFragment() {
            return this.tripsUIOpenMenuFragment;
        }

        /* renamed from: b, reason: from getter */
        public final TripsUIOpenSheetActionFragment getTripsUIOpenSheetActionFragment() {
            return this.tripsUIOpenSheetActionFragment;
        }

        /* renamed from: c, reason: from getter */
        public final UiLinkAction getUiLinkAction() {
            return this.uiLinkAction;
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
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.uiLinkAction, action.uiLinkAction) && Intrinsics.m123810e(this.tripsUIOpenSheetActionFragment, action.tripsUIOpenSheetActionFragment) && Intrinsics.m123810e(this.tripsUIOpenMenuFragment, action.tripsUIOpenMenuFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UiLinkAction uiLinkAction = this.uiLinkAction;
            int iHashCode2 = (iHashCode + (uiLinkAction == null ? 0 : uiLinkAction.hashCode())) * 31;
            TripsUIOpenSheetActionFragment tripsUIOpenSheetActionFragment = this.tripsUIOpenSheetActionFragment;
            int iHashCode3 = (iHashCode2 + (tripsUIOpenSheetActionFragment == null ? 0 : tripsUIOpenSheetActionFragment.hashCode())) * 31;
            TripsUIOpenMenuFragment tripsUIOpenMenuFragment = this.tripsUIOpenMenuFragment;
            return iHashCode3 + (tripsUIOpenMenuFragment != null ? tripsUIOpenMenuFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", uiLinkAction=" + this.uiLinkAction + ", tripsUIOpenSheetActionFragment=" + this.tripsUIOpenSheetActionFragment + ", tripsUIOpenMenuFragment=" + this.tripsUIOpenMenuFragment + ")";
        }
    }

    /* compiled from: TripsUIBookingSummaryCTAFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lm70/n$b;", "", "", "__typename", "Lt50/c1;", "tripsUIButton", "<init>", "(Ljava/lang/String;Lt50/c1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/c1;", "()Lt50/c1;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m70.n$b, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIButton tripsUIButton;

        public Button(@NotNull String __typename, @NotNull TripsUIButton tripsUIButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIButton, "tripsUIButton");
            this.__typename = __typename;
            this.tripsUIButton = tripsUIButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIButton getTripsUIButton() {
            return this.tripsUIButton;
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
            if (!(other instanceof Button)) {
                return false;
            }
            Button button = (Button) other;
            return Intrinsics.m123810e(this.__typename, button.__typename) && Intrinsics.m123810e(this.tripsUIButton, button.tripsUIButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "Button(__typename=" + this.__typename + ", tripsUIButton=" + this.tripsUIButton + ")";
        }
    }

    public TripsUIBookingSummaryCTAFragment(@NotNull Button button, @NotNull Action action) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(action, "action");
        this.button = button;
        this.action = action;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Button getButton() {
        return this.button;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIBookingSummaryCTAFragment)) {
            return false;
        }
        TripsUIBookingSummaryCTAFragment tripsUIBookingSummaryCTAFragment = (TripsUIBookingSummaryCTAFragment) other;
        return Intrinsics.m123810e(this.button, tripsUIBookingSummaryCTAFragment.button) && Intrinsics.m123810e(this.action, tripsUIBookingSummaryCTAFragment.action);
    }

    public int hashCode() {
        return (this.button.hashCode() * 31) + this.action.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUIBookingSummaryCTAFragment(button=" + this.button + ", action=" + this.action + ")";
    }
}
