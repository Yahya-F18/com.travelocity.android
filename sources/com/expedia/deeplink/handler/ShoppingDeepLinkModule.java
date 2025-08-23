package com.expedia.deeplink.handler;

import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.dagger.LineOfBusinessKey;
import com.expedia.deeplink.handler.lodging.LodgingDeepLinkHandlerImp;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingDeepLinkModule.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH'J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH'¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/deeplink/handler/ShoppingDeepLinkModule;", "", "<init>", "()V", "bindShoppingDeepLinkHandler", "Lcom/expedia/deeplink/handler/ShoppingDeepLinkHandler;", "impl", "Lcom/expedia/deeplink/handler/ShoppingDeepLinkHandlerImp;", "bindLodgingDeepLinkHandler", "Lcom/expedia/deeplink/handler/LobDeepLinkHandler;", "lodgingDeepLinkHandler", "Lcom/expedia/deeplink/handler/lodging/LodgingDeepLinkHandlerImp;", "bindCarDeepLinkHandler", "carDeepLinkHandler", "Lcom/expedia/deeplink/handler/CarDeepLinkHandlerImp;", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class ShoppingDeepLinkModule {
    public static final int $stable = 0;

    @LineOfBusinessKey(LineOfBusiness.CARS)
    @NotNull
    public abstract LobDeepLinkHandler bindCarDeepLinkHandler(@NotNull CarDeepLinkHandlerImp carDeepLinkHandler);

    @LineOfBusinessKey(LineOfBusiness.HOTELS)
    @NotNull
    public abstract LobDeepLinkHandler bindLodgingDeepLinkHandler(@NotNull LodgingDeepLinkHandlerImp lodgingDeepLinkHandler);

    @NotNull
    public abstract ShoppingDeepLinkHandler bindShoppingDeepLinkHandler(@NotNull ShoppingDeepLinkHandlerImp impl);
}
