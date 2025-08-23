package androidx.compose.runtime;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.InterfaceC53427e;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Applier.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0018\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\rR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0016\u0010\u001d\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0014\u0010 \u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m122960d2 = {"Landroidx/compose/runtime/OffsetApplier;", "N", "Ln0/e;", "applier", "", "offset", "<init>", "(Ln0/e;I)V", "node", "", "down", "(Ljava/lang/Object;)V", "up", "()V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "instance", "insertTopDown", "(ILjava/lang/Object;)V", "insertBottomUp", "count", "remove", "(II)V", UrlParamsAndKeys.originKey, UrlParamsAndKeys.destinationKey, "move", "(III)V", "clear", "Ln0/e;", "I", "nesting", "getCurrent", "()Ljava/lang/Object;", "current", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class OffsetApplier<N> implements InterfaceC53427e<N> {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC53427e<N> applier;
    private int nesting;
    private final int offset;

    public OffsetApplier(@NotNull InterfaceC53427e<N> interfaceC53427e, int i14) {
        this.applier = interfaceC53427e;
        this.offset = i14;
    }

    @Override // kotlin.InterfaceC53427e
    public void clear() {
        C3049b.m12491s("Clear is not valid on OffsetApplier");
    }

    @Override // kotlin.InterfaceC53427e
    public void down(N node) {
        this.nesting++;
        this.applier.down(node);
    }

    @Override // kotlin.InterfaceC53427e
    public N getCurrent() {
        return this.applier.getCurrent();
    }

    @Override // kotlin.InterfaceC53427e
    public void insertBottomUp(int index, N instance) {
        this.applier.insertBottomUp(index + (this.nesting == 0 ? this.offset : 0), instance);
    }

    @Override // kotlin.InterfaceC53427e
    public void insertTopDown(int index, N instance) {
        this.applier.insertTopDown(index + (this.nesting == 0 ? this.offset : 0), instance);
    }

    @Override // kotlin.InterfaceC53427e
    public void move(int from, int to4, int count) {
        int i14 = this.nesting == 0 ? this.offset : 0;
        this.applier.move(from + i14, to4 + i14, count);
    }

    @Override // kotlin.InterfaceC53427e
    public /* bridge */ /* synthetic */ void onBeginChanges() {
        super.onBeginChanges();
    }

    @Override // kotlin.InterfaceC53427e
    public /* bridge */ /* synthetic */ void onEndChanges() {
        super.onEndChanges();
    }

    @Override // kotlin.InterfaceC53427e
    public void remove(int index, int count) {
        this.applier.remove(index + (this.nesting == 0 ? this.offset : 0), count);
    }

    @Override // kotlin.InterfaceC53427e
    /* renamed from: up */
    public void mo12153up() {
        if (!(this.nesting > 0)) {
            C3049b.m12491s("OffsetApplier up called with no corresponding down");
        }
        this.nesting--;
        this.applier.mo12153up();
    }
}
