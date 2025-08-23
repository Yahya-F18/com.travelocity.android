package fg2;

import ah2.LodgingMapConfigData;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import cr1.InterfaceC20535a;
import fg2.InterfaceC27251x;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mr1.C53095d;
import org.jetbrains.annotations.NotNull;
import p302hy.PropertyMapQuery;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import sb2.C68171b;
import sb2.C68174e;
import sb3.AbstractC68185j;
import sy.PropertyMapCallToAction;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import yq1.C85930k0;
import yq1.DynamicMapEventMetadata;

/* compiled from: LodgingPropertyMap.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aI\u0010\u000b\u001a\u00020\t2\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aI\u0010\r\u001a\u00020\t2\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0007¢\u0006\u0004\b\r\u0010\f\u001a[\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00020\u00052\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\t0\u00072\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u000f\u0010\u001c\u001a\u00020\tH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a_\u0010%\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u00192\b\u0010!\u001a\u0004\u0018\u00010\u00152\u0006\u0010\"\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0\u00172\b\b\u0002\u0010$\u001a\u00020\u0005H\u0007¢\u0006\u0004\b%\u0010&\u001a1\u0010+\u001a\u00020\t2\b\b\u0002\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u00152\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020\t0\u0017H\u0007¢\u0006\u0004\b+\u0010,¨\u0006.²\u0006\u0010\u0010!\u001a\u0004\u0018\u00010\u00158\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\"\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\f\u0010 \u001a\u00020\u00198\nX\u008a\u0084\u0002²\u0006\u000e\u0010-\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Luz2/d;", "Lhy/a$c;", "propertyMap", "Lah2/k0;", "lodgingMapConfig", "", "hideActions", "Lkotlin/Function1;", "Lfg2/x;", "", "interaction", "s", "(Luz2/d;Lah2/k0;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "D", "Landroid/content/Context;", "context", "Ltz2/u;", "telemetryProvider", "Lhy/a$j;", "mapSummary", "isMapOpenedFromSRP", "", "onMapFeatureClickListener", "Lkotlin/Function0;", "onMapClickListener", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "Q", "(Landroid/content/Context;Ltz2/u;Lhy/a$j;Lah2/k0;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "O", "(Landroidx/compose/runtime/a;I)V", "Lhy/a$e;", "map", "egMapConfiguration", "selectedFeatureId", "shouldShowChooseARoomCTA", "cardDismissAction", "isMapOpenedOnSRP", "u", "(Lhy/a$e;Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", PillElement.JSON_PROPERTY_LABEL, "onClick", "p", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "isDynamicMapCardVisible", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fg2.q */
/* loaded from: classes19.dex */
public final class C27244q {

    /* compiled from: LodgingPropertyMap.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fg2.q$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f99689d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2021k f99690e;

        /* renamed from: f */
        public final /* synthetic */ PropertyMapQuery.Map f99691f;

        /* renamed from: g */
        public final /* synthetic */ DynamicMapEventMetadata f99692g;

        /* renamed from: h */
        public final /* synthetic */ Function1<InterfaceC27251x, Unit> f99693h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f99694i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(String str, InterfaceC2021k interfaceC2021k, PropertyMapQuery.Map map, DynamicMapEventMetadata dynamicMapEventMetadata, Function1<? super InterfaceC27251x, Unit> function1, Function0<Unit> function0) {
            this.f99689d = str;
            this.f99690e = interfaceC2021k;
            this.f99691f = map;
            this.f99692g = dynamicMapEventMetadata;
            this.f99693h = function1;
            this.f99694i = function0;
        }

        /* renamed from: a */
        public final void m80750a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1371729190, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyDetailMap.LodgingPropertyMapContainer.<anonymous>.<anonymous>.<anonymous> (LodgingPropertyMap.kt:230)");
            }
            String str = this.f99689d;
            if (str != null) {
                InterfaceC2021k interfaceC2021k = this.f99690e;
                PropertyMapQuery.Map map = this.f99691f;
                DynamicMapEventMetadata dynamicMapEventMetadata = this.f99692g;
                Function1<InterfaceC27251x, Unit> function1 = this.f99693h;
                Function0<Unit> function0 = this.f99694i;
                Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                C27250w.m80756f(interfaceC2021k.mo7508d(C1998d1.m7352o(modifierM7573h, c18518c.m48120B5(interfaceC3048a, i15), 0.0f, c18518c.m48120B5(interfaceC3048a, i15), c18518c.m48120B5(interfaceC3048a, i15), 2, null), InterfaceC3070c.INSTANCE.m12800c()), str, map.m98592c(), dynamicMapEventMetadata, map.getEgdsBasicMap().getEgdsBasicMap().m120770i(), function1, function0, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m80750a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m80707A(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m80708B(Function1 function1) {
        function1.invoke(InterfaceC27251x.d.f99744a);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m80709C(PropertyMapQuery.Map map, EGMapConfiguration eGMapConfiguration, String str, boolean z14, Function1 function1, Function0 function0, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m80744u(map, eGMapConfiguration, str, z14, function1, function0, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00af  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m80710D(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p302hy.PropertyMapQuery.Data> r21, ah2.LodgingMapConfigData r22, boolean r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super fg2.InterfaceC27251x, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fg2.C27244q.m80710D(uz2.d, ah2.k0, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: E */
    public static final Unit m80711E(AbstractC76863d abstractC76863d, LodgingMapConfigData lodgingMapConfigData, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m80710D(abstractC76863d, lodgingMapConfigData, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m80712F(InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
        m80718L(interfaceC53449i1, null);
        m80720N(interfaceC53449i12, true);
        InterfaceC74590v.a.m234672f(interfaceC74590v, "HOT.Details.Map.Basemap.Clicked", "Map.Basemap.Clicked", "click", null, 8, null);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m80713G(boolean z14, Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, String featureId) {
        Intrinsics.checkNotNullParameter(featureId, "featureId");
        if (!z14) {
            m80718L(interfaceC53449i1, featureId);
        }
        m80720N(interfaceC53449i12, false);
        function1.invoke(InterfaceC27251x.e.f99745a);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final EGMapConfiguration m80714H(InterfaceC53449i1<EGMapConfiguration> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: I */
    public static final Unit m80715I(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
        m80718L(interfaceC53449i1, null);
        m80720N(interfaceC53449i12, true);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m80716J(AbstractC76863d abstractC76863d, LodgingMapConfigData lodgingMapConfigData, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m80710D(abstractC76863d, lodgingMapConfigData, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final String m80717K(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: L */
    public static final void m80718L(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: M */
    public static final boolean m80719M(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: N */
    public static final void m80720N(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: O */
    public static final void m80721O(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2104144559);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2104144559, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyDetailMap.LodgingPropertyMapLoading (LodgingPropertyMap.kt:156)");
            }
            C18422e0.m45866b(AbstractC68185j.c.f272777i, C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), null, interfaceC3048aMo12172C, AbstractC68185j.c.f272778j | 48, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fg2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27244q.m80722P(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: P */
    public static final Unit m80722P(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m80721O(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final EGMapConfiguration m80723Q(Context context, InterfaceC74589u interfaceC74589u, PropertyMapQuery.Summary summary, LodgingMapConfigData lodgingMapConfigData, boolean z14, Function1<? super String, Unit> function1, Function0<Unit> function0) {
        C68174e c68174e = C68174e.f272700a;
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return c68174e.m213889e(context, interfaceC74589u, new C68171b(summary, resources, z14), lodgingMapConfigData != null ? lodgingMapConfigData.getIsCameraMovesAnimated() : false, z14, function1, function0);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m80739p(androidx.compose.p019ui.Modifier r16, @org.jetbrains.annotations.NotNull final java.lang.String r17, kotlin.jvm.functions.Function0<kotlin.Unit> r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fg2.C27244q.m80739p(androidx.compose.ui.Modifier, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m80740q() {
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m80741r(Modifier modifier, String str, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m80739p(modifier, str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m80742s(@NotNull final AbstractC76863d<PropertyMapQuery.Data> propertyMap, LodgingMapConfigData lodgingMapConfigData, boolean z14, @NotNull final Function1<? super InterfaceC27251x, Unit> interaction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        LodgingMapConfigData lodgingMapConfigData2;
        boolean z15;
        final boolean z16;
        final LodgingMapConfigData lodgingMapConfigData3;
        Intrinsics.checkNotNullParameter(propertyMap, "propertyMap");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1873038589);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(propertyMap) : interfaceC3048aMo12172C.mo12203Q(propertyMap) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(lodgingMapConfigData) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            lodgingMapConfigData3 = lodgingMapConfigData;
            z16 = z14;
        } else {
            LodgingMapConfigData lodgingMapConfigData4 = i17 != 0 ? null : lodgingMapConfigData;
            boolean z17 = i18 != 0 ? false : z14;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1873038589, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyDetailMap.LodgingPropertyMap (LodgingPropertyMap.kt:59)");
            }
            if (propertyMap instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-636261726);
                int i19 = AbstractC76863d.Success.f311906j | (i16 & 112) | (i16 & 896) | (i16 & 7168);
                lodgingMapConfigData2 = lodgingMapConfigData4;
                z15 = z17;
                m80710D(propertyMap, lodgingMapConfigData2, z15, interaction, interfaceC3048aMo12172C, i19, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                lodgingMapConfigData2 = lodgingMapConfigData4;
                z15 = z17;
                if (propertyMap instanceof AbstractC76863d.Error) {
                    interfaceC3048aMo12172C.mo12271u(-159067643);
                    C85930k0.m269855b(null, interfaceC3048aMo12172C, 0, 1);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    if (!(propertyMap instanceof AbstractC76863d.Loading)) {
                        interfaceC3048aMo12172C.mo12271u(-159073406);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(-159066127);
                    m80721O(interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            z16 = z15;
            lodgingMapConfigData3 = lodgingMapConfigData2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fg2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27244q.m80743t(propertyMap, lodgingMapConfigData3, z16, interaction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m80743t(AbstractC76863d abstractC76863d, LodgingMapConfigData lodgingMapConfigData, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m80742s(abstractC76863d, lodgingMapConfigData, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:227:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x014a  */
    /* JADX WARN: Type inference failed for: r13v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m80744u(@org.jetbrains.annotations.NotNull final p302hy.PropertyMapQuery.Map r82, final com.expedia.android.maps.api.configuration.EGMapConfiguration r83, final java.lang.String r84, final boolean r85, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super fg2.InterfaceC27251x, kotlin.Unit> r86, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r87, boolean r88, androidx.compose.runtime.InterfaceC3048a r89, final int r90, final int r91) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fg2.C27244q.m80744u(hy.a$e, com.expedia.android.maps.api.configuration.EGMapConfiguration, java.lang.String, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final boolean m80745v(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: w */
    public static final void m80746w(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: x */
    public static final Unit m80747x(Function0 function0, InterfaceC53449i1 interfaceC53449i1, InterfaceC20535a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.m123810e(event, InterfaceC20535a.a.f70595a)) {
            m80746w(interfaceC53449i1, false);
        } else {
            if (!(event instanceof InterfaceC20535a.MapCardVisible)) {
                throw new NoWhenBranchMatchedException();
            }
            if (((InterfaceC20535a.MapCardVisible) event).getHeight() > 0) {
                m80746w(interfaceC53449i1, true);
                function0.invoke();
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m80748y(InterfaceC77835d interfaceC77835d) {
        interfaceC77835d.publish(C53095d.f212923a);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m80749z(Function1 function1, InterfaceC74590v interfaceC74590v, PropertyMapCallToAction propertyMapCallToAction) {
        function1.invoke(InterfaceC27251x.a.f99741a);
        C27228a.m80706i(interfaceC74590v, propertyMapCallToAction.getEvent());
        return Unit.f159932a;
    }
}
