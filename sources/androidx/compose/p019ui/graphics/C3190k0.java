package androidx.compose.p019ui.graphics;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ColorMatrix.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/ui/graphics/k0;", "", "", "values", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "([F)[F", "", "d", "([F)V", "", "redScale", "greenScale", "blueScale", "alphaScale", "e", "([FFFFF)V", "", PhoneLaunchActivity.TAG, "([F)Ljava/lang/String;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "([F)I", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
@SourceDebugExtension
/* renamed from: androidx.compose.ui.graphics.k0 */
/* loaded from: classes.dex */
public final class C3190k0 {
    /* renamed from: b */
    public static /* synthetic */ float[] m13441b(float[] fArr, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i14 & 1) != 0) {
            fArr = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};
        }
        return m13440a(fArr);
    }

    /* renamed from: c */
    public static int m13442c(float[] fArr) {
        return Arrays.hashCode(fArr);
    }

    /* renamed from: d */
    public static final void m13443d(float[] fArr) {
        ArraysKt___ArraysJvmKt.m123165w(fArr, 0.0f, 0, 0, 6, null);
        fArr[0] = 1.0f;
        fArr[12] = 1.0f;
        fArr[6] = 1.0f;
        fArr[18] = 1.0f;
    }

    /* renamed from: e */
    public static final void m13444e(float[] fArr, float f14, float f15, float f16, float f17) {
        m13443d(fArr);
        fArr[0] = f14;
        fArr[6] = f15;
        fArr[12] = f16;
        fArr[18] = f17;
    }

    /* renamed from: f */
    public static String m13445f(float[] fArr) {
        return "ColorMatrix(values=" + Arrays.toString(fArr) + ')';
    }

    @NotNull
    /* renamed from: a */
    public static float[] m13440a(@NotNull float[] fArr) {
        return fArr;
    }
}
