package com.expedia.deeplink.handler;

import com.expedia.bookings.deeplink.DeepLink;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.cars.utils.CarConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LobDeepLinkHandler.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\r"}, m122960d2 = {"Lcom/expedia/deeplink/handler/LobDeepLinkHandler;", "", CarConstants.KEY_LINE_OF_BUSINESS, "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "getLineOfBusiness", "()Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "isAppropriateHandler", "", "deeplink", "Lcom/expedia/bookings/deeplink/DeepLink;", "extractRoute", "Lcom/expedia/deeplink/handler/ShoppingDeepLinkRoute;", "sanitizeLobDeeplink", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface LobDeepLinkHandler {
    ShoppingDeepLinkRoute extractRoute(@NotNull DeepLink deeplink);

    @NotNull
    LineOfBusiness getLineOfBusiness();

    boolean isAppropriateHandler(@NotNull DeepLink deeplink);

    @NotNull
    DeepLink sanitizeLobDeeplink(@NotNull DeepLink deeplink);
}
