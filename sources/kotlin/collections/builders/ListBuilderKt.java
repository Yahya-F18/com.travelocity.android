package kotlin.collections.builders;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ListBuilder.kt */
@Metadata(m122959d1 = {"\u00004\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a#\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a?\u0010\f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0006*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00032\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0002¢\u0006\u0004\b\f\u0010\r\u001a/\u0010\u000e\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a;\u0010\u0013\u001a\u00020\u0012\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a-\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0015\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a'\u0010\u001a\u001a\u00020\u0019\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0018\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a/\u0010\u001e\u001a\u00020\u0019\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"E", "", "size", "", "d", "(I)[Ljava/lang/Object;", "T", "offset", "length", "", "thisCollection", "", "j", "([Ljava/lang/Object;IILjava/util/Collection;)Ljava/lang/String;", "i", "([Ljava/lang/Object;II)I", "", "other", "", "h", "([Ljava/lang/Object;IILjava/util/List;)Z", "newSize", "e", "([Ljava/lang/Object;I)[Ljava/lang/Object;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", PhoneLaunchActivity.TAG, "([Ljava/lang/Object;I)V", "fromIndex", "toIndex", "g", "([Ljava/lang/Object;II)V", "kotlin-stdlib"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class ListBuilderKt {
    @NotNull
    /* renamed from: d */
    public static final <E> E[] m123447d(int i14) {
        if (i14 >= 0) {
            return (E[]) new Object[i14];
        }
        throw new IllegalArgumentException("capacity must be non-negative.");
    }

    @NotNull
    /* renamed from: e */
    public static final <T> T[] m123448e(@NotNull T[] tArr, int i14) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, i14);
        Intrinsics.checkNotNullExpressionValue(tArr2, "copyOf(...)");
        return tArr2;
    }

    /* renamed from: f */
    public static final <E> void m123449f(@NotNull E[] eArr, int i14) {
        Intrinsics.checkNotNullParameter(eArr, "<this>");
        eArr[i14] = null;
    }

    /* renamed from: g */
    public static final <E> void m123450g(@NotNull E[] eArr, int i14, int i15) {
        Intrinsics.checkNotNullParameter(eArr, "<this>");
        while (i14 < i15) {
            m123449f(eArr, i14);
            i14++;
        }
    }

    /* renamed from: h */
    public static final <T> boolean m123451h(T[] tArr, int i14, int i15, List<?> list) {
        if (i15 != list.size()) {
            return false;
        }
        for (int i16 = 0; i16 < i15; i16++) {
            if (!Intrinsics.m123810e(tArr[i14 + i16], list.get(i16))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: i */
    public static final <T> int m123452i(T[] tArr, int i14, int i15) {
        int iHashCode = 1;
        for (int i16 = 0; i16 < i15; i16++) {
            T t14 = tArr[i14 + i16];
            iHashCode = (iHashCode * 31) + (t14 != null ? t14.hashCode() : 0);
        }
        return iHashCode;
    }

    /* renamed from: j */
    public static final <T> String m123453j(T[] tArr, int i14, int i15, Collection<? extends T> collection) {
        StringBuilder sb4 = new StringBuilder((i15 * 3) + 2);
        sb4.append("[");
        for (int i16 = 0; i16 < i15; i16++) {
            if (i16 > 0) {
                sb4.append(", ");
            }
            T t14 = tArr[i14 + i16];
            if (t14 == collection) {
                sb4.append("(this Collection)");
            } else {
                sb4.append(t14);
            }
        }
        sb4.append("]");
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
