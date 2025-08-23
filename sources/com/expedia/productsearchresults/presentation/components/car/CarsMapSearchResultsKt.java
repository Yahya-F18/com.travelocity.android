package com.expedia.productsearchresults.presentation.components.car;

import ae2.C0709j1;
import android.content.res.Resources;
import com.expedia.android.maps.api.ActionOnMapClick;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MapIdentifiable;
import com.expedia.android.maps.api.configuration.DefaultConfiguration;
import com.expedia.android.maps.api.configuration.EGMapClusteringConfiguration;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.android.maps.api.configuration.EGMapFeatureConfiguration;
import com.expedia.android.maps.api.configuration.EGMapGesturesConfiguration;
import com.expedia.bookings.androidcommon.tracking.EGMapMemoryLogger;
import ir1.EnumC35430a;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.C41080w;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarsMapSearchResults.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroid/content/res/Resources;", "resources", "Lae2/j1;", "mapListViewModel", "Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;", "egMapMemoryLogger", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "createCarEGMapConfiguration", "(Landroid/content/res/Resources;Lae2/j1;Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;)Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "product-search-results_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class CarsMapSearchResultsKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.expedia.android.maps.api.EGMapLogger] */
    @NotNull
    public static final EGMapConfiguration createCarEGMapConfiguration(@NotNull Resources resources, @NotNull C0709j1 mapListViewModel, EGMapMemoryLogger eGMapMemoryLogger) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(mapListViewModel, "mapListViewModel");
        CarSearchMarkerFactory carSearchMarkerFactory = new CarSearchMarkerFactory(resources, mapListViewModel);
        Set setM123628d = C41080w.m123628d(ActionOnMapClick.CLEAR_SELECTED);
        EGMapMemoryLogger mapLogger = eGMapMemoryLogger != null ? eGMapMemoryLogger : DefaultConfiguration.INSTANCE.getMapLogger();
        EnumC35430a enumC35430a = EnumC35430a.f135349j;
        return new EGMapConfiguration(0.0f, null, null, false, false, 0, 0, 0, 0, 0, 0, 0.0f, 0.0f, 0, null, carSearchMarkerFactory, setM123628d, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, mapLogger, null, new EGMapFeatureConfiguration(C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), MapFeature.MarkerType.PRICE)), C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), C41062e.m123518e(MapIdentifiable.ActionOnClick.SELECT))), C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), C41062e.m123518e(MapIdentifiable.ActionOnSelect.HIGHLIGHT))), C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), C41062e.m123518e(MapIdentifiable.ActionOnDeselect.DEHIGHLIGHT))), null, C41077t.m123594n(TuplesKt.m122991a(C41080w.m123628d(MapIdentifiable.HIGHLIGHTED_LABEL), Float.valueOf(20.0f)), TuplesKt.m122991a(C41080w.m123628d(MapIdentifiable.Status.Available.INSTANCE.getLabel()), Float.valueOf(10.0f))), null, null, null, null, null, null, null, C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135336C.getValue()), 3)), null, C41076s.m123584f(TuplesKt.m122991a(C41081x.m123629e(), new EGMapClusteringConfiguration(null, null, 0.0f, 0.0f, 0, false, 0.0f, null, 0, null, 1023, null))), null, 90064, null), new EGMapGesturesConfiguration(false, false, false, false, 10, null), null, null, null, -98321, 459, null);
    }
}
