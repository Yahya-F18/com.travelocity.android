package kotlin;

import androidx.compose.runtime.C3049b;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SlotTable.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\b\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\b\u0010\u0004\u001a\u001b\u0010\t\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\u0007\u001a\u001b\u0010\n\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\n\u0010\u0004\u001a\u001b\u0010\u000b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000b\u0010\u0007\u001a\u001b\u0010\f\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\f\u0010\u0007\u001a#\u0010\u000f\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0011\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0011\u0010\u0007\u001a#\u0010\u0012\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0010\u001a\u001b\u0010\u0013\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0013\u0010\u0007\u001a\u001b\u0010\u0014\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0014\u0010\u0004\u001a\u001b\u0010\u0015\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0015\u0010\u0004\u001a\u0017\u0010\u0016\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u0018\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0018\u0010\u0004\u001a\u001b\u0010\u0019\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0019\u0010\u0004\u001a#\u0010\u001a\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001b\u0010\u001c\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u001c\u0010\u0004\u001a#\u0010\u001d\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u001d\u0010\u001b\u001a\u001b\u0010\u001e\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u001e\u0010\u0004\u001a#\u0010\u001f\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u001f\u0010\u001b\u001a\u001b\u0010 \u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b \u0010\u0004\u001a#\u0010\"\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\"\u0010\u001b\u001aK\u0010)\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00012\u0006\u0010(\u001a\u00020\u0001H\u0002¢\u0006\u0004\b)\u0010*\u001a5\u00100\u001a\u0004\u0018\u00010,*\u0012\u0012\u0004\u0012\u00020,0+j\b\u0012\u0004\u0012\u00020,`-2\u0006\u0010.\u001a\u00020\u00012\u0006\u0010/\u001a\u00020\u0001H\u0002¢\u0006\u0004\b0\u00101\u001a3\u00103\u001a\u00020\u0001*\u0012\u0012\u0004\u0012\u00020,0+j\b\u0012\u0004\u0012\u00020,`-2\u0006\u00102\u001a\u00020\u00012\u0006\u0010/\u001a\u00020\u0001H\u0002¢\u0006\u0004\b3\u00104\u001a3\u00105\u001a\u00020\u0001*\u0012\u0012\u0004\u0012\u00020,0+j\b\u0012\u0004\u0012\u00020,`-2\u0006\u0010.\u001a\u00020\u00012\u0006\u0010/\u001a\u00020\u0001H\u0002¢\u0006\u0004\b5\u00104¨\u00066"}, m122960d2 = {"", "", PlaceTypes.ADDRESS, "H", "([II)I", "", "N", "([II)Z", "R", "L", "S", "J", "K", "value", "", "Z", "([IIZ)V", "D", "W", "C", "B", "V", "E", "(I)I", "O", "Q", "a0", "([III)V", "T", "b0", "I", "Y", "F", "anchor", "X", Element.JSON_PROPERTY_KEY, "isNode", "hasDataKey", "hasData", "parentAnchor", "dataAnchor", "M", "([IIIZZZII)V", "Ljava/util/ArrayList;", "Ln0/c;", "Lkotlin/collections/ArrayList;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "effectiveSize", "G", "(Ljava/util/ArrayList;II)Ln0/c;", "location", "U", "(Ljava/util/ArrayList;II)I", "P", "runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n0.m2 */
/* loaded from: classes.dex */
public final class C53469m2 {
    /* renamed from: B */
    public static final int m167508B(int[] iArr, int i14) {
        int i15 = i14 * 5;
        return i15 >= iArr.length ? iArr.length : iArr[i15 + 4] + m167511E(iArr[i15 + 1] >> 29);
    }

    /* renamed from: C */
    public static final boolean m167509C(int[] iArr, int i14) {
        return (iArr[(i14 * 5) + 1] & 201326592) != 0;
    }

    /* renamed from: D */
    public static final boolean m167510D(int[] iArr, int i14) {
        return (iArr[(i14 * 5) + 1] & 67108864) != 0;
    }

    /* renamed from: E */
    public static final int m167511E(int i14) {
        switch (i14) {
            case 0:
                return 0;
            case 1:
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 1;
            case 5:
            case 6:
                return 2;
            default:
                return 3;
        }
    }

    /* renamed from: F */
    public static final int m167512F(int[] iArr, int i14) {
        return iArr[(i14 * 5) + 4];
    }

    /* renamed from: G */
    public static final C53417c m167513G(ArrayList<C53417c> arrayList, int i14, int i15) {
        int iM167527U = m167527U(arrayList, i14, i15);
        if (iM167527U >= 0) {
            return arrayList.get(iM167527U);
        }
        return null;
    }

    /* renamed from: H */
    public static final int m167514H(int[] iArr, int i14) {
        return iArr[(i14 * 5) + 1];
    }

    /* renamed from: I */
    public static final int m167515I(int[] iArr, int i14) {
        return iArr[(i14 * 5) + 3];
    }

    /* renamed from: J */
    public static final boolean m167516J(int[] iArr, int i14) {
        return (iArr[(i14 * 5) + 1] & 268435456) != 0;
    }

    /* renamed from: K */
    public static final boolean m167517K(int[] iArr, int i14) {
        return (iArr[(i14 * 5) + 1] & 134217728) != 0;
    }

    /* renamed from: L */
    public static final boolean m167518L(int[] iArr, int i14) {
        return (iArr[(i14 * 5) + 1] & 536870912) != 0;
    }

    /* renamed from: M */
    public static final void m167519M(int[] iArr, int i14, int i15, boolean z14, boolean z15, boolean z16, int i16, int i17) {
        int i18 = z14 ? 1073741824 : 0;
        int i19 = z15 ? 536870912 : 0;
        int i24 = z16 ? 268435456 : 0;
        int i25 = i14 * 5;
        iArr[i25] = i15;
        iArr[i25 + 1] = i18 | i19 | i24;
        iArr[i25 + 2] = i16;
        iArr[i25 + 3] = 0;
        iArr[i25 + 4] = i17;
    }

    /* renamed from: N */
    public static final boolean m167520N(int[] iArr, int i14) {
        return (iArr[(i14 * 5) + 1] & 1073741824) != 0;
    }

    /* renamed from: O */
    public static final int m167521O(int[] iArr, int i14) {
        return iArr[i14 * 5];
    }

    /* renamed from: P */
    public static final int m167522P(ArrayList<C53417c> arrayList, int i14, int i15) {
        int iM167527U = m167527U(arrayList, i14, i15);
        return iM167527U >= 0 ? iM167527U : -(iM167527U + 1);
    }

    /* renamed from: Q */
    public static final int m167523Q(int[] iArr, int i14) {
        return iArr[(i14 * 5) + 1] & 67108863;
    }

    /* renamed from: R */
    public static final int m167524R(int[] iArr, int i14) {
        return iArr[(i14 * 5) + 4];
    }

    /* renamed from: S */
    public static final int m167525S(int[] iArr, int i14) {
        int i15 = i14 * 5;
        return iArr[i15 + 4] + m167511E(iArr[i15 + 1] >> 30);
    }

    /* renamed from: T */
    public static final int m167526T(int[] iArr, int i14) {
        return iArr[(i14 * 5) + 2];
    }

    /* renamed from: U */
    public static final int m167527U(ArrayList<C53417c> arrayList, int i14, int i15) {
        int size = arrayList.size() - 1;
        int i16 = 0;
        while (i16 <= size) {
            int i17 = (i16 + size) >>> 1;
            int iM167373a = arrayList.get(i17).getLocation();
            if (iM167373a < 0) {
                iM167373a += i15;
            }
            int iM123814i = Intrinsics.m123814i(iM167373a, i14);
            if (iM123814i < 0) {
                i16 = i17 + 1;
            } else {
                if (iM123814i <= 0) {
                    return i17;
                }
                size = i17 - 1;
            }
        }
        return -(i16 + 1);
    }

    /* renamed from: V */
    public static final int m167528V(int[] iArr, int i14) {
        int i15 = i14 * 5;
        return iArr[i15 + 4] + m167511E(iArr[i15 + 1] >> 28);
    }

    /* renamed from: W */
    public static final void m167529W(int[] iArr, int i14, boolean z14) {
        int i15 = (i14 * 5) + 1;
        if (z14) {
            iArr[i15] = iArr[i15] | 67108864;
        } else {
            iArr[i15] = iArr[i15] & (-67108865);
        }
    }

    /* renamed from: X */
    public static final void m167530X(int[] iArr, int i14, int i15) {
        iArr[(i14 * 5) + 4] = i15;
    }

    /* renamed from: Y */
    public static final void m167531Y(int[] iArr, int i14, int i15) {
        C3049b.m12470Q(i15 >= 0);
        iArr[(i14 * 5) + 3] = i15;
    }

    /* renamed from: Z */
    public static final void m167532Z(int[] iArr, int i14, boolean z14) {
        int i15 = (i14 * 5) + 1;
        if (z14) {
            iArr[i15] = iArr[i15] | 134217728;
        } else {
            iArr[i15] = iArr[i15] & (-134217729);
        }
    }

    /* renamed from: a0 */
    public static final void m167534a0(int[] iArr, int i14, int i15) {
        C3049b.m12470Q(i15 >= 0 && i15 < 67108863);
        int i16 = (i14 * 5) + 1;
        iArr[i16] = i15 | (iArr[i16] & (-67108864));
    }

    /* renamed from: b0 */
    public static final void m167536b0(int[] iArr, int i14, int i15) {
        iArr[(i14 * 5) + 2] = i15;
    }
}
