package com.expedia.bookings.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingContainerCreator.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0016\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/utils/ShoppingDeeplinkValues;", "", "<init>", "()V", "PARAMS_DESTINATION", "", "PARAMS_REGION_ID", "PARAMS_SELECTED", "PARAMS_COORDINATES", "PARAMS_START_DATE", "PARAMS_END_DATE", "PARAMS_ADULTS", "PARAMS_CHILDREN", "PARAMS_HOUSE_RULES_GROUP", "PARAMS_HOUSE_RULES_GROUP_PETS_VALUE", "PARAMS_HOUSE_RULES_GROUP_PETS_AS_AMENITIES", "PARAMS_FLEXIBILITY", "PARAMS_FLEXIBLE_SEARCH_REQUIREMENT", "PARAMS_FLEXIBLE_SEARCH_REQUIREMENT_VALUE", "PARAMS_FLEXIBLE_SEARCH_RANGES", "PARAMS_CURRENT_SEARCH", "PARAMS_HOTEL_ID", "PARAMS_PRIVACY_TRACKING_STATE", "PARAMS_SHOP_WITH_POINTS", "PARAMS_MCTC", "PDP_IMAGE_URLS", "HOTEL_SEARCH_PATH", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ShoppingDeeplinkValues {
    public static final int $stable = 0;

    @NotNull
    public static final String HOTEL_SEARCH_PATH = "hotel-search";

    @NotNull
    public static final ShoppingDeeplinkValues INSTANCE = new ShoppingDeeplinkValues();

    @NotNull
    public static final String PARAMS_ADULTS = "adults";

    @NotNull
    public static final String PARAMS_CHILDREN = "children";

    @NotNull
    public static final String PARAMS_COORDINATES = "latLong";

    @NotNull
    public static final String PARAMS_CURRENT_SEARCH = "isCurrentSearch";

    @NotNull
    public static final String PARAMS_DESTINATION = "destination";

    @NotNull
    public static final String PARAMS_END_DATE = "endDate";

    @NotNull
    public static final String PARAMS_FLEXIBILITY = "flexibility";

    @NotNull
    public static final String PARAMS_FLEXIBLE_SEARCH_RANGES = "searchRange";

    @NotNull
    public static final String PARAMS_FLEXIBLE_SEARCH_REQUIREMENT = "flexibleSearchRequirement";

    @NotNull
    public static final String PARAMS_FLEXIBLE_SEARCH_REQUIREMENT_VALUE = "INCLUDE_WEEKEND";

    @NotNull
    public static final String PARAMS_HOTEL_ID = "hotelId";

    @NotNull
    public static final String PARAMS_HOUSE_RULES_GROUP = "house_rules_group";

    @NotNull
    public static final String PARAMS_HOUSE_RULES_GROUP_PETS_AS_AMENITIES = "PETS";

    @NotNull
    public static final String PARAMS_HOUSE_RULES_GROUP_PETS_VALUE = "pets_allowed";

    @NotNull
    public static final String PARAMS_MCTC = "mctc";

    @NotNull
    public static final String PARAMS_PRIVACY_TRACKING_STATE = "privacyTrackingState";

    @NotNull
    public static final String PARAMS_REGION_ID = "regionId";

    @NotNull
    public static final String PARAMS_SELECTED = "selected";

    @NotNull
    public static final String PARAMS_SHOP_WITH_POINTS = "shopWithPoints";

    @NotNull
    public static final String PARAMS_START_DATE = "startDate";

    @NotNull
    public static final String PDP_IMAGE_URLS = "pdpImageUrls";

    private ShoppingDeeplinkValues() {
    }
}
