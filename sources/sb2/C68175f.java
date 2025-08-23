package sb2;

import ae2.C0709j1;
import android.content.res.Resources;
import com.expedia.android.maps.api.EGMarker;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MarkerFactory;
import com.expedia.android.maps.clustering.EGMapCluster;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import java.util.Iterator;
import java.util.List;
import jr1.C37918i;
import ke.EgdsMapFeature;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.qn0;
import org.jetbrains.annotations.NotNull;
import vc3.C77656m;
import vc3.C77657n;
import vc3.EGDSMapPinData;

/* compiled from: ShoppingSearchMapMarkerFactory.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lsb2/f;", "Lcom/expedia/android/maps/api/MarkerFactory;", "Landroid/content/res/Resources;", "resources", "Lae2/j1;", "mapListViewModel", "<init>", "(Landroid/content/res/Resources;Lae2/j1;)V", "Lcom/expedia/android/maps/clustering/EGMapCluster;", "cluster", "Lcom/expedia/android/maps/api/EGMarker;", "generateClusterMarker", "(Lcom/expedia/android/maps/clustering/EGMapCluster;)Lcom/expedia/android/maps/api/EGMarker;", "Lcom/expedia/android/maps/api/MapFeature;", "mapFeature", "generateEGMarker", "(Lcom/expedia/android/maps/api/MapFeature;)Lcom/expedia/android/maps/api/EGMarker;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/content/res/Resources;", "b", "Lae2/j1;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sb2.f */
/* loaded from: classes19.dex */
public final class C68175f implements MarkerFactory {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Resources resources;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C0709j1 mapListViewModel;

    public C68175f(@NotNull Resources resources, @NotNull C0709j1 mapListViewModel) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(mapListViewModel, "mapListViewModel");
        this.resources = resources;
        this.mapListViewModel = mapListViewModel;
    }

    @Override // com.expedia.android.maps.api.MarkerFactory
    public EGMarker generateClusterMarker(@NotNull EGMapCluster cluster) {
        Intrinsics.checkNotNullParameter(cluster, "cluster");
        return null;
    }

    @Override // com.expedia.android.maps.api.MarkerFactory
    public EGMarker generateEGMarker(@NotNull MapFeature mapFeature) {
        EgdsMapFeature egdsMapFeature;
        Object next;
        Intrinsics.checkNotNullParameter(mapFeature, "mapFeature");
        List<EgdsMapFeature> listM2231J3 = this.mapListViewModel.m2231J3();
        if (listM2231J3 != null) {
            Iterator<T> it = listM2231J3.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((EgdsMapFeature) next).getId(), mapFeature.getId())) {
                    break;
                }
            }
            egdsMapFeature = (EgdsMapFeature) next;
        } else {
            egdsMapFeature = null;
        }
        if (egdsMapFeature != null) {
            return C37918i.m113628x(new EGDSMapPinData(mapFeature.getIsHighlighted(), mapFeature.getShouldShowPreferred(), egdsMapFeature.getMarkerStatus() == qn0.f198493g ? C77656m.f316720a : new C77657n(C18515R.drawable.icon__remove), mapFeature.getPrice(), null, 0, null, null, 240, null), mapFeature, egdsMapFeature, this.resources, null, 8, null);
        }
        return null;
    }
}
