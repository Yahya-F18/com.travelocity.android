package kotlin;

import cw3.C20908y;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84046b2;

/* compiled from: SafeCollector.common.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\"\u0010\b\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0080\u0010¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lbw3/t;", "Lkotlin/coroutines/CoroutineContext;", "currentContext", "", "b", "(Lbw3/t;Lkotlin/coroutines/CoroutineContext;)V", "Lxv3/b2;", "collectJob", "d", "(Lxv3/b2;Lxv3/b2;)Lxv3/b2;", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bw3.w */
/* loaded from: classes11.dex */
public final class C7179w {
    @JvmName
    /* renamed from: b */
    public static final void m30411b(@NotNull final C7176t<?> c7176t, @NotNull CoroutineContext coroutineContext) {
        if (((Number) coroutineContext.fold(0, new Function2() { // from class: bw3.v
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C7179w.m30412c(c7176t, ((Integer) obj).intValue(), (CoroutineContext.Element) obj2));
            }
        })).intValue() == c7176t.collectContextSize) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + c7176t.collectContext + ",\n\t\tbut emission happened in " + coroutineContext + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    /* renamed from: c */
    public static final int m30412c(C7176t c7176t, int i14, CoroutineContext.Element element) {
        CoroutineContext.Key<?> key = element.getKey();
        CoroutineContext.Element element2 = c7176t.collectContext.get(key);
        if (key != InterfaceC84046b2.INSTANCE) {
            if (element != element2) {
                return Integer.MIN_VALUE;
            }
            return i14 + 1;
        }
        InterfaceC84046b2 interfaceC84046b2 = (InterfaceC84046b2) element2;
        Intrinsics.m123813h(element, "null cannot be cast to non-null type kotlinx.coroutines.Job");
        InterfaceC84046b2 interfaceC84046b2M30413d = m30413d((InterfaceC84046b2) element, interfaceC84046b2);
        if (interfaceC84046b2M30413d == interfaceC84046b2) {
            return interfaceC84046b2 == null ? i14 : i14 + 1;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + interfaceC84046b2M30413d + ", expected child of " + interfaceC84046b2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
    }

    /* renamed from: d */
    public static final InterfaceC84046b2 m30413d(InterfaceC84046b2 interfaceC84046b2, InterfaceC84046b2 interfaceC84046b22) {
        while (interfaceC84046b2 != null) {
            if (interfaceC84046b2 == interfaceC84046b22 || !(interfaceC84046b2 instanceof C20908y)) {
                return interfaceC84046b2;
            }
            interfaceC84046b2 = ((C20908y) interfaceC84046b2).m264563h0();
        }
        return null;
    }
}
