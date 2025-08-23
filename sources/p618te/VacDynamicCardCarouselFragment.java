package p618te;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: VacDynamicCardCarouselFragment.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0019\u001d!B1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u0017\u0010\u000e¨\u0006%"}, m122960d2 = {"Lte/h2;", "Lma/m0;", "Lte/h2$b;", "nextButton", "Lte/h2$c;", "previousButton", "", "Lte/h2$a;", "items", "", "__typename", "<init>", "(Lte/h2$b;Lte/h2$c;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lte/h2$b;", "b", "()Lte/h2$b;", "e", "Lte/h2$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lte/h2$c;", PhoneLaunchActivity.TAG, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "g", "Ljava/lang/String;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: te.h2, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class VacDynamicCardCarouselFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final NextButton nextButton;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final PreviousButton previousButton;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Item> items;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* compiled from: VacDynamicCardCarouselFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/h2$a;", "", "", "__typename", "Lte/v5;", "virtualAgentControlDynamicCardItemFragment", "<init>", "(Ljava/lang/String;Lte/v5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lte/v5;", "()Lte/v5;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.h2$a, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final VirtualAgentControlDynamicCardItemFragment virtualAgentControlDynamicCardItemFragment;

        public Item(@NotNull String __typename, VirtualAgentControlDynamicCardItemFragment virtualAgentControlDynamicCardItemFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.virtualAgentControlDynamicCardItemFragment = virtualAgentControlDynamicCardItemFragment;
        }

        /* renamed from: a, reason: from getter */
        public final VirtualAgentControlDynamicCardItemFragment getVirtualAgentControlDynamicCardItemFragment() {
            return this.virtualAgentControlDynamicCardItemFragment;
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
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.m123810e(this.__typename, item.__typename) && Intrinsics.m123810e(this.virtualAgentControlDynamicCardItemFragment, item.virtualAgentControlDynamicCardItemFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            VirtualAgentControlDynamicCardItemFragment virtualAgentControlDynamicCardItemFragment = this.virtualAgentControlDynamicCardItemFragment;
            return iHashCode + (virtualAgentControlDynamicCardItemFragment == null ? 0 : virtualAgentControlDynamicCardItemFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "Item(__typename=" + this.__typename + ", virtualAgentControlDynamicCardItemFragment=" + this.virtualAgentControlDynamicCardItemFragment + ")";
        }
    }

    /* compiled from: VacDynamicCardCarouselFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/h2$b;", "", "", "__typename", "Lte/c;", "chatEGDSButtonFragment", "<init>", "(Ljava/lang/String;Lte/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lte/c;", "()Lte/c;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.h2$b, reason: from toString */
    public static final /* data */ class NextButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ChatEGDSButtonFragment chatEGDSButtonFragment;

        public NextButton(@NotNull String __typename, @NotNull ChatEGDSButtonFragment chatEGDSButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(chatEGDSButtonFragment, "chatEGDSButtonFragment");
            this.__typename = __typename;
            this.chatEGDSButtonFragment = chatEGDSButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ChatEGDSButtonFragment getChatEGDSButtonFragment() {
            return this.chatEGDSButtonFragment;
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
            if (!(other instanceof NextButton)) {
                return false;
            }
            NextButton nextButton = (NextButton) other;
            return Intrinsics.m123810e(this.__typename, nextButton.__typename) && Intrinsics.m123810e(this.chatEGDSButtonFragment, nextButton.chatEGDSButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.chatEGDSButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "NextButton(__typename=" + this.__typename + ", chatEGDSButtonFragment=" + this.chatEGDSButtonFragment + ")";
        }
    }

    /* compiled from: VacDynamicCardCarouselFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/h2$c;", "", "", "__typename", "Lte/c;", "chatEGDSButtonFragment", "<init>", "(Ljava/lang/String;Lte/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lte/c;", "()Lte/c;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.h2$c, reason: from toString */
    public static final /* data */ class PreviousButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ChatEGDSButtonFragment chatEGDSButtonFragment;

        public PreviousButton(@NotNull String __typename, @NotNull ChatEGDSButtonFragment chatEGDSButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(chatEGDSButtonFragment, "chatEGDSButtonFragment");
            this.__typename = __typename;
            this.chatEGDSButtonFragment = chatEGDSButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ChatEGDSButtonFragment getChatEGDSButtonFragment() {
            return this.chatEGDSButtonFragment;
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
            if (!(other instanceof PreviousButton)) {
                return false;
            }
            PreviousButton previousButton = (PreviousButton) other;
            return Intrinsics.m123810e(this.__typename, previousButton.__typename) && Intrinsics.m123810e(this.chatEGDSButtonFragment, previousButton.chatEGDSButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.chatEGDSButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "PreviousButton(__typename=" + this.__typename + ", chatEGDSButtonFragment=" + this.chatEGDSButtonFragment + ")";
        }
    }

    public VacDynamicCardCarouselFragment(NextButton nextButton, PreviousButton previousButton, @NotNull List<Item> items, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.nextButton = nextButton;
        this.previousButton = previousButton;
        this.items = items;
        this.__typename = __typename;
    }

    @NotNull
    /* renamed from: a */
    public final List<Item> m225633a() {
        return this.items;
    }

    /* renamed from: b, reason: from getter */
    public final NextButton getNextButton() {
        return this.nextButton;
    }

    /* renamed from: c, reason: from getter */
    public final PreviousButton getPreviousButton() {
        return this.previousButton;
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
        if (!(other instanceof VacDynamicCardCarouselFragment)) {
            return false;
        }
        VacDynamicCardCarouselFragment vacDynamicCardCarouselFragment = (VacDynamicCardCarouselFragment) other;
        return Intrinsics.m123810e(this.nextButton, vacDynamicCardCarouselFragment.nextButton) && Intrinsics.m123810e(this.previousButton, vacDynamicCardCarouselFragment.previousButton) && Intrinsics.m123810e(this.items, vacDynamicCardCarouselFragment.items) && Intrinsics.m123810e(this.__typename, vacDynamicCardCarouselFragment.__typename);
    }

    public int hashCode() {
        NextButton nextButton = this.nextButton;
        int iHashCode = (nextButton == null ? 0 : nextButton.hashCode()) * 31;
        PreviousButton previousButton = this.previousButton;
        return ((((iHashCode + (previousButton != null ? previousButton.hashCode() : 0)) * 31) + this.items.hashCode()) * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "VacDynamicCardCarouselFragment(nextButton=" + this.nextButton + ", previousButton=" + this.previousButton + ", items=" + this.items + ", __typename=" + this.__typename + ")";
    }
}
