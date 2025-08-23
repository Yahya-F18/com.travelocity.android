package cd2;

import androidx.compose.animation.C1802b;
import androidx.compose.animation.C1827n;
import androidx.compose.animation.C1836s;
import androidx.compose.animation.InterfaceC1804c;
import androidx.compose.animation.InterfaceC1809e;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.AbstractC7950q2;
import cd2.C7890d3;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.EnumC52075c;
import p607t1.C71327f;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;

/* compiled from: SortFilterFloatingPill.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a3\u0010\r\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u000f\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a-\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u000f\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a²\u0006\u000e\u0010\u000b\u001a\u00020\n8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcd2/p2;", "config", "Lkotlin/Function1;", "Lcd2/q2;", "", "interaction", "s", "(Landroidx/compose/ui/Modifier;Lcd2/p2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "showMap", "onToggle", "p", "(ZLcd2/p2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "y", "(Landroidx/compose/runtime/a;I)V", "k", "(Lcd2/p2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "showFiltersOnListMode", "showFiltersOnMapMode", "B", "(ZZZ)Z", "Lmd3/c;", "A", "(Landroidx/compose/runtime/a;I)Lmd3/c;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cd2.d3 */
/* loaded from: classes19.dex */
public final class C7890d3 {

    /* compiled from: SortFilterFloatingPill.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: cd2.d3$a */
    public static final class a implements Function4<InterfaceC1804c, Boolean, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SortAndFilterFloatingPillConfig f40457d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Boolean, Unit> f40458e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(SortAndFilterFloatingPillConfig sortAndFilterFloatingPillConfig, Function1<? super Boolean, Unit> function1) {
            this.f40457d = sortAndFilterFloatingPillConfig;
            this.f40458e = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m32419i(String str, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, str);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m32420k(Function1 function1, SortAndFilterFloatingPillConfig sortAndFilterFloatingPillConfig) {
            function1.invoke(Boolean.valueOf(!sortAndFilterFloatingPillConfig.getShowMap()));
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m32421h(InterfaceC1804c AnimatedContent, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1103105103, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.MapListSection.<anonymous> (SortFilterFloatingPill.kt:106)");
            }
            SortAndFilterFloatingPillConfig sortAndFilterFloatingPillConfig = this.f40457d;
            String mapText = z14 ? sortAndFilterFloatingPillConfig.getMapText() : sortAndFilterFloatingPillConfig.getListText();
            int i15 = z14 ? C18515R.drawable.icon__map : C18515R.drawable.icon__view_list;
            final String contentDescriptionMap = z14 ? this.f40457d.getContentDescriptionMap() : this.f40457d.getContentDescriptionList();
            Modifier modifierM7574i = C2043r1.m7574i(Modifier.INSTANCE, C71327f.m223050a(C18515R.dimen.button__sizing__large, interfaceC3048a, 0));
            interfaceC3048a.mo12271u(-90769749);
            boolean zMo12268t = interfaceC3048a.mo12268t(contentDescriptionMap);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: cd2.b3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C7890d3.a.m32419i(contentDescriptionMap, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(modifierM7574i, false, (Function1) objMo12199O, 1, null), "SortFilterFloatingActionPill_Toggle_Button");
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(AbstractC82441k.b.f340271b, new AbstractC82436f.Leading(i15, null, 2, null), mapText, false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
            interfaceC3048a.mo12271u(-90758216);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f40458e) | interfaceC3048a.mo12268t(this.f40457d);
            final Function1<Boolean, Unit> function1 = this.f40458e;
            final SortAndFilterFloatingPillConfig sortAndFilterFloatingPillConfig2 = this.f40457d;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: cd2.c3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C7890d3.a.m32420k(function1, sortAndFilterFloatingPillConfig2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, modifierM15206a, null, interfaceC3048a, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1804c interfaceC1804c, Boolean bool, InterfaceC3048a interfaceC3048a, Integer num) {
            m32421h(interfaceC1804c, bool.booleanValue(), interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final EnumC52075c m32389A(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1319508995);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1319508995, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.getTextTheme (SortFilterFloatingPill.kt:198)");
        }
        EnumC52075c enumC52075c = C2654u.m10476a(interfaceC3048a, 0) ? EnumC52075c.f208134e : EnumC52075c.f208138i;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return enumC52075c;
    }

    /* renamed from: B */
    public static final boolean m32390B(boolean z14, boolean z15, boolean z16) {
        return z14 ? z15 : z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m32401k(final cd2.SortAndFilterFloatingPillConfig r22, kotlin.jvm.functions.Function1<? super cd2.AbstractC7950q2, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 694
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cd2.C7890d3.m32401k(cd2.p2, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m32402l(AbstractC7950q2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m32403m(Function1 function1) {
        function1.invoke(AbstractC7950q2.a.f40805a);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m32404n(SortAndFilterFloatingPillConfig sortAndFilterFloatingPillConfig, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, sortAndFilterFloatingPillConfig.getContentDescriptionFilterCount());
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m32405o(SortAndFilterFloatingPillConfig sortAndFilterFloatingPillConfig, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m32401k(sortAndFilterFloatingPillConfig, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m32406p(final boolean z14, final SortAndFilterFloatingPillConfig sortAndFilterFloatingPillConfig, final Function1<? super Boolean, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1399897166);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(sortAndFilterFloatingPillConfig) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1399897166, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.MapListSection (SortFilterFloatingPill.kt:98)");
            }
            Boolean boolValueOf = Boolean.valueOf(z14);
            interfaceC3048aMo12172C.mo12271u(463866291);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: cd2.u2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C7890d3.m32407q((InterfaceC1809e) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C1802b.m6341a(boolValueOf, null, (Function1) objMo12199O, null, null, null, C76975c.m241308e(1103105103, true, new a(sortAndFilterFloatingPillConfig, function1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 & 14) | 1573248, 58);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cd2.v2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7890d3.m32408r(z14, sortAndFilterFloatingPillConfig, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final C1827n m32407q(InterfaceC1809e AnimatedContent) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        return C1802b.m6345e(C1836s.m6522o(null, 0.0f, 3, null), C1836s.m6524q(null, 0.0f, 3, null));
    }

    /* renamed from: r */
    public static final Unit m32408r(boolean z14, SortAndFilterFloatingPillConfig sortAndFilterFloatingPillConfig, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m32406p(z14, sortAndFilterFloatingPillConfig, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m32409s(androidx.compose.p019ui.Modifier r24, @org.jetbrains.annotations.NotNull final cd2.SortAndFilterFloatingPillConfig r25, kotlin.jvm.functions.Function1<? super cd2.AbstractC7950q2, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cd2.C7890d3.m32409s(androidx.compose.ui.Modifier, cd2.p2, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m32410t(AbstractC7950q2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final boolean m32411u(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: v */
    public static final void m32412v(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: w */
    public static final Unit m32413w(Function1 function1, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m32412v(interfaceC53449i1, z14);
        if (m32411u(interfaceC53449i1)) {
            function1.invoke(AbstractC7950q2.b.f40806a);
        } else {
            function1.invoke(AbstractC7950q2.c.f40807a);
        }
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m32414x(Modifier modifier, SortAndFilterFloatingPillConfig sortAndFilterFloatingPillConfig, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m32409s(modifier, sortAndFilterFloatingPillConfig, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m32415y(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2008569689);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2008569689, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.VerticalDivider (SortFilterFloatingPill.kt:129)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i15)), interfaceC3048aMo12172C, 0);
            C2049t1.m7612a(C1882e.m6778d(C2043r1.m7589x(companion, c18518c.m48396k4(interfaceC3048aMo12172C, i15), c18518c.m48239Q4(interfaceC3048aMo12172C, i15)), C18516a.f60310a.m47307W0(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), interfaceC3048aMo12172C, 0);
            C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i15)), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cd2.w2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7890d3.m32416z(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m32416z(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m32415y(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
