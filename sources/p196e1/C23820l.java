package p196e1;

import androidx.compose.p019ui.graphics.ColorKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Lab.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\u001cB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0010¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0010¢\u0006\u0004\b\u0017\u0010\u0018J=\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0001H\u0010ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\u0010\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\""}, m122960d2 = {"Le1/l;", "Le1/c;", "", "name", "", "id", "<init>", "(Ljava/lang/String;I)V", CarsTestingTags.CHECKBOX_COMPONENT, "", PhoneLaunchActivity.TAG, "(I)F", "e", "", Defaults.ABLY_VERSION_PARAM, "l", "([F)[F", "v0", "v1", "v2", "", "j", "(FFF)J", "m", "(FFF)F", "x", "y", "z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "colorSpace", "Landroidx/compose/ui/graphics/Color;", "n", "(FFFFLe1/c;)J", "b", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e1.l */
/* loaded from: classes.dex */
public final class C23820l extends AbstractC23811c {
    public C23820l(@NotNull String str, int i14) {
        super(str, C23810b.INSTANCE.m69961a(), i14, null);
    }

    @Override // p196e1.AbstractC23811c
    @NotNull
    /* renamed from: b */
    public float[] mo69946b(@NotNull float[] v14) {
        float f14 = v14[0];
        C23819k c23819k = C23819k.f83513a;
        float f15 = f14 / c23819k.m70022c()[0];
        float f16 = v14[1] / c23819k.m70022c()[1];
        float f17 = v14[2] / c23819k.m70022c()[2];
        float fCbrt = f15 > 0.008856452f ? (float) Math.cbrt(f15) : (f15 * 7.787037f) + 0.13793103f;
        float fCbrt2 = f16 > 0.008856452f ? (float) Math.cbrt(f16) : (f16 * 7.787037f) + 0.13793103f;
        float fCbrt3 = f17 > 0.008856452f ? (float) Math.cbrt(f17) : (f17 * 7.787037f) + 0.13793103f;
        float f18 = (116.0f * fCbrt2) - 16.0f;
        float f19 = (fCbrt - fCbrt2) * 500.0f;
        float f24 = (fCbrt2 - fCbrt3) * 200.0f;
        if (f18 < 0.0f) {
            f18 = 0.0f;
        }
        if (f18 > 100.0f) {
            f18 = 100.0f;
        }
        v14[0] = f18;
        if (f19 < -128.0f) {
            f19 = -128.0f;
        }
        if (f19 > 128.0f) {
            f19 = 128.0f;
        }
        v14[1] = f19;
        if (f24 < -128.0f) {
            f24 = -128.0f;
        }
        v14[2] = f24 <= 128.0f ? f24 : 128.0f;
        return v14;
    }

    @Override // p196e1.AbstractC23811c
    /* renamed from: e */
    public float mo69947e(int component) {
        return component == 0 ? 100.0f : 128.0f;
    }

    @Override // p196e1.AbstractC23811c
    /* renamed from: f */
    public float mo69948f(int component) {
        return component == 0 ? 0.0f : -128.0f;
    }

    @Override // p196e1.AbstractC23811c
    /* renamed from: j */
    public long mo69949j(float v04, float v14, float v24) {
        if (v04 < 0.0f) {
            v04 = 0.0f;
        }
        if (v04 > 100.0f) {
            v04 = 100.0f;
        }
        if (v14 < -128.0f) {
            v14 = -128.0f;
        }
        if (v14 > 128.0f) {
            v14 = 128.0f;
        }
        float f14 = (v04 + 16.0f) / 116.0f;
        float f15 = (v14 * 0.002f) + f14;
        float f16 = f15 > 0.20689656f ? f15 * f15 * f15 : (f15 - 0.13793103f) * 0.12841855f;
        float f17 = f14 > 0.20689656f ? f14 * f14 * f14 : (f14 - 0.13793103f) * 0.12841855f;
        C23819k c23819k = C23819k.f83513a;
        return (Float.floatToRawIntBits(f16 * c23819k.m70022c()[0]) << 32) | (4294967295L & Float.floatToRawIntBits(f17 * c23819k.m70022c()[1]));
    }

    @Override // p196e1.AbstractC23811c
    @NotNull
    /* renamed from: l */
    public float[] mo69950l(@NotNull float[] v14) {
        float f14 = v14[0];
        if (f14 < 0.0f) {
            f14 = 0.0f;
        }
        if (f14 > 100.0f) {
            f14 = 100.0f;
        }
        v14[0] = f14;
        float f15 = v14[1];
        if (f15 < -128.0f) {
            f15 = -128.0f;
        }
        if (f15 > 128.0f) {
            f15 = 128.0f;
        }
        v14[1] = f15;
        float f16 = v14[2];
        float f17 = f16 >= -128.0f ? f16 : -128.0f;
        float f18 = f17 <= 128.0f ? f17 : 128.0f;
        v14[2] = f18;
        float f19 = (f14 + 16.0f) / 116.0f;
        float f24 = (f15 * 0.002f) + f19;
        float f25 = f19 - (f18 * 0.005f);
        float f26 = f24 > 0.20689656f ? f24 * f24 * f24 : (f24 - 0.13793103f) * 0.12841855f;
        float f27 = f19 > 0.20689656f ? f19 * f19 * f19 : (f19 - 0.13793103f) * 0.12841855f;
        float f28 = f25 > 0.20689656f ? f25 * f25 * f25 : (f25 - 0.13793103f) * 0.12841855f;
        C23819k c23819k = C23819k.f83513a;
        v14[0] = f26 * c23819k.m70022c()[0];
        v14[1] = f27 * c23819k.m70022c()[1];
        v14[2] = f28 * c23819k.m70022c()[2];
        return v14;
    }

    @Override // p196e1.AbstractC23811c
    /* renamed from: m */
    public float mo69951m(float v04, float v14, float v24) {
        if (v04 < 0.0f) {
            v04 = 0.0f;
        }
        if (v04 > 100.0f) {
            v04 = 100.0f;
        }
        if (v24 < -128.0f) {
            v24 = -128.0f;
        }
        if (v24 > 128.0f) {
            v24 = 128.0f;
        }
        float f14 = ((v04 + 16.0f) / 116.0f) - (v24 * 0.005f);
        return (f14 > 0.20689656f ? f14 * f14 * f14 : 0.12841855f * (f14 - 0.13793103f)) * C23819k.f83513a.m70022c()[2];
    }

    @Override // p196e1.AbstractC23811c
    /* renamed from: n */
    public long mo69952n(float x14, float y14, float z14, float a14, @NotNull AbstractC23811c colorSpace) {
        C23819k c23819k = C23819k.f83513a;
        float f14 = x14 / c23819k.m70022c()[0];
        float f15 = y14 / c23819k.m70022c()[1];
        float f16 = z14 / c23819k.m70022c()[2];
        float fCbrt = f14 > 0.008856452f ? (float) Math.cbrt(f14) : (f14 * 7.787037f) + 0.13793103f;
        float fCbrt2 = f15 > 0.008856452f ? (float) Math.cbrt(f15) : (f15 * 7.787037f) + 0.13793103f;
        float fCbrt3 = f16 > 0.008856452f ? (float) Math.cbrt(f16) : (f16 * 7.787037f) + 0.13793103f;
        float f17 = (116.0f * fCbrt2) - 16.0f;
        float f18 = (fCbrt - fCbrt2) * 500.0f;
        float f19 = (fCbrt2 - fCbrt3) * 200.0f;
        if (f17 < 0.0f) {
            f17 = 0.0f;
        }
        if (f17 > 100.0f) {
            f17 = 100.0f;
        }
        if (f18 < -128.0f) {
            f18 = -128.0f;
        }
        if (f18 > 128.0f) {
            f18 = 128.0f;
        }
        if (f19 < -128.0f) {
            f19 = -128.0f;
        }
        return ColorKt.Color(f17, f18, f19 <= 128.0f ? f19 : 128.0f, a14, colorSpace);
    }
}
