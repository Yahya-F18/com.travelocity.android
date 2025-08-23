package p436n1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p421m1.C45870n;
import p421m1.HistoricalChange;
import p421m1.PointerInputChange;
import p461o1.C56809a;

/* compiled from: VelocityTracker.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0017\u001a3\u0010\t\u001a\u00020\b*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\u000e\u001a\u00020\b*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0010\u001a\u00020\b*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000f\u001a\u001b\u0010\u0011\u001a\u00020\b*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000f\u001a9\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a/\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001b\u0010 \u001a\u00020\u0006*\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u0012H\u0002¢\u0006\u0004\b \u0010!\"0\u0010*\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001b8G@GX\u0087\u000e¢\u0006\u0018\n\u0004\b\u001f\u0010#\u0012\u0004\b(\u0010)\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'\"0\u0010/\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001b8G@GX\u0087\u000e¢\u0006\u0018\n\u0004\b+\u0010#\u0012\u0004\b.\u0010)\u001a\u0004\b,\u0010%\"\u0004\b-\u0010'*\u0018\b\u0002\u00100\"\b\u0012\u0004\u0012\u00020\u00120\u00002\b\u0012\u0004\u0012\u00020\u00120\u0000*\f\b\u0002\u00101\"\u00020\u00122\u00020\u0012¨\u00062"}, m122960d2 = {"", "Ln1/a;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "time", "", "dataPoint", "", "j", "([Ln1/a;IJF)V", "Ln1/d;", "Lm1/x;", "event", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ln1/d;Lm1/x;)V", "d", "e", "", "x", "y", "sampleCount", "degree", "coefficients", "i", "([F[FII[F)[F", "dataPoints", "", "isDataDifferential", PhoneLaunchActivity.TAG, "([F[FIZ)F", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "([F[F)F", "<set-?>", "Z", "getVelocityTrackerAddPointsFix", "()Z", "setVelocityTrackerAddPointsFix", "(Z)V", "getVelocityTrackerAddPointsFix$annotations", "()V", "VelocityTrackerAddPointsFix", "b", "h", "setVelocityTrackerStrategyUseImpulse", "getVelocityTrackerStrategyUseImpulse$annotations", "VelocityTrackerStrategyUseImpulse", "Matrix", "Vector", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n1.e */
/* loaded from: classes.dex */
public final class C53536e {

    /* renamed from: a */
    public static boolean f214399a = true;

    /* renamed from: b */
    public static boolean f214400b;

    /* renamed from: c */
    public static final void m167766c(@NotNull C53535d c53535d, @NotNull PointerInputChange pointerInputChange) {
        if (f214399a) {
            m167768e(c53535d, pointerInputChange);
        } else {
            m167767d(c53535d, pointerInputChange);
        }
    }

    /* renamed from: d */
    public static final void m167767d(C53535d c53535d, PointerInputChange pointerInputChange) {
        if (C45870n.m144488b(pointerInputChange)) {
            c53535d.m167762g(pointerInputChange.getPosition());
            c53535d.m167761f();
        }
        long previousPosition = pointerInputChange.getPreviousPosition();
        List<HistoricalChange> listM144573e = pointerInputChange.m144573e();
        int size = listM144573e.size();
        int i14 = 0;
        while (i14 < size) {
            HistoricalChange historicalChange = listM144573e.get(i14);
            long jM61900q = C21061g.m61900q(historicalChange.getPosition(), previousPosition);
            long position = historicalChange.getPosition();
            c53535d.m167762g(C21061g.m61901r(c53535d.getCurrentPointerPositionAccumulator(), jM61900q));
            c53535d.m167756a(historicalChange.getUptimeMillis(), c53535d.getCurrentPointerPositionAccumulator());
            i14++;
            previousPosition = position;
        }
        c53535d.m167762g(C21061g.m61901r(c53535d.getCurrentPointerPositionAccumulator(), C21061g.m61900q(pointerInputChange.getPosition(), previousPosition)));
        c53535d.m167756a(pointerInputChange.getUptimeMillis(), c53535d.getCurrentPointerPositionAccumulator());
    }

    /* renamed from: e */
    public static final void m167768e(C53535d c53535d, PointerInputChange pointerInputChange) {
        if (C45870n.m144488b(pointerInputChange)) {
            c53535d.m167761f();
        }
        if (!C45870n.m144490d(pointerInputChange)) {
            List<HistoricalChange> listM144573e = pointerInputChange.m144573e();
            int size = listM144573e.size();
            for (int i14 = 0; i14 < size; i14++) {
                HistoricalChange historicalChange = listM144573e.get(i14);
                c53535d.m167756a(historicalChange.getUptimeMillis(), historicalChange.getOriginalEventPosition());
            }
            c53535d.m167756a(pointerInputChange.getUptimeMillis(), pointerInputChange.getOriginalEventPosition());
        }
        if (C45870n.m144490d(pointerInputChange) && pointerInputChange.getUptimeMillis() - c53535d.getLastMoveEventTimeStamp() > 40) {
            c53535d.m167761f();
        }
        c53535d.m167763h(pointerInputChange.getUptimeMillis());
    }

    /* renamed from: f */
    public static final float m167769f(float[] fArr, float[] fArr2, int i14, boolean z14) {
        int i15 = i14 - 1;
        float f14 = fArr2[i15];
        float fSignum = 0.0f;
        int i16 = i15;
        while (i16 > 0) {
            int i17 = i16 - 1;
            float f15 = fArr2[i17];
            if (f14 != f15) {
                float f16 = (z14 ? -fArr[i17] : fArr[i16] - fArr[i17]) / (f14 - f15);
                fSignum += (f16 - (Math.signum(fSignum) * ((float) Math.sqrt(2 * Math.abs(fSignum))))) * Math.abs(f16);
                if (i16 == i15) {
                    fSignum *= 0.5f;
                }
            }
            i16--;
            f14 = f15;
        }
        return Math.signum(fSignum) * ((float) Math.sqrt(2 * Math.abs(fSignum)));
    }

    /* renamed from: g */
    public static final float m167770g(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f14 = 0.0f;
        for (int i14 = 0; i14 < length; i14++) {
            f14 += fArr[i14] * fArr2[i14];
        }
        return f14;
    }

    /* renamed from: h */
    public static final boolean m167771h() {
        return f214400b;
    }

    @NotNull
    /* renamed from: i */
    public static final float[] m167772i(@NotNull float[] fArr, @NotNull float[] fArr2, int i14, int i15, @NotNull float[] fArr3) {
        int i16 = i15;
        if (i16 < 1) {
            C56809a.m177182a("The degree must be at positive integer");
        }
        if (i14 == 0) {
            C56809a.m177182a("At least one point must be provided");
        }
        if (i16 >= i14) {
            i16 = i14 - 1;
        }
        int i17 = i16 + 1;
        float[][] fArr4 = new float[i17][];
        for (int i18 = 0; i18 < i17; i18++) {
            fArr4[i18] = new float[i14];
        }
        for (int i19 = 0; i19 < i14; i19++) {
            fArr4[0][i19] = 1.0f;
            for (int i24 = 1; i24 < i17; i24++) {
                fArr4[i24][i19] = fArr4[i24 - 1][i19] * fArr[i19];
            }
        }
        float[][] fArr5 = new float[i17][];
        for (int i25 = 0; i25 < i17; i25++) {
            fArr5[i25] = new float[i14];
        }
        float[][] fArr6 = new float[i17][];
        for (int i26 = 0; i26 < i17; i26++) {
            fArr6[i26] = new float[i17];
        }
        int i27 = 0;
        while (i27 < i17) {
            float[] fArr7 = fArr5[i27];
            ArraysKt___ArraysJvmKt.m123151i(fArr4[i27], fArr7, 0, 0, i14);
            for (int i28 = 0; i28 < i27; i28++) {
                float[] fArr8 = fArr5[i28];
                float fM167770g = m167770g(fArr7, fArr8);
                for (int i29 = 0; i29 < i14; i29++) {
                    fArr7[i29] = fArr7[i29] - (fArr8[i29] * fM167770g);
                }
            }
            float fSqrt = (float) Math.sqrt(m167770g(fArr7, fArr7));
            if (fSqrt < 1.0E-6f) {
                fSqrt = 1.0E-6f;
            }
            float f14 = 1.0f / fSqrt;
            for (int i34 = 0; i34 < i14; i34++) {
                fArr7[i34] = fArr7[i34] * f14;
            }
            float[] fArr9 = fArr6[i27];
            int i35 = 0;
            while (i35 < i17) {
                fArr9[i35] = i35 < i27 ? 0.0f : m167770g(fArr7, fArr4[i35]);
                i35++;
            }
            i27++;
        }
        for (int i36 = i16; -1 < i36; i36--) {
            float fM167770g2 = m167770g(fArr5[i36], fArr2);
            float[] fArr10 = fArr6[i36];
            int i37 = i36 + 1;
            if (i37 <= i16) {
                int i38 = i16;
                while (true) {
                    fM167770g2 -= fArr10[i38] * fArr3[i38];
                    if (i38 != i37) {
                        i38--;
                    }
                }
            }
            fArr3[i36] = fM167770g2 / fArr10[i36];
        }
        return fArr3;
    }

    /* renamed from: j */
    public static final void m167773j(DataPointAtTime[] dataPointAtTimeArr, int i14, long j14, float f14) {
        DataPointAtTime dataPointAtTime = dataPointAtTimeArr[i14];
        if (dataPointAtTime == null) {
            dataPointAtTimeArr[i14] = new DataPointAtTime(j14, f14);
        } else {
            dataPointAtTime.m167738d(j14);
            dataPointAtTime.m167737c(f14);
        }
    }
}
