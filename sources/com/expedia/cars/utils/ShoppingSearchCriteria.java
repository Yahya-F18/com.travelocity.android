package com.expedia.cars.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarConstants.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/cars/utils/ShoppingSearchCriteria;", "", "<init>", "()V", "KEY_ORIGINAL_LOCATION", "", "KEY_ORIGINAL_REGION_ID", "KEY_SEARCH_ID", "USE_REWARDS_KEY", "APPLY_REWARD_VALUE", "NOT_APPLY_REWARD_VALUE", "SALES_UNLOCKED_KEY", "KEY_PAGE_INDEX", "KEY_SELECT_CANCELLATION", "KEY_SELECT_OFFER", "KEY_SELECT_VENDOR", "VALUE_FREE_CANCELLATION", "VALUE_OFFER", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ShoppingSearchCriteria {
    public static final int $stable = 0;

    @NotNull
    public static final String APPLY_REWARD_VALUE = "ApplyRewardsPoints";

    @NotNull
    public static final ShoppingSearchCriteria INSTANCE = new ShoppingSearchCriteria();

    @NotNull
    public static final String KEY_ORIGINAL_LOCATION = "oloc";

    @NotNull
    public static final String KEY_ORIGINAL_REGION_ID = "orid";

    @NotNull
    public static final String KEY_PAGE_INDEX = "selPageIndex";

    @NotNull
    public static final String KEY_SEARCH_ID = "searchId";

    @NotNull
    public static final String KEY_SELECT_CANCELLATION = "selCan";

    @NotNull
    public static final String KEY_SELECT_OFFER = "selEO";

    @NotNull
    public static final String KEY_SELECT_VENDOR = "selLocation";

    @NotNull
    public static final String NOT_APPLY_REWARD_VALUE = "DoNotApplyRewardsPoints";

    @NotNull
    public static final String SALES_UNLOCKED_KEY = "SALES_UNLOCKED";

    @NotNull
    public static final String USE_REWARDS_KEY = "useRewards";

    @NotNull
    public static final String VALUE_FREE_CANCELLATION = "FREE_CANCELLATION";

    @NotNull
    public static final String VALUE_OFFER = "SALES_DEAL";

    private ShoppingSearchCriteria() {
    }
}
