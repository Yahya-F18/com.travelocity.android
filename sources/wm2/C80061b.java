package wm2;

import android.content.res.Resources;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.maps.api.EGMarker;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MarkerFactory;
import com.expedia.android.maps.clustering.EGMapCluster;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18425f0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ir1.EnumC35430a;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import jr1.C37918i;
import ke.EgdsBasicMap;
import ke.EgdsMapFeature;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41081x;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import pk.ProductLocationMapContent;
import vc3.C77648e;
import vc3.C77650g;
import vc3.C77651h;
import vc3.C77652i;
import vc3.C77653j;
import vc3.C77654k;
import vc3.C77656m;
import vc3.EGDSMapPinData;
import wm2.C80061b;

/* compiled from: LodgingMarkerFactory.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J!\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\u00162\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\u00020\u00162\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\u001a2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b&\u0010!J)\u0010(\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u00162\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020-0,8\u0006¢\u0006\f\n\u0004\b&\u0010.\u001a\u0004\b/\u00100¨\u00062"}, m122960d2 = {"Lwm2/b;", "Lcom/expedia/android/maps/api/MarkerFactory;", "Lpk/l0;", "productMap", "Landroid/content/res/Resources;", "resources", "<init>", "(Lpk/l0;Landroid/content/res/Resources;)V", "Lcom/expedia/android/maps/api/MapFeature;", "mapFeature", "", "", "qualifiers", "Lke/d1;", "egdsMapFeature", "Lcom/expedia/android/maps/api/EGMarker;", PhoneLaunchActivity.TAG, "(Lcom/expedia/android/maps/api/MapFeature;Ljava/util/Set;Lke/d1;)Lcom/expedia/android/maps/api/EGMarker;", "d", "Lcom/expedia/android/maps/api/EGMarker$ComposeObfuscateMarker;", "e", "(Lcom/expedia/android/maps/api/MapFeature;Lke/d1;)Lcom/expedia/android/maps/api/EGMarker$ComposeObfuscateMarker;", "", "j", "(Ljava/util/Set;)I", "h", "", "i", "(Ljava/util/Set;)Z", PillElement.JSON_PROPERTY_LABEL, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;", "generateEGMarker", "(Lcom/expedia/android/maps/api/MapFeature;)Lcom/expedia/android/maps/api/EGMarker;", "Lcom/expedia/android/maps/clustering/EGMapCluster;", "cluster", "generateClusterMarker", "(Lcom/expedia/android/maps/clustering/EGMapCluster;)Lcom/expedia/android/maps/api/EGMarker;", "b", "productIcon", "g", "(Lcom/expedia/android/maps/api/MapFeature;ILke/d1;)Lcom/expedia/android/maps/api/EGMarker;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/content/res/Resources;", "", "Lke/n0$g;", "Ljava/util/List;", "getMarkerData", "()Ljava/util/List;", "markerData", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wm2.b */
/* loaded from: classes2.dex */
public final class C80061b implements MarkerFactory {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Resources resources;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<EgdsBasicMap.Marker> markerData;

    /* compiled from: LodgingMarkerFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wm2.b$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ MapFeature f330725d;

        /* renamed from: e */
        public final /* synthetic */ C80061b f330726e;

        public a(MapFeature mapFeature, C80061b c80061b) {
            this.f330725d = mapFeature;
            this.f330726e = c80061b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m252858h(boolean z14) {
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m252859g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(111693314, i14, -1, "com.eg.shareduicomponents.product.location.map.markerFactory.LodgingMarkerFactory.generateObfuscatedPriceMarker.<anonymous> (LodgingMarkerFactory.kt:119)");
            }
            boolean isHighlighted = this.f330725d.getIsHighlighted();
            C77656m c77656m = C77656m.f316720a;
            boolean shouldShowPreferred = this.f330725d.getShouldShowPreferred();
            String strM252848c = this.f330726e.m252848c(this.f330725d.getPrice());
            interfaceC3048a.mo12271u(-571705413);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: wm2.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C80061b.a.m252858h(((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18425f0.m45876a(null, strM252848c, null, c77656m, isHighlighted, shouldShowPreferred, null, null, (Function1) objMo12199O, interfaceC3048a, (C77656m.f316721b << 9) | 100663296, 197);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m252859g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    public C80061b(@NotNull ProductLocationMapContent productMap, @NotNull Resources resources) {
        Intrinsics.checkNotNullParameter(productMap, "productMap");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.resources = resources;
        this.markerData = productMap.getEgdsBasicMap().getEgdsBasicMap().m120770i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final String m252848c(String label) {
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

    /* renamed from: d */
    private final EGMarker m252849d(MapFeature mapFeature, Set<String> qualifiers, EgdsMapFeature egdsMapFeature) {
        return C37918i.m113628x(new EGDSMapPinData(mapFeature.getIsHighlighted(), mapFeature.getShouldShowPreferred(), new C77654k(m252852h(qualifiers), C42759h.m134762p(0), null), m252848c(mapFeature.getName()), null, 0, null, null, 240, null), mapFeature, egdsMapFeature, this.resources, null, 8, null);
    }

    /* renamed from: e */
    private final EGMarker.ComposeObfuscateMarker m252850e(MapFeature mapFeature, EgdsMapFeature egdsMapFeature) {
        InterfaceC76973a interfaceC76973aM241306c = C76975c.m241306c(111693314, true, new a(mapFeature, this));
        String strM113616l = egdsMapFeature != null ? C37918i.m113616l(egdsMapFeature, this.resources) : null;
        if (strM113616l == null) {
            strM113616l = "";
        }
        return new EGMarker.ComposeObfuscateMarker(interfaceC76973aM241306c, mapFeature, null, strM113616l, 4, null);
    }

    /* renamed from: f */
    private final EGMarker m252851f(MapFeature mapFeature, Set<String> qualifiers, EgdsMapFeature egdsMapFeature) {
        return C37918i.m113628x(new EGDSMapPinData(mapFeature.getIsHighlighted(), mapFeature.getShouldShowPreferred(), new C77648e(m252854j(qualifiers)), m252853i(qualifiers) ? m252848c(mapFeature.getName()) : "", null, 0, null, null, 240, null), mapFeature, egdsMapFeature, this.resources, null, 8, null);
    }

    /* renamed from: h */
    private final int m252852h(Set<String> qualifiers) {
        return (qualifiers.contains(EnumC35430a.f135336C.getValue()) || qualifiers.contains(EnumC35430a.f135337D.getValue())) ? C18376R.drawable.icon__lob_vacation_rentals : qualifiers.contains(EnumC35430a.f135354o.getValue()) ? C18376R.drawable.icon__lob_hotels : C18376R.drawable.icon__lob_hotels;
    }

    /* renamed from: i */
    private final boolean m252853i(Set<String> qualifiers) {
        return qualifiers.contains(EnumC35430a.f135363x.getValue()) || qualifiers.contains(EnumC35430a.f135347h.getValue()) || qualifiers.contains(EnumC35430a.f135355p.getValue());
    }

    /* renamed from: j */
    private final int m252854j(Set<String> qualifiers) {
        return qualifiers.contains(EnumC35430a.f135347h.getValue()) ? C18376R.drawable.icon__lob_flights : qualifiers.contains(EnumC35430a.f135353n.getValue()) ? C18376R.drawable.icon__shopping_cart : qualifiers.contains(EnumC35430a.f135356q.getValue()) ? C18376R.drawable.icon__train : qualifiers.contains(EnumC35430a.f135334A.getValue()) ? C18376R.drawable.icon__directions_bus : qualifiers.contains(EnumC35430a.f135364y.getValue()) ? C18376R.drawable.icon__local_dining : C18376R.drawable.icon__circle_filled;
    }

    /* renamed from: b */
    public final EGMarker m252855b(MapFeature mapFeature) {
        return C37918i.m113623s(new EGDSMapPinData(mapFeature.getIsHighlighted(), false, new C77652i(C18515R.drawable.icon__star), mapFeature.getName(), null, 0, null, null, 242, null), mapFeature, mapFeature.getName());
    }

    /* renamed from: g */
    public final EGMarker m252856g(MapFeature mapFeature, int productIcon, EgdsMapFeature egdsMapFeature) {
        return C37918i.m113628x(new EGDSMapPinData(mapFeature.getIsHighlighted(), mapFeature.getShouldShowPreferred(), new C77653j(productIcon), m252848c(mapFeature.getName()), null, 0, null, null, 240, null), mapFeature, egdsMapFeature, this.resources, null, 8, null);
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
        EgdsMapFeature egdsMapFeature;
        Object next;
        EgdsBasicMap.OnEGDSMapFeature onEGDSMapFeature;
        EgdsMapFeature egdsMapFeature2;
        Intrinsics.checkNotNullParameter(mapFeature, "mapFeature");
        Set<String> set = mapFeature.get_qualifiers();
        Iterator<T> it = this.markerData.iterator();
        while (true) {
            egdsMapFeature = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            EgdsBasicMap.OnEGDSMapFeature onEGDSMapFeature2 = ((EgdsBasicMap.Marker) next).getOnEGDSMapFeature();
            if (Intrinsics.m123810e((onEGDSMapFeature2 == null || (egdsMapFeature2 = onEGDSMapFeature2.getEgdsMapFeature()) == null) ? null : egdsMapFeature2.getId(), mapFeature.getId())) {
                break;
            }
        }
        EgdsBasicMap.Marker marker = (EgdsBasicMap.Marker) next;
        if (marker != null && (onEGDSMapFeature = marker.getOnEGDSMapFeature()) != null) {
            egdsMapFeature = onEGDSMapFeature.getEgdsMapFeature();
        }
        Set setM123634j = C41081x.m123634j(EnumC35430a.f135356q.getValue(), EnumC35430a.f135334A.getValue(), EnumC35430a.f135364y.getValue(), EnumC35430a.f135353n.getValue(), EnumC35430a.f135363x.getValue(), EnumC35430a.f135355p.getValue(), EnumC35430a.f135347h.getValue());
        if (C37918i.m113618n(mapFeature)) {
            return m252855b(mapFeature);
        }
        Set<String> set2 = set;
        if (!(set2 instanceof Collection) || !set2.isEmpty()) {
            Iterator<T> it4 = set2.iterator();
            while (it4.hasNext()) {
                if (setM123634j.contains((String) it4.next())) {
                    return m252851f(mapFeature, set, egdsMapFeature);
                }
            }
        }
        return (set.contains(EnumC35430a.f135359t.getValue()) || set.contains(EnumC35430a.f135358s.getValue())) ? m252849d(mapFeature, set, egdsMapFeature) : set.contains(EnumC35430a.f135360u.getValue()) ? m252850e(mapFeature, egdsMapFeature) : set.contains(EnumC35430a.f135354o.getValue()) ? m252856g(mapFeature, C18376R.drawable.icon__lob_hotels, egdsMapFeature) : (set.contains(EnumC35430a.f135337D.getValue()) || set.contains(EnumC35430a.f135336C.getValue())) ? m252856g(mapFeature, C18376R.drawable.icon__lob_vacation_rentals, egdsMapFeature) : C37918i.m113628x(new EGDSMapPinData(mapFeature.getIsHighlighted(), mapFeature.getShouldShowPreferred(), C77650g.f316713a, "", null, 0, null, null, 240, null), mapFeature, egdsMapFeature, this.resources, null, 8, null);
    }
}
