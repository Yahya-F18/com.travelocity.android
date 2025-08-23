package com.expedia.trips.provider;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import java.util.Iterator;
import java.util.List;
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
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsTemplateBlockInputProvider.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0018\u0010\u0001\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\u0087\b¢\u0006\u0004\b\u0001\u0010\u0002\u001a+\u0010\t\u001a\u00020\u00072\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\"\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"T", "useTripsTemplateInput", "(Landroidx/compose/runtime/a;I)Ljava/lang/Object;", "", "", "inputs", "Lkotlin/Function0;", "", "content", "ProvideTripsTemplateBlockInput", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Ln0/u1;", "Lcom/expedia/trips/provider/TripsTemplateBlockInputProvider;", "LocalTripsTemplateBlockInputProvider", "Ln0/u1;", "getLocalTripsTemplateBlockInputProvider", "()Ln0/u1;", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripsTemplateBlockInputProviderKt {

    @NotNull
    private static final AbstractC53500u1<TripsTemplateBlockInputProvider> LocalTripsTemplateBlockInputProvider = C53482q.m167588d(null, new Function0() { // from class: com.expedia.trips.provider.g
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TripsTemplateBlockInputProviderKt.LocalTripsTemplateBlockInputProvider$lambda$0();
        }
    }, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final TripsTemplateBlockInputProvider LocalTripsTemplateBlockInputProvider$lambda$0() {
        throw new IllegalStateException("no template block input provider available.");
    }

    public static final void ProvideTripsTemplateBlockInput(@NotNull final List<? extends Object> inputs, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(67865361);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(inputs) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(content) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(67865361, i15, -1, "com.expedia.trips.provider.ProvideTripsTemplateBlockInput (TripsTemplateBlockInputProvider.kt:25)");
            }
            C53482q.m167585a(LocalTripsTemplateBlockInputProvider.m167645d(new TripsTemplateBlockInputProvider(inputs)), content, interfaceC3048aMo12172C, (i15 & 112) | C53504v1.f214261i);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.provider.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripsTemplateBlockInputProviderKt.ProvideTripsTemplateBlockInput$lambda$3(inputs, content, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProvideTripsTemplateBlockInput$lambda$3(List list, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ProvideTripsTemplateBlockInput(list, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    public static final AbstractC53500u1<TripsTemplateBlockInputProvider> getLocalTripsTemplateBlockInputProvider() {
        return LocalTripsTemplateBlockInputProvider;
    }

    public static final /* synthetic */ <T> T useTripsTemplateInput(InterfaceC3048a interfaceC3048a, int i14) {
        T next;
        interfaceC3048a.mo12271u(1725836851);
        Iterator<T> it = ((TripsTemplateBlockInputProvider) interfaceC3048a.mo12231e(getLocalTripsTemplateBlockInputProvider())).getInputs().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Intrinsics.m123818m(3, "T");
            if (next != null) {
                break;
            }
        }
        Intrinsics.m123818m(2, "T");
        if (next != null) {
            interfaceC3048a.mo12262r();
            return next;
        }
        Intrinsics.m123818m(4, "T");
        throw new IllegalArgumentException(("No input of type " + Reflection.m123839c(Object.class) + " found.").toString());
    }
}
