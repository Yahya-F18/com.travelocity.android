package cw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p001a.C0001a;

/* compiled from: StackTraceRecovery.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0003\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006\"\u001c\u0010\f\u001a\n \t*\u0004\u0018\u00010\b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u001c\u0010\u000e\u001a\n \t*\u0004\u0018\u00010\b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000b*\f\b\u0000\u0010\u0010\"\u00020\u000f2\u00020\u000f*\f\b\u0000\u0010\u0011\"\u00020\u00052\u00020\u0005¨\u0006\u0012"}, m122960d2 = {"", "E", "exception", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "Ljava/lang/StackTraceElement;", "Ljava/lang/StackTraceElement;", "ARTIFICIAL_FRAME", "", "kotlin.jvm.PlatformType", "b", "Ljava/lang/String;", "baseContinuationImplClassName", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "stackTraceRecoveryClassName", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "CoroutineStackFrame", "StackTraceElement", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cw3.b0 */
/* loaded from: classes11.dex */
public final class C20873b0 {

    /* renamed from: a */
    @NotNull
    public static final StackTraceElement f71941a = new C0001a().m0a();

    /* renamed from: b */
    public static final String f71942b;

    /* renamed from: c */
    public static final String f71943c;

    static {
        Object objM122974b;
        Object objM122974b2;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM122974b = Result.m122974b(BaseContinuationImpl.class.getCanonicalName());
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.INSTANCE;
            objM122974b = Result.m122974b(ResultKt.m122983a(th4));
        }
        if (Result.m122977e(objM122974b) != null) {
            objM122974b = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        f71942b = (String) objM122974b;
        try {
            objM122974b2 = Result.m122974b(C20873b0.class.getCanonicalName());
        } catch (Throwable th5) {
            Result.Companion companion3 = Result.INSTANCE;
            objM122974b2 = Result.m122974b(ResultKt.m122983a(th5));
        }
        if (Result.m122977e(objM122974b2) != null) {
            objM122974b2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        f71943c = (String) objM122974b2;
    }

    @NotNull
    /* renamed from: a */
    public static final <E extends Throwable> E m61043a(@NotNull E e14) {
        return e14;
    }
}
