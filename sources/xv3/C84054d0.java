package xv3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompletionState.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0003\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a-\u0010\u0007\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a3\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"T", "Lkotlin/Result;", "", "b", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lxv3/n;", "caller", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Object;Lxv3/n;)Ljava/lang/Object;", "state", "Lkotlin/coroutines/Continuation;", "uCont", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xv3.d0 */
/* loaded from: classes11.dex */
public final class C84054d0 {
    @NotNull
    /* renamed from: a */
    public static final <T> Object m264461a(Object obj, @NotNull Continuation<? super T> continuation) {
        if (!(obj instanceof C84049c0)) {
            return Result.m122974b(obj);
        }
        Result.Companion companion = Result.INSTANCE;
        return Result.m122974b(ResultKt.m122983a(((C84049c0) obj).cause));
    }

    /* renamed from: b */
    public static final <T> Object m264462b(@NotNull Object obj) {
        Throwable thM122977e = Result.m122977e(obj);
        return thM122977e == null ? obj : new C84049c0(thM122977e, false, 2, null);
    }

    /* renamed from: c */
    public static final <T> Object m264463c(@NotNull Object obj, @NotNull InterfaceC84098n<?> interfaceC84098n) {
        Throwable thM122977e = Result.m122977e(obj);
        return thM122977e == null ? obj : new C84049c0(thM122977e, false, 2, null);
    }
}
