package androidx.compose.foundation.text.input.internal;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OffsetMappingCalculator.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\b\b\u0083@\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\u0088\u0001\u0007\u0092\u0001\u00020\u0006\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/u2;", "", "", "size", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)[I", "", "values", "b", "([I)[I", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "offset", "srcLen", "destLen", "", "e", "([IIIII)V", "newSize", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "([II)[I", "d", "([I)I", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
/* renamed from: androidx.compose.foundation.text.input.internal.u2 */
/* loaded from: classes.dex */
public final class C2545u2 {
    @NotNull
    /* renamed from: a */
    public static int[] m9749a(int i14) {
        return m9750b(new int[i14 * 3]);
    }

    @NotNull
    /* renamed from: c */
    public static final int[] m9751c(int[] iArr, int i14) {
        int[] iArrCopyOf = Arrays.copyOf(iArr, i14 * 3);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
        return m9750b(iArrCopyOf);
    }

    /* renamed from: d */
    public static final int m9752d(int[] iArr) {
        return iArr.length / 3;
    }

    /* renamed from: e */
    public static final void m9753e(int[] iArr, int i14, int i15, int i16, int i17) {
        int i18 = i14 * 3;
        iArr[i18] = i15;
        iArr[i18 + 1] = i16;
        iArr[i18 + 2] = i17;
    }

    /* renamed from: b */
    public static int[] m9750b(int[] iArr) {
        return iArr;
    }
}
