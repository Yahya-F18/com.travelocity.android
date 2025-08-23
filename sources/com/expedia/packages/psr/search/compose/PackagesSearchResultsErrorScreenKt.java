package com.expedia.packages.psr.search.compose;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1995c2;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsEvent;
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
import oj2.InterfaceC57818k;
import oj2.PackagesError;
import oj2.PackagesErrorButton;
import org.jetbrains.annotations.NotNull;
import p163d.C21020d;
import vj2.C77862d;

/* compiled from: PackagesSearchResultsErrorScreen.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a9\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Loj2/i;", "errorData", "Lkotlin/Function1;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent;", "", "action", "Lkotlin/Function0;", "onBackPressed", "PackagesSearchResultsErrorScreen", "(Loj2/i;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesSearchResultsErrorScreenKt {
    public static final void PackagesSearchResultsErrorScreen(@NotNull final PackagesError errorData, @NotNull final Function1<? super PackagesSearchResultsEvent, Unit> action, @NotNull final Function0<Unit> onBackPressed, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(errorData, "errorData");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(298624301);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(errorData) : interfaceC3048aMo12172C.mo12203Q(errorData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(action) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onBackPressed) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(298624301, i15, -1, "com.expedia.packages.psr.search.compose.PackagesSearchResultsErrorScreen (PackagesSearchResultsErrorScreen.kt:19)");
            }
            interfaceC3048aMo12172C.mo12271u(-1799663973);
            boolean z14 = (i15 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.packages.psr.search.compose.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PackagesSearchResultsErrorScreenKt.PackagesSearchResultsErrorScreen$lambda$1$lambda$0(onBackPressed);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C21020d.m61607a(false, (Function0) objMo12199O, interfaceC3048aMo12172C, 0, 1);
            Modifier modifierM15206a = C3519q2.m15206a(C1995c2.m7308f(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null)), "PackageSearchErrorScreen");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048aMo12172C.mo12271u(1476084735);
            int i16 = i15 & 14;
            boolean z15 = (i16 == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(errorData))) | ((i15 & 112) == 32);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.packages.psr.search.compose.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PackagesSearchResultsErrorScreenKt.PackagesSearchResultsErrorScreen$lambda$4$lambda$3$lambda$2(errorData, action);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C77862d.m244802b(errorData, (Function0) objMo12199O2, interfaceC3048aMo12172C, i16 | PackagesError.f229931f);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.psr.search.compose.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackagesSearchResultsErrorScreenKt.PackagesSearchResultsErrorScreen$lambda$5(errorData, action, onBackPressed, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesSearchResultsErrorScreen$lambda$1$lambda$0(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesSearchResultsErrorScreen$lambda$4$lambda$3$lambda$2(PackagesError packagesError, Function1 function1) {
        InterfaceC57818k errorType = packagesError.getErrorType();
        if (errorType == InterfaceC57818k.b.f229946e) {
            function1.invoke(PackagesSearchResultsEvent.ResetFiltersAction.INSTANCE);
        } else if (errorType == InterfaceC57818k.b.f229945d || errorType == InterfaceC57818k.b.f229947f) {
            function1.invoke(PackagesSearchResultsEvent.GoToPackageSearch.INSTANCE);
        }
        PackagesErrorButton button = packagesError.getButton();
        function1.invoke(new PackagesSearchResultsEvent.SendAnalytics(button != null ? button.getClientSideAnalytics() : null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesSearchResultsErrorScreen$lambda$5(PackagesError packagesError, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        PackagesSearchResultsErrorScreen(packagesError, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
