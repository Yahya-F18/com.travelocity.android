package xv3;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

@Metadata(m122959d1 = {"xv3/j", "xv3/k"}, m122960d2 = {}, m122961k = 4, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.i */
/* loaded from: classes11.dex */
public final class C84078i {
    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC84131v0<T> m264600a(@NotNull InterfaceC84103o0 interfaceC84103o0, @NotNull CoroutineContext coroutineContext, @NotNull EnumC84111q0 enumC84111q0, @NotNull Function2<? super InterfaceC84103o0, ? super Continuation<? super T>, ? extends Object> function2) {
        return C84086k.m264622a(interfaceC84103o0, coroutineContext, enumC84111q0, function2);
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC84046b2 m264602c(@NotNull InterfaceC84103o0 interfaceC84103o0, @NotNull CoroutineContext coroutineContext, @NotNull EnumC84111q0 enumC84111q0, @NotNull Function2<? super InterfaceC84103o0, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return C84086k.m264624c(interfaceC84103o0, coroutineContext, enumC84111q0, function2);
    }

    /* renamed from: e */
    public static final <T> T m264604e(@NotNull CoroutineContext coroutineContext, @NotNull Function2<? super InterfaceC84103o0, ? super Continuation<? super T>, ? extends Object> function2) throws InterruptedException {
        return (T) C84082j.m264620a(coroutineContext, function2);
    }

    /* renamed from: g */
    public static final <T> Object m264606g(@NotNull CoroutineContext coroutineContext, @NotNull Function2<? super InterfaceC84103o0, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) {
        return C84086k.m264626e(coroutineContext, function2, continuation);
    }
}
