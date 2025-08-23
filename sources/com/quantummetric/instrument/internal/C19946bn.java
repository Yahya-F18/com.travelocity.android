package com.quantummetric.instrument.internal;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.SuperscriptSpan;
import android.text.style.UnderlineSpan;
import android.util.Range;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CheckedTextView;
import android.widget.RadioButton;
import android.widget.TextView;
import com.expedia.bookings.androidcommon.mojo.LayoutFlexConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import com.quantummetric.instrument.internal.C19945bm;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* renamed from: com.quantummetric.instrument.internal.bn */
/* loaded from: classes11.dex */
public final class C19946bn extends C19965ce implements C19945bm.a {

    /* renamed from: F */
    private static WeakReference<LinkedHashMap> f66978F;

    /* renamed from: A */
    String[] f66979A;

    /* renamed from: B */
    String f66980B;

    /* renamed from: C */
    String f66981C;

    /* renamed from: D */
    public int f66982D;

    /* renamed from: G */
    private String f66983G;

    /* renamed from: H */
    private int f66984H;

    /* renamed from: I */
    private int f66985I;

    /* renamed from: J */
    private Typeface f66986J;

    /* renamed from: K */
    private int f66987K;

    /* renamed from: L */
    private int f66988L;

    /* renamed from: M */
    private int f66989M;

    /* renamed from: N */
    private float f66990N;

    /* renamed from: O */
    private int f66991O;

    /* renamed from: P */
    private boolean f66992P;

    /* renamed from: Q */
    private int f66993Q;

    /* renamed from: R */
    private int f66994R;

    /* renamed from: S */
    private int f66995S;

    /* renamed from: T */
    private int f66996T;

    /* renamed from: U */
    private Drawable[] f66997U;

    /* renamed from: V */
    private Drawable f66998V;

    /* renamed from: W */
    private Drawable f66999W;

    /* renamed from: X */
    private int f67000X;

    /* renamed from: Y */
    private String f67001Y;

    /* renamed from: Z */
    private boolean f67002Z;

    /* renamed from: aa */
    private a f67003aa;

    /* renamed from: com.quantummetric.instrument.internal.bn$a */
    public static class a {

        /* renamed from: a */
        List<b> f67011a = new ArrayList();

        /* renamed from: b */
        private Map<Range<Integer>, List<b>> f67012b = new LinkedHashMap();

        /* renamed from: a */
        private static void m56524a(C20001dm c20001dm, Range<Integer> range, char[] cArr) {
            if (((Integer) range.getLower()).intValue() < 0 || cArr.length < ((Integer) range.getUpper()).intValue()) {
                return;
            }
            for (int iIntValue = ((Integer) range.getLower()).intValue(); iIntValue < ((Integer) range.getUpper()).intValue(); iIntValue++) {
                char c14 = cArr[iIntValue];
                c20001dm.m57008a((C20001dm) (c14 == '\n' ? "</br>" : Character.valueOf(c14)));
            }
        }

        /* renamed from: a */
        public final void m56526a(C20001dm c20001dm, String str) {
            try {
                char[] charArray = str.toCharArray();
                LinkedHashSet<Range<Integer>> linkedHashSet = new LinkedHashSet();
                HashSet hashSet = new HashSet();
                hashSet.add(0);
                hashSet.add(Integer.valueOf(charArray.length));
                for (b bVar : this.f67011a) {
                    hashSet.add((Integer) bVar.f67013a.getLower());
                    hashSet.add((Integer) bVar.f67013a.getUpper());
                }
                if (hashSet.size() > 1) {
                    ArrayList arrayList = new ArrayList(hashSet);
                    Collections.sort(arrayList);
                    int i14 = 0;
                    while (i14 < arrayList.size() - 1) {
                        Integer num = (Integer) arrayList.get(i14);
                        i14++;
                        linkedHashSet.add(Range.create(num, (Integer) arrayList.get(i14)));
                    }
                }
                for (Range<Integer> range : linkedHashSet) {
                    ArrayList arrayList2 = new ArrayList();
                    for (b bVar2 : this.f67011a) {
                        if (bVar2.f67013a.contains(range)) {
                            arrayList2.add(bVar2);
                        }
                    }
                    this.f67012b.put(range, arrayList2);
                }
                for (Map.Entry<Range<Integer>, List<b>> entry : this.f67012b.entrySet()) {
                    if (entry.getValue().isEmpty()) {
                        m56524a(c20001dm, entry.getKey(), charArray);
                    } else {
                        c20001dm.m57008a((C20001dm) "<span style=\"");
                        for (b bVar3 : entry.getValue()) {
                            c20001dm.m57012a(C19994df.f67367G, C20020ed.m57225b(bVar3.f67014b), bVar3.f67015c).m57011a(C19994df.f67368H, Float.valueOf(bVar3.f67016d), C19994df.f67397e, bVar3.f67016d >= 0.0f).m57012a(C19994df.f67375O, C19994df.f67377Q, bVar3.f67018f).m57012a(C19994df.f67375O, C19994df.f67376P, bVar3.f67019g).m57012a("vertical-align", "super", bVar3.f67020h).m57012a(C19994df.f67371K, C19994df.f67372L, (bVar3.f67017e & 1) != 0).m57012a(C19994df.f67373M, C19994df.f67374N, (bVar3.f67017e & 2) != 0);
                        }
                        c20001dm.m57008a((C20001dm) "\"");
                        c20001dm.m57008a((C20001dm) ">");
                        m56524a(c20001dm, entry.getKey(), charArray);
                        c20001dm.m57008a((C20001dm) "</span>");
                    }
                }
            } catch (Exception unused) {
            }
        }

        /* renamed from: a */
        public static boolean m56525a(Object obj) {
            return (obj instanceof ForegroundColorSpan) || (obj instanceof BackgroundColorSpan) || (obj instanceof RelativeSizeSpan) || (obj instanceof StyleSpan) || (obj instanceof UnderlineSpan) || (obj instanceof SuperscriptSpan) || (obj instanceof StrikethroughSpan);
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.bn$b */
    public static class b {

        /* renamed from: a */
        Range<Integer> f67013a;

        /* renamed from: b */
        int f67014b;

        /* renamed from: c */
        boolean f67015c;

        /* renamed from: d */
        float f67016d;

        /* renamed from: e */
        int f67017e;

        /* renamed from: f */
        boolean f67018f;

        /* renamed from: g */
        boolean f67019g;

        /* renamed from: h */
        boolean f67020h;

        public b(int i14, int i15, Object obj, C19946bn c19946bn) {
            this.f67016d = -1.0f;
            this.f67017e = 0;
            this.f67013a = Range.create(Integer.valueOf(i14), Integer.valueOf(i15));
            if (obj instanceof ForegroundColorSpan) {
                this.f67014b = ((ForegroundColorSpan) obj).getForegroundColor();
                this.f67015c = true;
                return;
            }
            if (obj instanceof RelativeSizeSpan) {
                this.f67016d = ((RelativeSizeSpan) obj).getSizeChange() * C19945bm.m56500a(c19946bn);
                return;
            }
            if (obj instanceof StyleSpan) {
                this.f67017e = ((StyleSpan) obj).getStyle();
                return;
            }
            if (obj instanceof UnderlineSpan) {
                this.f67018f = true;
            } else if (obj instanceof SuperscriptSpan) {
                this.f67020h = true;
            } else if (obj instanceof StrikethroughSpan) {
                this.f67019g = true;
            }
        }
    }

    public C19946bn(View view) {
        super(view);
        this.f66983G = "";
        this.f67002Z = C20029j.m57346e(view);
    }

    /* renamed from: a */
    private void m56521a(Drawable drawable, C20001dm c20001dm) {
        if (this.f66998V == null) {
            int i14 = this.f67000X;
            if (i14 != 0) {
                c20001dm.m57011a(C19994df.f67378R, Integer.valueOf(i14), C19994df.f67397e, this.f66997U[0] != null).m57011a(C19994df.f67381U, Integer.valueOf(this.f67000X), C19994df.f67397e, this.f66997U[1] != null).m57011a(C19994df.f67380T, Integer.valueOf(this.f67000X), C19994df.f67397e, this.f66997U[2] != null).m57011a(C19994df.f67379S, Integer.valueOf(this.f67000X), C19994df.f67397e, this.f66997U[3] != null);
            }
        } else {
            int i15 = this.f66993Q;
            if (i15 != 0) {
                c20001dm.m57010a(C19994df.f67378R, (String) Integer.valueOf(i15), C19994df.f67397e);
            }
        }
        if (this.f66999W != null && this.f66992P && this.f66995S > 0) {
            c20001dm.m57010a(C19994df.f67380T, (String) Integer.valueOf(this.f66993Q), C19994df.f67397e);
        }
        if (C20029j.m57358n(this.f67128E.get())) {
            c20001dm.m57009a(C19994df.f67385Y, "auto").m57009a(C19994df.f67386Z, "100%");
        } else {
            c20001dm.m57010a(C19994df.f67386Z, (String) Integer.valueOf(C20020ed.m57222b(drawable.getIntrinsicWidth())), C19994df.f67397e).m57010a(C19994df.f67385Y, (String) Integer.valueOf(C20020ed.m57222b(drawable.getIntrinsicHeight())), C19994df.f67397e);
        }
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.a
    /* renamed from: f */
    public final C20001dm mo56366f(C20001dm c20001dm) {
        String str;
        String str2;
        String str3;
        C19945bm.m56501a((C19945bm.a) this, c20001dm).m57011a("line-height", Integer.valueOf(this.f66991O), C19994df.f67397e, this.f66991O > 0).m57012a(LayoutFlexElement.JSON_PROPERTY_DIRECTION, "rtl", this.f66992P).m57012a("border-bottom", "solid " + C20020ed.m57225b(this.f66989M) + "1px", this.f66989M != 0);
        int i14 = this.f66987K;
        if (i14 != 0) {
            c20001dm.m57012a(C19994df.f67371K, C19994df.f67372L, (i14 & 1) != 0);
            c20001dm.m57012a(C19994df.f67373M, C19994df.f67374N, (this.f66987K & 2) != 0);
        }
        if (this.f67128E.get() != null) {
            int paintFlags = ((TextView) this.f67128E.get()).getPaintFlags();
            if ((paintFlags & 16) == 16) {
                str2 = C19994df.f67375O;
                str3 = C19994df.f67376P;
            } else if ((paintFlags & 8) == 8) {
                str2 = C19994df.f67375O;
                str3 = C19994df.f67377Q;
            }
            c20001dm.m57009a(str2, str3);
        }
        int i15 = this.f66781j;
        if (i15 > 0 && this.f66782k > i15 * 3 && this.f66983G.length() > 2 && this.f66782k < C20020ed.m57222b(C20020ed.m57221b() / 2.0f) && this.f66781j < C20020ed.m57222b(C20020ed.m57185a() / 2.0f)) {
            c20001dm.m57009a("writing-mode", "vertical-lr");
            c20001dm.m57009a("transform", "rotate(180deg)");
        }
        AbstractC19924at abstractC19924at = this.f66776e;
        if (abstractC19924at == null || !((C19962cb) abstractC19924at).f67110r) {
            return c20001dm;
        }
        Drawable[] drawableArr = this.f66997U;
        if (drawableArr[0] != null || drawableArr[2] != null) {
            str = "row";
        } else {
            if (drawableArr[1] == null && drawableArr[3] == null) {
                return c20001dm;
            }
            str = LayoutFlexConstants.DIR_VERTICAL;
        }
        c20001dm.m57009a("flex-direction", str);
        return c20001dm;
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.a
    /* renamed from: g */
    public final void mo56367g(C20001dm c20001dm) {
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        AbstractC19924at abstractC19924at = this.f66776e;
        if (abstractC19924at == null || !((C19962cb) abstractC19924at).f67110r) {
            if (abstractC19924at != null) {
                C19945bm.m56503a(this.f66983G, (C19962cb) abstractC19924at, c20001dm, this.f67003aa);
                return;
            }
            return;
        }
        Drawable drawable5 = this.f66998V;
        if (drawable5 != null) {
            m56522a(drawable5, this.f66980B, c20001dm);
        }
        boolean z14 = this.f66992P;
        if (z14 || (drawable4 = this.f66997U[0]) == null) {
            Drawable[] drawableArr = this.f66997U;
            Drawable drawable6 = drawableArr[1];
            if (drawable6 != null) {
                m56522a(drawable6, this.f66979A[1], c20001dm);
            } else if (z14 && (drawable = drawableArr[2]) != null) {
                m56522a(drawable, this.f66979A[2], c20001dm);
            }
        } else {
            m56522a(drawable4, this.f66979A[0], c20001dm);
        }
        AbstractC19924at abstractC19924at2 = this.f66776e;
        if (abstractC19924at2 != null) {
            C19945bm.m56503a(this.f66983G, (C19962cb) abstractC19924at2, c20001dm, this.f67003aa);
        }
        boolean z15 = this.f66992P;
        if (!z15 && (drawable3 = this.f66997U[2]) != null) {
            m56522a(drawable3, this.f66979A[2], c20001dm);
            return;
        }
        Drawable[] drawableArr2 = this.f66997U;
        Drawable drawable7 = drawableArr2[3];
        if (drawable7 != null) {
            m56522a(drawable7, this.f66979A[3], c20001dm);
            return;
        }
        Drawable drawable8 = this.f66999W;
        if (drawable8 != null) {
            m56522a(drawable8, this.f66981C, c20001dm);
        } else {
            if (!z15 || (drawable2 = drawableArr2[0]) == null) {
                return;
            }
            m56522a(drawable2, this.f66979A[0], c20001dm);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0174  */
    @Override // com.quantummetric.instrument.internal.C19965ce, com.quantummetric.instrument.internal.AbstractC19923as
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo56335j() throws java.lang.NoSuchFieldException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 939
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C19946bn.mo56335j():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0060  */
    @Override // com.quantummetric.instrument.internal.AbstractC19923as
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo56337l() {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C19946bn.mo56337l():void");
    }

    @Override // com.quantummetric.instrument.internal.AbstractC19923as
    /* renamed from: m */
    public final void mo56338m() {
        int ellipsisCount;
        super.mo56338m();
        View view = this.f67128E.get();
        if (view != null) {
            TextView textView = (TextView) view;
            AbstractC19924at abstractC19924at = this.f66776e;
            if (abstractC19924at != null && ((C19962cb) abstractC19924at).f67111s) {
                this.f66983G = textView.getHint().toString();
            } else if (textView.getText() != null) {
                String string = textView.getText().toString();
                this.f66983G = string;
                C19962cb c19962cb = (C19962cb) this.f66776e;
                if (c19962cb != null && c19962cb.f67114v == 0 && string.length() > 0) {
                    c19962cb.m56591a(textView);
                }
            }
            this.f66992P = textView.getLayoutDirection() == 1;
            TextUtils.TruncateAt ellipsize = textView.getEllipsize();
            if (ellipsize == null || !ellipsize.name().equals("END") || textView.getLayout() == null || (ellipsisCount = textView.getLayout().getEllipsisCount(textView.getLineCount() - 1)) <= 0) {
                return;
            }
            String string2 = textView.getText().subSequence(0, textView.getText().length() - ellipsisCount).toString();
            if (C20020ed.m57232b(string2)) {
                return;
            }
            this.f66983G = string2 + "…";
        }
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.a
    /* renamed from: u */
    public final int mo56368u() {
        return this.f66988L;
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.a
    /* renamed from: v */
    public final float mo56369v() {
        return this.f66990N;
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.a
    /* renamed from: w */
    public final String mo56370w() {
        C19984cx.m56770d();
        return C19984cx.m56774e(this.f67001Y);
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.a
    /* renamed from: x */
    public final String mo56371x() {
        return this.f66983G;
    }

    /* renamed from: a */
    private void m56522a(Drawable drawable, String str, C20001dm c20001dm) {
        String str2;
        if (C20020ed.m57232b(str)) {
            str2 = "<img/>";
        } else {
            c20001dm.m57008a((C20001dm) "<img src=\"").m57008a((C20001dm) str).m57008a((C20001dm) "\" style=\"");
            m56521a(drawable, c20001dm);
            str2 = "\">";
        }
        c20001dm.m57008a((C20001dm) str2);
    }

    @Override // com.quantummetric.instrument.internal.C19965ce
    /* renamed from: a */
    public final void mo56489a(C19981cu c19981cu) {
        super.mo56489a(c19981cu);
        AbstractC19924at abstractC19924at = this.f66776e;
        if (abstractC19924at == null || !((C19962cb) abstractC19924at).f67110r || c19981cu == null) {
            return;
        }
        final C19962cb c19962cb = (C19962cb) abstractC19924at;
        Drawable drawable = this.f66998V;
        if (drawable != null && (this.f66782k > 0 || this.f66781j > 0)) {
            c19981cu.m56726a(c19962cb, drawable, null, new InterfaceC19990db<String>() { // from class: com.quantummetric.instrument.internal.bn.1
                @Override // com.quantummetric.instrument.internal.InterfaceC19990db
                /* renamed from: a */
                public final /* bridge */ /* synthetic */ void mo56149a(String str) {
                    String str2 = str;
                    C19946bn.this.f66980B = str2;
                    c19962cb.f67116x = str2;
                }
            });
        }
        Drawable drawable2 = this.f66999W;
        if (drawable2 != null) {
            c19981cu.m56726a(c19962cb, drawable2, null, new InterfaceC19990db<String>() { // from class: com.quantummetric.instrument.internal.bn.2
                @Override // com.quantummetric.instrument.internal.InterfaceC19990db
                /* renamed from: a */
                public final /* bridge */ /* synthetic */ void mo56149a(String str) {
                    String str2 = str;
                    C19946bn.this.f66981C = str2;
                    c19962cb.f67117y = str2;
                }
            });
        }
        final int i14 = 0;
        while (true) {
            Drawable[] drawableArr = this.f66997U;
            if (i14 >= drawableArr.length) {
                return;
            }
            Drawable drawable3 = drawableArr[i14];
            if (drawable3 != null) {
                c19981cu.m56726a(c19962cb, drawable3, null, new InterfaceC19990db<String>() { // from class: com.quantummetric.instrument.internal.bn.3
                    @Override // com.quantummetric.instrument.internal.InterfaceC19990db
                    /* renamed from: a */
                    public final /* bridge */ /* synthetic */ void mo56149a(String str) {
                        String str2 = str;
                        String[] strArr = C19946bn.this.f66979A;
                        int i15 = i14;
                        strArr[i15] = str2;
                        c19962cb.f67115w[i15] = str2;
                    }
                });
            }
            i14++;
        }
    }

    @Override // com.quantummetric.instrument.internal.C19965ce, com.quantummetric.instrument.internal.AbstractC19923as
    /* renamed from: a */
    public final void mo56320a(C20001dm c20001dm) {
        if (this.f66795x) {
            super.mo56320a(c20001dm);
        }
        C19945bm.m56504a((AbstractC19923as) this, c20001dm);
    }

    @Override // com.quantummetric.instrument.internal.C19965ce
    /* renamed from: a */
    public final boolean mo56476a(Drawable drawable) {
        return !this.f67002Z && C19965ce.m56605b(drawable);
    }

    /* renamed from: a */
    public static boolean m56523a(View view) {
        if (view instanceof TextView) {
            return (view instanceof CheckBox) || (view instanceof RadioButton) || (view instanceof CheckedTextView) || C20029j.m57354j(view);
        }
        return false;
    }
}
