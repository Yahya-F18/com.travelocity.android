package com.google.android.libraries.places.api.net.kotlin;

import androidx.annotation.RecentlyNonNull;
import com.expedia.destination.navigation.ScreenKt;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122959d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a9\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u001b\b\u0002\u0010\u0007\u001a\u0015\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"fetchPlaceRequest", "Lcom/google/android/libraries/places/api/net/FetchPlaceRequest;", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "", "placeFields", "", "Lcom/google/android/libraries/places/api/model/Place$Field;", "actions", "Lkotlin/Function1;", "Lcom/google/android/libraries/places/api/net/FetchPlaceRequest$Builder;", "", "Lkotlin/ExtensionFunctionType;", "java.com.google.android.libraries.places.api.net.kotlin_kotlin_3p"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes10.dex */
public final class FetchPlaceRequestKt {
    @NotNull
    public static final FetchPlaceRequest fetchPlaceRequest(@RecentlyNonNull String placeId, @RecentlyNonNull List<? extends Place.Field> placeFields, Function1<? super FetchPlaceRequest.Builder, Unit> function1) {
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        Intrinsics.checkNotNullParameter(placeFields, "placeFields");
        FetchPlaceRequest.Builder builder = FetchPlaceRequest.builder(placeId, placeFields);
        if (function1 != null) {
            function1.invoke(builder);
        }
        FetchPlaceRequest fetchPlaceRequestBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(fetchPlaceRequestBuild, "build(...)");
        return fetchPlaceRequestBuild;
    }

    @RecentlyNonNull
    public static /* synthetic */ FetchPlaceRequest fetchPlaceRequest$default(@RecentlyNonNull String str, @RecentlyNonNull List list, @RecentlyNonNull Function1 function1, int i14, @RecentlyNonNull Object obj) {
        if ((i14 & 4) != 0) {
            function1 = null;
        }
        return fetchPlaceRequest(str, list, function1);
    }
}
