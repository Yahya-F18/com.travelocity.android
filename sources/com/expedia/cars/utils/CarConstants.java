package com.expedia.cars.utils;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarConstants.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0011\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/cars/utils/CarConstants;", "", "<init>", "()V", "KEY_MARK", "", "KEY_DRAWABLE", "KEY_ICON", "FEEDBACK_BASE_URL", "CAR_OFFER_TOKEN", "DROPOFF_KEY", "KNOWN_DATE_FORMATTERS", "", "getKNOWN_DATE_FORMATTERS", "()Ljava/util/List;", "CARS_PDP_URL_PATH", "KEY_CONTEXT", "KEY_PAGE_IDENTITY", "KEY_FUNNEL_LOCATION", "KEY_LINE_OF_BUSINESS", "KEY_PAGE_IDENTIFIER", "NEIGHBOURHOOD_FILTER", "CHECKOUT", "BOOK", "DETAIL_DEEPLINK", "SPONSORED_CONTENT_UCI", "SEARCH_PAGE_NAME", "SALES_MESSAGE", "DETAILS", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarConstants {

    @NotNull
    public static final String BOOK = "book";

    @NotNull
    public static final String CARS_PDP_URL_PATH = "carsearch/details";

    @NotNull
    public static final String CAR_OFFER_TOKEN = "carOfferToken";

    @NotNull
    public static final String CHECKOUT = "checkout";

    @NotNull
    public static final String DETAILS = "App.Car.Infosite.Information.Native";

    @NotNull
    public static final String DETAIL_DEEPLINK = "detailDeeplink";

    @NotNull
    public static final String DROPOFF_KEY = "dropoff";

    @NotNull
    public static final String FEEDBACK_BASE_URL = "https://www.directword.io";

    @NotNull
    public static final String KEY_CONTEXT = "context";

    @NotNull
    public static final String KEY_DRAWABLE = "drawable";

    @NotNull
    public static final String KEY_FUNNEL_LOCATION = "funnelLocation";

    @NotNull
    public static final String KEY_ICON = "icon__";

    @NotNull
    public static final String KEY_LINE_OF_BUSINESS = "lineOfBusiness";

    @NotNull
    public static final String KEY_MARK = "mark__";

    @NotNull
    public static final String KEY_PAGE_IDENTIFIER = "pageIdentifier";

    @NotNull
    public static final String KEY_PAGE_IDENTITY = "pageIdentity";

    @NotNull
    public static final String NEIGHBOURHOOD_FILTER = "NEIGHBORBOOD_FILTER";

    @NotNull
    public static final String SALES_MESSAGE = "Sales Message";

    @NotNull
    public static final String SEARCH_PAGE_NAME = "App.Car-Search.native";

    @NotNull
    public static final String SPONSORED_CONTENT_UCI = "INT";

    @NotNull
    public static final CarConstants INSTANCE = new CarConstants();

    @NotNull
    private static final List<String> KNOWN_DATE_FORMATTERS = C41063f.m123530q("yyyy-MM-dd", "yyyy-mm-dd", "dd/MM/yyyy", "MM-dd-yyyy", "dd-MM-yyyy", "yyyy/MM/dd", "yyyy.MM.dd");
    public static final int $stable = 8;

    private CarConstants() {
    }

    @NotNull
    public final List<String> getKNOWN_DATE_FORMATTERS() {
        return KNOWN_DATE_FORMATTERS;
    }
}
