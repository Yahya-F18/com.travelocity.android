package dw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw3.C20884h;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Cancellable.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0004\u001a=\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001aQ\u0010\u000b\u001a\u00020\u0005\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\u0000*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t2\u0006\u0010\n\u001a\u00028\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\u000e\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00050\u00022\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a#\u0010\u0012\u001a\u00020\u00052\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"T", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "completion", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V", "R", "Lkotlin/Function2;", "receiver", "d", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V", "fatalCompletion", "b", "(Lkotlin/coroutines/Continuation;Lkotlin/coroutines/Continuation;)V", "", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/coroutines/Continuation;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dw3.a */
/* loaded from: classes11.dex */
public final class C23605a {
    /* renamed from: a */
    public static final void m69403a(Continuation<?> continuation, Throwable th4) throws Throwable {
        Result.Companion companion = Result.INSTANCE;
        continuation.resumeWith(Result.m122974b(ResultKt.m122983a(th4)));
        throw th4;
    }

    /* renamed from: b */
    public static final void m69404b(@NotNull Continuation<? super Unit> continuation, @NotNull Continuation<?> continuation2) throws Throwable {
        try {
            Continuation continuationM123666d = IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation);
            Result.Companion companion = Result.INSTANCE;
            C20884h.m61077b(continuationM123666d, Result.m122974b(Unit.f159932a));
        } catch (Throwable th4) {
            m69403a(continuation2, th4);
        }
    }

    /* renamed from: c */
    public static final <T> void m69405c(@NotNull Function1<? super Continuation<? super T>, ? extends Object> function1, @NotNull Continuation<? super T> continuation) throws Throwable {
        try {
            Continuation continuationM123666d = IntrinsicsKt__IntrinsicsJvmKt.m123666d(IntrinsicsKt__IntrinsicsJvmKt.m123663a(function1, continuation));
            Result.Companion companion = Result.INSTANCE;
            C20884h.m61077b(continuationM123666d, Result.m122974b(Unit.f159932a));
        } catch (Throwable th4) {
            m69403a(continuation, th4);
        }
    }

    /* renamed from: d */
    public static final <R, T> void m69406d(@NotNull Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2, R r14, @NotNull Continuation<? super T> continuation) {
        try {
            Continuation continuationM123666d = IntrinsicsKt__IntrinsicsJvmKt.m123666d(IntrinsicsKt__IntrinsicsJvmKt.m123664b(function2, r14, continuation));
            Result.Companion companion = Result.INSTANCE;
            C20884h.m61077b(continuationM123666d, Result.m122974b(Unit.f159932a));
        } catch (Throwable th4) {
            m69403a(continuation, th4);
        }
    }
}
