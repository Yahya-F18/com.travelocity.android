package xv3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw3.C20889j0;
import cw3.C20908y;
import du3.C23268a;
import dw3.C23605a;
import dw3.C23606b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Builders.common.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aN\u0010\f\u001a\u00020\u000b*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0002\b\t¢\u0006\u0004\b\f\u0010\r\u001aZ\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\u0004\b\u0000\u0010\u000e*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0002\b\t¢\u0006\u0004\b\u0010\u0010\u0011\u001aT\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u0002\u001a\u00020\u00012'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0002\b\tH\u0086@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lxv3/o0;", "Lkotlin/coroutines/CoroutineContext;", "context", "Lxv3/q0;", "start", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "Lxv3/b2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lxv3/o0;Lkotlin/coroutines/CoroutineContext;Lxv3/q0;Lkotlin/jvm/functions/Function2;)Lxv3/b2;", "T", "Lxv3/v0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lxv3/o0;Lkotlin/coroutines/CoroutineContext;Lxv3/q0;Lkotlin/jvm/functions/Function2;)Lxv3/v0;", "e", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 5, m122962mv = {2, 0, 0}, m122964xi = 48, m122965xs = "kotlinx/coroutines/BuildersKt")
@SourceDebugExtension
/* renamed from: xv3.k */
/* loaded from: classes11.dex */
public final /* synthetic */ class C84086k {
    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC84131v0<T> m264622a(@NotNull InterfaceC84103o0 interfaceC84103o0, @NotNull CoroutineContext coroutineContext, @NotNull EnumC84111q0 enumC84111q0, @NotNull Function2<? super InterfaceC84103o0, ? super Continuation<? super T>, ? extends Object> function2) {
        CoroutineContext coroutineContextM264617k = C84079i0.m264617k(interfaceC84103o0, coroutineContext);
        C84135w0 c84081i2 = enumC84111q0.m264725i() ? new C84081i2(coroutineContextM264617k, function2) : new C84135w0(coroutineContextM264617k, true);
        ((AbstractC84038a) c84081i2).m264414a1(enumC84111q0, c84081i2, function2);
        return (InterfaceC84131v0<T>) c84081i2;
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC84131v0 m264623b(InterfaceC84103o0 interfaceC84103o0, CoroutineContext coroutineContext, EnumC84111q0 enumC84111q0, Function2 function2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f160155d;
        }
        if ((i14 & 2) != 0) {
            enumC84111q0 = EnumC84111q0.f346803d;
        }
        return C84078i.m264600a(interfaceC84103o0, coroutineContext, enumC84111q0, function2);
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC84046b2 m264624c(@NotNull InterfaceC84103o0 interfaceC84103o0, @NotNull CoroutineContext coroutineContext, @NotNull EnumC84111q0 enumC84111q0, @NotNull Function2<? super InterfaceC84103o0, ? super Continuation<? super Unit>, ? extends Object> function2) {
        CoroutineContext coroutineContextM264617k = C84079i0.m264617k(interfaceC84103o0, coroutineContext);
        AbstractC84038a c84085j2 = enumC84111q0.m264725i() ? new C84085j2(coroutineContextM264617k, function2) : new C84125t2(coroutineContextM264617k, true);
        c84085j2.m264414a1(enumC84111q0, c84085j2, function2);
        return c84085j2;
    }

    /* renamed from: d */
    public static /* synthetic */ InterfaceC84046b2 m264625d(InterfaceC84103o0 interfaceC84103o0, CoroutineContext coroutineContext, EnumC84111q0 enumC84111q0, Function2 function2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f160155d;
        }
        if ((i14 & 2) != 0) {
            enumC84111q0 = EnumC84111q0.f346803d;
        }
        return C84078i.m264602c(interfaceC84103o0, coroutineContext, enumC84111q0, function2);
    }

    /* renamed from: e */
    public static final <T> Object m264626e(@NotNull CoroutineContext coroutineContext, @NotNull Function2<? super InterfaceC84103o0, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) {
        Object objM264418b1;
        CoroutineContext context = continuation.getContext();
        CoroutineContext coroutineContextM264616j = C84079i0.m264616j(context, coroutineContext);
        C84056d2.m264474k(coroutineContextM264616j);
        if (coroutineContextM264616j == context) {
            C20908y c20908y = new C20908y(coroutineContextM264616j, continuation);
            objM264418b1 = C23606b.m69408b(c20908y, c20908y, function2);
        } else {
            ContinuationInterceptor.Companion key = ContinuationInterceptor.INSTANCE;
            if (Intrinsics.m123810e(coroutineContextM264616j.get(key), context.get(key))) {
                C84057d3 c84057d3 = new C84057d3(coroutineContextM264616j, continuation);
                CoroutineContext context2 = c84057d3.getContext();
                Object objM61099i = C20889j0.m61099i(context2, null);
                try {
                    Object objM69408b = C23606b.m69408b(c84057d3, c84057d3, function2);
                    C20889j0.m61096f(context2, objM61099i);
                    objM264418b1 = objM69408b;
                } catch (Throwable th4) {
                    C20889j0.m61096f(context2, objM61099i);
                    throw th4;
                }
            } else {
                C84040a1 c84040a1 = new C84040a1(coroutineContextM264616j, continuation);
                C23605a.m69406d(function2, c84040a1, c84040a1);
                objM264418b1 = c84040a1.m264418b1();
            }
        }
        if (objM264418b1 == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264418b1;
    }
}
