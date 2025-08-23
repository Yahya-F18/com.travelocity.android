package com.expedia.data.lodging;

import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.data.UniversalFilterParams;
import com.expedia.data.lodging.LodgingSearchParams;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: LodgingSearchParams.kt */
@Metadata(m122959d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a7\u0010\u0000\u001a\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t\u001a*\u0010\n\u001a\u00020\u0001*\u00020\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¨\u0006\u0011"}, m122960d2 = {"buildLodgingSearchParams", "Lcom/expedia/data/lodging/LodgingSearchParams;", "startDate", "Lorg/joda/time/LocalDate;", "endDate", "block", "Lkotlin/Function1;", "Lcom/expedia/data/lodging/LodgingSearchParams$Builder;", "", "Lkotlin/ExtensionFunctionType;", "updateWithMapBounds", "center", "Lcom/expedia/android/maps/api/EGLatLng;", "bounds", "Lcom/expedia/android/maps/api/Bounds;", "newFilterParams", "Lcom/expedia/data/UniversalFilterParams;", "shopping-store_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LodgingSearchParamsKt {
    @NotNull
    public static final LodgingSearchParams buildLodgingSearchParams(LocalDate localDate, LocalDate localDate2, @NotNull Function1<? super LodgingSearchParams.Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        LodgingSearchParams.Builder builder = new LodgingSearchParams.Builder(localDate, localDate2);
        block.invoke(builder);
        return builder.build();
    }

    public static /* synthetic */ LodgingSearchParams buildLodgingSearchParams$default(LocalDate localDate, LocalDate localDate2, Function1 function1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            localDate = null;
        }
        if ((i14 & 2) != 0) {
            localDate2 = null;
        }
        return buildLodgingSearchParams(localDate, localDate2, function1);
    }

    @NotNull
    public static final LodgingSearchParams updateWithMapBounds(@NotNull LodgingSearchParams lodgingSearchParams, EGLatLng eGLatLng, Bounds bounds, UniversalFilterParams universalFilterParams) {
        Intrinsics.checkNotNullParameter(lodgingSearchParams, "<this>");
        LodgingSearchParams.LatLng latLng = eGLatLng != null ? new LodgingSearchParams.LatLng(eGLatLng.getLatitude(), eGLatLng.getLongitude()) : null;
        return LodgingSearchParams.copy$default(lodgingSearchParams, C41063f.m123527n(), C41063f.m123527n(), null, null, 0, null, false, universalFilterParams == null ? lodgingSearchParams.getFilterParams() : universalFilterParams, null, null, null, null, latLng, bounds, null, null, null, null, null, null, null, null, null, 8373116, null);
    }

    public static /* synthetic */ LodgingSearchParams updateWithMapBounds$default(LodgingSearchParams lodgingSearchParams, EGLatLng eGLatLng, Bounds bounds, UniversalFilterParams universalFilterParams, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            universalFilterParams = null;
        }
        return updateWithMapBounds(lodgingSearchParams, eGLatLng, bounds, universalFilterParams);
    }
}
