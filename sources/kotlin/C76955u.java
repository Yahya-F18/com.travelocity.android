package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ArcSpline.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00172\u00020\u0001:\u0002\u000e\u0010B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u000fR \u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015¨\u0006\u0018"}, m122960d2 = {"Lv/u;", "", "", "arcModes", "", "timePoints", "", "y", "<init>", "([I[F[[F)V", "", "time", Defaults.ABLY_VERSION_PARAM, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F[F)V", "b", "Lv/u$a;", "[[Lv/u$a;", "arcs", "", "Z", "isExtrapolate", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.u */
/* loaded from: classes.dex */
public final class C76955u {

    /* renamed from: d */
    public static final int f312353d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final a[][] arcs;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean isExtrapolate = true;

    /* compiled from: ArcSpline.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0010\u0014\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u0000 82\u00020\u0001:\u0001\u001fBA\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0012J\r\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u0012J\r\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u0012J\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u0017J/\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b#\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010 R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010 R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010 R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010 R\u0016\u0010$\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010 R\u0016\u0010%\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010 R\u0016\u0010&\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010 R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010(R\u0014\u0010*\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010 R\u0014\u0010+\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010,\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010 R\u0014\u0010.\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010 R\u0014\u0010/\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010 R\u0014\u00100\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010 R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0017\u00107\u001a\u0002018\u0006¢\u0006\f\n\u0004\b5\u00103\u001a\u0004\b-\u00106¨\u00069"}, m122960d2 = {"Lv/u$a;", "", "", "mode", "", "time1", "time2", "x1", "y1", "x2", "y2", "<init>", "(IFFFFFF)V", "time", "", "p", "(F)V", PhoneLaunchActivity.TAG, "()F", "g", "d", "e", "j", "(F)F", "k", "h", "i", Defaults.ABLY_VERSION_PARAM, "o", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(FFFF)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "l", "b", "m", "arcDistance", "tmpSinAngle", "tmpCosAngle", "", "[F", "lut", "oneOverDeltaTime", "ellipseA", "ellipseB", "n", "ellipseCenterX", "ellipseCenterY", "arcVelocity", "", "q", "Z", "isVertical", "r", "()Z", "isLinear", "s", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: v.u$a */
    public static final class a {

        /* renamed from: s, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: t */
        public static final int f312357t = 8;

        /* renamed from: u */
        public static float[] f312358u;

        /* renamed from: a, reason: from kotlin metadata */
        public final float time1;

        /* renamed from: b, reason: from kotlin metadata */
        public final float time2;

        /* renamed from: c, reason: from kotlin metadata */
        public final float x1;

        /* renamed from: d, reason: from kotlin metadata */
        public final float y1;

        /* renamed from: e, reason: from kotlin metadata */
        public final float x2;

        /* renamed from: f, reason: from kotlin metadata */
        public final float y2;

        /* renamed from: g, reason: from kotlin metadata */
        public float arcDistance;

        /* renamed from: h, reason: from kotlin metadata */
        public float tmpSinAngle;

        /* renamed from: i, reason: from kotlin metadata */
        public float tmpCosAngle;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final float[] lut;

        /* renamed from: k, reason: from kotlin metadata */
        public final float oneOverDeltaTime;

        /* renamed from: l, reason: from kotlin metadata */
        public final float ellipseA;

        /* renamed from: m, reason: from kotlin metadata */
        public final float ellipseB;

        /* renamed from: n, reason: from kotlin metadata */
        public final float ellipseCenterX;

        /* renamed from: o, reason: from kotlin metadata */
        public final float ellipseCenterY;

        /* renamed from: p, reason: from kotlin metadata */
        public final float arcVelocity;

        /* renamed from: q, reason: from kotlin metadata */
        public final boolean isVertical;

        /* renamed from: r, reason: from kotlin metadata */
        public final boolean isLinear;

        /* compiled from: ArcSpline.kt */
        @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lv/u$a$a;", "", "<init>", "()V", "", "b", "()[F", "ourPercent", "", "Epsilon", "F", "_ourPercent", "[F", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: v.u$a$a, reason: collision with other inner class name and from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: b */
            public final float[] m241145b() {
                if (a.f312358u != null) {
                    float[] fArr = a.f312358u;
                    Intrinsics.m123812g(fArr);
                    return fArr;
                }
                a.f312358u = new float[91];
                float[] fArr2 = a.f312358u;
                Intrinsics.m123812g(fArr2);
                return fArr2;
            }

            public Companion() {
            }
        }

        public a(int i14, float f14, float f15, float f16, float f17, float f18, float f19) {
            this.time1 = f14;
            this.time2 = f15;
            this.x1 = f16;
            this.y1 = f17;
            this.x2 = f18;
            this.y2 = f19;
            float f24 = f18 - f16;
            float f25 = f19 - f17;
            boolean z14 = true;
            boolean z15 = i14 == 1 || (i14 == 4 ? f25 > 0.0f : !(i14 != 5 || f25 >= 0.0f));
            this.isVertical = z15;
            float f26 = 1 / (f15 - f14);
            this.oneOverDeltaTime = f26;
            boolean z16 = 3 == i14;
            if (z16 || Math.abs(f24) < 0.001f || Math.abs(f25) < 0.001f) {
                float fHypot = (float) Math.hypot(f25, f24);
                this.arcDistance = fHypot;
                this.arcVelocity = fHypot * f26;
                this.ellipseCenterX = f24 / (f15 - f14);
                this.ellipseCenterY = f25 / (f15 - f14);
                this.lut = new float[101];
                this.ellipseA = Float.NaN;
                this.ellipseB = Float.NaN;
            } else {
                this.lut = new float[101];
                this.ellipseA = f24 * (z15 ? -1 : 1);
                this.ellipseB = f25 * (z15 ? 1 : -1);
                this.ellipseCenterX = z15 ? f18 : f16;
                this.ellipseCenterY = z15 ? f17 : f19;
                m241130c(f16, f17, f18, f19);
                this.arcVelocity = this.arcDistance * f26;
                z14 = z16;
            }
            this.isLinear = z14;
        }

        /* renamed from: c */
        public final void m241130c(float x14, float y14, float x24, float y24) {
            float f14 = x24 - x14;
            float f15 = y14 - y24;
            int length = INSTANCE.m241145b().length;
            float fHypot = 0.0f;
            float f16 = 0.0f;
            float f17 = 0.0f;
            int i14 = 0;
            while (i14 < length) {
                Companion companion = INSTANCE;
                double radians = (float) Math.toRadians((i14 * 90.0d) / (companion.m241145b().length - 1));
                float fSin = ((float) Math.sin(radians)) * f14;
                float fCos = ((float) Math.cos(radians)) * f15;
                if (i14 > 0) {
                    fHypot += (float) Math.hypot(fSin - f16, fCos - f17);
                    companion.m241145b()[i14] = fHypot;
                }
                i14++;
                f17 = fCos;
                f16 = fSin;
            }
            this.arcDistance = fHypot;
            int length2 = INSTANCE.m241145b().length;
            for (int i15 = 0; i15 < length2; i15++) {
                float[] fArrM241145b = INSTANCE.m241145b();
                fArrM241145b[i15] = fArrM241145b[i15] / fHypot;
            }
            int length3 = this.lut.length;
            for (int i16 = 0; i16 < length3; i16++) {
                float length4 = i16 / (this.lut.length - 1);
                Companion companion2 = INSTANCE;
                int iM123148f = ArraysKt___ArraysJvmKt.m123148f(companion2.m241145b(), length4, 0, 0, 6, null);
                if (iM123148f >= 0) {
                    this.lut[i16] = iM123148f / (companion2.m241145b().length - 1);
                } else if (iM123148f == -1) {
                    this.lut[i16] = 0.0f;
                } else {
                    int i17 = -iM123148f;
                    int i18 = i17 - 2;
                    this.lut[i16] = (i18 + ((length4 - companion2.m241145b()[i18]) / (companion2.m241145b()[i17 - 1] - companion2.m241145b()[i18]))) / (companion2.m241145b().length - 1);
                }
            }
        }

        /* renamed from: d */
        public final float m241131d() {
            float f14 = this.ellipseA * this.tmpCosAngle;
            float fHypot = this.arcVelocity / ((float) Math.hypot(f14, (-this.ellipseB) * this.tmpSinAngle));
            return this.isVertical ? (-f14) * fHypot : f14 * fHypot;
        }

        /* renamed from: e */
        public final float m241132e() {
            float f14 = this.ellipseA * this.tmpCosAngle;
            float f15 = (-this.ellipseB) * this.tmpSinAngle;
            float fHypot = this.arcVelocity / ((float) Math.hypot(f14, f15));
            return this.isVertical ? (-f15) * fHypot : f15 * fHypot;
        }

        /* renamed from: f */
        public final float m241133f() {
            return this.ellipseCenterX + (this.ellipseA * this.tmpSinAngle);
        }

        /* renamed from: g */
        public final float m241134g() {
            return this.ellipseCenterY + (this.ellipseB * this.tmpCosAngle);
        }

        /* renamed from: h, reason: from getter */
        public final float getEllipseCenterX() {
            return this.ellipseCenterX;
        }

        /* renamed from: i, reason: from getter */
        public final float getEllipseCenterY() {
            return this.ellipseCenterY;
        }

        /* renamed from: j */
        public final float m241137j(float time) {
            float f14 = (time - this.time1) * this.oneOverDeltaTime;
            float f15 = this.x1;
            return f15 + (f14 * (this.x2 - f15));
        }

        /* renamed from: k */
        public final float m241138k(float time) {
            float f14 = (time - this.time1) * this.oneOverDeltaTime;
            float f15 = this.y1;
            return f15 + (f14 * (this.y2 - f15));
        }

        /* renamed from: l, reason: from getter */
        public final float getTime1() {
            return this.time1;
        }

        /* renamed from: m, reason: from getter */
        public final float getTime2() {
            return this.time2;
        }

        /* renamed from: n, reason: from getter */
        public final boolean getIsLinear() {
            return this.isLinear;
        }

        /* renamed from: o */
        public final float m241142o(float v14) {
            if (v14 <= 0.0f) {
                return 0.0f;
            }
            if (v14 >= 1.0f) {
                return 1.0f;
            }
            float[] fArr = this.lut;
            float length = v14 * (fArr.length - 1);
            int i14 = (int) length;
            float f14 = length - i14;
            float f15 = fArr[i14];
            return f15 + (f14 * (fArr[i14 + 1] - f15));
        }

        /* renamed from: p */
        public final void m241143p(float time) {
            double dM241142o = m241142o((this.isVertical ? this.time2 - time : time - this.time1) * this.oneOverDeltaTime) * 1.5707964f;
            this.tmpSinAngle = (float) Math.sin(dM241142o);
            this.tmpCosAngle = (float) Math.cos(dM241142o);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0028 A[PHI: r10
  0x0028: PHI (r10v1 int) = (r10v0 int), (r10v5 int), (r10v6 int) binds: [B:5:0x0018, B:10:0x0021, B:12:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C76955u(@org.jetbrains.annotations.NotNull int[] r21, @org.jetbrains.annotations.NotNull float[] r22, @org.jetbrains.annotations.NotNull float[][] r23) {
        /*
            r20 = this;
            r0 = r20
            r1 = r22
            r0.<init>()
            r2 = 1
            r0.isExtrapolate = r2
            int r3 = r1.length
            int r3 = r3 - r2
            v.u$a[][] r4 = new kotlin.C76955u.a[r3][]
            r5 = 0
            r7 = r2
            r8 = r7
            r6 = r5
        L12:
            if (r6 >= r3) goto L6b
            r9 = r21[r6]
            r10 = 3
            r11 = 2
            if (r9 == 0) goto L28
            if (r9 == r2) goto L31
            if (r9 == r11) goto L2f
            if (r9 == r10) goto L2a
            r10 = 4
            if (r9 == r10) goto L28
            r10 = 5
            if (r9 == r10) goto L28
            r13 = r8
            goto L33
        L28:
            r13 = r10
            goto L33
        L2a:
            if (r7 != r2) goto L31
            goto L2f
        L2d:
            r13 = r7
            goto L33
        L2f:
            r7 = r11
            goto L2d
        L31:
            r7 = r2
            goto L2d
        L33:
            r8 = r23[r6]
            int r9 = r8.length
            int r9 = r9 / r11
            int r8 = r8.length
            int r8 = r8 % r11
            int r9 = r9 + r8
            v.u$a[] r8 = new kotlin.C76955u.a[r9]
            r10 = r5
        L3d:
            if (r10 >= r9) goto L65
            int r11 = r10 * 2
            v.u$a r12 = new v.u$a
            r14 = r1[r6]
            int r15 = r6 + 1
            r16 = r15
            r15 = r1[r16]
            r17 = r23[r6]
            r18 = r16
            r16 = r17[r11]
            int r19 = r11 + 1
            r17 = r17[r19]
            r18 = r23[r18]
            r11 = r18[r11]
            r19 = r18[r19]
            r18 = r11
            r12.<init>(r13, r14, r15, r16, r17, r18, r19)
            r8[r10] = r12
            int r10 = r10 + 1
            goto L3d
        L65:
            r4[r6] = r8
            int r6 = r6 + 1
            r8 = r13
            goto L12
        L6b:
            r0.arcs = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C76955u.<init>(int[], float[], float[][]):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0022, code lost:
    
        if (r9 > r0[r0.length - 1][0].getTime2()) goto L8;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m241126a(float r9, @org.jetbrains.annotations.NotNull float[] r10) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C76955u.m241126a(float, float[]):void");
    }

    /* renamed from: b */
    public final void m241127b(float time, @NotNull float[] v14) {
        if (time < this.arcs[0][0].getTime1()) {
            time = this.arcs[0][0].getTime1();
        } else {
            a[][] aVarArr = this.arcs;
            if (time > aVarArr[aVarArr.length - 1][0].getTime2()) {
                a[][] aVarArr2 = this.arcs;
                time = aVarArr2[aVarArr2.length - 1][0].getTime2();
            }
        }
        int length = this.arcs.length;
        boolean z14 = false;
        for (int i14 = 0; i14 < length; i14++) {
            int i15 = 0;
            int i16 = 0;
            while (i15 < v14.length) {
                if (time <= this.arcs[i14][i16].getTime2()) {
                    if (this.arcs[i14][i16].getIsLinear()) {
                        v14[i15] = this.arcs[i14][i16].getEllipseCenterX();
                        v14[i15 + 1] = this.arcs[i14][i16].getEllipseCenterY();
                    } else {
                        this.arcs[i14][i16].m241143p(time);
                        v14[i15] = this.arcs[i14][i16].m241131d();
                        v14[i15 + 1] = this.arcs[i14][i16].m241132e();
                    }
                    z14 = true;
                }
                i15 += 2;
                i16++;
            }
            if (z14) {
                return;
            }
        }
    }
}
