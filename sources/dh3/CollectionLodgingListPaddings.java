package dh3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: CollectionLodgingLazyListScope.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Ldh3/f;", "", "Ll2/h;", "cardsVerticalArrangement", CarouselElement.JSON_PROPERTY_HORIZONTAL_PADDING, "<init>", "(Ll2/h;Ll2/h;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll2/h;", "()Ll2/h;", "b", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dh3.f, reason: from toString */
/* loaded from: classes6.dex */
public final /* data */ class CollectionLodgingListPaddings {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final C42759h cardsVerticalArrangement;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final C42759h horizontalPadding;

    public /* synthetic */ CollectionLodgingListPaddings(C42759h c42759h, C42759h c42759h2, DefaultConstructorMarker defaultConstructorMarker) {
        this(c42759h, c42759h2);
    }

    /* renamed from: a, reason: from getter */
    public final C42759h getCardsVerticalArrangement() {
        return this.cardsVerticalArrangement;
    }

    /* renamed from: b, reason: from getter */
    public final C42759h getHorizontalPadding() {
        return this.horizontalPadding;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectionLodgingListPaddings)) {
            return false;
        }
        CollectionLodgingListPaddings collectionLodgingListPaddings = (CollectionLodgingListPaddings) other;
        return Intrinsics.m123810e(this.cardsVerticalArrangement, collectionLodgingListPaddings.cardsVerticalArrangement) && Intrinsics.m123810e(this.horizontalPadding, collectionLodgingListPaddings.horizontalPadding);
    }

    public int hashCode() {
        C42759h c42759h = this.cardsVerticalArrangement;
        int iM134765t = (c42759h == null ? 0 : C42759h.m134765t(c42759h.m134769v())) * 31;
        C42759h c42759h2 = this.horizontalPadding;
        return iM134765t + (c42759h2 != null ? C42759h.m134765t(c42759h2.m134769v()) : 0);
    }

    @NotNull
    public String toString() {
        return "CollectionLodgingListPaddings(cardsVerticalArrangement=" + this.cardsVerticalArrangement + ", horizontalPadding=" + this.horizontalPadding + ")";
    }

    public CollectionLodgingListPaddings(C42759h c42759h, C42759h c42759h2) {
        this.cardsVerticalArrangement = c42759h;
        this.horizontalPadding = c42759h2;
    }
}
