package p261g5;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import mm3.C52605m;
import p200e5.C23997b;
import p200e5.InterfaceC24009h;

/* compiled from: Cue.java */
/* renamed from: g5.a */
/* loaded from: classes.dex */
public final class C28880a {

    /* renamed from: a */
    public final CharSequence f107114a;

    /* renamed from: b */
    public final Layout.Alignment f107115b;

    /* renamed from: c */
    public final Layout.Alignment f107116c;

    /* renamed from: d */
    public final Bitmap f107117d;

    /* renamed from: e */
    public final float f107118e;

    /* renamed from: f */
    public final int f107119f;

    /* renamed from: g */
    public final int f107120g;

    /* renamed from: h */
    public final float f107121h;

    /* renamed from: i */
    public final int f107122i;

    /* renamed from: j */
    public final float f107123j;

    /* renamed from: k */
    public final float f107124k;

    /* renamed from: l */
    public final boolean f107125l;

    /* renamed from: m */
    public final int f107126m;

    /* renamed from: n */
    public final int f107127n;

    /* renamed from: o */
    public final float f107128o;

    /* renamed from: p */
    public final int f107129p;

    /* renamed from: q */
    public final float f107130q;

    /* renamed from: r */
    @Deprecated
    public static final C28880a f107105r = new b().m86031o("").m86017a();

    /* renamed from: s */
    public static final String f107106s = C4197k0.m19193E0(0);

    /* renamed from: t */
    public static final String f107107t = C4197k0.m19193E0(17);

    /* renamed from: u */
    public static final String f107108u = C4197k0.m19193E0(1);

    /* renamed from: v */
    public static final String f107109v = C4197k0.m19193E0(2);

    /* renamed from: w */
    public static final String f107110w = C4197k0.m19193E0(3);

    /* renamed from: x */
    public static final String f107111x = C4197k0.m19193E0(18);

    /* renamed from: y */
    public static final String f107112y = C4197k0.m19193E0(4);

    /* renamed from: z */
    public static final String f107113z = C4197k0.m19193E0(5);

    /* renamed from: A */
    public static final String f107093A = C4197k0.m19193E0(6);

    /* renamed from: B */
    public static final String f107094B = C4197k0.m19193E0(7);

    /* renamed from: C */
    public static final String f107095C = C4197k0.m19193E0(8);

    /* renamed from: D */
    public static final String f107096D = C4197k0.m19193E0(9);

    /* renamed from: E */
    public static final String f107097E = C4197k0.m19193E0(10);

    /* renamed from: F */
    public static final String f107098F = C4197k0.m19193E0(11);

    /* renamed from: G */
    public static final String f107099G = C4197k0.m19193E0(12);

    /* renamed from: H */
    public static final String f107100H = C4197k0.m19193E0(13);

    /* renamed from: I */
    public static final String f107101I = C4197k0.m19193E0(14);

    /* renamed from: J */
    public static final String f107102J = C4197k0.m19193E0(15);

    /* renamed from: K */
    public static final String f107103K = C4197k0.m19193E0(16);

    /* renamed from: L */
    @Deprecated
    public static final InterfaceC24009h<C28880a> f107104L = new C23997b();

    /* compiled from: Cue.java */
    /* renamed from: g5.a$b */
    public static final class b {

        /* renamed from: a */
        public CharSequence f107131a;

        /* renamed from: b */
        public Bitmap f107132b;

        /* renamed from: c */
        public Layout.Alignment f107133c;

        /* renamed from: d */
        public Layout.Alignment f107134d;

        /* renamed from: e */
        public float f107135e;

        /* renamed from: f */
        public int f107136f;

        /* renamed from: g */
        public int f107137g;

        /* renamed from: h */
        public float f107138h;

        /* renamed from: i */
        public int f107139i;

        /* renamed from: j */
        public int f107140j;

        /* renamed from: k */
        public float f107141k;

        /* renamed from: l */
        public float f107142l;

        /* renamed from: m */
        public float f107143m;

        /* renamed from: n */
        public boolean f107144n;

        /* renamed from: o */
        public int f107145o;

        /* renamed from: p */
        public int f107146p;

        /* renamed from: q */
        public float f107147q;

        /* renamed from: a */
        public C28880a m86017a() {
            return new C28880a(this.f107131a, this.f107133c, this.f107134d, this.f107132b, this.f107135e, this.f107136f, this.f107137g, this.f107138h, this.f107139i, this.f107140j, this.f107141k, this.f107142l, this.f107143m, this.f107144n, this.f107145o, this.f107146p, this.f107147q);
        }

        /* renamed from: b */
        public b m86018b() {
            this.f107144n = false;
            return this;
        }

        /* renamed from: c */
        public int m86019c() {
            return this.f107137g;
        }

        /* renamed from: d */
        public int m86020d() {
            return this.f107139i;
        }

        /* renamed from: e */
        public CharSequence m86021e() {
            return this.f107131a;
        }

        /* renamed from: f */
        public b m86022f(Bitmap bitmap) {
            this.f107132b = bitmap;
            return this;
        }

        /* renamed from: g */
        public b m86023g(float f14) {
            this.f107143m = f14;
            return this;
        }

        /* renamed from: h */
        public b m86024h(float f14, int i14) {
            this.f107135e = f14;
            this.f107136f = i14;
            return this;
        }

        /* renamed from: i */
        public b m86025i(int i14) {
            this.f107137g = i14;
            return this;
        }

        /* renamed from: j */
        public b m86026j(Layout.Alignment alignment) {
            this.f107134d = alignment;
            return this;
        }

        /* renamed from: k */
        public b m86027k(float f14) {
            this.f107138h = f14;
            return this;
        }

        /* renamed from: l */
        public b m86028l(int i14) {
            this.f107139i = i14;
            return this;
        }

        /* renamed from: m */
        public b m86029m(float f14) {
            this.f107147q = f14;
            return this;
        }

        /* renamed from: n */
        public b m86030n(float f14) {
            this.f107142l = f14;
            return this;
        }

        /* renamed from: o */
        public b m86031o(CharSequence charSequence) {
            this.f107131a = charSequence;
            return this;
        }

        /* renamed from: p */
        public b m86032p(Layout.Alignment alignment) {
            this.f107133c = alignment;
            return this;
        }

        /* renamed from: q */
        public b m86033q(float f14, int i14) {
            this.f107141k = f14;
            this.f107140j = i14;
            return this;
        }

        /* renamed from: r */
        public b m86034r(int i14) {
            this.f107146p = i14;
            return this;
        }

        /* renamed from: s */
        public b m86035s(int i14) {
            this.f107145o = i14;
            this.f107144n = true;
            return this;
        }

        public b() {
            this.f107131a = null;
            this.f107132b = null;
            this.f107133c = null;
            this.f107134d = null;
            this.f107135e = -3.4028235E38f;
            this.f107136f = Integer.MIN_VALUE;
            this.f107137g = Integer.MIN_VALUE;
            this.f107138h = -3.4028235E38f;
            this.f107139i = Integer.MIN_VALUE;
            this.f107140j = Integer.MIN_VALUE;
            this.f107141k = -3.4028235E38f;
            this.f107142l = -3.4028235E38f;
            this.f107143m = -3.4028235E38f;
            this.f107144n = false;
            this.f107145o = DefaultPolylineConfiguration.color;
            this.f107146p = Integer.MIN_VALUE;
        }

        public b(C28880a c28880a) {
            this.f107131a = c28880a.f107114a;
            this.f107132b = c28880a.f107117d;
            this.f107133c = c28880a.f107115b;
            this.f107134d = c28880a.f107116c;
            this.f107135e = c28880a.f107118e;
            this.f107136f = c28880a.f107119f;
            this.f107137g = c28880a.f107120g;
            this.f107138h = c28880a.f107121h;
            this.f107139i = c28880a.f107122i;
            this.f107140j = c28880a.f107127n;
            this.f107141k = c28880a.f107128o;
            this.f107142l = c28880a.f107123j;
            this.f107143m = c28880a.f107124k;
            this.f107144n = c28880a.f107125l;
            this.f107145o = c28880a.f107126m;
            this.f107146p = c28880a.f107129p;
            this.f107147q = c28880a.f107130q;
        }
    }

    /* renamed from: b */
    public static C28880a m86013b(Bundle bundle) {
        b bVar = new b();
        CharSequence charSequence = bundle.getCharSequence(f107106s);
        if (charSequence != null) {
            bVar.m86031o(charSequence);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(f107107t);
            if (parcelableArrayList != null) {
                SpannableString spannableStringValueOf = SpannableString.valueOf(charSequence);
                Iterator it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    C28882c.m86038c((Bundle) it.next(), spannableStringValueOf);
                }
                bVar.m86031o(spannableStringValueOf);
            }
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(f107108u);
        if (alignment != null) {
            bVar.m86032p(alignment);
        }
        Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(f107109v);
        if (alignment2 != null) {
            bVar.m86026j(alignment2);
        }
        Bitmap bitmap = (Bitmap) bundle.getParcelable(f107110w);
        if (bitmap != null) {
            bVar.m86022f(bitmap);
        } else {
            byte[] byteArray = bundle.getByteArray(f107111x);
            if (byteArray != null) {
                bVar.m86022f(BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length));
            }
        }
        String str = f107112y;
        if (bundle.containsKey(str)) {
            String str2 = f107113z;
            if (bundle.containsKey(str2)) {
                bVar.m86024h(bundle.getFloat(str), bundle.getInt(str2));
            }
        }
        String str3 = f107093A;
        if (bundle.containsKey(str3)) {
            bVar.m86025i(bundle.getInt(str3));
        }
        String str4 = f107094B;
        if (bundle.containsKey(str4)) {
            bVar.m86027k(bundle.getFloat(str4));
        }
        String str5 = f107095C;
        if (bundle.containsKey(str5)) {
            bVar.m86028l(bundle.getInt(str5));
        }
        String str6 = f107097E;
        if (bundle.containsKey(str6)) {
            String str7 = f107096D;
            if (bundle.containsKey(str7)) {
                bVar.m86033q(bundle.getFloat(str6), bundle.getInt(str7));
            }
        }
        String str8 = f107098F;
        if (bundle.containsKey(str8)) {
            bVar.m86030n(bundle.getFloat(str8));
        }
        String str9 = f107099G;
        if (bundle.containsKey(str9)) {
            bVar.m86023g(bundle.getFloat(str9));
        }
        String str10 = f107100H;
        if (bundle.containsKey(str10)) {
            bVar.m86035s(bundle.getInt(str10));
        }
        if (!bundle.getBoolean(f107101I, false)) {
            bVar.m86018b();
        }
        String str11 = f107102J;
        if (bundle.containsKey(str11)) {
            bVar.m86034r(bundle.getInt(str11));
        }
        String str12 = f107103K;
        if (bundle.containsKey(str12)) {
            bVar.m86029m(bundle.getFloat(str12));
        }
        return bVar.m86017a();
    }

    /* renamed from: a */
    public b m86014a() {
        return new b();
    }

    /* renamed from: c */
    public final Bundle m86015c() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.f107114a;
        if (charSequence != null) {
            bundle.putCharSequence(f107106s, charSequence);
            CharSequence charSequence2 = this.f107114a;
            if (charSequence2 instanceof Spanned) {
                ArrayList<Bundle> arrayListM86036a = C28882c.m86036a((Spanned) charSequence2);
                if (!arrayListM86036a.isEmpty()) {
                    bundle.putParcelableArrayList(f107107t, arrayListM86036a);
                }
            }
        }
        bundle.putSerializable(f107108u, this.f107115b);
        bundle.putSerializable(f107109v, this.f107116c);
        bundle.putFloat(f107112y, this.f107118e);
        bundle.putInt(f107113z, this.f107119f);
        bundle.putInt(f107093A, this.f107120g);
        bundle.putFloat(f107094B, this.f107121h);
        bundle.putInt(f107095C, this.f107122i);
        bundle.putInt(f107096D, this.f107127n);
        bundle.putFloat(f107097E, this.f107128o);
        bundle.putFloat(f107098F, this.f107123j);
        bundle.putFloat(f107099G, this.f107124k);
        bundle.putBoolean(f107101I, this.f107125l);
        bundle.putInt(f107100H, this.f107126m);
        bundle.putInt(f107102J, this.f107129p);
        bundle.putFloat(f107103K, this.f107130q);
        return bundle;
    }

    /* renamed from: d */
    public Bundle m86016d() {
        Bundle bundleM86015c = m86015c();
        if (this.f107117d != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C4176a.m19076g(this.f107117d.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
            bundleM86015c.putByteArray(f107111x, byteArrayOutputStream.toByteArray());
        }
        return bundleM86015c;
    }

    public boolean equals(Object obj) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (this == obj) {
            return true;
        }
        if (obj != null && C28880a.class == obj.getClass()) {
            C28880a c28880a = (C28880a) obj;
            if (TextUtils.equals(this.f107114a, c28880a.f107114a) && this.f107115b == c28880a.f107115b && this.f107116c == c28880a.f107116c && ((bitmap = this.f107117d) != null ? !((bitmap2 = c28880a.f107117d) == null || !bitmap.sameAs(bitmap2)) : c28880a.f107117d == null) && this.f107118e == c28880a.f107118e && this.f107119f == c28880a.f107119f && this.f107120g == c28880a.f107120g && this.f107121h == c28880a.f107121h && this.f107122i == c28880a.f107122i && this.f107123j == c28880a.f107123j && this.f107124k == c28880a.f107124k && this.f107125l == c28880a.f107125l && this.f107126m == c28880a.f107126m && this.f107127n == c28880a.f107127n && this.f107128o == c28880a.f107128o && this.f107129p == c28880a.f107129p && this.f107130q == c28880a.f107130q) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return C52605m.m165272b(this.f107114a, this.f107115b, this.f107116c, this.f107117d, Float.valueOf(this.f107118e), Integer.valueOf(this.f107119f), Integer.valueOf(this.f107120g), Float.valueOf(this.f107121h), Integer.valueOf(this.f107122i), Float.valueOf(this.f107123j), Float.valueOf(this.f107124k), Boolean.valueOf(this.f107125l), Integer.valueOf(this.f107126m), Integer.valueOf(this.f107127n), Float.valueOf(this.f107128o), Integer.valueOf(this.f107129p), Float.valueOf(this.f107130q));
    }

    public C28880a(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f14, int i14, int i15, float f15, int i16, int i17, float f16, float f17, float f18, boolean z14, int i18, int i19, float f19) {
        if (charSequence == null) {
            C4176a.m19074e(bitmap);
        } else {
            C4176a.m19070a(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f107114a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f107114a = charSequence.toString();
        } else {
            this.f107114a = null;
        }
        this.f107115b = alignment;
        this.f107116c = alignment2;
        this.f107117d = bitmap;
        this.f107118e = f14;
        this.f107119f = i14;
        this.f107120g = i15;
        this.f107121h = f15;
        this.f107122i = i16;
        this.f107123j = f17;
        this.f107124k = f18;
        this.f107125l = z14;
        this.f107126m = i18;
        this.f107127n = i17;
        this.f107128o = f16;
        this.f107129p = i19;
        this.f107130q = f19;
    }
}
