package com.google.android.libraries.places.api.model.kotlin;

import androidx.annotation.RecentlyNonNull;
import com.google.android.libraries.places.api.model.Polyline;
import com.google.android.libraries.places.api.model.SearchAlongRouteParameters;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, m122960d2 = {"searchAlongRouteParameters", "Lcom/google/android/libraries/places/api/model/SearchAlongRouteParameters;", "polyline", "Lcom/google/android/libraries/places/api/model/Polyline;", "java.com.google.android.libraries.places.api.model.kotlin_kotlin_3p"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes10.dex */
public final class SearchAlongRouteParametersKt {
    @NotNull
    public static final SearchAlongRouteParameters searchAlongRouteParameters(@RecentlyNonNull Polyline polyline) {
        Intrinsics.checkNotNullParameter(polyline, "polyline");
        SearchAlongRouteParameters searchAlongRouteParametersNewInstance = SearchAlongRouteParameters.newInstance(polyline);
        Intrinsics.checkNotNullExpressionValue(searchAlongRouteParametersNewInstance, "newInstance(...)");
        return searchAlongRouteParametersNewInstance;
    }
}
