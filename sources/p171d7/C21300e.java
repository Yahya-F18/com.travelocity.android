package p171d7;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4212y;
import com.expedia.bookings.data.SuggestionResultType;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p171d7.C21300e;
import p261g5.C28880a;
import p261g5.C28883d;
import p261g5.C28885f;
import p261g5.C28886g;

/* compiled from: WebvttCueParser.java */
/* renamed from: d7.e */
/* loaded from: classes12.dex */
public final class C21300e {

    /* renamed from: a */
    public static final Pattern f73439a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* renamed from: b */
    public static final Pattern f73440b = Pattern.compile("(\\S+?):(\\S+)");

    /* renamed from: c */
    public static final Map<String, Integer> f73441c;

    /* renamed from: d */
    public static final Map<String, Integer> f73442d;

    /* compiled from: WebvttCueParser.java */
    /* renamed from: d7.e$b */
    public static class b {

        /* renamed from: c */
        public static final Comparator<b> f73443c = new Comparator() { // from class: d7.f
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((C21300e.b) obj).f73444a.f73447b, ((C21300e.b) obj2).f73444a.f73447b);
            }
        };

        /* renamed from: a */
        public final c f73444a;

        /* renamed from: b */
        public final int f73445b;

        public b(c cVar, int i14) {
            this.f73444a = cVar;
            this.f73445b = i14;
        }
    }

    /* compiled from: WebvttCueParser.java */
    /* renamed from: d7.e$c */
    public static final class c {

        /* renamed from: a */
        public final String f73446a;

        /* renamed from: b */
        public final int f73447b;

        /* renamed from: c */
        public final String f73448c;

        /* renamed from: d */
        public final Set<String> f73449d;

        public c(String str, int i14, String str2, Set<String> set) {
            this.f73447b = i14;
            this.f73446a = str;
            this.f73448c = str2;
            this.f73449d = set;
        }

        /* renamed from: a */
        public static c m62596a(String str, int i14) {
            String str2;
            String strTrim = str.trim();
            C4176a.m19070a(!strTrim.isEmpty());
            int iIndexOf = strTrim.indexOf(" ");
            if (iIndexOf == -1) {
                str2 = "";
            } else {
                String strTrim2 = strTrim.substring(iIndexOf).trim();
                strTrim = strTrim.substring(0, iIndexOf);
                str2 = strTrim2;
            }
            String[] strArrM19271l1 = C4197k0.m19271l1(strTrim, "\\.");
            String str3 = strArrM19271l1[0];
            HashSet hashSet = new HashSet();
            for (int i15 = 1; i15 < strArrM19271l1.length; i15++) {
                hashSet.add(strArrM19271l1[i15]);
            }
            return new c(str3, i14, str2, hashSet);
        }

        /* renamed from: b */
        public static c m62597b() {
            return new c("", 0, "", Collections.EMPTY_SET);
        }
    }

    /* compiled from: WebvttCueParser.java */
    /* renamed from: d7.e$d */
    public static final class d implements Comparable<d> {

        /* renamed from: d */
        public final int f73450d;

        /* renamed from: e */
        public final C21298c f73451e;

        public d(int i14, C21298c c21298c) {
            this.f73450d = i14;
            this.f73451e = c21298c;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return Integer.compare(this.f73450d, dVar.f73450d);
        }
    }

    /* compiled from: WebvttCueParser.java */
    /* renamed from: d7.e$e */
    public static final class e {

        /* renamed from: c */
        public CharSequence f73454c;

        /* renamed from: a */
        public long f73452a = 0;

        /* renamed from: b */
        public long f73453b = 0;

        /* renamed from: d */
        public int f73455d = 2;

        /* renamed from: e */
        public float f73456e = -3.4028235E38f;

        /* renamed from: f */
        public int f73457f = 1;

        /* renamed from: g */
        public int f73458g = 0;

        /* renamed from: h */
        public float f73459h = -3.4028235E38f;

        /* renamed from: i */
        public int f73460i = Integer.MIN_VALUE;

        /* renamed from: j */
        public float f73461j = 1.0f;

        /* renamed from: k */
        public int f73462k = Integer.MIN_VALUE;

        /* renamed from: b */
        public static float m62599b(float f14, int i14) {
            if (f14 == -3.4028235E38f || i14 != 0 || (f14 >= 0.0f && f14 <= 1.0f)) {
                return f14 != -3.4028235E38f ? f14 : i14 == 0 ? 1.0f : -3.4028235E38f;
            }
            return 1.0f;
        }

        /* renamed from: c */
        public static Layout.Alignment m62600c(int i14) {
            if (i14 != 1) {
                if (i14 == 2) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (i14 != 3) {
                    if (i14 != 4) {
                        if (i14 != 5) {
                            C4203p.m19342h("WebvttCueParser", "Unknown textAlignment: " + i14);
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        /* renamed from: d */
        public static float m62601d(int i14, float f14) {
            if (i14 == 0) {
                return 1.0f - f14;
            }
            if (i14 == 1) {
                return f14 <= 0.5f ? f14 * 2.0f : (1.0f - f14) * 2.0f;
            }
            if (i14 == 2) {
                return f14;
            }
            throw new IllegalStateException(String.valueOf(i14));
        }

        /* renamed from: e */
        public static float m62602e(int i14) {
            if (i14 != 4) {
                return i14 != 5 ? 0.5f : 1.0f;
            }
            return 0.0f;
        }

        /* renamed from: f */
        public static int m62603f(int i14) {
            if (i14 == 1) {
                return 0;
            }
            if (i14 == 3) {
                return 2;
            }
            if (i14 != 4) {
                return i14 != 5 ? 1 : 2;
            }
            return 0;
        }

        /* renamed from: a */
        public C21299d m62604a() {
            return new C21299d(m62605g().m86017a(), this.f73452a, this.f73453b);
        }

        /* renamed from: g */
        public C28880a.b m62605g() {
            float fM62602e = this.f73459h;
            if (fM62602e == -3.4028235E38f) {
                fM62602e = m62602e(this.f73455d);
            }
            int iM62603f = this.f73460i;
            if (iM62603f == Integer.MIN_VALUE) {
                iM62603f = m62603f(this.f73455d);
            }
            C28880a.b bVarM86034r = new C28880a.b().m86032p(m62600c(this.f73455d)).m86024h(m62599b(this.f73456e, this.f73457f), this.f73457f).m86025i(this.f73458g).m86027k(fM62602e).m86028l(iM62603f).m86030n(Math.min(this.f73461j, m62601d(iM62603f, fM62602e))).m86034r(this.f73462k);
            CharSequence charSequence = this.f73454c;
            if (charSequence != null) {
                bVarM86034r.m86031o(charSequence);
            }
            return bVarM86034r;
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("white", Integer.valueOf(Color.rgb(SuggestionResultType.REGION, SuggestionResultType.REGION, SuggestionResultType.REGION)));
        map.put("lime", Integer.valueOf(Color.rgb(0, SuggestionResultType.REGION, 0)));
        map.put("cyan", Integer.valueOf(Color.rgb(0, SuggestionResultType.REGION, SuggestionResultType.REGION)));
        map.put("red", Integer.valueOf(Color.rgb(SuggestionResultType.REGION, 0, 0)));
        map.put("yellow", Integer.valueOf(Color.rgb(SuggestionResultType.REGION, SuggestionResultType.REGION, 0)));
        map.put("magenta", Integer.valueOf(Color.rgb(SuggestionResultType.REGION, 0, SuggestionResultType.REGION)));
        map.put("blue", Integer.valueOf(Color.rgb(0, 0, SuggestionResultType.REGION)));
        map.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f73441c = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(SuggestionResultType.REGION, SuggestionResultType.REGION, SuggestionResultType.REGION)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, SuggestionResultType.REGION, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, SuggestionResultType.REGION, SuggestionResultType.REGION)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(SuggestionResultType.REGION, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(SuggestionResultType.REGION, SuggestionResultType.REGION, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(SuggestionResultType.REGION, 0, SuggestionResultType.REGION)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, SuggestionResultType.REGION)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f73442d = Collections.unmodifiableMap(map2);
    }

    /* renamed from: a */
    public static void m62569a(SpannableStringBuilder spannableStringBuilder, Set<String> set, int i14, int i15) {
        for (String str : set) {
            Map<String, Integer> map = f73441c;
            if (map.containsKey(str)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(map.get(str).intValue()), i14, i15, 33);
            } else {
                Map<String, Integer> map2 = f73442d;
                if (map2.containsKey(str)) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(map2.get(str).intValue()), i14, i15, 33);
                }
            }
        }
    }

    /* renamed from: b */
    public static void m62570b(String str, SpannableStringBuilder spannableStringBuilder) {
        str.getClass();
        switch (str) {
            case "gt":
                spannableStringBuilder.append('>');
                break;
            case "lt":
                spannableStringBuilder.append('<');
                break;
            case "amp":
                spannableStringBuilder.append('&');
                break;
            case "nbsp":
                spannableStringBuilder.append(' ');
                break;
            default:
                C4203p.m19342h("WebvttCueParser", "ignoring unsupported entity: '&" + str + ";'");
                break;
        }
    }

    /* renamed from: c */
    public static void m62571c(SpannableStringBuilder spannableStringBuilder, String str, c cVar, List<b> list, List<C21298c> list2) {
        int iM62577i = m62577i(list2, str, cVar);
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        Collections.sort(arrayList, b.f73443c);
        int i14 = cVar.f73447b;
        int length = 0;
        for (int i15 = 0; i15 < arrayList.size(); i15++) {
            if ("rt".equals(((b) arrayList.get(i15)).f73444a.f73446a)) {
                b bVar = (b) arrayList.get(i15);
                int iM62575g = m62575g(m62577i(list2, str, bVar.f73444a), iM62577i, 1);
                int i16 = bVar.f73444a.f73447b - length;
                int i17 = bVar.f73445b - length;
                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i16, i17);
                spannableStringBuilder.delete(i16, i17);
                spannableStringBuilder.setSpan(new C28885f(charSequenceSubSequence.toString(), iM62575g), i14, i16, 33);
                length += charSequenceSubSequence.length();
                i14 = i16;
            }
        }
    }

    /* renamed from: d */
    public static void m62572d(String str, c cVar, List<b> list, SpannableStringBuilder spannableStringBuilder, List<C21298c> list2) {
        int i14;
        int length;
        i14 = cVar.f73447b;
        length = spannableStringBuilder.length();
        String str2 = cVar.f73446a;
        str2.getClass();
        switch (str2) {
            case "":
            case "v":
            case "lang":
                break;
            case "b":
                spannableStringBuilder.setSpan(new StyleSpan(1), i14, length, 33);
                break;
            case "c":
                m62569a(spannableStringBuilder, cVar.f73449d, i14, length);
                break;
            case "i":
                spannableStringBuilder.setSpan(new StyleSpan(2), i14, length, 33);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i14, length, 33);
                break;
            case "ruby":
                m62571c(spannableStringBuilder, str, cVar, list, list2);
                break;
            default:
                return;
        }
        List<d> listM62576h = m62576h(list2, str, cVar);
        for (int i15 = 0; i15 < listM62576h.size(); i15++) {
            m62573e(spannableStringBuilder, listM62576h.get(i15).f73451e, i14, length);
        }
    }

    /* renamed from: e */
    public static void m62573e(SpannableStringBuilder spannableStringBuilder, C21298c c21298c, int i14, int i15) {
        if (c21298c == null) {
            return;
        }
        if (c21298c.m62551i() != -1) {
            C28886g.m86041a(spannableStringBuilder, new StyleSpan(c21298c.m62551i()), i14, i15, 33);
        }
        if (c21298c.m62554l()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i14, i15, 33);
        }
        if (c21298c.m62555m()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i14, i15, 33);
        }
        if (c21298c.m62553k()) {
            C28886g.m86041a(spannableStringBuilder, new ForegroundColorSpan(c21298c.m62545c()), i14, i15, 33);
        }
        if (c21298c.m62552j()) {
            C28886g.m86041a(spannableStringBuilder, new BackgroundColorSpan(c21298c.m62543a()), i14, i15, 33);
        }
        if (c21298c.m62546d() != null) {
            C28886g.m86041a(spannableStringBuilder, new TypefaceSpan(c21298c.m62546d()), i14, i15, 33);
        }
        int iM62548f = c21298c.m62548f();
        if (iM62548f == 1) {
            C28886g.m86041a(spannableStringBuilder, new AbsoluteSizeSpan((int) c21298c.m62547e(), true), i14, i15, 33);
        } else if (iM62548f == 2) {
            C28886g.m86041a(spannableStringBuilder, new RelativeSizeSpan(c21298c.m62547e()), i14, i15, 33);
        } else if (iM62548f == 3) {
            C28886g.m86041a(spannableStringBuilder, new RelativeSizeSpan(c21298c.m62547e() / 100.0f), i14, i15, 33);
        }
        if (c21298c.m62544b()) {
            spannableStringBuilder.setSpan(new C28883d(), i14, i15, 33);
        }
    }

    /* renamed from: f */
    public static int m62574f(String str, int i14) {
        int iIndexOf = str.indexOf(62, i14);
        return iIndexOf == -1 ? str.length() : iIndexOf + 1;
    }

    /* renamed from: g */
    public static int m62575g(int i14, int i15, int i16) {
        if (i14 != -1) {
            return i14;
        }
        if (i15 != -1) {
            return i15;
        }
        if (i16 != -1) {
            return i16;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: h */
    public static List<d> m62576h(List<C21298c> list, String str, c cVar) {
        ArrayList arrayList = new ArrayList();
        for (int i14 = 0; i14 < list.size(); i14++) {
            C21298c c21298c = list.get(i14);
            int iM62550h = c21298c.m62550h(str, cVar.f73446a, cVar.f73449d, cVar.f73448c);
            if (iM62550h > 0) {
                arrayList.add(new d(iM62550h, c21298c));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* renamed from: i */
    public static int m62577i(List<C21298c> list, String str, c cVar) {
        List<d> listM62576h = m62576h(list, str, cVar);
        for (int i14 = 0; i14 < listM62576h.size(); i14++) {
            C21298c c21298c = listM62576h.get(i14).f73451e;
            if (c21298c.m62549g() != -1) {
                return c21298c.m62549g();
            }
        }
        return -1;
    }

    /* renamed from: j */
    public static String m62578j(String str) {
        String strTrim = str.trim();
        C4176a.m19070a(!strTrim.isEmpty());
        return C4197k0.m19274m1(strTrim, "[ \\.]")[0];
    }

    /* renamed from: k */
    public static boolean m62579k(String str) {
        str.getClass();
        switch (str) {
            case "b":
            case "c":
            case "i":
            case "u":
            case "v":
            case "rt":
            case "lang":
            case "ruby":
                return true;
            default:
                return false;
        }
    }

    /* renamed from: l */
    public static C28880a m62580l(CharSequence charSequence) {
        e eVar = new e();
        eVar.f73454c = charSequence;
        return eVar.m62605g().m86017a();
    }

    /* renamed from: m */
    public static C21299d m62581m(C4212y c4212y, List<C21298c> list) {
        String strM19422s = c4212y.m19422s();
        if (strM19422s == null) {
            return null;
        }
        Pattern pattern = f73439a;
        Matcher matcher = pattern.matcher(strM19422s);
        if (matcher.matches()) {
            return m62582n(null, matcher, c4212y, list);
        }
        String strM19422s2 = c4212y.m19422s();
        if (strM19422s2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(strM19422s2);
        if (matcher2.matches()) {
            return m62582n(strM19422s.trim(), matcher2, c4212y, list);
        }
        return null;
    }

    /* renamed from: n */
    public static C21299d m62582n(String str, Matcher matcher, C4212y c4212y, List<C21298c> list) {
        e eVar = new e();
        try {
            eVar.f73452a = C21303h.m62611d((String) C4176a.m19074e(matcher.group(1)));
            eVar.f73453b = C21303h.m62611d((String) C4176a.m19074e(matcher.group(2)));
            m62584p((String) C4176a.m19074e(matcher.group(3)), eVar);
            StringBuilder sb4 = new StringBuilder();
            String strM19422s = c4212y.m19422s();
            while (!TextUtils.isEmpty(strM19422s)) {
                if (sb4.length() > 0) {
                    sb4.append("\n");
                }
                sb4.append(strM19422s.trim());
                strM19422s = c4212y.m19422s();
            }
            eVar.f73454c = m62585q(str, sb4.toString(), list);
            return eVar.m62604a();
        } catch (NumberFormatException unused) {
            C4203p.m19342h("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    /* renamed from: o */
    public static C28880a.b m62583o(String str) {
        e eVar = new e();
        m62584p(str, eVar);
        return eVar.m62605g();
    }

    /* renamed from: p */
    public static void m62584p(String str, e eVar) {
        Matcher matcher = f73440b.matcher(str);
        while (matcher.find()) {
            String str2 = (String) C4176a.m19074e(matcher.group(1));
            String str3 = (String) C4176a.m19074e(matcher.group(2));
            try {
                if ("line".equals(str2)) {
                    m62587s(str3, eVar);
                } else if ("align".equals(str2)) {
                    eVar.f73455d = m62590v(str3);
                } else if ("position".equals(str2)) {
                    m62589u(str3, eVar);
                } else if ("size".equals(str2)) {
                    eVar.f73461j = C21303h.m62610c(str3);
                } else if ("vertical".equals(str2)) {
                    eVar.f73462k = m62591w(str3);
                } else {
                    C4203p.m19342h("WebvttCueParser", "Unknown cue setting " + str2 + ":" + str3);
                }
            } catch (NumberFormatException unused) {
                C4203p.m19342h("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    /* renamed from: q */
    public static SpannedString m62585q(String str, String str2, List<C21298c> list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i14 = 0;
        while (i14 < str2.length()) {
            char cCharAt = str2.charAt(i14);
            if (cCharAt == '&') {
                i14++;
                int iIndexOf = str2.indexOf(59, i14);
                int iIndexOf2 = str2.indexOf(32, i14);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    m62570b(str2.substring(i14, iIndexOf), spannableStringBuilder);
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i14 = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
                i14++;
            } else {
                int iM62574f = i14 + 1;
                if (iM62574f < str2.length()) {
                    boolean z14 = str2.charAt(iM62574f) == '/';
                    iM62574f = m62574f(str2, iM62574f);
                    int i15 = iM62574f - 2;
                    boolean z15 = str2.charAt(i15) == '/';
                    int i16 = i14 + (z14 ? 2 : 1);
                    if (!z15) {
                        i15 = iM62574f - 1;
                    }
                    String strSubstring = str2.substring(i16, i15);
                    if (!strSubstring.trim().isEmpty()) {
                        String strM62578j = m62578j(strSubstring);
                        if (m62579k(strM62578j)) {
                            if (z14) {
                                while (!arrayDeque.isEmpty()) {
                                    c cVar = (c) arrayDeque.pop();
                                    m62572d(str, cVar, arrayList, spannableStringBuilder, list);
                                    if (arrayDeque.isEmpty()) {
                                        arrayList.clear();
                                    } else {
                                        arrayList.add(new b(cVar, spannableStringBuilder.length()));
                                    }
                                    if (cVar.f73446a.equals(strM62578j)) {
                                        break;
                                    }
                                }
                            } else if (!z15) {
                                arrayDeque.push(c.m62596a(strSubstring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i14 = iM62574f;
            }
        }
        while (!arrayDeque.isEmpty()) {
            m62572d(str, (c) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        m62572d(str, c.m62597b(), Collections.EMPTY_LIST, spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    /* renamed from: r */
    public static int m62586r(String str) {
        str.getClass();
        switch (str) {
            case "center":
            case "middle":
                return 1;
            case "end":
                return 2;
            case "start":
                return 0;
            default:
                C4203p.m19342h("WebvttCueParser", "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    /* renamed from: s */
    public static void m62587s(String str, e eVar) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            eVar.f73458g = m62586r(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            eVar.f73456e = C21303h.m62610c(str);
            eVar.f73457f = 0;
        } else {
            eVar.f73456e = Integer.parseInt(str);
            eVar.f73457f = 1;
        }
    }

    /* renamed from: t */
    public static int m62588t(String str) {
        str.getClass();
        switch (str) {
            case "line-left":
            case "start":
                return 0;
            case "center":
            case "middle":
                return 1;
            case "line-right":
            case "end":
                return 2;
            default:
                C4203p.m19342h("WebvttCueParser", "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    /* renamed from: u */
    public static void m62589u(String str, e eVar) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            eVar.f73460i = m62588t(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        eVar.f73459h = C21303h.m62610c(str);
    }

    /* renamed from: v */
    public static int m62590v(String str) {
        str.getClass();
        switch (str) {
            case "center":
            case "middle":
                return 2;
            case "end":
                return 3;
            case "left":
                return 4;
            case "right":
                return 5;
            case "start":
                return 1;
            default:
                C4203p.m19342h("WebvttCueParser", "Invalid alignment value: " + str);
                return 2;
        }
    }

    /* renamed from: w */
    public static int m62591w(String str) {
        str.getClass();
        if (str.equals("lr")) {
            return 2;
        }
        if (str.equals("rl")) {
            return 1;
        }
        C4203p.m19342h("WebvttCueParser", "Invalid 'vertical' value: " + str);
        return Integer.MIN_VALUE;
    }
}
