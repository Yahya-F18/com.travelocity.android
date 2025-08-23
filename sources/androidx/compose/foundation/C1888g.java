package androidx.compose.foundation;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C76914j;
import kotlin.C76927m0;
import kotlin.C76948r1;
import kotlin.C76969y1;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import p396l2.InterfaceC42755d;

/* compiled from: BasicMarquee.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aH\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0010"}, m122960d2 = {"", "iterations", "", "targetValue", "initialDelayMillis", "delayMillis", "Ll2/h;", "velocity", "Ll2/d;", "density", "Lv/i;", "b", "(IFIIFLl2/d;)Lv/i;", "Lv/y1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(FFI)Lv/y1;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.g */
/* loaded from: classes.dex */
public final class C1888g {
    /* renamed from: b */
    public static final InterfaceC76910i<Float> m6796b(int i14, float f14, int i15, int i16, float f15, InterfaceC42755d interfaceC42755d) {
        C76969y1<Float> c76969y1M6797c = m6797c(Math.abs(interfaceC42755d.mo6765w1(f15)), f14, i16);
        long jM241090c = C76948r1.m241090c((-i16) + i15, 0, 2, null);
        return i14 == Integer.MAX_VALUE ? C76914j.m240965e(c76969y1M6797c, null, jM241090c, 2, null) : C76914j.m240968h(i14, c76969y1M6797c, null, jM241090c, 4, null);
    }

    /* renamed from: c */
    public static final C76969y1<Float> m6797c(float f14, float f15, int i14) {
        return C76914j.m240973m((int) Math.ceil(f15 / (f14 / 1000.0f)), i14, C76927m0.m241043e());
    }
}
