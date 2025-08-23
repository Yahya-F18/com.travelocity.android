package androidx.compose.p019ui.layout;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.SourceDebugExtension;
import p461o1.C56809a;

/* compiled from: ScaleFactor.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\b\u0087@\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u00068FX\u0087\u0004¢\u0006\f\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\u00020\u00068FX\u0087\u0004¢\u0006\f\u0012\u0004\b\r\u0010\n\u001a\u0004\b\f\u0010\b\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/ui/layout/h1;", "", "", "packedValue", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)J", "", "b", "(J)F", "getScaleX$annotations", "()V", "scaleX", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getScaleY$annotations", "scaleY", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
@SourceDebugExtension
/* renamed from: androidx.compose.ui.layout.h1 */
/* loaded from: classes.dex */
public final class C3313h1 {

    /* renamed from: b */
    public static final long f18826b = C3316i1.m14085a(Float.NaN, Float.NaN);

    /* renamed from: b */
    public static final float m14067b(long j14) {
        if (!(j14 != f18826b)) {
            C56809a.m177183b("ScaleFactor is unspecified");
        }
        return Float.intBitsToFloat((int) (j14 >> 32));
    }

    /* renamed from: c */
    public static final float m14068c(long j14) {
        if (!(j14 != f18826b)) {
            C56809a.m177183b("ScaleFactor is unspecified");
        }
        return Float.intBitsToFloat((int) (j14 & 4294967295L));
    }

    /* renamed from: a */
    public static long m14066a(long j14) {
        return j14;
    }
}
