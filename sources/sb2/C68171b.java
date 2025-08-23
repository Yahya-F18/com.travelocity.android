package sb2;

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
import p302hy.PropertyMapQuery;
import p396l2.C42759h;
import p497oy.LodgingCard;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import sb2.C68171b;
import vc3.AbstractC77646c;
import vc3.C77648e;
import vc3.C77650g;
import vc3.C77651h;
import vc3.C77653j;
import vc3.C77654k;
import vc3.C77656m;
import vc3.EGDSMapPinData;

/* compiled from: LodgingMapPinFactory.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J3\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010!\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u001f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b!\u0010\"J/\u0010#\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u001f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b#\u0010\"J!\u0010%\u001a\u00020$2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\u00020\u00062\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u001fH\u0002¢\u0006\u0004\b'\u0010(J\u001d\u0010)\u001a\u00020\u00192\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u001fH\u0002¢\u0006\u0004\b)\u0010*J\u001d\u0010+\u001a\u00020\u00192\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u001fH\u0002¢\u0006\u0004\b+\u0010*J\u001f\u0010-\u001a\u00020,2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00101R\u0014\u00103\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00102R\u001c\u00107\u001a\n\u0012\u0004\u0012\u000205\u0018\u0001048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00106R\u001c\u00109\u001a\n\u0012\u0004\u0012\u000208\u0018\u0001048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00106¨\u0006:"}, m122960d2 = {"Lsb2/b;", "Lcom/expedia/android/maps/api/MarkerFactory;", "Lhy/a$j;", "propertyMap", "Landroid/content/res/Resources;", "resources", "", "disableText", "<init>", "(Lhy/a$j;Landroid/content/res/Resources;Z)V", "", PillElement.JSON_PROPERTY_LABEL, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/expedia/android/maps/api/MapFeature;", "mapFeature", "Lcom/expedia/android/maps/api/EGMarker;", "generateEGMarker", "(Lcom/expedia/android/maps/api/MapFeature;)Lcom/expedia/android/maps/api/EGMarker;", "b", "(Lcom/expedia/android/maps/api/MapFeature;)Ljava/lang/String;", "Lcom/expedia/android/maps/clustering/EGMapCluster;", "cluster", "generateClusterMarker", "(Lcom/expedia/android/maps/clustering/EGMapCluster;)Lcom/expedia/android/maps/api/EGMarker;", "", "productIcon", "Lke/d1;", "egdsMapFeature", "g", "(Lcom/expedia/android/maps/api/MapFeature;ILke/d1;Z)Lcom/expedia/android/maps/api/EGMarker;", "", "qualifiers", PhoneLaunchActivity.TAG, "(Lcom/expedia/android/maps/api/MapFeature;Ljava/util/Set;Lke/d1;)Lcom/expedia/android/maps/api/EGMarker;", "d", "Lcom/expedia/android/maps/api/EGMarker$ComposeObfuscateMarker;", "e", "(Lcom/expedia/android/maps/api/MapFeature;Lke/d1;)Lcom/expedia/android/maps/api/EGMarker$ComposeObfuscateMarker;", "j", "(Ljava/util/Set;)Z", "k", "(Ljava/util/Set;)I", "i", "Lvc3/c;", "l", "(ILcom/expedia/android/maps/api/MapFeature;)Lvc3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/content/res/Resources;", "Z", "Ljava/lang/String;", "propertyId", "", "Lhy/a$f;", "Ljava/util/List;", "mapCards", "Lke/n0$g;", "markerData", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sb2.b */
/* loaded from: classes19.dex */
public final class C68171b implements MarkerFactory {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Resources resources;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean disableText;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String propertyId;

    /* renamed from: d, reason: from kotlin metadata */
    public final List<PropertyMapQuery.MapCard> mapCards;

    /* renamed from: e, reason: from kotlin metadata */
    public final List<EgdsBasicMap.Marker> markerData;

    /* compiled from: LodgingMapPinFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sb2.b$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ MapFeature f272696d;

        /* renamed from: e */
        public final /* synthetic */ C68171b f272697e;

        public a(MapFeature mapFeature, C68171b c68171b) {
            this.f272696d = mapFeature;
            this.f272697e = c68171b;
        }

        /* renamed from: h */
        public static final Unit m213882h(boolean z14) {
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m213883g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1091548571, i14, -1, "com.eg.shareduicomponents.lodging.common.map.LodgingMapPinFactory.generateObfuscatedPriceMarker.<anonymous> (LodgingMapPinFactory.kt:134)");
            }
            boolean isHighlighted = this.f272696d.getIsHighlighted();
            C77656m c77656m = C77656m.f316720a;
            boolean shouldShowPreferred = this.f272696d.getShouldShowPreferred();
            String strM213870c = this.f272697e.m213870c(this.f272696d.getPrice());
            interfaceC3048a.mo12271u(997748949);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: sb2.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68171b.a.m213882h(((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18425f0.m45876a(null, strM213870c, null, c77656m, isHighlighted, shouldShowPreferred, null, null, (Function1) objMo12199O, interfaceC3048a, (C77656m.f316721b << 9) | 100663296, 197);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m213883g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    public C68171b(@NotNull PropertyMapQuery.Summary propertyMap, @NotNull Resources resources, boolean z14) {
        PropertyMapQuery.EgdsBasicMap egdsBasicMap;
        EgdsBasicMap egdsBasicMap2;
        Intrinsics.checkNotNullParameter(propertyMap, "propertyMap");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.resources = resources;
        this.disableText = z14;
        this.propertyId = propertyMap.getId();
        PropertyMapQuery.Map map = propertyMap.getMap();
        List<EgdsBasicMap.Marker> listM120770i = null;
        this.mapCards = map != null ? map.m98592c() : null;
        PropertyMapQuery.Map map2 = propertyMap.getMap();
        if (map2 != null && (egdsBasicMap = map2.getEgdsBasicMap()) != null && (egdsBasicMap2 = egdsBasicMap.getEgdsBasicMap()) != null) {
            listM120770i = egdsBasicMap2.m120770i();
        }
        this.markerData = listM120770i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final String m213870c(String label) {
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

    /* renamed from: h */
    public static /* synthetic */ EGMarker m213871h(C68171b c68171b, MapFeature mapFeature, int i14, EgdsMapFeature egdsMapFeature, boolean z14, int i15, Object obj) {
        if ((i15 & 8) != 0) {
            z14 = false;
        }
        return c68171b.m213876g(mapFeature, i14, egdsMapFeature, z14);
    }

    @NotNull
    /* renamed from: b */
    public final String m213872b(@NotNull MapFeature mapFeature) {
        LodgingCard lodgingCard;
        Intrinsics.checkNotNullParameter(mapFeature, "mapFeature");
        if (Intrinsics.m123810e(mapFeature.getId(), this.propertyId)) {
            return this.disableText ? "" : m213870c(mapFeature.getName());
        }
        List<PropertyMapQuery.MapCard> list = this.mapCards;
        Object obj = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                PropertyMapQuery.OnLodgingCard onLodgingCard = ((PropertyMapQuery.MapCard) next).getOnLodgingCard();
                if (Intrinsics.m123810e((onLodgingCard == null || (lodgingCard = onLodgingCard.getLodgingCard()) == null) ? null : lodgingCard.getId(), mapFeature.getId())) {
                    obj = next;
                    break;
                }
            }
            obj = (PropertyMapQuery.MapCard) obj;
        }
        return obj != null ? mapFeature.getPrice() : m213870c(mapFeature.getName());
    }

    /* renamed from: d */
    public final EGMarker m213873d(MapFeature mapFeature, Set<String> qualifiers, EgdsMapFeature egdsMapFeature) {
        return C37918i.m113628x(new EGDSMapPinData(mapFeature.getIsHighlighted(), mapFeature.getShouldShowPreferred(), new C77654k(m213877i(qualifiers), C42759h.m134762p(0), null), m213870c(mapFeature.getName()), null, 0, null, null, 240, null), mapFeature, egdsMapFeature, this.resources, null, 8, null);
    }

    /* renamed from: e */
    public final EGMarker.ComposeObfuscateMarker m213874e(MapFeature mapFeature, EgdsMapFeature egdsMapFeature) {
        InterfaceC76973a interfaceC76973aM241306c = C76975c.m241306c(1091548571, true, new a(mapFeature, this));
        String strM113616l = egdsMapFeature != null ? C37918i.m113616l(egdsMapFeature, this.resources) : null;
        if (strM113616l == null) {
            strM113616l = "";
        }
        return new EGMarker.ComposeObfuscateMarker(interfaceC76973aM241306c, mapFeature, null, strM113616l, 4, null);
    }

    /* renamed from: f */
    public final EGMarker m213875f(MapFeature mapFeature, Set<String> qualifiers, EgdsMapFeature egdsMapFeature) {
        return C37918i.m113628x(new EGDSMapPinData(mapFeature.getIsHighlighted(), mapFeature.getShouldShowPreferred(), new C77648e(m213879k(qualifiers)), m213878j(qualifiers) ? m213870c(mapFeature.getName()) : "", null, 0, null, null, 240, null), mapFeature, egdsMapFeature, this.resources, null, 8, null);
    }

    /* renamed from: g */
    public final EGMarker m213876g(MapFeature mapFeature, int productIcon, EgdsMapFeature egdsMapFeature, boolean disableText) {
        String onEnterAccessibilityMessage;
        EGDSMapPinData eGDSMapPinData = new EGDSMapPinData(mapFeature.getIsHighlighted(), mapFeature.getShouldShowPreferred(), m213880l(productIcon, mapFeature), m213872b(mapFeature), null, 0, null, null, 240, null);
        Resources resources = this.resources;
        String text = null;
        if (disableText) {
            if (egdsMapFeature != null && (onEnterAccessibilityMessage = egdsMapFeature.getOnEnterAccessibilityMessage()) != null) {
                text = onEnterAccessibilityMessage;
            } else if (egdsMapFeature != null) {
                text = egdsMapFeature.getText();
            }
        }
        return C37918i.m113624t(eGDSMapPinData, mapFeature, egdsMapFeature, resources, text);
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
        Object next;
        EgdsBasicMap.OnEGDSMapFeature onEGDSMapFeature;
        EgdsMapFeature egdsMapFeature;
        Intrinsics.checkNotNullParameter(mapFeature, "mapFeature");
        Set<String> set = mapFeature.get_qualifiers();
        List<EgdsBasicMap.Marker> list = this.markerData;
        EgdsMapFeature egdsMapFeature2 = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                EgdsBasicMap.OnEGDSMapFeature onEGDSMapFeature2 = ((EgdsBasicMap.Marker) next).getOnEGDSMapFeature();
                if (Intrinsics.m123810e((onEGDSMapFeature2 == null || (egdsMapFeature = onEGDSMapFeature2.getEgdsMapFeature()) == null) ? null : egdsMapFeature.getId(), mapFeature.getId())) {
                    break;
                }
            }
            EgdsBasicMap.Marker marker = (EgdsBasicMap.Marker) next;
            if (marker != null && (onEGDSMapFeature = marker.getOnEGDSMapFeature()) != null) {
                egdsMapFeature2 = onEGDSMapFeature.getEgdsMapFeature();
            }
        }
        EgdsMapFeature egdsMapFeature3 = egdsMapFeature2;
        Set setM123634j = C41081x.m123634j(EnumC35430a.f135356q.getValue(), EnumC35430a.f135334A.getValue(), EnumC35430a.f135364y.getValue(), EnumC35430a.f135353n.getValue(), EnumC35430a.f135363x.getValue(), EnumC35430a.f135355p.getValue(), EnumC35430a.f135347h.getValue(), EnumC35430a.f135338E.getValue());
        Set<String> set2 = set;
        if (!(set2 instanceof Collection) || !set2.isEmpty()) {
            Iterator<T> it4 = set2.iterator();
            while (it4.hasNext()) {
                if (setM123634j.contains((String) it4.next())) {
                    return m213875f(mapFeature, set, egdsMapFeature3);
                }
            }
        }
        return (set.contains(EnumC35430a.f135359t.getValue()) || set.contains(EnumC35430a.f135358s.getValue())) ? m213873d(mapFeature, set, egdsMapFeature3) : set.contains(EnumC35430a.f135360u.getValue()) ? m213874e(mapFeature, egdsMapFeature3) : set.contains(EnumC35430a.f135354o.getValue()) ? m213876g(mapFeature, C18376R.drawable.icon__lob_hotels, egdsMapFeature3, this.disableText) : (set.contains(EnumC35430a.f135337D.getValue()) || set.contains(EnumC35430a.f135336C.getValue())) ? m213871h(this, mapFeature, C18376R.drawable.icon__lob_vacation_rentals, egdsMapFeature3, false, 8, null) : C37918i.m113628x(new EGDSMapPinData(mapFeature.getIsHighlighted(), mapFeature.getShouldShowPreferred(), C77650g.f316713a, "", null, 0, null, null, 240, null), mapFeature, egdsMapFeature3, this.resources, null, 8, null);
    }

    /* renamed from: i */
    public final int m213877i(Set<String> qualifiers) {
        return (qualifiers.contains(EnumC35430a.f135336C.getValue()) || qualifiers.contains(EnumC35430a.f135337D.getValue())) ? C18376R.drawable.icon__lob_vacation_rentals : qualifiers.contains(EnumC35430a.f135354o.getValue()) ? C18376R.drawable.icon__lob_hotels : C18376R.drawable.icon__lob_hotels;
    }

    /* renamed from: j */
    public final boolean m213878j(Set<String> qualifiers) {
        return qualifiers.contains(EnumC35430a.f135363x.getValue()) || qualifiers.contains(EnumC35430a.f135347h.getValue()) || qualifiers.contains(EnumC35430a.f135355p.getValue()) || qualifiers.contains(EnumC35430a.f135338E.getValue());
    }

    /* renamed from: k */
    public final int m213879k(Set<String> qualifiers) {
        return qualifiers.contains(EnumC35430a.f135347h.getValue()) ? C18376R.drawable.icon__lob_flights : qualifiers.contains(EnumC35430a.f135353n.getValue()) ? C18376R.drawable.icon__shopping_cart : qualifiers.contains(EnumC35430a.f135356q.getValue()) ? C18376R.drawable.icon__train : qualifiers.contains(EnumC35430a.f135334A.getValue()) ? C18376R.drawable.icon__directions_bus : qualifiers.contains(EnumC35430a.f135364y.getValue()) ? C18376R.drawable.icon__local_dining : C18376R.drawable.icon__circle_filled;
    }

    /* renamed from: l */
    public final AbstractC77646c m213880l(int productIcon, MapFeature mapFeature) {
        LodgingCard lodgingCard;
        if (Intrinsics.m123810e(mapFeature.getId(), this.propertyId)) {
            return new C77653j(productIcon);
        }
        List<PropertyMapQuery.MapCard> list = this.mapCards;
        Object obj = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                PropertyMapQuery.OnLodgingCard onLodgingCard = ((PropertyMapQuery.MapCard) next).getOnLodgingCard();
                if (Intrinsics.m123810e((onLodgingCard == null || (lodgingCard = onLodgingCard.getLodgingCard()) == null) ? null : lodgingCard.getId(), mapFeature.getId())) {
                    obj = next;
                    break;
                }
            }
            obj = (PropertyMapQuery.MapCard) obj;
        }
        return obj != null ? C77656m.f316720a : new C77653j(productIcon);
    }
}
