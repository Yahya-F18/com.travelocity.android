package com.expedia.bookingservicing.cancelBooking.flight.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: UrlUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookingservicing/cancelBooking/flight/utils/CancelUrlParams;", "", "<init>", "()V", "tripIdParam", "", "tripViewIdParam", "tripItemIdParam", "airRecordLocatorParam", "originParam", "destinationParam", "departureParam", "cancelTypeParam", CancelUrlParams.obid, CancelUrlParams.flow, "path", CancelUrlParams.intent, "product", CancelUrlParams.orderNumber, CancelUrlParams.orderLineGuid, "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CancelUrlParams {
    public static final int $stable = 0;

    @NotNull
    public static final CancelUrlParams INSTANCE = new CancelUrlParams();

    @NotNull
    public static final String airRecordLocatorParam = "airRecordLocator";

    @NotNull
    public static final String cancelTypeParam = "cancelType";

    @NotNull
    public static final String departureParam = "departure";

    @NotNull
    public static final String destinationParam = "destination";

    @NotNull
    public static final String flow = "flow";

    @NotNull
    public static final String intent = "intent";

    @NotNull
    public static final String obid = "obid";

    @NotNull
    public static final String orderLineGuid = "orderLineGuid";

    @NotNull
    public static final String orderNumber = "orderNumber";

    @NotNull
    public static final String originParam = "origin";

    @NotNull
    public static final String path = "path";

    @NotNull
    public static final String product = "product";

    @NotNull
    public static final String tripIdParam = "tripId";

    @NotNull
    public static final String tripItemIdParam = "tripItemId";

    @NotNull
    public static final String tripViewIdParam = "tripViewId";

    private CancelUrlParams() {
    }
}
