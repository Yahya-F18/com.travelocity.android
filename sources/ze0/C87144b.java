package ze0;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import ze0.C87149g;
import ze0.C87152j;

/* compiled from: CSSParser.java */
/* renamed from: ze0.b */
/* loaded from: classes17.dex */
public class C87144b {

    /* renamed from: a */
    public f f360229a;

    /* renamed from: b */
    public u f360230b;

    /* renamed from: c */
    public boolean f360231c;

    /* compiled from: CSSParser.java */
    /* renamed from: ze0.b$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f360232a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f360233b;

        static {
            int[] iArr = new int[j.values().length];
            f360233b = iArr;
            try {
                iArr[j.first_child.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f360233b[j.last_child.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f360233b[j.only_child.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f360233b[j.first_of_type.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f360233b[j.last_of_type.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f360233b[j.only_of_type.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f360233b[j.root.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f360233b[j.empty.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f360233b[j.nth_child.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f360233b[j.nth_last_child.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f360233b[j.nth_of_type.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f360233b[j.nth_last_of_type.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f360233b[j.not.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f360233b[j.target.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f360233b[j.lang.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f360233b[j.link.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f360233b[j.visited.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f360233b[j.hover.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f360233b[j.active.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f360233b[j.focus.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f360233b[j.enabled.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f360233b[j.disabled.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f360233b[j.checked.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f360233b[j.indeterminate.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            int[] iArr2 = new int[c.values().length];
            f360232a = iArr2;
            try {
                iArr2[c.EQUALS.ordinal()] = 1;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f360232a[c.INCLUDES.ordinal()] = 2;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f360232a[c.DASHMATCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* compiled from: CSSParser.java */
    /* renamed from: ze0.b$b */
    public static class b {

        /* renamed from: a */
        public final String f360234a;

        /* renamed from: b */
        public final c f360235b;

        /* renamed from: c */
        public final String f360236c;

        public b(String str, c cVar, String str2) {
            this.f360234a = str;
            this.f360235b = cVar;
            this.f360236c = str2;
        }
    }

    /* compiled from: CSSParser.java */
    /* renamed from: ze0.b$c */
    public enum c {
        EXISTS,
        EQUALS,
        INCLUDES,
        DASHMATCH
    }

    /* compiled from: CSSParser.java */
    /* renamed from: ze0.b$d */
    public static class d extends C87152j.i {

        /* compiled from: CSSParser.java */
        /* renamed from: ze0.b$d$a */
        public static class a {

            /* renamed from: a */
            public int f360242a;

            /* renamed from: b */
            public int f360243b;

            public a(int i14, int i15) {
                this.f360242a = i14;
                this.f360243b = i15;
            }
        }

        public d(String str) {
            super(str.replaceAll("(?s)/\\*.*?\\*/", ""));
        }

        /* renamed from: C */
        public final int m273476C(int i14) {
            if (i14 >= 48 && i14 <= 57) {
                return i14 - 48;
            }
            if (i14 >= 65 && i14 <= 70) {
                return i14 - 55;
            }
            if (i14 < 97 || i14 > 102) {
                return -1;
            }
            return i14 - 87;
        }

        /* renamed from: D */
        public final a m273477D() throws C87143a {
            C87145c c87145cM273509c;
            a aVar;
            if (m273832h()) {
                return null;
            }
            int i14 = this.f360771b;
            if (!m273830f('(')) {
                return null;
            }
            m273824A();
            int i15 = 1;
            if (m273831g("odd")) {
                aVar = new a(2, 1);
            } else {
                if (m273831g("even")) {
                    aVar = new a(2, 0);
                } else {
                    int i16 = (!m273830f('+') && m273830f('-')) ? -1 : 1;
                    C87145c c87145cM273509c2 = C87145c.m273509c(this.f360770a, this.f360771b, this.f360772c, false);
                    if (c87145cM273509c2 != null) {
                        this.f360771b = c87145cM273509c2.m273510a();
                    }
                    if (m273830f('n') || m273830f('N')) {
                        if (c87145cM273509c2 == null) {
                            c87145cM273509c2 = new C87145c(1L, this.f360771b);
                        }
                        m273824A();
                        boolean zM273830f = m273830f('+');
                        if (!zM273830f && (zM273830f = m273830f('-'))) {
                            i15 = -1;
                        }
                        if (zM273830f) {
                            m273824A();
                            c87145cM273509c = C87145c.m273509c(this.f360770a, this.f360771b, this.f360772c, false);
                            if (c87145cM273509c == null) {
                                this.f360771b = i14;
                                return null;
                            }
                            this.f360771b = c87145cM273509c.m273510a();
                            int i17 = i15;
                            i15 = i16;
                            i16 = i17;
                        } else {
                            int i18 = i15;
                            i15 = i16;
                            i16 = i18;
                            c87145cM273509c = null;
                        }
                    } else {
                        c87145cM273509c = c87145cM273509c2;
                        c87145cM273509c2 = null;
                    }
                    aVar = new a(c87145cM273509c2 == null ? 0 : i15 * c87145cM273509c2.m273511d(), c87145cM273509c != null ? i16 * c87145cM273509c.m273511d() : 0);
                }
            }
            m273824A();
            if (m273830f(')')) {
                return aVar;
            }
            this.f360771b = i14;
            return null;
        }

        /* renamed from: E */
        public final String m273478E() {
            if (m273832h()) {
                return null;
            }
            String strM273841q = m273841q();
            return strM273841q != null ? strM273841q : m273481H();
        }

        /* renamed from: F */
        public String m273479F() {
            int iM273476C;
            if (m273832h()) {
                return null;
            }
            char cCharAt = this.f360770a.charAt(this.f360771b);
            if (cCharAt != '\'' && cCharAt != '\"') {
                return null;
            }
            StringBuilder sb4 = new StringBuilder();
            this.f360771b++;
            int iIntValue = m273836l().intValue();
            while (iIntValue != -1 && iIntValue != cCharAt) {
                if (iIntValue == 92) {
                    iIntValue = m273836l().intValue();
                    if (iIntValue != -1) {
                        if (iIntValue == 10 || iIntValue == 13 || iIntValue == 12) {
                            iIntValue = m273836l().intValue();
                        } else {
                            int iM273476C2 = m273476C(iIntValue);
                            if (iM273476C2 != -1) {
                                for (int i14 = 1; i14 <= 5 && (iM273476C = m273476C((iIntValue = m273836l().intValue()))) != -1; i14++) {
                                    iM273476C2 = (iM273476C2 * 16) + iM273476C;
                                }
                                sb4.append((char) iM273476C2);
                            }
                        }
                    }
                }
                sb4.append((char) iIntValue);
                iIntValue = m273836l().intValue();
            }
            return sb4.toString();
        }

        /* renamed from: G */
        public final List<String> m273480G() throws C87143a {
            if (m273832h()) {
                return null;
            }
            int i14 = this.f360771b;
            if (!m273830f('(')) {
                return null;
            }
            m273824A();
            ArrayList arrayList = null;
            do {
                String strM273481H = m273481H();
                if (strM273481H == null) {
                    this.f360771b = i14;
                    return null;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(strM273481H);
                m273824A();
            } while (m273850z());
            if (m273830f(')')) {
                return arrayList;
            }
            this.f360771b = i14;
            return null;
        }

        /* renamed from: H */
        public String m273481H() {
            int iM273489P = m273489P();
            int i14 = this.f360771b;
            if (iM273489P == i14) {
                return null;
            }
            String strSubstring = this.f360770a.substring(i14, iM273489P);
            this.f360771b = iM273489P;
            return strSubstring;
        }

        /* renamed from: I */
        public String m273482I() {
            char cCharAt;
            int iM273476C;
            StringBuilder sb4 = new StringBuilder();
            while (!m273832h() && (cCharAt = this.f360770a.charAt(this.f360771b)) != '\'' && cCharAt != '\"' && cCharAt != '(' && cCharAt != ')' && !m273835k(cCharAt) && !Character.isISOControl((int) cCharAt)) {
                this.f360771b++;
                if (cCharAt == '\\') {
                    if (!m273832h()) {
                        String str = this.f360770a;
                        int i14 = this.f360771b;
                        this.f360771b = i14 + 1;
                        cCharAt = str.charAt(i14);
                        if (cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\f') {
                            int iM273476C2 = m273476C(cCharAt);
                            if (iM273476C2 != -1) {
                                for (int i15 = 1; i15 <= 5 && !m273832h() && (iM273476C = m273476C(this.f360770a.charAt(this.f360771b))) != -1; i15++) {
                                    this.f360771b++;
                                    iM273476C2 = (iM273476C2 * 16) + iM273476C;
                                }
                                sb4.append((char) iM273476C2);
                            }
                        }
                    }
                }
                sb4.append(cCharAt);
            }
            if (sb4.length() == 0) {
                return null;
            }
            return sb4.toString();
        }

        /* renamed from: J */
        public String m273483J() {
            if (m273832h()) {
                return null;
            }
            int i14 = this.f360771b;
            int iCharAt = this.f360770a.charAt(i14);
            int i15 = i14;
            while (iCharAt != -1 && iCharAt != 59 && iCharAt != 125 && iCharAt != 33 && !m273834j(iCharAt)) {
                if (!m273835k(iCharAt)) {
                    i15 = this.f360771b + 1;
                }
                iCharAt = m273825a();
            }
            if (this.f360771b > i14) {
                return this.f360770a.substring(i14, i15);
            }
            this.f360771b = i14;
            return null;
        }

        /* renamed from: K */
        public final List<s> m273484K() throws C87143a {
            List<t> list;
            List<g> list2;
            if (m273832h()) {
                return null;
            }
            int i14 = this.f360771b;
            if (!m273830f('(')) {
                return null;
            }
            m273824A();
            List<s> listM273485L = m273485L();
            if (listM273485L == null) {
                this.f360771b = i14;
                return null;
            }
            if (!m273830f(')')) {
                this.f360771b = i14;
                return null;
            }
            Iterator<s> it = listM273485L.iterator();
            while (it.hasNext() && (list = it.next().f360301a) != null) {
                Iterator<t> it4 = list.iterator();
                while (it4.hasNext() && (list2 = it4.next().f360306d) != null) {
                    Iterator<g> it5 = list2.iterator();
                    while (it5.hasNext()) {
                        if (it5.next() instanceof k) {
                            return null;
                        }
                    }
                }
            }
            return listM273485L;
        }

        /* renamed from: L */
        public final List<s> m273485L() throws C87143a {
            a aVar = null;
            if (m273832h()) {
                return null;
            }
            ArrayList arrayList = new ArrayList(1);
            s sVar = new s(aVar);
            while (!m273832h() && m273486M(sVar)) {
                if (m273850z()) {
                    arrayList.add(sVar);
                    sVar = new s(aVar);
                }
            }
            if (!sVar.m273504f()) {
                arrayList.add(sVar);
            }
            return arrayList;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
        /* renamed from: M */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean m273486M(ze0.C87144b.s r11) throws ze0.C87143a {
            /*
                Method dump skipped, instructions count: 312
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ze0.C87144b.d.m273486M(ze0.b$s):boolean");
        }

        /* renamed from: N */
        public String m273487N() {
            if (m273832h()) {
                return null;
            }
            int i14 = this.f360771b;
            if (!m273831g("url(")) {
                return null;
            }
            m273824A();
            String strM273479F = m273479F();
            if (strM273479F == null) {
                strM273479F = m273482I();
            }
            if (strM273479F == null) {
                this.f360771b = i14;
                return null;
            }
            m273824A();
            if (m273832h() || m273831g(")")) {
                return strM273479F;
            }
            this.f360771b = i14;
            return null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: O */
        public final void m273488O(s sVar, t tVar) throws C87143a {
            g mVar;
            h hVar;
            h hVar2;
            String strM273481H = m273481H();
            if (strM273481H == null) {
                throw new C87143a("Invalid pseudo class");
            }
            j jVarM273491a = j.m273491a(strM273481H);
            a aVar = null;
            switch (a.f360233b[jVarM273491a.ordinal()]) {
                case 1:
                    h hVar3 = new h(0, 1, true, false, null);
                    sVar.m273500b();
                    hVar2 = hVar3;
                    mVar = hVar2;
                    tVar.m273507b(mVar);
                    return;
                case 2:
                    h hVar4 = new h(0, 1, false, false, null);
                    sVar.m273500b();
                    mVar = hVar4;
                    tVar.m273507b(mVar);
                    return;
                case 3:
                    mVar = new m(false, null);
                    sVar.m273500b();
                    tVar.m273507b(mVar);
                    return;
                case 4:
                    hVar = new h(0, 1, true, true, tVar.f360304b);
                    sVar.m273500b();
                    mVar = hVar;
                    tVar.m273507b(mVar);
                    return;
                case 5:
                    h hVar5 = new h(0, 1, false, true, tVar.f360304b);
                    sVar.m273500b();
                    mVar = hVar5;
                    tVar.m273507b(mVar);
                    return;
                case 6:
                    mVar = new m(true, tVar.f360304b);
                    sVar.m273500b();
                    tVar.m273507b(mVar);
                    return;
                case 7:
                    mVar = new n(aVar);
                    sVar.m273500b();
                    tVar.m273507b(mVar);
                    return;
                case 8:
                    mVar = new i(aVar);
                    sVar.m273500b();
                    tVar.m273507b(mVar);
                    return;
                case 9:
                case 10:
                case 11:
                case 12:
                    boolean z14 = jVarM273491a == j.nth_child || jVarM273491a == j.nth_of_type;
                    boolean z15 = jVarM273491a == j.nth_of_type || jVarM273491a == j.nth_last_of_type;
                    a aVarM273477D = m273477D();
                    if (aVarM273477D == null) {
                        throw new C87143a("Invalid or missing parameter section for pseudo class: " + strM273481H);
                    }
                    hVar = new h(aVarM273477D.f360242a, aVarM273477D.f360243b, z14, z15, tVar.f360304b);
                    sVar.m273500b();
                    mVar = hVar;
                    tVar.m273507b(mVar);
                    return;
                case 13:
                    List<s> listM273484K = m273484K();
                    if (listM273484K == null) {
                        throw new C87143a("Invalid or missing parameter section for pseudo class: " + strM273481H);
                    }
                    k kVar = new k(listM273484K);
                    sVar.f360302b = kVar.m273492b();
                    hVar2 = kVar;
                    mVar = hVar2;
                    tVar.m273507b(mVar);
                    return;
                case 14:
                    mVar = new o(aVar);
                    sVar.m273500b();
                    tVar.m273507b(mVar);
                    return;
                case 15:
                    m273480G();
                    mVar = new l(strM273481H);
                    sVar.m273500b();
                    tVar.m273507b(mVar);
                    return;
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case ConnectionResult.API_DISABLED /* 23 */:
                case 24:
                    mVar = new l(strM273481H);
                    sVar.m273500b();
                    tVar.m273507b(mVar);
                    return;
                default:
                    throw new C87143a("Unsupported pseudo class: " + strM273481H);
            }
        }

        /* renamed from: P */
        public final int m273489P() {
            int i14;
            if (m273832h()) {
                return this.f360771b;
            }
            int i15 = this.f360771b;
            int iCharAt = this.f360770a.charAt(i15);
            if (iCharAt == 45) {
                iCharAt = m273825a();
            }
            if ((iCharAt < 65 || iCharAt > 90) && ((iCharAt < 97 || iCharAt > 122) && iCharAt != 95)) {
                i14 = i15;
            } else {
                int iM273825a = m273825a();
                while (true) {
                    if ((iM273825a < 65 || iM273825a > 90) && ((iM273825a < 97 || iM273825a > 122) && !((iM273825a >= 48 && iM273825a <= 57) || iM273825a == 45 || iM273825a == 95))) {
                        break;
                    }
                    iM273825a = m273825a();
                }
                i14 = this.f360771b;
            }
            this.f360771b = i15;
            return i14;
        }
    }

    /* compiled from: CSSParser.java */
    /* renamed from: ze0.b$e */
    public enum e {
        DESCENDANT,
        CHILD,
        FOLLOWS
    }

    /* compiled from: CSSParser.java */
    /* renamed from: ze0.b$f */
    public enum f {
        all,
        aural,
        braille,
        embossed,
        handheld,
        print,
        projection,
        screen,
        speech,
        tty,
        tv
    }

    /* compiled from: CSSParser.java */
    /* renamed from: ze0.b$g */
    public interface g {
        /* renamed from: a */
        boolean mo273490a(q qVar, C87149g.l0 l0Var);
    }

    /* compiled from: CSSParser.java */
    /* renamed from: ze0.b$h */
    public static class h implements g {

        /* renamed from: a */
        public int f360260a;

        /* renamed from: b */
        public int f360261b;

        /* renamed from: c */
        public boolean f360262c;

        /* renamed from: d */
        public boolean f360263d;

        /* renamed from: e */
        public String f360264e;

        public h(int i14, int i15, boolean z14, boolean z15, String str) {
            this.f360260a = i14;
            this.f360261b = i15;
            this.f360262c = z14;
            this.f360263d = z15;
            this.f360264e = str;
        }

        @Override // ze0.C87144b.g
        /* renamed from: a */
        public boolean mo273490a(q qVar, C87149g.l0 l0Var) {
            int i14;
            int i15;
            String strMo273551n = (this.f360263d && this.f360264e == null) ? l0Var.mo273551n() : this.f360264e;
            C87149g.j0 j0Var = l0Var.f360514b;
            if (j0Var != null) {
                Iterator<C87149g.n0> it = j0Var.mo273557c().iterator();
                i14 = 0;
                i15 = 0;
                while (it.hasNext()) {
                    C87149g.l0 l0Var2 = (C87149g.l0) it.next();
                    if (l0Var2 == l0Var) {
                        i14 = i15;
                    }
                    if (strMo273551n == null || l0Var2.mo273551n().equals(strMo273551n)) {
                        i15++;
                    }
                }
            } else {
                i14 = 0;
                i15 = 1;
            }
            int i16 = this.f360262c ? i14 + 1 : i15 - i14;
            int i17 = this.f360260a;
            if (i17 == 0) {
                return i16 == this.f360261b;
            }
            int i18 = this.f360261b;
            return (i16 - i18) % i17 == 0 && (Integer.signum(i16 - i18) == 0 || Integer.signum(i16 - this.f360261b) == Integer.signum(this.f360260a));
        }

        public String toString() {
            String str = this.f360262c ? "" : "last-";
            return this.f360263d ? String.format("nth-%schild(%dn%+d of type <%s>)", str, Integer.valueOf(this.f360260a), Integer.valueOf(this.f360261b), this.f360264e) : String.format("nth-%schild(%dn%+d)", str, Integer.valueOf(this.f360260a), Integer.valueOf(this.f360261b));
        }
    }

    /* compiled from: CSSParser.java */
    /* renamed from: ze0.b$i */
    public static class i implements g {
        public i() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // ze0.C87144b.g
        /* renamed from: a */
        public boolean mo273490a(q qVar, C87149g.l0 l0Var) {
            return !(l0Var instanceof C87149g.j0) || ((C87149g.j0) l0Var).mo273557c().size() == 0;
        }

        public String toString() {
            return "empty";
        }

        public /* synthetic */ i(a aVar) {
            this();
        }
    }

    /* compiled from: CSSParser.java */
    /* renamed from: ze0.b$j */
    public enum j {
        target,
        root,
        nth_child,
        nth_last_child,
        nth_of_type,
        nth_last_of_type,
        first_child,
        last_child,
        first_of_type,
        last_of_type,
        only_child,
        only_of_type,
        empty,
        not,
        lang,
        link,
        visited,
        hover,
        active,
        focus,
        enabled,
        disabled,
        checked,
        indeterminate,
        UNSUPPORTED;


        /* renamed from: C */
        public static final Map<String, j> f360267C = new HashMap();

        static {
            for (j jVar : values()) {
                if (jVar != UNSUPPORTED) {
                    f360267C.put(jVar.name().replace('_', '-'), jVar);
                }
            }
        }

        /* renamed from: a */
        public static j m273491a(String str) {
            j jVar = f360267C.get(str);
            return jVar != null ? jVar : UNSUPPORTED;
        }
    }

    /* compiled from: CSSParser.java */
    /* renamed from: ze0.b$k */
    public static class k implements g {

        /* renamed from: a */
        public List<s> f360292a;

        public k(List<s> list) {
            this.f360292a = list;
        }

        @Override // ze0.C87144b.g
        /* renamed from: a */
        public boolean mo273490a(q qVar, C87149g.l0 l0Var) {
            Iterator<s> it = this.f360292a.iterator();
            while (it.hasNext()) {
                if (C87144b.m273465l(qVar, it.next(), l0Var)) {
                    return false;
                }
            }
            return true;
        }

        /* renamed from: b */
        public int m273492b() {
            Iterator<s> it = this.f360292a.iterator();
            int i14 = Integer.MIN_VALUE;
            while (it.hasNext()) {
                int i15 = it.next().f360302b;
                if (i15 > i14) {
                    i14 = i15;
                }
            }
            return i14;
        }

        public String toString() {
            return "not(" + this.f360292a + ")";
        }
    }

    /* compiled from: CSSParser.java */
    /* renamed from: ze0.b$l */
    public static class l implements g {

        /* renamed from: a */
        public String f360293a;

        public l(String str) {
            this.f360293a = str;
        }

        @Override // ze0.C87144b.g
        /* renamed from: a */
        public boolean mo273490a(q qVar, C87149g.l0 l0Var) {
            return false;
        }

        public String toString() {
            return this.f360293a;
        }
    }

    /* compiled from: CSSParser.java */
    /* renamed from: ze0.b$m */
    public static class m implements g {

        /* renamed from: a */
        public boolean f360294a;

        /* renamed from: b */
        public String f360295b;

        public m(boolean z14, String str) {
            this.f360294a = z14;
            this.f360295b = str;
        }

        @Override // ze0.C87144b.g
        /* renamed from: a */
        public boolean mo273490a(q qVar, C87149g.l0 l0Var) {
            int i14;
            String strMo273551n = (this.f360294a && this.f360295b == null) ? l0Var.mo273551n() : this.f360295b;
            C87149g.j0 j0Var = l0Var.f360514b;
            if (j0Var != null) {
                Iterator<C87149g.n0> it = j0Var.mo273557c().iterator();
                i14 = 0;
                while (it.hasNext()) {
                    C87149g.l0 l0Var2 = (C87149g.l0) it.next();
                    if (strMo273551n == null || l0Var2.mo273551n().equals(strMo273551n)) {
                        i14++;
                    }
                }
            } else {
                i14 = 1;
            }
            return i14 == 1;
        }

        public String toString() {
            return this.f360294a ? String.format("only-of-type <%s>", this.f360295b) : String.format("only-child", new Object[0]);
        }
    }

    /* compiled from: CSSParser.java */
    /* renamed from: ze0.b$n */
    public static class n implements g {
        public n() {
        }

        @Override // ze0.C87144b.g
        /* renamed from: a */
        public boolean mo273490a(q qVar, C87149g.l0 l0Var) {
            return l0Var.f360514b == null;
        }

        public String toString() {
            return "root";
        }

        public /* synthetic */ n(a aVar) {
            this();
        }
    }

    /* compiled from: CSSParser.java */
    /* renamed from: ze0.b$o */
    public static class o implements g {
        public o() {
        }

        @Override // ze0.C87144b.g
        /* renamed from: a */
        public boolean mo273490a(q qVar, C87149g.l0 l0Var) {
            return qVar != null && l0Var == qVar.f360299a;
        }

        public String toString() {
            return "target";
        }

        public /* synthetic */ o(a aVar) {
            this();
        }
    }

    /* compiled from: CSSParser.java */
    /* renamed from: ze0.b$p */
    public static class p {

        /* renamed from: a */
        public s f360296a;

        /* renamed from: b */
        public C87149g.e0 f360297b;

        /* renamed from: c */
        public u f360298c;

        public p(s sVar, C87149g.e0 e0Var, u uVar) {
            this.f360296a = sVar;
            this.f360297b = e0Var;
            this.f360298c = uVar;
        }

        public String toString() {
            return String.valueOf(this.f360296a) + " {...} (src=" + this.f360298c + ")";
        }
    }

    /* compiled from: CSSParser.java */
    /* renamed from: ze0.b$q */
    public static class q {

        /* renamed from: a */
        public C87149g.l0 f360299a;

        public String toString() {
            C87149g.l0 l0Var = this.f360299a;
            return l0Var != null ? String.format("<%s id=\"%s\">", l0Var.mo273551n(), this.f360299a.f360503c) : "";
        }
    }

    /* compiled from: CSSParser.java */
    /* renamed from: ze0.b$r */
    public static class r {

        /* renamed from: a */
        public List<p> f360300a = null;

        /* renamed from: a */
        public void m273493a(p pVar) {
            if (this.f360300a == null) {
                this.f360300a = new ArrayList();
            }
            for (int i14 = 0; i14 < this.f360300a.size(); i14++) {
                if (this.f360300a.get(i14).f360296a.f360302b > pVar.f360296a.f360302b) {
                    this.f360300a.add(i14, pVar);
                    return;
                }
            }
            this.f360300a.add(pVar);
        }

        /* renamed from: b */
        public void m273494b(r rVar) {
            if (rVar.f360300a == null) {
                return;
            }
            if (this.f360300a == null) {
                this.f360300a = new ArrayList(rVar.f360300a.size());
            }
            Iterator<p> it = rVar.f360300a.iterator();
            while (it.hasNext()) {
                m273493a(it.next());
            }
        }

        /* renamed from: c */
        public List<p> m273495c() {
            return this.f360300a;
        }

        /* renamed from: d */
        public boolean m273496d() {
            List<p> list = this.f360300a;
            return list == null || list.isEmpty();
        }

        /* renamed from: e */
        public void m273497e(u uVar) {
            List<p> list = this.f360300a;
            if (list == null) {
                return;
            }
            Iterator<p> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().f360298c == uVar) {
                    it.remove();
                }
            }
        }

        /* renamed from: f */
        public int m273498f() {
            List<p> list = this.f360300a;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public String toString() {
            if (this.f360300a == null) {
                return "";
            }
            StringBuilder sb4 = new StringBuilder();
            Iterator<p> it = this.f360300a.iterator();
            while (it.hasNext()) {
                sb4.append(it.next().toString());
                sb4.append('\n');
            }
            return sb4.toString();
        }
    }

    /* compiled from: CSSParser.java */
    /* renamed from: ze0.b$t */
    public static class t {

        /* renamed from: a */
        public e f360303a;

        /* renamed from: b */
        public String f360304b;

        /* renamed from: c */
        public List<b> f360305c = null;

        /* renamed from: d */
        public List<g> f360306d = null;

        public t(e eVar, String str) {
            this.f360303a = null;
            this.f360304b = null;
            this.f360303a = eVar == null ? e.DESCENDANT : eVar;
            this.f360304b = str;
        }

        /* renamed from: a */
        public void m273506a(String str, c cVar, String str2) {
            if (this.f360305c == null) {
                this.f360305c = new ArrayList();
            }
            this.f360305c.add(new b(str, cVar, str2));
        }

        /* renamed from: b */
        public void m273507b(g gVar) {
            if (this.f360306d == null) {
                this.f360306d = new ArrayList();
            }
            this.f360306d.add(gVar);
        }

        public String toString() {
            StringBuilder sb4 = new StringBuilder();
            e eVar = this.f360303a;
            if (eVar == e.CHILD) {
                sb4.append("> ");
            } else if (eVar == e.FOLLOWS) {
                sb4.append("+ ");
            }
            String str = this.f360304b;
            if (str == null) {
                str = "*";
            }
            sb4.append(str);
            List<b> list = this.f360305c;
            if (list != null) {
                for (b bVar : list) {
                    sb4.append('[');
                    sb4.append(bVar.f360234a);
                    int i14 = a.f360232a[bVar.f360235b.ordinal()];
                    if (i14 == 1) {
                        sb4.append('=');
                        sb4.append(bVar.f360236c);
                    } else if (i14 == 2) {
                        sb4.append("~=");
                        sb4.append(bVar.f360236c);
                    } else if (i14 == 3) {
                        sb4.append("|=");
                        sb4.append(bVar.f360236c);
                    }
                    sb4.append(']');
                }
            }
            List<g> list2 = this.f360306d;
            if (list2 != null) {
                for (g gVar : list2) {
                    sb4.append(':');
                    sb4.append(gVar);
                }
            }
            return sb4.toString();
        }
    }

    /* compiled from: CSSParser.java */
    /* renamed from: ze0.b$u */
    public enum u {
        Document,
        RenderOptions
    }

    public C87144b(u uVar) {
        this(f.screen, uVar);
    }

    /* renamed from: a */
    public static int m273459a(List<C87149g.j0> list, int i14, C87149g.l0 l0Var) {
        int i15 = 0;
        if (i14 < 0) {
            return 0;
        }
        C87149g.j0 j0Var = list.get(i14);
        C87149g.j0 j0Var2 = l0Var.f360514b;
        if (j0Var != j0Var2) {
            return -1;
        }
        Iterator<C87149g.n0> it = j0Var2.mo273557c().iterator();
        while (it.hasNext()) {
            if (it.next() == l0Var) {
                return i15;
            }
            i15++;
        }
        return -1;
    }

    /* renamed from: b */
    public static boolean m273460b(String str, f fVar) {
        d dVar = new d(str);
        dVar.m273824A();
        return m273461c(m273463h(dVar), fVar);
    }

    /* renamed from: c */
    public static boolean m273461c(List<f> list, f fVar) {
        for (f fVar2 : list) {
            if (fVar2 == f.all || fVar2 == fVar) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public static List<String> m273462f(String str) {
        d dVar = new d(str);
        ArrayList arrayList = null;
        while (!dVar.m273832h()) {
            String strM273842r = dVar.m273842r();
            if (strM273842r != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(strM273842r);
                dVar.m273824A();
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public static List<f> m273463h(d dVar) {
        String strM273847w;
        ArrayList arrayList = new ArrayList();
        while (!dVar.m273832h() && (strM273847w = dVar.m273847w()) != null) {
            try {
                arrayList.add(f.valueOf(strM273847w));
            } catch (IllegalArgumentException unused) {
            }
            if (!dVar.m273850z()) {
                break;
            }
        }
        return arrayList;
    }

    /* renamed from: k */
    public static boolean m273464k(q qVar, s sVar, int i14, List<C87149g.j0> list, int i15, C87149g.l0 l0Var) {
        t tVarM273503e = sVar.m273503e(i14);
        if (!m273467n(qVar, tVarM273503e, list, i15, l0Var)) {
            return false;
        }
        e eVar = tVarM273503e.f360303a;
        if (eVar == e.DESCENDANT) {
            if (i14 == 0) {
                return true;
            }
            while (i15 >= 0) {
                if (m273466m(qVar, sVar, i14 - 1, list, i15)) {
                    return true;
                }
                i15--;
            }
            return false;
        }
        if (eVar == e.CHILD) {
            return m273466m(qVar, sVar, i14 - 1, list, i15);
        }
        int iM273459a = m273459a(list, i15, l0Var);
        if (iM273459a <= 0) {
            return false;
        }
        return m273464k(qVar, sVar, i14 - 1, list, i15, (C87149g.l0) l0Var.f360514b.mo273557c().get(iM273459a - 1));
    }

    /* renamed from: l */
    public static boolean m273465l(q qVar, s sVar, C87149g.l0 l0Var) {
        ArrayList arrayList = new ArrayList();
        for (Object obj = l0Var.f360514b; obj != null; obj = ((C87149g.n0) obj).f360514b) {
            arrayList.add(0, obj);
        }
        int size = arrayList.size() - 1;
        return sVar.m273505g() == 1 ? m273467n(qVar, sVar.m273503e(0), arrayList, size, l0Var) : m273464k(qVar, sVar, sVar.m273505g() - 1, arrayList, size, l0Var);
    }

    /* renamed from: m */
    public static boolean m273466m(q qVar, s sVar, int i14, List<C87149g.j0> list, int i15) {
        t tVarM273503e = sVar.m273503e(i14);
        C87149g.l0 l0Var = (C87149g.l0) list.get(i15);
        if (!m273467n(qVar, tVarM273503e, list, i15, l0Var)) {
            return false;
        }
        e eVar = tVarM273503e.f360303a;
        if (eVar == e.DESCENDANT) {
            if (i14 == 0) {
                return true;
            }
            while (i15 > 0) {
                i15--;
                if (m273466m(qVar, sVar, i14 - 1, list, i15)) {
                    return true;
                }
            }
            return false;
        }
        if (eVar == e.CHILD) {
            return m273466m(qVar, sVar, i14 - 1, list, i15 - 1);
        }
        int iM273459a = m273459a(list, i15, l0Var);
        if (iM273459a <= 0) {
            return false;
        }
        return m273464k(qVar, sVar, i14 - 1, list, i15, (C87149g.l0) l0Var.f360514b.mo273557c().get(iM273459a - 1));
    }

    /* renamed from: n */
    public static boolean m273467n(q qVar, t tVar, List<C87149g.j0> list, int i14, C87149g.l0 l0Var) {
        List<String> list2;
        String str = tVar.f360304b;
        if (str != null && !str.equals(l0Var.mo273551n().toLowerCase(Locale.US))) {
            return false;
        }
        List<b> list3 = tVar.f360305c;
        if (list3 != null) {
            for (b bVar : list3) {
                String str2 = bVar.f360234a;
                str2.getClass();
                if (str2.equals("id")) {
                    if (!bVar.f360236c.equals(l0Var.f360503c)) {
                        return false;
                    }
                } else if (!str2.equals("class") || (list2 = l0Var.f360507g) == null || !list2.contains(bVar.f360236c)) {
                    return false;
                }
            }
        }
        List<g> list4 = tVar.f360306d;
        if (list4 == null) {
            return true;
        }
        Iterator<g> it = list4.iterator();
        while (it.hasNext()) {
            if (!it.next().mo273490a(qVar, l0Var)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: p */
    public static void m273468p(String str, Object... objArr) {
        Log.w("CSSParser", String.format(str, objArr));
    }

    /* renamed from: d */
    public r m273469d(String str) {
        d dVar = new d(str);
        dVar.m273824A();
        return m273473j(dVar);
    }

    /* renamed from: e */
    public final void m273470e(r rVar, d dVar) throws C87143a {
        String strM273481H = dVar.m273481H();
        dVar.m273824A();
        if (strM273481H == null) {
            throw new C87143a("Invalid '@' rule");
        }
        if (!this.f360231c && strM273481H.equals("media")) {
            List<f> listM273463h = m273463h(dVar);
            if (!dVar.m273830f('{')) {
                throw new C87143a("Invalid @media rule: missing rule set");
            }
            dVar.m273824A();
            if (m273461c(listM273463h, this.f360229a)) {
                this.f360231c = true;
                rVar.m273494b(m273473j(dVar));
                this.f360231c = false;
            } else {
                m273473j(dVar);
            }
            if (!dVar.m273832h() && !dVar.m273830f('}')) {
                throw new C87143a("Invalid @media rule: expected '}' at end of rule set");
            }
        } else if (this.f360231c || !strM273481H.equals("import")) {
            m273468p("Ignoring @%s rule", strM273481H);
            m273474o(dVar);
        } else {
            String strM273487N = dVar.m273487N();
            if (strM273487N == null) {
                strM273487N = dVar.m273479F();
            }
            if (strM273487N == null) {
                throw new C87143a("Invalid @import rule: expected string or url()");
            }
            dVar.m273824A();
            m273463h(dVar);
            if (!dVar.m273832h() && !dVar.m273830f(';')) {
                throw new C87143a("Invalid @media rule: expected '}' at end of rule set");
            }
            C87149g.m273524k();
        }
        dVar.m273824A();
    }

    /* renamed from: g */
    public final C87149g.e0 m273471g(d dVar) throws C87143a {
        C87149g.e0 e0Var = new C87149g.e0();
        do {
            String strM273481H = dVar.m273481H();
            dVar.m273824A();
            if (!dVar.m273830f(':')) {
                throw new C87143a("Expected ':'");
            }
            dVar.m273824A();
            String strM273483J = dVar.m273483J();
            if (strM273483J == null) {
                throw new C87143a("Expected property value");
            }
            dVar.m273824A();
            if (dVar.m273830f('!')) {
                dVar.m273824A();
                if (!dVar.m273831g("important")) {
                    throw new C87143a("Malformed rule set: found unexpected '!'");
                }
                dVar.m273824A();
            }
            dVar.m273830f(';');
            C87152j.m273714S0(e0Var, strM273481H, strM273483J);
            dVar.m273824A();
            if (dVar.m273832h()) {
                break;
            }
        } while (!dVar.m273830f('}'));
        return e0Var;
    }

    /* renamed from: i */
    public final boolean m273472i(r rVar, d dVar) throws C87143a {
        List listM273485L = dVar.m273485L();
        if (listM273485L == null || listM273485L.isEmpty()) {
            return false;
        }
        if (!dVar.m273830f('{')) {
            throw new C87143a("Malformed rule block: expected '{'");
        }
        dVar.m273824A();
        C87149g.e0 e0VarM273471g = m273471g(dVar);
        dVar.m273824A();
        Iterator it = listM273485L.iterator();
        while (it.hasNext()) {
            rVar.m273493a(new p((s) it.next(), e0VarM273471g, this.f360230b));
        }
        return true;
    }

    /* renamed from: j */
    public final r m273473j(d dVar) {
        r rVar = new r();
        while (!dVar.m273832h()) {
            try {
                if (!dVar.m273831g("<!--") && !dVar.m273831g("-->")) {
                    if (!dVar.m273830f('@')) {
                        if (!m273472i(rVar, dVar)) {
                            break;
                        }
                    } else {
                        m273470e(rVar, dVar);
                    }
                }
            } catch (C87143a e14) {
                Log.e("CSSParser", "CSS parser terminated early due to error: " + e14.getMessage());
                return rVar;
            }
        }
        return rVar;
    }

    /* renamed from: o */
    public final void m273474o(d dVar) {
        int i14 = 0;
        while (!dVar.m273832h()) {
            int iIntValue = dVar.m273836l().intValue();
            if (iIntValue == 59 && i14 == 0) {
                return;
            }
            if (iIntValue == 123) {
                i14++;
            } else if (iIntValue == 125 && i14 > 0 && i14 - 1 == 0) {
                return;
            }
        }
    }

    public C87144b(f fVar, u uVar) {
        this.f360231c = false;
        this.f360229a = fVar;
        this.f360230b = uVar;
    }

    /* compiled from: CSSParser.java */
    /* renamed from: ze0.b$s */
    public static class s {

        /* renamed from: a */
        public List<t> f360301a;

        /* renamed from: b */
        public int f360302b;

        public s() {
            this.f360301a = null;
            this.f360302b = 0;
        }

        /* renamed from: a */
        public void m273499a(t tVar) {
            if (this.f360301a == null) {
                this.f360301a = new ArrayList();
            }
            this.f360301a.add(tVar);
        }

        /* renamed from: b */
        public void m273500b() {
            this.f360302b += 1000;
        }

        /* renamed from: c */
        public void m273501c() {
            this.f360302b++;
        }

        /* renamed from: d */
        public void m273502d() {
            this.f360302b += 1000000;
        }

        /* renamed from: e */
        public t m273503e(int i14) {
            return this.f360301a.get(i14);
        }

        /* renamed from: f */
        public boolean m273504f() {
            List<t> list = this.f360301a;
            return list == null || list.isEmpty();
        }

        /* renamed from: g */
        public int m273505g() {
            List<t> list = this.f360301a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        public String toString() {
            StringBuilder sb4 = new StringBuilder();
            Iterator<t> it = this.f360301a.iterator();
            while (it.hasNext()) {
                sb4.append(it.next());
                sb4.append(' ');
            }
            sb4.append('[');
            sb4.append(this.f360302b);
            sb4.append(']');
            return sb4.toString();
        }

        public /* synthetic */ s(a aVar) {
            this();
        }
    }
}
