package com.expedia.hotels.infosite.details.map.factory;

import android.content.res.Resources;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.maps.api.EGMarker;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MarkerFactory;
import com.expedia.android.maps.clustering.EGMapCluster;
import com.expedia.hotels.infosite.details.map.factory.SharedUILodgingMapPinFactory;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18425f0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ir1.EnumC35430a;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import jr1.C37918i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41081x;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import vc3.C77648e;
import vc3.C77650g;
import vc3.C77651h;
import vc3.C77653j;
import vc3.C77654k;
import vc3.C77656m;
import vc3.EGDSMapPinData;

/* compiled from: SharedUILodgingMapPinFactory.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0002J\u001e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\u001e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0016\u0010\u0012\u001a\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\u0016\u0010\u0014\u001a\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\u0016\u0010\u0015\u001a\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\u0010\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000eH\u0002J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001aH\u0016¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/map/factory/SharedUILodgingMapPinFactory;", "Lcom/expedia/android/maps/api/MarkerFactory;", "<init>", "()V", "generateEGMarker", "Lcom/expedia/android/maps/api/EGMarker;", "mapFeature", "Lcom/expedia/android/maps/api/MapFeature;", "generateProductMarker", "productIcon", "", "generatePlaceMarker", "qualifiers", "", "", "generateObfuscatedMarker", "generateObfuscatedPriceMarker", "Lcom/expedia/android/maps/api/EGMarker$ComposeObfuscateMarker;", "getMapPinLabel", "", "getMapPlacePinIcon", "getMapObfuscatedPinIcon", "generateMapPinText", PillElement.JSON_PROPERTY_LABEL, "generateClusterMarker", "cluster", "Lcom/expedia/android/maps/clustering/EGMapCluster;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SharedUILodgingMapPinFactory implements MarkerFactory {
    public static final int $stable = 0;

    /* compiled from: SharedUILodgingMapPinFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.hotels.infosite.details.map.factory.SharedUILodgingMapPinFactory$generateObfuscatedPriceMarker$1 */
    public static final class C154211 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ MapFeature $mapFeature;
        final /* synthetic */ SharedUILodgingMapPinFactory this$0;

        public C154211(MapFeature mapFeature, SharedUILodgingMapPinFactory sharedUILodgingMapPinFactory) {
            this.$mapFeature = mapFeature;
            this.this$0 = sharedUILodgingMapPinFactory;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(boolean z14) {
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-37115214, i14, -1, "com.expedia.hotels.infosite.details.map.factory.SharedUILodgingMapPinFactory.generateObfuscatedPriceMarker.<anonymous> (SharedUILodgingMapPinFactory.kt:91)");
            }
            boolean isHighlighted = this.$mapFeature.getIsHighlighted();
            C77656m c77656m = C77656m.f316720a;
            boolean shouldShowPreferred = this.$mapFeature.getShouldShowPreferred();
            String strGenerateMapPinText = this.this$0.generateMapPinText(this.$mapFeature.getPrice());
            interfaceC3048a.mo12271u(-1626398498);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.hotels.infosite.details.map.factory.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SharedUILodgingMapPinFactory.C154211.invoke$lambda$1$lambda$0(((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18425f0.m45876a(null, strGenerateMapPinText, null, c77656m, isHighlighted, shouldShowPreferred, null, null, (Function1) objMo12199O, interfaceC3048a, (C77656m.f316721b << 9) | 100663296, 197);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String generateMapPinText(String label) {
        List<String> listSplit$default = StringsKt.split$default(label, new String[]{" "}, false, 0, 6, null);
        StringBuilder sb4 = new StringBuilder();
        StringBuilder sb5 = new StringBuilder();
        int i14 = 1;
        for (String str : listSplit$default) {
            if (sb4.length() + str.length() > 20) {
                i14++;
                if (i14 > 3) {
                    break;
                }
                sb5.append((CharSequence) sb4);
                sb5.append("\n");
                sb4 = new StringBuilder();
            }
            sb4.append(str);
            sb4.append(" ");
        }
        sb5.append((CharSequence) sb4);
        if (i14 > 3) {
            sb5.append("....");
        }
        String string = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final EGMarker generateObfuscatedMarker(MapFeature mapFeature, Set<String> qualifiers) {
        return C37918i.m113627w(new EGDSMapPinData(mapFeature.getIsHighlighted(), mapFeature.getShouldShowPreferred(), new C77654k(getMapObfuscatedPinIcon(qualifiers), 0.0f, 2, null), generateMapPinText(mapFeature.getName()), null, 0, null, null, 240, null), mapFeature, null, 2, null);
    }

    private final EGMarker.ComposeObfuscateMarker generateObfuscatedPriceMarker(MapFeature mapFeature) {
        return new EGMarker.ComposeObfuscateMarker(C76975c.m241306c(-37115214, true, new C154211(mapFeature, this)), mapFeature, null, null, 12, null);
    }

    private final EGMarker generatePlaceMarker(MapFeature mapFeature, Set<String> qualifiers) {
        return C37918i.m113627w(new EGDSMapPinData(mapFeature.getIsHighlighted(), mapFeature.getShouldShowPreferred(), new C77648e(getMapPlacePinIcon(qualifiers)), getMapPinLabel(qualifiers) ? generateMapPinText(mapFeature.getName()) : "", null, 0, null, null, 240, null), mapFeature, null, 2, null);
    }

    private final EGMarker generateProductMarker(MapFeature mapFeature, int productIcon) {
        return C37918i.m113627w(new EGDSMapPinData(mapFeature.getIsHighlighted(), mapFeature.getShouldShowPreferred(), new C77653j(productIcon), generateMapPinText(mapFeature.getName()), null, 0, null, null, 240, null), mapFeature, null, 2, null);
    }

    private final int getMapObfuscatedPinIcon(Set<String> qualifiers) {
        return (qualifiers.contains(EnumC35430a.f135336C.getValue()) || qualifiers.contains(EnumC35430a.f135337D.getValue())) ? C18376R.drawable.icon__lob_vacation_rentals : qualifiers.contains(EnumC35430a.f135354o.getValue()) ? C18376R.drawable.icon__lob_hotels : C18376R.drawable.icon__lob_hotels;
    }

    private final boolean getMapPinLabel(Set<String> qualifiers) {
        return qualifiers.contains(EnumC35430a.f135363x.getValue()) || qualifiers.contains(EnumC35430a.f135347h.getValue()) || qualifiers.contains(EnumC35430a.f135355p.getValue());
    }

    private final int getMapPlacePinIcon(Set<String> qualifiers) {
        return qualifiers.contains(EnumC35430a.f135347h.getValue()) ? C18376R.drawable.icon__lob_flights : qualifiers.contains(EnumC35430a.f135353n.getValue()) ? C18376R.drawable.icon__shopping_cart : qualifiers.contains(EnumC35430a.f135356q.getValue()) ? C18376R.drawable.icon__train : qualifiers.contains(EnumC35430a.f135334A.getValue()) ? C18376R.drawable.icon__directions_bus : qualifiers.contains(EnumC35430a.f135364y.getValue()) ? C18376R.drawable.icon__local_dining : C18376R.drawable.icon__circle_filled;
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
        Set<String> set = mapFeature.get_qualifiers();
        Set setM123634j = C41081x.m123634j(EnumC35430a.f135356q.getValue(), EnumC35430a.f135334A.getValue(), EnumC35430a.f135364y.getValue(), EnumC35430a.f135353n.getValue(), EnumC35430a.f135363x.getValue(), EnumC35430a.f135355p.getValue(), EnumC35430a.f135347h.getValue());
        Set<String> set2 = set;
        if (!(set2 instanceof Collection) || !set2.isEmpty()) {
            Iterator<T> it = set2.iterator();
            while (it.hasNext()) {
                if (setM123634j.contains((String) it.next())) {
                    return generatePlaceMarker(mapFeature, set);
                }
            }
        }
        if (set.contains(EnumC35430a.f135359t.getValue()) || set.contains(EnumC35430a.f135358s.getValue())) {
            return generateObfuscatedMarker(mapFeature, set);
        }
        if (set.contains(EnumC35430a.f135360u.getValue())) {
            return generateObfuscatedPriceMarker(mapFeature);
        }
        if (set.contains(EnumC35430a.f135354o.getValue())) {
            return generateProductMarker(mapFeature, C18376R.drawable.icon__lob_hotels);
        }
        if (set.contains(EnumC35430a.f135337D.getValue()) || set.contains(EnumC35430a.f135336C.getValue())) {
            return generateProductMarker(mapFeature, C18376R.drawable.icon__lob_vacation_rentals);
        }
        return C37918i.m113627w(new EGDSMapPinData(mapFeature.getIsHighlighted(), mapFeature.getShouldShowPreferred(), C77650g.f316713a, "", null, 0, null, null, 240, null), mapFeature, null, 2, null);
    }
}
