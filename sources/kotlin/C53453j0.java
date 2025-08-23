package kotlin;

import androidx.compose.runtime.C3056i;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;
import p795z0.InterfaceC86424b;

/* compiled from: SlotTable.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u0014\u0010\u001c\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0016¨\u0006\u001d"}, m122960d2 = {"Ln0/j0;", "", "Lz0/b;", "Landroidx/compose/runtime/i;", "table", "", "start", "end", "<init>", "(Landroidx/compose/runtime/i;II)V", "", "hasNext", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lz0/b;", "", "d", "()V", "Landroidx/compose/runtime/i;", "getTable", "()Landroidx/compose/runtime/i;", "e", "I", "getEnd", "()I", PhoneLaunchActivity.TAG, LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "g", "version", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: n0.j0 */
/* loaded from: classes.dex */
public final class C53453j0 implements Iterator<InterfaceC86424b>, KMappedMarker {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C3056i table;

    /* renamed from: e, reason: from kotlin metadata */
    public final int end;

    /* renamed from: f, reason: from kotlin metadata */
    public int index;

    /* renamed from: g, reason: from kotlin metadata */
    public final int version;

    public C53453j0(@NotNull C3056i c3056i, int i14, int i15) {
        this.table = c3056i;
        this.end = i15;
        this.index = i14;
        this.version = c3056i.getVersion();
        if (c3056i.getWriter()) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InterfaceC86424b next() {
        m167461d();
        int i14 = this.index;
        this.index = C53469m2.m167515I(this.table.getGroups(), i14) + i14;
        return new C53465l2(this.table, i14, this.version);
    }

    /* renamed from: d */
    public final void m167461d() {
        if (this.table.getVersion() != this.version) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.index < this.end;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
