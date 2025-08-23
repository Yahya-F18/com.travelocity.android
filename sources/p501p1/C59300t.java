package p501p1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p461o1.C56809a;

/* compiled from: MyersDiff.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0015\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\r¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001f\u0010\u0014J'\u0010 \u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0002¢\u0006\u0004\b$\u0010%R\u0016\u0010(\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010'R\u0016\u0010*\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0011\u0010\u0012\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b+\u0010\u0016¨\u0006,"}, m122960d2 = {"Lp1/t;", "", "", "initialCapacity", "<init>", "(I)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "b", "(I)I", "oldStart", "oldEnd", "newStart", "newEnd", "", "h", "(IIII)V", "x", "y", "size", "g", "(III)V", PhoneLaunchActivity.TAG, "()I", "", "d", "()Z", "j", "()V", "start", "end", "elSize", "i", "e", "(III)I", "k", "(II)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(II)Z", "", "[I", "stack", "I", "lastIndex", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p1.t */
/* loaded from: classes.dex */
public final class C59300t {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public int[] stack;

    /* renamed from: b, reason: from kotlin metadata */
    public int lastIndex;

    public C59300t(int i14) {
        this.stack = new int[i14];
    }

    /* renamed from: a */
    public final boolean m185436a(int a14, int b14) {
        int[] iArr = this.stack;
        int i14 = iArr[a14];
        int i15 = iArr[b14];
        return i14 < i15 || (i14 == i15 && iArr[a14 + 1] <= iArr[b14 + 1]);
    }

    /* renamed from: b */
    public final int m185437b(int index) {
        return this.stack[index];
    }

    /* renamed from: c, reason: from getter */
    public final int getLastIndex() {
        return this.lastIndex;
    }

    /* renamed from: d */
    public final boolean m185439d() {
        return this.lastIndex != 0;
    }

    /* renamed from: e */
    public final int m185440e(int start, int end, int elSize) {
        int i14 = start - elSize;
        while (start < end) {
            if (m185436a(start, end)) {
                i14 += elSize;
                m185446k(i14, start);
            }
            start += elSize;
        }
        int i15 = i14 + elSize;
        m185446k(i15, end);
        return i15;
    }

    /* renamed from: f */
    public final int m185441f() {
        int[] iArr = this.stack;
        int i14 = this.lastIndex - 1;
        this.lastIndex = i14;
        return iArr[i14];
    }

    /* renamed from: g */
    public final void m185442g(int x14, int y14, int size) {
        int i14 = this.lastIndex;
        int i15 = i14 + 3;
        int[] iArr = this.stack;
        if (i15 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.stack = iArrCopyOf;
        }
        int[] iArr2 = this.stack;
        iArr2[i14] = x14 + size;
        iArr2[i14 + 1] = y14 + size;
        iArr2[i14 + 2] = size;
        this.lastIndex = i15;
    }

    /* renamed from: h */
    public final void m185443h(int oldStart, int oldEnd, int newStart, int newEnd) {
        int i14 = this.lastIndex;
        int i15 = i14 + 4;
        int[] iArr = this.stack;
        if (i15 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.stack = iArrCopyOf;
        }
        int[] iArr2 = this.stack;
        iArr2[i14] = oldStart;
        iArr2[i14 + 1] = oldEnd;
        iArr2[i14 + 2] = newStart;
        iArr2[i14 + 3] = newEnd;
        this.lastIndex = i15;
    }

    /* renamed from: i */
    public final void m185444i(int start, int end, int elSize) {
        if (start < end) {
            int iM185440e = m185440e(start, end, elSize);
            m185444i(start, iM185440e - elSize, elSize);
            m185444i(iM185440e + elSize, end, elSize);
        }
    }

    /* renamed from: j */
    public final void m185445j() {
        int i14 = this.lastIndex;
        if (!(i14 % 3 == 0)) {
            C56809a.m177183b("Array size not a multiple of 3");
        }
        if (i14 > 3) {
            m185444i(0, i14 - 3, 3);
        }
    }

    /* renamed from: k */
    public final void m185446k(int i14, int j14) {
        int[] iArr = this.stack;
        C59279k0.m185311i(iArr, i14, j14);
        C59279k0.m185311i(iArr, i14 + 1, j14 + 1);
        C59279k0.m185311i(iArr, i14 + 2, j14 + 2);
    }
}
