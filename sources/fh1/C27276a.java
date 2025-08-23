package fh1;

import android.content.Context;
import com.expedia.android.maps.api.EGMarker;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MarkerFactory;
import com.expedia.android.maps.clustering.EGMapCluster;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import ir1.EnumC35430a;
import jr1.C37918i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vc3.C77650g;
import vc3.C77651h;
import vc3.C77653j;
import vc3.EGDSMapPinData;

/* compiled from: ActivitiesMapFactory.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lfh1/a;", "Lcom/expedia/android/maps/api/MarkerFactory;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "qualifiers", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)I", "Lcom/expedia/android/maps/api/MapFeature;", "mapFeature", "Lcom/expedia/android/maps/api/EGMarker;", "generateEGMarker", "(Lcom/expedia/android/maps/api/MapFeature;)Lcom/expedia/android/maps/api/EGMarker;", "Lcom/expedia/android/maps/clustering/EGMapCluster;", "cluster", "generateClusterMarker", "(Lcom/expedia/android/maps/clustering/EGMapCluster;)Lcom/expedia/android/maps/api/EGMarker;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fh1.a */
/* loaded from: classes18.dex */
public final class C27276a implements MarkerFactory {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    public C27276a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* renamed from: a */
    private final int m81102a(String qualifiers) {
        return Intrinsics.m123810e(qualifiers, EnumC35430a.f135346g.getValue()) ? C18376R.drawable.icon__lob_activities : Intrinsics.m123810e(qualifiers, EnumC35430a.f135354o.getValue()) ? C18376R.drawable.icon__lob_hotels : Intrinsics.m123810e(qualifiers, EnumC35430a.f135352m.getValue()) ? C18376R.drawable.icon__place : C18376R.drawable.icon__circle_filled;
    }

    @Override // com.expedia.android.maps.api.MarkerFactory
    @NotNull
    public EGMarker generateClusterMarker(@NotNull EGMapCluster cluster) {
        Intrinsics.checkNotNullParameter(cluster, "cluster");
        return C37918i.m113626v(new EGDSMapPinData(false, false, C77651h.f316714a, "", null, 0, null, null, 243, null), cluster, null, 2, null);
    }

    @Override // com.expedia.android.maps.api.MarkerFactory
    @NotNull
    public EGMarker generateEGMarker(@NotNull MapFeature mapFeature) {
        Intrinsics.checkNotNullParameter(mapFeature, "mapFeature");
        EGDSMapPinData eGDSMapPinData = new EGDSMapPinData(mapFeature.getIsHighlighted(), mapFeature.getShouldShowPreferred(), C77650g.f316713a, "", null, 0, null, null, 240, null);
        for (String str : mapFeature.get_qualifiers()) {
            if (Intrinsics.m123810e(str, EnumC35430a.f135346g.getValue()) || Intrinsics.m123810e(str, EnumC35430a.f135354o.getValue())) {
                eGDSMapPinData = new EGDSMapPinData(mapFeature.getIsHighlighted(), mapFeature.getShouldShowPreferred(), new C77653j(m81102a(str)), "", null, 0, null, null, 240, null);
            }
        }
        return C37918i.m113627w(eGDSMapPinData, mapFeature, null, 2, null);
    }
}
