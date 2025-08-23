package jr3;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: Phrase.java */
/* renamed from: jr3.a */
/* loaded from: classes11.dex */
public final class C37921a {

    /* renamed from: a */
    public final CharSequence f145768a;

    /* renamed from: b */
    public final Set<String> f145769b = new HashSet();

    /* renamed from: c */
    public final Map<String, CharSequence> f145770c = new HashMap();

    /* renamed from: d */
    public CharSequence f145771d;

    /* renamed from: e */
    public d f145772e;

    /* renamed from: f */
    public char f145773f;

    /* renamed from: g */
    public int f145774g;

    /* compiled from: Phrase.java */
    /* renamed from: jr3.a$a */
    public static class a extends d {

        /* renamed from: c */
        public final String f145775c;

        /* renamed from: d */
        public CharSequence f145776d;

        public a(d dVar, String str) {
            super(dVar);
            this.f145775c = str;
        }

        @Override // jr3.C37921a.d
        /* renamed from: b */
        public void mo113667b(SpannableStringBuilder spannableStringBuilder, Map<String, CharSequence> map) {
            this.f145776d = map.get(this.f145775c);
            int iM113670d = m113670d();
            spannableStringBuilder.replace(iM113670d, this.f145775c.length() + iM113670d + 2, this.f145776d);
        }

        @Override // jr3.C37921a.d
        /* renamed from: c */
        public int mo113668c() {
            return this.f145776d.length();
        }
    }

    /* compiled from: Phrase.java */
    /* renamed from: jr3.a$b */
    public static class b extends d {
        public b(d dVar) {
            super(dVar);
        }

        @Override // jr3.C37921a.d
        /* renamed from: b */
        public void mo113667b(SpannableStringBuilder spannableStringBuilder, Map<String, CharSequence> map) {
            int iM113670d = m113670d();
            spannableStringBuilder.replace(iM113670d, iM113670d + 2, "{");
        }

        @Override // jr3.C37921a.d
        /* renamed from: c */
        public int mo113668c() {
            return 1;
        }
    }

    /* compiled from: Phrase.java */
    /* renamed from: jr3.a$d */
    public static abstract class d {

        /* renamed from: a */
        public final d f145778a;

        /* renamed from: b */
        public d f145779b;

        public d(d dVar) {
            this.f145778a = dVar;
            if (dVar != null) {
                dVar.f145779b = this;
            }
        }

        /* renamed from: b */
        public abstract void mo113667b(SpannableStringBuilder spannableStringBuilder, Map<String, CharSequence> map);

        /* renamed from: c */
        public abstract int mo113668c();

        /* renamed from: d */
        public final int m113670d() {
            d dVar = this.f145778a;
            if (dVar == null) {
                return 0;
            }
            return dVar.m113670d() + this.f145778a.mo113668c();
        }
    }

    public C37921a(CharSequence charSequence) {
        this.f145773f = charSequence.length() > 0 ? charSequence.charAt(0) : (char) 0;
        this.f145768a = charSequence;
        d dVarM113666p = null;
        while (true) {
            dVarM113666p = m113666p(dVarM113666p);
            if (dVarM113666p == null) {
                return;
            }
            if (this.f145772e == null) {
                this.f145772e = dVarM113666p;
            }
        }
    }

    /* renamed from: c */
    public static C37921a m113651c(Context context, int i14) {
        return m113652d(context.getResources(), i14);
    }

    /* renamed from: d */
    public static C37921a m113652d(Resources resources, int i14) {
        return m113653e(resources.getText(i14));
    }

    /* renamed from: e */
    public static C37921a m113653e(CharSequence charSequence) {
        return new C37921a(charSequence);
    }

    /* renamed from: f */
    public static C37921a m113654f(Context context, int i14, int i15) {
        return m113655g(context.getResources(), i14, i15);
    }

    /* renamed from: g */
    public static C37921a m113655g(Resources resources, int i14, int i15) {
        return m113653e(resources.getQuantityText(i14, i15));
    }

    /* renamed from: a */
    public final void m113656a() {
        int i14 = this.f145774g + 1;
        this.f145774g = i14;
        this.f145773f = i14 == this.f145768a.length() ? (char) 0 : this.f145768a.charAt(this.f145774g);
    }

    /* renamed from: b */
    public CharSequence m113657b() {
        if (this.f145771d == null) {
            if (!this.f145770c.keySet().containsAll(this.f145769b)) {
                HashSet hashSet = new HashSet(this.f145769b);
                hashSet.removeAll(this.f145770c.keySet());
                throw new IllegalArgumentException("Missing keys: " + hashSet);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f145768a);
            for (d dVar = this.f145772e; dVar != null; dVar = dVar.f145779b) {
                dVar.mo113667b(spannableStringBuilder, this.f145770c);
            }
            this.f145771d = spannableStringBuilder;
        }
        return this.f145771d;
    }

    /* renamed from: h */
    public final a m113658h(d dVar) {
        char c14;
        StringBuilder sb4 = new StringBuilder();
        m113656a();
        while (true) {
            c14 = this.f145773f;
            if ((c14 < 'a' || c14 > 'z') && c14 != '_') {
                break;
            }
            sb4.append(c14);
            m113656a();
        }
        if (c14 != '}') {
            throw new IllegalArgumentException("Unexpected character '" + this.f145773f + "'; expecting lower case a-z, '_', or '}'");
        }
        m113656a();
        if (sb4.length() == 0) {
            throw new IllegalArgumentException("Empty key: {}");
        }
        String string = sb4.toString();
        this.f145769b.add(string);
        return new a(dVar, string);
    }

    /* renamed from: i */
    public final b m113659i(d dVar) {
        m113656a();
        m113656a();
        return new b(dVar);
    }

    /* renamed from: j */
    public final char m113660j() {
        if (this.f145774g < this.f145768a.length() - 1) {
            return this.f145768a.charAt(this.f145774g + 1);
        }
        return (char) 0;
    }

    /* renamed from: k */
    public C37921a m113661k(String str, int i14) {
        return m113662l(str, Integer.toString(i14));
    }

    /* renamed from: l */
    public C37921a m113662l(String str, CharSequence charSequence) {
        if (!this.f145769b.contains(str)) {
            throw new IllegalArgumentException("Invalid key: " + str);
        }
        if (charSequence != null) {
            this.f145770c.put(str, charSequence);
            this.f145771d = null;
            return this;
        }
        throw new IllegalArgumentException("Null value for '" + str + "'");
    }

    /* renamed from: m */
    public C37921a m113663m(String str, int i14) {
        return this.f145769b.contains(str) ? m113661k(str, i14) : this;
    }

    /* renamed from: n */
    public C37921a m113664n(String str, CharSequence charSequence) {
        return this.f145769b.contains(str) ? m113662l(str, charSequence) : this;
    }

    /* renamed from: o */
    public final c m113665o(d dVar) {
        int i14 = this.f145774g;
        while (true) {
            char c14 = this.f145773f;
            if (c14 == '{' || c14 == 0) {
                break;
            }
            m113656a();
        }
        return new c(dVar, this.f145774g - i14);
    }

    /* renamed from: p */
    public final d m113666p(d dVar) {
        char c14 = this.f145773f;
        if (c14 == 0) {
            return null;
        }
        if (c14 != '{') {
            return m113665o(dVar);
        }
        char cM113660j = m113660j();
        if (cM113660j == '{') {
            return m113659i(dVar);
        }
        if (cM113660j >= 'a' && cM113660j <= 'z') {
            return m113658h(dVar);
        }
        throw new IllegalArgumentException("Unexpected first character '" + cM113660j + "'; must be lower case a-z.");
    }

    public String toString() {
        return this.f145768a.toString();
    }

    /* compiled from: Phrase.java */
    /* renamed from: jr3.a$c */
    public static class c extends d {

        /* renamed from: c */
        public final int f145777c;

        public c(d dVar, int i14) {
            super(dVar);
            this.f145777c = i14;
        }

        @Override // jr3.C37921a.d
        /* renamed from: c */
        public int mo113668c() {
            return this.f145777c;
        }

        @Override // jr3.C37921a.d
        /* renamed from: b */
        public void mo113667b(SpannableStringBuilder spannableStringBuilder, Map<String, CharSequence> map) {
        }
    }
}
