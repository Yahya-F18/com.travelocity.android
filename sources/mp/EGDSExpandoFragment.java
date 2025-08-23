package mp;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsExpandoLinkFragment;
import ge.EgdsExpandoListItemFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.EGDSExpandoPeekFragment;

/* compiled from: EGDSExpandoFragment.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001a\u001e\"B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lmp/c0;", "Lma/m0;", "", "__typename", "Lmp/c0$c;", "onEGDSExpandoPeek", "Lmp/c0$b;", "onEGDSExpandoListItem", "Lmp/c0$a;", "onEGDSExpandoLink", "<init>", "(Ljava/lang/String;Lmp/c0$c;Lmp/c0$b;Lmp/c0$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lmp/c0$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmp/c0$c;", PhoneLaunchActivity.TAG, "Lmp/c0$b;", "b", "()Lmp/c0$b;", "g", "Lmp/c0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmp/c0$a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mp.c0, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class EGDSExpandoFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final OnEGDSExpandoPeek onEGDSExpandoPeek;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final OnEGDSExpandoListItem onEGDSExpandoListItem;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final OnEGDSExpandoLink onEGDSExpandoLink;

    /* compiled from: EGDSExpandoFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/c0$a;", "", "", "__typename", "Lge/e3;", "egdsExpandoLinkFragment", "<init>", "(Ljava/lang/String;Lge/e3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/e3;", "()Lge/e3;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.c0$a, reason: from toString */
    public static final /* data */ class OnEGDSExpandoLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsExpandoLinkFragment egdsExpandoLinkFragment;

        public OnEGDSExpandoLink(@NotNull String __typename, @NotNull EgdsExpandoLinkFragment egdsExpandoLinkFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsExpandoLinkFragment, "egdsExpandoLinkFragment");
            this.__typename = __typename;
            this.egdsExpandoLinkFragment = egdsExpandoLinkFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsExpandoLinkFragment getEgdsExpandoLinkFragment() {
            return this.egdsExpandoLinkFragment;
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
            if (!(other instanceof OnEGDSExpandoLink)) {
                return false;
            }
            OnEGDSExpandoLink onEGDSExpandoLink = (OnEGDSExpandoLink) other;
            return Intrinsics.m123810e(this.__typename, onEGDSExpandoLink.__typename) && Intrinsics.m123810e(this.egdsExpandoLinkFragment, onEGDSExpandoLink.egdsExpandoLinkFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsExpandoLinkFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSExpandoLink(__typename=" + this.__typename + ", egdsExpandoLinkFragment=" + this.egdsExpandoLinkFragment + ")";
        }
    }

    /* compiled from: EGDSExpandoFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/c0$b;", "", "", "__typename", "Lge/i3;", "egdsExpandoListItemFragment", "<init>", "(Ljava/lang/String;Lge/i3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/i3;", "()Lge/i3;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.c0$b, reason: from toString */
    public static final /* data */ class OnEGDSExpandoListItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsExpandoListItemFragment egdsExpandoListItemFragment;

        public OnEGDSExpandoListItem(@NotNull String __typename, @NotNull EgdsExpandoListItemFragment egdsExpandoListItemFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsExpandoListItemFragment, "egdsExpandoListItemFragment");
            this.__typename = __typename;
            this.egdsExpandoListItemFragment = egdsExpandoListItemFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsExpandoListItemFragment getEgdsExpandoListItemFragment() {
            return this.egdsExpandoListItemFragment;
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
            if (!(other instanceof OnEGDSExpandoListItem)) {
                return false;
            }
            OnEGDSExpandoListItem onEGDSExpandoListItem = (OnEGDSExpandoListItem) other;
            return Intrinsics.m123810e(this.__typename, onEGDSExpandoListItem.__typename) && Intrinsics.m123810e(this.egdsExpandoListItemFragment, onEGDSExpandoListItem.egdsExpandoListItemFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsExpandoListItemFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSExpandoListItem(__typename=" + this.__typename + ", egdsExpandoListItemFragment=" + this.egdsExpandoListItemFragment + ")";
        }
    }

    /* compiled from: EGDSExpandoFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/c0$c;", "", "", "__typename", "Llq/o0;", "eGDSExpandoPeekFragment", "<init>", "(Ljava/lang/String;Llq/o0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/o0;", "()Llq/o0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.c0$c, reason: from toString */
    public static final /* data */ class OnEGDSExpandoPeek {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSExpandoPeekFragment eGDSExpandoPeekFragment;

        public OnEGDSExpandoPeek(@NotNull String __typename, @NotNull EGDSExpandoPeekFragment eGDSExpandoPeekFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSExpandoPeekFragment, "eGDSExpandoPeekFragment");
            this.__typename = __typename;
            this.eGDSExpandoPeekFragment = eGDSExpandoPeekFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSExpandoPeekFragment getEGDSExpandoPeekFragment() {
            return this.eGDSExpandoPeekFragment;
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
            if (!(other instanceof OnEGDSExpandoPeek)) {
                return false;
            }
            OnEGDSExpandoPeek onEGDSExpandoPeek = (OnEGDSExpandoPeek) other;
            return Intrinsics.m123810e(this.__typename, onEGDSExpandoPeek.__typename) && Intrinsics.m123810e(this.eGDSExpandoPeekFragment, onEGDSExpandoPeek.eGDSExpandoPeekFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSExpandoPeekFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSExpandoPeek(__typename=" + this.__typename + ", eGDSExpandoPeekFragment=" + this.eGDSExpandoPeekFragment + ")";
        }
    }

    public EGDSExpandoFragment(@NotNull String __typename, OnEGDSExpandoPeek onEGDSExpandoPeek, OnEGDSExpandoListItem onEGDSExpandoListItem, OnEGDSExpandoLink onEGDSExpandoLink) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.onEGDSExpandoPeek = onEGDSExpandoPeek;
        this.onEGDSExpandoListItem = onEGDSExpandoListItem;
        this.onEGDSExpandoLink = onEGDSExpandoLink;
    }

    /* renamed from: a, reason: from getter */
    public final OnEGDSExpandoLink getOnEGDSExpandoLink() {
        return this.onEGDSExpandoLink;
    }

    /* renamed from: b, reason: from getter */
    public final OnEGDSExpandoListItem getOnEGDSExpandoListItem() {
        return this.onEGDSExpandoListItem;
    }

    /* renamed from: c, reason: from getter */
    public final OnEGDSExpandoPeek getOnEGDSExpandoPeek() {
        return this.onEGDSExpandoPeek;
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
        if (!(other instanceof EGDSExpandoFragment)) {
            return false;
        }
        EGDSExpandoFragment eGDSExpandoFragment = (EGDSExpandoFragment) other;
        return Intrinsics.m123810e(this.__typename, eGDSExpandoFragment.__typename) && Intrinsics.m123810e(this.onEGDSExpandoPeek, eGDSExpandoFragment.onEGDSExpandoPeek) && Intrinsics.m123810e(this.onEGDSExpandoListItem, eGDSExpandoFragment.onEGDSExpandoListItem) && Intrinsics.m123810e(this.onEGDSExpandoLink, eGDSExpandoFragment.onEGDSExpandoLink);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        OnEGDSExpandoPeek onEGDSExpandoPeek = this.onEGDSExpandoPeek;
        int iHashCode2 = (iHashCode + (onEGDSExpandoPeek == null ? 0 : onEGDSExpandoPeek.hashCode())) * 31;
        OnEGDSExpandoListItem onEGDSExpandoListItem = this.onEGDSExpandoListItem;
        int iHashCode3 = (iHashCode2 + (onEGDSExpandoListItem == null ? 0 : onEGDSExpandoListItem.hashCode())) * 31;
        OnEGDSExpandoLink onEGDSExpandoLink = this.onEGDSExpandoLink;
        return iHashCode3 + (onEGDSExpandoLink != null ? onEGDSExpandoLink.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGDSExpandoFragment(__typename=" + this.__typename + ", onEGDSExpandoPeek=" + this.onEGDSExpandoPeek + ", onEGDSExpandoListItem=" + this.onEGDSExpandoListItem + ", onEGDSExpandoLink=" + this.onEGDSExpandoLink + ")";
    }
}
