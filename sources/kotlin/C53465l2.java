package kotlin;

import androidx.compose.runtime.C3056i;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;
import p795z0.InterfaceC86424b;

/* compiled from: SlotTable.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, m122960d2 = {"Ln0/l2;", "Lz0/b;", "", "Landroidx/compose/runtime/i;", "table", "", "group", "version", "<init>", "(Landroidx/compose/runtime/i;II)V", "", "b", "()V", "", "iterator", "()Ljava/util/Iterator;", "d", "Landroidx/compose/runtime/i;", "getTable", "()Landroidx/compose/runtime/i;", "e", "I", "getGroup", "()I", PhoneLaunchActivity.TAG, "getVersion", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n0.l2 */
/* loaded from: classes.dex */
public final class C53465l2 implements InterfaceC86424b, Iterable<InterfaceC86424b>, KMappedMarker {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C3056i table;

    /* renamed from: e, reason: from kotlin metadata */
    public final int group;

    /* renamed from: f, reason: from kotlin metadata */
    public final int version;

    public C53465l2(@NotNull C3056i c3056i, int i14, int i15) {
        this.table = c3056i;
        this.group = i14;
        this.version = i15;
    }

    /* renamed from: b */
    private final void m167489b() {
        if (this.table.getVersion() != this.version) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<InterfaceC86424b> iterator() {
        m167489b();
        C53458k0 c53458k0M12618K = this.table.m12618K(this.group);
        if (c53458k0M12618K != null) {
            C3056i c3056i = this.table;
            int i14 = this.group;
            return new C53521z2(c3056i, i14, c53458k0M12618K, new C53422d(i14));
        }
        C3056i c3056i2 = this.table;
        int i15 = this.group;
        return new C53453j0(c3056i2, i15 + 1, i15 + C53469m2.m167515I(c3056i2.getGroups(), this.group));
    }
}
