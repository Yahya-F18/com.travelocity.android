package jr1;

import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.maps.api.EGMarker;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MapIdentifiable;
import com.expedia.android.maps.clustering.EGMapCluster;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.shareduicomponents.common.C9064R;
import ir1.EnumC35430a;
import jr3.C37921a;
import ke.EgdsMapFeature;
import ke3.C40307i0;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import le3.AbstractC43729c;
import le3.EGDSMapPinData;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import vc3.AbstractC77646c;
import vc3.C77648e;
import vc3.C77651h;
import vc3.C77652i;
import vc3.C77653j;
import vc3.C77654k;
import vc3.C77656m;
import vc3.C77657n;

/* compiled from: MarkerFactoryExtensions.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a%\u0010\r\u001a\u00020\t*\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a%\u0010\u000f\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0012*\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a%\u0010\u0019\u001a\u00020\u0018*\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a%\u0010\u001b\u001a\u00020\u0018*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0019\u0010\u001d\u001a\u00020\u0007*\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0011\u0010 \u001a\u00020\u001f*\u00020\u0001¢\u0006\u0004\b \u0010!\u001a\u0011\u0010\"\u001a\u00020\u001f*\u00020\u0001¢\u0006\u0004\b\"\u0010!\u001a\u001f\u0010$\u001a\u00020#*\u00020\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b$\u0010%\u001a\u0013\u0010(\u001a\u00020'*\u00020&H\u0002¢\u0006\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Lvc3/a;", "Lcom/expedia/android/maps/api/MapFeature;", "feature", "Lke/d1;", "egdsMapFeature", "Landroid/content/res/Resources;", "resources", "", "contentDescription", "Lcom/expedia/android/maps/api/EGMarker;", "t", "(Lvc3/a;Lcom/expedia/android/maps/api/MapFeature;Lke/d1;Landroid/content/res/Resources;Ljava/lang/String;)Lcom/expedia/android/maps/api/EGMarker;", "Lle3/a;", "r", "(Lle3/a;Lcom/expedia/android/maps/api/MapFeature;Ljava/lang/String;)Lcom/expedia/android/maps/api/EGMarker;", "s", "(Lvc3/a;Lcom/expedia/android/maps/api/MapFeature;Ljava/lang/String;)Lcom/expedia/android/maps/api/EGMarker;", "mapFeature", "Lkotlin/Pair;", "", "k", "(Lle3/a;Lcom/expedia/android/maps/api/MapFeature;Landroidx/compose/runtime/a;I)Lkotlin/Pair;", "Lcom/expedia/android/maps/clustering/EGMapCluster;", "cluster", "Lcom/expedia/android/maps/api/EGMarker$ComposableMarker;", "p", "(Lle3/a;Lcom/expedia/android/maps/clustering/EGMapCluster;Ljava/lang/String;)Lcom/expedia/android/maps/api/EGMarker$ComposableMarker;", "q", "(Lvc3/a;Lcom/expedia/android/maps/clustering/EGMapCluster;Ljava/lang/String;)Lcom/expedia/android/maps/api/EGMarker$ComposableMarker;", "l", "(Lke/d1;Landroid/content/res/Resources;)Ljava/lang/String;", "", "n", "(Lcom/expedia/android/maps/api/MapFeature;)Z", "m", "", "e", "(Lle3/a;Lcom/expedia/android/maps/api/MapFeature;Landroidx/compose/runtime/a;II)V", "Lvc3/c;", "Lle3/c;", "o", "(Lvc3/c;)Lle3/c;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jr1.i */
/* loaded from: classes18.dex */
public final class C37918i {

    /* compiled from: MarkerFactoryExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr1.i$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSMapPinData f145757d;

        /* renamed from: e */
        public final /* synthetic */ MapFeature f145758e;

        public a(EGDSMapPinData eGDSMapPinData, MapFeature mapFeature) {
            this.f145757d = eGDSMapPinData;
            this.f145758e = mapFeature;
        }

        /* renamed from: a */
        public final void m113629a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-857236981, i14, -1, "com.eg.shareduicomponents.common.map.util.toEGMarker.<anonymous> (MarkerFactoryExtensions.kt:93)");
            }
            C37918i.m113609e(this.f145757d, this.f145758e, interfaceC3048a, EGDSMapPinData.f175081i | (MapFeature.$stable << 3), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m113629a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: MarkerFactoryExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr1.i$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Pair<? extends Float, ? extends Float>> {

        /* renamed from: d */
        public final /* synthetic */ EGDSMapPinData f145759d;

        /* renamed from: e */
        public final /* synthetic */ MapFeature f145760e;

        public b(EGDSMapPinData eGDSMapPinData, MapFeature mapFeature) {
            this.f145759d = eGDSMapPinData;
            this.f145760e = mapFeature;
        }

        /* renamed from: a */
        public final Pair<Float, Float> m113630a(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1115604941);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1115604941, i14, -1, "com.eg.shareduicomponents.common.map.util.toEGMarker.<anonymous> (MarkerFactoryExtensions.kt:94)");
            }
            Pair<Float, Float> pairM113615k = C37918i.m113615k(this.f145759d, this.f145760e, interfaceC3048a, EGDSMapPinData.f175081i | (MapFeature.$stable << 3));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return pairM113615k;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Pair<? extends Float, ? extends Float> invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            return m113630a(interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: MarkerFactoryExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr1.i$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSMapPinData f145761d;

        /* renamed from: e */
        public final /* synthetic */ MapFeature f145762e;

        public c(EGDSMapPinData eGDSMapPinData, MapFeature mapFeature) {
            this.f145761d = eGDSMapPinData;
            this.f145762e = mapFeature;
        }

        /* renamed from: a */
        public final void m113631a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1692554658, i14, -1, "com.eg.shareduicomponents.common.map.util.toEGMarker.<anonymous> (MarkerFactoryExtensions.kt:100)");
            }
            C37918i.m113609e(this.f145761d, this.f145762e, interfaceC3048a, EGDSMapPinData.f175081i | (MapFeature.$stable << 3), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m113631a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: MarkerFactoryExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr1.i$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Pair<? extends Float, ? extends Float>> {

        /* renamed from: d */
        public final /* synthetic */ EGDSMapPinData f145763d;

        /* renamed from: e */
        public final /* synthetic */ MapFeature f145764e;

        public d(EGDSMapPinData eGDSMapPinData, MapFeature mapFeature) {
            this.f145763d = eGDSMapPinData;
            this.f145764e = mapFeature;
        }

        /* renamed from: a */
        public final Pair<Float, Float> m113632a(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(941448650);
            if (C3049b.m12463J()) {
                C3049b.m12472S(941448650, i14, -1, "com.eg.shareduicomponents.common.map.util.toEGMarker.<anonymous> (MarkerFactoryExtensions.kt:101)");
            }
            Pair<Float, Float> pairM113615k = C37918i.m113615k(this.f145763d, this.f145764e, interfaceC3048a, EGDSMapPinData.f175081i | (MapFeature.$stable << 3));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return pairM113615k;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Pair<? extends Float, ? extends Float> invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            return m113632a(interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: MarkerFactoryExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr1.i$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSMapPinData f145765d;

        public e(EGDSMapPinData eGDSMapPinData) {
            this.f145765d = eGDSMapPinData;
        }

        /* renamed from: a */
        public final void m113633a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1967319671, i14, -1, "com.eg.shareduicomponents.common.map.util.toEGMarker.<anonymous> (MarkerFactoryExtensions.kt:147)");
            }
            C37918i.m113609e(this.f145765d, null, interfaceC3048a, EGDSMapPinData.f175081i, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m113633a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: MarkerFactoryExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jr1.i$f */
    public static final class f implements Function2<InterfaceC3048a, Integer, Pair<? extends Float, ? extends Float>> {

        /* renamed from: d */
        public final /* synthetic */ EGDSMapPinData f145766d;

        public f(EGDSMapPinData eGDSMapPinData) {
            this.f145766d = eGDSMapPinData;
        }

        /* renamed from: a */
        public final Pair<Float, Float> m113634a(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(1708951711);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1708951711, i14, -1, "com.eg.shareduicomponents.common.map.util.toEGMarker.<anonymous> (MarkerFactoryExtensions.kt:148)");
            }
            Pair<Float, Float> pairM137268a = this.f145766d.m137268a(interfaceC3048a, EGDSMapPinData.f175081i);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return pairM137268a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Pair<? extends Float, ? extends Float> invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            return m113634a(interfaceC3048a, num.intValue());
        }
    }

    /* renamed from: e */
    public static final void m113609e(@NotNull final EGDSMapPinData eGDSMapPinData, MapFeature mapFeature, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        final MapFeature mapFeature2 = mapFeature;
        Intrinsics.checkNotNullParameter(eGDSMapPinData, "<this>");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-582611188);
        if ((Integer.MIN_VALUE & i15) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(eGDSMapPinData) : interfaceC3048aMo12172C.mo12203Q(eGDSMapPinData) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(mapFeature2) : interfaceC3048aMo12172C.mo12203Q(mapFeature2) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                mapFeature2 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-582611188, i16, -1, "com.eg.shareduicomponents.common.map.util.MapPin (MarkerFactoryExtensions.kt:203)");
            }
            boolean z14 = false;
            if (mapFeature2 != null && m113618n(mapFeature2)) {
                interfaceC3048aMo12172C.mo12271u(-82718623);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "spotlight-map-pin");
                String pinText = eGDSMapPinData.getPinText();
                String pinSubText = eGDSMapPinData.getPinSubText();
                AbstractC43729c.o oVar = new AbstractC43729c.o(C18515R.drawable.icon__star);
                boolean selected = eGDSMapPinData.getSelected();
                boolean saved = eGDSMapPinData.getSaved();
                String contentDescription = eGDSMapPinData.getContentDescription();
                interfaceC3048aMo12172C.mo12271u(-82706446);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: jr1.e
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C37918i.m113610f(((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C40307i0.m121036B(modifierM15206a, pinText, pinSubText, oVar, selected, saved, contentDescription, null, (Function1) objMo12199O, interfaceC3048aMo12172C, (AbstractC43729c.o.f175108d << 9) | 113246214, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (mapFeature2 != null && m113617m(mapFeature2)) {
                    z14 = true;
                }
                if (z14) {
                    interfaceC3048aMo12172C.mo12271u(1731144507);
                    Pair pairM122991a = Intrinsics.m123810e(mapFeature2.get_status(), MapIdentifiable.Status.Unavailable.INSTANCE) ? TuplesKt.m122991a("mini-pin-unavailable", AbstractC43729c.n.f175107b) : TuplesKt.m122991a("mini-pin-available", AbstractC43729c.l.f175105b);
                    String str = (String) pairM122991a.m122967a();
                    AbstractC43729c abstractC43729c = (AbstractC43729c) pairM122991a.m122968b();
                    Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, str);
                    String pinText2 = eGDSMapPinData.getPinText();
                    String pinSubText2 = eGDSMapPinData.getPinSubText();
                    boolean selected2 = eGDSMapPinData.getSelected();
                    boolean saved2 = eGDSMapPinData.getSaved();
                    String contentDescription2 = eGDSMapPinData.getContentDescription();
                    interfaceC3048aMo12172C.mo12271u(-82682990);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: jr1.f
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C37918i.m113611g(((Boolean) obj).booleanValue());
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C40307i0.m121036B(modifierM15206a2, pinText2, pinSubText2, abstractC43729c, selected2, saved2, contentDescription2, null, (Function1) objMo12199O2, interfaceC3048aMo12172C, (AbstractC43729c.f175095a << 9) | 113246208, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-82681623);
                    Modifier modifierM15206a3 = C3519q2.m15206a(Modifier.INSTANCE, "map-pin");
                    String pinText3 = eGDSMapPinData.getPinText();
                    String pinSubText3 = eGDSMapPinData.getPinSubText();
                    AbstractC43729c pinType = eGDSMapPinData.getPinType();
                    boolean selected3 = eGDSMapPinData.getSelected();
                    boolean saved3 = eGDSMapPinData.getSaved();
                    String contentDescription3 = eGDSMapPinData.getContentDescription();
                    interfaceC3048aMo12172C.mo12271u(-82671182);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new Function1() { // from class: jr1.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C37918i.m113612h(((Boolean) obj).booleanValue());
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C40307i0.m121036B(modifierM15206a3, pinText3, pinSubText3, pinType, selected3, saved3, contentDescription3, null, (Function1) objMo12199O3, interfaceC3048aMo12172C, (AbstractC43729c.f175095a << 9) | 113246214, 0);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jr1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37918i.m113613i(eGDSMapPinData, mapFeature2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m113610f(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m113611g(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m113612h(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m113613i(EGDSMapPinData eGDSMapPinData, MapFeature mapFeature, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m113609e(eGDSMapPinData, mapFeature, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Pair<Float, Float> m113615k(EGDSMapPinData eGDSMapPinData, MapFeature mapFeature, InterfaceC3048a interfaceC3048a, int i14) {
        Pair<Float, Float> pairM137268a;
        interfaceC3048a.mo12271u(686113036);
        if (C3049b.m12463J()) {
            C3049b.m12472S(686113036, i14, -1, "com.eg.shareduicomponents.common.map.util.calculateAnchor (MarkerFactoryExtensions.kt:122)");
        }
        if (m113618n(mapFeature)) {
            interfaceC3048a.mo12271u(-1076330315);
            pairM137268a = EGDSMapPinData.m137267c(eGDSMapPinData, false, false, new AbstractC43729c.f(C18515R.drawable.icon__star), eGDSMapPinData.getPinText(), null, 0, null, null, 243, null).m137268a(interfaceC3048a, EGDSMapPinData.f175081i);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1076160776);
            pairM137268a = eGDSMapPinData.m137268a(interfaceC3048a, EGDSMapPinData.f175081i | (i14 & 14));
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return pairM137268a;
    }

    @NotNull
    /* renamed from: l */
    public static final String m113616l(@NotNull EgdsMapFeature egdsMapFeature, @NotNull Resources resources) {
        Intrinsics.checkNotNullParameter(egdsMapFeature, "<this>");
        Intrinsics.checkNotNullParameter(resources, "resources");
        C37921a c37921aM113653e = C37921a.m113653e(resources.getString(C9064R.string.map_pin_content_description_TEMPLATE));
        String onEnterAccessibilityMessage = egdsMapFeature.getOnEnterAccessibilityMessage();
        if (onEnterAccessibilityMessage == null && (onEnterAccessibilityMessage = egdsMapFeature.getText()) == null) {
            onEnterAccessibilityMessage = "";
        }
        return c37921aM113653e.m113662l("product", onEnterAccessibilityMessage).m113657b().toString();
    }

    /* renamed from: m */
    public static final boolean m113617m(@NotNull MapFeature mapFeature) {
        Intrinsics.checkNotNullParameter(mapFeature, "<this>");
        return mapFeature.getQualifiers().contains(EnumC35430a.f135341H.getValue()) && !mapFeature.getIsHighlighted();
    }

    /* renamed from: n */
    public static final boolean m113618n(@NotNull MapFeature mapFeature) {
        Intrinsics.checkNotNullParameter(mapFeature, "<this>");
        return !CollectionsKt.m123296A0(mapFeature.getQualifiers(), EnumC35430a.INSTANCE.m105827a()).isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: o */
    public static final AbstractC43729c m113619o(AbstractC77646c abstractC77646c) {
        Integer num = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (abstractC77646c instanceof C77656m) {
            return new AbstractC43729c.j(num, 1, objArr2 == true ? 1 : 0);
        }
        if (!(abstractC77646c instanceof C77654k)) {
            return abstractC77646c instanceof C77652i ? new AbstractC43729c.f(((C77652i) abstractC77646c).getIcon()) : abstractC77646c instanceof C77653j ? new AbstractC43729c.g(((C77653j) abstractC77646c).getIcon()) : abstractC77646c instanceof C77651h ? AbstractC43729c.e.f175098b : abstractC77646c instanceof C77648e ? new AbstractC43729c.b(((C77648e) abstractC77646c).getIcon()) : abstractC77646c instanceof C77657n ? new AbstractC43729c.m(((C77657n) abstractC77646c).getIcon()) : AbstractC43729c.d.f175097b;
        }
        C77654k c77654k = (C77654k) abstractC77646c;
        return new AbstractC43729c.h(c77654k.getIcon(), c77654k.getRingRadius(), objArr == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: p */
    public static final EGMarker.ComposableMarker m113620p(@NotNull EGDSMapPinData eGDSMapPinData, @NotNull EGMapCluster cluster, String str) {
        Intrinsics.checkNotNullParameter(eGDSMapPinData, "<this>");
        Intrinsics.checkNotNullParameter(cluster, "cluster");
        if (str == null) {
            str = "";
        }
        return new EGMarker.ComposableMarker(C76975c.m241306c(1967319671, true, new e(eGDSMapPinData)), cluster, new f(eGDSMapPinData), str);
    }

    @NotNull
    /* renamed from: q */
    public static final EGMarker.ComposableMarker m113621q(@NotNull vc3.EGDSMapPinData eGDSMapPinData, @NotNull EGMapCluster cluster, String str) {
        Intrinsics.checkNotNullParameter(eGDSMapPinData, "<this>");
        Intrinsics.checkNotNullParameter(cluster, "cluster");
        return m113620p(new EGDSMapPinData(eGDSMapPinData.getSelected(), eGDSMapPinData.getSaved(), m113619o(eGDSMapPinData.getPinType()), eGDSMapPinData.getPinText(), eGDSMapPinData.getPinSubText(), eGDSMapPinData.getObfuscateRingRadius(), str, null, 128, null), cluster, str);
    }

    @NotNull
    /* renamed from: r */
    public static final EGMarker m113622r(@NotNull EGDSMapPinData eGDSMapPinData, @NotNull MapFeature feature, String str) {
        Intrinsics.checkNotNullParameter(eGDSMapPinData, "<this>");
        Intrinsics.checkNotNullParameter(feature, "feature");
        if (eGDSMapPinData.getPinType() instanceof AbstractC43729c.h) {
            if (str == null) {
                str = "";
            }
            return new EGMarker.ComposeObfuscateMarker(C76975c.m241306c(-857236981, true, new a(eGDSMapPinData, feature)), feature, new b(eGDSMapPinData, feature), str);
        }
        if (str == null) {
            str = "";
        }
        return new EGMarker.ComposableMarker(C76975c.m241306c(1692554658, true, new c(eGDSMapPinData, feature)), feature, new d(eGDSMapPinData, feature), str);
    }

    @NotNull
    /* renamed from: s */
    public static final EGMarker m113623s(@NotNull vc3.EGDSMapPinData eGDSMapPinData, @NotNull MapFeature feature, String str) {
        Intrinsics.checkNotNullParameter(eGDSMapPinData, "<this>");
        Intrinsics.checkNotNullParameter(feature, "feature");
        return m113622r(new EGDSMapPinData(eGDSMapPinData.getSelected(), eGDSMapPinData.getSaved(), m113619o(eGDSMapPinData.getPinType()), eGDSMapPinData.getPinText(), eGDSMapPinData.getPinSubText(), eGDSMapPinData.getObfuscateRingRadius(), str, null, 128, null), feature, str);
    }

    @NotNull
    /* renamed from: t */
    public static final EGMarker m113624t(@NotNull vc3.EGDSMapPinData eGDSMapPinData, @NotNull MapFeature feature, EgdsMapFeature egdsMapFeature, @NotNull Resources resources, String str) {
        Intrinsics.checkNotNullParameter(eGDSMapPinData, "<this>");
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(resources, "resources");
        return m113622r(new EGDSMapPinData(eGDSMapPinData.getSelected(), eGDSMapPinData.getSaved(), m113619o(eGDSMapPinData.getPinType()), eGDSMapPinData.getPinText(), eGDSMapPinData.getPinSubText(), eGDSMapPinData.getObfuscateRingRadius(), str, null, 128, null), feature, str == null ? egdsMapFeature != null ? m113616l(egdsMapFeature, resources) : null : str);
    }

    /* renamed from: u */
    public static /* synthetic */ EGMarker.ComposableMarker m113625u(EGDSMapPinData eGDSMapPinData, EGMapCluster eGMapCluster, String str, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = null;
        }
        return m113620p(eGDSMapPinData, eGMapCluster, str);
    }

    /* renamed from: v */
    public static /* synthetic */ EGMarker.ComposableMarker m113626v(vc3.EGDSMapPinData eGDSMapPinData, EGMapCluster eGMapCluster, String str, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = null;
        }
        return m113621q(eGDSMapPinData, eGMapCluster, str);
    }

    /* renamed from: w */
    public static /* synthetic */ EGMarker m113627w(vc3.EGDSMapPinData eGDSMapPinData, MapFeature mapFeature, String str, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = null;
        }
        return m113623s(eGDSMapPinData, mapFeature, str);
    }

    /* renamed from: x */
    public static /* synthetic */ EGMarker m113628x(vc3.EGDSMapPinData eGDSMapPinData, MapFeature mapFeature, EgdsMapFeature egdsMapFeature, Resources resources, String str, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            str = null;
        }
        return m113624t(eGDSMapPinData, mapFeature, egdsMapFeature, resources, str);
    }
}
