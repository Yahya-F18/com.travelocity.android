package p436n1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p421m1.C45882w;

/* compiled from: PointerIdArray.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0016\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\fJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\fJ\u0018\u0010\u0016\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006ø\u0001\u0001¢\u0006\u0004\b\u0016\u0010\fJ \u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\rH\u0086\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u0003J\u0015\u0010\u001b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u001b\u0010\fR$\u0010 \u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010#\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\"\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006$"}, m122960d2 = {"Ln1/b;", "", "<init>", "()V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lm1/w;", "e", "(I)J", "pointerId", "", "i", "(J)Z", "", "pointerIdValue", "h", "j", "(I)Z", "g", "()Z", "value", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "", "k", "(IJ)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "<set-?>", "I", PhoneLaunchActivity.TAG, "()I", "size", "", "[J", "internalArray", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: n1.b */
/* loaded from: classes.dex */
public final class C53533b {

    /* renamed from: a, reason: from kotlin metadata */
    public int size;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public long[] internalArray = new long[2];

    /* renamed from: a */
    public final boolean m167739a(long value) {
        if (m167742d(value)) {
            return false;
        }
        m167749k(this.size, value);
        return true;
    }

    /* renamed from: b */
    public final boolean m167740b(long pointerId) {
        return m167739a(pointerId);
    }

    /* renamed from: c */
    public final void m167741c() {
        this.size = 0;
    }

    /* renamed from: d */
    public final boolean m167742d(long pointerIdValue) {
        int i14 = this.size;
        for (int i15 = 0; i15 < i14; i15++) {
            if (this.internalArray[i15] == pointerIdValue) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public final long m167743e(int index) {
        return C45882w.m144563b(this.internalArray[index]);
    }

    /* renamed from: f, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    /* renamed from: g */
    public final boolean m167745g() {
        return this.size == 0;
    }

    /* renamed from: h */
    public final boolean m167746h(long pointerIdValue) {
        int i14 = this.size;
        for (int i15 = 0; i15 < i14; i15++) {
            if (pointerIdValue == m167743e(i15)) {
                m167748j(i15);
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public final boolean m167747i(long pointerId) {
        return m167746h(pointerId);
    }

    /* renamed from: j */
    public final boolean m167748j(int index) {
        int i14 = this.size;
        if (index >= i14) {
            return false;
        }
        int i15 = i14 - 1;
        while (index < i15) {
            long[] jArr = this.internalArray;
            int i16 = index + 1;
            jArr[index] = jArr[i16];
            index = i16;
        }
        this.size--;
        return true;
    }

    /* renamed from: k */
    public final void m167749k(int index, long value) {
        long[] jArr = this.internalArray;
        if (index >= jArr.length) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(index + 1, jArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            this.internalArray = jArrCopyOf;
        }
        this.internalArray[index] = value;
        if (index >= this.size) {
            this.size = index + 1;
        }
    }
}
