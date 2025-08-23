package p165d1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Size.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0016\u0010\u0007\u001a\u00020\u0006*\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\"\u001e\u0010\u000e\u001a\u00020\t*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000f"}, m122960d2 = {"", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "Ld1/m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FF)J", "Ld1/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(J)Ld1/i;", "Ld1/g;", "b", "(J)J", "getCenter-uvyYCjk$annotations", "(J)V", "center", "ui-geometry_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: d1.n */
/* loaded from: classes.dex */
public final class C21068n {
    /* renamed from: a */
    public static final long m61976a(float f14, float f15) {
        return C21067m.m61963d((Float.floatToRawIntBits(f15) & 4294967295L) | (Float.floatToRawIntBits(f14) << 32));
    }

    /* renamed from: b */
    public static final long m61977b(long j14) {
        if (j14 == 9205357640488583168L) {
            C21058d.m61871a("Size is unspecified");
        }
        return C21062h.m61909a(Float.intBitsToFloat((int) (j14 >> 32)) / 2.0f, Float.intBitsToFloat((int) (j14 & 4294967295L)) / 2.0f);
    }

    @NotNull
    /* renamed from: c */
    public static final C21063i m61978c(long j14) {
        return C21064j.m61944b(C21061g.INSTANCE.m61908c(), j14);
    }
}
