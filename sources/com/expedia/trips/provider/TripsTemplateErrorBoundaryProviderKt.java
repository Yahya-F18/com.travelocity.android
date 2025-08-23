package com.expedia.trips.provider;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.trips.template.error.TripsTemplateErrorViewKt;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: TripsTemplateErrorBoundaryProvider.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\"\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\r²\u0006\u000e\u0010\f\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lkotlin/Function0;", "", "content", "TripsTemplateErrorBoundary", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Ln0/u1;", "Lcom/expedia/trips/provider/TripsTemplateErrorBoundaryProvider;", "LocalTripsTemplateErrorBoundaryProvider", "Ln0/u1;", "getLocalTripsTemplateErrorBoundaryProvider", "()Ln0/u1;", "", "isErrored", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripsTemplateErrorBoundaryProviderKt {

    @NotNull
    private static final AbstractC53500u1<TripsTemplateErrorBoundaryProvider> LocalTripsTemplateErrorBoundaryProvider = C53482q.m167588d(null, new Function0() { // from class: com.expedia.trips.provider.i
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TripsTemplateErrorBoundaryProviderKt.LocalTripsTemplateErrorBoundaryProvider$lambda$0();
        }
    }, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final TripsTemplateErrorBoundaryProvider LocalTripsTemplateErrorBoundaryProvider$lambda$0() {
        throw new IllegalStateException("No trips template error boundary provider found");
    }

    public static final void TripsTemplateErrorBoundary(@NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1416412572);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(content) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1416412572, i15, -1, "com.expedia.trips.provider.TripsTemplateErrorBoundary (TripsTemplateErrorBoundaryProvider.kt:23)");
            }
            final TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider = (TripsTemplateLoadingStateProvider) interfaceC3048aMo12172C.mo12231e(TripsTemplateLoadingStateProviderKt.getLocalTripsTemplateLoadingStateProvider());
            interfaceC3048aMo12172C.mo12271u(-2103697362);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-2103695012);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(tripsTemplateLoadingStateProvider);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function3() { // from class: com.expedia.trips.provider.j
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return TripsTemplateErrorBoundaryProviderKt.TripsTemplateErrorBoundary$lambda$6$lambda$5(tripsTemplateLoadingStateProvider, interfaceC53449i1, ((Boolean) obj).booleanValue(), (String) obj2, (TemplateComponent) obj3);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function3 function3 = (Function3) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-2103685311);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: com.expedia.trips.provider.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TripsTemplateErrorBoundaryProviderKt.TripsTemplateErrorBoundary$lambda$8$lambda$7(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final Function0 function0 = (Function0) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            C53482q.m167585a(LocalTripsTemplateErrorBoundaryProvider.m167645d(new TripsTemplateErrorBoundaryProvider(function0, function3)), C76975c.m241308e(98793252, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.trips.provider.TripsTemplateErrorBoundaryProviderKt.TripsTemplateErrorBoundary.1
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
                        C3049b.m12472S(98793252, i16, -1, "com.expedia.trips.provider.TripsTemplateErrorBoundary.<anonymous> (TripsTemplateErrorBoundaryProvider.kt:46)");
                    }
                    if (TripsTemplateErrorBoundaryProviderKt.TripsTemplateErrorBoundary$lambda$2(interfaceC53449i1)) {
                        interfaceC3048a2.mo12271u(1182418037);
                        TripsTemplateErrorViewKt.TripsTemplateErrorView(null, function0, interfaceC3048a2, 48, 1);
                        interfaceC3048a2.mo12262r();
                    } else {
                        interfaceC3048a2.mo12271u(1182499970);
                        content.invoke(interfaceC3048a2, 0);
                        interfaceC3048a2.mo12262r();
                    }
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.provider.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripsTemplateErrorBoundaryProviderKt.TripsTemplateErrorBoundary$lambda$9(content, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TripsTemplateErrorBoundary$lambda$2(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    private static final void TripsTemplateErrorBoundary$lambda$3(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripsTemplateErrorBoundary$lambda$6$lambda$5(TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider, InterfaceC53449i1 interfaceC53449i1, boolean z14, String blockId, TemplateComponent templateComponent) {
        Intrinsics.checkNotNullParameter(blockId, "blockId");
        tripsTemplateLoadingStateProvider.getResetLoadingState().invoke();
        if (templateComponent != null) {
            tripsTemplateLoadingStateProvider.getOnLoadingComplete().invoke(blockId, templateComponent);
        }
        if (z14) {
            TripsTemplateErrorBoundary$lambda$3(interfaceC53449i1, true);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripsTemplateErrorBoundary$lambda$8$lambda$7(InterfaceC53449i1 interfaceC53449i1) {
        TripsTemplateErrorBoundary$lambda$3(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripsTemplateErrorBoundary$lambda$9(Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        TripsTemplateErrorBoundary(function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    public static final AbstractC53500u1<TripsTemplateErrorBoundaryProvider> getLocalTripsTemplateErrorBoundaryProvider() {
        return LocalTripsTemplateErrorBoundaryProvider;
    }
}
