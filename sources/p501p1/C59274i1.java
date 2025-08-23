package p501p1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import org.jetbrains.annotations.NotNull;

/* compiled from: MyersDiff.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\n\b\u0083@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u000e\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0012\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0014\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\u0018\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u001a\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\rR\u0014\u0010\u001c\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017R\u0014\u0010\u001e\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0017\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u001f"}, m122960d2 = {"Lp1/i1;", "", "", "data", "b", "([I)[I", "Lp1/t;", "diagonals", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "([ILp1/t;)V", "", "h", "([I)I", "startX", "i", "startY", "d", "endX", "e", "endY", "", "g", "([I)Z", "reverse", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "diagonalSize", PhoneLaunchActivity.TAG, "hasAdditionOrRemoval", "j", "isAddition", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
/* renamed from: p1.i1 */
/* loaded from: classes.dex */
public final class C59274i1 {
    /* renamed from: a */
    public static final void m185277a(int[] iArr, @NotNull C59300t c59300t) {
        if (!m185282f(iArr)) {
            c59300t.m185442g(m185284h(iArr), m185285i(iArr), m185280d(iArr) - m185284h(iArr));
            return;
        }
        if (m185283g(iArr)) {
            c59300t.m185442g(m185284h(iArr), m185285i(iArr), m185279c(iArr));
        } else if (m185286j(iArr)) {
            c59300t.m185442g(m185284h(iArr), m185285i(iArr) + 1, m185279c(iArr));
        } else {
            c59300t.m185442g(m185284h(iArr) + 1, m185285i(iArr), m185279c(iArr));
        }
    }

    /* renamed from: c */
    public static final int m185279c(int[] iArr) {
        return Math.min(m185280d(iArr) - m185284h(iArr), m185281e(iArr) - m185285i(iArr));
    }

    /* renamed from: d */
    public static final int m185280d(int[] iArr) {
        return iArr[2];
    }

    /* renamed from: e */
    public static final int m185281e(int[] iArr) {
        return iArr[3];
    }

    /* renamed from: f */
    public static final boolean m185282f(int[] iArr) {
        return m185281e(iArr) - m185285i(iArr) != m185280d(iArr) - m185284h(iArr);
    }

    /* renamed from: g */
    public static final boolean m185283g(int[] iArr) {
        return iArr[4] != 0;
    }

    /* renamed from: h */
    public static final int m185284h(int[] iArr) {
        return iArr[0];
    }

    /* renamed from: i */
    public static final int m185285i(int[] iArr) {
        return iArr[1];
    }

    /* renamed from: j */
    public static final boolean m185286j(int[] iArr) {
        return m185281e(iArr) - m185285i(iArr) > m185280d(iArr) - m185284h(iArr);
    }

    @NotNull
    /* renamed from: b */
    public static int[] m185278b(@NotNull int[] iArr) {
        return iArr;
    }
}
