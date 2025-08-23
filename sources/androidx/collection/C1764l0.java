package androidx.collection;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ObjectList.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0006J\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\nJ\u0017\u0010\u0012\u001a\u00028\u00002\b\b\u0001\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Landroidx/collection/l0;", "E", "Landroidx/collection/s0;", "", "initialCapacity", "<init>", "(I)V", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "e", "(Ljava/lang/Object;)Z", "", PhoneLaunchActivity.TAG, "()V", "capacity", "g", "h", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "i", "(I)Ljava/lang/Object;", "collection"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.collection.l0 */
/* loaded from: classes.dex */
public final class C1764l0<E> extends AbstractC1778s0<E> {
    public C1764l0() {
        this(0, 1, null);
    }

    /* renamed from: e */
    public final boolean m6144e(E element) {
        m6146g(this._size + 1);
        Object[] objArr = this.content;
        int i14 = this._size;
        objArr[i14] = element;
        this._size = i14 + 1;
        return true;
    }

    /* renamed from: f */
    public final void m6145f() {
        ArraysKt___ArraysJvmKt.m123164v(this.content, null, 0, this._size);
        this._size = 0;
    }

    /* renamed from: g */
    public final void m6146g(int capacity) {
        Object[] objArr = this.content;
        if (objArr.length < capacity) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, Math.max(capacity, (objArr.length * 3) / 2));
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.content = objArrCopyOf;
        }
    }

    /* renamed from: h */
    public final boolean m6147h(E element) {
        int iM6239b = m6239b(element);
        if (iM6239b < 0) {
            return false;
        }
        m6148i(iM6239b);
        return true;
    }

    /* renamed from: i */
    public final E m6148i(int index) {
        int i14;
        if (index < 0 || index >= (i14 = this._size)) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("Index ");
            sb4.append(index);
            sb4.append(" must be in 0..");
            sb4.append(this._size - 1);
            throw new IndexOutOfBoundsException(sb4.toString());
        }
        Object[] objArr = this.content;
        E e14 = (E) objArr[index];
        if (index != i14 - 1) {
            ArraysKt___ArraysJvmKt.m123154l(objArr, objArr, index, index + 1, i14);
        }
        int i15 = this._size - 1;
        this._size = i15;
        objArr[i15] = null;
        return e14;
    }

    public /* synthetic */ C1764l0(int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 16 : i14);
    }

    public C1764l0(int i14) {
        super(i14, null);
    }
}
