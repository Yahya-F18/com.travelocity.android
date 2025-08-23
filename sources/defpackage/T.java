package defpackage;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: TripSharedUIRememberedState.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a'\u0010\u0003\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a+\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b²\u0006\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00008\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"T", "Ln0/d3;", "Luz2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d3;Landroidx/compose/runtime/a;I)Ljava/lang/Object;", "b", "(Ln0/d3;Landroidx/compose/runtime/a;I)Luz2/d;", "result", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p0, reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class T {
    /* renamed from: a */
    public static final <T> T m185056a(@NotNull InterfaceC53426d3<? extends AbstractC76863d<? extends T>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(interfaceC53426d3, "<this>");
        interfaceC3048a.mo12271u(1042912937);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1042912937, i14, -1, "rememberQueryData (TripSharedUIRememberedState.kt:11)");
        }
        T t14 = (T) m185057b(interfaceC53426d3, interfaceC3048a, i14 & 14).mo240752a();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return t14;
    }

    @NotNull
    /* renamed from: b */
    public static final <T> AbstractC76863d<T> m185057b(@NotNull InterfaceC53426d3<? extends AbstractC76863d<? extends T>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(interfaceC53426d3, "<this>");
        interfaceC3048a.mo12271u(-1547365931);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1547365931, i14, -1, "rememberQueryResult (TripSharedUIRememberedState.kt:16)");
        }
        interfaceC3048a.mo12271u(1599333886);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C53513x2.m167685f(new AbstractC76863d.Loading(null, null, 2, null), null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        if (interfaceC53426d3.getValue().mo240752a() != null || (interfaceC53426d3.getValue() instanceof AbstractC76863d.Error)) {
            m185059d(interfaceC53449i1, interfaceC53426d3.getValue());
        }
        AbstractC76863d<T> abstractC76863dM185058c = m185058c(interfaceC53449i1);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return abstractC76863dM185058c;
    }

    /* renamed from: c */
    public static final <T> AbstractC76863d<T> m185058c(InterfaceC53449i1<AbstractC76863d<T>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static final <T> void m185059d(InterfaceC53449i1<AbstractC76863d<T>> interfaceC53449i1, AbstractC76863d<? extends T> abstractC76863d) {
        interfaceC53449i1.setValue(abstractC76863d);
    }
}
