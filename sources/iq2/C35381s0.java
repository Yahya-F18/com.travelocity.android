package iq2;

import android.annotation.SuppressLint;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import hq2.C32723b;
import hq2.InterfaceC32733l;
import hq2.LodgingSearchFormUIState;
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

/* compiled from: LodgingSearchFormElementScreen.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lhq2/p;", "state", "Lkotlin/Function1;", "Lhq2/l;", "", "internalAction", "b", "(Lhq2/p;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: iq2.s0 */
/* loaded from: classes2.dex */
public final class C35381s0 {

    /* compiled from: LodgingSearchFormElementScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iq2.s0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f135163a;

        static {
            int[] iArr = new int[EnumC35392w.values().length];
            try {
                iArr[EnumC35392w.f135197e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC35392w.f135198f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC35392w.f135199g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC35392w.f135200h.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f135163a = iArr;
        }
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: b */
    public static final void m105721b(@NotNull final LodgingSearchFormUIState state, @NotNull Function1<? super InterfaceC32733l, Unit> internalAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function1<? super InterfaceC32733l, Unit> function1;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(internalAction, "internalAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-19138054);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(internalAction) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function1 = internalAction;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-19138054, i15, -1, "com.eg.shareduicomponents.searchtools.forms.lodging.v2.ui.LodgingSearchFormElementScreen (LodgingSearchFormElementScreen.kt:29)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "SearchFormCommonDetailDialog");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int i16 = a.f135163a[state.getScreenMode().ordinal()];
            if (i16 == 1) {
                function1 = internalAction;
                interfaceC3048aMo12172C.mo12271u(-1561516441);
                C35386u.m105728f(state.getLocation(), function1, C32723b.m96952a(state.getDateSelector()), state.getFormInput().getUseCustomInputTextFeatures(), state.getFormInput().getIsPopularDestinationsOn(), state.getFormInput().getIsLodgingSearchFormCalledFromHome(), state.getFormInput().getIsRecentSearchesWithNights(), state.getFormInput().getPageLocation(), interfaceC3048aMo12172C, i15 & 112, 0);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else if (i16 == 2) {
                interfaceC3048aMo12172C.mo12271u(-1560807657);
                C35353j.m105624f(state.getDateSelector(), state.getSoftPackages(), internalAction, interfaceC3048aMo12172C, (i15 << 3) & 896, 0);
                function1 = internalAction;
                interfaceC3048aMo12172C.mo12262r();
            } else if (i16 == 3) {
                interfaceC3048aMo12172C.mo12271u(-1560509933);
                C35391v1.m105751h(state.getTravelerSelector(), state.getSoftPackages(), internalAction, interfaceC3048aMo12172C, (i15 << 3) & 896, 0);
                function1 = internalAction;
                interfaceC3048aMo12172C.mo12262r();
            } else if (i16 != 4) {
                interfaceC3048aMo12172C.mo12271u(-1559260819);
                interfaceC3048aMo12172C.mo12262r();
                function1 = internalAction;
            } else {
                interfaceC3048aMo12172C.mo12271u(-1560197546);
                if (state.getSoftPackages().getOriginState() == null) {
                    internalAction.invoke(new InterfaceC32733l.d0(EnumC35392w.f135196d));
                    function1 = internalAction;
                } else {
                    function1 = internalAction;
                    C35386u.m105728f(state.getSoftPackages().getOriginState(), function1, C32723b.m96952a(state.getDateSelector()), state.getFormInput().getUseCustomInputTextFeatures(), state.getFormInput().getIsPopularDestinationsOn(), state.getFormInput().getIsLodgingSearchFormCalledFromHome(), state.getFormInput().getIsRecentSearchesWithNights(), state.getFormInput().getPageLocation(), interfaceC3048aMo12172C, i15 & 112, 0);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iq2.r0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35381s0.m105722c(state, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m105722c(LodgingSearchFormUIState lodgingSearchFormUIState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105721b(lodgingSearchFormUIState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
