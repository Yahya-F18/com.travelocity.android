package p196e1;

import androidx.compose.p019ui.graphics.ColorKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Xyz.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0010¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0010¢\u0006\u0004\b\u0017\u0010\u0018J=\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0001H\u0010ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\u0010\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\""}, m122960d2 = {"Le1/a0;", "Le1/c;", "", "name", "", "id", "<init>", "(Ljava/lang/String;I)V", CarsTestingTags.CHECKBOX_COMPONENT, "", PhoneLaunchActivity.TAG, "(I)F", "e", "", Defaults.ABLY_VERSION_PARAM, "l", "([F)[F", "v0", "v1", "v2", "", "j", "(FFF)J", "m", "(FFF)F", "x", "y", "z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "colorSpace", "Landroidx/compose/ui/graphics/Color;", "n", "(FFFFLe1/c;)J", "b", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e1.a0 */
/* loaded from: classes.dex */
public final class C23809a0 extends AbstractC23811c {
    public C23809a0(@NotNull String str, int i14) {
        super(str, C23810b.INSTANCE.m69963c(), i14, null);
    }

    @Override // p196e1.AbstractC23811c
    @NotNull
    /* renamed from: b */
    public float[] mo69946b(@NotNull float[] v14) {
        float f14 = v14[0];
        if (f14 < -2.0f) {
            f14 = -2.0f;
        }
        if (f14 > 2.0f) {
            f14 = 2.0f;
        }
        v14[0] = f14;
        float f15 = v14[1];
        if (f15 < -2.0f) {
            f15 = -2.0f;
        }
        if (f15 > 2.0f) {
            f15 = 2.0f;
        }
        v14[1] = f15;
        float f16 = v14[2];
        float f17 = f16 >= -2.0f ? f16 : -2.0f;
        v14[2] = f17 <= 2.0f ? f17 : 2.0f;
        return v14;
    }

    @Override // p196e1.AbstractC23811c
    /* renamed from: e */
    public float mo69947e(int component) {
        return 2.0f;
    }

    @Override // p196e1.AbstractC23811c
    /* renamed from: f */
    public float mo69948f(int component) {
        return -2.0f;
    }

    @Override // p196e1.AbstractC23811c
    /* renamed from: j */
    public long mo69949j(float v04, float v14, float v24) {
        if (v04 < -2.0f) {
            v04 = -2.0f;
        }
        if (v04 > 2.0f) {
            v04 = 2.0f;
        }
        if (v14 < -2.0f) {
            v14 = -2.0f;
        }
        return (Float.floatToRawIntBits(v04) << 32) | (Float.floatToRawIntBits(v14 <= 2.0f ? v14 : 2.0f) & 4294967295L);
    }

    @Override // p196e1.AbstractC23811c
    @NotNull
    /* renamed from: l */
    public float[] mo69950l(@NotNull float[] v14) {
        float f14 = v14[0];
        if (f14 < -2.0f) {
            f14 = -2.0f;
        }
        if (f14 > 2.0f) {
            f14 = 2.0f;
        }
        v14[0] = f14;
        float f15 = v14[1];
        if (f15 < -2.0f) {
            f15 = -2.0f;
        }
        if (f15 > 2.0f) {
            f15 = 2.0f;
        }
        v14[1] = f15;
        float f16 = v14[2];
        float f17 = f16 >= -2.0f ? f16 : -2.0f;
        v14[2] = f17 <= 2.0f ? f17 : 2.0f;
        return v14;
    }

    @Override // p196e1.AbstractC23811c
    /* renamed from: m */
    public float mo69951m(float v04, float v14, float v24) {
        if (v24 < -2.0f) {
            v24 = -2.0f;
        }
        if (v24 > 2.0f) {
            return 2.0f;
        }
        return v24;
    }

    @Override // p196e1.AbstractC23811c
    /* renamed from: n */
    public long mo69952n(float x14, float y14, float z14, float a14, @NotNull AbstractC23811c colorSpace) {
        if (x14 < -2.0f) {
            x14 = -2.0f;
        }
        if (x14 > 2.0f) {
            x14 = 2.0f;
        }
        if (y14 < -2.0f) {
            y14 = -2.0f;
        }
        if (y14 > 2.0f) {
            y14 = 2.0f;
        }
        if (z14 < -2.0f) {
            z14 = -2.0f;
        }
        return ColorKt.Color(x14, y14, z14 <= 2.0f ? z14 : 2.0f, a14, colorSpace);
    }
}
