package pz1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18439k0;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsBasicPill;
import ge.EgdsPillCommonFields;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.sg0;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;
import p746xn.DirectFeedbackMultiSelectGroup;
import p760y0.SnapshotStateMap;
import pz1.C61702l;
import qr1.C62963h;

/* compiled from: MultiSelectGroup.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001aL\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022)\b\u0002\u0010\u000b\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0004H\u0001¢\u0006\u0004\b\f\u0010\r\u001aL\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022)\b\u0002\u0010\u000b\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0004H\u0001¢\u0006\u0004\b\u000e\u0010\r\u001aL\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022)\b\u0002\u0010\u000b\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\r¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lxn/a;", "data", "Lkotlin/Function1;", "", "", "Lkotlin/ParameterName;", "name", "newValue", "", "onCheckChanged", "h", "(Landroidx/compose/ui/Modifier;Lxn/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "k", "o", "direct-feedback_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pz1.l */
/* loaded from: classes18.dex */
public final class C61702l {

    /* compiled from: MultiSelectGroup.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pz1.l$a */
    public static final class a implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DirectFeedbackMultiSelectGroup f245410d;

        /* renamed from: e */
        public final /* synthetic */ SnapshotStateMap<String, InterfaceC53449i1<Boolean>> f245411e;

        /* renamed from: f */
        public final /* synthetic */ Function1<List<String>, Unit> f245412f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(DirectFeedbackMultiSelectGroup directFeedbackMultiSelectGroup, SnapshotStateMap<String, InterfaceC53449i1<Boolean>> snapshotStateMap, Function1<? super List<String>, Unit> function1) {
            this.f245410d = directFeedbackMultiSelectGroup;
            this.f245411e = snapshotStateMap;
            this.f245412f = function1;
        }

        /* renamed from: h */
        public static final Unit m192485h(Function1 function1, SnapshotStateMap snapshotStateMap) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = snapshotStateMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (((Boolean) ((InterfaceC53449i1) entry.getValue()).getValue()).booleanValue()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayList = new ArrayList(linkedHashMap.size());
            Iterator it4 = linkedHashMap.entrySet().iterator();
            while (it4.hasNext()) {
                arrayList.add((String) ((Map.Entry) it4.next()).getKey());
            }
            function1.invoke(arrayList);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m192486g(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            Icon icon;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1823150677, i14, -1, "com.eg.shareduicomponents.directfeedback.composable.prompt.elements.MultiSelectGroupAsPills.<anonymous> (MultiSelectGroup.kt:103)");
            }
            List<DirectFeedbackMultiSelectGroup.MultiSelectOptionsAsPill> listM262985e = this.f245410d.m262985e();
            final SnapshotStateMap<String, InterfaceC53449i1<Boolean>> snapshotStateMap = this.f245411e;
            final Function1<List<String>, Unit> function1 = this.f245412f;
            for (DirectFeedbackMultiSelectGroup.MultiSelectOptionsAsPill multiSelectOptionsAsPill : listM262985e) {
                EgdsBasicPill egdsBasicPill = multiSelectOptionsAsPill.getEgdsPill().getEgdsBasicPill();
                InterfaceC53449i1<Boolean> interfaceC53449i1 = snapshotStateMap.get(egdsBasicPill != null ? egdsBasicPill.getValue() : null);
                interfaceC3048a2.mo12271u(-1488623224);
                if (interfaceC53449i1 != null) {
                    EgdsBasicPill egdsBasicPill2 = multiSelectOptionsAsPill.getEgdsPill().getEgdsBasicPill();
                    EgdsPillCommonFields egdsPillCommonFields = egdsBasicPill2 != null ? egdsBasicPill2.getEgdsPillCommonFields() : null;
                    interfaceC3048a2.mo12271u(-1943512532);
                    if (egdsPillCommonFields != null) {
                        Modifier modifierM7348k = C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048a2, C18518c.f60318b));
                        String primary = egdsPillCommonFields.getPrimary();
                        if (primary == null) {
                            primary = "";
                        }
                        String accessibility = egdsPillCommonFields.getAccessibility();
                        EgdsPillCommonFields.Icon icon2 = egdsPillCommonFields.getIcon();
                        String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
                        interfaceC3048a2.mo12271u(-1345378629);
                        Integer numM195972m = token != null ? C62963h.m195972m(token, null, interfaceC3048a2, 0, 1) : null;
                        interfaceC3048a2.mo12262r();
                        interfaceC3048a2.mo12271u(-152091315);
                        boolean zMo12268t = interfaceC3048a2.mo12268t(function1) | interfaceC3048a2.mo12268t(snapshotStateMap);
                        Object objMo12199O = interfaceC3048a2.mo12199O();
                        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function0() { // from class: pz1.k
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C61702l.a.m192485h(function1, snapshotStateMap);
                                }
                            };
                            interfaceC3048a2.mo12187I(objMo12199O);
                        }
                        interfaceC3048a2.mo12262r();
                        C18439k0.m46043b(primary, modifierM7348k, numM195972m, null, false, (Function0) objMo12199O, accessibility, false, interfaceC53449i1, null, interfaceC3048a2, 0, 664);
                    }
                    interfaceC3048a.mo12262r();
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a2 = interfaceC3048a;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m192486g(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: MultiSelectGroup.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pz1.l$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f245413a;

        static {
            int[] iArr = new int[sg0.values().length];
            try {
                iArr[sg0.f200776g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[sg0.f200778i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[sg0.f200777h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f245413a = iArr;
        }
    }

    /* renamed from: h */
    public static final void m192474h(Modifier modifier, @NotNull final DirectFeedbackMultiSelectGroup data, Function1<? super List<String>, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        final Function1<? super List<String>, Unit> function12;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1106439096);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            function12 = function1;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (i18 != 0) {
                interfaceC3048aMo12172C.mo12271u(-265817586);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: pz1.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C61702l.m192475i((List) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            Function1<? super List<String>, Unit> function13 = function1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1106439096, i16, -1, "com.eg.shareduicomponents.directfeedback.composable.prompt.elements.MultiSelectGroup (MultiSelectGroup.kt:28)");
            }
            int i19 = b.f245413a[data.getMultiSelectStyle().ordinal()];
            if (i19 == 1 || i19 == 2) {
                interfaceC3048aMo12172C.mo12271u(349744118);
                m192477k(modifier3, data, function13, interfaceC3048aMo12172C, i16 & 1022, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (i19 != 3) {
                    interfaceC3048aMo12172C.mo12271u(-265816276);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(349874907);
                m192481o(modifier3, data, function13, interfaceC3048aMo12172C, i16 & 1022, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
            function12 = function13;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pz1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61702l.m192476j(modifier2, data, function12, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m192475i(List list) {
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m192476j(Modifier modifier, DirectFeedbackMultiSelectGroup directFeedbackMultiSelectGroup, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m192474h(modifier, directFeedbackMultiSelectGroup, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x020e  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m192477k(androidx.compose.p019ui.Modifier r24, @org.jetbrains.annotations.NotNull final p746xn.DirectFeedbackMultiSelectGroup r25, kotlin.jvm.functions.Function1<? super java.util.List<java.lang.String>, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pz1.C61702l.m192477k(androidx.compose.ui.Modifier, xn.a, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m192478l(Function1 function1, SnapshotStateMap snapshotStateMap, EnumC78664a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it4 = snapshotStateMap.entrySet().iterator();
        while (it4.hasNext()) {
            Map.Entry entry = (Map.Entry) it4.next();
            if (((EnumC78664a) ((InterfaceC53449i1) entry.getValue()).getValue()).equals(EnumC78664a.On)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it5 = linkedHashMap.entrySet().iterator();
        while (it5.hasNext()) {
            arrayList.add((String) ((Map.Entry) it5.next()).getKey());
        }
        function1.invoke(arrayList);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m192479m(Modifier modifier, DirectFeedbackMultiSelectGroup directFeedbackMultiSelectGroup, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m192477k(modifier, directFeedbackMultiSelectGroup, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m192480n(List list) {
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m192481o(androidx.compose.p019ui.Modifier r22, @org.jetbrains.annotations.NotNull final p746xn.DirectFeedbackMultiSelectGroup r23, kotlin.jvm.functions.Function1<? super java.util.List<java.lang.String>, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pz1.C61702l.m192481o(androidx.compose.ui.Modifier, xn.a, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m192482p(List list) {
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m192483q(Modifier modifier, DirectFeedbackMultiSelectGroup directFeedbackMultiSelectGroup, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m192481o(modifier, directFeedbackMultiSelectGroup, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
