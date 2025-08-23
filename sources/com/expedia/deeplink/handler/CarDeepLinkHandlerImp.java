package com.expedia.deeplink.handler;

import com.expedia.bookings.deeplink.CarDeepLink;
import com.expedia.bookings.deeplink.DeepLink;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.cars.utils.CarConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDeepLinkHandlerImp.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/deeplink/handler/CarDeepLinkHandlerImp;", "Lcom/expedia/deeplink/handler/LobDeepLinkHandler;", "<init>", "()V", CarConstants.KEY_LINE_OF_BUSINESS, "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "getLineOfBusiness", "()Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "isAppropriateHandler", "", "deeplink", "Lcom/expedia/bookings/deeplink/DeepLink;", "extractRoute", "Lcom/expedia/deeplink/handler/ShoppingDeepLinkRoute;", "sanitizeLobDeeplink", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarDeepLinkHandlerImp implements LobDeepLinkHandler {
    public static final int $stable = 0;

    @NotNull
    private final LineOfBusiness lineOfBusiness = LineOfBusiness.CARS;

    @Override // com.expedia.deeplink.handler.LobDeepLinkHandler
    public ShoppingDeepLinkRoute extractRoute(@NotNull DeepLink deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        if (isAppropriateHandler(deeplink)) {
            return ShoppingDeepLinkRoute.PRODUCT_SEARCH_FORM;
        }
        return null;
    }

    @Override // com.expedia.deeplink.handler.LobDeepLinkHandler
    @NotNull
    public LineOfBusiness getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    @Override // com.expedia.deeplink.handler.LobDeepLinkHandler
    public boolean isAppropriateHandler(@NotNull DeepLink deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        return deeplink instanceof CarDeepLink;
    }

    @Override // com.expedia.deeplink.handler.LobDeepLinkHandler
    @NotNull
    public DeepLink sanitizeLobDeeplink(@NotNull DeepLink deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        return deeplink;
    }
}
