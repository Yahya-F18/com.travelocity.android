package aa3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SingletonHolderCheckout.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0010\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u0001*\n\b\u0001\u0010\u0003 \u0000*\u00020\u00012\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u0001¢\u0006\u0004\b\t\u0010\nR$\u0010\f\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00048\b@\bX\u0088\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0018\u0010\u000f\u001a\u0004\u0018\u00018\u00008\b@\bX\u0088\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Laa3/a;", "", "T", "A", "Lkotlin/Function1;", "ctx", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "arg", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlin/jvm/functions/Function1;", "creator", "b", "Ljava/lang/Object;", "instance", "checkout_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: aa3.a */
/* loaded from: classes7.dex */
public class C0421a<T, A> {

    /* renamed from: a, reason: from kotlin metadata */
    public Function1<? super A, ? extends T> creator;

    /* renamed from: b, reason: from kotlin metadata */
    public volatile T instance;

    public C0421a(@NotNull Function1<? super A, ? extends T> ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.creator = ctx;
    }

    @NotNull
    /* renamed from: a */
    public final T m1228a(@NotNull A arg) {
        T tInvoke;
        Intrinsics.checkNotNullParameter(arg, "arg");
        T t14 = this.instance;
        if (t14 != null) {
            return t14;
        }
        synchronized (this) {
            tInvoke = this.instance;
            if (tInvoke == null) {
                Function1<? super A, ? extends T> function1 = this.creator;
                Intrinsics.m123812g(function1);
                tInvoke = function1.invoke(arg);
                this.instance = tInvoke;
                this.creator = null;
            }
        }
        return tInvoke;
    }
}
