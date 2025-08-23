package p626u;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ContainerHelpers.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u0016\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a#\u0010\n\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u0007\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\u0010\u001a'\u0010\b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\b\u0010\u0013\"\u0014\u0010\u0015\u001a\u00020\f8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014\"\u0014\u0010\u0017\u001a\u00020\u00118\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0016\"\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00188\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"", "need", "e", "(I)I", PhoneLaunchActivity.TAG, "d", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Object;Ljava/lang/Object;)Z", "", "array", "size", "value", "([III)I", "", "", "([JIJ)I", "[I", "EMPTY_INTS", "[J", "EMPTY_LONGS", "", "[Ljava/lang/Object;", "EMPTY_OBJECTS", "collection"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: u.a */
/* loaded from: classes.dex */
public final class C74594a {

    /* renamed from: a */
    @JvmField
    @NotNull
    public static final int[] f301646a = new int[0];

    /* renamed from: b */
    @JvmField
    @NotNull
    public static final long[] f301647b = new long[0];

    /* renamed from: c */
    @JvmField
    @NotNull
    public static final Object[] f301648c = new Object[0];

    /* renamed from: a */
    public static final int m234674a(@NotNull int[] array, int i14, int i15) {
        Intrinsics.checkNotNullParameter(array, "array");
        int i16 = i14 - 1;
        int i17 = 0;
        while (i17 <= i16) {
            int i18 = (i17 + i16) >>> 1;
            int i19 = array[i18];
            if (i19 < i15) {
                i17 = i18 + 1;
            } else {
                if (i19 <= i15) {
                    return i18;
                }
                i16 = i18 - 1;
            }
        }
        return ~i17;
    }

    /* renamed from: b */
    public static final int m234675b(@NotNull long[] array, int i14, long j14) {
        Intrinsics.checkNotNullParameter(array, "array");
        int i15 = i14 - 1;
        int i16 = 0;
        while (i16 <= i15) {
            int i17 = (i16 + i15) >>> 1;
            long j15 = array[i17];
            if (j15 < j14) {
                i16 = i17 + 1;
            } else {
                if (j15 <= j14) {
                    return i17;
                }
                i15 = i17 - 1;
            }
        }
        return ~i16;
    }

    /* renamed from: c */
    public static final boolean m234676c(Object obj, Object obj2) {
        return Intrinsics.m123810e(obj, obj2);
    }

    /* renamed from: d */
    public static final int m234677d(int i14) {
        for (int i15 = 4; i15 < 32; i15++) {
            int i16 = (1 << i15) - 12;
            if (i14 <= i16) {
                return i16;
            }
        }
        return i14;
    }

    /* renamed from: e */
    public static final int m234678e(int i14) {
        return m234677d(i14 * 4) / 4;
    }

    /* renamed from: f */
    public static final int m234679f(int i14) {
        return m234677d(i14 * 8) / 8;
    }
}
