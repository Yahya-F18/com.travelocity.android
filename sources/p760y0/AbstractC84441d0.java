package p760y0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SnapshotStateMap.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0010&\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0010\b\"\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B5\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\u0011\u0010\rR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R)\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010 \u001a\u00020\u00198\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR0\u0010%\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00078\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010!\u001a\u0004\b\u001a\u0010\"\"\u0004\b#\u0010$R0\u0010(\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00078\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b&\u0010!\u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$¨\u0006)"}, m122960d2 = {"Ly0/d0;", "K", "V", "", "Ly0/x;", "map", "", "", "iterator", "<init>", "(Ly0/x;Ljava/util/Iterator;)V", "", "remove", "()V", "", "hasNext", "()Z", "e", "d", "Ly0/x;", "g", "()Ly0/x;", "Ljava/util/Iterator;", "getIterator", "()Ljava/util/Iterator;", "", PhoneLaunchActivity.TAG, "I", "getModification", "()I", "setModification", "(I)V", "modification", "Ljava/util/Map$Entry;", "()Ljava/util/Map$Entry;", "setCurrent", "(Ljava/util/Map$Entry;)V", "current", "h", "setNext", "next", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y0.d0 */
/* loaded from: classes.dex */
public abstract class AbstractC84441d0<K, V> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final SnapshotStateMap<K, V> map;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Iterator<Map.Entry<K, V>> iterator;

    /* renamed from: f, reason: from kotlin metadata */
    public int modification;

    /* renamed from: g, reason: from kotlin metadata */
    public Map.Entry<? extends K, ? extends V> current;

    /* renamed from: h, reason: from kotlin metadata */
    public Map.Entry<? extends K, ? extends V> next;

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC84441d0(@NotNull SnapshotStateMap<K, V> snapshotStateMap, @NotNull Iterator<? extends Map.Entry<? extends K, ? extends V>> it) {
        this.map = snapshotStateMap;
        this.iterator = it;
        this.modification = snapshotStateMap.m265915d();
        m265729e();
    }

    /* renamed from: e */
    public final void m265729e() {
        this.current = this.next;
        this.next = this.iterator.hasNext() ? this.iterator.next() : null;
    }

    /* renamed from: f */
    public final Map.Entry<K, V> m265730f() {
        return this.current;
    }

    @NotNull
    /* renamed from: g */
    public final SnapshotStateMap<K, V> m265731g() {
        return this.map;
    }

    /* renamed from: h */
    public final Map.Entry<K, V> m265732h() {
        return this.next;
    }

    public final boolean hasNext() {
        return this.next != null;
    }

    public final void remove() {
        if (m265731g().m265915d() != this.modification) {
            throw new ConcurrentModificationException();
        }
        Map.Entry<? extends K, ? extends V> entry = this.current;
        if (entry == null) {
            throw new IllegalStateException();
        }
        this.map.remove(entry.getKey());
        this.current = null;
        Unit unit = Unit.f159932a;
        this.modification = m265731g().m265915d();
    }
}
