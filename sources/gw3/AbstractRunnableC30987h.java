package gw3;

import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* compiled from: Tasks.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\t\b \u0018\u00002\u00060\u0001j\u0002`\u0002B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0004\b\b\u0010\tB\t\b\u0010¢\u0006\u0004\b\b\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u0007\u001a\u00060\u0005j\u0002`\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lgw3/h;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "", "submissionTime", "", "Lkotlinx/coroutines/scheduling/TaskContext;", "taskContext", "<init>", "(JZ)V", "()V", "d", "J", "e", "Z", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gw3.h */
/* loaded from: classes11.dex */
public abstract class AbstractRunnableC30987h implements Runnable {

    /* renamed from: d, reason: from kotlin metadata */
    @JvmField
    public long submissionTime;

    /* renamed from: e, reason: from kotlin metadata */
    @JvmField
    public boolean taskContext;

    public AbstractRunnableC30987h(long j14, boolean z14) {
        this.submissionTime = j14;
        this.taskContext = z14;
    }

    public AbstractRunnableC30987h() {
        this(0L, false);
    }
}
