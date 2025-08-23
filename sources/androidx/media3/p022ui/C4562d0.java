package androidx.media3.p022ui;

import android.text.Html;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.SparseArray;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.p022ui.C4562d0;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import nm3.AbstractC55510m0;
import p261g5.C28883d;
import p261g5.C28885f;
import p261g5.C28887h;

/* compiled from: SpannedToHtmlConverter.java */
/* renamed from: androidx.media3.ui.d0 */
/* loaded from: classes12.dex */
public final class C4562d0 {

    /* renamed from: a */
    public static final Pattern f25429a = Pattern.compile("(&#13;)?&#10;");

    /* compiled from: SpannedToHtmlConverter.java */
    /* renamed from: androidx.media3.ui.d0$b */
    public static class b {

        /* renamed from: a */
        public final String f25430a;

        /* renamed from: b */
        public final Map<String, String> f25431b;

        public b(String str, Map<String, String> map) {
            this.f25430a = str;
            this.f25431b = map;
        }
    }

    /* compiled from: SpannedToHtmlConverter.java */
    /* renamed from: androidx.media3.ui.d0$c */
    public static final class c {

        /* renamed from: e */
        public static final Comparator<c> f25432e = new Comparator() { // from class: androidx.media3.ui.e0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C4562d0.c.m21960b((C4562d0.c) obj, (C4562d0.c) obj2);
            }
        };

        /* renamed from: f */
        public static final Comparator<c> f25433f = new Comparator() { // from class: androidx.media3.ui.f0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C4562d0.c.m21959a((C4562d0.c) obj, (C4562d0.c) obj2);
            }
        };

        /* renamed from: a */
        public final int f25434a;

        /* renamed from: b */
        public final int f25435b;

        /* renamed from: c */
        public final String f25436c;

        /* renamed from: d */
        public final String f25437d;

        /* renamed from: a */
        public static /* synthetic */ int m21959a(c cVar, c cVar2) {
            int iCompare = Integer.compare(cVar2.f25434a, cVar.f25434a);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompareTo = cVar2.f25436c.compareTo(cVar.f25436c);
            return iCompareTo != 0 ? iCompareTo : cVar2.f25437d.compareTo(cVar.f25437d);
        }

        /* renamed from: b */
        public static /* synthetic */ int m21960b(c cVar, c cVar2) {
            int iCompare = Integer.compare(cVar2.f25435b, cVar.f25435b);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompareTo = cVar.f25436c.compareTo(cVar2.f25436c);
            return iCompareTo != 0 ? iCompareTo : cVar.f25437d.compareTo(cVar2.f25437d);
        }

        public c(int i14, int i15, String str, String str2) {
            this.f25434a = i14;
            this.f25435b = i15;
            this.f25436c = str;
            this.f25437d = str2;
        }
    }

    /* compiled from: SpannedToHtmlConverter.java */
    /* renamed from: androidx.media3.ui.d0$d */
    public static final class d {

        /* renamed from: a */
        public final List<c> f25438a = new ArrayList();

        /* renamed from: b */
        public final List<c> f25439b = new ArrayList();
    }

    /* renamed from: a */
    public static b m21951a(CharSequence charSequence, float f14) {
        if (charSequence == null) {
            return new b("", AbstractC55510m0.m172918o());
        }
        if (!(charSequence instanceof Spanned)) {
            return new b(m21952b(charSequence), AbstractC55510m0.m172918o());
        }
        Spanned spanned = (Spanned) charSequence;
        HashSet hashSet = new HashSet();
        int i14 = 0;
        for (BackgroundColorSpan backgroundColorSpan : (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class)) {
            hashSet.add(Integer.valueOf(backgroundColorSpan.getBackgroundColor()));
        }
        HashMap map = new HashMap();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            map.put(C4563e.m21965a("bg_" + iIntValue), C4197k0.m19196G("background-color:%s;", C4563e.m21966b(iIntValue)));
        }
        SparseArray<d> sparseArrayM21953c = m21953c(spanned, f14);
        StringBuilder sb4 = new StringBuilder(spanned.length());
        int i15 = 0;
        while (i14 < sparseArrayM21953c.size()) {
            int iKeyAt = sparseArrayM21953c.keyAt(i14);
            sb4.append(m21952b(spanned.subSequence(i15, iKeyAt)));
            d dVar = sparseArrayM21953c.get(iKeyAt);
            Collections.sort(dVar.f25439b, c.f25433f);
            Iterator it4 = dVar.f25439b.iterator();
            while (it4.hasNext()) {
                sb4.append(((c) it4.next()).f25437d);
            }
            Collections.sort(dVar.f25438a, c.f25432e);
            Iterator it5 = dVar.f25438a.iterator();
            while (it5.hasNext()) {
                sb4.append(((c) it5.next()).f25436c);
            }
            i14++;
            i15 = iKeyAt;
        }
        sb4.append(m21952b(spanned.subSequence(i15, spanned.length())));
        return new b(sb4.toString(), map);
    }

    /* renamed from: b */
    public static String m21952b(CharSequence charSequence) {
        return f25429a.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }

    /* renamed from: c */
    public static SparseArray<d> m21953c(Spanned spanned, float f14) {
        SparseArray<d> sparseArray = new SparseArray<>();
        for (Object obj : spanned.getSpans(0, spanned.length(), Object.class)) {
            String strM21955e = m21955e(obj, f14);
            String strM21954d = m21954d(obj);
            int spanStart = spanned.getSpanStart(obj);
            int spanEnd = spanned.getSpanEnd(obj);
            if (strM21955e != null) {
                C4176a.m19074e(strM21954d);
                c cVar = new c(spanStart, spanEnd, strM21955e, strM21954d);
                m21956f(sparseArray, spanStart).f25438a.add(cVar);
                m21956f(sparseArray, spanEnd).f25439b.add(cVar);
            }
        }
        return sparseArray;
    }

    /* renamed from: d */
    public static String m21954d(Object obj) {
        if ((obj instanceof StrikethroughSpan) || (obj instanceof ForegroundColorSpan) || (obj instanceof BackgroundColorSpan) || (obj instanceof C28883d) || (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan) || (obj instanceof C28887h)) {
            return "</span>";
        }
        if (obj instanceof TypefaceSpan) {
            if (((TypefaceSpan) obj).getFamily() != null) {
                return "</span>";
            }
            return null;
        }
        if (obj instanceof StyleSpan) {
            int style = ((StyleSpan) obj).getStyle();
            if (style == 1) {
                return "</b>";
            }
            if (style == 2) {
                return "</i>";
            }
            if (style == 3) {
                return "</i></b>";
            }
        } else {
            if (obj instanceof C28885f) {
                return "<rt>" + m21952b(((C28885f) obj).f107161a) + "</rt></ruby>";
            }
            if (obj instanceof UnderlineSpan) {
                return "</u>";
            }
        }
        return null;
    }

    /* renamed from: e */
    public static String m21955e(Object obj, float f14) {
        if (obj instanceof StrikethroughSpan) {
            return "<span style='text-decoration:line-through;'>";
        }
        if (obj instanceof ForegroundColorSpan) {
            return C4197k0.m19196G("<span style='color:%s;'>", C4563e.m21966b(((ForegroundColorSpan) obj).getForegroundColor()));
        }
        if (obj instanceof BackgroundColorSpan) {
            return C4197k0.m19196G("<span class='bg_%s'>", Integer.valueOf(((BackgroundColorSpan) obj).getBackgroundColor()));
        }
        if (obj instanceof C28883d) {
            return "<span style='text-combine-upright:all;'>";
        }
        if (obj instanceof AbsoluteSizeSpan) {
            return C4197k0.m19196G("<span style='font-size:%.2fpx;'>", Float.valueOf(((AbsoluteSizeSpan) obj).getDip() ? r3.getSize() : r3.getSize() / f14));
        }
        if (obj instanceof RelativeSizeSpan) {
            return C4197k0.m19196G("<span style='font-size:%.2f%%;'>", Float.valueOf(((RelativeSizeSpan) obj).getSizeChange() * 100.0f));
        }
        if (obj instanceof TypefaceSpan) {
            String family = ((TypefaceSpan) obj).getFamily();
            if (family != null) {
                return C4197k0.m19196G("<span style='font-family:\"%s\";'>", family);
            }
            return null;
        }
        if (obj instanceof StyleSpan) {
            int style = ((StyleSpan) obj).getStyle();
            if (style == 1) {
                return "<b>";
            }
            if (style == 2) {
                return "<i>";
            }
            if (style != 3) {
                return null;
            }
            return "<b><i>";
        }
        if (!(obj instanceof C28885f)) {
            if (obj instanceof UnderlineSpan) {
                return "<u>";
            }
            if (!(obj instanceof C28887h)) {
                return null;
            }
            C28887h c28887h = (C28887h) obj;
            return C4197k0.m19196G("<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", m21958h(c28887h.f107166a, c28887h.f107167b), m21957g(c28887h.f107168c));
        }
        int i14 = ((C28885f) obj).f107162b;
        if (i14 == -1) {
            return "<ruby style='ruby-position:unset;'>";
        }
        if (i14 == 1) {
            return "<ruby style='ruby-position:over;'>";
        }
        if (i14 != 2) {
            return null;
        }
        return "<ruby style='ruby-position:under;'>";
    }

    /* renamed from: f */
    public static d m21956f(SparseArray<d> sparseArray, int i14) {
        d dVar = sparseArray.get(i14);
        if (dVar != null) {
            return dVar;
        }
        d dVar2 = new d();
        sparseArray.put(i14, dVar2);
        return dVar2;
    }

    /* renamed from: g */
    public static String m21957g(int i14) {
        return i14 != 2 ? "over right" : "under left";
    }

    /* renamed from: h */
    public static String m21958h(int i14, int i15) {
        StringBuilder sb4 = new StringBuilder();
        if (i15 == 1) {
            sb4.append("filled ");
        } else if (i15 == 2) {
            sb4.append("open ");
        }
        if (i14 == 0) {
            sb4.append(DevicePublicKeyStringDef.NONE);
        } else if (i14 == 1) {
            sb4.append("circle");
        } else if (i14 == 2) {
            sb4.append("dot");
        } else if (i14 != 3) {
            sb4.append("unset");
        } else {
            sb4.append("sesame");
        }
        return sb4.toString();
    }
}
