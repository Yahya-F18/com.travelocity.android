package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.InterfaceC2153c;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p500p0.C59138b;

/* compiled from: IntervalList.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\t\u0010\nJ9\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0018\u0010\u000f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0004\u0012\u00020\b0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0012\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u0019*\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001dR$\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00058\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b!\u0010\"R\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010#¨\u0006%"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/n0;", "T", "Landroidx/compose/foundation/lazy/layout/c;", "<init>", "()V", "", "size", "value", "", "b", "(ILjava/lang/Object;)V", "fromIndex", "toIndex", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/layout/c$a;", "block", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IILkotlin/jvm/functions/Function1;)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "get", "(I)Landroidx/compose/foundation/lazy/layout/c$a;", "itemIndex", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)V", "", "d", "(Landroidx/compose/foundation/lazy/layout/c$a;I)Z", "Lp0/b;", "Lp0/b;", "intervals", "<set-?>", "I", "getSize", "()I", "Landroidx/compose/foundation/lazy/layout/c$a;", "lastInterval", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.layout.n0 */
/* loaded from: classes.dex */
public final class C2176n0<T> implements InterfaceC2153c<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C59138b<InterfaceC2153c.a<T>> intervals = new C59138b<>(new InterfaceC2153c.a[16], 0);

    /* renamed from: b, reason: from kotlin metadata */
    public int size;

    /* renamed from: c, reason: from kotlin metadata */
    public InterfaceC2153c.a<? extends T> lastInterval;

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2153c
    /* renamed from: a */
    public void mo8017a(int fromIndex, int toIndex, @NotNull Function1<? super InterfaceC2153c.a<? extends T>, Unit> block) {
        m8155c(fromIndex);
        m8155c(toIndex);
        if (toIndex < fromIndex) {
            throw new IllegalArgumentException(("toIndex (" + toIndex + ") should be not smaller than fromIndex (" + fromIndex + ')').toString());
        }
        int iM8033b = C2155d.m8033b(this.intervals, fromIndex);
        int startIndex = this.intervals.m185078p()[iM8033b].getStartIndex();
        while (startIndex <= toIndex) {
            InterfaceC2153c.a<T> aVar = this.intervals.m185078p()[iM8033b];
            block.invoke(aVar);
            startIndex += aVar.getSize();
            iM8033b++;
        }
    }

    /* renamed from: b */
    public final void m8154b(int size, T value) {
        if (size < 0) {
            throw new IllegalArgumentException(("size should be >=0, but was " + size).toString());
        }
        if (size == 0) {
            return;
        }
        InterfaceC2153c.a<T> aVar = new InterfaceC2153c.a<>(getSize(), size, value);
        this.size = getSize() + size;
        this.intervals.m185067c(aVar);
    }

    /* renamed from: c */
    public final void m8155c(int index) {
        if (index < 0 || index >= getSize()) {
            throw new IndexOutOfBoundsException("Index " + index + ", size " + getSize());
        }
    }

    /* renamed from: d */
    public final boolean m8156d(InterfaceC2153c.a<? extends T> aVar, int i14) {
        return i14 < aVar.getStartIndex() + aVar.getSize() && aVar.getStartIndex() <= i14;
    }

    /* renamed from: e */
    public final InterfaceC2153c.a<T> m8157e(int itemIndex) {
        InterfaceC2153c.a<? extends T> aVar = this.lastInterval;
        if (aVar != null && m8156d(aVar, itemIndex)) {
            return aVar;
        }
        C59138b<InterfaceC2153c.a<T>> c59138b = this.intervals;
        InterfaceC2153c.a aVar2 = (InterfaceC2153c.a<? extends T>) c59138b.m185078p()[C2155d.m8033b(c59138b, itemIndex)];
        this.lastInterval = aVar2;
        return aVar2;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2153c
    @NotNull
    public InterfaceC2153c.a<T> get(int index) {
        m8155c(index);
        return m8157e(index);
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2153c
    public int getSize() {
        return this.size;
    }
}
