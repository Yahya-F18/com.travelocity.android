package kotlin;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw3.C20889j0;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChannelFlow.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a-\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t\u001aZ\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00028\u00012\b\b\u0002\u0010\u000e\u001a\u00020\r2\"\u0010\u0011\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000fH\u0080@¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"T", "Law3/i;", "Lbw3/d;", "b", "(Law3/i;)Lbw3/d;", "Law3/j;", "Lkotlin/coroutines/CoroutineContext;", "emitContext", "e", "(Law3/j;Lkotlin/coroutines/CoroutineContext;)Law3/j;", "V", "newContext", "value", "", "countOrElement", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "block", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bw3.e */
/* loaded from: classes11.dex */
public final class C7161e {
    @NotNull
    /* renamed from: b */
    public static final <T> AbstractC7160d<T> m30388b(@NotNull InterfaceC5604i<? extends T> interfaceC5604i) {
        AbstractC7160d<T> abstractC7160d = interfaceC5604i instanceof AbstractC7160d ? (AbstractC7160d) interfaceC5604i : null;
        if (abstractC7160d == null) {
            return new C7163g(interfaceC5604i, null, 0, null, 14, null);
        }
        return abstractC7160d;
    }

    /* renamed from: c */
    public static final <T, V> Object m30389c(@NotNull CoroutineContext coroutineContext, V v14, @NotNull Object obj, @NotNull Function2<? super V, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) {
        Object objM61099i = C20889j0.m61099i(coroutineContext, obj);
        try {
            C7181y c7181y = new C7181y(continuation, coroutineContext);
            Object objM123667e = !(function2 instanceof BaseContinuationImpl) ? IntrinsicsKt__IntrinsicsJvmKt.m123667e(function2, v14, c7181y) : ((Function2) TypeIntrinsics.m123877f(function2, 2)).invoke(v14, c7181y);
            C20889j0.m61096f(coroutineContext, objM61099i);
            if (objM123667e == C23268a.m68194g()) {
                DebugProbesKt.c(continuation);
            }
            return objM123667e;
        } catch (Throwable th4) {
            C20889j0.m61096f(coroutineContext, objM61099i);
            throw th4;
        }
    }

    /* renamed from: d */
    public static /* synthetic */ Object m30390d(CoroutineContext coroutineContext, Object obj, Object obj2, Function2 function2, Continuation continuation, int i14, Object obj3) {
        if ((i14 & 4) != 0) {
            obj2 = C20889j0.m61097g(coroutineContext);
        }
        return m30389c(coroutineContext, obj, obj2, function2, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static final <T> InterfaceC5606j<T> m30391e(InterfaceC5606j<? super T> interfaceC5606j, CoroutineContext coroutineContext) {
        return ((interfaceC5606j instanceof C7180x) || (interfaceC5606j instanceof C7173q)) ? interfaceC5606j : new C7157a0(interfaceC5606j, coroutineContext);
    }
}
