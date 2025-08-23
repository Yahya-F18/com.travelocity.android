package p559r0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableListIterator;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: PersistentVectorMutableIterator.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010+\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\fJ\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\fJ\u000f\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\fJ\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001e\u0010 \u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001b¨\u0006#"}, m122960d2 = {"Lr0/h;", "T", "", "Lr0/a;", "Lr0/f;", "builder", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<init>", "(Lr0/f;I)V", "", "n", "()V", "previous", "()Ljava/lang/Object;", "next", ModuleResponse.JSON_PROPERTY_ELEMENT, "add", "(Ljava/lang/Object;)V", "remove", "set", "o", "j", "k", PhoneLaunchActivity.TAG, "Lr0/f;", "g", "I", "expectedModCount", "Lr0/k;", "h", "Lr0/k;", "trieIterator", "i", "lastIteratedIndex", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: r0.h */
/* loaded from: classes.dex */
public final class C63500h<T> extends AbstractC63493a<T> implements ListIterator<T>, KMutableListIterator {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C63498f<T> builder;

    /* renamed from: g, reason: from kotlin metadata */
    public int expectedModCount;

    /* renamed from: h, reason: from kotlin metadata */
    public C63503k<? extends T> trieIterator;

    /* renamed from: i, reason: from kotlin metadata */
    public int lastIteratedIndex;

    public C63500h(@NotNull C63498f<T> c63498f, int i14) {
        super(i14, c63498f.size());
        this.builder = c63498f;
        this.expectedModCount = c63498f.m197715p();
        this.lastIteratedIndex = -1;
        m197725o();
    }

    /* renamed from: n */
    private final void m197722n() {
        m197671h(this.builder.size());
        this.expectedModCount = this.builder.m197715p();
        this.lastIteratedIndex = -1;
        m197725o();
    }

    @Override // p559r0.AbstractC63493a, java.util.ListIterator
    public void add(T element) {
        m197723j();
        this.builder.add(getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String(), element);
        m197670g(getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String() + 1);
        m197722n();
    }

    /* renamed from: j */
    public final void m197723j() {
        if (this.expectedModCount != this.builder.m197715p()) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: k */
    public final void m197724k() {
        if (this.lastIteratedIndex == -1) {
            throw new IllegalStateException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public T next() {
        m197723j();
        m197666a();
        this.lastIteratedIndex = getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String();
        C63503k<? extends T> c63503k = this.trieIterator;
        if (c63503k == null) {
            Object[] objArrM197718t = this.builder.getTail();
            int i14 = getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String();
            m197670g(i14 + 1);
            return (T) objArrM197718t[i14];
        }
        if (c63503k.hasNext()) {
            m197670g(getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String() + 1);
            return c63503k.next();
        }
        Object[] objArrM197718t2 = this.builder.getTail();
        int i15 = getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String();
        m197670g(i15 + 1);
        return (T) objArrM197718t2[i15 - c63503k.getSize()];
    }

    /* renamed from: o */
    public final void m197725o() {
        Object[] objArrM197716q = this.builder.getRoot();
        if (objArrM197716q == null) {
            this.trieIterator = null;
            return;
        }
        int iM197736d = C63504l.m197736d(this.builder.size());
        int iM123974l = C41123b.m123974l(getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String(), iM197736d);
        int iM197717s = (this.builder.getRootShift() / 5) + 1;
        C63503k<? extends T> c63503k = this.trieIterator;
        if (c63503k == null) {
            this.trieIterator = new C63503k<>(objArrM197716q, iM123974l, iM197736d, iM197717s);
        } else {
            Intrinsics.m123812g(c63503k);
            c63503k.m197732o(objArrM197716q, iM123974l, iM197736d, iM197717s);
        }
    }

    @Override // java.util.ListIterator
    public T previous() {
        m197723j();
        m197667d();
        this.lastIteratedIndex = getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String() - 1;
        C63503k<? extends T> c63503k = this.trieIterator;
        if (c63503k == null) {
            Object[] objArrM197718t = this.builder.getTail();
            m197670g(getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String() - 1);
            return (T) objArrM197718t[getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String()];
        }
        if (getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String() <= c63503k.getSize()) {
            m197670g(getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String() - 1);
            return c63503k.previous();
        }
        Object[] objArrM197718t2 = this.builder.getTail();
        m197670g(getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String() - 1);
        return (T) objArrM197718t2[getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String() - c63503k.getSize()];
    }

    @Override // p559r0.AbstractC63493a, java.util.ListIterator, java.util.Iterator
    public void remove() {
        m197723j();
        m197724k();
        this.builder.remove(this.lastIteratedIndex);
        if (this.lastIteratedIndex < getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String()) {
            m197670g(this.lastIteratedIndex);
        }
        m197722n();
    }

    @Override // p559r0.AbstractC63493a, java.util.ListIterator
    public void set(T element) {
        m197723j();
        m197724k();
        this.builder.set(this.lastIteratedIndex, element);
        this.expectedModCount = this.builder.m197715p();
        m197725o();
    }
}
