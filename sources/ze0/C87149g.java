package ze0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import com.caverock.androidsvg.SVGParseException;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ze0.C87144b;

/* compiled from: SVG.java */
/* renamed from: ze0.g */
/* loaded from: classes17.dex */
public class C87149g {

    /* renamed from: g */
    public static boolean f360346g = true;

    /* renamed from: a */
    public f0 f360347a = null;

    /* renamed from: b */
    public String f360348b = "";

    /* renamed from: c */
    public String f360349c = "";

    /* renamed from: d */
    public float f360350d = 96.0f;

    /* renamed from: e */
    public C87144b.r f360351e = new C87144b.r();

    /* renamed from: f */
    public Map<String, l0> f360352f = new HashMap();

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f360353a;

        static {
            int[] iArr = new int[d1.values().length];
            f360353a = iArr;
            try {
                iArr[d1.px.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f360353a[d1.em.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f360353a[d1.ex.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f360353a[d1.in.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f360353a[d1.cm.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f360353a[d1.mm.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f360353a[d1.pt.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f360353a[d1.pc.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f360353a[d1.percent.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$a0 */
    public static class a0 extends z {
        @Override // ze0.C87149g.z, ze0.C87149g.n0
        /* renamed from: n */
        public String mo273551n() {
            return "polygon";
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$a1 */
    public static abstract class a1 extends y0 {

        /* renamed from: o */
        public List<p> f360354o;

        /* renamed from: p */
        public List<p> f360355p;

        /* renamed from: q */
        public List<p> f360356q;

        /* renamed from: r */
        public List<p> f360357r;
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$b0 */
    public static class b0 extends l {

        /* renamed from: o */
        public p f360362o;

        /* renamed from: p */
        public p f360363p;

        /* renamed from: q */
        public p f360364q;

        /* renamed from: r */
        public p f360365r;

        /* renamed from: s */
        public p f360366s;

        /* renamed from: t */
        public p f360367t;

        @Override // ze0.C87149g.n0
        /* renamed from: n */
        public String mo273551n() {
            return "rect";
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$b1 */
    public interface b1 {
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$c */
    public static class c {

        /* renamed from: a */
        public p f360368a;

        /* renamed from: b */
        public p f360369b;

        /* renamed from: c */
        public p f360370c;

        /* renamed from: d */
        public p f360371d;

        public c(p pVar, p pVar2, p pVar3, p pVar4) {
            this.f360368a = pVar;
            this.f360369b = pVar2;
            this.f360370c = pVar3;
            this.f360371d = pVar4;
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$c1 */
    public static class c1 extends n0 implements x0 {

        /* renamed from: c */
        public String f360372c;

        /* renamed from: d */
        public b1 f360373d;

        public c1(String str) {
            this.f360372c = str;
        }

        @Override // ze0.C87149g.x0
        /* renamed from: d */
        public b1 mo273559d() {
            return this.f360373d;
        }

        public String toString() {
            return "TextChild: '" + this.f360372c + "'";
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$d */
    public static class d extends l {

        /* renamed from: o */
        public p f360374o;

        /* renamed from: p */
        public p f360375p;

        /* renamed from: q */
        public p f360376q;

        @Override // ze0.C87149g.n0
        /* renamed from: n */
        public String mo273551n() {
            return "circle";
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$d1 */
    public enum d1 {
        px,
        em,
        ex,
        in,
        cm,
        mm,
        pt,
        pc,
        percent
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$e */
    public static class e extends m implements t {

        /* renamed from: p */
        public Boolean f360388p;

        @Override // ze0.C87149g.m, ze0.C87149g.n0
        /* renamed from: n */
        public String mo273551n() {
            return "clipPath";
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$e0 */
    public static class e0 implements Cloneable {

        /* renamed from: A */
        public String f360389A;

        /* renamed from: B */
        public String f360390B;

        /* renamed from: C */
        public String f360391C;

        /* renamed from: D */
        public Boolean f360392D;

        /* renamed from: E */
        public Boolean f360393E;

        /* renamed from: F */
        public o0 f360394F;

        /* renamed from: G */
        public Float f360395G;

        /* renamed from: H */
        public String f360396H;

        /* renamed from: I */
        public a f360397I;

        /* renamed from: J */
        public String f360398J;

        /* renamed from: K */
        public o0 f360399K;

        /* renamed from: L */
        public Float f360400L;

        /* renamed from: M */
        public o0 f360401M;

        /* renamed from: N */
        public Float f360402N;

        /* renamed from: O */
        public i f360403O;

        /* renamed from: P */
        public e f360404P;

        /* renamed from: d */
        public long f360405d = 0;

        /* renamed from: e */
        public o0 f360406e;

        /* renamed from: f */
        public a f360407f;

        /* renamed from: g */
        public Float f360408g;

        /* renamed from: h */
        public o0 f360409h;

        /* renamed from: i */
        public Float f360410i;

        /* renamed from: j */
        public p f360411j;

        /* renamed from: k */
        public c f360412k;

        /* renamed from: l */
        public d f360413l;

        /* renamed from: m */
        public Float f360414m;

        /* renamed from: n */
        public p[] f360415n;

        /* renamed from: o */
        public p f360416o;

        /* renamed from: p */
        public Float f360417p;

        /* renamed from: q */
        public f f360418q;

        /* renamed from: r */
        public List<String> f360419r;

        /* renamed from: s */
        public p f360420s;

        /* renamed from: t */
        public Integer f360421t;

        /* renamed from: u */
        public b f360422u;

        /* renamed from: v */
        public g f360423v;

        /* renamed from: w */
        public h f360424w;

        /* renamed from: x */
        public f f360425x;

        /* renamed from: y */
        public Boolean f360426y;

        /* renamed from: z */
        public c f360427z;

        /* compiled from: SVG.java */
        /* renamed from: ze0.g$e0$a */
        public enum a {
            NonZero,
            EvenOdd
        }

        /* compiled from: SVG.java */
        /* renamed from: ze0.g$e0$b */
        public enum b {
            Normal,
            Italic,
            Oblique
        }

        /* compiled from: SVG.java */
        /* renamed from: ze0.g$e0$c */
        public enum c {
            Butt,
            Round,
            Square
        }

        /* compiled from: SVG.java */
        /* renamed from: ze0.g$e0$d */
        public enum d {
            Miter,
            Round,
            Bevel
        }

        /* compiled from: SVG.java */
        /* renamed from: ze0.g$e0$e */
        public enum e {
            auto,
            optimizeQuality,
            optimizeSpeed
        }

        /* compiled from: SVG.java */
        /* renamed from: ze0.g$e0$f */
        public enum f {
            Start,
            Middle,
            End
        }

        /* compiled from: SVG.java */
        /* renamed from: ze0.g$e0$g */
        public enum g {
            None,
            Underline,
            Overline,
            LineThrough,
            Blink
        }

        /* compiled from: SVG.java */
        /* renamed from: ze0.g$e0$h */
        public enum h {
            LTR,
            RTL
        }

        /* compiled from: SVG.java */
        /* renamed from: ze0.g$e0$i */
        public enum i {
            None,
            NonScalingStroke
        }

        /* renamed from: a */
        public static e0 m273560a() {
            e0 e0Var = new e0();
            e0Var.f360405d = -1L;
            f fVar = f.f360468e;
            e0Var.f360406e = fVar;
            a aVar = a.NonZero;
            e0Var.f360407f = aVar;
            Float fValueOf = Float.valueOf(1.0f);
            e0Var.f360408g = fValueOf;
            e0Var.f360409h = null;
            e0Var.f360410i = fValueOf;
            e0Var.f360411j = new p(1.0f);
            e0Var.f360412k = c.Butt;
            e0Var.f360413l = d.Miter;
            e0Var.f360414m = Float.valueOf(4.0f);
            e0Var.f360415n = null;
            e0Var.f360416o = new p(0.0f);
            e0Var.f360417p = fValueOf;
            e0Var.f360418q = fVar;
            e0Var.f360419r = null;
            e0Var.f360420s = new p(12.0f, d1.pt);
            e0Var.f360421t = 400;
            e0Var.f360422u = b.Normal;
            e0Var.f360423v = g.None;
            e0Var.f360424w = h.LTR;
            e0Var.f360425x = f.Start;
            Boolean bool = Boolean.TRUE;
            e0Var.f360426y = bool;
            e0Var.f360427z = null;
            e0Var.f360389A = null;
            e0Var.f360390B = null;
            e0Var.f360391C = null;
            e0Var.f360392D = bool;
            e0Var.f360393E = bool;
            e0Var.f360394F = fVar;
            e0Var.f360395G = fValueOf;
            e0Var.f360396H = null;
            e0Var.f360397I = aVar;
            e0Var.f360398J = null;
            e0Var.f360399K = null;
            e0Var.f360400L = fValueOf;
            e0Var.f360401M = null;
            e0Var.f360402N = fValueOf;
            e0Var.f360403O = i.None;
            e0Var.f360404P = e.auto;
            return e0Var;
        }

        /* renamed from: c */
        public void m273561c(boolean z14) {
            Float fValueOf = Float.valueOf(1.0f);
            Boolean bool = Boolean.TRUE;
            this.f360392D = bool;
            if (!z14) {
                bool = Boolean.FALSE;
            }
            this.f360426y = bool;
            this.f360427z = null;
            this.f360396H = null;
            this.f360417p = fValueOf;
            this.f360394F = f.f360468e;
            this.f360395G = fValueOf;
            this.f360398J = null;
            this.f360399K = null;
            this.f360400L = fValueOf;
            this.f360401M = null;
            this.f360402N = fValueOf;
            this.f360403O = i.None;
        }

        public Object clone() throws CloneNotSupportedException {
            e0 e0Var = (e0) super.clone();
            p[] pVarArr = this.f360415n;
            if (pVarArr != null) {
                e0Var.f360415n = (p[]) pVarArr.clone();
            }
            return e0Var;
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$e1 */
    public static class e1 extends m {

        /* renamed from: p */
        public String f360463p;

        /* renamed from: q */
        public p f360464q;

        /* renamed from: r */
        public p f360465r;

        /* renamed from: s */
        public p f360466s;

        /* renamed from: t */
        public p f360467t;

        @Override // ze0.C87149g.m, ze0.C87149g.n0
        /* renamed from: n */
        public String mo273551n() {
            return "use";
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$f */
    public static class f extends o0 {

        /* renamed from: e */
        public static final f f360468e = new f(DefaultPolylineConfiguration.color);

        /* renamed from: f */
        public static final f f360469f = new f(0);

        /* renamed from: d */
        public int f360470d;

        public f(int i14) {
            this.f360470d = i14;
        }

        public String toString() {
            return String.format("#%08x", Integer.valueOf(this.f360470d));
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$f0 */
    public static class f0 extends r0 {

        /* renamed from: q */
        public p f360471q;

        /* renamed from: r */
        public p f360472r;

        /* renamed from: s */
        public p f360473s;

        /* renamed from: t */
        public p f360474t;

        /* renamed from: u */
        public String f360475u;

        @Override // ze0.C87149g.n0
        /* renamed from: n */
        public String mo273551n() {
            return "svg";
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$f1 */
    public static class f1 extends r0 implements t {
        @Override // ze0.C87149g.n0
        /* renamed from: n */
        public String mo273551n() {
            return "view";
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$g */
    public static class g extends o0 {

        /* renamed from: d */
        public static g f360476d = new g();

        /* renamed from: a */
        public static g m273562a() {
            return f360476d;
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$g0 */
    public interface g0 {
        /* renamed from: a */
        String mo273563a();

        /* renamed from: b */
        void mo273564b(Set<String> set);

        /* renamed from: e */
        void mo273565e(Set<String> set);

        /* renamed from: f */
        Set<String> mo273566f();

        Set<String> getRequiredFeatures();

        /* renamed from: h */
        Set<String> mo273567h();

        /* renamed from: i */
        void mo273568i(Set<String> set);

        /* renamed from: j */
        void mo273569j(Set<String> set);

        /* renamed from: k */
        void mo273570k(String str);

        /* renamed from: m */
        Set<String> mo273571m();
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$h */
    public static class h extends m implements t {
        @Override // ze0.C87149g.m, ze0.C87149g.n0
        /* renamed from: n */
        public String mo273551n() {
            return "defs";
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$h0 */
    public static abstract class h0 extends k0 implements j0, g0 {

        /* renamed from: i */
        public List<n0> f360477i = new ArrayList();

        /* renamed from: j */
        public Set<String> f360478j = null;

        /* renamed from: k */
        public String f360479k = null;

        /* renamed from: l */
        public Set<String> f360480l = null;

        /* renamed from: m */
        public Set<String> f360481m = null;

        /* renamed from: n */
        public Set<String> f360482n = null;

        @Override // ze0.C87149g.g0
        /* renamed from: a */
        public String mo273563a() {
            return this.f360479k;
        }

        @Override // ze0.C87149g.g0
        /* renamed from: b */
        public void mo273564b(Set<String> set) {
            this.f360482n = set;
        }

        @Override // ze0.C87149g.j0
        /* renamed from: c */
        public List<n0> mo273557c() {
            return this.f360477i;
        }

        @Override // ze0.C87149g.g0
        /* renamed from: e */
        public void mo273565e(Set<String> set) {
            this.f360480l = set;
        }

        @Override // ze0.C87149g.g0
        /* renamed from: f */
        public Set<String> mo273566f() {
            return this.f360481m;
        }

        @Override // ze0.C87149g.j0
        /* renamed from: g */
        public void mo273558g(n0 n0Var) throws SVGParseException {
            this.f360477i.add(n0Var);
        }

        @Override // ze0.C87149g.g0
        public Set<String> getRequiredFeatures() {
            return this.f360478j;
        }

        @Override // ze0.C87149g.g0
        /* renamed from: h */
        public Set<String> mo273567h() {
            return null;
        }

        @Override // ze0.C87149g.g0
        /* renamed from: i */
        public void mo273568i(Set<String> set) {
            this.f360478j = set;
        }

        @Override // ze0.C87149g.g0
        /* renamed from: j */
        public void mo273569j(Set<String> set) {
            this.f360481m = set;
        }

        @Override // ze0.C87149g.g0
        /* renamed from: k */
        public void mo273570k(String str) {
            this.f360479k = str;
        }

        @Override // ze0.C87149g.g0
        /* renamed from: m */
        public Set<String> mo273571m() {
            return this.f360482n;
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$i */
    public static class i extends l {

        /* renamed from: o */
        public p f360483o;

        /* renamed from: p */
        public p f360484p;

        /* renamed from: q */
        public p f360485q;

        /* renamed from: r */
        public p f360486r;

        @Override // ze0.C87149g.n0
        /* renamed from: n */
        public String mo273551n() {
            return "ellipse";
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$i0 */
    public static abstract class i0 extends k0 implements g0 {

        /* renamed from: i */
        public Set<String> f360487i = null;

        /* renamed from: j */
        public String f360488j = null;

        /* renamed from: k */
        public Set<String> f360489k = null;

        /* renamed from: l */
        public Set<String> f360490l = null;

        /* renamed from: m */
        public Set<String> f360491m = null;

        @Override // ze0.C87149g.g0
        /* renamed from: a */
        public String mo273563a() {
            return this.f360488j;
        }

        @Override // ze0.C87149g.g0
        /* renamed from: b */
        public void mo273564b(Set<String> set) {
            this.f360491m = set;
        }

        @Override // ze0.C87149g.g0
        /* renamed from: e */
        public void mo273565e(Set<String> set) {
            this.f360489k = set;
        }

        @Override // ze0.C87149g.g0
        /* renamed from: f */
        public Set<String> mo273566f() {
            return this.f360490l;
        }

        @Override // ze0.C87149g.g0
        public Set<String> getRequiredFeatures() {
            return this.f360487i;
        }

        @Override // ze0.C87149g.g0
        /* renamed from: h */
        public Set<String> mo273567h() {
            return this.f360489k;
        }

        @Override // ze0.C87149g.g0
        /* renamed from: i */
        public void mo273568i(Set<String> set) {
            this.f360487i = set;
        }

        @Override // ze0.C87149g.g0
        /* renamed from: j */
        public void mo273569j(Set<String> set) {
            this.f360490l = set;
        }

        @Override // ze0.C87149g.g0
        /* renamed from: k */
        public void mo273570k(String str) {
            this.f360488j = str;
        }

        @Override // ze0.C87149g.g0
        /* renamed from: m */
        public Set<String> mo273571m() {
            return this.f360491m;
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$j */
    public static abstract class j extends l0 implements j0 {

        /* renamed from: h */
        public List<n0> f360492h = new ArrayList();

        /* renamed from: i */
        public Boolean f360493i;

        /* renamed from: j */
        public Matrix f360494j;

        /* renamed from: k */
        public k f360495k;

        /* renamed from: l */
        public String f360496l;

        @Override // ze0.C87149g.j0
        /* renamed from: c */
        public List<n0> mo273557c() {
            return this.f360492h;
        }

        @Override // ze0.C87149g.j0
        /* renamed from: g */
        public void mo273558g(n0 n0Var) throws SVGParseException {
            if (n0Var instanceof d0) {
                this.f360492h.add(n0Var);
                return;
            }
            throw new SVGParseException("Gradient elements cannot contain " + n0Var + " elements.");
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$j0 */
    public interface j0 {
        /* renamed from: c */
        List<n0> mo273557c();

        /* renamed from: g */
        void mo273558g(n0 n0Var) throws SVGParseException;
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$k */
    public enum k {
        pad,
        reflect,
        repeat
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$k0 */
    public static abstract class k0 extends l0 {

        /* renamed from: h */
        public b f360501h = null;
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$l */
    public static abstract class l extends i0 implements n {

        /* renamed from: n */
        public Matrix f360502n;

        @Override // ze0.C87149g.n
        /* renamed from: l */
        public void mo273572l(Matrix matrix) {
            this.f360502n = matrix;
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$l0 */
    public static abstract class l0 extends n0 {

        /* renamed from: c */
        public String f360503c = null;

        /* renamed from: d */
        public Boolean f360504d = null;

        /* renamed from: e */
        public e0 f360505e = null;

        /* renamed from: f */
        public e0 f360506f = null;

        /* renamed from: g */
        public List<String> f360507g = null;

        public String toString() {
            return mo273551n();
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$m */
    public static class m extends h0 implements n {

        /* renamed from: o */
        public Matrix f360508o;

        @Override // ze0.C87149g.n
        /* renamed from: l */
        public void mo273572l(Matrix matrix) {
            this.f360508o = matrix;
        }

        @Override // ze0.C87149g.n0
        /* renamed from: n */
        public String mo273551n() {
            return "group";
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$m0 */
    public static class m0 extends j {

        /* renamed from: m */
        public p f360509m;

        /* renamed from: n */
        public p f360510n;

        /* renamed from: o */
        public p f360511o;

        /* renamed from: p */
        public p f360512p;

        @Override // ze0.C87149g.n0
        /* renamed from: n */
        public String mo273551n() {
            return "linearGradient";
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$n */
    public interface n {
        /* renamed from: l */
        void mo273572l(Matrix matrix);
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$n0 */
    public static class n0 {

        /* renamed from: a */
        public C87149g f360513a;

        /* renamed from: b */
        public j0 f360514b;

        /* renamed from: n */
        public String mo273551n() {
            return "";
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$o */
    public static class o extends p0 implements n {

        /* renamed from: p */
        public String f360515p;

        /* renamed from: q */
        public p f360516q;

        /* renamed from: r */
        public p f360517r;

        /* renamed from: s */
        public p f360518s;

        /* renamed from: t */
        public p f360519t;

        /* renamed from: u */
        public Matrix f360520u;

        @Override // ze0.C87149g.n
        /* renamed from: l */
        public void mo273572l(Matrix matrix) {
            this.f360520u = matrix;
        }

        @Override // ze0.C87149g.n0
        /* renamed from: n */
        public String mo273551n() {
            return ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG;
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$o0 */
    public static abstract class o0 implements Cloneable {
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$p0 */
    public static abstract class p0 extends h0 {

        /* renamed from: o */
        public C87147e f360523o = null;
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$q */
    public static class q extends l {

        /* renamed from: o */
        public p f360524o;

        /* renamed from: p */
        public p f360525p;

        /* renamed from: q */
        public p f360526q;

        /* renamed from: r */
        public p f360527r;

        @Override // ze0.C87149g.n0
        /* renamed from: n */
        public String mo273551n() {
            return "line";
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$q0 */
    public static class q0 extends j {

        /* renamed from: m */
        public p f360528m;

        /* renamed from: n */
        public p f360529n;

        /* renamed from: o */
        public p f360530o;

        /* renamed from: p */
        public p f360531p;

        /* renamed from: q */
        public p f360532q;

        @Override // ze0.C87149g.n0
        /* renamed from: n */
        public String mo273551n() {
            return "radialGradient";
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$r */
    public static class r extends r0 implements t {

        /* renamed from: q */
        public boolean f360533q;

        /* renamed from: r */
        public p f360534r;

        /* renamed from: s */
        public p f360535s;

        /* renamed from: t */
        public p f360536t;

        /* renamed from: u */
        public p f360537u;

        /* renamed from: v */
        public Float f360538v;

        @Override // ze0.C87149g.n0
        /* renamed from: n */
        public String mo273551n() {
            return "marker";
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$r0 */
    public static abstract class r0 extends p0 {

        /* renamed from: p */
        public b f360539p;
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$s */
    public static class s extends h0 implements t {

        /* renamed from: o */
        public Boolean f360540o;

        /* renamed from: p */
        public Boolean f360541p;

        /* renamed from: q */
        public p f360542q;

        /* renamed from: r */
        public p f360543r;

        /* renamed from: s */
        public p f360544s;

        /* renamed from: t */
        public p f360545t;

        @Override // ze0.C87149g.n0
        /* renamed from: n */
        public String mo273551n() {
            return "mask";
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$s0 */
    public static class s0 extends m {
        @Override // ze0.C87149g.m, ze0.C87149g.n0
        /* renamed from: n */
        public String mo273551n() {
            return "switch";
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$t */
    public interface t {
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$t0 */
    public static class t0 extends r0 implements t {
        @Override // ze0.C87149g.n0
        /* renamed from: n */
        public String mo273551n() {
            return "symbol";
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$u */
    public static class u extends o0 {

        /* renamed from: d */
        public String f360546d;

        /* renamed from: e */
        public o0 f360547e;

        public u(String str, o0 o0Var) {
            this.f360546d = str;
            this.f360547e = o0Var;
        }

        public String toString() {
            return this.f360546d + " " + this.f360547e;
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$u0 */
    public static class u0 extends y0 implements x0 {

        /* renamed from: o */
        public String f360548o;

        /* renamed from: p */
        public b1 f360549p;

        @Override // ze0.C87149g.x0
        /* renamed from: d */
        public b1 mo273559d() {
            return this.f360549p;
        }

        @Override // ze0.C87149g.n0
        /* renamed from: n */
        public String mo273551n() {
            return "tref";
        }

        /* renamed from: o */
        public void m273581o(b1 b1Var) {
            this.f360549p = b1Var;
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$v */
    public static class v extends l {

        /* renamed from: o */
        public w f360550o;

        /* renamed from: p */
        public Float f360551p;

        @Override // ze0.C87149g.n0
        /* renamed from: n */
        public String mo273551n() {
            return "path";
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$v0 */
    public static class v0 extends a1 implements x0 {

        /* renamed from: s */
        public b1 f360552s;

        @Override // ze0.C87149g.x0
        /* renamed from: d */
        public b1 mo273559d() {
            return this.f360552s;
        }

        @Override // ze0.C87149g.n0
        /* renamed from: n */
        public String mo273551n() {
            return "tspan";
        }

        /* renamed from: o */
        public void m273582o(b1 b1Var) {
            this.f360552s = b1Var;
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$w */
    public static class w implements x {

        /* renamed from: b */
        public int f360554b = 0;

        /* renamed from: d */
        public int f360556d = 0;

        /* renamed from: a */
        public byte[] f360553a = new byte[8];

        /* renamed from: c */
        public float[] f360555c = new float[16];

        @Override // ze0.C87149g.x
        /* renamed from: a */
        public void mo273583a(float f14, float f15) {
            m273588f((byte) 0);
            m273589g(2);
            float[] fArr = this.f360555c;
            int i14 = this.f360556d;
            int i15 = i14 + 1;
            this.f360556d = i15;
            fArr[i14] = f14;
            this.f360556d = i14 + 2;
            fArr[i15] = f15;
        }

        @Override // ze0.C87149g.x
        /* renamed from: b */
        public void mo273584b(float f14, float f15) {
            m273588f((byte) 1);
            m273589g(2);
            float[] fArr = this.f360555c;
            int i14 = this.f360556d;
            int i15 = i14 + 1;
            this.f360556d = i15;
            fArr[i14] = f14;
            this.f360556d = i14 + 2;
            fArr[i15] = f15;
        }

        @Override // ze0.C87149g.x
        /* renamed from: c */
        public void mo273585c(float f14, float f15, float f16, float f17, float f18, float f19) {
            m273588f((byte) 2);
            m273589g(6);
            float[] fArr = this.f360555c;
            int i14 = this.f360556d;
            int i15 = i14 + 1;
            this.f360556d = i15;
            fArr[i14] = f14;
            int i16 = i14 + 2;
            this.f360556d = i16;
            fArr[i15] = f15;
            int i17 = i14 + 3;
            this.f360556d = i17;
            fArr[i16] = f16;
            int i18 = i14 + 4;
            this.f360556d = i18;
            fArr[i17] = f17;
            int i19 = i14 + 5;
            this.f360556d = i19;
            fArr[i18] = f18;
            this.f360556d = i14 + 6;
            fArr[i19] = f19;
        }

        @Override // ze0.C87149g.x
        public void close() {
            m273588f((byte) 8);
        }

        @Override // ze0.C87149g.x
        /* renamed from: d */
        public void mo273586d(float f14, float f15, float f16, float f17) {
            m273588f((byte) 3);
            m273589g(4);
            float[] fArr = this.f360555c;
            int i14 = this.f360556d;
            int i15 = i14 + 1;
            this.f360556d = i15;
            fArr[i14] = f14;
            int i16 = i14 + 2;
            this.f360556d = i16;
            fArr[i15] = f15;
            int i17 = i14 + 3;
            this.f360556d = i17;
            fArr[i16] = f16;
            this.f360556d = i14 + 4;
            fArr[i17] = f17;
        }

        @Override // ze0.C87149g.x
        /* renamed from: e */
        public void mo273587e(float f14, float f15, float f16, boolean z14, boolean z15, float f17, float f18) {
            m273588f((byte) ((z14 ? 2 : 0) | 4 | (z15 ? 1 : 0)));
            m273589g(5);
            float[] fArr = this.f360555c;
            int i14 = this.f360556d;
            int i15 = i14 + 1;
            this.f360556d = i15;
            fArr[i14] = f14;
            int i16 = i14 + 2;
            this.f360556d = i16;
            fArr[i15] = f15;
            int i17 = i14 + 3;
            this.f360556d = i17;
            fArr[i16] = f16;
            int i18 = i14 + 4;
            this.f360556d = i18;
            fArr[i17] = f17;
            this.f360556d = i14 + 5;
            fArr[i18] = f18;
        }

        /* renamed from: f */
        public final void m273588f(byte b14) {
            int i14 = this.f360554b;
            byte[] bArr = this.f360553a;
            if (i14 == bArr.length) {
                byte[] bArr2 = new byte[bArr.length * 2];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                this.f360553a = bArr2;
            }
            byte[] bArr3 = this.f360553a;
            int i15 = this.f360554b;
            this.f360554b = i15 + 1;
            bArr3[i15] = b14;
        }

        /* renamed from: g */
        public final void m273589g(int i14) {
            float[] fArr = this.f360555c;
            if (fArr.length < this.f360556d + i14) {
                float[] fArr2 = new float[fArr.length * 2];
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                this.f360555c = fArr2;
            }
        }

        /* renamed from: h */
        public void m273590h(x xVar) {
            int i14 = 0;
            for (int i15 = 0; i15 < this.f360554b; i15++) {
                byte b14 = this.f360553a[i15];
                if (b14 == 0) {
                    float[] fArr = this.f360555c;
                    int i16 = i14 + 1;
                    float f14 = fArr[i14];
                    i14 += 2;
                    xVar.mo273583a(f14, fArr[i16]);
                } else if (b14 == 1) {
                    float[] fArr2 = this.f360555c;
                    int i17 = i14 + 1;
                    float f15 = fArr2[i14];
                    i14 += 2;
                    xVar.mo273584b(f15, fArr2[i17]);
                } else if (b14 == 2) {
                    float[] fArr3 = this.f360555c;
                    xVar.mo273585c(fArr3[i14], fArr3[i14 + 1], fArr3[i14 + 2], fArr3[i14 + 3], fArr3[i14 + 4], fArr3[i14 + 5]);
                    i14 += 6;
                } else if (b14 == 3) {
                    float[] fArr4 = this.f360555c;
                    float f16 = fArr4[i14];
                    float f17 = fArr4[i14 + 1];
                    int i18 = i14 + 3;
                    float f18 = fArr4[i14 + 2];
                    i14 += 4;
                    xVar.mo273586d(f16, f17, f18, fArr4[i18]);
                } else if (b14 != 8) {
                    boolean z14 = (b14 & 2) != 0;
                    boolean z15 = (b14 & 1) != 0;
                    float[] fArr5 = this.f360555c;
                    xVar.mo273587e(fArr5[i14], fArr5[i14 + 1], fArr5[i14 + 2], z14, z15, fArr5[i14 + 3], fArr5[i14 + 4]);
                    i14 += 5;
                } else {
                    xVar.close();
                }
            }
        }

        /* renamed from: i */
        public boolean m273591i() {
            return this.f360554b == 0;
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$w0 */
    public static class w0 extends a1 implements b1, n {

        /* renamed from: s */
        public Matrix f360557s;

        @Override // ze0.C87149g.n
        /* renamed from: l */
        public void mo273572l(Matrix matrix) {
            this.f360557s = matrix;
        }

        @Override // ze0.C87149g.n0
        /* renamed from: n */
        public String mo273551n() {
            return TextNodeElement.JSON_PROPERTY_TEXT;
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$x */
    public interface x {
        /* renamed from: a */
        void mo273583a(float f14, float f15);

        /* renamed from: b */
        void mo273584b(float f14, float f15);

        /* renamed from: c */
        void mo273585c(float f14, float f15, float f16, float f17, float f18, float f19);

        void close();

        /* renamed from: d */
        void mo273586d(float f14, float f15, float f16, float f17);

        /* renamed from: e */
        void mo273587e(float f14, float f15, float f16, boolean z14, boolean z15, float f17, float f18);
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$x0 */
    public interface x0 {
        /* renamed from: d */
        b1 mo273559d();
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$y */
    public static class y extends r0 implements t {

        /* renamed from: q */
        public Boolean f360558q;

        /* renamed from: r */
        public Boolean f360559r;

        /* renamed from: s */
        public Matrix f360560s;

        /* renamed from: t */
        public p f360561t;

        /* renamed from: u */
        public p f360562u;

        /* renamed from: v */
        public p f360563v;

        /* renamed from: w */
        public p f360564w;

        /* renamed from: x */
        public String f360565x;

        @Override // ze0.C87149g.n0
        /* renamed from: n */
        public String mo273551n() {
            return "pattern";
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$y0 */
    public static abstract class y0 extends h0 {
        @Override // ze0.C87149g.h0, ze0.C87149g.j0
        /* renamed from: g */
        public void mo273558g(n0 n0Var) throws SVGParseException {
            if (n0Var instanceof x0) {
                this.f360477i.add(n0Var);
                return;
            }
            throw new SVGParseException("Text content elements cannot contain " + n0Var + " elements.");
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$z */
    public static class z extends l {

        /* renamed from: o */
        public float[] f360566o;

        @Override // ze0.C87149g.n0
        /* renamed from: n */
        public String mo273551n() {
            return "polyline";
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$z0 */
    public static class z0 extends y0 implements x0 {

        /* renamed from: o */
        public String f360567o;

        /* renamed from: p */
        public p f360568p;

        /* renamed from: q */
        public b1 f360569q;

        @Override // ze0.C87149g.x0
        /* renamed from: d */
        public b1 mo273559d() {
            return this.f360569q;
        }

        @Override // ze0.C87149g.n0
        /* renamed from: n */
        public String mo273551n() {
            return "textPath";
        }

        /* renamed from: o */
        public void m273592o(b1 b1Var) {
            this.f360569q = b1Var;
        }
    }

    /* renamed from: k */
    public static C87151i m273524k() {
        return null;
    }

    /* renamed from: l */
    public static C87149g m273525l(InputStream inputStream) throws SVGParseException {
        return new C87152j().m273817z(inputStream, f360346g);
    }

    /* renamed from: A */
    public void m273526A(String str) {
        this.f360348b = str;
    }

    /* renamed from: a */
    public void m273527a(C87144b.r rVar) {
        this.f360351e.m273494b(rVar);
    }

    /* renamed from: b */
    public void m273528b() {
        this.f360351e.m273497e(C87144b.u.RenderOptions);
    }

    /* renamed from: c */
    public final String m273529c(String str) {
        if (str.startsWith("\"") && str.endsWith("\"")) {
            str = str.substring(1, str.length() - 1).replace("\\\"", "\"");
        } else if (str.startsWith("'") && str.endsWith("'")) {
            str = str.substring(1, str.length() - 1).replace("\\'", "'");
        }
        return str.replace("\\\n", "").replace("\\A", "\n");
    }

    /* renamed from: d */
    public List<C87144b.p> m273530d() {
        return this.f360351e.m273495c();
    }

    /* renamed from: e */
    public final b m273531e(float f14) {
        d1 d1Var;
        d1 d1Var2;
        d1 d1Var3;
        d1 d1Var4;
        float fM273574c;
        d1 d1Var5;
        f0 f0Var = this.f360347a;
        p pVar = f0Var.f360473s;
        p pVar2 = f0Var.f360474t;
        if (pVar == null || pVar.m273580i() || (d1Var = pVar.f360522e) == (d1Var2 = d1.percent) || d1Var == (d1Var3 = d1.em) || d1Var == (d1Var4 = d1.ex)) {
            return new b(-1.0f, -1.0f, -1.0f, -1.0f);
        }
        float fM273574c2 = pVar.m273574c(f14);
        if (pVar2 == null) {
            b bVar = this.f360347a.f360539p;
            fM273574c = bVar != null ? (bVar.f360361d * fM273574c2) / bVar.f360360c : fM273574c2;
        } else {
            if (pVar2.m273580i() || (d1Var5 = pVar2.f360522e) == d1Var2 || d1Var5 == d1Var3 || d1Var5 == d1Var4) {
                return new b(-1.0f, -1.0f, -1.0f, -1.0f);
            }
            fM273574c = pVar2.m273574c(f14);
        }
        return new b(0.0f, 0.0f, fM273574c2, fM273574c);
    }

    /* renamed from: f */
    public float m273532f() {
        if (this.f360347a != null) {
            return m273531e(this.f360350d).f360361d;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    /* renamed from: g */
    public RectF m273533g() {
        f0 f0Var = this.f360347a;
        if (f0Var == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        b bVar = f0Var.f360539p;
        if (bVar == null) {
            return null;
        }
        return bVar.m273555d();
    }

    /* renamed from: h */
    public float m273534h() {
        if (this.f360347a != null) {
            return m273531e(this.f360350d).f360360c;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    /* renamed from: i */
    public l0 m273535i(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.equals(this.f360347a.f360503c)) {
            return this.f360347a;
        }
        if (this.f360352f.containsKey(str)) {
            return this.f360352f.get(str);
        }
        l0 l0VarM273536j = m273536j(this.f360347a, str);
        this.f360352f.put(str, l0VarM273536j);
        return l0VarM273536j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    public final l0 m273536j(j0 j0Var, String str) {
        l0 l0VarM273536j;
        l0 l0Var = (l0) j0Var;
        if (str.equals(l0Var.f360503c)) {
            return l0Var;
        }
        for (Object obj : j0Var.mo273557c()) {
            if (obj instanceof l0) {
                l0 l0Var2 = (l0) obj;
                if (str.equals(l0Var2.f360503c)) {
                    return l0Var2;
                }
                if ((obj instanceof j0) && (l0VarM273536j = m273536j((j0) obj, str)) != null) {
                    return l0VarM273536j;
                }
            }
        }
        return null;
    }

    /* renamed from: m */
    public f0 m273537m() {
        return this.f360347a;
    }

    /* renamed from: n */
    public boolean m273538n() {
        return !this.f360351e.m273496d();
    }

    /* renamed from: o */
    public void m273539o(Canvas canvas, C87148f c87148f) {
        if (c87148f == null) {
            c87148f = new C87148f();
        }
        if (!c87148f.m273522g()) {
            c87148f.m273523h(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        }
        new C87150h(canvas, this.f360350d).m273621G0(this, c87148f);
    }

    /* renamed from: p */
    public Picture m273540p() {
        return m273542r(null);
    }

    /* renamed from: q */
    public Picture m273541q(int i14, int i15, C87148f c87148f) {
        Picture picture = new Picture();
        Canvas canvasBeginRecording = picture.beginRecording(i14, i15);
        if (c87148f == null || c87148f.f360345f == null) {
            c87148f = c87148f == null ? new C87148f() : new C87148f(c87148f);
            c87148f.m273523h(0.0f, 0.0f, i14, i15);
        }
        new C87150h(canvasBeginRecording, this.f360350d).m273621G0(this, c87148f);
        picture.endRecording();
        return picture;
    }

    /* renamed from: r */
    public Picture m273542r(C87148f c87148f) {
        p pVar;
        b bVar = (c87148f == null || !c87148f.m273521f()) ? this.f360347a.f360539p : c87148f.f360343d;
        if (c87148f != null && c87148f.m273522g()) {
            return m273541q((int) Math.ceil(c87148f.f360345f.m273553b()), (int) Math.ceil(c87148f.f360345f.m273554c()), c87148f);
        }
        f0 f0Var = this.f360347a;
        p pVar2 = f0Var.f360473s;
        if (pVar2 != null) {
            d1 d1Var = pVar2.f360522e;
            d1 d1Var2 = d1.percent;
            if (d1Var != d1Var2 && (pVar = f0Var.f360474t) != null && pVar.f360522e != d1Var2) {
                return m273541q((int) Math.ceil(pVar2.m273574c(this.f360350d)), (int) Math.ceil(this.f360347a.f360474t.m273574c(this.f360350d)), c87148f);
            }
        }
        if (pVar2 != null && bVar != null) {
            return m273541q((int) Math.ceil(pVar2.m273574c(this.f360350d)), (int) Math.ceil((bVar.f360361d * r1) / bVar.f360360c), c87148f);
        }
        p pVar3 = f0Var.f360474t;
        if (pVar3 == null || bVar == null) {
            return m273541q(512, 512, c87148f);
        }
        return m273541q((int) Math.ceil((bVar.f360360c * r1) / bVar.f360361d), (int) Math.ceil(pVar3.m273574c(this.f360350d)), c87148f);
    }

    /* renamed from: s */
    public n0 m273543s(String str) {
        if (str == null) {
            return null;
        }
        String strM273529c = m273529c(str);
        if (strM273529c.length() <= 1 || !strM273529c.startsWith("#")) {
            return null;
        }
        return m273535i(strM273529c.substring(1));
    }

    /* renamed from: t */
    public void m273544t(String str) {
        this.f360349c = str;
    }

    /* renamed from: u */
    public void m273545u(float f14) {
        f0 f0Var = this.f360347a;
        if (f0Var == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        f0Var.f360474t = new p(f14);
    }

    /* renamed from: v */
    public void m273546v(String str) throws SVGParseException {
        f0 f0Var = this.f360347a;
        if (f0Var == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        f0Var.f360474t = C87152j.m273736o0(str);
    }

    /* renamed from: w */
    public void m273547w(float f14, float f15, float f16, float f17) {
        f0 f0Var = this.f360347a;
        if (f0Var == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        f0Var.f360539p = new b(f14, f15, f16, f17);
    }

    /* renamed from: x */
    public void m273548x(float f14) {
        f0 f0Var = this.f360347a;
        if (f0Var == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        f0Var.f360473s = new p(f14);
    }

    /* renamed from: y */
    public void m273549y(String str) throws SVGParseException {
        f0 f0Var = this.f360347a;
        if (f0Var == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        f0Var.f360473s = C87152j.m273736o0(str);
    }

    /* renamed from: z */
    public void m273550z(f0 f0Var) {
        this.f360347a = f0Var;
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$p */
    public static class p implements Cloneable {

        /* renamed from: d */
        public float f360521d;

        /* renamed from: e */
        public d1 f360522e;

        public p(float f14, d1 d1Var) {
            this.f360521d = f14;
            this.f360522e = d1Var;
        }

        /* renamed from: a */
        public float m273573a() {
            return this.f360521d;
        }

        /* renamed from: c */
        public float m273574c(float f14) {
            int i14 = a.f360353a[this.f360522e.ordinal()];
            if (i14 == 1) {
                return this.f360521d;
            }
            switch (i14) {
                case 4:
                    return this.f360521d * f14;
                case 5:
                    return (this.f360521d * f14) / 2.54f;
                case 6:
                    return (this.f360521d * f14) / 25.4f;
                case 7:
                    return (this.f360521d * f14) / 72.0f;
                case 8:
                    return (this.f360521d * f14) / 6.0f;
                default:
                    return this.f360521d;
            }
        }

        /* renamed from: d */
        public float m273575d(C87150h c87150h) {
            float fSqrt;
            if (this.f360522e != d1.percent) {
                return m273577f(c87150h);
            }
            b bVarM273644S = c87150h.m273644S();
            if (bVarM273644S == null) {
                return this.f360521d;
            }
            float f14 = bVarM273644S.f360360c;
            if (f14 == bVarM273644S.f360361d) {
                fSqrt = this.f360521d * f14;
            } else {
                fSqrt = this.f360521d * ((float) (Math.sqrt((f14 * f14) + (r6 * r6)) / 1.414213562373095d));
            }
            return fSqrt / 100.0f;
        }

        /* renamed from: e */
        public float m273576e(C87150h c87150h, float f14) {
            return this.f360522e == d1.percent ? (this.f360521d * f14) / 100.0f : m273577f(c87150h);
        }

        /* renamed from: f */
        public float m273577f(C87150h c87150h) {
            switch (a.f360353a[this.f360522e.ordinal()]) {
                case 9:
                    b bVarM273644S = c87150h.m273644S();
                    if (bVarM273644S != null) {
                        break;
                    } else {
                        break;
                    }
            }
            return this.f360521d;
        }

        /* renamed from: g */
        public float m273578g(C87150h c87150h) {
            if (this.f360522e != d1.percent) {
                return m273577f(c87150h);
            }
            b bVarM273644S = c87150h.m273644S();
            return bVarM273644S == null ? this.f360521d : (this.f360521d * bVarM273644S.f360361d) / 100.0f;
        }

        /* renamed from: h */
        public boolean m273579h() {
            return this.f360521d < 0.0f;
        }

        /* renamed from: i */
        public boolean m273580i() {
            return this.f360521d == 0.0f;
        }

        public String toString() {
            return String.valueOf(this.f360521d) + this.f360522e;
        }

        public p(float f14) {
            this.f360521d = f14;
            this.f360522e = d1.px;
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$b */
    public static class b {

        /* renamed from: a */
        public float f360358a;

        /* renamed from: b */
        public float f360359b;

        /* renamed from: c */
        public float f360360c;

        /* renamed from: d */
        public float f360361d;

        public b(float f14, float f15, float f16, float f17) {
            this.f360358a = f14;
            this.f360359b = f15;
            this.f360360c = f16;
            this.f360361d = f17;
        }

        /* renamed from: a */
        public static b m273552a(float f14, float f15, float f16, float f17) {
            return new b(f14, f15, f16 - f14, f17 - f15);
        }

        /* renamed from: b */
        public float m273553b() {
            return this.f360358a + this.f360360c;
        }

        /* renamed from: c */
        public float m273554c() {
            return this.f360359b + this.f360361d;
        }

        /* renamed from: d */
        public RectF m273555d() {
            return new RectF(this.f360358a, this.f360359b, m273553b(), m273554c());
        }

        /* renamed from: e */
        public void m273556e(b bVar) {
            float f14 = bVar.f360358a;
            if (f14 < this.f360358a) {
                this.f360358a = f14;
            }
            float f15 = bVar.f360359b;
            if (f15 < this.f360359b) {
                this.f360359b = f15;
            }
            if (bVar.m273553b() > m273553b()) {
                this.f360360c = bVar.m273553b() - this.f360358a;
            }
            if (bVar.m273554c() > m273554c()) {
                this.f360361d = bVar.m273554c() - this.f360359b;
            }
        }

        public String toString() {
            return "[" + this.f360358a + " " + this.f360359b + " " + this.f360360c + " " + this.f360361d + "]";
        }

        public b(b bVar) {
            this.f360358a = bVar.f360358a;
            this.f360359b = bVar.f360359b;
            this.f360360c = bVar.f360360c;
            this.f360361d = bVar.f360361d;
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$c0 */
    public static class c0 extends l0 implements j0 {
        @Override // ze0.C87149g.j0
        /* renamed from: c */
        public List<n0> mo273557c() {
            return Collections.EMPTY_LIST;
        }

        @Override // ze0.C87149g.n0
        /* renamed from: n */
        public String mo273551n() {
            return "solidColor";
        }

        @Override // ze0.C87149g.j0
        /* renamed from: g */
        public void mo273558g(n0 n0Var) {
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: ze0.g$d0 */
    public static class d0 extends l0 implements j0 {

        /* renamed from: h */
        public Float f360377h;

        @Override // ze0.C87149g.j0
        /* renamed from: c */
        public List<n0> mo273557c() {
            return Collections.EMPTY_LIST;
        }

        @Override // ze0.C87149g.n0
        /* renamed from: n */
        public String mo273551n() {
            return "stop";
        }

        @Override // ze0.C87149g.j0
        /* renamed from: g */
        public void mo273558g(n0 n0Var) {
        }
    }
}
