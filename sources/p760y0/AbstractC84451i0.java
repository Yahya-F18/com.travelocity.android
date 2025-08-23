package p760y0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Snapshot.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0000H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0000H&¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0011\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0016\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\t\"\u0004\b\u0015\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Ly0/i0;", "", "<init>", "()V", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ly0/i0;)V", "d", "()Ly0/i0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", PhoneLaunchActivity.TAG, "()I", "h", "(I)V", "snapshotId", "b", "Ly0/i0;", "e", "g", "next", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: y0.i0 */
/* loaded from: classes.dex */
public abstract class AbstractC84451i0 {

    /* renamed from: a, reason: from kotlin metadata */
    public int snapshotId = C84461p.m265820H().getId();

    /* renamed from: b, reason: from kotlin metadata */
    public AbstractC84451i0 next;

    /* renamed from: c */
    public abstract void mo9482c(@NotNull AbstractC84451i0 value);

    @NotNull
    /* renamed from: d */
    public abstract AbstractC84451i0 mo9483d();

    /* renamed from: e, reason: from getter */
    public final AbstractC84451i0 getNext() {
        return this.next;
    }

    /* renamed from: f, reason: from getter */
    public final int getSnapshotId() {
        return this.snapshotId;
    }

    /* renamed from: g */
    public final void m265742g(AbstractC84451i0 abstractC84451i0) {
        this.next = abstractC84451i0;
    }

    /* renamed from: h */
    public final void m265743h(int i14) {
        this.snapshotId = i14;
    }
}
