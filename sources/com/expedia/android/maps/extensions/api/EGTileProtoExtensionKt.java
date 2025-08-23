package com.expedia.android.maps.extensions.api;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.EGTileProto;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.MapFeature;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGTileProtoExtension.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u001a\u0018\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m122960d2 = {"DECODE_FACTOR", "", "toMapFeature", "Lcom/expedia/android/maps/api/MapFeature;", "Lcom/expedia/android/maps/EGTileProto$EGTile$Feature;", "constants", "", "", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class EGTileProtoExtensionKt {
    private static final double DECODE_FACTOR = 1000000.0d;

    @NotNull
    public static final MapFeature toMapFeature(@NotNull EGTileProto.EGTile.Feature feature, @NotNull List<String> constants) {
        Intrinsics.checkNotNullParameter(feature, "<this>");
        Intrinsics.checkNotNullParameter(constants, "constants");
        String id4 = feature.getId();
        Intrinsics.checkNotNullExpressionValue(id4, "getId(...)");
        MapFeature.Type type = feature.getType() == EGTileProto.EGTile.Feature.Type.PROPERTY ? MapFeature.Type.PROPERTY : MapFeature.Type.PLACE;
        EGLatLng eGLatLng = new EGLatLng((feature.getLatitude() / DECODE_FACTOR) - 90, (feature.getLongitude() / DECODE_FACTOR) - 180);
        String name = feature.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        MapFeature.MarkerType markerType = MapFeature.MarkerType.PLACE_ICON;
        List<Integer> classifiersList = feature.getClassifiersList();
        Intrinsics.checkNotNullExpressionValue(classifiersList, "getClassifiersList(...)");
        ArrayList arrayList = new ArrayList();
        for (Integer num : classifiersList) {
            Intrinsics.m123812g(num);
            String str = (String) CollectionsKt.m123365x0(constants, num.intValue());
            if (str != null) {
                arrayList.add(str);
            }
        }
        return new MapFeature(id4, eGLatLng, null, null, CollectionsKt.m123362v1(arrayList), type, null, name, markerType, false, 588, null);
    }
}
