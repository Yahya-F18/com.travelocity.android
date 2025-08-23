package p765y5;

import android.content.Context;
import android.os.Handler;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.InterfaceC4182d;
import androidx.media3.common.util.NetworkTypeObserver;
import androidx.media3.datasource.InterfaceC4223a;
import java.util.HashMap;
import java.util.Map;
import nm3.AbstractC55507l0;
import nm3.AbstractC55510m0;
import p336j5.C36137f;
import p336j5.InterfaceC36146o;
import p765y5.InterfaceC84843d;

/* compiled from: DefaultBandwidthMeter.java */
/* renamed from: y5.i */
/* loaded from: classes.dex */
public final class C84848i implements InterfaceC84843d, InterfaceC36146o {

    /* renamed from: p */
    public static final AbstractC55507l0<Long> f349411p = AbstractC55507l0.m172892E(4300000L, 3200000L, 2400000L, 1700000L, 860000L);

    /* renamed from: q */
    public static final AbstractC55507l0<Long> f349412q = AbstractC55507l0.m172892E(1500000L, 980000L, 750000L, 520000L, 290000L);

    /* renamed from: r */
    public static final AbstractC55507l0<Long> f349413r = AbstractC55507l0.m172892E(2000000L, 1300000L, 1000000L, 860000L, 610000L);

    /* renamed from: s */
    public static final AbstractC55507l0<Long> f349414s = AbstractC55507l0.m172892E(2500000L, 1700000L, 1200000L, 970000L, 680000L);

    /* renamed from: t */
    public static final AbstractC55507l0<Long> f349415t = AbstractC55507l0.m172892E(4700000L, 2800000L, 2100000L, 1700000L, 980000L);

    /* renamed from: u */
    public static final AbstractC55507l0<Long> f349416u = AbstractC55507l0.m172892E(2700000L, 2000000L, 1600000L, 1300000L, 1000000L);

    /* renamed from: v */
    public static C84848i f349417v;

    /* renamed from: a */
    public final AbstractC55510m0<Integer, Long> f349418a;

    /* renamed from: b */
    public final InterfaceC84843d.a.C90324a f349419b;

    /* renamed from: c */
    public final InterfaceC4182d f349420c;

    /* renamed from: d */
    public final boolean f349421d;

    /* renamed from: e */
    public final C84851l f349422e;

    /* renamed from: f */
    public int f349423f;

    /* renamed from: g */
    public long f349424g;

    /* renamed from: h */
    public long f349425h;

    /* renamed from: i */
    public long f349426i;

    /* renamed from: j */
    public long f349427j;

    /* renamed from: k */
    public long f349428k;

    /* renamed from: l */
    public long f349429l;

    /* renamed from: m */
    public int f349430m;

    /* renamed from: n */
    public boolean f349431n;

    /* renamed from: o */
    public int f349432o;

    /* compiled from: DefaultBandwidthMeter.java */
    /* renamed from: y5.i$b */
    public static final class b {

        /* renamed from: a */
        public final Context f349433a;

        /* renamed from: b */
        public Map<Integer, Long> f349434b;

        /* renamed from: c */
        public int f349435c;

        /* renamed from: d */
        public InterfaceC4182d f349436d;

        /* renamed from: e */
        public boolean f349437e;

        public b(Context context) {
            this.f349433a = context == null ? null : context.getApplicationContext();
            this.f349434b = m267040b(C4197k0.m19220S(context));
            this.f349435c = 2000;
            this.f349436d = InterfaceC4182d.f22979a;
            this.f349437e = true;
        }

        /* renamed from: b */
        public static Map<Integer, Long> m267040b(String str) {
            int[] iArrM267034l = C84848i.m267034l(str);
            HashMap map = new HashMap(8);
            map.put(0, 1000000L);
            AbstractC55507l0<Long> abstractC55507l0 = C84848i.f349411p;
            map.put(2, abstractC55507l0.get(iArrM267034l[0]));
            map.put(3, C84848i.f349412q.get(iArrM267034l[1]));
            map.put(4, C84848i.f349413r.get(iArrM267034l[2]));
            map.put(5, C84848i.f349414s.get(iArrM267034l[3]));
            map.put(10, C84848i.f349415t.get(iArrM267034l[4]));
            map.put(9, C84848i.f349416u.get(iArrM267034l[5]));
            map.put(7, abstractC55507l0.get(iArrM267034l[0]));
            return map;
        }

        /* renamed from: a */
        public C84848i m267041a() {
            return new C84848i(this.f349433a, this.f349434b, this.f349435c, this.f349436d, this.f349437e);
        }
    }

    /* renamed from: l */
    public static int[] m267034l(String str) {
        str.getClass();
        switch (str) {
            case "AD":
            case "AI":
            case "BB":
            case "BQ":
            case "CW":
            case "DM":
            case "KN":
            case "KY":
            case "SX":
            case "VC":
                return new int[]{1, 2, 0, 0, 2, 2};
            case "AE":
                return new int[]{1, 4, 2, 3, 4, 1};
            case "AF":
            case "SZ":
                return new int[]{4, 4, 3, 4, 2, 2};
            case "AG":
            case "CI":
                return new int[]{2, 4, 3, 4, 2, 2};
            case "AL":
                return new int[]{1, 1, 1, 2, 2, 2};
            case "AM":
            case "PA":
                return new int[]{2, 3, 2, 3, 2, 2};
            case "AO":
                return new int[]{3, 4, 4, 3, 2, 2};
            case "AQ":
            case "ER":
            case "NU":
            case "SC":
            case "SH":
                return new int[]{4, 2, 2, 2, 2, 2};
            case "AR":
                return new int[]{2, 2, 2, 2, 1, 2};
            case "AS":
                return new int[]{2, 2, 3, 3, 2, 2};
            case "AT":
            case "EE":
            case "HU":
            case "IS":
            case "LV":
            case "MT":
            case "SE":
                return new int[]{0, 0, 0, 0, 0, 2};
            case "AU":
                return new int[]{0, 3, 1, 1, 3, 0};
            case "AW":
                return new int[]{2, 2, 3, 4, 2, 2};
            case "AX":
            case "CX":
            case "LI":
            case "MS":
            case "PM":
            case "SM":
            case "VA":
                return new int[]{0, 2, 2, 2, 2, 2};
            case "AZ":
            case "DJ":
            case "LY":
            case "SL":
                return new int[]{4, 2, 3, 3, 2, 2};
            case "BA":
            case "JO":
            case "TR":
                return new int[]{1, 1, 1, 1, 2, 2};
            case "BD":
                return new int[]{2, 1, 3, 2, 4, 2};
            case "BE":
                return new int[]{0, 0, 1, 0, 1, 2};
            case "BF":
            case "SD":
            case "SY":
            case "TD":
                return new int[]{4, 3, 4, 4, 2, 2};
            case "BG":
            case "PT":
            case "SI":
                return new int[]{0, 0, 0, 0, 1, 2};
            case "BH":
                return new int[]{1, 3, 1, 3, 4, 2};
            case "BI":
            case "GQ":
            case "HT":
            case "NE":
            case "VE":
            case "YE":
                return new int[]{4, 4, 4, 4, 2, 2};
            case "BJ":
                return new int[]{4, 4, 2, 3, 2, 2};
            case "BL":
            case "MP":
            case "PY":
                return new int[]{1, 2, 2, 2, 2, 2};
            case "BM":
                return new int[]{0, 2, 0, 0, 2, 2};
            case "BN":
                return new int[]{3, 2, 0, 0, 2, 2};
            case "BO":
                return new int[]{1, 2, 4, 4, 2, 2};
            case "BR":
                return new int[]{1, 1, 1, 1, 2, 4};
            case "BS":
                return new int[]{3, 2, 1, 1, 2, 2};
            case "BT":
                return new int[]{3, 1, 2, 2, 3, 2};
            case "BW":
                return new int[]{3, 2, 1, 0, 2, 2};
            case "BY":
                return new int[]{1, 2, 3, 3, 2, 2};
            case "BZ":
            case "CK":
                return new int[]{2, 2, 2, 1, 2, 2};
            case "CA":
            case "UA":
                return new int[]{0, 2, 1, 2, 3, 3};
            case "CD":
            case "ML":
                return new int[]{3, 3, 2, 2, 2, 2};
            case "CF":
                return new int[]{4, 2, 4, 2, 2, 2};
            case "CG":
            case "EG":
            case "MG":
                return new int[]{3, 4, 3, 3, 2, 2};
            case "CH":
                return new int[]{0, 1, 0, 0, 0, 2};
            case "CL":
            case "TH":
                return new int[]{0, 1, 2, 2, 2, 2};
            case "CM":
            case "MR":
                return new int[]{4, 3, 3, 4, 2, 2};
            case "CN":
                return new int[]{2, 0, 1, 1, 3, 1};
            case "CO":
                return new int[]{2, 3, 3, 2, 2, 2};
            case "CR":
            case "NI":
                return new int[]{2, 4, 4, 4, 2, 2};
            case "CU":
            case "KI":
            case "NR":
            case "TL":
                return new int[]{4, 2, 4, 4, 2, 2};
            case "CV":
                return new int[]{2, 3, 0, 1, 2, 2};
            case "CY":
                return new int[]{1, 0, 1, 0, 0, 2};
            case "CZ":
                return new int[]{0, 0, 2, 0, 1, 2};
            case "DE":
                return new int[]{0, 1, 4, 2, 2, 1};
            case "DK":
                return new int[]{0, 0, 2, 0, 0, 2};
            case "DO":
            case "LR":
                return new int[]{3, 4, 4, 4, 2, 2};
            case "DZ":
            case "TJ":
                return new int[]{3, 3, 4, 4, 2, 2};
            case "EC":
                return new int[]{1, 3, 2, 1, 2, 2};
            case "ES":
                return new int[]{0, 0, 0, 0, 1, 0};
            case "ET":
                return new int[]{4, 3, 4, 4, 4, 2};
            case "FI":
                return new int[]{0, 0, 0, 1, 0, 2};
            case "FJ":
                return new int[]{3, 2, 2, 3, 2, 2};
            case "FK":
            case "NF":
            case "SJ":
                return new int[]{3, 2, 2, 2, 2, 2};
            case "FM":
                return new int[]{4, 2, 4, 0, 2, 2};
            case "FO":
                return new int[]{0, 2, 2, 0, 2, 2};
            case "FR":
                return new int[]{1, 1, 1, 1, 0, 2};
            case "GA":
                return new int[]{3, 4, 0, 0, 2, 2};
            case "GB":
                return new int[]{1, 1, 3, 2, 2, 2};
            case "GD":
                return new int[]{2, 2, 0, 0, 2, 2};
            case "GE":
                return new int[]{1, 1, 0, 2, 2, 2};
            case "GF":
                return new int[]{3, 2, 3, 3, 2, 2};
            case "GG":
                return new int[]{0, 2, 1, 1, 2, 2};
            case "GH":
                return new int[]{3, 3, 3, 2, 2, 2};
            case "GI":
            case "IM":
            case "JE":
                return new int[]{0, 2, 0, 1, 2, 2};
            case "GL":
            case "MC":
                return new int[]{1, 2, 2, 0, 2, 2};
            case "GM":
            case "SS":
                return new int[]{4, 3, 2, 4, 2, 2};
            case "GN":
                return new int[]{3, 4, 4, 2, 2, 2};
            case "GP":
                return new int[]{2, 1, 1, 3, 2, 2};
            case "GR":
                return new int[]{1, 0, 0, 0, 1, 2};
            case "GT":
                return new int[]{2, 1, 2, 1, 2, 2};
            case "GU":
                return new int[]{2, 2, 4, 3, 3, 2};
            case "GW":
                return new int[]{4, 4, 1, 2, 2, 2};
            case "GY":
                return new int[]{3, 1, 1, 3, 2, 2};
            case "HK":
                return new int[]{0, 1, 0, 1, 1, 0};
            case "HR":
            case "KW":
                return new int[]{1, 0, 0, 0, 0, 2};
            case "ID":
                return new int[]{3, 1, 3, 3, 2, 4};
            case "IE":
                return new int[]{1, 1, 1, 1, 1, 2};
            case "IL":
                return new int[]{1, 2, 2, 3, 4, 2};
            case "IN":
                return new int[]{1, 1, 3, 2, 2, 3};
            case "IO":
                return new int[]{3, 2, 2, 0, 2, 2};
            case "IQ":
                return new int[]{3, 2, 3, 2, 2, 2};
            case "IR":
                return new int[]{4, 2, 3, 3, 4, 3};
            case "IT":
                return new int[]{0, 1, 1, 2, 1, 2};
            case "JM":
                return new int[]{2, 4, 3, 1, 2, 2};
            case "JP":
                return new int[]{0, 3, 2, 3, 4, 2};
            case "KE":
                return new int[]{3, 2, 1, 1, 1, 2};
            case "KG":
                return new int[]{2, 1, 1, 2, 2, 2};
            case "KH":
                return new int[]{1, 0, 4, 2, 2, 2};
            case "KM":
            case "VU":
                return new int[]{4, 3, 3, 2, 2, 2};
            case "KR":
                return new int[]{0, 2, 2, 4, 4, 4};
            case "KZ":
                return new int[]{2, 1, 2, 2, 3, 2};
            case "LA":
                return new int[]{1, 2, 1, 3, 2, 2};
            case "LB":
                return new int[]{3, 1, 1, 2, 2, 2};
            case "LC":
                return new int[]{2, 2, 1, 1, 2, 2};
            case "LK":
            case "MM":
                return new int[]{3, 2, 3, 3, 4, 2};
            case "LS":
            case "PG":
                return new int[]{4, 3, 3, 3, 2, 2};
            case "LT":
                return new int[]{0, 1, 0, 1, 0, 2};
            case "LU":
                return new int[]{4, 0, 3, 2, 1, 3};
            case "MA":
                return new int[]{3, 3, 1, 1, 2, 2};
            case "MD":
                return new int[]{1, 0, 0, 0, 2, 2};
            case "ME":
                return new int[]{2, 0, 0, 1, 3, 2};
            case "MF":
                return new int[]{1, 2, 2, 3, 2, 2};
            case "MH":
            case "TM":
            case "TV":
            case "WF":
                return new int[]{4, 2, 2, 4, 2, 2};
            case "MK":
                return new int[]{1, 0, 0, 1, 3, 2};
            case "MN":
                return new int[]{2, 0, 2, 2, 2, 2};
            case "MO":
                return new int[]{0, 2, 4, 4, 3, 1};
            case "MQ":
                return new int[]{2, 1, 2, 3, 2, 2};
            case "MU":
                return new int[]{3, 1, 0, 2, 2, 2};
            case "MV":
                return new int[]{3, 2, 1, 3, 4, 2};
            case "MW":
                return new int[]{3, 2, 2, 1, 2, 2};
            case "MX":
                return new int[]{2, 4, 4, 4, 3, 2};
            case "MY":
                return new int[]{1, 0, 4, 1, 1, 0};
            case "MZ":
            case "WS":
                return new int[]{3, 1, 2, 2, 2, 2};
            case "NA":
                return new int[]{3, 4, 3, 2, 2, 2};
            case "NC":
            case "YT":
                return new int[]{2, 3, 3, 4, 2, 2};
            case "NG":
                return new int[]{3, 4, 2, 1, 2, 2};
            case "NL":
                return new int[]{2, 1, 4, 3, 0, 4};
            case "NO":
                return new int[]{0, 0, 3, 0, 0, 2};
            case "NP":
                return new int[]{2, 2, 4, 3, 2, 2};
            case "NZ":
                return new int[]{0, 0, 1, 2, 4, 2};
            case "OM":
                return new int[]{2, 3, 1, 2, 4, 2};
            case "PE":
                return new int[]{1, 2, 4, 4, 3, 2};
            case "PF":
                return new int[]{2, 2, 3, 1, 2, 2};
            case "PH":
                return new int[]{2, 1, 2, 3, 2, 1};
            case "PK":
                return new int[]{3, 3, 3, 3, 2, 2};
            case "PL":
                return new int[]{1, 0, 2, 2, 4, 4};
            case "PR":
                return new int[]{2, 0, 2, 1, 2, 0};
            case "PS":
                return new int[]{3, 4, 1, 3, 2, 2};
            case "PW":
                return new int[]{2, 2, 4, 1, 2, 2};
            case "QA":
                return new int[]{1, 4, 4, 4, 4, 2};
            case "RE":
                return new int[]{0, 3, 2, 3, 1, 2};
            case "RO":
                return new int[]{0, 0, 1, 1, 3, 2};
            case "RS":
                return new int[]{1, 0, 0, 1, 2, 2};
            case "RU":
                return new int[]{1, 0, 0, 1, 3, 3};
            case "RW":
                return new int[]{3, 3, 2, 0, 2, 2};
            case "SA":
                return new int[]{3, 1, 1, 2, 2, 0};
            case "SB":
            case "ZW":
                return new int[]{4, 2, 4, 3, 2, 2};
            case "SG":
                return new int[]{2, 3, 3, 3, 1, 1};
            case "SK":
                return new int[]{0, 1, 1, 1, 2, 2};
            case "SN":
                return new int[]{4, 4, 3, 2, 2, 2};
            case "SO":
                return new int[]{2, 2, 3, 4, 4, 2};
            case "SR":
                return new int[]{2, 4, 4, 1, 2, 2};
            case "ST":
                return new int[]{2, 2, 1, 2, 2, 2};
            case "SV":
                return new int[]{2, 3, 2, 1, 2, 2};
            case "TC":
                return new int[]{3, 2, 1, 2, 2, 2};
            case "TG":
                return new int[]{3, 4, 1, 0, 2, 2};
            case "TN":
                return new int[]{3, 1, 1, 1, 2, 2};
            case "TO":
                return new int[]{3, 2, 4, 3, 2, 2};
            case "TT":
                return new int[]{2, 4, 1, 0, 2, 2};
            case "TW":
                return new int[]{0, 0, 0, 0, 0, 0};
            case "TZ":
                return new int[]{3, 4, 2, 1, 3, 2};
            case "UG":
                return new int[]{3, 3, 2, 3, 4, 2};
            case "US":
                return new int[]{2, 2, 4, 1, 3, 1};
            case "UY":
                return new int[]{2, 1, 1, 2, 1, 2};
            case "UZ":
                return new int[]{1, 2, 3, 4, 3, 2};
            case "VG":
                return new int[]{2, 2, 1, 1, 2, 4};
            case "VI":
                return new int[]{0, 2, 1, 2, 2, 2};
            case "VN":
                return new int[]{0, 0, 1, 2, 2, 2};
            case "XK":
                return new int[]{1, 2, 1, 1, 2, 2};
            case "ZA":
                return new int[]{2, 4, 2, 1, 1, 2};
            case "ZM":
                return new int[]{4, 4, 4, 3, 2, 2};
            default:
                return new int[]{2, 2, 2, 2, 2, 2};
        }
    }

    /* renamed from: n */
    public static synchronized C84848i m267035n(Context context) {
        try {
            if (f349417v == null) {
                f349417v = new b(context).m267041a();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f349417v;
    }

    /* renamed from: o */
    public static boolean m267036o(C36137f c36137f, boolean z14) {
        return z14 && !c36137f.m108188d(8);
    }

    @Override // p336j5.InterfaceC36146o
    /* renamed from: b */
    public synchronized void mo108211b(InterfaceC4223a interfaceC4223a, C36137f c36137f, boolean z14, int i14) {
        if (m267036o(c36137f, z14)) {
            this.f349425h += i14;
        }
    }

    @Override // p765y5.InterfaceC84843d
    /* renamed from: c */
    public void mo267011c(InterfaceC84843d.a aVar) {
        this.f349419b.m267019d(aVar);
    }

    @Override // p336j5.InterfaceC36146o
    /* renamed from: d */
    public synchronized void mo108212d(InterfaceC4223a interfaceC4223a, C36137f c36137f, boolean z14) {
        try {
            if (m267036o(c36137f, z14)) {
                if (this.f349423f == 0) {
                    this.f349424g = this.f349420c.elapsedRealtime();
                }
                this.f349423f++;
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // p765y5.InterfaceC84843d
    /* renamed from: e */
    public synchronized long mo267012e() {
        return this.f349428k;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0055 A[Catch: all -> 0x0072, TRY_ENTER, TryCatch #1 {all -> 0x0072, blocks: (B:3:0x0001, B:7:0x0009, B:11:0x0011, B:13:0x002e, B:23:0x0060, B:22:0x0055), top: B:38:0x0001 }] */
    @Override // p336j5.InterfaceC36146o
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void mo108213g(androidx.media3.datasource.InterfaceC4223a r11, p336j5.C36137f r12, boolean r13) throws java.lang.Throwable {
        /*
            r10 = this;
            monitor-enter(r10)
            boolean r11 = m267036o(r12, r13)     // Catch: java.lang.Throwable -> L72
            if (r11 != 0) goto L9
            monitor-exit(r10)
            return
        L9:
            int r11 = r10.f349423f     // Catch: java.lang.Throwable -> L72
            r12 = 1
            if (r11 <= 0) goto L10
            r11 = r12
            goto L11
        L10:
            r11 = 0
        L11:
            androidx.media3.common.util.C4176a.m19076g(r11)     // Catch: java.lang.Throwable -> L72
            androidx.media3.common.util.d r11 = r10.f349420c     // Catch: java.lang.Throwable -> L72
            long r0 = r11.elapsedRealtime()     // Catch: java.lang.Throwable -> L72
            long r2 = r10.f349424g     // Catch: java.lang.Throwable -> L72
            long r2 = r0 - r2
            int r5 = (int) r2     // Catch: java.lang.Throwable -> L72
            long r2 = r10.f349426i     // Catch: java.lang.Throwable -> L72
            long r6 = (long) r5     // Catch: java.lang.Throwable -> L72
            long r2 = r2 + r6
            r10.f349426i = r2     // Catch: java.lang.Throwable -> L72
            long r2 = r10.f349427j     // Catch: java.lang.Throwable -> L72
            long r6 = r10.f349425h     // Catch: java.lang.Throwable -> L72
            long r2 = r2 + r6
            r10.f349427j = r2     // Catch: java.lang.Throwable -> L72
            if (r5 <= 0) goto L75
            float r11 = (float) r6     // Catch: java.lang.Throwable -> L72
            r13 = 1174011904(0x45fa0000, float:8000.0)
            float r11 = r11 * r13
            float r13 = (float) r5     // Catch: java.lang.Throwable -> L72
            float r11 = r11 / r13
            y5.l r13 = r10.f349422e     // Catch: java.lang.Throwable -> L72
            double r2 = (double) r6     // Catch: java.lang.Throwable -> L72
            double r2 = java.lang.Math.sqrt(r2)     // Catch: java.lang.Throwable -> L72
            int r2 = (int) r2     // Catch: java.lang.Throwable -> L72
            r13.m267044c(r2, r11)     // Catch: java.lang.Throwable -> L72
            long r2 = r10.f349426i     // Catch: java.lang.Throwable -> L72
            r6 = 2000(0x7d0, double:9.88E-321)
            int r11 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r11 >= 0) goto L55
            long r2 = r10.f349427j     // Catch: java.lang.Throwable -> L51
            r6 = 524288(0x80000, double:2.590327E-318)
            int r11 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r11 < 0) goto L60
            goto L55
        L51:
            r0 = move-exception
            r11 = r0
            r4 = r10
            goto L7d
        L55:
            y5.l r11 = r10.f349422e     // Catch: java.lang.Throwable -> L72
            r13 = 1056964608(0x3f000000, float:0.5)
            float r11 = r11.m267047f(r13)     // Catch: java.lang.Throwable -> L72
            long r2 = (long) r11     // Catch: java.lang.Throwable -> L72
            r10.f349428k = r2     // Catch: java.lang.Throwable -> L72
        L60:
            long r6 = r10.f349425h     // Catch: java.lang.Throwable -> L72
            long r8 = r10.f349428k     // Catch: java.lang.Throwable -> L72
            r4 = r10
            r4.m267038p(r5, r6, r8)     // Catch: java.lang.Throwable -> L6f
            r4.f349424g = r0     // Catch: java.lang.Throwable -> L6f
            r10 = 0
            r4.f349425h = r10     // Catch: java.lang.Throwable -> L6f
            goto L76
        L6f:
            r0 = move-exception
        L70:
            r11 = r0
            goto L7d
        L72:
            r0 = move-exception
            r4 = r10
            goto L70
        L75:
            r4 = r10
        L76:
            int r10 = r4.f349423f     // Catch: java.lang.Throwable -> L6f
            int r10 = r10 - r12
            r4.f349423f = r10     // Catch: java.lang.Throwable -> L6f
            monitor-exit(r4)
            return
        L7d:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6f
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p765y5.C84848i.mo108213g(androidx.media3.datasource.a, j5.f, boolean):void");
    }

    @Override // p765y5.InterfaceC84843d
    /* renamed from: i */
    public void mo267015i(Handler handler, InterfaceC84843d.a aVar) {
        C4176a.m19074e(handler);
        C4176a.m19074e(aVar);
        this.f349419b.m267017b(handler, aVar);
    }

    /* renamed from: m */
    public final long m267037m(int i14) {
        Long l14 = this.f349418a.get(Integer.valueOf(i14));
        if (l14 == null) {
            l14 = this.f349418a.get(0);
        }
        if (l14 == null) {
            l14 = 1000000L;
        }
        return l14.longValue();
    }

    /* renamed from: p */
    public final void m267038p(int i14, long j14, long j15) {
        if (i14 == 0 && j14 == 0 && j15 == this.f349429l) {
            return;
        }
        this.f349429l = j15;
        this.f349419b.m267018c(i14, j14, j15);
    }

    /* renamed from: q */
    public final synchronized void m267039q(int i14) throws Throwable {
        C84848i c84848i;
        Throwable th4;
        try {
            try {
                int i15 = this.f349430m;
                if (i15 != 0) {
                    try {
                        if (!this.f349421d) {
                            return;
                        }
                    } catch (Throwable th5) {
                        th4 = th5;
                        c84848i = this;
                        throw th4;
                    }
                }
                if (this.f349431n) {
                    i14 = this.f349432o;
                }
                if (i15 == i14) {
                    return;
                }
                this.f349430m = i14;
                if (i14 == 1 || i14 == 0 || i14 == 8) {
                    return;
                }
                this.f349428k = m267037m(i14);
                long jElapsedRealtime = this.f349420c.elapsedRealtime();
                m267038p(this.f349423f > 0 ? (int) (jElapsedRealtime - this.f349424g) : 0, this.f349425h, this.f349428k);
                this.f349424g = jElapsedRealtime;
                this.f349425h = 0L;
                this.f349427j = 0L;
                this.f349426i = 0L;
                this.f349422e.m267048g();
            } catch (Throwable th6) {
                th = th6;
                th4 = th;
                throw th4;
            }
        } catch (Throwable th7) {
            th = th7;
            c84848i = this;
            th4 = th;
            throw th4;
        }
    }

    public C84848i(Context context, Map<Integer, Long> map, int i14, InterfaceC4182d interfaceC4182d, boolean z14) {
        this.f349418a = AbstractC55510m0.m172917d(map);
        this.f349419b = new InterfaceC84843d.a.C90324a();
        this.f349422e = new C84851l(i14);
        this.f349420c = interfaceC4182d;
        this.f349421d = z14;
        if (context == null) {
            this.f349430m = 0;
            this.f349428k = m267037m(0);
            return;
        }
        NetworkTypeObserver networkTypeObserverM19061d = NetworkTypeObserver.m19061d(context);
        int iM19064f = networkTypeObserverM19061d.m19064f();
        this.f349430m = iM19064f;
        this.f349428k = m267037m(iM19064f);
        networkTypeObserverM19061d.m19065h(new NetworkTypeObserver.InterfaceC4175c() { // from class: y5.h
            @Override // androidx.media3.common.util.NetworkTypeObserver.InterfaceC4175c
            /* renamed from: a */
            public final void mo19069a(int i15) throws Throwable {
                this.f349410a.m267039q(i15);
            }
        });
    }

    @Override // p765y5.InterfaceC84843d
    /* renamed from: h */
    public InterfaceC36146o mo267014h() {
        return this;
    }

    @Override // p336j5.InterfaceC36146o
    /* renamed from: a */
    public void mo108210a(InterfaceC4223a interfaceC4223a, C36137f c36137f, boolean z14) {
    }
}
