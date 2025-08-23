package p760y0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: SnapshotDoubleIndexHeap.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u0015\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\rR$\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u0016R\u0016\u0010\u001e\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001dR\u0016\u0010\u000e\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001dR\u0016\u0010 \u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0019¨\u0006!"}, m122960d2 = {"Ly0/m;", "", "<init>", "()V", "", "default", "e", "(I)I", "value", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "handle", "", PhoneLaunchActivity.TAG, "(I)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "h", "g", "b", "i", "(II)V", "atLeast", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()I", "d", "<set-?>", "I", "getSize", "size", "", "[I", "values", "handles", "firstFreeHandle", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: y0.m */
/* loaded from: classes.dex */
public final class C84458m {

    /* renamed from: a, reason: from kotlin metadata */
    public int size;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public int[] values = new int[16];

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public int[] index = new int[16];

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public int[] handles;

    /* renamed from: e, reason: from kotlin metadata */
    public int firstFreeHandle;

    public C84458m() {
        int[] iArr = new int[16];
        int i14 = 0;
        while (i14 < 16) {
            int i15 = i14 + 1;
            iArr[i14] = i15;
            i14 = i15;
        }
        this.handles = iArr;
    }

    /* renamed from: a */
    public final int m265791a(int value) {
        m265793c(this.size + 1);
        int i14 = this.size;
        this.size = i14 + 1;
        int iM265792b = m265792b();
        this.values[i14] = value;
        this.index[i14] = iM265792b;
        this.handles[iM265792b] = i14;
        m265798h(i14);
        return iM265792b;
    }

    /* renamed from: b */
    public final int m265792b() {
        int length = this.handles.length;
        if (this.firstFreeHandle >= length) {
            int i14 = length * 2;
            int[] iArr = new int[i14];
            int i15 = 0;
            while (i15 < i14) {
                int i16 = i15 + 1;
                iArr[i15] = i16;
                i15 = i16;
            }
            ArraysKt___ArraysJvmKt.m123157o(this.handles, iArr, 0, 0, 0, 14, null);
            this.handles = iArr;
        }
        int i17 = this.firstFreeHandle;
        this.firstFreeHandle = this.handles[i17];
        return i17;
    }

    /* renamed from: c */
    public final void m265793c(int atLeast) {
        int[] iArr = this.values;
        int length = iArr.length;
        if (atLeast <= length) {
            return;
        }
        int i14 = length * 2;
        int[] iArr2 = new int[i14];
        int[] iArr3 = new int[i14];
        ArraysKt___ArraysJvmKt.m123157o(iArr, iArr2, 0, 0, 0, 14, null);
        ArraysKt___ArraysJvmKt.m123157o(this.index, iArr3, 0, 0, 0, 14, null);
        this.values = iArr2;
        this.index = iArr3;
    }

    /* renamed from: d */
    public final void m265794d(int handle) {
        this.handles[handle] = this.firstFreeHandle;
        this.firstFreeHandle = handle;
    }

    /* renamed from: e */
    public final int m265795e(int i14) {
        return this.size > 0 ? this.values[0] : i14;
    }

    /* renamed from: f */
    public final void m265796f(int handle) {
        int i14 = this.handles[handle];
        m265799i(i14, this.size - 1);
        this.size--;
        m265798h(i14);
        m265797g(i14);
        m265794d(handle);
    }

    /* renamed from: g */
    public final void m265797g(int index) {
        int i14;
        int[] iArr = this.values;
        int i15 = this.size >> 1;
        while (index < i15) {
            int i16 = (index + 1) << 1;
            int i17 = i16 - 1;
            if (i16 >= this.size || (i14 = iArr[i16]) >= iArr[i17]) {
                if (iArr[i17] >= iArr[index]) {
                    return;
                }
                m265799i(i17, index);
                index = i17;
            } else {
                if (i14 >= iArr[index]) {
                    return;
                }
                m265799i(i16, index);
                index = i16;
            }
        }
    }

    /* renamed from: h */
    public final void m265798h(int index) {
        int[] iArr = this.values;
        int i14 = iArr[index];
        while (index > 0) {
            int i15 = ((index + 1) >> 1) - 1;
            if (iArr[i15] <= i14) {
                return;
            }
            m265799i(i15, index);
            index = i15;
        }
    }

    /* renamed from: i */
    public final void m265799i(int a14, int b14) {
        int[] iArr = this.values;
        int[] iArr2 = this.index;
        int[] iArr3 = this.handles;
        int i14 = iArr[a14];
        iArr[a14] = iArr[b14];
        iArr[b14] = i14;
        int i15 = iArr2[a14];
        iArr2[a14] = iArr2[b14];
        iArr2[b14] = i15;
        iArr3[iArr2[a14]] = a14;
        iArr3[iArr2[b14]] = b14;
    }
}
