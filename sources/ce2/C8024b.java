package ce2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p586rv.NestedListingContainerFragment;

/* compiled from: NestedListingExpandoCardContainerData.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lrv/a$e;", "Lce2/l;", "b", "(Lrv/a$e;)Lce2/l;", "Lrv/a$j;", "Lce2/m;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lrv/a$j;)Lce2/m;", "Lrv/a;", "Lcd2/n1$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lrv/a;)Lcd2/n1$e;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ce2.b */
/* loaded from: classes19.dex */
public final class C8024b {
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0101 A[SYNTHETIC] */
    @org.jetbrains.annotations.NotNull
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final cd2.AbstractC7937n1.e m33035a(@org.jetbrains.annotations.NotNull p586rv.NestedListingContainerFragment r9) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ce2.C8024b.m33035a(rv.a):cd2.n1$e");
    }

    @NotNull
    /* renamed from: b */
    public static final NestedListingExpandoLayout m33036b(@NotNull NestedListingContainerFragment.Layout layout) {
        Intrinsics.checkNotNullParameter(layout, "<this>");
        NestedListingContainerFragment.OnShoppingListingExpandoCardContainer onShoppingListingExpandoCardContainer = layout.getOnShoppingListingExpandoCardContainer();
        ShoppingListingExpandoCardContainerLayout shoppingListingExpandoCardContainerLayoutM33037c = onShoppingListingExpandoCardContainer != null ? m33037c(onShoppingListingExpandoCardContainer) : null;
        NestedListingContainerFragment.OnShoppingBanner onShoppingBanner = layout.getOnShoppingBanner();
        return new NestedListingExpandoLayout(shoppingListingExpandoCardContainerLayoutM33037c, onShoppingBanner != null ? onShoppingBanner.getShoppingBannerFragment() : null);
    }

    @NotNull
    /* renamed from: c */
    public static final ShoppingListingExpandoCardContainerLayout m33037c(@NotNull NestedListingContainerFragment.OnShoppingListingExpandoCardContainer onShoppingListingExpandoCardContainer) {
        Intrinsics.checkNotNullParameter(onShoppingListingExpandoCardContainer, "<this>");
        NestedListingContainerFragment.Graphic graphic = onShoppingListingExpandoCardContainer.getGraphic();
        return new ShoppingListingExpandoCardContainerLayout(graphic != null ? graphic.getUIGraphicFragment() : null, onShoppingListingExpandoCardContainer.getExpando().getEgdsExpandoCardFragment().getExpandedLabel(), onShoppingListingExpandoCardContainer.getExpando().getEgdsExpandoCardFragment().getCollapsedLabel(), Boolean.valueOf(onShoppingListingExpandoCardContainer.getExpando().getEgdsExpandoCardFragment().getExpanded()), onShoppingListingExpandoCardContainer.getExpando().getEgdsExpandoCardFragment().getSubtitle());
    }
}
