package xv3;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EventLoop.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lxv3/h;", "Lxv3/l1;", "Ljava/lang/Thread;", "thread", "<init>", "(Ljava/lang/Thread;)V", "k", "Ljava/lang/Thread;", "f1", "()Ljava/lang/Thread;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.h */
/* loaded from: classes11.dex */
public final class C84073h extends AbstractC84092l1 {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Thread thread;

    public C84073h(@NotNull Thread thread) {
        this.thread = thread;
    }

    @Override // xv3.AbstractC84096m1
    @NotNull
    /* renamed from: f1, reason: from getter */
    public Thread getThread() {
        return this.thread;
    }
}
