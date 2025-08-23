package kotlin.collections;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import io.ably.lib.transport.Defaults;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: _ArraysJvm.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u0016\n\u0002\b\u0004\n\u0002\u0010\u0019\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a%\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002*\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\u000e\u001a\u00020\u0006*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000f\u001aS\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a9\u0010\u0017\u001a\u00020\u0016*\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00162\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a9\u0010\u0019\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a9\u0010\u001c\u001a\u00020\u001b*\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u001b2\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a9\u0010\u001e\u001a\u00020\t*\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a9\u0010!\u001a\u00020 *\u00020 2\u0006\u0010\u0010\u001a\u00020 2\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0006H\u0007¢\u0006\u0004\b!\u0010\"\u001a5\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0001¢\u0006\u0004\b#\u0010$\u001a#\u0010%\u001a\u00020\u0016*\u00020\u00162\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0001¢\u0006\u0004\b%\u0010&\u001a9\u0010(\u001a\u00020'\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u000b\u001a\u00028\u00002\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b(\u0010)\u001a-\u0010*\u001a\u00020'*\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b*\u0010+\u001a-\u0010-\u001a\u00020'*\u00020\u001b2\u0006\u0010\u000b\u001a\u00020,2\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b-\u0010.\u001a-\u0010/\u001a\u00020'*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b/\u00100\u001a.\u00101\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u000b\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b1\u00102\u001a\u001c\u00103\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b3\u00104\u001a6\u00106\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u000e\u00105\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001H\u0086\u0002¢\u0006\u0004\b6\u00107\u001a\u001c\u00108\u001a\u00020\u0005*\u00020\u00052\u0006\u00105\u001a\u00020\u0005H\u0086\u0002¢\u0006\u0004\b8\u00109\u001a\u001f\u0010:\u001a\u00020'\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b:\u0010;\u001a%\u0010<\u001a\u00020'*\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b<\u0010=\u001a;\u0010A\u001a\u00020'\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u001a\u0010@\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000>j\n\u0012\u0006\b\u0000\u0012\u00028\u0000`?¢\u0006\u0004\bA\u0010B\u001aO\u0010C\u001a\u00020'\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u001a\u0010@\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000>j\n\u0012\u0006\b\u0000\u0012\u00028\u0000`?2\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\bC\u0010D¨\u0006E"}, m122960d2 = {"T", "", "", "d", "([Ljava/lang/Object;)Ljava/util/List;", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "([I)Ljava/util/List;", "", "", ModuleResponse.JSON_PROPERTY_ELEMENT, "fromIndex", "toIndex", "e", "([FFII)I", "destination", "destinationOffset", "startIndex", "endIndex", "l", "([Ljava/lang/Object;[Ljava/lang/Object;III)[Ljava/lang/Object;", "", "g", "([B[BIII)[B", "j", "([I[IIII)[I", "", "k", "([J[JIII)[J", "i", "([F[FIII)[F", "", "h", "([C[CIII)[C", "r", "([Ljava/lang/Object;II)[Ljava/lang/Object;", "q", "([BII)[B", "", Defaults.ABLY_VERSION_PARAM, "([Ljava/lang/Object;Ljava/lang/Object;II)V", "t", "([IIII)V", "", "u", "([JJII)V", "s", "([FFII)V", "C", "([Ljava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;", "A", "([II)[I", "elements", "D", "([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;", "B", "([I[I)[I", "F", "([Ljava/lang/Object;)V", "E", "([III)V", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "G", "([Ljava/lang/Object;Ljava/util/Comparator;)V", "H", "([Ljava/lang/Object;Ljava/util/Comparator;II)V", "kotlin-stdlib"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/collections/ArraysKt")
@SourceDebugExtension
/* loaded from: classes11.dex */
public class ArraysKt___ArraysJvmKt extends C41060c {
    @NotNull
    /* renamed from: A */
    public static int[] m123137A(@NotNull int[] iArr, int i14) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
        iArrCopyOf[length] = i14;
        Intrinsics.m123812g(iArrCopyOf);
        return iArrCopyOf;
    }

    @NotNull
    /* renamed from: B */
    public static int[] m123138B(@NotNull int[] iArr, @NotNull int[] elements) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        int length = iArr.length;
        int length2 = elements.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, length + length2);
        System.arraycopy(elements, 0, iArrCopyOf, length, length2);
        Intrinsics.m123812g(iArrCopyOf);
        return iArrCopyOf;
    }

    @NotNull
    /* renamed from: C */
    public static <T> T[] m123139C(@NotNull T[] tArr, T t14) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        int length = tArr.length;
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, length + 1);
        tArr2[length] = t14;
        Intrinsics.m123812g(tArr2);
        return tArr2;
    }

    @NotNull
    /* renamed from: D */
    public static <T> T[] m123140D(@NotNull T[] tArr, @NotNull T[] elements) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        int length = tArr.length;
        int length2 = elements.length;
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, length + length2);
        System.arraycopy(elements, 0, tArr2, length, length2);
        Intrinsics.m123812g(tArr2);
        return tArr2;
    }

    /* renamed from: E */
    public static void m123141E(@NotNull int[] iArr, int i14, int i15) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        Arrays.sort(iArr, i14, i15);
    }

    /* renamed from: F */
    public static <T> void m123142F(@NotNull T[] tArr) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        if (tArr.length > 1) {
            Arrays.sort(tArr);
        }
    }

    /* renamed from: G */
    public static final <T> void m123143G(@NotNull T[] tArr, @NotNull Comparator<? super T> comparator) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (tArr.length > 1) {
            Arrays.sort(tArr, comparator);
        }
    }

    /* renamed from: H */
    public static <T> void m123144H(@NotNull T[] tArr, @NotNull Comparator<? super T> comparator, int i14, int i15) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        Arrays.sort(tArr, i14, i15, comparator);
    }

    @NotNull
    /* renamed from: c */
    public static List<Integer> m123145c(@NotNull int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        return new ArraysKt___ArraysJvmKt$asList$3(iArr);
    }

    @NotNull
    /* renamed from: d */
    public static <T> List<T> m123146d(@NotNull T[] tArr) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        List<T> listM123513a = C41061d.m123513a(tArr);
        Intrinsics.checkNotNullExpressionValue(listM123513a, "asList(...)");
        return listM123513a;
    }

    /* renamed from: e */
    public static final int m123147e(@NotNull float[] fArr, float f14, int i14, int i15) {
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        return Arrays.binarySearch(fArr, i14, i15, f14);
    }

    /* renamed from: f */
    public static /* synthetic */ int m123148f(float[] fArr, float f14, int i14, int i15, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            i14 = 0;
        }
        if ((i16 & 4) != 0) {
            i15 = fArr.length;
        }
        return m123147e(fArr, f14, i14, i15);
    }

    @SinceKotlin
    @NotNull
    /* renamed from: g */
    public static byte[] m123149g(@NotNull byte[] bArr, @NotNull byte[] destination, int i14, int i15, int i16) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        System.arraycopy(bArr, i15, destination, i14, i16 - i15);
        return destination;
    }

    @SinceKotlin
    @NotNull
    /* renamed from: h */
    public static char[] m123150h(@NotNull char[] cArr, @NotNull char[] destination, int i14, int i15, int i16) {
        Intrinsics.checkNotNullParameter(cArr, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        System.arraycopy(cArr, i15, destination, i14, i16 - i15);
        return destination;
    }

    @SinceKotlin
    @NotNull
    /* renamed from: i */
    public static float[] m123151i(@NotNull float[] fArr, @NotNull float[] destination, int i14, int i15, int i16) {
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        System.arraycopy(fArr, i15, destination, i14, i16 - i15);
        return destination;
    }

    @SinceKotlin
    @NotNull
    /* renamed from: j */
    public static int[] m123152j(@NotNull int[] iArr, @NotNull int[] destination, int i14, int i15, int i16) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        System.arraycopy(iArr, i15, destination, i14, i16 - i15);
        return destination;
    }

    @SinceKotlin
    @NotNull
    /* renamed from: k */
    public static long[] m123153k(@NotNull long[] jArr, @NotNull long[] destination, int i14, int i15, int i16) {
        Intrinsics.checkNotNullParameter(jArr, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        System.arraycopy(jArr, i15, destination, i14, i16 - i15);
        return destination;
    }

    @SinceKotlin
    @NotNull
    /* renamed from: l */
    public static <T> T[] m123154l(@NotNull T[] tArr, @NotNull T[] destination, int i14, int i15, int i16) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        System.arraycopy(tArr, i15, destination, i14, i16 - i15);
        return destination;
    }

    /* renamed from: m */
    public static /* synthetic */ byte[] m123155m(byte[] bArr, byte[] bArr2, int i14, int i15, int i16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            i14 = 0;
        }
        if ((i17 & 4) != 0) {
            i15 = 0;
        }
        if ((i17 & 8) != 0) {
            i16 = bArr.length;
        }
        return m123149g(bArr, bArr2, i14, i15, i16);
    }

    /* renamed from: n */
    public static /* synthetic */ float[] m123156n(float[] fArr, float[] fArr2, int i14, int i15, int i16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            i14 = 0;
        }
        if ((i17 & 4) != 0) {
            i15 = 0;
        }
        if ((i17 & 8) != 0) {
            i16 = fArr.length;
        }
        return m123151i(fArr, fArr2, i14, i15, i16);
    }

    /* renamed from: o */
    public static /* synthetic */ int[] m123157o(int[] iArr, int[] iArr2, int i14, int i15, int i16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            i14 = 0;
        }
        if ((i17 & 4) != 0) {
            i15 = 0;
        }
        if ((i17 & 8) != 0) {
            i16 = iArr.length;
        }
        return m123152j(iArr, iArr2, i14, i15, i16);
    }

    /* renamed from: p */
    public static /* synthetic */ Object[] m123158p(Object[] objArr, Object[] objArr2, int i14, int i15, int i16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            i14 = 0;
        }
        if ((i17 & 4) != 0) {
            i15 = 0;
        }
        if ((i17 & 8) != 0) {
            i16 = objArr.length;
        }
        return m123154l(objArr, objArr2, i14, i15, i16);
    }

    @SinceKotlin
    @JvmName
    @NotNull
    @PublishedApi
    /* renamed from: q */
    public static byte[] m123159q(@NotNull byte[] bArr, int i14, int i15) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        C41055b.m123402b(i15, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i14, i15);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    @SinceKotlin
    @JvmName
    @NotNull
    @PublishedApi
    /* renamed from: r */
    public static <T> T[] m123160r(@NotNull T[] tArr, int i14, int i15) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        C41055b.m123402b(i15, tArr.length);
        T[] tArr2 = (T[]) Arrays.copyOfRange(tArr, i14, i15);
        Intrinsics.checkNotNullExpressionValue(tArr2, "copyOfRange(...)");
        return tArr2;
    }

    /* renamed from: s */
    public static final void m123161s(@NotNull float[] fArr, float f14, int i14, int i15) {
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        Arrays.fill(fArr, i14, i15, f14);
    }

    /* renamed from: t */
    public static void m123162t(@NotNull int[] iArr, int i14, int i15, int i16) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        Arrays.fill(iArr, i15, i16, i14);
    }

    /* renamed from: u */
    public static final void m123163u(@NotNull long[] jArr, long j14, int i14, int i15) {
        Intrinsics.checkNotNullParameter(jArr, "<this>");
        Arrays.fill(jArr, i14, i15, j14);
    }

    /* renamed from: v */
    public static <T> void m123164v(@NotNull T[] tArr, T t14, int i14, int i15) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        Arrays.fill(tArr, i14, i15, t14);
    }

    /* renamed from: w */
    public static /* synthetic */ void m123165w(float[] fArr, float f14, int i14, int i15, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            i14 = 0;
        }
        if ((i16 & 4) != 0) {
            i15 = fArr.length;
        }
        m123161s(fArr, f14, i14, i15);
    }

    /* renamed from: x */
    public static /* synthetic */ void m123166x(int[] iArr, int i14, int i15, int i16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            i15 = 0;
        }
        if ((i17 & 4) != 0) {
            i16 = iArr.length;
        }
        m123162t(iArr, i14, i15, i16);
    }

    /* renamed from: y */
    public static /* synthetic */ void m123167y(long[] jArr, long j14, int i14, int i15, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            i14 = 0;
        }
        if ((i16 & 4) != 0) {
            i15 = jArr.length;
        }
        m123163u(jArr, j14, i14, i15);
    }

    /* renamed from: z */
    public static /* synthetic */ void m123168z(Object[] objArr, Object obj, int i14, int i15, int i16, Object obj2) {
        if ((i16 & 2) != 0) {
            i14 = 0;
        }
        if ((i16 & 4) != 0) {
            i15 = objArr.length;
        }
        m123164v(objArr, obj, i14, i15);
    }
}
