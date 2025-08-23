package dw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw3.C20889j0;
import cw3.C20908y;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.TimeoutCancellationException;
import org.jetbrains.annotations.NotNull;
import xv3.C84049c0;
import xv3.C84076h2;

/* compiled from: Undispatched.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aQ\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00022\u0006\u0010\u0005\u001a\u00028\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0000¢\u0006\u0004\b\b\u0010\t\u001aX\u0010\r\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0005\u001a\u00028\u00012'\u0010\f\u001a#\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002¢\u0006\u0002\b\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001aX\u0010\u000f\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0005\u001a\u00028\u00012'\u0010\f\u001a#\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002¢\u0006\u0002\b\u000bH\u0000¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"R", "T", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "receiver", "completion", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V", "Lcw3/y;", "Lkotlin/ExtensionFunctionType;", "block", "b", "(Lcw3/y;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dw3.b */
/* loaded from: classes11.dex */
public final class C23606b {
    /* renamed from: a */
    public static final <R, T> void m69407a(@NotNull Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2, R r14, @NotNull Continuation<? super T> continuation) {
        Continuation continuationA = DebugProbesKt.a(continuation);
        try {
            CoroutineContext f160152d = continuationA.getF93709d();
            Object objM61099i = C20889j0.m61099i(f160152d, null);
            try {
                DebugProbesKt.b(continuationA);
                Object objM123667e = !(function2 instanceof BaseContinuationImpl) ? IntrinsicsKt__IntrinsicsJvmKt.m123667e(function2, r14, continuationA) : ((Function2) TypeIntrinsics.m123877f(function2, 2)).invoke(r14, continuationA);
                C20889j0.m61096f(f160152d, objM61099i);
                if (objM123667e != C23268a.m68194g()) {
                    continuationA.resumeWith(Result.m122974b(objM123667e));
                }
            } catch (Throwable th4) {
                C20889j0.m61096f(f160152d, objM61099i);
                throw th4;
            }
        } catch (Throwable th5) {
            Result.Companion companion = Result.INSTANCE;
            continuationA.resumeWith(Result.m122974b(ResultKt.m122983a(th5)));
        }
    }

    /* renamed from: b */
    public static final <T, R> Object m69408b(@NotNull C20908y<? super T> c20908y, R r14, @NotNull Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2) {
        Object c84049c0;
        try {
            c84049c0 = !(function2 instanceof BaseContinuationImpl) ? IntrinsicsKt__IntrinsicsJvmKt.m123667e(function2, r14, c20908y) : ((Function2) TypeIntrinsics.m123877f(function2, 2)).invoke(r14, c20908y);
        } catch (Throwable th4) {
            c84049c0 = new C84049c0(th4, false, 2, null);
        }
        if (c84049c0 == C23268a.m68194g()) {
            return C23268a.m68194g();
        }
        Object objM264529B0 = c20908y.m264529B0(c84049c0);
        if (objM264529B0 == C84076h2.f346763b) {
            return C23268a.m68194g();
        }
        if (objM264529B0 instanceof C84049c0) {
            throw ((C84049c0) objM264529B0).cause;
        }
        return C84076h2.m264598h(objM264529B0);
    }

    /* renamed from: c */
    public static final <T, R> Object m69409c(@NotNull C20908y<? super T> c20908y, R r14, @NotNull Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2) throws Throwable {
        Object c84049c0;
        try {
            c84049c0 = !(function2 instanceof BaseContinuationImpl) ? IntrinsicsKt__IntrinsicsJvmKt.m123667e(function2, r14, c20908y) : ((Function2) TypeIntrinsics.m123877f(function2, 2)).invoke(r14, c20908y);
        } catch (Throwable th4) {
            c84049c0 = new C84049c0(th4, false, 2, null);
        }
        if (c84049c0 == C23268a.m68194g()) {
            return C23268a.m68194g();
        }
        Object objM264529B0 = c20908y.m264529B0(c84049c0);
        if (objM264529B0 == C84076h2.f346763b) {
            return C23268a.m68194g();
        }
        if (objM264529B0 instanceof C84049c0) {
            Throwable th5 = ((C84049c0) objM264529B0).cause;
            if (!(th5 instanceof TimeoutCancellationException) || ((TimeoutCancellationException) th5).coroutine != c20908y) {
                throw th5;
            }
            if (c84049c0 instanceof C84049c0) {
                throw ((C84049c0) c84049c0).cause;
            }
        } else {
            c84049c0 = C84076h2.m264598h(objM264529B0);
        }
        return c84049c0;
    }
}
