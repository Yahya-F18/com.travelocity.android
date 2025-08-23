package com.expedia.deeplink.handler;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ShoppingDeepLinkRoute.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/deeplink/handler/ShoppingDeepLinkRoute;", "", "<init>", "(Ljava/lang/String;I)V", "PRODUCT_SEARCH_FORM", "PRODUCT_SEARCH_RESULT", "PRODUCT_DETAILS_PAGE", "PRODUCT_COMPARE", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ShoppingDeepLinkRoute {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ShoppingDeepLinkRoute[] $VALUES;
    public static final ShoppingDeepLinkRoute PRODUCT_SEARCH_FORM = new ShoppingDeepLinkRoute("PRODUCT_SEARCH_FORM", 0);
    public static final ShoppingDeepLinkRoute PRODUCT_SEARCH_RESULT = new ShoppingDeepLinkRoute("PRODUCT_SEARCH_RESULT", 1);
    public static final ShoppingDeepLinkRoute PRODUCT_DETAILS_PAGE = new ShoppingDeepLinkRoute("PRODUCT_DETAILS_PAGE", 2);
    public static final ShoppingDeepLinkRoute PRODUCT_COMPARE = new ShoppingDeepLinkRoute("PRODUCT_COMPARE", 3);

    private static final /* synthetic */ ShoppingDeepLinkRoute[] $values() {
        return new ShoppingDeepLinkRoute[]{PRODUCT_SEARCH_FORM, PRODUCT_SEARCH_RESULT, PRODUCT_DETAILS_PAGE, PRODUCT_COMPARE};
    }

    static {
        ShoppingDeepLinkRoute[] shoppingDeepLinkRouteArr$values = $values();
        $VALUES = shoppingDeepLinkRouteArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(shoppingDeepLinkRouteArr$values);
    }

    private ShoppingDeepLinkRoute(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ShoppingDeepLinkRoute> getEntries() {
        return $ENTRIES;
    }

    public static ShoppingDeepLinkRoute valueOf(String str) {
        return (ShoppingDeepLinkRoute) Enum.valueOf(ShoppingDeepLinkRoute.class, str);
    }

    public static ShoppingDeepLinkRoute[] values() {
        return (ShoppingDeepLinkRoute[]) $VALUES.clone();
    }
}
