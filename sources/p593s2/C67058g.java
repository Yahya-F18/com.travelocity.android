package p593s2;

import androidx.constraintlayout.core.parser.CLParsingException;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;

/* compiled from: CLParser.java */
/* renamed from: s2.g */
/* loaded from: classes.dex */
public class C67058g {

    /* renamed from: d */
    public static boolean f268448d = false;

    /* renamed from: a */
    public String f268449a;

    /* renamed from: b */
    public boolean f268450b = false;

    /* renamed from: c */
    public int f268451c;

    /* compiled from: CLParser.java */
    /* renamed from: s2.g$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f268452a;

        static {
            int[] iArr = new int[b.values().length];
            f268452a = iArr;
            try {
                iArr[b.OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f268452a[b.ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f268452a[b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f268452a[b.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f268452a[b.KEY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f268452a[b.TOKEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* compiled from: CLParser.java */
    /* renamed from: s2.g$b */
    public enum b {
        UNKNOWN,
        OBJECT,
        ARRAY,
        NUMBER,
        STRING,
        KEY,
        TOKEN
    }

    public C67058g(String str) {
        this.f268449a = str;
    }

    /* renamed from: d */
    public static C67057f m210246d(String str) throws CLParsingException {
        return new C67058g(str).m210249c();
    }

    /* renamed from: a */
    public final C67054c m210247a(C67054c c67054c, int i14, b bVar, boolean z14, char[] cArr) {
        C67054c c67054cM210245P;
        if (f268448d) {
            System.out.println("CREATE " + bVar + " at " + cArr[i14]);
        }
        switch (a.f268452a[bVar.ordinal()]) {
            case 1:
                c67054cM210245P = C67057f.m210245P(cArr);
                i14++;
                break;
            case 2:
                c67054cM210245P = C67052a.m210211P(cArr);
                i14++;
                break;
            case 3:
                c67054cM210245P = C67059h.m210250u(cArr);
                break;
            case 4:
                c67054cM210245P = C67056e.m210243u(cArr);
                break;
            case 5:
                c67054cM210245P = C67055d.m210241P(cArr);
                break;
            case 6:
                c67054cM210245P = C67060i.m210251u(cArr);
                break;
            default:
                c67054cM210245P = null;
                break;
        }
        if (c67054cM210245P == null) {
            return null;
        }
        c67054cM210245P.m210239q(this.f268451c);
        if (z14) {
            c67054cM210245P.m210240s(i14);
        }
        if (c67054c instanceof C67053b) {
            c67054cM210245P.m210237o((C67053b) c67054c);
        }
        return c67054cM210245P;
    }

    /* renamed from: b */
    public final C67054c m210248b(int i14, char c14, C67054c c67054c, char[] cArr) throws CLParsingException {
        if (c14 != '\t' && c14 != '\n' && c14 != '\r' && c14 != ' ') {
            if (c14 == '\"' || c14 == '\'') {
                return c67054c instanceof C67057f ? m210247a(c67054c, i14, b.KEY, true, cArr) : m210247a(c67054c, i14, b.STRING, true, cArr);
            }
            if (c14 == '[') {
                return m210247a(c67054c, i14, b.ARRAY, true, cArr);
            }
            if (c14 != ']') {
                if (c14 == '{') {
                    return m210247a(c67054c, i14, b.OBJECT, true, cArr);
                }
                if (c14 != '}') {
                    switch (c14) {
                        case '+':
                        case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
                        case '.':
                        case '0':
                        case '1':
                        case '2':
                        case '3':
                        case '4':
                        case '5':
                        case '6':
                        case '7':
                        case '8':
                        case '9':
                            return m210247a(c67054c, i14, b.NUMBER, true, cArr);
                        case ',':
                        case ':':
                            break;
                        case '/':
                            int i15 = i14 + 1;
                            if (i15 >= cArr.length || cArr[i15] != '/') {
                                return c67054c;
                            }
                            this.f268450b = true;
                            return c67054c;
                        default:
                            if (!(c67054c instanceof C67053b) || (c67054c instanceof C67057f)) {
                                return m210247a(c67054c, i14, b.KEY, true, cArr);
                            }
                            C67054c c67054cM210247a = m210247a(c67054c, i14, b.TOKEN, true, cArr);
                            C67060i c67060i = (C67060i) c67054cM210247a;
                            if (c67060i.m210252v(c14, i14)) {
                                return c67054cM210247a;
                            }
                            throw new CLParsingException("incorrect token <" + c14 + "> at line " + this.f268451c, c67060i);
                    }
                }
            }
            c67054c.m210238p(i14 - 1);
            C67054c c67054cM210231i = c67054c.m210231i();
            c67054cM210231i.m210238p(i14);
            return c67054cM210231i;
        }
        return c67054c;
    }

    /* renamed from: c */
    public C67057f m210249c() throws CLParsingException {
        int i14;
        char[] charArray = this.f268449a.toCharArray();
        int length = charArray.length;
        int i15 = 1;
        this.f268451c = 1;
        boolean z14 = false;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                i16 = -1;
                break;
            }
            char c14 = charArray[i16];
            if (c14 == '{') {
                break;
            }
            if (c14 == '\n') {
                this.f268451c++;
            }
            i16++;
        }
        if (i16 == -1) {
            throw new CLParsingException("invalid json content", null);
        }
        C67057f c67057fM210245P = C67057f.m210245P(charArray);
        c67057fM210245P.m210239q(this.f268451c);
        c67057fM210245P.m210240s(i16);
        int i17 = i16 + 1;
        C67054c c67054cM210231i = c67057fM210245P;
        while (i17 < length) {
            char c15 = charArray[i17];
            if (c15 == '\n') {
                this.f268451c += i15;
            }
            if (this.f268450b) {
                if (c15 == '\n') {
                    this.f268450b = z14;
                } else {
                    i14 = i15;
                    i17++;
                    i15 = i14;
                    z14 = false;
                }
            }
            if (c67054cM210231i == null) {
                break;
            }
            if (c67054cM210231i.m210236n()) {
                c67054cM210231i = m210248b(i17, c15, c67054cM210231i, charArray);
            } else if (c67054cM210231i instanceof C67057f) {
                if (c15 == '}') {
                    c67054cM210231i.m210238p(i17 - 1);
                } else {
                    c67054cM210231i = m210248b(i17, c15, c67054cM210231i, charArray);
                }
            } else if (!(c67054cM210231i instanceof C67052a)) {
                boolean z15 = c67054cM210231i instanceof C67059h;
                if (z15) {
                    long j14 = c67054cM210231i.f268439e;
                    if (charArray[(int) j14] == c15) {
                        c67054cM210231i.m210240s(j14 + 1);
                        c67054cM210231i.m210238p(i17 - 1);
                    }
                } else {
                    if (c67054cM210231i instanceof C67060i) {
                        C67060i c67060i = (C67060i) c67054cM210231i;
                        i14 = i15;
                        if (!c67060i.m210252v(c15, i17)) {
                            throw new CLParsingException("parsing incorrect token " + c67060i.m210230b() + " at line " + this.f268451c, c67060i);
                        }
                    } else {
                        i14 = i15;
                    }
                    if ((c67054cM210231i instanceof C67055d) || z15) {
                        long j15 = c67054cM210231i.f268439e;
                        char c16 = charArray[(int) j15];
                        if ((c16 == '\'' || c16 == '\"') && c16 == c15) {
                            c67054cM210231i.m210240s(j15 + 1);
                            c67054cM210231i.m210238p(i17 - 1);
                        }
                    }
                    if (!c67054cM210231i.m210236n() && (c15 == '}' || c15 == ']' || c15 == ',' || c15 == ' ' || c15 == '\t' || c15 == '\r' || c15 == '\n' || c15 == ':')) {
                        long j16 = i17 - 1;
                        c67054cM210231i.m210238p(j16);
                        if (c15 == '}' || c15 == ']') {
                            c67054cM210231i = c67054cM210231i.m210231i();
                            c67054cM210231i.m210238p(j16);
                            if (c67054cM210231i instanceof C67055d) {
                                c67054cM210231i = c67054cM210231i.m210231i();
                                c67054cM210231i.m210238p(j16);
                            }
                        }
                    }
                    if (!c67054cM210231i.m210236n() && (!(c67054cM210231i instanceof C67055d) || ((C67055d) c67054cM210231i).f268437i.size() > 0)) {
                        c67054cM210231i = c67054cM210231i.m210231i();
                    }
                    i17++;
                    i15 = i14;
                    z14 = false;
                }
            } else if (c15 == ']') {
                c67054cM210231i.m210238p(i17 - 1);
            } else {
                c67054cM210231i = m210248b(i17, c15, c67054cM210231i, charArray);
            }
            i14 = i15;
            if (!c67054cM210231i.m210236n()) {
            }
            i17++;
            i15 = i14;
            z14 = false;
        }
        while (c67054cM210231i != null && !c67054cM210231i.m210236n()) {
            if (c67054cM210231i instanceof C67059h) {
                c67054cM210231i.m210240s(((int) c67054cM210231i.f268439e) + 1);
            }
            c67054cM210231i.m210238p(length - 1);
            c67054cM210231i = c67054cM210231i.m210231i();
        }
        if (f268448d) {
            System.out.println("Root: " + c67057fM210245P.mo210212t());
        }
        return c67057fM210245P;
    }
}
