package xv3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* compiled from: CoroutineContext.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0006\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a/\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013*\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001a\u0010\u0017\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013*\u00020\u0016H\u0080\u0010¢\u0006\u0004\b\u0017\u0010\u0018\"\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u0019*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lxv3/o0;", "Lkotlin/coroutines/CoroutineContext;", "context", "k", "(Lxv3/o0;Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;", "addedContext", "j", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;", "", "h", "(Lkotlin/coroutines/CoroutineContext;)Z", "originalContext", "appendContext", "isNewCoroutine", "d", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Z)Lkotlin/coroutines/CoroutineContext;", "Lkotlin/coroutines/Continuation;", "", "oldValue", "Lxv3/d3;", "m", "(Lkotlin/coroutines/Continuation;Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Lxv3/d3;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "l", "(Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;)Lxv3/d3;", "", "g", "(Lkotlin/coroutines/CoroutineContext;)Ljava/lang/String;", "coroutineName", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.i0 */
/* loaded from: classes11.dex */
public final class C84079i0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    /* renamed from: d */
    public static final CoroutineContext m264610d(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, final boolean z14) {
        boolean zM264614h = m264614h(coroutineContext);
        boolean zM264614h2 = m264614h(coroutineContext2);
        if (!zM264614h && !zM264614h2) {
            return coroutineContext.plus(coroutineContext2);
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f160328d = coroutineContext2;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f160155d;
        CoroutineContext coroutineContext3 = (CoroutineContext) coroutineContext.fold(emptyCoroutineContext, new Function2() { // from class: xv3.g0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C84079i0.m264611e(objectRef, z14, (CoroutineContext) obj, (CoroutineContext.Element) obj2);
            }
        });
        if (zM264614h2) {
            objectRef.f160328d = ((CoroutineContext) objectRef.f160328d).fold(emptyCoroutineContext, new Function2() { // from class: xv3.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84079i0.m264612f((CoroutineContext) obj, (CoroutineContext.Element) obj2);
                }
            });
        }
        return coroutineContext3.plus((CoroutineContext) objectRef.f160328d);
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [T, kotlin.coroutines.CoroutineContext] */
    /* renamed from: e */
    public static final CoroutineContext m264611e(Ref.ObjectRef objectRef, boolean z14, CoroutineContext coroutineContext, CoroutineContext.Element element) {
        if (!(element instanceof InterfaceC84059e0)) {
            return coroutineContext.plus(element);
        }
        CoroutineContext.Element element2 = ((CoroutineContext) objectRef.f160328d).get(element.getKey());
        if (element2 == null) {
            return coroutineContext.plus(z14 ? ((InterfaceC84059e0) element).m264493y() : (InterfaceC84059e0) element);
        }
        objectRef.f160328d = ((CoroutineContext) objectRef.f160328d).minusKey(element.getKey());
        return coroutineContext.plus(((InterfaceC84059e0) element).m264492h(element2));
    }

    /* renamed from: f */
    public static final CoroutineContext m264612f(CoroutineContext coroutineContext, CoroutineContext.Element element) {
        return element instanceof InterfaceC84059e0 ? coroutineContext.plus(((InterfaceC84059e0) element).m264493y()) : coroutineContext.plus(element);
    }

    /* renamed from: g */
    public static final String m264613g(@NotNull CoroutineContext coroutineContext) {
        return null;
    }

    /* renamed from: h */
    public static final boolean m264614h(CoroutineContext coroutineContext) {
        return ((Boolean) coroutineContext.fold(Boolean.FALSE, new Function2() { // from class: xv3.f0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(C84079i0.m264615i(((Boolean) obj).booleanValue(), (CoroutineContext.Element) obj2));
            }
        })).booleanValue();
    }

    /* renamed from: i */
    public static final boolean m264615i(boolean z14, CoroutineContext.Element element) {
        return z14 || (element instanceof InterfaceC84059e0);
    }

    @NotNull
    /* renamed from: j */
    public static final CoroutineContext m264616j(@NotNull CoroutineContext coroutineContext, @NotNull CoroutineContext coroutineContext2) {
        return !m264614h(coroutineContext2) ? coroutineContext.plus(coroutineContext2) : m264610d(coroutineContext, coroutineContext2, false);
    }

    @NotNull
    /* renamed from: k */
    public static final CoroutineContext m264617k(@NotNull InterfaceC84103o0 interfaceC84103o0, @NotNull CoroutineContext coroutineContext) {
        CoroutineContext coroutineContextM264610d = m264610d(interfaceC84103o0.getCoroutineContext(), coroutineContext, true);
        return (coroutineContextM264610d == C84060e1.m264494a() || coroutineContextM264610d.get(ContinuationInterceptor.INSTANCE) != null) ? coroutineContextM264610d : coroutineContextM264610d.plus(C84060e1.m264494a());
    }

    /* renamed from: l */
    public static final C84057d3<?> m264618l(@NotNull CoroutineStackFrame coroutineStackFrame) {
        while (!(coroutineStackFrame instanceof C84040a1) && (coroutineStackFrame = coroutineStackFrame.getCallerFrame()) != null) {
            if (coroutineStackFrame instanceof C84057d3) {
                return (C84057d3) coroutineStackFrame;
            }
        }
        return null;
    }

    /* renamed from: m */
    public static final C84057d3<?> m264619m(@NotNull Continuation<?> continuation, @NotNull CoroutineContext coroutineContext, Object obj) {
        if (!(continuation instanceof CoroutineStackFrame) || coroutineContext.get(C84062e3.f346730d) == null) {
            return null;
        }
        C84057d3<?> c84057d3M264618l = m264618l((CoroutineStackFrame) continuation);
        if (c84057d3M264618l != null) {
            c84057d3M264618l.m264481c1(coroutineContext, obj);
        }
        return c84057d3M264618l;
    }
}
