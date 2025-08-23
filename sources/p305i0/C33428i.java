package p305i0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21067m;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;

/* compiled from: RippleAnimation.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001a\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a&\u0010\b\u001a\u00020\u0002*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\r"}, m122960d2 = {"Ld1/m;", "size", "", "b", "(J)F", "Ll2/d;", "", "bounded", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/d;ZJ)F", "Ll2/h;", "F", "BoundedRippleExtraRadius", "material-ripple_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i0.i */
/* loaded from: classes.dex */
public final class C33428i {

    /* renamed from: a */
    public static final float f126132a = C42759h.m134762p(10);

    /* renamed from: a */
    public static final float m99065a(@NotNull InterfaceC42755d interfaceC42755d, boolean z14, long j14) {
        float fM61894k = C21061g.m61894k(C21062h.m61909a(C21067m.m61968i(j14), C21067m.m61966g(j14))) / 2.0f;
        return z14 ? fM61894k + interfaceC42755d.mo6765w1(f126132a) : fM61894k;
    }

    /* renamed from: b */
    public static final float m99066b(long j14) {
        return Math.max(C21067m.m61968i(j14), C21067m.m61966g(j14)) * 0.3f;
    }
}
