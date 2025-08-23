package com.expedia.productsearchresults.presentation.components.lodging;

import android.content.res.Resources;
import com.expedia.android.maps.api.EGMarker;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MapIdentifiable;
import com.expedia.android.maps.api.MarkerFactory;
import com.expedia.android.maps.clustering.EGMapCluster;
import com.expedia.productsearchresults.C17423R;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.shareduicomponents.common.C9064R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import jr1.C37918i;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import vc3.C77651h;
import vc3.C77652i;
import vc3.C77656m;
import vc3.C77657n;
import vc3.EGDSMapPinData;

/* compiled from: LodgingMapSearchResults.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012'\u0010\u0006\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\t0\b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0007\u0012#\u0010\u000e\u001a\u001f\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0010\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010\u0006\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\t0\b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u000e\u001a\u001f\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/components/lodging/LodgingSRPMarkerFactory;", "Lcom/expedia/android/maps/api/MarkerFactory;", "resources", "Landroid/content/res/Resources;", "isMapCardLoadingStateEnabled", "", "hotelsIdInLodgingListCounter", "Lkotlin/Function1;", "", "", "Lkotlin/ParameterName;", "name", "hotelsId", "", "mapFeatureContentDescriptor", "Lcom/expedia/android/maps/api/MapFeature;", "mapFeature", "<init>", "(Landroid/content/res/Resources;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "generateClusterMarker", "Lcom/expedia/android/maps/api/EGMarker;", "cluster", "Lcom/expedia/android/maps/clustering/EGMapCluster;", "generateEGMarker", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LodgingSRPMarkerFactory implements MarkerFactory {
    public static final int $stable = 8;

    @NotNull
    private final Function1<Iterable<String>, Integer> hotelsIdInLodgingListCounter;
    private final boolean isMapCardLoadingStateEnabled;

    @NotNull
    private final Function1<MapFeature, String> mapFeatureContentDescriptor;

    @NotNull
    private final Resources resources;

    /* JADX WARN: Multi-variable type inference failed */
    public LodgingSRPMarkerFactory(@NotNull Resources resources, boolean z14, @NotNull Function1<? super Iterable<String>, Integer> hotelsIdInLodgingListCounter, @NotNull Function1<? super MapFeature, String> mapFeatureContentDescriptor) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(hotelsIdInLodgingListCounter, "hotelsIdInLodgingListCounter");
        Intrinsics.checkNotNullParameter(mapFeatureContentDescriptor, "mapFeatureContentDescriptor");
        this.resources = resources;
        this.isMapCardLoadingStateEnabled = z14;
        this.hotelsIdInLodgingListCounter = hotelsIdInLodgingListCounter;
        this.mapFeatureContentDescriptor = mapFeatureContentDescriptor;
    }

    @Override // com.expedia.android.maps.api.MarkerFactory
    public EGMarker generateClusterMarker(@NotNull EGMapCluster cluster) throws Resources.NotFoundException {
        int i14;
        Intrinsics.checkNotNullParameter(cluster, "cluster");
        List<MapFeature> mapFeatures = cluster.getMapFeatures();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(mapFeatures, 10));
        Iterator<T> it = mapFeatures.iterator();
        while (it.hasNext()) {
            arrayList.add(((MapFeature) it.next()).getId());
        }
        int iIntValue = this.hotelsIdInLodgingListCounter.invoke(CollectionsKt.m123362v1(arrayList)).intValue();
        boolean z14 = this.isMapCardLoadingStateEnabled;
        if (!z14 && iIntValue == 0) {
            return null;
        }
        if (z14) {
            iIntValue = arrayList.size();
        }
        List<MapFeature> mapFeatures2 = cluster.getMapFeatures();
        if ((mapFeatures2 instanceof Collection) && mapFeatures2.isEmpty()) {
            i14 = C17423R.plurals.sharedUI_map_sold_out_text_TEMPLATE;
        } else {
            Iterator<T> it4 = mapFeatures2.iterator();
            while (it4.hasNext()) {
                if (Intrinsics.m123810e(((MapFeature) it4.next()).getStatus(), MapIdentifiable.Status.Available.INSTANCE)) {
                    i14 = C17423R.plurals.cluster_number_of_properties_TEMPLATE;
                    break;
                }
            }
            i14 = C17423R.plurals.sharedUI_map_sold_out_text_TEMPLATE;
        }
        String quantityString = this.resources.getQuantityString(i14, iIntValue, Integer.valueOf(iIntValue));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        String string = this.resources.getString(C9064R.string.map_pin_content_description_TEMPLATE);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return C37918i.m113621q(new EGDSMapPinData(false, false, C77651h.f316714a, quantityString, null, 0, null, null, 243, null), cluster, C41405k.m130407J(string, "{product}", quantityString, false, 4, null));
    }

    @Override // com.expedia.android.maps.api.MarkerFactory
    public EGMarker generateEGMarker(@NotNull MapFeature mapFeature) {
        Intrinsics.checkNotNullParameter(mapFeature, "mapFeature");
        if (mapFeature.getType() != MapFeature.Type.PROPERTY) {
            if (C37918i.m113618n(mapFeature)) {
                return C37918i.m113623s(new EGDSMapPinData(mapFeature.getIsHighlighted(), false, new C77652i(C18515R.drawable.icon__star), mapFeature.getName(), null, 0, null, null, 242, null), mapFeature, mapFeature.getName());
            }
            return null;
        }
        boolean z14 = this.hotelsIdInLodgingListCounter.invoke(C41062e.m123518e(mapFeature.getId())).intValue() > 0;
        if (this.isMapCardLoadingStateEnabled || z14) {
            return C37918i.m113623s(new EGDSMapPinData(mapFeature.getIsHighlighted(), mapFeature.getShouldShowPreferred(), Intrinsics.m123810e(mapFeature.get_status(), MapIdentifiable.Status.Unavailable.INSTANCE) ? new C77657n(C18515R.drawable.icon__remove) : C77656m.f316720a, mapFeature.getPrice(), null, 0, null, null, 240, null), mapFeature, this.mapFeatureContentDescriptor.invoke(mapFeature));
        }
        return null;
    }
}
