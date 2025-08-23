package com.expedia.android.maps.google;

import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.polygons.MultiPolygon;
import com.expedia.android.maps.polygons.Polygon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;
import wp3.C80150a2;

/* compiled from: GooglePolygon.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/android/maps/polygons/MultiPolygon;", "multiPolygon", "Lkotlin/Function0;", "", "onPolygonClick", "GooglePolygon", "(Lcom/expedia/android/maps/polygons/MultiPolygon;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class GooglePolygonKt {
    public static final void GooglePolygon(@NotNull final MultiPolygon multiPolygon, @NotNull final Function0<Unit> onPolygonClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(multiPolygon, "multiPolygon");
        Intrinsics.checkNotNullParameter(onPolygonClick, "onPolygonClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-471057667);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(multiPolygon) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onPolygonClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-471057667, i15, -1, "com.expedia.android.maps.google.GooglePolygon (GooglePolygon.kt:11)");
            }
            Iterator it = multiPolygon.getPolygons().iterator();
            while (it.hasNext()) {
                Polygon polygon = (Polygon) it.next();
                List<EGLatLng> outerRing = polygon.getOuterRing();
                ArrayList arrayList = new ArrayList(C41064g.m123540y(outerRing, 10));
                Iterator<T> it4 = outerRing.iterator();
                while (it4.hasNext()) {
                    arrayList.add(EGGoogleMapExtensionsKt.toLatLng((EGLatLng) it4.next()));
                }
                List<List<EGLatLng>> holes = polygon.getHoles();
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(holes, 10));
                Iterator<T> it5 = holes.iterator();
                while (it5.hasNext()) {
                    List list = (List) it5.next();
                    ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list, 10));
                    Iterator it6 = list.iterator();
                    while (it6.hasNext()) {
                        arrayList3.add(EGGoogleMapExtensionsKt.toLatLng((EGLatLng) it6.next()));
                    }
                    arrayList2.add(arrayList3);
                }
                boolean clickable = multiPolygon.getClickable();
                long jM279855getFillColor0d7_KjU = multiPolygon.m279855getFillColor0d7_KjU();
                float fMo6765w1 = ((InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g())).mo6765w1(multiPolygon.m279857getStrokeWidthD9Ej5fM());
                long jM279856getStrokeColor0d7_KjU = multiPolygon.m279856getStrokeColor0d7_KjU();
                boolean geodesic = multiPolygon.getGeodesic();
                float zIndex = multiPolygon.getZIndex();
                interfaceC3048aMo12172C.mo12197N(-1374235152);
                Iterator it7 = it;
                boolean z14 = (i15 & 112) == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.android.maps.google.q0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return GooglePolygonKt.GooglePolygon$lambda$6$lambda$5$lambda$4(onPolygonClick, (com.google.android.gms.maps.model.Polygon) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12221Z();
                InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
                C80150a2.m253243a(arrayList, clickable, jM279855getFillColor0d7_KjU, geodesic, arrayList2, jM279856getStrokeColor0d7_KjU, 0, null, fMo6765w1, null, false, zIndex, (Function1) objMo12199O, interfaceC3048a3, 0, 0, 1728);
                i15 = i15;
                interfaceC3048aMo12172C = interfaceC3048a3;
                it = it7;
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.android.maps.google.r0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GooglePolygonKt.GooglePolygon$lambda$7(multiPolygon, onPolygonClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GooglePolygon$lambda$6$lambda$5$lambda$4(Function0 function0, com.google.android.gms.maps.model.Polygon it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GooglePolygon$lambda$7(MultiPolygon multiPolygon, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        GooglePolygon(multiPolygon, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
