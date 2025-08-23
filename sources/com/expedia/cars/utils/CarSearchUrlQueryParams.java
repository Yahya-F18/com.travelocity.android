package com.expedia.cars.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarConstants.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/cars/utils/CarSearchUrlQueryParams;", "", "<init>", "()V", "SCHEME_HTTPS", "", "CAR_SEARCH_PATH", "PARAM_PICK_UP_LOCATION_ID", "PARAM_PICK_UP_LOCATION", "PARAM_DROP_OFF_LOCATION_ID", "PARAM_DROP_OFF_LOCATION", "PARAM_PICK_UP_DATE", "PARAM_DROP_OFF_DATE", "PARAM_PICK_UP_TIME", "PARAM_DROP_OFF_TIME", "PARAM_PIID", "PARAM_LANGID", "PARAM_MICID", "PARAM_AGE", "MICID_VALUE", "PARAM_RADIUS", "PARAM_PICK_UP_LATITUDE", "PARAM_PICK_UP_LONGITUDE", "PARAM_DROP_OFF_LATITUDE", "PARAM_DROP_OFF_LONGITUDE", "PARAM_RENTAL_LOCATION_ID", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarSearchUrlQueryParams {
    public static final int $stable = 0;

    @NotNull
    public static final String CAR_SEARCH_PATH = "carsearch";

    @NotNull
    public static final CarSearchUrlQueryParams INSTANCE = new CarSearchUrlQueryParams();

    @NotNull
    public static final String MICID_VALUE = "App.Car.Dest-Search";

    @NotNull
    public static final String PARAM_AGE = "age";

    @NotNull
    public static final String PARAM_DROP_OFF_DATE = "date2";

    @NotNull
    public static final String PARAM_DROP_OFF_LATITUDE = "dlat";

    @NotNull
    public static final String PARAM_DROP_OFF_LOCATION = "loc2";

    @NotNull
    public static final String PARAM_DROP_OFF_LOCATION_ID = "drid1";

    @NotNull
    public static final String PARAM_DROP_OFF_LONGITUDE = "dlon";

    @NotNull
    public static final String PARAM_DROP_OFF_TIME = "time2";

    @NotNull
    public static final String PARAM_LANGID = "langid";

    @NotNull
    public static final String PARAM_MICID = "mcicid";

    @NotNull
    public static final String PARAM_PICK_UP_DATE = "date1";

    @NotNull
    public static final String PARAM_PICK_UP_LATITUDE = "olat";

    @NotNull
    public static final String PARAM_PICK_UP_LOCATION = "locn";

    @NotNull
    public static final String PARAM_PICK_UP_LOCATION_ID = "dpln";

    @NotNull
    public static final String PARAM_PICK_UP_LONGITUDE = "olon";

    @NotNull
    public static final String PARAM_PICK_UP_TIME = "time1";

    @NotNull
    public static final String PARAM_PIID = "piid";

    @NotNull
    public static final String PARAM_RADIUS = "rdus";

    @NotNull
    public static final String PARAM_RENTAL_LOCATION_ID = "rentalLocationId";

    @NotNull
    public static final String SCHEME_HTTPS = "https";

    private CarSearchUrlQueryParams() {
    }
}
