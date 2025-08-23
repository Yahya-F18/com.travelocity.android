package r40;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;

/* compiled from: TripsUIAttachSavingsSheetContentHeader.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0019\u001d!B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000eR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0017\u0010$¨\u0006%"}, m122960d2 = {"Lr40/k;", "Lma/m0;", "Lr40/k$a;", "button", "Lr40/k$b;", "graphic", "", "primary", "", "Lr40/k$c;", "secondaries", "<init>", "(Lr40/k$a;Lr40/k$b;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lr40/k$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lr40/k$a;", "e", "Lr40/k$b;", "b", "()Lr40/k$b;", PhoneLaunchActivity.TAG, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Ljava/util/List;", "()Ljava/util/List;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: r40.k, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIAttachSavingsSheetContentHeader implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Button button;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Graphic graphic;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primary;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Secondary> secondaries;

    /* compiled from: TripsUIAttachSavingsSheetContentHeader.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lr40/k$a;", "", "", "__typename", "Lr40/c0;", "tripsUIExternalLinkPrimaryButton", "<init>", "(Ljava/lang/String;Lr40/c0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lr40/c0;", "()Lr40/c0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: r40.k$a, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIExternalLinkPrimaryButton tripsUIExternalLinkPrimaryButton;

        public Button(@NotNull String __typename, @NotNull TripsUIExternalLinkPrimaryButton tripsUIExternalLinkPrimaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIExternalLinkPrimaryButton, "tripsUIExternalLinkPrimaryButton");
            this.__typename = __typename;
            this.tripsUIExternalLinkPrimaryButton = tripsUIExternalLinkPrimaryButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIExternalLinkPrimaryButton getTripsUIExternalLinkPrimaryButton() {
            return this.tripsUIExternalLinkPrimaryButton;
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
            return Intrinsics.m123810e(this.__typename, button.__typename) && Intrinsics.m123810e(this.tripsUIExternalLinkPrimaryButton, button.tripsUIExternalLinkPrimaryButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIExternalLinkPrimaryButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "Button(__typename=" + this.__typename + ", tripsUIExternalLinkPrimaryButton=" + this.tripsUIExternalLinkPrimaryButton + ")";
        }
    }

    /* compiled from: TripsUIAttachSavingsSheetContentHeader.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lr40/k$b;", "", "", "__typename", "Llq/fi;", "uIGraphicFragment", "<init>", "(Ljava/lang/String;Llq/fi;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/fi;", "()Llq/fi;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: r40.k$b, reason: from toString */
    public static final /* data */ class Graphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UIGraphicFragment uIGraphicFragment;

        public Graphic(@NotNull String __typename, @NotNull UIGraphicFragment uIGraphicFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uIGraphicFragment, "uIGraphicFragment");
            this.__typename = __typename;
            this.uIGraphicFragment = uIGraphicFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UIGraphicFragment getUIGraphicFragment() {
            return this.uIGraphicFragment;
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
            if (!(other instanceof Graphic)) {
                return false;
            }
            Graphic graphic = (Graphic) other;
            return Intrinsics.m123810e(this.__typename, graphic.__typename) && Intrinsics.m123810e(this.uIGraphicFragment, graphic.uIGraphicFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uIGraphicFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Graphic(__typename=" + this.__typename + ", uIGraphicFragment=" + this.uIGraphicFragment + ")";
        }
    }

    /* compiled from: TripsUIAttachSavingsSheetContentHeader.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lr40/k$c;", "", "", "__typename", "Lr40/d;", "tripsUIAttachSavingsMessages", "<init>", "(Ljava/lang/String;Lr40/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lr40/d;", "()Lr40/d;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: r40.k$c, reason: from toString */
    public static final /* data */ class Secondary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIAttachSavingsMessages tripsUIAttachSavingsMessages;

        public Secondary(@NotNull String __typename, @NotNull TripsUIAttachSavingsMessages tripsUIAttachSavingsMessages) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIAttachSavingsMessages, "tripsUIAttachSavingsMessages");
            this.__typename = __typename;
            this.tripsUIAttachSavingsMessages = tripsUIAttachSavingsMessages;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIAttachSavingsMessages getTripsUIAttachSavingsMessages() {
            return this.tripsUIAttachSavingsMessages;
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
            if (!(other instanceof Secondary)) {
                return false;
            }
            Secondary secondary = (Secondary) other;
            return Intrinsics.m123810e(this.__typename, secondary.__typename) && Intrinsics.m123810e(this.tripsUIAttachSavingsMessages, secondary.tripsUIAttachSavingsMessages);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIAttachSavingsMessages.hashCode();
        }

        @NotNull
        public String toString() {
            return "Secondary(__typename=" + this.__typename + ", tripsUIAttachSavingsMessages=" + this.tripsUIAttachSavingsMessages + ")";
        }
    }

    public TripsUIAttachSavingsSheetContentHeader(Button button, @NotNull Graphic graphic, @NotNull String primary, @NotNull List<Secondary> secondaries) {
        Intrinsics.checkNotNullParameter(graphic, "graphic");
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        this.button = button;
        this.graphic = graphic;
        this.primary = primary;
        this.secondaries = secondaries;
    }

    /* renamed from: a, reason: from getter */
    public final Button getButton() {
        return this.button;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Graphic getGraphic() {
        return this.graphic;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    /* renamed from: d */
    public final List<Secondary> m198154d() {
        return this.secondaries;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIAttachSavingsSheetContentHeader)) {
            return false;
        }
        TripsUIAttachSavingsSheetContentHeader tripsUIAttachSavingsSheetContentHeader = (TripsUIAttachSavingsSheetContentHeader) other;
        return Intrinsics.m123810e(this.button, tripsUIAttachSavingsSheetContentHeader.button) && Intrinsics.m123810e(this.graphic, tripsUIAttachSavingsSheetContentHeader.graphic) && Intrinsics.m123810e(this.primary, tripsUIAttachSavingsSheetContentHeader.primary) && Intrinsics.m123810e(this.secondaries, tripsUIAttachSavingsSheetContentHeader.secondaries);
    }

    public int hashCode() {
        Button button = this.button;
        return ((((((button == null ? 0 : button.hashCode()) * 31) + this.graphic.hashCode()) * 31) + this.primary.hashCode()) * 31) + this.secondaries.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUIAttachSavingsSheetContentHeader(button=" + this.button + ", graphic=" + this.graphic + ", primary=" + this.primary + ", secondaries=" + this.secondaries + ")";
    }
}
