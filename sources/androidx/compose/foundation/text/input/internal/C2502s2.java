package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.selection.C2609i0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21063i;

/* compiled from: MathUtils.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a&\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001e\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, m122960d2 = {"Ld1/g;", "Ld1/i;", "rect1", "rect2", "", "b", "(JLd1/i;Ld1/i;)I", "rect", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JLd1/i;)F", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.input.internal.s2 */
/* loaded from: classes.dex */
public final class C2502s2 {
    /* renamed from: a */
    public static final float m9615a(long j14, C21063i c21063i) {
        if (C2609i0.m10130d(c21063i, j14)) {
            return 0.0f;
        }
        float fM61895l = C21061g.m61895l(C21061g.m61900q(c21063i.m61935t(), j14));
        if (fM61895l >= Float.MAX_VALUE) {
            fM61895l = Float.MAX_VALUE;
        }
        float fM61895l2 = C21061g.m61895l(C21061g.m61900q(c21063i.m61936u(), j14));
        if (fM61895l2 < fM61895l) {
            fM61895l = fM61895l2;
        }
        float fM61895l3 = C21061g.m61895l(C21061g.m61900q(c21063i.m61926k(), j14));
        if (fM61895l3 < fM61895l) {
            fM61895l = fM61895l3;
        }
        float fM61895l4 = C21061g.m61895l(C21061g.m61900q(c21063i.m61927l(), j14));
        return fM61895l4 < fM61895l ? fM61895l4 : fM61895l;
    }

    /* renamed from: b */
    public static final int m9616b(long j14, @NotNull C21063i c21063i, @NotNull C21063i c21063i2) {
        float fM9615a = m9615a(j14, c21063i);
        float fM9615a2 = m9615a(j14, c21063i2);
        if (fM9615a == fM9615a2) {
            return 0;
        }
        return fM9615a < fM9615a2 ? -1 : 1;
    }
}
