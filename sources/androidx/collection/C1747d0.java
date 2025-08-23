package androidx.collection;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: IntList.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00072\b\b\u0001\u0010\n\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0086\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0005J\u0015\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\tJ\u0017\u0010\u0017\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\"\u0010\u0019\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Landroidx/collection/d0;", "Landroidx/collection/m;", "", "initialCapacity", "<init>", "(I)V", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "i", "(I)Z", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "h", "(II)V", "", "elements", "j", "(I[I)Z", "l", "([I)V", "capacity", "k", "m", "n", "(I)I", "o", "(II)I", "p", "()V", "collection"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.collection.d0 */
/* loaded from: classes.dex */
public final class C1747d0 extends AbstractC1765m {
    public /* synthetic */ C1747d0(int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 16 : i14);
    }

    /* renamed from: h */
    public final void m6023h(int index, int element) {
        int i14;
        if (index < 0 || index > (i14 = this._size)) {
            throw new IndexOutOfBoundsException("Index " + index + " must be in 0.." + this._size);
        }
        m6026k(i14 + 1);
        int[] iArr = this.content;
        int i15 = this._size;
        if (index != i15) {
            ArraysKt___ArraysJvmKt.m123152j(iArr, iArr, index + 1, index, i15);
        }
        iArr[index] = element;
        this._size++;
    }

    /* renamed from: i */
    public final boolean m6024i(int element) {
        m6026k(this._size + 1);
        int[] iArr = this.content;
        int i14 = this._size;
        iArr[i14] = element;
        this._size = i14 + 1;
        return true;
    }

    /* renamed from: j */
    public final boolean m6025j(int index, @NotNull int[] elements) {
        int i14;
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (index < 0 || index > (i14 = this._size)) {
            throw new IndexOutOfBoundsException("Index " + index + " must be in 0.." + this._size);
        }
        if (elements.length == 0) {
            return false;
        }
        m6026k(i14 + elements.length);
        int[] iArr = this.content;
        int i15 = this._size;
        if (index != i15) {
            ArraysKt___ArraysJvmKt.m123152j(iArr, iArr, elements.length + index, index, i15);
        }
        ArraysKt___ArraysJvmKt.m123157o(elements, iArr, index, 0, 0, 12, null);
        this._size += elements.length;
        return true;
    }

    /* renamed from: k */
    public final void m6026k(int capacity) {
        int[] iArr = this.content;
        if (iArr.length < capacity) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, Math.max(capacity, (iArr.length * 3) / 2));
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.content = iArrCopyOf;
        }
    }

    /* renamed from: l */
    public final void m6027l(@NotNull int[] elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        m6025j(this._size, elements);
    }

    /* renamed from: m */
    public final boolean m6028m(int element) {
        int iM6152c = m6152c(element);
        if (iM6152c < 0) {
            return false;
        }
        m6029n(iM6152c);
        return true;
    }

    /* renamed from: n */
    public final int m6029n(int index) {
        int i14;
        if (index < 0 || index >= (i14 = this._size)) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("Index ");
            sb4.append(index);
            sb4.append(" must be in 0..");
            sb4.append(this._size - 1);
            throw new IndexOutOfBoundsException(sb4.toString());
        }
        int[] iArr = this.content;
        int i15 = iArr[index];
        if (index != i14 - 1) {
            ArraysKt___ArraysJvmKt.m123152j(iArr, iArr, index, index + 1, i14);
        }
        this._size--;
        return i15;
    }

    /* renamed from: o */
    public final int m6030o(int index, int element) {
        if (index >= 0 && index < this._size) {
            int[] iArr = this.content;
            int i14 = iArr[index];
            iArr[index] = element;
            return i14;
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("set index ");
        sb4.append(index);
        sb4.append(" must be between 0 .. ");
        sb4.append(this._size - 1);
        throw new IndexOutOfBoundsException(sb4.toString());
    }

    /* renamed from: p */
    public final void m6031p() {
        int i14 = this._size;
        if (i14 == 0) {
            return;
        }
        ArraysKt___ArraysJvmKt.m123141E(this.content, 0, i14);
    }

    public C1747d0(int i14) {
        super(i14, null);
    }
}
