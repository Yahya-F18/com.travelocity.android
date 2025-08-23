package p591s0;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;
import org.jetbrains.annotations.NotNull;

/* compiled from: PersistentHashMapBuilderContentIterators.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00020\u00042\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005B;\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u001e\u0010\n\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u000fJ\u001d\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00028\u0001¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00172\u000e\u0010\u001a\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00192\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u000fR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010#\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010(¨\u0006*"}, m122960d2 = {"Ls0/g;", "K", "V", "T", "", "Ls0/e;", "Ls0/f;", "builder", "", "Ls0/u;", "path", "<init>", "(Ls0/f;[Ls0/u;)V", "", "j", "()V", "next", "()Ljava/lang/Object;", "remove", Element.JSON_PROPERTY_KEY, "newValue", "o", "(Ljava/lang/Object;Ljava/lang/Object;)V", "", "keyHash", "Ls0/t;", "node", "pathIndex", "n", "(ILs0/t;Ljava/lang/Object;I)V", "k", "g", "Ls0/f;", "h", "Ljava/lang/Object;", "lastIteratedKey", "", "i", "Z", "nextWasInvoked", "I", "expectedModCount", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: s0.g */
/* loaded from: classes.dex */
public class C66931g<K, V, T> extends AbstractC66929e<K, V, T> implements Iterator<T>, KMutableIterator {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C66930f<K, V> builder;

    /* renamed from: h, reason: from kotlin metadata */
    public K lastIteratedKey;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean nextWasInvoked;

    /* renamed from: j, reason: from kotlin metadata */
    public int expectedModCount;

    public C66931g(@NotNull C66930f<K, V> c66930f, @NotNull AbstractC66945u<K, V, T>[] abstractC66945uArr) {
        super(c66930f.m209788d(), abstractC66945uArr);
        this.builder = c66930f;
        this.expectedModCount = c66930f.getModCount();
    }

    /* renamed from: j */
    private final void m209794j() {
        if (this.builder.getModCount() != this.expectedModCount) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: k */
    public final void m209795k() {
        if (!this.nextWasInvoked) {
            throw new IllegalStateException();
        }
    }

    /* renamed from: n */
    public final void m209796n(int keyHash, C66944t<?, ?> node, K key, int pathIndex) {
        int i14 = pathIndex * 5;
        if (i14 > 30) {
            m209783f()[pathIndex].m209864o(node.getBuffer(), node.getBuffer().length, 0);
            while (!Intrinsics.m123810e(m209783f()[pathIndex].m209855a(), key)) {
                m209783f()[pathIndex].m209861j();
            }
            m209785h(pathIndex);
            return;
        }
        int iM209872f = 1 << C66948x.m209872f(keyHash, i14);
        if (node.m209841q(iM209872f)) {
            m209783f()[pathIndex].m209864o(node.getBuffer(), node.m209837m() * 2, node.m209838n(iM209872f));
            m209785h(pathIndex);
        } else {
            int iM209817O = node.m209817O(iM209872f);
            C66944t<?, ?> c66944tM209816N = node.m209816N(iM209817O);
            m209783f()[pathIndex].m209864o(node.getBuffer(), node.m209837m() * 2, iM209817O);
            m209796n(keyHash, c66944tM209816N, key, pathIndex + 1);
        }
    }

    @Override // p591s0.AbstractC66929e, java.util.Iterator
    public T next() {
        m209794j();
        this.lastIteratedKey = m209781d();
        this.nextWasInvoked = true;
        return (T) super.next();
    }

    /* renamed from: o */
    public final void m209797o(K key, V newValue) {
        if (this.builder.containsKey(key)) {
            if (getHasNext()) {
                K kM209781d = m209781d();
                this.builder.put(key, newValue);
                m209796n(kM209781d != null ? kM209781d.hashCode() : 0, this.builder.m209788d(), kM209781d, 0);
            } else {
                this.builder.put(key, newValue);
            }
            this.expectedModCount = this.builder.getModCount();
        }
    }

    @Override // p591s0.AbstractC66929e, java.util.Iterator
    public void remove() {
        m209795k();
        if (getHasNext()) {
            K kM209781d = m209781d();
            TypeIntrinsics.m123875d(this.builder).remove(this.lastIteratedKey);
            m209796n(kM209781d != null ? kM209781d.hashCode() : 0, this.builder.m209788d(), kM209781d, 0);
        } else {
            TypeIntrinsics.m123875d(this.builder).remove(this.lastIteratedKey);
        }
        this.lastIteratedKey = null;
        this.nextWasInvoked = false;
        this.expectedModCount = this.builder.getModCount();
    }
}
