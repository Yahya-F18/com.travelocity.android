package com.expedia.cars.map;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.expedia.cars.analytics.clickstream.CarsMapAnalyticsTracking;
import com.expedia.cars.analytics.clickstream.CarsTrackingEvent;
import com.expedia.cars.utils.ClickStreamEventConstants;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigateToMapsImpl.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/cars/map/NavigateToMapsImpl;", "Lcom/expedia/cars/map/NavigateToMaps;", "clickStreamTracking", "Lcom/expedia/cars/analytics/clickstream/CarsMapAnalyticsTracking;", "<init>", "(Lcom/expedia/cars/analytics/clickstream/CarsMapAnalyticsTracking;)V", "navigateToGoogleMap", "", "context", "Landroid/content/Context;", "url", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class NavigateToMapsImpl implements NavigateToMaps {
    public static final int $stable = 8;

    @NotNull
    private final CarsMapAnalyticsTracking clickStreamTracking;

    public NavigateToMapsImpl(@NotNull CarsMapAnalyticsTracking clickStreamTracking) {
        Intrinsics.checkNotNullParameter(clickStreamTracking, "clickStreamTracking");
        this.clickStreamTracking = clickStreamTracking;
    }

    @Override // com.expedia.cars.map.NavigateToMaps
    @SuppressLint({"QueryPermissionsNeeded"})
    public void navigateToGoogleMap(@NotNull Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (url != null) {
            Uri uri = Uri.parse(url);
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            intent.setPackage("com.google.android.apps.maps");
            Pair pairM122991a = intent.resolveActivity(context.getPackageManager()) != null ? TuplesKt.m122991a(intent, ClickStreamEventConstants.KEY_MAP_PROVIDER_GOOGLE) : TuplesKt.m122991a(new Intent("android.intent.action.VIEW", uri), ClickStreamEventConstants.KEY_MAP_PROVIDER_GOOGLE_WEB);
            Intent intent2 = (Intent) pairM122991a.m122967a();
            this.clickStreamTracking.trackEvent(new CarsTrackingEvent.GetDirectionSelected("Product Details", ClickStreamEventConstants.KEY_PAGE_NAME_DETAILED, (String) pairM122991a.m122968b(), null, 8, null));
            context.startActivity(intent2);
        }
    }
}
