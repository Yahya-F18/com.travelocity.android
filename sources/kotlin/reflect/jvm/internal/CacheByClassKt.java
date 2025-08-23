package kotlin.reflect.jvm.internal;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nu3.C56203f;
import org.jetbrains.annotations.NotNull;

/* compiled from: CacheByClass.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0016\u0010\u0004\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"", "V", "Lkotlin/Function1;", "Ljava/lang/Class;", "compute", "Lkotlin/reflect/jvm/internal/CacheByClass;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function1;)Lkotlin/reflect/jvm/internal/CacheByClass;", "kotlin-reflection"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class CacheByClassKt {
    static {
        Object objM122974b;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM122974b = Result.m122974b(Class.forName("java.lang.ClassValue"));
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.INSTANCE;
            objM122974b = Result.m122974b(ResultKt.m122983a(th4));
        }
        if (Result.m122980h(objM122974b)) {
            objM122974b = Boolean.TRUE;
        }
        Object objM122974b2 = Result.m122974b(objM122974b);
        Boolean bool = Boolean.FALSE;
        if (Result.m122979g(objM122974b2)) {
            objM122974b2 = bool;
        }
        ((Boolean) objM122974b2).getClass();
    }

    @NotNull
    /* renamed from: a */
    public static final <V> CacheByClass<V> m124036a(@NotNull Function1<? super Class<?>, ? extends V> compute) {
        Intrinsics.checkNotNullParameter(compute, "compute");
        return new C56203f(compute);
    }
}
