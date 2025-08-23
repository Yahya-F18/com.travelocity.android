package com.expedia.bookings.androidcommon.map;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.gms.maps.model.MapStyleOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapStyleProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/map/MapStyleProviderImpl;", "Lcom/expedia/bookings/androidcommon/map/MapStyleProvider;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getMapStyle", "Lcom/google/android/gms/maps/model/MapStyleOptions;", "style", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MapStyleProviderImpl implements MapStyleProvider {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    public MapStyleProviderImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.expedia.bookings.androidcommon.map.MapStyleProvider
    @NotNull
    public MapStyleOptions getMapStyle(int style) throws Resources.NotFoundException {
        MapStyleOptions mapStyleOptionsLoadRawResourceStyle = MapStyleOptions.loadRawResourceStyle(this.context, style);
        Intrinsics.checkNotNullExpressionValue(mapStyleOptionsLoadRawResourceStyle, "loadRawResourceStyle(...)");
        return mapStyleOptionsLoadRawResourceStyle;
    }
}
