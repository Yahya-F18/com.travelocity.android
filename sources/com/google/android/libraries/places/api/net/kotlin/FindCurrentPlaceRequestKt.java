package com.google.android.libraries.places.api.net.kotlin;

import androidx.annotation.RecentlyNonNull;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122959d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a1\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u001b\b\u0002\u0010\u0005\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\t¨\u0006\n"}, m122960d2 = {"findCurrentPlaceRequest", "Lcom/google/android/libraries/places/api/net/FindCurrentPlaceRequest;", "placeFields", "", "Lcom/google/android/libraries/places/api/model/Place$Field;", "actions", "Lkotlin/Function1;", "Lcom/google/android/libraries/places/api/net/FindCurrentPlaceRequest$Builder;", "", "Lkotlin/ExtensionFunctionType;", "java.com.google.android.libraries.places.api.net.kotlin_kotlin_3p"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes10.dex */
public final class FindCurrentPlaceRequestKt {
    @NotNull
    public static final FindCurrentPlaceRequest findCurrentPlaceRequest(@RecentlyNonNull List<? extends Place.Field> placeFields, Function1<? super FindCurrentPlaceRequest.Builder, Unit> function1) {
        Intrinsics.checkNotNullParameter(placeFields, "placeFields");
        FindCurrentPlaceRequest.Builder builder = FindCurrentPlaceRequest.builder(placeFields);
        if (function1 != null) {
            function1.invoke(builder);
        }
        FindCurrentPlaceRequest findCurrentPlaceRequestBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(findCurrentPlaceRequestBuild, "build(...)");
        return findCurrentPlaceRequestBuild;
    }

    @RecentlyNonNull
    public static /* synthetic */ FindCurrentPlaceRequest findCurrentPlaceRequest$default(@RecentlyNonNull List list, @RecentlyNonNull Function1 function1, int i14, @RecentlyNonNull Object obj) {
        if ((i14 & 2) != 0) {
            function1 = null;
        }
        return findCurrentPlaceRequest(list, function1);
    }
}
