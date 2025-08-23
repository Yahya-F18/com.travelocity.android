package tv1;

import android.content.Context;
import com.expedia.android.maps.api.EGMarker;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MarkerFactory;
import com.expedia.android.maps.clustering.EGMapCluster;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import ir1.EnumC35430a;
import java.util.Iterator;
import jr1.C37918i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ob3.C57261c;
import org.jetbrains.annotations.NotNull;
import vc3.C77648e;
import vc3.C77650g;
import vc3.C77651h;
import vc3.C77653j;
import vc3.EGDSMapPinData;

/* compiled from: MapFactory.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ltv1/s;", "Lcom/expedia/android/maps/api/MarkerFactory;", "Landroid/content/Context;", "context", "", "useComposeMarkers", "<init>", "(Landroid/content/Context;Z)V", "Lcom/expedia/android/maps/api/MapFeature;", "mapFeature", "Lcom/expedia/android/maps/api/EGMarker;", "generateEGMarker", "(Lcom/expedia/android/maps/api/MapFeature;)Lcom/expedia/android/maps/api/EGMarker;", "", "qualifiers", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)I", "Lcom/expedia/android/maps/clustering/EGMapCluster;", "cluster", "generateClusterMarker", "(Lcom/expedia/android/maps/clustering/EGMapCluster;)Lcom/expedia/android/maps/api/EGMarker;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "b", "Z", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tv1.s */
/* loaded from: classes18.dex */
public final class C74220s implements MarkerFactory {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean useComposeMarkers;

    public C74220s(@NotNull Context context, boolean z14) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.useComposeMarkers = z14;
    }

    /* renamed from: a */
    public final int m233921a(@NotNull String qualifiers) {
        Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
        return Intrinsics.m123810e(qualifiers, EnumC35430a.f135346g.getValue()) ? C18376R.drawable.icon__lob_activities : Intrinsics.m123810e(qualifiers, EnumC35430a.f135354o.getValue()) ? C18376R.drawable.icon__lob_hotels : Intrinsics.m123810e(qualifiers, EnumC35430a.f135363x.getValue()) ? C18376R.drawable.icon__my_location : Intrinsics.m123810e(qualifiers, "minipin") ? C18376R.drawable.icon__my_location : Intrinsics.m123810e(qualifiers, EnumC35430a.f135364y.getValue()) ? C18376R.drawable.icon__local_dining : C18376R.drawable.icon__circle_filled;
    }

    @Override // com.expedia.android.maps.api.MarkerFactory
    @NotNull
    public EGMarker generateClusterMarker(@NotNull EGMapCluster cluster) {
        String strName;
        Intrinsics.checkNotNullParameter(cluster, "cluster");
        if (cluster.getClusterID().isEmpty()) {
            strName = cluster.getType().name();
        } else {
            Iterator<T> it = cluster.getClusterID().iterator();
            String str = " ";
            while (it.hasNext()) {
                str = ((Object) str) + ((String) it.next());
            }
            strName = str;
        }
        return C37918i.m113626v(new EGDSMapPinData(false, false, C77651h.f316714a, cluster.getMapFeatures().size() + " " + ((Object) strName), null, 0, null, null, 243, null), cluster, null, 2, null);
    }

    @Override // com.expedia.android.maps.api.MarkerFactory
    @NotNull
    public EGMarker generateEGMarker(@NotNull MapFeature mapFeature) {
        Intrinsics.checkNotNullParameter(mapFeature, "mapFeature");
        EGDSMapPinData eGDSMapPinData = new EGDSMapPinData(mapFeature.getIsHighlighted(), mapFeature.getShouldShowPreferred(), C77650g.f316713a, "", null, 0, null, null, 240, null);
        for (String str : mapFeature.get_qualifiers()) {
            if (!Intrinsics.m123810e(str, EnumC35430a.f135364y.getValue())) {
                EnumC35430a enumC35430a = EnumC35430a.f135363x;
                if (!Intrinsics.m123810e(str, enumC35430a.getValue()) && !Intrinsics.m123810e(str, EnumC35430a.f135346g.getValue()) && !Intrinsics.m123810e(str, "minipin") && !Intrinsics.m123810e(str, EnumC35430a.f135354o.getValue())) {
                    if (Intrinsics.m123810e(str, enumC35430a.getValue())) {
                        EGDSMapPinData eGDSMapPinData2 = new EGDSMapPinData(mapFeature.getIsHighlighted(), mapFeature.getShouldShowPreferred(), new C77648e(m233921a(str)), "", null, 0, null, null, 240, null);
                        return this.useComposeMarkers ? C37918i.m113627w(eGDSMapPinData2, mapFeature, null, 2, null) : new EGMarker.BitmapMarker(C57261c.f227248a.m178538c(eGDSMapPinData2, this.context), mapFeature, mapFeature.getName());
                    }
                }
            }
            EGDSMapPinData eGDSMapPinData3 = new EGDSMapPinData(mapFeature.getIsHighlighted(), mapFeature.getShouldShowPreferred(), new C77653j(m233921a(str)), "", null, 0, null, null, 240, null);
            return this.useComposeMarkers ? C37918i.m113627w(eGDSMapPinData3, mapFeature, null, 2, null) : new EGMarker.BitmapMarker(C57261c.f227248a.m178541f(eGDSMapPinData3, this.context), mapFeature, mapFeature.getName());
        }
        return this.useComposeMarkers ? C37918i.m113627w(eGDSMapPinData, mapFeature, null, 2, null) : new EGMarker.BitmapMarker(C57261c.f227248a.m178539d(eGDSMapPinData, this.context), mapFeature, mapFeature.getName());
    }
}
