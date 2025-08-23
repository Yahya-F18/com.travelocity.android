package p397l3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Pools.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Ll3/h;", "", "T", "Ll3/g;", "", "maxPoolSize", "<init>", "(I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Object;", "instance", "", "b", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Object;", "lock", "core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l3.h */
/* loaded from: classes.dex */
public class C42825h<T> extends C42824g<T> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Object lock;

    public C42825h(int i14) {
        super(i14);
        this.lock = new Object();
    }

    @Override // p397l3.C42824g, p397l3.InterfaceC42823f
    /* renamed from: a */
    public T mo135051a() {
        T t14;
        synchronized (this.lock) {
            t14 = (T) super.mo135051a();
        }
        return t14;
    }

    @Override // p397l3.C42824g, p397l3.InterfaceC42823f
    /* renamed from: b */
    public boolean mo135052b(@NotNull T instance) {
        boolean zMo135052b;
        Intrinsics.checkNotNullParameter(instance, "instance");
        synchronized (this.lock) {
            zMo135052b = super.mo135052b(instance);
        }
        return zMo135052b;
    }
}
