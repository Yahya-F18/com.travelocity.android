package androidx.compose.p019ui.graphics;

import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;

/* compiled from: AndroidShader.android.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aL\u0010\f\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\bH\u0000ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001aL\u0010\u0010\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\bH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a<\u0010\u0012\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\u000e\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001d\u0010\u0015\u001a\u00020\u00142\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a%\u0010\u0019\u001a\u00020\u00182\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0017\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a7\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0017\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a-\u0010 \u001a\u00020\u001f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\u0002¢\u0006\u0004\b \u0010!*\n\u0010\"\"\u00020\n2\u00020\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006#"}, m122960d2 = {"Ld1/g;", UrlParamsAndKeys.originKey, UrlParamsAndKeys.destinationKey, "", "Landroidx/compose/ui/graphics/Color;", "colors", "", "colorStops", "Landroidx/compose/ui/graphics/k2;", "tileMode", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JJLjava/util/List;Ljava/util/List;I)Landroid/graphics/Shader;", "center", "radius", "b", "(JFLjava/util/List;Ljava/util/List;I)Landroid/graphics/Shader;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JLjava/util/List;Ljava/util/List;)Landroid/graphics/Shader;", "", "d", "(Ljava/util/List;)I", "numTransparentColors", "", "e", "(Ljava/util/List;I)[I", "stops", "", PhoneLaunchActivity.TAG, "(Ljava/util/List;Ljava/util/List;I)[F", "", "g", "(Ljava/util/List;Ljava/util/List;)V", "Shader", "ui-graphics_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.graphics.s */
/* loaded from: classes.dex */
public final class C3218s {
    @NotNull
    /* renamed from: a */
    public static final Shader m13557a(long j14, long j15, @NotNull List<Color> list, List<Float> list2, int i14) {
        m13563g(list, list2);
        int iM13560d = m13560d(list);
        return new LinearGradient(C21061g.m61896m(j14), C21061g.m61897n(j14), C21061g.m61896m(j15), C21061g.m61897n(j15), m13561e(list, iM13560d), m13562f(list2, list, iM13560d), C3221t.m13576a(i14));
    }

    @NotNull
    /* renamed from: b */
    public static final Shader m13558b(long j14, float f14, @NotNull List<Color> list, List<Float> list2, int i14) {
        m13563g(list, list2);
        int iM13560d = m13560d(list);
        return new RadialGradient(C21061g.m61896m(j14), C21061g.m61897n(j14), f14, m13561e(list, iM13560d), m13562f(list2, list, iM13560d), C3221t.m13576a(i14));
    }

    @NotNull
    /* renamed from: c */
    public static final Shader m13559c(long j14, @NotNull List<Color> list, List<Float> list2) {
        m13563g(list, list2);
        int iM13560d = m13560d(list);
        return new SweepGradient(C21061g.m61896m(j14), C21061g.m61897n(j14), m13561e(list, iM13560d), m13562f(list2, list, iM13560d));
    }

    /* renamed from: d */
    public static final int m13560d(@NotNull List<Color> list) {
        return 0;
    }

    @NotNull
    /* renamed from: e */
    public static final int[] m13561e(@NotNull List<Color> list, int i14) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i15 = 0; i15 < size; i15++) {
            iArr[i15] = ColorKt.m279789toArgb8_81llA(list.get(i15).getValue());
        }
        return iArr;
    }

    /* renamed from: f */
    public static final float[] m13562f(List<Float> list, @NotNull List<Color> list2, int i14) {
        if (i14 == 0) {
            if (list != null) {
                return CollectionsKt.m123346n1(list);
            }
            return null;
        }
        float[] fArr = new float[list2.size() + i14];
        fArr[0] = list != null ? list.get(0).floatValue() : 0.0f;
        int iM123529p = C41063f.m123529p(list2);
        int i15 = 1;
        for (int i16 = 1; i16 < iM123529p; i16++) {
            long value = list2.get(i16).getValue();
            float fFloatValue = list != null ? list.get(i16).floatValue() : i16 / C41063f.m123529p(list2);
            int i17 = i15 + 1;
            fArr[i15] = fFloatValue;
            if (Color.m13123q(value) == 0.0f) {
                i15 += 2;
                fArr[i17] = fFloatValue;
            } else {
                i15 = i17;
            }
        }
        fArr[i15] = list != null ? list.get(C41063f.m123529p(list2)).floatValue() : 1.0f;
        return fArr;
    }

    /* renamed from: g */
    public static final void m13563g(List<Color> list, List<Float> list2) {
        if (list2 == null) {
            if (list.size() < 2) {
                throw new IllegalArgumentException("colors must have length of at least 2 if colorStops is omitted.");
            }
        } else if (list.size() != list2.size()) {
            throw new IllegalArgumentException("colors and colorStops arguments must have equal length.");
        }
    }
}
