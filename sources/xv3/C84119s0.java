package xv3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw3.C20882g;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: DebugStrings.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a\u0017\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0007\u001a\u00020\u0001*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\"\u0018\u0010\t\u001a\u00020\u0001*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006¨\u0006\n"}, m122960d2 = {"Lkotlin/coroutines/Continuation;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/coroutines/Continuation;)Ljava/lang/String;", "", "b", "(Ljava/lang/Object;)Ljava/lang/String;", "hexAddress", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "classSimpleName", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xv3.s0 */
/* loaded from: classes11.dex */
public final class C84119s0 {
    @NotNull
    /* renamed from: a */
    public static final String m264733a(@NotNull Object obj) {
        return obj.getClass().getSimpleName();
    }

    @NotNull
    /* renamed from: b */
    public static final String m264734b(@NotNull Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    @NotNull
    /* renamed from: c */
    public static final String m264735c(@NotNull Continuation<?> continuation) {
        Object objM122974b;
        if (continuation instanceof C20882g) {
            return ((C20882g) continuation).toString();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM122974b = Result.m122974b(continuation + '@' + m264734b(continuation));
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.INSTANCE;
            objM122974b = Result.m122974b(ResultKt.m122983a(th4));
        }
        if (Result.m122977e(objM122974b) != null) {
            objM122974b = continuation.getClass().getName() + '@' + m264734b(continuation);
        }
        return (String) objM122974b;
    }
}
