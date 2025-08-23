package kotlin;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18435i0;
import cp2.LegalTextState;
import hq2.InterfaceC32733l;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xc3.EnumC82459c;

/* compiled from: PackageValuePropsLegalText.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a3\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\b\u0010\t\u001a3\u0010\n\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcp2/h;", "legalTextState", "", "isFullScreen", "Lkotlin/Function1;", "Lhq2/l;", "", "legalTextAction", "i", "(Lcp2/h;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", PhoneLaunchActivity.TAG, "(Lkotlin/jvm/functions/Function1;Lcp2/h;ZLandroidx/compose/runtime/a;I)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yo2.m1 */
/* loaded from: classes2.dex */
public final class C85836m1 {
    /* renamed from: f */
    public static final void m269423f(final Function1<? super InterfaceC32733l, Unit> function1, final LegalTextState legalTextState, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1655684202);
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
                C3049b.m12472S(-1655684202, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.LegalTextLink (PackageValuePropsLegalText.kt:44)");
            }
            String legalTextStatic = legalTextState.getLegalTextStatic();
            EnumC82459c enumC82459c = EnumC82459c.f340385f;
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "MonthlyPriceInsightsLegalText");
            interfaceC3048aMo12172C.mo12271u(1329003771);
            boolean z15 = ((i15 & 14) == 4) | ((i15 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: yo2.k1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C85836m1.m269424g(function1, z14);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18435i0.m46004a(modifierM15206a, legalTextStatic, null, null, enumC82459c, true, (Function0) objMo12199O, interfaceC3048aMo12172C, 221190, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yo2.l1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85836m1.m269425h(function1, legalTextState, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m269424g(Function1 function1, boolean z14) {
        function1.invoke(new InterfaceC32733l.z(z14));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m269425h(Function1 function1, LegalTextState legalTextState, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m269423f(function1, legalTextState, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m269426i(@NotNull final LegalTextState legalTextState, final boolean z14, @NotNull final Function1<? super InterfaceC32733l, Unit> legalTextAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z15;
        Intrinsics.checkNotNullParameter(legalTextState, "legalTextState");
        Intrinsics.checkNotNullParameter(legalTextAction, "legalTextAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1445031367);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(legalTextState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(legalTextAction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1445031367, i15, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.PackageValuePropsLegalText (PackageValuePropsLegalText.kt:16)");
            }
            int i16 = i15 << 3;
            int i17 = i16 & 112;
            m269423f(legalTextAction, legalTextState, z14, interfaceC3048aMo12172C, ((i15 >> 6) & 14) | i17 | (i16 & 896));
            if (legalTextState.getShowLegalTextPopover()) {
                interfaceC3048aMo12172C.mo12271u(1291609983);
                interfaceC3048aMo12172C.mo12271u(1011497886);
                z15 = (i15 & 896) == 256;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: yo2.h1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C85836m1.m269427j(legalTextAction);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90462y0.m269573k((Function0) objMo12199O, legalTextState, interfaceC3048aMo12172C, i17);
                interfaceC3048aMo12172C.mo12262r();
            } else if (legalTextState.getShowLegalTextBottomSheet()) {
                interfaceC3048aMo12172C.mo12271u(1291882411);
                interfaceC3048aMo12172C.mo12271u(1011506781);
                z15 = (i15 & 896) == 256;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: yo2.i1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C85836m1.m269428k(legalTextAction);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90462y0.m269569g((Function0) objMo12199O2, legalTextState, interfaceC3048aMo12172C, i17);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1292115934);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yo2.j1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85836m1.m269429l(legalTextState, z14, legalTextAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m269427j(Function1 function1) {
        function1.invoke(new InterfaceC32733l.a0(false));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m269428k(Function1 function1) {
        function1.invoke(new InterfaceC32733l.a0(true));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m269429l(LegalTextState legalTextState, boolean z14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m269426i(legalTextState, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
