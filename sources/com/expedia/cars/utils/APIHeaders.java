package com.expedia.cars.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarConstants.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/cars/utils/APIHeaders;", "", "<init>", "()V", "KEY_X_PAGE_ID_HEADER", "", "VALUE_X_PAGE_ID_HEADER", "VALUE_X_PAGE_ID_DROP_OFF_HEADER", "VALUE_X_PAGE_ID_CIS_HEADER", "VALUE_X_PAGE_ID_HEADER_PACKAGE_TEMPLATE", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class APIHeaders {
    public static final int $stable = 0;

    @NotNull
    public static final APIHeaders INSTANCE = new APIHeaders();

    @NotNull
    public static final String KEY_X_PAGE_ID_HEADER = "x-page-id";

    @NotNull
    public static final String VALUE_X_PAGE_ID_CIS_HEADER = "App.Cars.Infosite.Information.Native,C,30";

    @NotNull
    public static final String VALUE_X_PAGE_ID_DROP_OFF_HEADER = "App.Car-Search.dropOff.native,C,20";

    @NotNull
    public static final String VALUE_X_PAGE_ID_HEADER = "App.Car-Search.native,C,20";

    @NotNull
    public static final String VALUE_X_PAGE_ID_HEADER_PACKAGE_TEMPLATE = "App.Packages.%s.Car.Search,P,20";

    private APIHeaders() {
    }
}
