package com.expedia.android.maps.api;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.EGMapPolygon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMapPolygon.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"boundaryPoints", "", "Lcom/expedia/android/maps/api/EGLatLng;", "Lcom/expedia/android/maps/api/EGMapPolygon;", "getBoundaryPoints", "(Lcom/expedia/android/maps/api/EGMapPolygon;)Ljava/util/List;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class EGMapPolygonKt {
    @NotNull
    public static final List<EGLatLng> getBoundaryPoints(@NotNull EGMapPolygon eGMapPolygon) {
        Intrinsics.checkNotNullParameter(eGMapPolygon, "<this>");
        if (eGMapPolygon instanceof EGMapPolygon.Polygon) {
            return C41064g.m123538A(((EGMapPolygon.Polygon) eGMapPolygon).getPoints());
        }
        if (!(eGMapPolygon instanceof EGMapPolygon.MultiPolygon)) {
            throw new NoWhenBranchMatchedException();
        }
        List<EGMapPolygon.Polygon> polygons = ((EGMapPolygon.MultiPolygon) eGMapPolygon).getPolygons();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = polygons.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, ((EGMapPolygon.Polygon) it.next()).getPoints());
        }
        return C41064g.m123538A(arrayList);
    }
}
