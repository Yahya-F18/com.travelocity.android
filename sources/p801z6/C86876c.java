package p801z6;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import qm3.C62655e;

/* compiled from: SsaStyle.java */
/* renamed from: z6.c */
/* loaded from: classes12.dex */
public final class C86876c {

    /* renamed from: a */
    public final String f358666a;

    /* renamed from: b */
    public final int f358667b;

    /* renamed from: c */
    public final Integer f358668c;

    /* renamed from: d */
    public final Integer f358669d;

    /* renamed from: e */
    public final float f358670e;

    /* renamed from: f */
    public final boolean f358671f;

    /* renamed from: g */
    public final boolean f358672g;

    /* renamed from: h */
    public final boolean f358673h;

    /* renamed from: i */
    public final boolean f358674i;

    /* renamed from: j */
    public final int f358675j;

    /* compiled from: SsaStyle.java */
    /* renamed from: z6.c$a */
    public static final class a {

        /* renamed from: a */
        public final int f358676a;

        /* renamed from: b */
        public final int f358677b;

        /* renamed from: c */
        public final int f358678c;

        /* renamed from: d */
        public final int f358679d;

        /* renamed from: e */
        public final int f358680e;

        /* renamed from: f */
        public final int f358681f;

        /* renamed from: g */
        public final int f358682g;

        /* renamed from: h */
        public final int f358683h;

        /* renamed from: i */
        public final int f358684i;

        /* renamed from: j */
        public final int f358685j;

        /* renamed from: k */
        public final int f358686k;

        public a(int i14, int i15, int i16, int i17, int i18, int i19, int i24, int i25, int i26, int i27, int i28) {
            this.f358676a = i14;
            this.f358677b = i15;
            this.f358678c = i16;
            this.f358679d = i17;
            this.f358680e = i18;
            this.f358681f = i19;
            this.f358682g = i24;
            this.f358683h = i25;
            this.f358684i = i26;
            this.f358685j = i27;
            this.f358686k = i28;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0031  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static p801z6.C86876c.a m272648a(java.lang.String r17) {
            /*
                Method dump skipped, instructions count: 272
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p801z6.C86876c.a.m272648a(java.lang.String):z6.c$a");
        }
    }

    /* compiled from: SsaStyle.java */
    /* renamed from: z6.c$b */
    public static final class b {

        /* renamed from: c */
        public static final Pattern f358687c = Pattern.compile("\\{([^}]*)\\}");

        /* renamed from: d */
        public static final Pattern f358688d = Pattern.compile(C4197k0.m19196G("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* renamed from: e */
        public static final Pattern f358689e = Pattern.compile(C4197k0.m19196G("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* renamed from: f */
        public static final Pattern f358690f = Pattern.compile("\\\\an(\\d+)");

        /* renamed from: a */
        public final int f358691a;

        /* renamed from: b */
        public final PointF f358692b;

        public b(int i14, PointF pointF) {
            this.f358691a = i14;
            this.f358692b = pointF;
        }

        /* renamed from: a */
        public static int m272649a(String str) {
            Matcher matcher = f358690f.matcher(str);
            if (matcher.find()) {
                return C86876c.m272643e((String) C4176a.m19074e(matcher.group(1)));
            }
            return -1;
        }

        /* renamed from: b */
        public static b m272650b(String str) {
            Matcher matcher = f358687c.matcher(str);
            PointF pointF = null;
            int i14 = -1;
            while (matcher.find()) {
                String str2 = (String) C4176a.m19074e(matcher.group(1));
                try {
                    PointF pointFM272651c = m272651c(str2);
                    if (pointFM272651c != null) {
                        pointF = pointFM272651c;
                    }
                } catch (RuntimeException unused) {
                }
                try {
                    int iM272649a = m272649a(str2);
                    if (iM272649a != -1) {
                        i14 = iM272649a;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new b(i14, pointF);
        }

        /* renamed from: c */
        public static PointF m272651c(String str) {
            String strGroup;
            String strGroup2;
            Matcher matcher = f358688d.matcher(str);
            Matcher matcher2 = f358689e.matcher(str);
            boolean zFind = matcher.find();
            boolean zFind2 = matcher2.find();
            if (zFind) {
                if (zFind2) {
                    C4203p.m19340f("SsaStyle.Overrides", "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + str + "'");
                }
                strGroup = matcher.group(1);
                strGroup2 = matcher.group(2);
            } else {
                if (!zFind2) {
                    return null;
                }
                strGroup = matcher2.group(1);
                strGroup2 = matcher2.group(2);
            }
            return new PointF(Float.parseFloat(((String) C4176a.m19074e(strGroup)).trim()), Float.parseFloat(((String) C4176a.m19074e(strGroup2)).trim()));
        }

        /* renamed from: d */
        public static String m272652d(String str) {
            return f358687c.matcher(str).replaceAll("");
        }
    }

    public C86876c(String str, int i14, Integer num, Integer num2, float f14, boolean z14, boolean z15, boolean z16, boolean z17, int i15) {
        this.f358666a = str;
        this.f358667b = i14;
        this.f358668c = num;
        this.f358669d = num2;
        this.f358670e = f14;
        this.f358671f = z14;
        this.f358672g = z15;
        this.f358673h = z16;
        this.f358674i = z17;
        this.f358675j = i15;
    }

    /* renamed from: b */
    public static C86876c m272640b(String str, a aVar) {
        boolean z14;
        boolean z15;
        C4176a.m19070a(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), ",");
        int length = strArrSplit.length;
        int i14 = aVar.f358686k;
        if (length != i14) {
            C4203p.m19342h("SsaStyle", C4197k0.m19196G("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i14), Integer.valueOf(strArrSplit.length), str));
            return null;
        }
        try {
            String strTrim = strArrSplit[aVar.f358676a].trim();
            int i15 = aVar.f358677b;
            int iM272643e = i15 != -1 ? m272643e(strArrSplit[i15].trim()) : -1;
            int i16 = aVar.f358678c;
            Integer numM272646h = i16 != -1 ? m272646h(strArrSplit[i16].trim()) : null;
            int i17 = aVar.f358679d;
            Integer numM272646h2 = i17 != -1 ? m272646h(strArrSplit[i17].trim()) : null;
            int i18 = aVar.f358680e;
            float fM272647i = i18 != -1 ? m272647i(strArrSplit[i18].trim()) : -3.4028235E38f;
            int i19 = aVar.f358681f;
            boolean z16 = false;
            boolean z17 = true;
            if (i19 == -1 || !m272644f(strArrSplit[i19].trim())) {
                z14 = false;
            } else {
                z14 = false;
                z16 = true;
            }
            int i24 = aVar.f358682g;
            if (i24 == -1 || !m272644f(strArrSplit[i24].trim())) {
                z15 = true;
                z17 = z14;
            } else {
                z15 = true;
            }
            int i25 = aVar.f358683h;
            if (i25 == -1 || !m272644f(strArrSplit[i25].trim())) {
                z15 = false;
            }
            int i26 = aVar.f358684i;
            boolean z18 = i26 != -1 && m272644f(strArrSplit[i26].trim());
            int i27 = aVar.f358685j;
            return new C86876c(strTrim, iM272643e, numM272646h, numM272646h2, fM272647i, z16, z17, z15, z18, i27 != -1 ? m272645g(strArrSplit[i27].trim()) : -1);
        } catch (RuntimeException e14) {
            C4203p.m19343i("SsaStyle", "Skipping malformed 'Style:' line: '" + str + "'", e14);
            return null;
        }
    }

    /* renamed from: c */
    public static boolean m272641c(int i14) {
        switch (i14) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return true;
            default:
                return false;
        }
    }

    /* renamed from: d */
    public static boolean m272642d(int i14) {
        return i14 == 1 || i14 == 3;
    }

    /* renamed from: e */
    public static int m272643e(String str) throws NumberFormatException {
        try {
            int i14 = Integer.parseInt(str.trim());
            if (m272641c(i14)) {
                return i14;
            }
        } catch (NumberFormatException unused) {
        }
        C4203p.m19342h("SsaStyle", "Ignoring unknown alignment: " + str);
        return -1;
    }

    /* renamed from: f */
    public static boolean m272644f(String str) throws NumberFormatException {
        try {
            int i14 = Integer.parseInt(str);
            return i14 == 1 || i14 == -1;
        } catch (NumberFormatException e14) {
            C4203p.m19343i("SsaStyle", "Failed to parse boolean value: '" + str + "'", e14);
            return false;
        }
    }

    /* renamed from: g */
    public static int m272645g(String str) throws NumberFormatException {
        try {
            int i14 = Integer.parseInt(str.trim());
            if (m272642d(i14)) {
                return i14;
            }
        } catch (NumberFormatException unused) {
        }
        C4203p.m19342h("SsaStyle", "Ignoring unknown BorderStyle: " + str);
        return -1;
    }

    /* renamed from: h */
    public static Integer m272646h(String str) {
        try {
            long j14 = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            C4176a.m19070a(j14 <= 4294967295L);
            return Integer.valueOf(Color.argb(C62655e.m194980d(((j14 >> 24) & 255) ^ 255), C62655e.m194980d(j14 & 255), C62655e.m194980d((j14 >> 8) & 255), C62655e.m194980d((j14 >> 16) & 255)));
        } catch (IllegalArgumentException e14) {
            C4203p.m19343i("SsaStyle", "Failed to parse color expression: '" + str + "'", e14);
            return null;
        }
    }

    /* renamed from: i */
    public static float m272647i(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e14) {
            C4203p.m19343i("SsaStyle", "Failed to parse font size: '" + str + "'", e14);
            return -3.4028235E38f;
        }
    }
}
