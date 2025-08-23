package com.expedia.flights.searchresults.presentation;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.flights.searchresults.utils.ComposableItemViewRegistry;
import com.expedia.flights.searchresults.utils.FlightsSearchResultsComponentRegistryProvider;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: FlightResultComponentFactoryProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\"\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lkotlin/Function0;", "", "content", "FlightResultComponentFactoryProvider", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Ln0/u1;", "Lcom/expedia/flights/searchresults/utils/ComposableItemViewRegistry;", "LocalComponentRegistry", "Ln0/u1;", "getLocalComponentRegistry", "()Ln0/u1;", "search-results_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightResultComponentFactoryProviderKt {

    @NotNull
    private static final AbstractC53500u1<ComposableItemViewRegistry> LocalComponentRegistry = C53482q.m167590f(new Function0() { // from class: com.expedia.flights.searchresults.presentation.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FlightResultComponentFactoryProviderKt.LocalComponentRegistry$lambda$1();
        }
    });

    public static final void FlightResultComponentFactoryProvider(@NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-554790017);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(content) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-554790017, i15, -1, "com.expedia.flights.searchresults.presentation.FlightResultComponentFactoryProvider (FlightResultComponentFactoryProvider.kt:16)");
            }
            C53482q.m167585a(LocalComponentRegistry.m167645d(FlightsSearchResultsComponentRegistryProvider.INSTANCE.getFactory$search_results_release()), C76975c.m241308e(758892607, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.searchresults.presentation.FlightResultComponentFactoryProviderKt.FlightResultComponentFactoryProvider.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                    if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(758892607, i16, -1, "com.expedia.flights.searchresults.presentation.FlightResultComponentFactoryProvider.<anonymous> (FlightResultComponentFactoryProvider.kt:20)");
                    }
                    content.invoke(interfaceC3048a2, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.searchresults.presentation.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightResultComponentFactoryProviderKt.FlightResultComponentFactoryProvider$lambda$0(content, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightResultComponentFactoryProvider$lambda$0(Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        FlightResultComponentFactoryProvider(function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ComposableItemViewRegistry LocalComponentRegistry$lambda$1() {
        throw new IllegalStateException("no ComposableItemViewFactory provided");
    }

    @NotNull
    public static final AbstractC53500u1<ComposableItemViewRegistry> getLocalComponentRegistry() {
        return LocalComponentRegistry;
    }
}
