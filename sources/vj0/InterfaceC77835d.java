package vj0;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: SignalProvider.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J)\u0010\u0006\u001a\u00020\u0005\"\u0010\b\u0000\u0010\u0003*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0004\b\u0006\u0010\u0007Jm\u0010\u0014\u001a\u00020\u0013\"\u0010\b\u0000\u0010\u0003*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00100\u000eH&¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lvj0/d;", "", "Lvj0/c;", "S", "signal", "", "publish", "(Lvj0/c;)Z", "Lkotlin/reflect/KClass;", "expectedSignalKlass", "Lxv3/o0;", "scope", "Lkotlin/coroutines/CoroutineContext;", "signalDispatcher", "Lkotlin/Function1;", "", "", "onError", "onSignal", "Lxv3/b2;", "subscribe", "(Lkotlin/reflect/KClass;Lxv3/o0;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lxv3/b2;", "signals_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vj0.d */
/* loaded from: classes17.dex */
public interface InterfaceC77835d {

    /* compiled from: SignalProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vj0.d$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ InterfaceC84046b2 m244739a(InterfaceC77835d interfaceC77835d, KClass kClass, InterfaceC84103o0 interfaceC84103o0, CoroutineContext coroutineContext, Function1 function1, Function1 function12, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: subscribe");
            }
            if ((i14 & 4) != 0) {
                coroutineContext = C84060e1.m264496c();
            }
            CoroutineContext coroutineContext2 = coroutineContext;
            if ((i14 & 8) != 0) {
                function1 = null;
            }
            return interfaceC77835d.subscribe(kClass, interfaceC84103o0, coroutineContext2, function1, function12);
        }
    }

    <S extends InterfaceC77834c<?, ?>> boolean publish(@NotNull S signal);

    @NotNull
    <S extends InterfaceC77834c<?, ?>> InterfaceC84046b2 subscribe(@NotNull KClass<S> expectedSignalKlass, @NotNull InterfaceC84103o0 scope, @NotNull CoroutineContext signalDispatcher, Function1<? super Throwable, Unit> onError, @NotNull Function1<? super S, Unit> onSignal);
}
