package com.expedia.cars.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarConstants.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/cars/utils/Navigation;", "", "<init>", "()V", "NAV_IS_DEST_KEY", "", "NAV_LOCATION_KEY", "NAV_RECENT_SEARCH_KEY", "NAV_DATA", "NAV_DETAIL_CONTEXT", "NAV_PRIMARY_PARAMS", "NAV_CUSTOMER_RECOMMENDATION", "CAR_SEARCH_PARAMS", "NAV_FROM_MAP_SCREEN", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class Navigation {
    public static final int $stable = 0;

    @NotNull
    public static final String CAR_SEARCH_PARAMS = "params";

    @NotNull
    public static final Navigation INSTANCE = new Navigation();

    @NotNull
    public static final String NAV_CUSTOMER_RECOMMENDATION = "review";

    @NotNull
    public static final String NAV_DATA = "data";

    @NotNull
    public static final String NAV_DETAIL_CONTEXT = "context";

    @NotNull
    public static final String NAV_FROM_MAP_SCREEN = "isFromMapScreen";

    @NotNull
    public static final String NAV_IS_DEST_KEY = "isDest";

    @NotNull
    public static final String NAV_LOCATION_KEY = "location";

    @NotNull
    public static final String NAV_PRIMARY_PARAMS = "primaryParams";

    @NotNull
    public static final String NAV_RECENT_SEARCH_KEY = "recentSearch";

    private Navigation() {
    }
}
