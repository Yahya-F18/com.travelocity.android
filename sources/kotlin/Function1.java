package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ApolloExceptionHandler.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\f\" \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004\"4\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0006\u0010\u0004\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000e"}, m122960d2 = {"Lkotlin/Function1;", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "DEFAULT_EXCEPTION_HANDLER", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkotlin/jvm/functions/Function1;", "setApolloExceptionHandler", "(Lkotlin/jvm/functions/Function1;)V", "getApolloExceptionHandler$annotations", "()V", "apolloExceptionHandler", "apollo-api"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ab.b, reason: from Kotlin metadata */
/* loaded from: classes12.dex */
public final class Function1 {

    /* renamed from: a */
    @NotNull
    public static final kotlin.jvm.functions.Function1<Throwable, Unit> f2030a;

    /* renamed from: b */
    @NotNull
    public static kotlin.jvm.functions.Function1<? super Throwable, Unit> f2031b;

    static {
        kotlin.jvm.functions.Function1<Throwable, Unit> function1 = new kotlin.jvm.functions.Function1() { // from class: ab.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Function1.m1230b((Throwable) obj);
            }
        };
        f2030a = function1;
        f2031b = function1;
    }

    /* renamed from: b */
    public static final Unit m1230b(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        System.out.println((Object) "Apollo: unhandled exception");
        it.printStackTrace();
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: c */
    public static final kotlin.jvm.functions.Function1<Throwable, Unit> m1231c() {
        return f2031b;
    }
}
