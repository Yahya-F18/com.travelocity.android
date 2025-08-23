package rg3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gg3.InterfaceC29957b;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DiscoverTabDefaultOrderProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001BY\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0002\u0012\b\b\u0001\u0010\t\u001a\u00020\u0002\u0012\b\b\u0001\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0010R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0010R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lrg3/a;", "Lrg3/b;", "Lgg3/b;", "destinationHeroItem", "destinationGalleryItem", "storiesItem", "dipItem", "travelShopItem", "egMagazineItem", "wishlistItem", "dealsCard", "<init>", "(Lgg3/b;Lgg3/b;Lgg3/b;Lgg3/b;Lgg3/b;Lgg3/b;Lgg3/b;Lgg3/b;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "Lgg3/b;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "Ljava/util/List;", "arrangement", "discover_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rg3.a */
/* loaded from: classes6.dex */
public final class C65413a implements InterfaceC65414b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC29957b destinationHeroItem;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC29957b destinationGalleryItem;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC29957b storiesItem;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC29957b dipItem;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC29957b travelShopItem;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC29957b egMagazineItem;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC29957b wishlistItem;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC29957b dealsCard;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC29957b> arrangement;

    public C65413a(@NotNull InterfaceC29957b destinationHeroItem, @NotNull InterfaceC29957b destinationGalleryItem, @NotNull InterfaceC29957b storiesItem, @NotNull InterfaceC29957b dipItem, @NotNull InterfaceC29957b travelShopItem, @NotNull InterfaceC29957b egMagazineItem, @NotNull InterfaceC29957b wishlistItem, @NotNull InterfaceC29957b dealsCard) {
        Intrinsics.checkNotNullParameter(destinationHeroItem, "destinationHeroItem");
        Intrinsics.checkNotNullParameter(destinationGalleryItem, "destinationGalleryItem");
        Intrinsics.checkNotNullParameter(storiesItem, "storiesItem");
        Intrinsics.checkNotNullParameter(dipItem, "dipItem");
        Intrinsics.checkNotNullParameter(travelShopItem, "travelShopItem");
        Intrinsics.checkNotNullParameter(egMagazineItem, "egMagazineItem");
        Intrinsics.checkNotNullParameter(wishlistItem, "wishlistItem");
        Intrinsics.checkNotNullParameter(dealsCard, "dealsCard");
        this.destinationHeroItem = destinationHeroItem;
        this.destinationGalleryItem = destinationGalleryItem;
        this.storiesItem = storiesItem;
        this.dipItem = dipItem;
        this.travelShopItem = travelShopItem;
        this.egMagazineItem = egMagazineItem;
        this.wishlistItem = wishlistItem;
        this.dealsCard = dealsCard;
        this.arrangement = C41063f.m123530q(destinationHeroItem, dealsCard, destinationGalleryItem, storiesItem, travelShopItem, dipItem, wishlistItem, egMagazineItem);
    }

    @Override // rg3.InterfaceC65414b
    @NotNull
    /* renamed from: a */
    public List<InterfaceC29957b> mo204665a() {
        return this.arrangement;
    }
}
