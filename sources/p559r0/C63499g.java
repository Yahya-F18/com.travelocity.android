package p559r0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: PersistentVectorIterator.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B=\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\bX\u0088\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lr0/g;", "T", "Lr0/a;", "", "", "root", "tail", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "size", "trieHeight", "<init>", "([Ljava/lang/Object;[Ljava/lang/Object;III)V", "next", "()Ljava/lang/Object;", "previous", PhoneLaunchActivity.TAG, "[Ljava/lang/Object;", "Lr0/k;", "g", "Lr0/k;", "trieIterator", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: r0.g */
/* loaded from: classes.dex */
public final class C63499g<T> extends AbstractC63493a<T> {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final T[] tail;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C63503k<T> trieIterator;

    public C63499g(@NotNull Object[] objArr, @NotNull T[] tArr, int i14, int i15, int i16) {
        super(i14, i15);
        this.tail = tArr;
        int iM197736d = C63504l.m197736d(i15);
        this.trieIterator = new C63503k<>(objArr, C41123b.m123974l(i14, iM197736d), iM197736d, i16);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public T next() {
        m197666a();
        if (this.trieIterator.hasNext()) {
            m197670g(getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String() + 1);
            return this.trieIterator.next();
        }
        T[] tArr = this.tail;
        int i14 = getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String();
        m197670g(i14 + 1);
        return tArr[i14 - this.trieIterator.getSize()];
    }

    @Override // java.util.ListIterator
    public T previous() {
        m197667d();
        if (getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String() <= this.trieIterator.getSize()) {
            m197670g(getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String() - 1);
            return this.trieIterator.previous();
        }
        T[] tArr = this.tail;
        m197670g(getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String() - 1);
        return tArr[getCom.expediagroup.ui.platform.mojo.protocol.model.LocalStatePropertyMutation.JSON_PROPERTY_INDEX java.lang.String() - this.trieIterator.getSize()];
    }
}
