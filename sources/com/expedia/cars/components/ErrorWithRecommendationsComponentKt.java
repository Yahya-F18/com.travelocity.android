package com.expedia.cars.components;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.search.CarSearchResultViewState;
import com.expedia.cars.search.CarSearchResultsEvent;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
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
import p579rl.C65668f;

/* compiled from: ErrorWithRecommendationsComponent.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0006\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lkotlin/Function1;", "Lcom/expedia/cars/search/CarSearchResultsEvent;", "", "action", "Lcom/expedia/cars/search/CarSearchResultViewState;", "state", "ErrorWithRecommendationsComponent", "(Lkotlin/jvm/functions/Function1;Lcom/expedia/cars/search/CarSearchResultViewState;Landroidx/compose/runtime/a;I)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ErrorWithRecommendationsComponentKt {
    public static final void ErrorWithRecommendationsComponent(@NotNull Function1<? super CarSearchResultsEvent, Unit> function1, @NotNull final CarSearchResultViewState state, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function1<? super CarSearchResultsEvent, Unit> action = function1;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1614610024);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(action) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(state) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1614610024, i16, -1, "com.expedia.cars.components.ErrorWithRecommendationsComponent (ErrorWithRecommendationsComponent.kt:16)");
            }
            ScrollState scrollStateM6664c = ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1);
            List<C65668f.CarRecommendationContent> recommendation = state.getRecommendation();
            boolean z14 = recommendation != null && (recommendation.isEmpty() ^ true);
            if (state.getFareFinderState() && scrollStateM6664c.isScrollInProgress()) {
                action.invoke(new CarSearchResultsEvent.UpdateFareFinderState(false, false, false, 6, null));
            }
            if (state.getError() != null && state.getError().getFieldError() == null) {
                if (z14) {
                    interfaceC3048aMo12172C.mo12271u(-1296189025);
                    Modifier modifierM7348k = C1998d1.m7348k(ScrollKt.m6667f(Modifier.INSTANCE, scrollStateM6664c, false, null, false, 14, null), C18518c.f60317a.m48183J4(interfaceC3048aMo12172C, C18518c.f60318b));
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                    int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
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
                    ErrorScreenKt.ErrorScreen(state.getError(), state.getFareFinderState(), function1, true, null, interfaceC3048aMo12172C, ((i16 << 6) & 896) | 3072, 16);
                    List<C65668f.CarRecommendationContent> recommendation2 = state.getRecommendation();
                    interfaceC3048aMo12172C.mo12271u(797041063);
                    if (recommendation2 == null) {
                        action = function1;
                    } else {
                        ZeroOrRecommendedListComponentKt.ZeroOrLimitedRecommendedListComponent(function1, recommendation2, null, interfaceC3048aMo12172C, i16 & 14, 4);
                        action = function1;
                        interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12244l();
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-1296494871);
                    ErrorScreenKt.ErrorScreen(state.getError(), state.getFareFinderState(), action, false, C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48183J4(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, ((i16 << 6) & 896) | 3072, 0);
                    interfaceC3048aMo12172C.mo12262r();
                    action = function1;
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.r7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ErrorWithRecommendationsComponentKt.ErrorWithRecommendationsComponent$lambda$2(action, state, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorWithRecommendationsComponent$lambda$2(Function1 function1, CarSearchResultViewState carSearchResultViewState, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ErrorWithRecommendationsComponent(function1, carSearchResultViewState, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
