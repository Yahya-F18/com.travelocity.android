package p281h7;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FrameDataApi31.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ?\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R$\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 ¨\u0006#"}, m122960d2 = {"Lh7/c;", "Lh7/b;", "", "frameStartNanos", "frameDurationUiNanos", "frameDurationCpuNanos", "frameDurationTotalNanos", "frameOverrunNanos", "", "isJank", "", "Lh7/h;", "states", "<init>", "(JJJJJZLjava/util/List;)V", "", "h", "(JJJJJZ)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "<set-?>", PhoneLaunchActivity.TAG, "J", "getFrameDurationTotalNanos", "()J", "g", "getFrameOverrunNanos", "metrics-performance_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: h7.c, reason: from toString */
/* loaded from: classes12.dex */
public final class FrameData extends p281h7.FrameData {

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public long frameDurationTotalNanos;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public long frameOverrunNanos;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameData(long j14, long j15, long j16, long j17, long j18, boolean z14, @NotNull List<C31467h> states) {
        super(j14, j15, j16, z14, states);
        Intrinsics.checkNotNullParameter(states, "states");
        this.frameDurationTotalNanos = j17;
        this.frameOverrunNanos = j18;
    }

    @Override // p281h7.FrameData, p281h7.FrameData
    public boolean equals(Object other) {
        if (!(other instanceof FrameData) || !super.equals(other)) {
            return false;
        }
        FrameData frameData = (FrameData) other;
        return this.frameDurationTotalNanos == frameData.frameDurationTotalNanos && this.frameOverrunNanos == frameData.frameOverrunNanos;
    }

    /* renamed from: h */
    public final void m93625h(long frameStartNanos, long frameDurationUiNanos, long frameDurationCpuNanos, long frameDurationTotalNanos, long frameOverrunNanos, boolean isJank) {
        super.m93624g(frameStartNanos, frameDurationUiNanos, frameDurationCpuNanos, isJank);
        this.frameDurationTotalNanos = frameDurationTotalNanos;
        this.frameOverrunNanos = frameOverrunNanos;
    }

    @Override // p281h7.FrameData, p281h7.FrameData
    public int hashCode() {
        return (super.hashCode() * 31) + (Long.hashCode(this.frameDurationTotalNanos) * 31) + Long.hashCode(this.frameOverrunNanos);
    }

    @Override // p281h7.FrameData, p281h7.FrameData
    @NotNull
    public String toString() {
        return "FrameData(frameStartNanos=" + getFrameStartNanos() + ", frameDurationUiNanos=" + getFrameDurationUiNanos() + ", frameDurationCpuNanos=" + getFrameDurationCpuNanos() + ", frameDurationTotalNanos=" + this.frameDurationTotalNanos + ", frameOverrunNanos=" + this.frameOverrunNanos + ", isJank=" + getIsJank() + ", states=" + m93620c() + ')';
    }
}
