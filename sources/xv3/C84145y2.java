package xv3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw3.C20875c0;
import cw3.C20891k0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: EventLoop.common.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\n\u0010\u000bR(\u0010\u0010\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040\fj\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\t\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u0011"}, m122960d2 = {"Lxv3/y2;", "", "<init>", "()V", "Lxv3/k1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lxv3/k1;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "eventLoop", "d", "(Lxv3/k1;)V", "Ljava/lang/ThreadLocal;", "Lkotlinx/coroutines/internal/CommonThreadLocal;", "b", "Ljava/lang/ThreadLocal;", "ref", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xv3.y2 */
/* loaded from: classes11.dex */
public final class C84145y2 {

    /* renamed from: a */
    @NotNull
    public static final C84145y2 f346831a = new C84145y2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final ThreadLocal<AbstractC84088k1> ref = C20891k0.m61102a(new C20875c0("ThreadLocalEventLoop"));

    /* renamed from: a */
    public final AbstractC84088k1 m264768a() {
        return ref.get();
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC84088k1 m264769b() {
        ThreadLocal<AbstractC84088k1> threadLocal = ref;
        AbstractC84088k1 abstractC84088k1 = threadLocal.get();
        if (abstractC84088k1 != null) {
            return abstractC84088k1;
        }
        AbstractC84088k1 abstractC84088k1M264676a = C84100n1.m264676a();
        threadLocal.set(abstractC84088k1M264676a);
        return abstractC84088k1M264676a;
    }

    /* renamed from: c */
    public final void m264770c() {
        ref.set(null);
    }

    /* renamed from: d */
    public final void m264771d(@NotNull AbstractC84088k1 eventLoop) {
        ref.set(eventLoop);
    }
}
