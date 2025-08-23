package com.expedia.android.maps.api;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.Route;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Route.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/android/maps/api/DefaultPolylineConfiguration;", "", "<init>", "()V", "lineStyle", "Lcom/expedia/android/maps/api/Route$LineStyle;", "getLineStyle", "()Lcom/expedia/android/maps/api/Route$LineStyle;", "lineType", "Lcom/expedia/android/maps/api/Route$LineType;", "getLineType", "()Lcom/expedia/android/maps/api/Route$LineType;", "color", "", OTUXParamsKeys.OT_UX_WIDTH, "", "dashLength", "gapLength", "zIndex", "show", "", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DefaultPolylineConfiguration {
    public static final int $stable = 0;
    public static final int color = -16777216;
    public static final float dashLength = 30.0f;
    public static final float gapLength = 20.0f;
    public static final boolean show = true;
    public static final float width = 15.0f;
    public static final float zIndex = 0.0f;

    @NotNull
    public static final DefaultPolylineConfiguration INSTANCE = new DefaultPolylineConfiguration();

    @NotNull
    private static final Route.LineStyle lineStyle = Route.LineStyle.NORMAL;

    @NotNull
    private static final Route.LineType lineType = Route.LineType.STRAIGHT;

    private DefaultPolylineConfiguration() {
    }

    @NotNull
    public final Route.LineStyle getLineStyle() {
        return lineStyle;
    }

    @NotNull
    public final Route.LineType getLineType() {
        return lineType;
    }
}
