package zw2;

import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.maps.api.EGMarker;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MarkerFactory;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import jr1.C37918i;
import ke.EgdsBasicMap;
import ke.EgdsMapFeature;
import ke3.C40307i0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import le3.AbstractC43729c;
import le3.EGDSMapPinData;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import zw2.C88789g;

/* compiled from: MarkerGenerator.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a?\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u001e\b\u0002\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nj\u0002`\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a%\u0010\u0016\u001a\u0004\u0018\u00010\u0015*\u00020\u00002\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a#\u0010\u001b\u001a\u00020\f*\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a#\u0010\u001d\u001a\u00020\f*\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/android/maps/api/MapFeature;", "Lzw2/b1;", "qualifier", "", "b", "(Lcom/expedia/android/maps/api/MapFeature;Lzw2/b1;)Z", "Landroid/content/res/Resources;", "resources", "Lzw2/x;", "mapData", "Lkotlin/Function2;", "Lle3/a;", "Lcom/expedia/android/maps/api/EGMarker;", "Lcom/eg/shareduicomponents/trips/tripsMap/EGMarkerGenerator;", "markerGenerator", "Lcom/expedia/android/maps/api/MarkerFactory;", "d", "(Landroid/content/res/Resources;Lzw2/x;Lkotlin/jvm/functions/Function2;)Lcom/expedia/android/maps/api/MarkerFactory;", "", "Lke/n0$g;", "markers", "Lke/d1;", "g", "(Lcom/expedia/android/maps/api/MapFeature;Ljava/util/List;)Lke/d1;", "feature", "", "description", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lle3/a;Lcom/expedia/android/maps/api/MapFeature;Ljava/lang/String;)Lcom/expedia/android/maps/api/EGMarker;", "h", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zw2.g */
/* loaded from: classes2.dex */
public final class C88789g {

    /* compiled from: MarkerGenerator.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zw2.g$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSMapPinData f367181d;

        /* renamed from: e */
        public final /* synthetic */ String f367182e;

        public a(EGDSMapPinData eGDSMapPinData, String str) {
            this.f367181d = eGDSMapPinData;
            this.f367182e = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m279025h(boolean z14) {
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m279026g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-869951011, i14, -1, "com.eg.shareduicomponents.trips.tripsMap.iconTextMarker.<anonymous> (MarkerGenerator.kt:51)");
            }
            boolean saved = this.f367181d.getSaved();
            String pinText = this.f367181d.getPinText();
            AbstractC43729c pinType = this.f367181d.getPinType();
            boolean selected = this.f367181d.getSelected();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "icon-text-tag");
            String str = this.f367182e;
            interfaceC3048a.mo12271u(-1165844607);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: zw2.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C88789g.a.m279025h(((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C40307i0.m121036B(modifierM15206a, pinText, null, pinType, selected, saved, str, null, (Function1) objMo12199O, interfaceC3048a, (AbstractC43729c.f175095a << 9) | 113246214, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m279026g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: MarkerGenerator.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zw2.g$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Pair<? extends Float, ? extends Float>> {

        /* renamed from: d */
        public final /* synthetic */ EGDSMapPinData f367183d;

        public b(EGDSMapPinData eGDSMapPinData) {
            this.f367183d = eGDSMapPinData;
        }

        /* renamed from: a */
        public final Pair<Float, Float> m279027a(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-2082967371);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2082967371, i14, -1, "com.eg.shareduicomponents.trips.tripsMap.iconTextMarker.<anonymous> (MarkerGenerator.kt:49)");
            }
            Pair<Float, Float> pairM137268a = this.f367183d.m137268a(interfaceC3048a, EGDSMapPinData.f175081i);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return pairM137268a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Pair<? extends Float, ? extends Float> invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            return m279027a(interfaceC3048a, num.intValue());
        }
    }

    /* renamed from: b */
    public static final boolean m279017b(@NotNull MapFeature mapFeature, @NotNull EnumC88776b1 qualifier) {
        Intrinsics.checkNotNullParameter(mapFeature, "<this>");
        Intrinsics.checkNotNullParameter(qualifier, "qualifier");
        return mapFeature.get_qualifiers().contains(qualifier.getQualifier());
    }

    @NotNull
    /* renamed from: c */
    public static final EGMarker m279018c(@NotNull EGDSMapPinData eGDSMapPinData, @NotNull MapFeature feature, @NotNull String description) {
        Intrinsics.checkNotNullParameter(eGDSMapPinData, "<this>");
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(description, "description");
        return eGDSMapPinData.getPinType() instanceof AbstractC43729c.j ? m279023h(eGDSMapPinData, feature, description) : C37918i.m113622r(eGDSMapPinData, feature, description);
    }

    @NotNull
    /* renamed from: d */
    public static final MarkerFactory m279019d(@NotNull Resources resources, @NotNull TripsFullScreenMapData mapData, @NotNull Function2<? super MapFeature, ? super EGDSMapPinData, ? extends EGMarker> markerGenerator) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(mapData, "mapData");
        Intrinsics.checkNotNullParameter(markerGenerator, "markerGenerator");
        return new C88828y0(markerGenerator);
    }

    /* renamed from: e */
    public static /* synthetic */ MarkerFactory m279020e(final Resources resources, final TripsFullScreenMapData tripsFullScreenMapData, Function2 function2, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            function2 = new Function2() { // from class: zw2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C88789g.m279021f(tripsFullScreenMapData, resources, (MapFeature) obj2, (EGDSMapPinData) obj3);
                }
            };
        }
        return m279019d(resources, tripsFullScreenMapData, function2);
    }

    /* renamed from: f */
    public static final EGMarker m279021f(TripsFullScreenMapData tripsFullScreenMapData, Resources resources, MapFeature mapFeature, EGDSMapPinData mapPinData) {
        Intrinsics.checkNotNullParameter(mapFeature, "mapFeature");
        Intrinsics.checkNotNullParameter(mapPinData, "mapPinData");
        EgdsBasicMap egdsBasicMapM279152c = tripsFullScreenMapData.m279152c();
        EgdsMapFeature egdsMapFeatureM279022g = m279022g(mapFeature, egdsBasicMapM279152c != null ? egdsBasicMapM279152c.m120770i() : null);
        String strM113616l = egdsMapFeatureM279022g != null ? C37918i.m113616l(egdsMapFeatureM279022g, resources) : null;
        if (strM113616l == null) {
            strM113616l = "";
        }
        return m279018c(mapPinData, mapFeature, strM113616l);
    }

    /* renamed from: g */
    public static final EgdsMapFeature m279022g(@NotNull MapFeature mapFeature, List<EgdsBasicMap.Marker> list) {
        Object next;
        EgdsBasicMap.OnEGDSMapFeature onEGDSMapFeature;
        EgdsMapFeature egdsMapFeature;
        Intrinsics.checkNotNullParameter(mapFeature, "<this>");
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
                return onEGDSMapFeature.getEgdsMapFeature();
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: h */
    public static final EGMarker m279023h(@NotNull EGDSMapPinData eGDSMapPinData, @NotNull MapFeature feature, @NotNull String description) {
        Intrinsics.checkNotNullParameter(eGDSMapPinData, "<this>");
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(description, "description");
        return new EGMarker.ComposableMarker(C76975c.m241306c(-869951011, true, new a(eGDSMapPinData, description)), feature, new b(eGDSMapPinData), description);
    }
}
