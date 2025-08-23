package androidx.compose.runtime;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53476o1;
import kotlin.InterfaceC53427e;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Applier.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u0012\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0007H$¢\u0006\u0004\b\f\u0010\nJ)\u0010\u0011\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0004¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0015\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0004¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR*\u0010\u001d\u001a\u00028\u00002\u0006\u0010\u001c\u001a\u00028\u00008\u0016@TX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u0005¨\u0006 "}, m122960d2 = {"Landroidx/compose/runtime/AbstractApplier;", "T", "Ln0/e;", "root", "<init>", "(Ljava/lang/Object;)V", "node", "", "down", "up", "()V", "clear", "onClear", "", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "count", "remove", "(Ljava/util/List;II)V", UrlParamsAndKeys.originKey, UrlParamsAndKeys.destinationKey, "move", "(Ljava/util/List;III)V", "Ljava/lang/Object;", "getRoot", "()Ljava/lang/Object;", "stack", "Ljava/util/List;", "<set-?>", "current", "getCurrent", "setCurrent", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public abstract class AbstractApplier<T> implements InterfaceC53427e<T> {
    public static final int $stable = 8;
    private T current;
    private final T root;

    @NotNull
    private final List<T> stack = new ArrayList();

    public AbstractApplier(T t14) {
        this.root = t14;
        this.current = t14;
    }

    @Override // kotlin.InterfaceC53427e
    public final void clear() {
        this.stack.clear();
        setCurrent(this.root);
        onClear();
    }

    @Override // kotlin.InterfaceC53427e
    public void down(T node) {
        this.stack.add(getCurrent());
        setCurrent(node);
    }

    @Override // kotlin.InterfaceC53427e
    public T getCurrent() {
        return this.current;
    }

    public final T getRoot() {
        return this.root;
    }

    @Override // kotlin.InterfaceC53427e
    public abstract /* synthetic */ void insertBottomUp(int i14, Object obj);

    @Override // kotlin.InterfaceC53427e
    public abstract /* synthetic */ void insertTopDown(int i14, Object obj);

    @Override // kotlin.InterfaceC53427e
    public abstract /* synthetic */ void move(int i14, int i15, int i16);

    public final void move(@NotNull List<T> list, int i14, int i15, int i16) {
        int i17 = i14 > i15 ? i15 : i15 - i16;
        if (i16 != 1) {
            List<T> listSubList = list.subList(i14, i16 + i14);
            List listT1 = CollectionsKt.m123358t1(listSubList);
            listSubList.clear();
            list.addAll(i17, listT1);
            return;
        }
        if (i14 == i15 + 1 || i14 == i15 - 1) {
            list.set(i14, list.set(i15, list.get(i14)));
        } else {
            list.add(i17, list.remove(i14));
        }
    }

    @Override // kotlin.InterfaceC53427e
    public /* bridge */ /* synthetic */ void onBeginChanges() {
        super.onBeginChanges();
    }

    public abstract void onClear();

    @Override // kotlin.InterfaceC53427e
    public /* bridge */ /* synthetic */ void onEndChanges() {
        super.onEndChanges();
    }

    @Override // kotlin.InterfaceC53427e
    public abstract /* synthetic */ void remove(int i14, int i15);

    public final void remove(@NotNull List<T> list, int i14, int i15) {
        if (i15 == 1) {
            list.remove(i14);
        } else {
            list.subList(i14, i15 + i14).clear();
        }
    }

    public void setCurrent(T t14) {
        this.current = t14;
    }

    @Override // kotlin.InterfaceC53427e
    /* renamed from: up */
    public void mo12153up() {
        if (this.stack.isEmpty()) {
            C53476o1.m167580b("empty stack");
        }
        setCurrent(this.stack.remove(r0.size() - 1));
    }
}
