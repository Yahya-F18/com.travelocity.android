package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ValueHolders.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u000e\u001a\u00028\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Ln0/t0;", "T", "Ln0/j3;", "Lkotlin/Function0;", "valueProducer", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Ln0/n1;", "map", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/n1;)Ljava/lang/Object;", "Lkotlin/Lazy;", "b", "()Ljava/lang/Object;", "current", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: n0.t0 */
/* loaded from: classes.dex */
public final class C53495t0<T> implements InterfaceC53456j3<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy current;

    public C53495t0(@NotNull Function0<? extends T> function0) {
        this.current = LazyKt__LazyJVMKt.m122956b(function0);
    }

    @Override // kotlin.InterfaceC53456j3
    /* renamed from: a */
    public T mo167407a(@NotNull InterfaceC53472n1 map) {
        return m167639b();
    }

    /* renamed from: b */
    public final T m167639b() {
        return (T) this.current.getValue();
    }
}
