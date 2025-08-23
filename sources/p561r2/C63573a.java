package p561r2;

import com.expedia.p125lx.common.MapConstants;
import java.util.Arrays;

/* compiled from: ArcCurveFit.java */
/* renamed from: r2.a */
/* loaded from: classes.dex */
public class C63573a extends AbstractC63574b {

    /* renamed from: a */
    public final double[] f253600a;

    /* renamed from: b */
    public a[] f253601b;

    /* renamed from: c */
    public boolean f253602c = true;

    /* compiled from: ArcCurveFit.java */
    /* renamed from: r2.a$a */
    public static class a {

        /* renamed from: s */
        public static double[] f253603s = new double[91];

        /* renamed from: a */
        public double[] f253604a;

        /* renamed from: b */
        public double f253605b;

        /* renamed from: c */
        public double f253606c;

        /* renamed from: d */
        public double f253607d;

        /* renamed from: e */
        public double f253608e;

        /* renamed from: f */
        public double f253609f;

        /* renamed from: g */
        public double f253610g;

        /* renamed from: h */
        public double f253611h;

        /* renamed from: i */
        public double f253612i;

        /* renamed from: j */
        public double f253613j;

        /* renamed from: k */
        public double f253614k;

        /* renamed from: l */
        public double f253615l;

        /* renamed from: m */
        public double f253616m;

        /* renamed from: n */
        public double f253617n;

        /* renamed from: o */
        public double f253618o;

        /* renamed from: p */
        public double f253619p;

        /* renamed from: q */
        public boolean f253620q;

        /* renamed from: r */
        public boolean f253621r;

        public a(int i14, double d14, double d15, double d16, double d17, double d18, double d19) {
            this.f253621r = false;
            this.f253620q = i14 == 1;
            this.f253606c = d14;
            this.f253607d = d15;
            this.f253612i = 1.0d / (d15 - d14);
            if (3 == i14) {
                this.f253621r = true;
            }
            double d24 = d18 - d16;
            double d25 = d19 - d17;
            if (!this.f253621r && Math.abs(d24) >= 0.001d && Math.abs(d25) >= 0.001d) {
                this.f253604a = new double[101];
                boolean z14 = this.f253620q;
                this.f253613j = d24 * (z14 ? -1 : 1);
                this.f253614k = d25 * (z14 ? 1 : -1);
                this.f253615l = z14 ? d18 : d16;
                this.f253616m = z14 ? d17 : d19;
                m197954a(d16, d17, d18, d19);
                this.f253617n = this.f253605b * this.f253612i;
                return;
            }
            this.f253621r = true;
            this.f253608e = d16;
            this.f253609f = d18;
            this.f253610g = d17;
            this.f253611h = d19;
            double dHypot = Math.hypot(d25, d24);
            this.f253605b = dHypot;
            this.f253617n = dHypot * this.f253612i;
            double d26 = this.f253607d;
            double d27 = this.f253606c;
            this.f253615l = d24 / (d26 - d27);
            this.f253616m = d25 / (d26 - d27);
        }

        /* renamed from: a */
        public final void m197954a(double d14, double d15, double d16, double d17) {
            double d18 = d16 - d14;
            double d19 = d15 - d17;
            int i14 = 0;
            double dHypot = MapConstants.DEFAULT_COORDINATE;
            double d24 = MapConstants.DEFAULT_COORDINATE;
            double d25 = MapConstants.DEFAULT_COORDINATE;
            while (true) {
                if (i14 >= f253603s.length) {
                    break;
                }
                int i15 = i14;
                double radians = Math.toRadians((i14 * 90.0d) / (r15.length - 1));
                double dSin = Math.sin(radians) * d18;
                double dCos = Math.cos(radians) * d19;
                if (i15 > 0) {
                    dHypot += Math.hypot(dSin - d24, dCos - d25);
                    f253603s[i15] = dHypot;
                }
                i14 = i15 + 1;
                d24 = dSin;
                d25 = dCos;
            }
            this.f253605b = dHypot;
            int i16 = 0;
            while (true) {
                double[] dArr = f253603s;
                if (i16 >= dArr.length) {
                    break;
                }
                dArr[i16] = dArr[i16] / dHypot;
                i16++;
            }
            int i17 = 0;
            while (true) {
                if (i17 >= this.f253604a.length) {
                    return;
                }
                double length = i17 / (r1.length - 1);
                int iBinarySearch = Arrays.binarySearch(f253603s, length);
                if (iBinarySearch >= 0) {
                    this.f253604a[i17] = iBinarySearch / (f253603s.length - 1);
                } else if (iBinarySearch == -1) {
                    this.f253604a[i17] = 0.0d;
                } else {
                    int i18 = -iBinarySearch;
                    int i19 = i18 - 2;
                    double[] dArr2 = f253603s;
                    double d26 = dArr2[i19];
                    this.f253604a[i17] = (i19 + ((length - d26) / (dArr2[i18 - 1] - d26))) / (dArr2.length - 1);
                }
                i17++;
            }
        }

        /* renamed from: b */
        public double m197955b() {
            double d14 = this.f253613j * this.f253619p;
            double dHypot = this.f253617n / Math.hypot(d14, (-this.f253614k) * this.f253618o);
            return this.f253620q ? (-d14) * dHypot : d14 * dHypot;
        }

        /* renamed from: c */
        public double m197956c() {
            double d14 = this.f253613j * this.f253619p;
            double d15 = (-this.f253614k) * this.f253618o;
            double dHypot = this.f253617n / Math.hypot(d14, d15);
            return this.f253620q ? (-d15) * dHypot : d15 * dHypot;
        }

        /* renamed from: d */
        public double m197957d(double d14) {
            return this.f253615l;
        }

        /* renamed from: e */
        public double m197958e(double d14) {
            return this.f253616m;
        }

        /* renamed from: f */
        public double m197959f(double d14) {
            double d15 = (d14 - this.f253606c) * this.f253612i;
            double d16 = this.f253608e;
            return d16 + (d15 * (this.f253609f - d16));
        }

        /* renamed from: g */
        public double m197960g(double d14) {
            double d15 = (d14 - this.f253606c) * this.f253612i;
            double d16 = this.f253610g;
            return d16 + (d15 * (this.f253611h - d16));
        }

        /* renamed from: h */
        public double m197961h() {
            return this.f253615l + (this.f253613j * this.f253618o);
        }

        /* renamed from: i */
        public double m197962i() {
            return this.f253616m + (this.f253614k * this.f253619p);
        }

        /* renamed from: j */
        public double m197963j(double d14) {
            if (d14 <= MapConstants.DEFAULT_COORDINATE) {
                return MapConstants.DEFAULT_COORDINATE;
            }
            if (d14 >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.f253604a;
            double length = d14 * (dArr.length - 1);
            int i14 = (int) length;
            double d15 = length - i14;
            double d16 = dArr[i14];
            return d16 + (d15 * (dArr[i14 + 1] - d16));
        }

        /* renamed from: k */
        public void m197964k(double d14) {
            double dM197963j = m197963j((this.f253620q ? this.f253607d - d14 : d14 - this.f253606c) * this.f253612i) * 1.5707963267948966d;
            this.f253618o = Math.sin(dM197963j);
            this.f253619p = Math.cos(dM197963j);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C63573a(int[] r23, double[] r24, double[][] r25) {
        /*
            r22 = this;
            r0 = r22
            r1 = r24
            r0.<init>()
            r2 = 1
            r0.f253602c = r2
            r0.f253600a = r1
            int r3 = r1.length
            int r3 = r3 - r2
            r2.a$a[] r3 = new p561r2.C63573a.a[r3]
            r0.f253601b = r3
            r3 = 0
            r5 = r2
            r6 = r5
            r4 = r3
        L16:
            r2.a$a[] r7 = r0.f253601b
            int r8 = r7.length
            if (r4 >= r8) goto L52
            r8 = r23[r4]
            r9 = 3
            if (r8 == 0) goto L32
            if (r8 == r2) goto L30
            r10 = 2
            if (r8 == r10) goto L2e
            if (r8 == r9) goto L29
            r9 = r6
            goto L32
        L29:
            if (r5 != r2) goto L30
            goto L2e
        L2c:
            r9 = r5
            goto L32
        L2e:
            r5 = r10
            goto L2c
        L30:
            r5 = r2
            goto L2c
        L32:
            r2.a$a r8 = new r2.a$a
            r10 = r1[r4]
            int r6 = r4 + 1
            r12 = r1[r6]
            r14 = r25[r4]
            r16 = r14
            r14 = r16[r3]
            r16 = r16[r2]
            r18 = r25[r6]
            r20 = r18
            r18 = r20[r3]
            r20 = r20[r2]
            r8.<init>(r9, r10, r12, r14, r16, r18, r20)
            r7[r4] = r8
            r4 = r6
            r6 = r9
            goto L16
        L52:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p561r2.C63573a.<init>(int[], double[], double[][]):void");
    }

    @Override // p561r2.AbstractC63574b
    /* renamed from: c */
    public double mo197949c(double d14, int i14) {
        double dM197960g;
        double dM197958e;
        double dM197962i;
        double dM197956c;
        double dM197960g2;
        double dM197958e2;
        int i15 = 0;
        if (this.f253602c) {
            a[] aVarArr = this.f253601b;
            a aVar = aVarArr[0];
            double d15 = aVar.f253606c;
            if (d14 < d15) {
                double d16 = d14 - d15;
                if (aVar.f253621r) {
                    if (i14 == 0) {
                        dM197960g2 = aVar.m197959f(d15);
                        dM197958e2 = this.f253601b[0].m197957d(d15);
                    } else {
                        dM197960g2 = aVar.m197960g(d15);
                        dM197958e2 = this.f253601b[0].m197958e(d15);
                    }
                    return dM197960g2 + (d16 * dM197958e2);
                }
                aVar.m197964k(d15);
                if (i14 == 0) {
                    dM197962i = this.f253601b[0].m197961h();
                    dM197956c = this.f253601b[0].m197955b();
                } else {
                    dM197962i = this.f253601b[0].m197962i();
                    dM197956c = this.f253601b[0].m197956c();
                }
                return dM197962i + (d16 * dM197956c);
            }
            if (d14 > aVarArr[aVarArr.length - 1].f253607d) {
                double d17 = aVarArr[aVarArr.length - 1].f253607d;
                double d18 = d14 - d17;
                int length = aVarArr.length - 1;
                if (i14 == 0) {
                    dM197960g = aVarArr[length].m197959f(d17);
                    dM197958e = this.f253601b[length].m197957d(d17);
                } else {
                    dM197960g = aVarArr[length].m197960g(d17);
                    dM197958e = this.f253601b[length].m197958e(d17);
                }
                return dM197960g + (d18 * dM197958e);
            }
        } else {
            a[] aVarArr2 = this.f253601b;
            double d19 = aVarArr2[0].f253606c;
            if (d14 < d19) {
                d14 = d19;
            } else if (d14 > aVarArr2[aVarArr2.length - 1].f253607d) {
                d14 = aVarArr2[aVarArr2.length - 1].f253607d;
            }
        }
        while (true) {
            a[] aVarArr3 = this.f253601b;
            if (i15 >= aVarArr3.length) {
                return Double.NaN;
            }
            a aVar2 = aVarArr3[i15];
            if (d14 <= aVar2.f253607d) {
                if (aVar2.f253621r) {
                    return i14 == 0 ? aVar2.m197959f(d14) : aVar2.m197960g(d14);
                }
                aVar2.m197964k(d14);
                return i14 == 0 ? this.f253601b[i15].m197961h() : this.f253601b[i15].m197962i();
            }
            i15++;
        }
    }

    @Override // p561r2.AbstractC63574b
    /* renamed from: d */
    public void mo197950d(double d14, double[] dArr) {
        if (this.f253602c) {
            a[] aVarArr = this.f253601b;
            a aVar = aVarArr[0];
            double d15 = aVar.f253606c;
            if (d14 < d15) {
                double d16 = d14 - d15;
                if (aVar.f253621r) {
                    dArr[0] = aVar.m197959f(d15) + (this.f253601b[0].m197957d(d15) * d16);
                    dArr[1] = this.f253601b[0].m197960g(d15) + (d16 * this.f253601b[0].m197958e(d15));
                    return;
                } else {
                    aVar.m197964k(d15);
                    dArr[0] = this.f253601b[0].m197961h() + (this.f253601b[0].m197955b() * d16);
                    dArr[1] = this.f253601b[0].m197962i() + (d16 * this.f253601b[0].m197956c());
                    return;
                }
            }
            if (d14 > aVarArr[aVarArr.length - 1].f253607d) {
                double d17 = aVarArr[aVarArr.length - 1].f253607d;
                double d18 = d14 - d17;
                int length = aVarArr.length - 1;
                a aVar2 = aVarArr[length];
                if (aVar2.f253621r) {
                    dArr[0] = aVar2.m197959f(d17) + (this.f253601b[length].m197957d(d17) * d18);
                    dArr[1] = this.f253601b[length].m197960g(d17) + (d18 * this.f253601b[length].m197958e(d17));
                    return;
                } else {
                    aVar2.m197964k(d14);
                    dArr[0] = this.f253601b[length].m197961h() + (this.f253601b[length].m197955b() * d18);
                    dArr[1] = this.f253601b[length].m197962i() + (d18 * this.f253601b[length].m197956c());
                    return;
                }
            }
        } else {
            a[] aVarArr2 = this.f253601b;
            double d19 = aVarArr2[0].f253606c;
            if (d14 < d19) {
                d14 = d19;
            }
            if (d14 > aVarArr2[aVarArr2.length - 1].f253607d) {
                d14 = aVarArr2[aVarArr2.length - 1].f253607d;
            }
        }
        int i14 = 0;
        while (true) {
            a[] aVarArr3 = this.f253601b;
            if (i14 >= aVarArr3.length) {
                return;
            }
            a aVar3 = aVarArr3[i14];
            if (d14 <= aVar3.f253607d) {
                if (aVar3.f253621r) {
                    dArr[0] = aVar3.m197959f(d14);
                    dArr[1] = this.f253601b[i14].m197960g(d14);
                    return;
                } else {
                    aVar3.m197964k(d14);
                    dArr[0] = this.f253601b[i14].m197961h();
                    dArr[1] = this.f253601b[i14].m197962i();
                    return;
                }
            }
            i14++;
        }
    }

    @Override // p561r2.AbstractC63574b
    /* renamed from: e */
    public void mo197951e(double d14, float[] fArr) {
        if (this.f253602c) {
            a[] aVarArr = this.f253601b;
            a aVar = aVarArr[0];
            double d15 = aVar.f253606c;
            if (d14 < d15) {
                double d16 = d14 - d15;
                if (aVar.f253621r) {
                    fArr[0] = (float) (aVar.m197959f(d15) + (this.f253601b[0].m197957d(d15) * d16));
                    fArr[1] = (float) (this.f253601b[0].m197960g(d15) + (d16 * this.f253601b[0].m197958e(d15)));
                    return;
                } else {
                    aVar.m197964k(d15);
                    fArr[0] = (float) (this.f253601b[0].m197961h() + (this.f253601b[0].m197955b() * d16));
                    fArr[1] = (float) (this.f253601b[0].m197962i() + (d16 * this.f253601b[0].m197956c()));
                    return;
                }
            }
            if (d14 > aVarArr[aVarArr.length - 1].f253607d) {
                double d17 = aVarArr[aVarArr.length - 1].f253607d;
                double d18 = d14 - d17;
                int length = aVarArr.length - 1;
                a aVar2 = aVarArr[length];
                if (aVar2.f253621r) {
                    fArr[0] = (float) (aVar2.m197959f(d17) + (this.f253601b[length].m197957d(d17) * d18));
                    fArr[1] = (float) (this.f253601b[length].m197960g(d17) + (d18 * this.f253601b[length].m197958e(d17)));
                    return;
                } else {
                    aVar2.m197964k(d14);
                    fArr[0] = (float) this.f253601b[length].m197961h();
                    fArr[1] = (float) this.f253601b[length].m197962i();
                    return;
                }
            }
        } else {
            a[] aVarArr2 = this.f253601b;
            double d19 = aVarArr2[0].f253606c;
            if (d14 < d19) {
                d14 = d19;
            } else if (d14 > aVarArr2[aVarArr2.length - 1].f253607d) {
                d14 = aVarArr2[aVarArr2.length - 1].f253607d;
            }
        }
        int i14 = 0;
        while (true) {
            a[] aVarArr3 = this.f253601b;
            if (i14 >= aVarArr3.length) {
                return;
            }
            a aVar3 = aVarArr3[i14];
            if (d14 <= aVar3.f253607d) {
                if (aVar3.f253621r) {
                    fArr[0] = (float) aVar3.m197959f(d14);
                    fArr[1] = (float) this.f253601b[i14].m197960g(d14);
                    return;
                } else {
                    aVar3.m197964k(d14);
                    fArr[0] = (float) this.f253601b[i14].m197961h();
                    fArr[1] = (float) this.f253601b[i14].m197962i();
                    return;
                }
            }
            i14++;
        }
    }

    @Override // p561r2.AbstractC63574b
    /* renamed from: f */
    public void mo197952f(double d14, double[] dArr) {
        a[] aVarArr = this.f253601b;
        double d15 = aVarArr[0].f253606c;
        if (d14 < d15) {
            d14 = d15;
        } else if (d14 > aVarArr[aVarArr.length - 1].f253607d) {
            d14 = aVarArr[aVarArr.length - 1].f253607d;
        }
        int i14 = 0;
        while (true) {
            a[] aVarArr2 = this.f253601b;
            if (i14 >= aVarArr2.length) {
                return;
            }
            a aVar = aVarArr2[i14];
            if (d14 <= aVar.f253607d) {
                if (aVar.f253621r) {
                    dArr[0] = aVar.m197957d(d14);
                    dArr[1] = this.f253601b[i14].m197958e(d14);
                    return;
                } else {
                    aVar.m197964k(d14);
                    dArr[0] = this.f253601b[i14].m197955b();
                    dArr[1] = this.f253601b[i14].m197956c();
                    return;
                }
            }
            i14++;
        }
    }

    @Override // p561r2.AbstractC63574b
    /* renamed from: g */
    public double[] mo197953g() {
        return this.f253600a;
    }
}
