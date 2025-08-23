package p396l2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import p165d1.C21067m;
import p165d1.C21068n;

/* compiled from: IntSize.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0016\u0010\u0007\u001a\u00020\u0006*\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0016\u0010\t\u001a\u00020\u0003*\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\b\u001a\u0016\u0010\n\u001a\u00020\u0003*\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\b\"\u001e\u0010\u000f\u001a\u00020\u000b*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\f\u0010\b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0010"}, m122960d2 = {"", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "Ll2/r;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(II)J", "Ld1/m;", "e", "(J)J", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll2/n;", "b", "getCenter-ozmzZPI$annotations", "(J)V", "center", "ui-unit_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l2.s */
/* loaded from: classes.dex */
public final class C42770s {
    /* renamed from: a */
    public static final long m134851a(int i14, int i15) {
        return C42769r.m134842c((i15 & 4294967295L) | (i14 << 32));
    }

    /* renamed from: b */
    public static final long m134852b(long j14) {
        return C42765n.m134805e((((j14 << 32) >> 33) & 4294967295L) | ((j14 >> 33) << 32));
    }

    /* renamed from: c */
    public static final long m134853c(long j14) {
        return C42769r.m134842c((Math.round(C21067m.m61966g(j14)) & 4294967295L) | (Math.round(C21067m.m61968i(j14)) << 32));
    }

    /* renamed from: d */
    public static final long m134854d(long j14) {
        return C42769r.m134842c((((int) C21067m.m61966g(j14)) & 4294967295L) | (((int) C21067m.m61968i(j14)) << 32));
    }

    /* renamed from: e */
    public static final long m134855e(long j14) {
        return C21068n.m61976a(C42769r.m134846g(j14), C42769r.m134845f(j14));
    }
}
