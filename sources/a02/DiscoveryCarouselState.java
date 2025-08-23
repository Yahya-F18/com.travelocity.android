package a02;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import jo.DiscoveryItemsGroup;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: DiscoveryCarouselState.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002¢\u0006\u0004\b\b\u0010\tJ<\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018¨\u0006\u001e"}, m122960d2 = {"La02/t;", "", "", "Ll2/h;", "missingHeightList", "cardWidth", "Ljo/y5$a;", "cardsToDisplay", "<init>", "(Ljava/util/List;Ll2/h;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Ll2/h;Ljava/util/List;)La02/t;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "e", "()Ljava/util/List;", "b", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ll2/h;", "d", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a02.t, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class DiscoveryCarouselState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<C42759h> missingHeightList;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final C42759h cardWidth;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<DiscoveryItemsGroup.Card> cardsToDisplay;

    public /* synthetic */ DiscoveryCarouselState(List list, C42759h c42759h, List list2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, c42759h, list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ DiscoveryCarouselState m196b(DiscoveryCarouselState discoveryCarouselState, List list, C42759h c42759h, List list2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = discoveryCarouselState.missingHeightList;
        }
        if ((i14 & 2) != 0) {
            c42759h = discoveryCarouselState.cardWidth;
        }
        if ((i14 & 4) != 0) {
            list2 = discoveryCarouselState.cardsToDisplay;
        }
        return discoveryCarouselState.m197a(list, c42759h, list2);
    }

    @NotNull
    /* renamed from: a */
    public final DiscoveryCarouselState m197a(@NotNull List<C42759h> missingHeightList, C42759h cardWidth, @NotNull List<DiscoveryItemsGroup.Card> cardsToDisplay) {
        Intrinsics.checkNotNullParameter(missingHeightList, "missingHeightList");
        Intrinsics.checkNotNullParameter(cardsToDisplay, "cardsToDisplay");
        return new DiscoveryCarouselState(missingHeightList, cardWidth, cardsToDisplay, null);
    }

    /* renamed from: c, reason: from getter */
    public final C42759h getCardWidth() {
        return this.cardWidth;
    }

    @NotNull
    /* renamed from: d */
    public final List<DiscoveryItemsGroup.Card> m199d() {
        return this.cardsToDisplay;
    }

    @NotNull
    /* renamed from: e */
    public final List<C42759h> m200e() {
        return this.missingHeightList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscoveryCarouselState)) {
            return false;
        }
        DiscoveryCarouselState discoveryCarouselState = (DiscoveryCarouselState) other;
        return Intrinsics.m123810e(this.missingHeightList, discoveryCarouselState.missingHeightList) && Intrinsics.m123810e(this.cardWidth, discoveryCarouselState.cardWidth) && Intrinsics.m123810e(this.cardsToDisplay, discoveryCarouselState.cardsToDisplay);
    }

    public int hashCode() {
        int iHashCode = this.missingHeightList.hashCode() * 31;
        C42759h c42759h = this.cardWidth;
        return ((iHashCode + (c42759h == null ? 0 : C42759h.m134765t(c42759h.m134769v()))) * 31) + this.cardsToDisplay.hashCode();
    }

    @NotNull
    public String toString() {
        return "DiscoveryCarouselState(missingHeightList=" + this.missingHeightList + ", cardWidth=" + this.cardWidth + ", cardsToDisplay=" + this.cardsToDisplay + ")";
    }

    public DiscoveryCarouselState(List<C42759h> missingHeightList, C42759h c42759h, List<DiscoveryItemsGroup.Card> cardsToDisplay) {
        Intrinsics.checkNotNullParameter(missingHeightList, "missingHeightList");
        Intrinsics.checkNotNullParameter(cardsToDisplay, "cardsToDisplay");
        this.missingHeightList = missingHeightList;
        this.cardWidth = c42759h;
        this.cardsToDisplay = cardsToDisplay;
    }

    public /* synthetic */ DiscoveryCarouselState(List list, C42759h c42759h, List list2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C41063f.m123527n() : list, (i14 & 2) != 0 ? null : c42759h, (i14 & 4) != 0 ? C41063f.m123527n() : list2, null);
    }
}
