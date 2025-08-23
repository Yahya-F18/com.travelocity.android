package p591s0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: PersistentHashMapContentIterators.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\b \u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00020\u0004B;\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u001e\u0010\t\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u0017\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u0018R2\u0010\t\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\b0\u00078\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\"\u001a\u00020\u00128\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u001b\u0010#\u0012\u0004\b$\u0010\u0018¨\u0006%"}, m122960d2 = {"Ls0/e;", "K", "V", "T", "", "Ls0/t;", "node", "", "Ls0/u;", "path", "<init>", "(Ls0/t;[Ls0/u;)V", "d", "()Ljava/lang/Object;", "", "hasNext", "()Z", "next", "", "pathIndex", "g", "(I)I", "", "e", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "[Ls0/u;", PhoneLaunchActivity.TAG, "()[Ls0/u;", "I", "getPathLastIndex", "()I", "h", "(I)V", "pathLastIndex", "Z", "getHasNext$annotations", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: s0.e */
/* loaded from: classes.dex */
public abstract class AbstractC66929e<K, V, T> implements Iterator<T>, KMappedMarker {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC66945u<K, V, T>[] path;

    /* renamed from: e, reason: from kotlin metadata */
    public int pathLastIndex;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean hasNext = true;

    public AbstractC66929e(@NotNull C66944t<K, V> c66944t, @NotNull AbstractC66945u<K, V, T>[] abstractC66945uArr) {
        this.path = abstractC66945uArr;
        abstractC66945uArr[0].m209863n(c66944t.getBuffer(), c66944t.m209837m() * 2);
        this.pathLastIndex = 0;
        m209782e();
    }

    /* renamed from: a */
    public final void m209780a() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
    }

    /* renamed from: d */
    public final K m209781d() {
        m209780a();
        return this.path[this.pathLastIndex].m209855a();
    }

    /* renamed from: e */
    public final void m209782e() {
        if (this.path[this.pathLastIndex].m209859g()) {
            return;
        }
        for (int i14 = this.pathLastIndex; -1 < i14; i14--) {
            int iM209784g = m209784g(i14);
            if (iM209784g == -1 && this.path[i14].m209860h()) {
                this.path[i14].m209862k();
                iM209784g = m209784g(i14);
            }
            if (iM209784g != -1) {
                this.pathLastIndex = iM209784g;
                return;
            }
            if (i14 > 0) {
                this.path[i14 - 1].m209862k();
            }
            this.path[i14].m209863n(C66944t.INSTANCE.m209851a().getBuffer(), 0);
        }
        this.hasNext = false;
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC66945u<K, V, T>[] m209783f() {
        return this.path;
    }

    /* renamed from: g */
    public final int m209784g(int pathIndex) {
        if (this.path[pathIndex].m209859g()) {
            return pathIndex;
        }
        if (!this.path[pathIndex].m209860h()) {
            return -1;
        }
        C66944t<? extends K, ? extends V> c66944tM209856d = this.path[pathIndex].m209856d();
        if (pathIndex == 6) {
            this.path[pathIndex + 1].m209863n(c66944tM209856d.getBuffer(), c66944tM209856d.getBuffer().length);
        } else {
            this.path[pathIndex + 1].m209863n(c66944tM209856d.getBuffer(), c66944tM209856d.m209837m() * 2);
        }
        return m209784g(pathIndex + 1);
    }

    /* renamed from: h */
    public final void m209785h(int i14) {
        this.pathLastIndex = i14;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.hasNext;
    }

    @Override // java.util.Iterator
    public T next() {
        m209780a();
        T next = this.path[this.pathLastIndex].next();
        m209782e();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
