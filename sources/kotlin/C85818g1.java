package kotlin;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18435i0;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.tokens.C18518c;
import cp2.LegalTextState;
import dd3.EnumC21643f;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xc3.EnumC82459c;
import zo2.ShowLegalTextBottomSheet;
import zo2.ShowLegalTextPopover;

/* compiled from: MonthlyPriceInsightsLegalText.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u001a;\u0010\t\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001a3\u0010\u000b\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u000f\u0010\r\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u000f\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lcp2/h;", "legalTextState", "Lkotlin/Function1;", "", "", "legalTextAction", "", "isPriceLoading", "isFullScreen", "o", "(Lcp2/h;Lkotlin/jvm/functions/Function1;ZZLandroidx/compose/runtime/a;I)V", "j", "(Lkotlin/jvm/functions/Function1;Lcp2/h;ZLandroidx/compose/runtime/a;I)V", "h", "(Landroidx/compose/runtime/a;I)V", "m", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yo2.g1 */
/* loaded from: classes2.dex */
public final class C85818g1 {
    /* renamed from: h */
    public static final void m269407h(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-473616609);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-473616609, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.LegalTextDivider (MonthlyPriceInsightsLegalText.kt:73)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18452r.m46347a(C2043r1.m7573h(companion, 0.0f, 1, null), interfaceC3048aMo12172C, 6);
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48489w1(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yo2.c1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85818g1.m269408i(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m269408i(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m269407h(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m269409j(final Function1<Object, Unit> function1, final LegalTextState legalTextState, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-340458264);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(legalTextState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-340458264, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.LegalTextLink (MonthlyPriceInsightsLegalText.kt:55)");
            }
            String legalTextStatic = legalTextState.getLegalTextStatic();
            EnumC82459c enumC82459c = EnumC82459c.f340384e;
            Modifier modifierM7350m = C1998d1.m7350m(C3519q2.m15206a(Modifier.INSTANCE, "MonthlyPriceInsightsLegalText"), C18518c.f60317a.m48274V(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null);
            interfaceC3048aMo12172C.mo12271u(1329023271);
            boolean z15 = ((i15 & 896) == 256) | ((i15 & 14) == 4);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: yo2.z0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C85818g1.m269410k(z14, function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18435i0.m46004a(modifierM7350m, legalTextStatic, null, null, enumC82459c, false, (Function0) objMo12199O, interfaceC3048aMo12172C, 24576, 44);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yo2.a1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85818g1.m269411l(function1, legalTextState, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m269410k(boolean z14, Function1 function1) {
        if (z14) {
            function1.invoke(new ShowLegalTextBottomSheet(true));
        } else {
            function1.invoke(new ShowLegalTextPopover(true));
        }
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m269411l(Function1 function1, LegalTextState legalTextState, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m269409j(function1, legalTextState, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m269412m(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(923607547);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(923607547, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.LegalTextSkeleton (MonthlyPriceInsightsLegalText.kt:79)");
            }
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "MonthlyPriceInsightsLegalTextSkeleton"), 0.0f, 1, null), C18518c.f60317a.m48274V(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C18449p0.m46231a(EnumC21643f.f74846d, null, null, interfaceC3048aMo12172C, 6, 6);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yo2.b1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85818g1.m269413n(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m269413n(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m269412m(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m269414o(@NotNull final LegalTextState legalTextState, @NotNull final Function1<Object, Unit> legalTextAction, final boolean z14, final boolean z15, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z16;
        Intrinsics.checkNotNullParameter(legalTextState, "legalTextState");
        Intrinsics.checkNotNullParameter(legalTextAction, "legalTextAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(339367855);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(legalTextState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(legalTextAction) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(339367855, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.MonthlyPriceInsightsLegalText (MonthlyPriceInsightsLegalText.kt:26)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-1286231272);
                m269407h(interfaceC3048aMo12172C, 0);
                m269412m(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (legalTextState.getLegalTextStatic().length() > 0) {
                interfaceC3048aMo12172C.mo12271u(-1286112511);
                m269407h(interfaceC3048aMo12172C, 0);
                int i16 = i15 >> 3;
                m269409j(legalTextAction, legalTextState, z15, interfaceC3048aMo12172C, (i16 & 896) | (i16 & 14) | ((i15 << 3) & 112));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1285969322);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (legalTextState.getShowLegalTextPopover()) {
                interfaceC3048aMo12172C.mo12271u(-1285918327);
                interfaceC3048aMo12172C.mo12271u(1482541132);
                z16 = (i15 & 112) == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: yo2.d1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C85818g1.m269415p(legalTextAction);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90462y0.m269573k((Function0) objMo12199O, legalTextState, interfaceC3048aMo12172C, (i15 << 3) & 112);
                interfaceC3048aMo12172C.mo12262r();
            } else if (legalTextState.getShowLegalTextBottomSheet()) {
                interfaceC3048aMo12172C.mo12271u(-1285695592);
                interfaceC3048aMo12172C.mo12271u(1482548432);
                z16 = (i15 & 112) == 32;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z16 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: yo2.e1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C85818g1.m269416q(legalTextAction);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90462y0.m269569g((Function0) objMo12199O2, legalTextState, interfaceC3048aMo12172C, (i15 << 3) & 112);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1285513002);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yo2.f1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85818g1.m269417r(legalTextState, legalTextAction, z14, z15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m269415p(Function1 function1) {
        function1.invoke(new ShowLegalTextPopover(false));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m269416q(Function1 function1) {
        function1.invoke(new ShowLegalTextBottomSheet(false));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m269417r(LegalTextState legalTextState, Function1 function1, boolean z14, boolean z15, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m269414o(legalTextState, function1, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
