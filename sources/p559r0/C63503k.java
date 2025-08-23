package p559r0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TrieIterator.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B/\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\r\u001a\u00020\f2\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u000fR\u0016\u0010\t\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, m122960d2 = {"Lr0/k;", "E", "Lr0/a;", "", "", "root", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "size", OTUXParamsKeys.OT_UX_HEIGHT, "<init>", "([Ljava/lang/Object;III)V", "", "o", "next", "()Ljava/lang/Object;", "previous", "startLevel", "k", "(II)V", "indexPredicate", "n", "(I)V", "j", PhoneLaunchActivity.TAG, "I", "g", "[Ljava/lang/Object;", "path", "", "h", "Z", "isInRightEdge", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: r0.k */
/* loaded from: classes.dex */
public final class C63503k<E> extends AbstractC63493a<E> {

    /* renamed from: f, reason: from kotlin metadata */
    public int height;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public Object[] path;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean isInRightEdge;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public C63503k(@NotNull Object[] objArr, int i14, int i15, int i16) {
        super(i14, i15);
        this.height = i16;
        Object[] objArr2 = new Object[i16];
        this.path = objArr2;
        ?? r54 = i14 == i15 ? 1 : 0;
        this.isInRightEdge = r54;
        objArr2[0] = objArr;
        m197730k(i14 - r54, 1);
    }

    /* renamed from: j */
    public final E m197729j() {
        int i14 = getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String() & 31;
        Object obj = this.path[this.height - 1];
        Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
        return (E) ((Object[]) obj)[i14];
    }

    /* renamed from: k */
    public final void m197730k(int index, int startLevel) {
        int i14 = (this.height - startLevel) * 5;
        while (startLevel < this.height) {
            Object[] objArr = this.path;
            Object obj = objArr[startLevel - 1];
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr[startLevel] = ((Object[]) obj)[C63504l.m197733a(index, i14)];
            i14 -= 5;
            startLevel++;
        }
    }

    /* renamed from: n */
    public final void m197731n(int indexPredicate) {
        int i14 = 0;
        while (C63504l.m197733a(getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String(), i14) == indexPredicate) {
            i14 += 5;
        }
        if (i14 > 0) {
            m197730k(getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String(), ((this.height - 1) - (i14 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        E eM197729j = m197729j();
        m197670g(getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String() + 1);
        if (getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String() == getSize()) {
            this.isInRightEdge = true;
            return eM197729j;
        }
        m197731n(0);
        return eM197729j;
    }

    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* renamed from: o */
    public final void m197732o(@NotNull Object[] root, int index, int size, int height) {
        m197670g(index);
        m197671h(size);
        this.height = height;
        if (this.path.length < height) {
            this.path = new Object[height];
        }
        this.path[0] = root;
        ?? r04 = index == size ? 1 : 0;
        this.isInRightEdge = r04;
        m197730k(index - r04, 1);
    }

    @Override // java.util.ListIterator
    public E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        m197670g(getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String() - 1);
        if (this.isInRightEdge) {
            this.isInRightEdge = false;
            return m197729j();
        }
        m197731n(31);
        return m197729j();
    }
}
