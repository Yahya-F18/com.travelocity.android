package p436n1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p461o1.C56809a;

/* compiled from: VelocityTracker.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u0001\rB\u001d\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001fR\u0014\u0010!\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010 R\u001c\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010$R\u0016\u0010&\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010 R\u0014\u0010)\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(R\u0014\u0010-\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010(¨\u0006."}, m122960d2 = {"Ln1/c;", "", "", "isDataDifferential", "Ln1/c$a;", "strategy", "<init>", "(ZLn1/c$a;)V", "", "timeMillis", "", "dataPoint", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JF)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()F", "maximumVelocity", "d", "(F)F", "e", "()V", "", "dataPoints", "time", "", "sampleCount", "b", "([F[FI)F", "Z", "()Z", "Ln1/c$a;", "I", "minSampleSize", "", "Ln1/a;", "[Ln1/a;", "samples", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, PhoneLaunchActivity.TAG, "[F", "reusableDataPointsArray", "g", "reusableTimeArray", "h", "reusableVelocityCoefficients", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n1.c */
/* loaded from: classes.dex */
public final class C53534c {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean isDataDifferential;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final a strategy;

    /* renamed from: c, reason: from kotlin metadata */
    public final int minSampleSize;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final DataPointAtTime[] samples;

    /* renamed from: e, reason: from kotlin metadata */
    public int index;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final float[] reusableDataPointsArray;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final float[] reusableTimeArray;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final float[] reusableVelocityCoefficients;

    /* compiled from: VelocityTracker.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Ln1/c$a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: n1.c$a */
    public enum a {
        Lsq2,
        Impulse
    }

    /* compiled from: VelocityTracker.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: n1.c$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f214393a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.Impulse.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.Lsq2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f214393a = iArr;
        }
    }

    public C53534c(boolean z14, @NotNull a aVar) {
        this.isDataDifferential = z14;
        this.strategy = aVar;
        if (z14 && aVar.equals(a.Lsq2)) {
            throw new IllegalStateException("Lsq2 not (yet) supported for differential axes");
        }
        int i14 = b.f214393a[aVar.ordinal()];
        int i15 = 2;
        if (i14 != 1) {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i15 = 3;
        }
        this.minSampleSize = i15;
        this.samples = new DataPointAtTime[20];
        this.reusableDataPointsArray = new float[20];
        this.reusableTimeArray = new float[20];
        this.reusableVelocityCoefficients = new float[3];
    }

    /* renamed from: a */
    public final void m167750a(long timeMillis, float dataPoint) {
        int i14 = (this.index + 1) % 20;
        this.index = i14;
        C53536e.m167773j(this.samples, i14, timeMillis, dataPoint);
    }

    /* renamed from: b */
    public final float m167751b(float[] dataPoints, float[] time, int sampleCount) {
        try {
            return C53536e.m167772i(time, dataPoints, sampleCount, 2, this.reusableVelocityCoefficients)[1];
        } catch (IllegalArgumentException unused) {
            return 0.0f;
        }
    }

    /* renamed from: c */
    public final float m167752c() {
        float fM167769f;
        float[] fArr = this.reusableDataPointsArray;
        float[] fArr2 = this.reusableTimeArray;
        int i14 = this.index;
        DataPointAtTime dataPointAtTime = this.samples[i14];
        if (dataPointAtTime == null) {
            return 0.0f;
        }
        int i15 = 0;
        DataPointAtTime dataPointAtTime2 = dataPointAtTime;
        while (true) {
            DataPointAtTime dataPointAtTime3 = this.samples[i14];
            if (dataPointAtTime3 == null) {
                break;
            }
            float time = dataPointAtTime.getTime() - dataPointAtTime3.getTime();
            float fAbs = Math.abs(dataPointAtTime3.getTime() - dataPointAtTime2.getTime());
            DataPointAtTime dataPointAtTime4 = (this.strategy == a.Lsq2 || this.isDataDifferential) ? dataPointAtTime3 : dataPointAtTime;
            if (time > 100.0f || fAbs > 40.0f) {
                break;
            }
            fArr[i15] = dataPointAtTime3.getDataPoint();
            fArr2[i15] = -time;
            if (i14 == 0) {
                i14 = 20;
            }
            i14--;
            i15++;
            if (i15 >= 20) {
                break;
            }
            dataPointAtTime2 = dataPointAtTime4;
        }
        if (i15 < this.minSampleSize) {
            return 0.0f;
        }
        int i16 = b.f214393a[this.strategy.ordinal()];
        if (i16 == 1) {
            fM167769f = C53536e.m167769f(fArr, fArr2, i15, this.isDataDifferential);
        } else {
            if (i16 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            fM167769f = m167751b(fArr, fArr2, i15);
        }
        return fM167769f * 1000;
    }

    /* renamed from: d */
    public final float m167753d(float maximumVelocity) {
        if (!(maximumVelocity > 0.0f)) {
            C56809a.m177183b("maximumVelocity should be a positive value. You specified=" + maximumVelocity);
        }
        float fM167752c = m167752c();
        if (fM167752c == 0.0f || Float.isNaN(fM167752c)) {
            return 0.0f;
        }
        return fM167752c > 0.0f ? C41123b.m123973k(fM167752c, maximumVelocity) : C41123b.m123968f(fM167752c, -maximumVelocity);
    }

    /* renamed from: e */
    public final void m167754e() {
        ArraysKt___ArraysJvmKt.m123168z(this.samples, null, 0, 0, 6, null);
        this.index = 0;
    }

    public /* synthetic */ C53534c(boolean z14, a aVar, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? a.Lsq2 : aVar);
    }
}
