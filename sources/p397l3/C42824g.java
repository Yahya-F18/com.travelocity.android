package p397l3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Pools.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0011\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\rR\u001c\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Ll3/g;", "", "T", "Ll3/f;", "", "maxPoolSize", "<init>", "(I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Object;", "instance", "", "b", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "[Ljava/lang/Object;", "pool", "I", "poolSize", "core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l3.g */
/* loaded from: classes.dex */
public class C42824g<T> implements InterfaceC42823f<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Object[] pool;

    /* renamed from: b, reason: from kotlin metadata */
    public int poolSize;

    public C42824g(int i14) {
        if (i14 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.pool = new Object[i14];
    }

    @Override // p397l3.InterfaceC42823f
    /* renamed from: a */
    public T mo135051a() {
        int i14 = this.poolSize;
        if (i14 <= 0) {
            return null;
        }
        int i15 = i14 - 1;
        T t14 = (T) this.pool[i15];
        Intrinsics.m123813h(t14, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        this.pool[i15] = null;
        this.poolSize--;
        return t14;
    }

    @Override // p397l3.InterfaceC42823f
    /* renamed from: b */
    public boolean mo135052b(@NotNull T instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        if (m135053c(instance)) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i14 = this.poolSize;
        Object[] objArr = this.pool;
        if (i14 >= objArr.length) {
            return false;
        }
        objArr[i14] = instance;
        this.poolSize = i14 + 1;
        return true;
    }

    /* renamed from: c */
    public final boolean m135053c(T instance) {
        int i14 = this.poolSize;
        for (int i15 = 0; i15 < i14; i15++) {
            if (this.pool[i15] == instance) {
                return true;
            }
        }
        return false;
    }
}
