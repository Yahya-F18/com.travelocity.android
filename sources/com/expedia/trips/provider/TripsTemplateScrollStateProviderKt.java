package com.expedia.trips.provider;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsTemplateScrollStateProvider.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u000f\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\"\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lkotlin/Function0;", "", "content", "ProvideTripsTemplateScrollState", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/ScrollState;", "useTripsTemplateScrollState", "(Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/ScrollState;", "Ln0/u1;", "Lcom/expedia/trips/provider/TripsTemplateScrollStateProvider;", "LocalTripsTemplateScrollStateProvider", "Ln0/u1;", "getLocalTripsTemplateScrollStateProvider", "()Ln0/u1;", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripsTemplateScrollStateProviderKt {

    @NotNull
    private static final AbstractC53500u1<TripsTemplateScrollStateProvider> LocalTripsTemplateScrollStateProvider = C53482q.m167588d(null, new Function0() { // from class: com.expedia.trips.provider.t
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TripsTemplateScrollStateProviderKt.LocalTripsTemplateScrollStateProvider$lambda$0();
        }
    }, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final TripsTemplateScrollStateProvider LocalTripsTemplateScrollStateProvider$lambda$0() {
        throw new IllegalStateException("Scroll state provider not available.");
    }

    public static final void ProvideTripsTemplateScrollState(@NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1290142459);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(content) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1290142459, i15, -1, "com.expedia.trips.provider.ProvideTripsTemplateScrollState (TripsTemplateScrollStateProvider.kt:24)");
            }
            ScrollState scrollStateM6664c = ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12271u(-502442391);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-502440215);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C53482q.m167585a(LocalTripsTemplateScrollStateProvider.m167645d(new TripsTemplateScrollStateProvider(scrollStateM6664c, interfaceC53449i1, (InterfaceC53449i1) objMo12199O2)), content, interfaceC3048aMo12172C, ((i15 << 3) & 112) | C53504v1.f214261i);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.provider.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripsTemplateScrollStateProviderKt.ProvideTripsTemplateScrollState$lambda$3(content, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProvideTripsTemplateScrollState$lambda$3(Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ProvideTripsTemplateScrollState(function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    public static final AbstractC53500u1<TripsTemplateScrollStateProvider> getLocalTripsTemplateScrollStateProvider() {
        return LocalTripsTemplateScrollStateProvider;
    }

    @NotNull
    public static final ScrollState useTripsTemplateScrollState(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-712146034);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-712146034, i14, -1, "com.expedia.trips.provider.useTripsTemplateScrollState (TripsTemplateScrollStateProvider.kt:39)");
        }
        ScrollState scrollState = ((TripsTemplateScrollStateProvider) interfaceC3048a.mo12231e(LocalTripsTemplateScrollStateProvider)).getScrollState();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return scrollState;
    }
}
