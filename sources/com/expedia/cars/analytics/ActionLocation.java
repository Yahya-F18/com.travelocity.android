package com.expedia.cars.analytics;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnalyticsConstants.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/cars/analytics/ActionLocation;", "", "<init>", "()V", "PICKUP_LOC_DIALOG_INPUT", "", "DROP_OFF_LOC_DIALOG_INPUT", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ActionLocation {
    public static final int $stable = 0;

    @NotNull
    public static final String DROP_OFF_LOC_DIALOG_INPUT = "carsdropLoc-dialog-input";

    @NotNull
    public static final ActionLocation INSTANCE = new ActionLocation();

    @NotNull
    public static final String PICKUP_LOC_DIALOG_INPUT = "carspickUpLoc-dialog-input";

    private ActionLocation() {
    }
}
