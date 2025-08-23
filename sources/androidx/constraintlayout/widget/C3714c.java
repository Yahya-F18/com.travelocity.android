package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C3711R;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import com.appsflyer.attribution.RequestError;
import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.GuestsPickerUtils;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import com.expedia.cars.utils.TimeFormattersKt;
import com.expedia.p125lx.common.MapConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.FigureElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.android.gms.maps.model.PinConfig;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p561r2.C63575c;
import p762y2.C84668a;

/* compiled from: ConstraintSet.java */
/* renamed from: androidx.constraintlayout.widget.c */
/* loaded from: classes.dex */
public class C3714c {

    /* renamed from: h */
    public static final int[] f20819h = {0, 4, 8};

    /* renamed from: i */
    public static SparseIntArray f20820i = new SparseIntArray();

    /* renamed from: j */
    public static SparseIntArray f20821j = new SparseIntArray();

    /* renamed from: a */
    public boolean f20822a;

    /* renamed from: b */
    public String f20823b;

    /* renamed from: c */
    public String f20824c = "";

    /* renamed from: d */
    public int f20825d = 0;

    /* renamed from: e */
    public HashMap<String, C3712a> f20826e = new HashMap<>();

    /* renamed from: f */
    public boolean f20827f = true;

    /* renamed from: g */
    public HashMap<Integer, a> f20828g = new HashMap<>();

    /* compiled from: ConstraintSet.java */
    /* renamed from: androidx.constraintlayout.widget.c$a */
    public static class a {

        /* renamed from: a */
        public int f20829a;

        /* renamed from: b */
        public String f20830b;

        /* renamed from: c */
        public final d f20831c = new d();

        /* renamed from: d */
        public final c f20832d = new c();

        /* renamed from: e */
        public final b f20833e = new b();

        /* renamed from: f */
        public final e f20834f = new e();

        /* renamed from: g */
        public HashMap<String, C3712a> f20835g = new HashMap<>();

        /* renamed from: h */
        public C89241a f20836h;

        /* compiled from: ConstraintSet.java */
        /* renamed from: androidx.constraintlayout.widget.c$a$a, reason: collision with other inner class name */
        public static class C89241a {

            /* renamed from: a */
            public int[] f20837a = new int[10];

            /* renamed from: b */
            public int[] f20838b = new int[10];

            /* renamed from: c */
            public int f20839c = 0;

            /* renamed from: d */
            public int[] f20840d = new int[10];

            /* renamed from: e */
            public float[] f20841e = new float[10];

            /* renamed from: f */
            public int f20842f = 0;

            /* renamed from: g */
            public int[] f20843g = new int[5];

            /* renamed from: h */
            public String[] f20844h = new String[5];

            /* renamed from: i */
            public int f20845i = 0;

            /* renamed from: j */
            public int[] f20846j = new int[4];

            /* renamed from: k */
            public boolean[] f20847k = new boolean[4];

            /* renamed from: l */
            public int f20848l = 0;

            /* renamed from: a */
            public void m16112a(int i14, float f14) {
                int i15 = this.f20842f;
                int[] iArr = this.f20840d;
                if (i15 >= iArr.length) {
                    this.f20840d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.f20841e;
                    this.f20841e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.f20840d;
                int i16 = this.f20842f;
                iArr2[i16] = i14;
                float[] fArr2 = this.f20841e;
                this.f20842f = i16 + 1;
                fArr2[i16] = f14;
            }

            /* renamed from: b */
            public void m16113b(int i14, int i15) {
                int i16 = this.f20839c;
                int[] iArr = this.f20837a;
                if (i16 >= iArr.length) {
                    this.f20837a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.f20838b;
                    this.f20838b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.f20837a;
                int i17 = this.f20839c;
                iArr3[i17] = i14;
                int[] iArr4 = this.f20838b;
                this.f20839c = i17 + 1;
                iArr4[i17] = i15;
            }

            /* renamed from: c */
            public void m16114c(int i14, String str) {
                int i15 = this.f20845i;
                int[] iArr = this.f20843g;
                if (i15 >= iArr.length) {
                    this.f20843g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.f20844h;
                    this.f20844h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.f20843g;
                int i16 = this.f20845i;
                iArr2[i16] = i14;
                String[] strArr2 = this.f20844h;
                this.f20845i = i16 + 1;
                strArr2[i16] = str;
            }

            /* renamed from: d */
            public void m16115d(int i14, boolean z14) {
                int i15 = this.f20848l;
                int[] iArr = this.f20846j;
                if (i15 >= iArr.length) {
                    this.f20846j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.f20847k;
                    this.f20847k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.f20846j;
                int i16 = this.f20848l;
                iArr2[i16] = i14;
                boolean[] zArr2 = this.f20847k;
                this.f20848l = i16 + 1;
                zArr2[i16] = z14;
            }

            /* renamed from: e */
            public void m16116e(a aVar) {
                for (int i14 = 0; i14 < this.f20839c; i14++) {
                    C3714c.m16066J(aVar, this.f20837a[i14], this.f20838b[i14]);
                }
                for (int i15 = 0; i15 < this.f20842f; i15++) {
                    C3714c.m16065I(aVar, this.f20840d[i15], this.f20841e[i15]);
                }
                for (int i16 = 0; i16 < this.f20845i; i16++) {
                    C3714c.m16067K(aVar, this.f20843g[i16], this.f20844h[i16]);
                }
                for (int i17 = 0; i17 < this.f20848l; i17++) {
                    C3714c.m16068L(aVar, this.f20846j[i17], this.f20847k[i17]);
                }
            }
        }

        /* renamed from: d */
        public void m16106d(a aVar) {
            C89241a c89241a = this.f20836h;
            if (c89241a != null) {
                c89241a.m16116e(aVar);
            }
        }

        /* renamed from: e */
        public void m16107e(ConstraintLayout.C3708b c3708b) {
            b bVar = this.f20833e;
            c3708b.f20711e = bVar.f20894j;
            c3708b.f20713f = bVar.f20896k;
            c3708b.f20715g = bVar.f20898l;
            c3708b.f20717h = bVar.f20900m;
            c3708b.f20719i = bVar.f20902n;
            c3708b.f20721j = bVar.f20904o;
            c3708b.f20723k = bVar.f20906p;
            c3708b.f20725l = bVar.f20908q;
            c3708b.f20727m = bVar.f20910r;
            c3708b.f20729n = bVar.f20911s;
            c3708b.f20731o = bVar.f20912t;
            c3708b.f20739s = bVar.f20913u;
            c3708b.f20741t = bVar.f20914v;
            c3708b.f20743u = bVar.f20915w;
            c3708b.f20745v = bVar.f20916x;
            ((ViewGroup.MarginLayoutParams) c3708b).leftMargin = bVar.f20857H;
            ((ViewGroup.MarginLayoutParams) c3708b).rightMargin = bVar.f20858I;
            ((ViewGroup.MarginLayoutParams) c3708b).topMargin = bVar.f20859J;
            ((ViewGroup.MarginLayoutParams) c3708b).bottomMargin = bVar.f20860K;
            c3708b.f20677A = bVar.f20869T;
            c3708b.f20678B = bVar.f20868S;
            c3708b.f20749x = bVar.f20865P;
            c3708b.f20751z = bVar.f20867R;
            c3708b.f20683G = bVar.f20917y;
            c3708b.f20684H = bVar.f20918z;
            c3708b.f20733p = bVar.f20851B;
            c3708b.f20735q = bVar.f20852C;
            c3708b.f20737r = bVar.f20853D;
            c3708b.f20685I = bVar.f20850A;
            c3708b.f20700X = bVar.f20854E;
            c3708b.f20701Y = bVar.f20855F;
            c3708b.f20689M = bVar.f20871V;
            c3708b.f20688L = bVar.f20872W;
            c3708b.f20691O = bVar.f20874Y;
            c3708b.f20690N = bVar.f20873X;
            c3708b.f20704a0 = bVar.f20903n0;
            c3708b.f20706b0 = bVar.f20905o0;
            c3708b.f20692P = bVar.f20875Z;
            c3708b.f20693Q = bVar.f20877a0;
            c3708b.f20696T = bVar.f20879b0;
            c3708b.f20697U = bVar.f20881c0;
            c3708b.f20694R = bVar.f20883d0;
            c3708b.f20695S = bVar.f20885e0;
            c3708b.f20698V = bVar.f20887f0;
            c3708b.f20699W = bVar.f20889g0;
            c3708b.f20702Z = bVar.f20856G;
            c3708b.f20707c = bVar.f20890h;
            c3708b.f20703a = bVar.f20886f;
            c3708b.f20705b = bVar.f20888g;
            ((ViewGroup.MarginLayoutParams) c3708b).width = bVar.f20882d;
            ((ViewGroup.MarginLayoutParams) c3708b).height = bVar.f20884e;
            String str = bVar.f20901m0;
            if (str != null) {
                c3708b.f20708c0 = str;
            }
            c3708b.f20710d0 = bVar.f20909q0;
            c3708b.setMarginStart(bVar.f20862M);
            c3708b.setMarginEnd(this.f20833e.f20861L);
            c3708b.m16035b();
        }

        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = new a();
            aVar.f20833e.m16117a(this.f20833e);
            aVar.f20832d.m16119a(this.f20832d);
            aVar.f20831c.m16121a(this.f20831c);
            aVar.f20834f.m16123a(this.f20834f);
            aVar.f20829a = this.f20829a;
            aVar.f20836h = this.f20836h;
            return aVar;
        }

        /* renamed from: g */
        public final void m16109g(int i14, ConstraintLayout.C3708b c3708b) {
            this.f20829a = i14;
            b bVar = this.f20833e;
            bVar.f20894j = c3708b.f20711e;
            bVar.f20896k = c3708b.f20713f;
            bVar.f20898l = c3708b.f20715g;
            bVar.f20900m = c3708b.f20717h;
            bVar.f20902n = c3708b.f20719i;
            bVar.f20904o = c3708b.f20721j;
            bVar.f20906p = c3708b.f20723k;
            bVar.f20908q = c3708b.f20725l;
            bVar.f20910r = c3708b.f20727m;
            bVar.f20911s = c3708b.f20729n;
            bVar.f20912t = c3708b.f20731o;
            bVar.f20913u = c3708b.f20739s;
            bVar.f20914v = c3708b.f20741t;
            bVar.f20915w = c3708b.f20743u;
            bVar.f20916x = c3708b.f20745v;
            bVar.f20917y = c3708b.f20683G;
            bVar.f20918z = c3708b.f20684H;
            bVar.f20850A = c3708b.f20685I;
            bVar.f20851B = c3708b.f20733p;
            bVar.f20852C = c3708b.f20735q;
            bVar.f20853D = c3708b.f20737r;
            bVar.f20854E = c3708b.f20700X;
            bVar.f20855F = c3708b.f20701Y;
            bVar.f20856G = c3708b.f20702Z;
            bVar.f20890h = c3708b.f20707c;
            bVar.f20886f = c3708b.f20703a;
            bVar.f20888g = c3708b.f20705b;
            bVar.f20882d = ((ViewGroup.MarginLayoutParams) c3708b).width;
            bVar.f20884e = ((ViewGroup.MarginLayoutParams) c3708b).height;
            bVar.f20857H = ((ViewGroup.MarginLayoutParams) c3708b).leftMargin;
            bVar.f20858I = ((ViewGroup.MarginLayoutParams) c3708b).rightMargin;
            bVar.f20859J = ((ViewGroup.MarginLayoutParams) c3708b).topMargin;
            bVar.f20860K = ((ViewGroup.MarginLayoutParams) c3708b).bottomMargin;
            bVar.f20863N = c3708b.f20680D;
            bVar.f20871V = c3708b.f20689M;
            bVar.f20872W = c3708b.f20688L;
            bVar.f20874Y = c3708b.f20691O;
            bVar.f20873X = c3708b.f20690N;
            bVar.f20903n0 = c3708b.f20704a0;
            bVar.f20905o0 = c3708b.f20706b0;
            bVar.f20875Z = c3708b.f20692P;
            bVar.f20877a0 = c3708b.f20693Q;
            bVar.f20879b0 = c3708b.f20696T;
            bVar.f20881c0 = c3708b.f20697U;
            bVar.f20883d0 = c3708b.f20694R;
            bVar.f20885e0 = c3708b.f20695S;
            bVar.f20887f0 = c3708b.f20698V;
            bVar.f20889g0 = c3708b.f20699W;
            bVar.f20901m0 = c3708b.f20708c0;
            bVar.f20865P = c3708b.f20749x;
            bVar.f20867R = c3708b.f20751z;
            bVar.f20864O = c3708b.f20747w;
            bVar.f20866Q = c3708b.f20750y;
            bVar.f20869T = c3708b.f20677A;
            bVar.f20868S = c3708b.f20678B;
            bVar.f20870U = c3708b.f20679C;
            bVar.f20909q0 = c3708b.f20710d0;
            bVar.f20861L = c3708b.getMarginEnd();
            this.f20833e.f20862M = c3708b.getMarginStart();
        }

        /* renamed from: h */
        public final void m16110h(int i14, Constraints.C3710a c3710a) {
            m16109g(i14, c3710a);
            this.f20831c.f20937d = c3710a.f20772x0;
            e eVar = this.f20834f;
            eVar.f20941b = c3710a.f20762A0;
            eVar.f20942c = c3710a.f20763B0;
            eVar.f20943d = c3710a.f20764C0;
            eVar.f20944e = c3710a.f20765D0;
            eVar.f20945f = c3710a.f20766E0;
            eVar.f20946g = c3710a.f20767F0;
            eVar.f20947h = c3710a.f20768G0;
            eVar.f20949j = c3710a.f20769H0;
            eVar.f20950k = c3710a.f20770I0;
            eVar.f20951l = c3710a.f20771J0;
            eVar.f20953n = c3710a.f20774z0;
            eVar.f20952m = c3710a.f20773y0;
        }

        /* renamed from: i */
        public final void m16111i(ConstraintHelper constraintHelper, int i14, Constraints.C3710a c3710a) {
            m16110h(i14, c3710a);
            if (constraintHelper instanceof Barrier) {
                b bVar = this.f20833e;
                bVar.f20895j0 = 1;
                Barrier barrier = (Barrier) constraintHelper;
                bVar.f20891h0 = barrier.getType();
                this.f20833e.f20897k0 = barrier.getReferencedIds();
                this.f20833e.f20893i0 = barrier.getMargin();
            }
        }
    }

    /* compiled from: ConstraintSet.java */
    /* renamed from: androidx.constraintlayout.widget.c$b */
    public static class b {

        /* renamed from: r0 */
        public static SparseIntArray f20849r0;

        /* renamed from: d */
        public int f20882d;

        /* renamed from: e */
        public int f20884e;

        /* renamed from: k0 */
        public int[] f20897k0;

        /* renamed from: l0 */
        public String f20899l0;

        /* renamed from: m0 */
        public String f20901m0;

        /* renamed from: a */
        public boolean f20876a = false;

        /* renamed from: b */
        public boolean f20878b = false;

        /* renamed from: c */
        public boolean f20880c = false;

        /* renamed from: f */
        public int f20886f = -1;

        /* renamed from: g */
        public int f20888g = -1;

        /* renamed from: h */
        public float f20890h = -1.0f;

        /* renamed from: i */
        public boolean f20892i = true;

        /* renamed from: j */
        public int f20894j = -1;

        /* renamed from: k */
        public int f20896k = -1;

        /* renamed from: l */
        public int f20898l = -1;

        /* renamed from: m */
        public int f20900m = -1;

        /* renamed from: n */
        public int f20902n = -1;

        /* renamed from: o */
        public int f20904o = -1;

        /* renamed from: p */
        public int f20906p = -1;

        /* renamed from: q */
        public int f20908q = -1;

        /* renamed from: r */
        public int f20910r = -1;

        /* renamed from: s */
        public int f20911s = -1;

        /* renamed from: t */
        public int f20912t = -1;

        /* renamed from: u */
        public int f20913u = -1;

        /* renamed from: v */
        public int f20914v = -1;

        /* renamed from: w */
        public int f20915w = -1;

        /* renamed from: x */
        public int f20916x = -1;

        /* renamed from: y */
        public float f20917y = 0.5f;

        /* renamed from: z */
        public float f20918z = 0.5f;

        /* renamed from: A */
        public String f20850A = null;

        /* renamed from: B */
        public int f20851B = -1;

        /* renamed from: C */
        public int f20852C = 0;

        /* renamed from: D */
        public float f20853D = 0.0f;

        /* renamed from: E */
        public int f20854E = -1;

        /* renamed from: F */
        public int f20855F = -1;

        /* renamed from: G */
        public int f20856G = -1;

        /* renamed from: H */
        public int f20857H = 0;

        /* renamed from: I */
        public int f20858I = 0;

        /* renamed from: J */
        public int f20859J = 0;

        /* renamed from: K */
        public int f20860K = 0;

        /* renamed from: L */
        public int f20861L = 0;

        /* renamed from: M */
        public int f20862M = 0;

        /* renamed from: N */
        public int f20863N = 0;

        /* renamed from: O */
        public int f20864O = Integer.MIN_VALUE;

        /* renamed from: P */
        public int f20865P = Integer.MIN_VALUE;

        /* renamed from: Q */
        public int f20866Q = Integer.MIN_VALUE;

        /* renamed from: R */
        public int f20867R = Integer.MIN_VALUE;

        /* renamed from: S */
        public int f20868S = Integer.MIN_VALUE;

        /* renamed from: T */
        public int f20869T = Integer.MIN_VALUE;

        /* renamed from: U */
        public int f20870U = Integer.MIN_VALUE;

        /* renamed from: V */
        public float f20871V = -1.0f;

        /* renamed from: W */
        public float f20872W = -1.0f;

        /* renamed from: X */
        public int f20873X = 0;

        /* renamed from: Y */
        public int f20874Y = 0;

        /* renamed from: Z */
        public int f20875Z = 0;

        /* renamed from: a0 */
        public int f20877a0 = 0;

        /* renamed from: b0 */
        public int f20879b0 = 0;

        /* renamed from: c0 */
        public int f20881c0 = 0;

        /* renamed from: d0 */
        public int f20883d0 = 0;

        /* renamed from: e0 */
        public int f20885e0 = 0;

        /* renamed from: f0 */
        public float f20887f0 = 1.0f;

        /* renamed from: g0 */
        public float f20889g0 = 1.0f;

        /* renamed from: h0 */
        public int f20891h0 = -1;

        /* renamed from: i0 */
        public int f20893i0 = 0;

        /* renamed from: j0 */
        public int f20895j0 = -1;

        /* renamed from: n0 */
        public boolean f20903n0 = false;

        /* renamed from: o0 */
        public boolean f20905o0 = false;

        /* renamed from: p0 */
        public boolean f20907p0 = true;

        /* renamed from: q0 */
        public int f20909q0 = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f20849r0 = sparseIntArray;
            sparseIntArray.append(C3711R.styleable.Layout_layout_constraintLeft_toLeftOf, 24);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintLeft_toRightOf, 25);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintRight_toLeftOf, 28);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintRight_toRightOf, 29);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintTop_toTopOf, 35);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintTop_toBottomOf, 34);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintBottom_toTopOf, 4);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintBottom_toBottomOf, 3);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintBaseline_toBaselineOf, 1);
            f20849r0.append(C3711R.styleable.Layout_layout_editor_absoluteX, 6);
            f20849r0.append(C3711R.styleable.Layout_layout_editor_absoluteY, 7);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintGuide_begin, 17);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintGuide_end, 18);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintGuide_percent, 19);
            f20849r0.append(C3711R.styleable.Layout_guidelineUseRtl, 90);
            f20849r0.append(C3711R.styleable.Layout_android_orientation, 26);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintStart_toEndOf, 31);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintStart_toStartOf, 32);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintEnd_toStartOf, 10);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintEnd_toEndOf, 9);
            f20849r0.append(C3711R.styleable.Layout_layout_goneMarginLeft, 13);
            f20849r0.append(C3711R.styleable.Layout_layout_goneMarginTop, 16);
            f20849r0.append(C3711R.styleable.Layout_layout_goneMarginRight, 14);
            f20849r0.append(C3711R.styleable.Layout_layout_goneMarginBottom, 11);
            f20849r0.append(C3711R.styleable.Layout_layout_goneMarginStart, 15);
            f20849r0.append(C3711R.styleable.Layout_layout_goneMarginEnd, 12);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintVertical_weight, 38);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintHorizontal_weight, 37);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintHorizontal_chainStyle, 39);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintVertical_chainStyle, 40);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintHorizontal_bias, 20);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintVertical_bias, 36);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintDimensionRatio, 5);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintLeft_creator, 91);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintTop_creator, 91);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintRight_creator, 91);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintBottom_creator, 91);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintBaseline_creator, 91);
            f20849r0.append(C3711R.styleable.Layout_android_layout_marginLeft, 23);
            f20849r0.append(C3711R.styleable.Layout_android_layout_marginRight, 27);
            f20849r0.append(C3711R.styleable.Layout_android_layout_marginStart, 30);
            f20849r0.append(C3711R.styleable.Layout_android_layout_marginEnd, 8);
            f20849r0.append(C3711R.styleable.Layout_android_layout_marginTop, 33);
            f20849r0.append(C3711R.styleable.Layout_android_layout_marginBottom, 2);
            f20849r0.append(C3711R.styleable.Layout_android_layout_width, 22);
            f20849r0.append(C3711R.styleable.Layout_android_layout_height, 21);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintWidth, 41);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintHeight, 42);
            f20849r0.append(C3711R.styleable.Layout_layout_constrainedWidth, 41);
            f20849r0.append(C3711R.styleable.Layout_layout_constrainedHeight, 42);
            f20849r0.append(C3711R.styleable.Layout_layout_wrapBehaviorInParent, 76);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintCircle, 61);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintCircleRadius, 62);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintCircleAngle, 63);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintWidth_percent, 69);
            f20849r0.append(C3711R.styleable.Layout_layout_constraintHeight_percent, 70);
            f20849r0.append(C3711R.styleable.Layout_chainUseRtl, 71);
            f20849r0.append(C3711R.styleable.Layout_barrierDirection, 72);
            f20849r0.append(C3711R.styleable.Layout_barrierMargin, 73);
            f20849r0.append(C3711R.styleable.Layout_constraint_referenced_ids, 74);
            f20849r0.append(C3711R.styleable.Layout_barrierAllowsGoneWidgets, 75);
        }

        /* renamed from: a */
        public void m16117a(b bVar) {
            this.f20876a = bVar.f20876a;
            this.f20882d = bVar.f20882d;
            this.f20878b = bVar.f20878b;
            this.f20884e = bVar.f20884e;
            this.f20886f = bVar.f20886f;
            this.f20888g = bVar.f20888g;
            this.f20890h = bVar.f20890h;
            this.f20892i = bVar.f20892i;
            this.f20894j = bVar.f20894j;
            this.f20896k = bVar.f20896k;
            this.f20898l = bVar.f20898l;
            this.f20900m = bVar.f20900m;
            this.f20902n = bVar.f20902n;
            this.f20904o = bVar.f20904o;
            this.f20906p = bVar.f20906p;
            this.f20908q = bVar.f20908q;
            this.f20910r = bVar.f20910r;
            this.f20911s = bVar.f20911s;
            this.f20912t = bVar.f20912t;
            this.f20913u = bVar.f20913u;
            this.f20914v = bVar.f20914v;
            this.f20915w = bVar.f20915w;
            this.f20916x = bVar.f20916x;
            this.f20917y = bVar.f20917y;
            this.f20918z = bVar.f20918z;
            this.f20850A = bVar.f20850A;
            this.f20851B = bVar.f20851B;
            this.f20852C = bVar.f20852C;
            this.f20853D = bVar.f20853D;
            this.f20854E = bVar.f20854E;
            this.f20855F = bVar.f20855F;
            this.f20856G = bVar.f20856G;
            this.f20857H = bVar.f20857H;
            this.f20858I = bVar.f20858I;
            this.f20859J = bVar.f20859J;
            this.f20860K = bVar.f20860K;
            this.f20861L = bVar.f20861L;
            this.f20862M = bVar.f20862M;
            this.f20863N = bVar.f20863N;
            this.f20864O = bVar.f20864O;
            this.f20865P = bVar.f20865P;
            this.f20866Q = bVar.f20866Q;
            this.f20867R = bVar.f20867R;
            this.f20868S = bVar.f20868S;
            this.f20869T = bVar.f20869T;
            this.f20870U = bVar.f20870U;
            this.f20871V = bVar.f20871V;
            this.f20872W = bVar.f20872W;
            this.f20873X = bVar.f20873X;
            this.f20874Y = bVar.f20874Y;
            this.f20875Z = bVar.f20875Z;
            this.f20877a0 = bVar.f20877a0;
            this.f20879b0 = bVar.f20879b0;
            this.f20881c0 = bVar.f20881c0;
            this.f20883d0 = bVar.f20883d0;
            this.f20885e0 = bVar.f20885e0;
            this.f20887f0 = bVar.f20887f0;
            this.f20889g0 = bVar.f20889g0;
            this.f20891h0 = bVar.f20891h0;
            this.f20893i0 = bVar.f20893i0;
            this.f20895j0 = bVar.f20895j0;
            this.f20901m0 = bVar.f20901m0;
            int[] iArr = bVar.f20897k0;
            if (iArr == null || bVar.f20899l0 != null) {
                this.f20897k0 = null;
            } else {
                this.f20897k0 = Arrays.copyOf(iArr, iArr.length);
            }
            this.f20899l0 = bVar.f20899l0;
            this.f20903n0 = bVar.f20903n0;
            this.f20905o0 = bVar.f20905o0;
            this.f20907p0 = bVar.f20907p0;
            this.f20909q0 = bVar.f20909q0;
        }

        /* renamed from: b */
        public void m16118b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3711R.styleable.Layout);
            this.f20878b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i14 = 0; i14 < indexCount; i14++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i14);
                int i15 = f20849r0.get(index);
                switch (i15) {
                    case 1:
                        this.f20910r = C3714c.m16060A(typedArrayObtainStyledAttributes, index, this.f20910r);
                        break;
                    case 2:
                        this.f20860K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20860K);
                        break;
                    case 3:
                        this.f20908q = C3714c.m16060A(typedArrayObtainStyledAttributes, index, this.f20908q);
                        break;
                    case 4:
                        this.f20906p = C3714c.m16060A(typedArrayObtainStyledAttributes, index, this.f20906p);
                        break;
                    case 5:
                        this.f20850A = typedArrayObtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.f20854E = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f20854E);
                        break;
                    case 7:
                        this.f20855F = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f20855F);
                        break;
                    case 8:
                        this.f20861L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20861L);
                        break;
                    case 9:
                        this.f20916x = C3714c.m16060A(typedArrayObtainStyledAttributes, index, this.f20916x);
                        break;
                    case 10:
                        this.f20915w = C3714c.m16060A(typedArrayObtainStyledAttributes, index, this.f20915w);
                        break;
                    case 11:
                        this.f20867R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20867R);
                        break;
                    case 12:
                        this.f20868S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20868S);
                        break;
                    case 13:
                        this.f20864O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20864O);
                        break;
                    case 14:
                        this.f20866Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20866Q);
                        break;
                    case 15:
                        this.f20869T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20869T);
                        break;
                    case 16:
                        this.f20865P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20865P);
                        break;
                    case 17:
                        this.f20886f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f20886f);
                        break;
                    case 18:
                        this.f20888g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f20888g);
                        break;
                    case 19:
                        this.f20890h = typedArrayObtainStyledAttributes.getFloat(index, this.f20890h);
                        break;
                    case 20:
                        this.f20917y = typedArrayObtainStyledAttributes.getFloat(index, this.f20917y);
                        break;
                    case 21:
                        this.f20884e = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f20884e);
                        break;
                    case 22:
                        this.f20882d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f20882d);
                        break;
                    case ConnectionResult.API_DISABLED /* 23 */:
                        this.f20857H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20857H);
                        break;
                    case 24:
                        this.f20894j = C3714c.m16060A(typedArrayObtainStyledAttributes, index, this.f20894j);
                        break;
                    case 25:
                        this.f20896k = C3714c.m16060A(typedArrayObtainStyledAttributes, index, this.f20896k);
                        break;
                    case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                        this.f20856G = typedArrayObtainStyledAttributes.getInt(index, this.f20856G);
                        break;
                    case 27:
                        this.f20858I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20858I);
                        break;
                    case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                        this.f20898l = C3714c.m16060A(typedArrayObtainStyledAttributes, index, this.f20898l);
                        break;
                    case 29:
                        this.f20900m = C3714c.m16060A(typedArrayObtainStyledAttributes, index, this.f20900m);
                        break;
                    case 30:
                        this.f20862M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20862M);
                        break;
                    case 31:
                        this.f20913u = C3714c.m16060A(typedArrayObtainStyledAttributes, index, this.f20913u);
                        break;
                    case 32:
                        this.f20914v = C3714c.m16060A(typedArrayObtainStyledAttributes, index, this.f20914v);
                        break;
                    case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                        this.f20859J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20859J);
                        break;
                    case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                        this.f20904o = C3714c.m16060A(typedArrayObtainStyledAttributes, index, this.f20904o);
                        break;
                    case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                        this.f20902n = C3714c.m16060A(typedArrayObtainStyledAttributes, index, this.f20902n);
                        break;
                    case 36:
                        this.f20918z = typedArrayObtainStyledAttributes.getFloat(index, this.f20918z);
                        break;
                    case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                        this.f20872W = typedArrayObtainStyledAttributes.getFloat(index, this.f20872W);
                        break;
                    case 38:
                        this.f20871V = typedArrayObtainStyledAttributes.getFloat(index, this.f20871V);
                        break;
                    case 39:
                        this.f20873X = typedArrayObtainStyledAttributes.getInt(index, this.f20873X);
                        break;
                    case 40:
                        this.f20874Y = typedArrayObtainStyledAttributes.getInt(index, this.f20874Y);
                        break;
                    case RequestError.NO_DEV_KEY /* 41 */:
                        C3714c.m16061B(this, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case 42:
                        C3714c.m16061B(this, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    default:
                        switch (i15) {
                            case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
                                this.f20851B = C3714c.m16060A(typedArrayObtainStyledAttributes, index, this.f20851B);
                                break;
                            case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
                                this.f20852C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20852C);
                                break;
                            case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
                                this.f20853D = typedArrayObtainStyledAttributes.getFloat(index, this.f20853D);
                                break;
                            default:
                                switch (i15) {
                                    case 69:
                                        this.f20887f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT /* 70 */:
                                        this.f20889g0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 71:
                                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                        break;
                                    case 72:
                                        this.f20891h0 = typedArrayObtainStyledAttributes.getInt(index, this.f20891h0);
                                        break;
                                    case 73:
                                        this.f20893i0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20893i0);
                                        break;
                                    case 74:
                                        this.f20899l0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 75:
                                        this.f20907p0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f20907p0);
                                        break;
                                    case 76:
                                        this.f20909q0 = typedArrayObtainStyledAttributes.getInt(index, this.f20909q0);
                                        break;
                                    case 77:
                                        this.f20911s = C3714c.m16060A(typedArrayObtainStyledAttributes, index, this.f20911s);
                                        break;
                                    case 78:
                                        this.f20912t = C3714c.m16060A(typedArrayObtainStyledAttributes, index, this.f20912t);
                                        break;
                                    case 79:
                                        this.f20870U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20870U);
                                        break;
                                    case 80:
                                        this.f20863N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20863N);
                                        break;
                                    case 81:
                                        this.f20875Z = typedArrayObtainStyledAttributes.getInt(index, this.f20875Z);
                                        break;
                                    case 82:
                                        this.f20877a0 = typedArrayObtainStyledAttributes.getInt(index, this.f20877a0);
                                        break;
                                    case 83:
                                        this.f20881c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20881c0);
                                        break;
                                    case 84:
                                        this.f20879b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20879b0);
                                        break;
                                    case 85:
                                        this.f20885e0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20885e0);
                                        break;
                                    case 86:
                                        this.f20883d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20883d0);
                                        break;
                                    case 87:
                                        this.f20903n0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f20903n0);
                                        break;
                                    case 88:
                                        this.f20905o0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f20905o0);
                                        break;
                                    case 89:
                                        this.f20901m0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 90:
                                        this.f20892i = typedArrayObtainStyledAttributes.getBoolean(index, this.f20892i);
                                        break;
                                    case 91:
                                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f20849r0.get(index));
                                        break;
                                    default:
                                        Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f20849r0.get(index));
                                        break;
                                }
                        }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* compiled from: ConstraintSet.java */
    /* renamed from: androidx.constraintlayout.widget.c$c */
    public static class c {

        /* renamed from: o */
        public static SparseIntArray f20919o;

        /* renamed from: a */
        public boolean f20920a = false;

        /* renamed from: b */
        public int f20921b = -1;

        /* renamed from: c */
        public int f20922c = 0;

        /* renamed from: d */
        public String f20923d = null;

        /* renamed from: e */
        public int f20924e = -1;

        /* renamed from: f */
        public int f20925f = 0;

        /* renamed from: g */
        public float f20926g = Float.NaN;

        /* renamed from: h */
        public int f20927h = -1;

        /* renamed from: i */
        public float f20928i = Float.NaN;

        /* renamed from: j */
        public float f20929j = Float.NaN;

        /* renamed from: k */
        public int f20930k = -1;

        /* renamed from: l */
        public String f20931l = null;

        /* renamed from: m */
        public int f20932m = -3;

        /* renamed from: n */
        public int f20933n = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f20919o = sparseIntArray;
            sparseIntArray.append(C3711R.styleable.Motion_motionPathRotate, 1);
            f20919o.append(C3711R.styleable.Motion_pathMotionArc, 2);
            f20919o.append(C3711R.styleable.Motion_transitionEasing, 3);
            f20919o.append(C3711R.styleable.Motion_drawPath, 4);
            f20919o.append(C3711R.styleable.Motion_animateRelativeTo, 5);
            f20919o.append(C3711R.styleable.Motion_animateCircleAngleTo, 6);
            f20919o.append(C3711R.styleable.Motion_motionStagger, 7);
            f20919o.append(C3711R.styleable.Motion_quantizeMotionSteps, 8);
            f20919o.append(C3711R.styleable.Motion_quantizeMotionPhase, 9);
            f20919o.append(C3711R.styleable.Motion_quantizeMotionInterpolator, 10);
        }

        /* renamed from: a */
        public void m16119a(c cVar) {
            this.f20920a = cVar.f20920a;
            this.f20921b = cVar.f20921b;
            this.f20923d = cVar.f20923d;
            this.f20924e = cVar.f20924e;
            this.f20925f = cVar.f20925f;
            this.f20928i = cVar.f20928i;
            this.f20926g = cVar.f20926g;
            this.f20927h = cVar.f20927h;
        }

        /* renamed from: b */
        public void m16120b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3711R.styleable.Motion);
            this.f20920a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i14 = 0; i14 < indexCount; i14++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i14);
                switch (f20919o.get(index)) {
                    case 1:
                        this.f20928i = typedArrayObtainStyledAttributes.getFloat(index, this.f20928i);
                        break;
                    case 2:
                        this.f20924e = typedArrayObtainStyledAttributes.getInt(index, this.f20924e);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.f20923d = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        } else {
                            this.f20923d = C63575c.f253625c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                            break;
                        }
                    case 4:
                        this.f20925f = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f20921b = C3714c.m16060A(typedArrayObtainStyledAttributes, index, this.f20921b);
                        break;
                    case 6:
                        this.f20922c = typedArrayObtainStyledAttributes.getInteger(index, this.f20922c);
                        break;
                    case 7:
                        this.f20926g = typedArrayObtainStyledAttributes.getFloat(index, this.f20926g);
                        break;
                    case 8:
                        this.f20930k = typedArrayObtainStyledAttributes.getInteger(index, this.f20930k);
                        break;
                    case 9:
                        this.f20929j = typedArrayObtainStyledAttributes.getFloat(index, this.f20929j);
                        break;
                    case 10:
                        int i15 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i15 == 1) {
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.f20933n = resourceId;
                            if (resourceId != -1) {
                                this.f20932m = -2;
                                break;
                            } else {
                                break;
                            }
                        } else if (i15 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            this.f20931l = string;
                            if (string.indexOf(AgentHeaderCreator.AGENT_DIVIDER) > 0) {
                                this.f20933n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                this.f20932m = -2;
                                break;
                            } else {
                                this.f20932m = -1;
                                break;
                            }
                        } else {
                            this.f20932m = typedArrayObtainStyledAttributes.getInteger(index, this.f20933n);
                            break;
                        }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* compiled from: ConstraintSet.java */
    /* renamed from: androidx.constraintlayout.widget.c$d */
    public static class d {

        /* renamed from: a */
        public boolean f20934a = false;

        /* renamed from: b */
        public int f20935b = 0;

        /* renamed from: c */
        public int f20936c = 0;

        /* renamed from: d */
        public float f20937d = 1.0f;

        /* renamed from: e */
        public float f20938e = Float.NaN;

        /* renamed from: a */
        public void m16121a(d dVar) {
            this.f20934a = dVar.f20934a;
            this.f20935b = dVar.f20935b;
            this.f20937d = dVar.f20937d;
            this.f20938e = dVar.f20938e;
            this.f20936c = dVar.f20936c;
        }

        /* renamed from: b */
        public void m16122b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3711R.styleable.PropertySet);
            this.f20934a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i14 = 0; i14 < indexCount; i14++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i14);
                if (index == C3711R.styleable.PropertySet_android_alpha) {
                    this.f20937d = typedArrayObtainStyledAttributes.getFloat(index, this.f20937d);
                } else if (index == C3711R.styleable.PropertySet_android_visibility) {
                    this.f20935b = typedArrayObtainStyledAttributes.getInt(index, this.f20935b);
                    this.f20935b = C3714c.f20819h[this.f20935b];
                } else if (index == C3711R.styleable.PropertySet_visibilityMode) {
                    this.f20936c = typedArrayObtainStyledAttributes.getInt(index, this.f20936c);
                } else if (index == C3711R.styleable.PropertySet_motionProgress) {
                    this.f20938e = typedArrayObtainStyledAttributes.getFloat(index, this.f20938e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* compiled from: ConstraintSet.java */
    /* renamed from: androidx.constraintlayout.widget.c$e */
    public static class e {

        /* renamed from: o */
        public static SparseIntArray f20939o;

        /* renamed from: a */
        public boolean f20940a = false;

        /* renamed from: b */
        public float f20941b = 0.0f;

        /* renamed from: c */
        public float f20942c = 0.0f;

        /* renamed from: d */
        public float f20943d = 0.0f;

        /* renamed from: e */
        public float f20944e = 1.0f;

        /* renamed from: f */
        public float f20945f = 1.0f;

        /* renamed from: g */
        public float f20946g = Float.NaN;

        /* renamed from: h */
        public float f20947h = Float.NaN;

        /* renamed from: i */
        public int f20948i = -1;

        /* renamed from: j */
        public float f20949j = 0.0f;

        /* renamed from: k */
        public float f20950k = 0.0f;

        /* renamed from: l */
        public float f20951l = 0.0f;

        /* renamed from: m */
        public boolean f20952m = false;

        /* renamed from: n */
        public float f20953n = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f20939o = sparseIntArray;
            sparseIntArray.append(C3711R.styleable.Transform_android_rotation, 1);
            f20939o.append(C3711R.styleable.Transform_android_rotationX, 2);
            f20939o.append(C3711R.styleable.Transform_android_rotationY, 3);
            f20939o.append(C3711R.styleable.Transform_android_scaleX, 4);
            f20939o.append(C3711R.styleable.Transform_android_scaleY, 5);
            f20939o.append(C3711R.styleable.Transform_android_transformPivotX, 6);
            f20939o.append(C3711R.styleable.Transform_android_transformPivotY, 7);
            f20939o.append(C3711R.styleable.Transform_android_translationX, 8);
            f20939o.append(C3711R.styleable.Transform_android_translationY, 9);
            f20939o.append(C3711R.styleable.Transform_android_translationZ, 10);
            f20939o.append(C3711R.styleable.Transform_android_elevation, 11);
            f20939o.append(C3711R.styleable.Transform_transformPivotTarget, 12);
        }

        /* renamed from: a */
        public void m16123a(e eVar) {
            this.f20940a = eVar.f20940a;
            this.f20941b = eVar.f20941b;
            this.f20942c = eVar.f20942c;
            this.f20943d = eVar.f20943d;
            this.f20944e = eVar.f20944e;
            this.f20945f = eVar.f20945f;
            this.f20946g = eVar.f20946g;
            this.f20947h = eVar.f20947h;
            this.f20948i = eVar.f20948i;
            this.f20949j = eVar.f20949j;
            this.f20950k = eVar.f20950k;
            this.f20951l = eVar.f20951l;
            this.f20952m = eVar.f20952m;
            this.f20953n = eVar.f20953n;
        }

        /* renamed from: b */
        public void m16124b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3711R.styleable.Transform);
            this.f20940a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i14 = 0; i14 < indexCount; i14++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i14);
                switch (f20939o.get(index)) {
                    case 1:
                        this.f20941b = typedArrayObtainStyledAttributes.getFloat(index, this.f20941b);
                        break;
                    case 2:
                        this.f20942c = typedArrayObtainStyledAttributes.getFloat(index, this.f20942c);
                        break;
                    case 3:
                        this.f20943d = typedArrayObtainStyledAttributes.getFloat(index, this.f20943d);
                        break;
                    case 4:
                        this.f20944e = typedArrayObtainStyledAttributes.getFloat(index, this.f20944e);
                        break;
                    case 5:
                        this.f20945f = typedArrayObtainStyledAttributes.getFloat(index, this.f20945f);
                        break;
                    case 6:
                        this.f20946g = typedArrayObtainStyledAttributes.getDimension(index, this.f20946g);
                        break;
                    case 7:
                        this.f20947h = typedArrayObtainStyledAttributes.getDimension(index, this.f20947h);
                        break;
                    case 8:
                        this.f20949j = typedArrayObtainStyledAttributes.getDimension(index, this.f20949j);
                        break;
                    case 9:
                        this.f20950k = typedArrayObtainStyledAttributes.getDimension(index, this.f20950k);
                        break;
                    case 10:
                        this.f20951l = typedArrayObtainStyledAttributes.getDimension(index, this.f20951l);
                        break;
                    case 11:
                        this.f20952m = true;
                        this.f20953n = typedArrayObtainStyledAttributes.getDimension(index, this.f20953n);
                        break;
                    case 12:
                        this.f20948i = C3714c.m16060A(typedArrayObtainStyledAttributes, index, this.f20948i);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        f20820i.append(C3711R.styleable.Constraint_layout_constraintLeft_toLeftOf, 25);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintLeft_toRightOf, 26);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintRight_toLeftOf, 29);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintRight_toRightOf, 30);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintTop_toTopOf, 36);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintTop_toBottomOf, 35);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintBottom_toTopOf, 4);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintBottom_toBottomOf, 3);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintBaseline_toBaselineOf, 1);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintBaseline_toTopOf, 91);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintBaseline_toBottomOf, 92);
        f20820i.append(C3711R.styleable.Constraint_layout_editor_absoluteX, 6);
        f20820i.append(C3711R.styleable.Constraint_layout_editor_absoluteY, 7);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintGuide_begin, 17);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintGuide_end, 18);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintGuide_percent, 19);
        f20820i.append(C3711R.styleable.Constraint_guidelineUseRtl, 99);
        f20820i.append(C3711R.styleable.Constraint_android_orientation, 27);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintStart_toEndOf, 32);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintStart_toStartOf, 33);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintEnd_toStartOf, 10);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintEnd_toEndOf, 9);
        f20820i.append(C3711R.styleable.Constraint_layout_goneMarginLeft, 13);
        f20820i.append(C3711R.styleable.Constraint_layout_goneMarginTop, 16);
        f20820i.append(C3711R.styleable.Constraint_layout_goneMarginRight, 14);
        f20820i.append(C3711R.styleable.Constraint_layout_goneMarginBottom, 11);
        f20820i.append(C3711R.styleable.Constraint_layout_goneMarginStart, 15);
        f20820i.append(C3711R.styleable.Constraint_layout_goneMarginEnd, 12);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintVertical_weight, 40);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintHorizontal_weight, 39);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintHorizontal_chainStyle, 41);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintVertical_chainStyle, 42);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintHorizontal_bias, 20);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintVertical_bias, 37);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintDimensionRatio, 5);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintLeft_creator, 87);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintTop_creator, 87);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintRight_creator, 87);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintBottom_creator, 87);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintBaseline_creator, 87);
        f20820i.append(C3711R.styleable.Constraint_android_layout_marginLeft, 24);
        f20820i.append(C3711R.styleable.Constraint_android_layout_marginRight, 28);
        f20820i.append(C3711R.styleable.Constraint_android_layout_marginStart, 31);
        f20820i.append(C3711R.styleable.Constraint_android_layout_marginEnd, 8);
        f20820i.append(C3711R.styleable.Constraint_android_layout_marginTop, 34);
        f20820i.append(C3711R.styleable.Constraint_android_layout_marginBottom, 2);
        f20820i.append(C3711R.styleable.Constraint_android_layout_width, 23);
        f20820i.append(C3711R.styleable.Constraint_android_layout_height, 21);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintWidth, 95);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintHeight, 96);
        f20820i.append(C3711R.styleable.Constraint_android_visibility, 22);
        f20820i.append(C3711R.styleable.Constraint_android_alpha, 43);
        f20820i.append(C3711R.styleable.Constraint_android_elevation, 44);
        f20820i.append(C3711R.styleable.Constraint_android_rotationX, 45);
        f20820i.append(C3711R.styleable.Constraint_android_rotationY, 46);
        f20820i.append(C3711R.styleable.Constraint_android_rotation, 60);
        f20820i.append(C3711R.styleable.Constraint_android_scaleX, 47);
        f20820i.append(C3711R.styleable.Constraint_android_scaleY, 48);
        f20820i.append(C3711R.styleable.Constraint_android_transformPivotX, 49);
        f20820i.append(C3711R.styleable.Constraint_android_transformPivotY, 50);
        f20820i.append(C3711R.styleable.Constraint_android_translationX, 51);
        f20820i.append(C3711R.styleable.Constraint_android_translationY, 52);
        f20820i.append(C3711R.styleable.Constraint_android_translationZ, 53);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintWidth_default, 54);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintHeight_default, 55);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintWidth_max, 56);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintHeight_max, 57);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintWidth_min, 58);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintHeight_min, 59);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintCircle, 61);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintCircleRadius, 62);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintCircleAngle, 63);
        f20820i.append(C3711R.styleable.Constraint_animateRelativeTo, 64);
        f20820i.append(C3711R.styleable.Constraint_transitionEasing, 65);
        f20820i.append(C3711R.styleable.Constraint_drawPath, 66);
        f20820i.append(C3711R.styleable.Constraint_transitionPathRotate, 67);
        f20820i.append(C3711R.styleable.Constraint_motionStagger, 79);
        f20820i.append(C3711R.styleable.Constraint_android_id, 38);
        f20820i.append(C3711R.styleable.Constraint_motionProgress, 68);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintWidth_percent, 69);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintHeight_percent, 70);
        f20820i.append(C3711R.styleable.Constraint_layout_wrapBehaviorInParent, 97);
        f20820i.append(C3711R.styleable.Constraint_chainUseRtl, 71);
        f20820i.append(C3711R.styleable.Constraint_barrierDirection, 72);
        f20820i.append(C3711R.styleable.Constraint_barrierMargin, 73);
        f20820i.append(C3711R.styleable.Constraint_constraint_referenced_ids, 74);
        f20820i.append(C3711R.styleable.Constraint_barrierAllowsGoneWidgets, 75);
        f20820i.append(C3711R.styleable.Constraint_pathMotionArc, 76);
        f20820i.append(C3711R.styleable.Constraint_layout_constraintTag, 77);
        f20820i.append(C3711R.styleable.Constraint_visibilityMode, 78);
        f20820i.append(C3711R.styleable.Constraint_layout_constrainedWidth, 80);
        f20820i.append(C3711R.styleable.Constraint_layout_constrainedHeight, 81);
        f20820i.append(C3711R.styleable.Constraint_polarRelativeTo, 82);
        f20820i.append(C3711R.styleable.Constraint_transformPivotTarget, 83);
        f20820i.append(C3711R.styleable.Constraint_quantizeMotionSteps, 84);
        f20820i.append(C3711R.styleable.Constraint_quantizeMotionPhase, 85);
        f20820i.append(C3711R.styleable.Constraint_quantizeMotionInterpolator, 86);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_editor_absoluteY, 6);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_editor_absoluteY, 7);
        f20821j.append(C3711R.styleable.ConstraintOverride_android_orientation, 27);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_goneMarginLeft, 13);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_goneMarginTop, 16);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_goneMarginRight, 14);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_goneMarginBottom, 11);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_goneMarginStart, 15);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_goneMarginEnd, 12);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_constraintVertical_weight, 40);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_constraintHorizontal_weight, 39);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_constraintHorizontal_chainStyle, 41);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_constraintVertical_chainStyle, 42);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_constraintHorizontal_bias, 20);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_constraintVertical_bias, 37);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_constraintDimensionRatio, 5);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_constraintLeft_creator, 87);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_constraintTop_creator, 87);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_constraintRight_creator, 87);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_constraintBottom_creator, 87);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_constraintBaseline_creator, 87);
        f20821j.append(C3711R.styleable.ConstraintOverride_android_layout_marginLeft, 24);
        f20821j.append(C3711R.styleable.ConstraintOverride_android_layout_marginRight, 28);
        f20821j.append(C3711R.styleable.ConstraintOverride_android_layout_marginStart, 31);
        f20821j.append(C3711R.styleable.ConstraintOverride_android_layout_marginEnd, 8);
        f20821j.append(C3711R.styleable.ConstraintOverride_android_layout_marginTop, 34);
        f20821j.append(C3711R.styleable.ConstraintOverride_android_layout_marginBottom, 2);
        f20821j.append(C3711R.styleable.ConstraintOverride_android_layout_width, 23);
        f20821j.append(C3711R.styleable.ConstraintOverride_android_layout_height, 21);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_constraintWidth, 95);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_constraintHeight, 96);
        f20821j.append(C3711R.styleable.ConstraintOverride_android_visibility, 22);
        f20821j.append(C3711R.styleable.ConstraintOverride_android_alpha, 43);
        f20821j.append(C3711R.styleable.ConstraintOverride_android_elevation, 44);
        f20821j.append(C3711R.styleable.ConstraintOverride_android_rotationX, 45);
        f20821j.append(C3711R.styleable.ConstraintOverride_android_rotationY, 46);
        f20821j.append(C3711R.styleable.ConstraintOverride_android_rotation, 60);
        f20821j.append(C3711R.styleable.ConstraintOverride_android_scaleX, 47);
        f20821j.append(C3711R.styleable.ConstraintOverride_android_scaleY, 48);
        f20821j.append(C3711R.styleable.ConstraintOverride_android_transformPivotX, 49);
        f20821j.append(C3711R.styleable.ConstraintOverride_android_transformPivotY, 50);
        f20821j.append(C3711R.styleable.ConstraintOverride_android_translationX, 51);
        f20821j.append(C3711R.styleable.ConstraintOverride_android_translationY, 52);
        f20821j.append(C3711R.styleable.ConstraintOverride_android_translationZ, 53);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_constraintWidth_default, 54);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_constraintHeight_default, 55);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_constraintWidth_max, 56);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_constraintHeight_max, 57);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_constraintWidth_min, 58);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_constraintHeight_min, 59);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_constraintCircleRadius, 62);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_constraintCircleAngle, 63);
        f20821j.append(C3711R.styleable.ConstraintOverride_animateRelativeTo, 64);
        f20821j.append(C3711R.styleable.ConstraintOverride_transitionEasing, 65);
        f20821j.append(C3711R.styleable.ConstraintOverride_drawPath, 66);
        f20821j.append(C3711R.styleable.ConstraintOverride_transitionPathRotate, 67);
        f20821j.append(C3711R.styleable.ConstraintOverride_motionStagger, 79);
        f20821j.append(C3711R.styleable.ConstraintOverride_android_id, 38);
        f20821j.append(C3711R.styleable.ConstraintOverride_motionTarget, 98);
        f20821j.append(C3711R.styleable.ConstraintOverride_motionProgress, 68);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_constraintWidth_percent, 69);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_constraintHeight_percent, 70);
        f20821j.append(C3711R.styleable.ConstraintOverride_chainUseRtl, 71);
        f20821j.append(C3711R.styleable.ConstraintOverride_barrierDirection, 72);
        f20821j.append(C3711R.styleable.ConstraintOverride_barrierMargin, 73);
        f20821j.append(C3711R.styleable.ConstraintOverride_constraint_referenced_ids, 74);
        f20821j.append(C3711R.styleable.ConstraintOverride_barrierAllowsGoneWidgets, 75);
        f20821j.append(C3711R.styleable.ConstraintOverride_pathMotionArc, 76);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_constraintTag, 77);
        f20821j.append(C3711R.styleable.ConstraintOverride_visibilityMode, 78);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_constrainedWidth, 80);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_constrainedHeight, 81);
        f20821j.append(C3711R.styleable.ConstraintOverride_polarRelativeTo, 82);
        f20821j.append(C3711R.styleable.ConstraintOverride_transformPivotTarget, 83);
        f20821j.append(C3711R.styleable.ConstraintOverride_quantizeMotionSteps, 84);
        f20821j.append(C3711R.styleable.ConstraintOverride_quantizeMotionPhase, 85);
        f20821j.append(C3711R.styleable.ConstraintOverride_quantizeMotionInterpolator, 86);
        f20821j.append(C3711R.styleable.ConstraintOverride_layout_wrapBehaviorInParent, 97);
    }

    /* renamed from: A */
    public static int m16060A(TypedArray typedArray, int i14, int i15) {
        int resourceId = typedArray.getResourceId(i14, i15);
        return resourceId == -1 ? typedArray.getInt(i14, -1) : resourceId;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0042  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m16061B(java.lang.Object r4, android.content.res.TypedArray r5, int r6, int r7) {
        /*
            if (r4 != 0) goto L4
            goto L71
        L4:
            android.util.TypedValue r0 = r5.peekValue(r6)
            int r0 = r0.type
            r1 = 3
            if (r0 == r1) goto L72
            r1 = 5
            r2 = 0
            if (r0 == r1) goto L2b
            int r5 = r5.getInt(r6, r2)
            r6 = -4
            r0 = -2
            if (r5 == r6) goto L27
            r6 = -3
            if (r5 == r6) goto L21
            if (r5 == r0) goto L23
            r6 = -1
            if (r5 == r6) goto L23
        L21:
            r5 = r2
            goto L30
        L23:
            r3 = r2
            r2 = r5
            r5 = r3
            goto L30
        L27:
            r2 = 1
            r5 = r2
            r2 = r0
            goto L30
        L2b:
            int r5 = r5.getDimensionPixelSize(r6, r2)
            goto L23
        L30:
            boolean r6 = r4 instanceof androidx.constraintlayout.widget.ConstraintLayout.C3708b
            if (r6 == 0) goto L42
            androidx.constraintlayout.widget.ConstraintLayout$b r4 = (androidx.constraintlayout.widget.ConstraintLayout.C3708b) r4
            if (r7 != 0) goto L3d
            r4.width = r2
            r4.f20704a0 = r5
            return
        L3d:
            r4.height = r2
            r4.f20706b0 = r5
            return
        L42:
            boolean r6 = r4 instanceof androidx.constraintlayout.widget.C3714c.b
            if (r6 == 0) goto L54
            androidx.constraintlayout.widget.c$b r4 = (androidx.constraintlayout.widget.C3714c.b) r4
            if (r7 != 0) goto L4f
            r4.f20882d = r2
            r4.f20903n0 = r5
            return
        L4f:
            r4.f20884e = r2
            r4.f20905o0 = r5
            return
        L54:
            boolean r6 = r4 instanceof androidx.constraintlayout.widget.C3714c.a.C89241a
            if (r6 == 0) goto L71
            androidx.constraintlayout.widget.c$a$a r4 = (androidx.constraintlayout.widget.C3714c.a.C89241a) r4
            if (r7 != 0) goto L67
            r6 = 23
            r4.m16113b(r6, r2)
            r6 = 80
            r4.m16115d(r6, r5)
            return
        L67:
            r6 = 21
            r4.m16113b(r6, r2)
            r6 = 81
            r4.m16115d(r6, r5)
        L71:
            return
        L72:
            java.lang.String r5 = r5.getString(r6)
            m16062C(r4, r5, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.C3714c.m16061B(java.lang.Object, android.content.res.TypedArray, int, int):void");
    }

    /* renamed from: C */
    public static void m16062C(Object obj, String str, int i14) throws NumberFormatException {
        if (str == null) {
            return;
        }
        int iIndexOf = str.indexOf(61);
        int length = str.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = str.substring(0, iIndexOf);
        String strSubstring2 = str.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if (FigureElement.JSON_PROPERTY_RATIO.equalsIgnoreCase(strTrim)) {
                if (obj instanceof ConstraintLayout.C3708b) {
                    ConstraintLayout.C3708b c3708b = (ConstraintLayout.C3708b) obj;
                    if (i14 == 0) {
                        ((ViewGroup.MarginLayoutParams) c3708b).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) c3708b).height = 0;
                    }
                    m16063D(c3708b, strTrim2);
                    return;
                }
                if (obj instanceof b) {
                    ((b) obj).f20850A = strTrim2;
                    return;
                } else {
                    if (obj instanceof a.C89241a) {
                        ((a.C89241a) obj).m16114c(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if (TextElement.JSON_PROPERTY_WEIGHT.equalsIgnoreCase(strTrim)) {
                    float f14 = Float.parseFloat(strTrim2);
                    if (obj instanceof ConstraintLayout.C3708b) {
                        ConstraintLayout.C3708b c3708b2 = (ConstraintLayout.C3708b) obj;
                        if (i14 == 0) {
                            ((ViewGroup.MarginLayoutParams) c3708b2).width = 0;
                            c3708b2.f20688L = f14;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) c3708b2).height = 0;
                            c3708b2.f20689M = f14;
                            return;
                        }
                    }
                    if (obj instanceof b) {
                        b bVar = (b) obj;
                        if (i14 == 0) {
                            bVar.f20882d = 0;
                            bVar.f20872W = f14;
                            return;
                        } else {
                            bVar.f20884e = 0;
                            bVar.f20871V = f14;
                            return;
                        }
                    }
                    if (obj instanceof a.C89241a) {
                        a.C89241a c89241a = (a.C89241a) obj;
                        if (i14 == 0) {
                            c89241a.m16113b(23, 0);
                            c89241a.m16112a(39, f14);
                            return;
                        } else {
                            c89241a.m16113b(21, 0);
                            c89241a.m16112a(40, f14);
                            return;
                        }
                    }
                    return;
                }
                if (LocalState.JSON_PROPERTY_PARENT.equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof ConstraintLayout.C3708b) {
                        ConstraintLayout.C3708b c3708b3 = (ConstraintLayout.C3708b) obj;
                        if (i14 == 0) {
                            ((ViewGroup.MarginLayoutParams) c3708b3).width = 0;
                            c3708b3.f20698V = fMax;
                            c3708b3.f20692P = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) c3708b3).height = 0;
                            c3708b3.f20699W = fMax;
                            c3708b3.f20693Q = 2;
                            return;
                        }
                    }
                    if (obj instanceof b) {
                        b bVar2 = (b) obj;
                        if (i14 == 0) {
                            bVar2.f20882d = 0;
                            bVar2.f20887f0 = fMax;
                            bVar2.f20875Z = 2;
                            return;
                        } else {
                            bVar2.f20884e = 0;
                            bVar2.f20889g0 = fMax;
                            bVar2.f20877a0 = 2;
                            return;
                        }
                    }
                    if (obj instanceof a.C89241a) {
                        a.C89241a c89241a2 = (a.C89241a) obj;
                        if (i14 == 0) {
                            c89241a2.m16113b(23, 0);
                            c89241a2.m16113b(54, 2);
                        } else {
                            c89241a2.m16113b(21, 0);
                            c89241a2.m16113b(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    /* renamed from: D */
    public static void m16063D(ConstraintLayout.C3708b c3708b, String str) {
        float fAbs = Float.NaN;
        int i14 = -1;
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i15 = 0;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.equalsIgnoreCase("W")) {
                    i14 = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    i14 = 1;
                }
                i15 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i15);
                    if (strSubstring2.length() > 0) {
                        fAbs = Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i15, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f14 = Float.parseFloat(strSubstring3);
                        float f15 = Float.parseFloat(strSubstring4);
                        if (f14 > 0.0f && f15 > 0.0f) {
                            fAbs = i14 == 1 ? Math.abs(f15 / f14) : Math.abs(f14 / f15);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        c3708b.f20685I = str;
        c3708b.f20686J = fAbs;
        c3708b.f20687K = i14;
    }

    /* renamed from: F */
    public static void m16064F(Context context, a aVar, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        a.C89241a c89241a = new a.C89241a();
        aVar.f20836h = c89241a;
        aVar.f20832d.f20920a = false;
        aVar.f20833e.f20878b = false;
        aVar.f20831c.f20934a = false;
        aVar.f20834f.f20940a = false;
        for (int i14 = 0; i14 < indexCount; i14++) {
            int index = typedArray.getIndex(i14);
            switch (f20821j.get(index)) {
                case 2:
                    c89241a.m16113b(2, typedArray.getDimensionPixelSize(index, aVar.f20833e.f20860K));
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 25:
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                case 29:
                case 30:
                case 32:
                case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                case 36:
                case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f20820i.get(index));
                    break;
                case 5:
                    c89241a.m16114c(5, typedArray.getString(index));
                    break;
                case 6:
                    c89241a.m16113b(6, typedArray.getDimensionPixelOffset(index, aVar.f20833e.f20854E));
                    break;
                case 7:
                    c89241a.m16113b(7, typedArray.getDimensionPixelOffset(index, aVar.f20833e.f20855F));
                    break;
                case 8:
                    c89241a.m16113b(8, typedArray.getDimensionPixelSize(index, aVar.f20833e.f20861L));
                    break;
                case 11:
                    c89241a.m16113b(11, typedArray.getDimensionPixelSize(index, aVar.f20833e.f20867R));
                    break;
                case 12:
                    c89241a.m16113b(12, typedArray.getDimensionPixelSize(index, aVar.f20833e.f20868S));
                    break;
                case 13:
                    c89241a.m16113b(13, typedArray.getDimensionPixelSize(index, aVar.f20833e.f20864O));
                    break;
                case 14:
                    c89241a.m16113b(14, typedArray.getDimensionPixelSize(index, aVar.f20833e.f20866Q));
                    break;
                case 15:
                    c89241a.m16113b(15, typedArray.getDimensionPixelSize(index, aVar.f20833e.f20869T));
                    break;
                case 16:
                    c89241a.m16113b(16, typedArray.getDimensionPixelSize(index, aVar.f20833e.f20865P));
                    break;
                case 17:
                    c89241a.m16113b(17, typedArray.getDimensionPixelOffset(index, aVar.f20833e.f20886f));
                    break;
                case 18:
                    c89241a.m16113b(18, typedArray.getDimensionPixelOffset(index, aVar.f20833e.f20888g));
                    break;
                case 19:
                    c89241a.m16112a(19, typedArray.getFloat(index, aVar.f20833e.f20890h));
                    break;
                case 20:
                    c89241a.m16112a(20, typedArray.getFloat(index, aVar.f20833e.f20917y));
                    break;
                case 21:
                    c89241a.m16113b(21, typedArray.getLayoutDimension(index, aVar.f20833e.f20884e));
                    break;
                case 22:
                    c89241a.m16113b(22, f20819h[typedArray.getInt(index, aVar.f20831c.f20935b)]);
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    c89241a.m16113b(23, typedArray.getLayoutDimension(index, aVar.f20833e.f20882d));
                    break;
                case 24:
                    c89241a.m16113b(24, typedArray.getDimensionPixelSize(index, aVar.f20833e.f20857H));
                    break;
                case 27:
                    c89241a.m16113b(27, typedArray.getInt(index, aVar.f20833e.f20856G));
                    break;
                case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                    c89241a.m16113b(28, typedArray.getDimensionPixelSize(index, aVar.f20833e.f20858I));
                    break;
                case 31:
                    c89241a.m16113b(31, typedArray.getDimensionPixelSize(index, aVar.f20833e.f20862M));
                    break;
                case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                    c89241a.m16113b(34, typedArray.getDimensionPixelSize(index, aVar.f20833e.f20859J));
                    break;
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                    c89241a.m16112a(37, typedArray.getFloat(index, aVar.f20833e.f20918z));
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, aVar.f20829a);
                    aVar.f20829a = resourceId;
                    c89241a.m16113b(38, resourceId);
                    break;
                case 39:
                    c89241a.m16112a(39, typedArray.getFloat(index, aVar.f20833e.f20872W));
                    break;
                case 40:
                    c89241a.m16112a(40, typedArray.getFloat(index, aVar.f20833e.f20871V));
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    c89241a.m16113b(41, typedArray.getInt(index, aVar.f20833e.f20873X));
                    break;
                case 42:
                    c89241a.m16113b(42, typedArray.getInt(index, aVar.f20833e.f20874Y));
                    break;
                case 43:
                    c89241a.m16112a(43, typedArray.getFloat(index, aVar.f20831c.f20937d));
                    break;
                case 44:
                    c89241a.m16115d(44, true);
                    c89241a.m16112a(44, typedArray.getDimension(index, aVar.f20834f.f20953n));
                    break;
                case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
                    c89241a.m16112a(45, typedArray.getFloat(index, aVar.f20834f.f20942c));
                    break;
                case 46:
                    c89241a.m16112a(46, typedArray.getFloat(index, aVar.f20834f.f20943d));
                    break;
                case 47:
                    c89241a.m16112a(47, typedArray.getFloat(index, aVar.f20834f.f20944e));
                    break;
                case 48:
                    c89241a.m16112a(48, typedArray.getFloat(index, aVar.f20834f.f20945f));
                    break;
                case 49:
                    c89241a.m16112a(49, typedArray.getDimension(index, aVar.f20834f.f20946g));
                    break;
                case 50:
                    c89241a.m16112a(50, typedArray.getDimension(index, aVar.f20834f.f20947h));
                    break;
                case 51:
                    c89241a.m16112a(51, typedArray.getDimension(index, aVar.f20834f.f20949j));
                    break;
                case 52:
                    c89241a.m16112a(52, typedArray.getDimension(index, aVar.f20834f.f20950k));
                    break;
                case 53:
                    c89241a.m16112a(53, typedArray.getDimension(index, aVar.f20834f.f20951l));
                    break;
                case 54:
                    c89241a.m16113b(54, typedArray.getInt(index, aVar.f20833e.f20875Z));
                    break;
                case 55:
                    c89241a.m16113b(55, typedArray.getInt(index, aVar.f20833e.f20877a0));
                    break;
                case 56:
                    c89241a.m16113b(56, typedArray.getDimensionPixelSize(index, aVar.f20833e.f20879b0));
                    break;
                case 57:
                    c89241a.m16113b(57, typedArray.getDimensionPixelSize(index, aVar.f20833e.f20881c0));
                    break;
                case 58:
                    c89241a.m16113b(58, typedArray.getDimensionPixelSize(index, aVar.f20833e.f20883d0));
                    break;
                case 59:
                    c89241a.m16113b(59, typedArray.getDimensionPixelSize(index, aVar.f20833e.f20885e0));
                    break;
                case 60:
                    c89241a.m16112a(60, typedArray.getFloat(index, aVar.f20834f.f20941b));
                    break;
                case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
                    c89241a.m16113b(62, typedArray.getDimensionPixelSize(index, aVar.f20833e.f20852C));
                    break;
                case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
                    c89241a.m16112a(63, typedArray.getFloat(index, aVar.f20833e.f20853D));
                    break;
                case 64:
                    c89241a.m16113b(64, m16060A(typedArray, index, aVar.f20832d.f20921b));
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (typedArray.peekValue(index).type == 3) {
                        c89241a.m16114c(65, typedArray.getString(index));
                        break;
                    } else {
                        c89241a.m16114c(65, C63575c.f253625c[typedArray.getInteger(index, 0)]);
                        break;
                    }
                case 66:
                    c89241a.m16113b(66, typedArray.getInt(index, 0));
                    break;
                case 67:
                    c89241a.m16112a(67, typedArray.getFloat(index, aVar.f20832d.f20928i));
                    break;
                case 68:
                    c89241a.m16112a(68, typedArray.getFloat(index, aVar.f20831c.f20938e));
                    break;
                case 69:
                    c89241a.m16112a(69, typedArray.getFloat(index, 1.0f));
                    break;
                case TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT /* 70 */:
                    c89241a.m16112a(70, typedArray.getFloat(index, 1.0f));
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    c89241a.m16113b(72, typedArray.getInt(index, aVar.f20833e.f20891h0));
                    break;
                case 73:
                    c89241a.m16113b(73, typedArray.getDimensionPixelSize(index, aVar.f20833e.f20893i0));
                    break;
                case 74:
                    c89241a.m16114c(74, typedArray.getString(index));
                    break;
                case 75:
                    c89241a.m16115d(75, typedArray.getBoolean(index, aVar.f20833e.f20907p0));
                    break;
                case 76:
                    c89241a.m16113b(76, typedArray.getInt(index, aVar.f20832d.f20924e));
                    break;
                case 77:
                    c89241a.m16114c(77, typedArray.getString(index));
                    break;
                case 78:
                    c89241a.m16113b(78, typedArray.getInt(index, aVar.f20831c.f20936c));
                    break;
                case 79:
                    c89241a.m16112a(79, typedArray.getFloat(index, aVar.f20832d.f20926g));
                    break;
                case 80:
                    c89241a.m16115d(80, typedArray.getBoolean(index, aVar.f20833e.f20903n0));
                    break;
                case 81:
                    c89241a.m16115d(81, typedArray.getBoolean(index, aVar.f20833e.f20905o0));
                    break;
                case 82:
                    c89241a.m16113b(82, typedArray.getInteger(index, aVar.f20832d.f20922c));
                    break;
                case 83:
                    c89241a.m16113b(83, m16060A(typedArray, index, aVar.f20834f.f20948i));
                    break;
                case 84:
                    c89241a.m16113b(84, typedArray.getInteger(index, aVar.f20832d.f20930k));
                    break;
                case 85:
                    c89241a.m16112a(85, typedArray.getFloat(index, aVar.f20832d.f20929j));
                    break;
                case 86:
                    int i15 = typedArray.peekValue(index).type;
                    if (i15 == 1) {
                        aVar.f20832d.f20933n = typedArray.getResourceId(index, -1);
                        c89241a.m16113b(89, aVar.f20832d.f20933n);
                        c cVar = aVar.f20832d;
                        if (cVar.f20933n != -1) {
                            cVar.f20932m = -2;
                            c89241a.m16113b(88, -2);
                            break;
                        } else {
                            break;
                        }
                    } else if (i15 == 3) {
                        aVar.f20832d.f20931l = typedArray.getString(index);
                        c89241a.m16114c(90, aVar.f20832d.f20931l);
                        if (aVar.f20832d.f20931l.indexOf(AgentHeaderCreator.AGENT_DIVIDER) > 0) {
                            aVar.f20832d.f20933n = typedArray.getResourceId(index, -1);
                            c89241a.m16113b(89, aVar.f20832d.f20933n);
                            aVar.f20832d.f20932m = -2;
                            c89241a.m16113b(88, -2);
                            break;
                        } else {
                            aVar.f20832d.f20932m = -1;
                            c89241a.m16113b(88, -1);
                            break;
                        }
                    } else {
                        c cVar2 = aVar.f20832d;
                        cVar2.f20932m = typedArray.getInteger(index, cVar2.f20933n);
                        c89241a.m16113b(88, aVar.f20832d.f20932m);
                        break;
                    }
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f20820i.get(index));
                    break;
                case 93:
                    c89241a.m16113b(93, typedArray.getDimensionPixelSize(index, aVar.f20833e.f20863N));
                    break;
                case 94:
                    c89241a.m16113b(94, typedArray.getDimensionPixelSize(index, aVar.f20833e.f20870U));
                    break;
                case TimeFormattersKt.CAR_MAX_TIME_INTERVAL_VALUE /* 95 */:
                    m16061B(c89241a, typedArray, index, 0);
                    break;
                case SuggestionResultType.FLIGHT /* 96 */:
                    m16061B(c89241a, typedArray, index, 1);
                    break;
                case 97:
                    c89241a.m16113b(97, typedArray.getInt(index, aVar.f20833e.f20909q0));
                    break;
                case 98:
                    if (MotionLayout.f20427Q0) {
                        int resourceId2 = typedArray.getResourceId(index, aVar.f20829a);
                        aVar.f20829a = resourceId2;
                        if (resourceId2 == -1) {
                            aVar.f20830b = typedArray.getString(index);
                            break;
                        } else {
                            break;
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        aVar.f20830b = typedArray.getString(index);
                        break;
                    } else {
                        aVar.f20829a = typedArray.getResourceId(index, aVar.f20829a);
                        break;
                    }
                case 99:
                    c89241a.m16115d(99, typedArray.getBoolean(index, aVar.f20833e.f20892i));
                    break;
            }
        }
    }

    /* renamed from: I */
    public static void m16065I(a aVar, int i14, float f14) {
        if (i14 == 19) {
            aVar.f20833e.f20890h = f14;
            return;
        }
        if (i14 == 20) {
            aVar.f20833e.f20917y = f14;
            return;
        }
        if (i14 == 37) {
            aVar.f20833e.f20918z = f14;
            return;
        }
        if (i14 == 60) {
            aVar.f20834f.f20941b = f14;
            return;
        }
        if (i14 == 63) {
            aVar.f20833e.f20853D = f14;
            return;
        }
        if (i14 == 79) {
            aVar.f20832d.f20926g = f14;
            return;
        }
        if (i14 == 85) {
            aVar.f20832d.f20929j = f14;
            return;
        }
        if (i14 != 87) {
            if (i14 == 39) {
                aVar.f20833e.f20872W = f14;
                return;
            }
            if (i14 == 40) {
                aVar.f20833e.f20871V = f14;
                return;
            }
            switch (i14) {
                case 43:
                    aVar.f20831c.f20937d = f14;
                    break;
                case 44:
                    e eVar = aVar.f20834f;
                    eVar.f20953n = f14;
                    eVar.f20952m = true;
                    break;
                case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
                    aVar.f20834f.f20942c = f14;
                    break;
                case 46:
                    aVar.f20834f.f20943d = f14;
                    break;
                case 47:
                    aVar.f20834f.f20944e = f14;
                    break;
                case 48:
                    aVar.f20834f.f20945f = f14;
                    break;
                case 49:
                    aVar.f20834f.f20946g = f14;
                    break;
                case 50:
                    aVar.f20834f.f20947h = f14;
                    break;
                case 51:
                    aVar.f20834f.f20949j = f14;
                    break;
                case 52:
                    aVar.f20834f.f20950k = f14;
                    break;
                case 53:
                    aVar.f20834f.f20951l = f14;
                    break;
                default:
                    switch (i14) {
                        case 67:
                            aVar.f20832d.f20928i = f14;
                            break;
                        case 68:
                            aVar.f20831c.f20938e = f14;
                            break;
                        case 69:
                            aVar.f20833e.f20887f0 = f14;
                            break;
                        case TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT /* 70 */:
                            aVar.f20833e.f20889g0 = f14;
                            break;
                        default:
                            Log.w("ConstraintSet", "Unknown attribute 0x");
                            break;
                    }
            }
        }
    }

    /* renamed from: J */
    public static void m16066J(a aVar, int i14, int i15) {
        if (i14 == 6) {
            aVar.f20833e.f20854E = i15;
            return;
        }
        if (i14 == 7) {
            aVar.f20833e.f20855F = i15;
            return;
        }
        if (i14 == 8) {
            aVar.f20833e.f20861L = i15;
            return;
        }
        if (i14 == 27) {
            aVar.f20833e.f20856G = i15;
            return;
        }
        if (i14 == 28) {
            aVar.f20833e.f20858I = i15;
            return;
        }
        if (i14 == 41) {
            aVar.f20833e.f20873X = i15;
            return;
        }
        if (i14 == 42) {
            aVar.f20833e.f20874Y = i15;
            return;
        }
        if (i14 == 61) {
            aVar.f20833e.f20851B = i15;
            return;
        }
        if (i14 == 62) {
            aVar.f20833e.f20852C = i15;
            return;
        }
        if (i14 == 72) {
            aVar.f20833e.f20891h0 = i15;
            return;
        }
        if (i14 == 73) {
            aVar.f20833e.f20893i0 = i15;
            return;
        }
        switch (i14) {
            case 2:
                aVar.f20833e.f20860K = i15;
                break;
            case 11:
                aVar.f20833e.f20867R = i15;
                break;
            case 12:
                aVar.f20833e.f20868S = i15;
                break;
            case 13:
                aVar.f20833e.f20864O = i15;
                break;
            case 14:
                aVar.f20833e.f20866Q = i15;
                break;
            case 15:
                aVar.f20833e.f20869T = i15;
                break;
            case 16:
                aVar.f20833e.f20865P = i15;
                break;
            case 17:
                aVar.f20833e.f20886f = i15;
                break;
            case 18:
                aVar.f20833e.f20888g = i15;
                break;
            case 31:
                aVar.f20833e.f20862M = i15;
                break;
            case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                aVar.f20833e.f20859J = i15;
                break;
            case 38:
                aVar.f20829a = i15;
                break;
            case 64:
                aVar.f20832d.f20921b = i15;
                break;
            case 66:
                aVar.f20832d.f20925f = i15;
                break;
            case 76:
                aVar.f20832d.f20924e = i15;
                break;
            case 78:
                aVar.f20831c.f20936c = i15;
                break;
            case 93:
                aVar.f20833e.f20863N = i15;
                break;
            case 94:
                aVar.f20833e.f20870U = i15;
                break;
            case 97:
                aVar.f20833e.f20909q0 = i15;
                break;
            default:
                switch (i14) {
                    case 21:
                        aVar.f20833e.f20884e = i15;
                        break;
                    case 22:
                        aVar.f20831c.f20935b = i15;
                        break;
                    case ConnectionResult.API_DISABLED /* 23 */:
                        aVar.f20833e.f20882d = i15;
                        break;
                    case 24:
                        aVar.f20833e.f20857H = i15;
                        break;
                    default:
                        switch (i14) {
                            case 54:
                                aVar.f20833e.f20875Z = i15;
                                break;
                            case 55:
                                aVar.f20833e.f20877a0 = i15;
                                break;
                            case 56:
                                aVar.f20833e.f20879b0 = i15;
                                break;
                            case 57:
                                aVar.f20833e.f20881c0 = i15;
                                break;
                            case 58:
                                aVar.f20833e.f20883d0 = i15;
                                break;
                            case 59:
                                aVar.f20833e.f20885e0 = i15;
                                break;
                            default:
                                switch (i14) {
                                    case 82:
                                        aVar.f20832d.f20922c = i15;
                                        break;
                                    case 83:
                                        aVar.f20834f.f20948i = i15;
                                        break;
                                    case 84:
                                        aVar.f20832d.f20930k = i15;
                                        break;
                                    default:
                                        switch (i14) {
                                            case 87:
                                                break;
                                            case 88:
                                                aVar.f20832d.f20932m = i15;
                                                break;
                                            case 89:
                                                aVar.f20832d.f20933n = i15;
                                                break;
                                            default:
                                                Log.w("ConstraintSet", "Unknown attribute 0x");
                                                break;
                                        }
                                }
                        }
                }
        }
    }

    /* renamed from: K */
    public static void m16067K(a aVar, int i14, String str) {
        if (i14 == 5) {
            aVar.f20833e.f20850A = str;
            return;
        }
        if (i14 == 65) {
            aVar.f20832d.f20923d = str;
            return;
        }
        if (i14 == 74) {
            b bVar = aVar.f20833e;
            bVar.f20899l0 = str;
            bVar.f20897k0 = null;
        } else if (i14 == 77) {
            aVar.f20833e.f20901m0 = str;
        } else if (i14 != 87) {
            if (i14 != 90) {
                Log.w("ConstraintSet", "Unknown attribute 0x");
            } else {
                aVar.f20832d.f20931l = str;
            }
        }
    }

    /* renamed from: L */
    public static void m16068L(a aVar, int i14, boolean z14) {
        if (i14 == 44) {
            aVar.f20834f.f20952m = z14;
            return;
        }
        if (i14 == 75) {
            aVar.f20833e.f20907p0 = z14;
            return;
        }
        if (i14 != 87) {
            if (i14 == 80) {
                aVar.f20833e.f20903n0 = z14;
            } else if (i14 != 81) {
                Log.w("ConstraintSet", "Unknown attribute 0x");
            } else {
                aVar.f20833e.f20905o0 = z14;
            }
        }
    }

    /* renamed from: k */
    public static a m16075k(Context context, XmlPullParser xmlPullParser) {
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSetAsAttributeSet, C3711R.styleable.ConstraintOverride);
        m16064F(context, aVar, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    /* renamed from: E */
    public final void m16076E(Context context, a aVar, TypedArray typedArray, boolean z14) {
        if (z14) {
            m16064F(context, aVar, typedArray);
            return;
        }
        int indexCount = typedArray.getIndexCount();
        for (int i14 = 0; i14 < indexCount; i14++) {
            int index = typedArray.getIndex(i14);
            if (index != C3711R.styleable.Constraint_android_id && C3711R.styleable.Constraint_android_layout_marginStart != index && C3711R.styleable.Constraint_android_layout_marginEnd != index) {
                aVar.f20832d.f20920a = true;
                aVar.f20833e.f20878b = true;
                aVar.f20831c.f20934a = true;
                aVar.f20834f.f20940a = true;
            }
            switch (f20820i.get(index)) {
                case 1:
                    b bVar = aVar.f20833e;
                    bVar.f20910r = m16060A(typedArray, index, bVar.f20910r);
                    break;
                case 2:
                    b bVar2 = aVar.f20833e;
                    bVar2.f20860K = typedArray.getDimensionPixelSize(index, bVar2.f20860K);
                    break;
                case 3:
                    b bVar3 = aVar.f20833e;
                    bVar3.f20908q = m16060A(typedArray, index, bVar3.f20908q);
                    break;
                case 4:
                    b bVar4 = aVar.f20833e;
                    bVar4.f20906p = m16060A(typedArray, index, bVar4.f20906p);
                    break;
                case 5:
                    aVar.f20833e.f20850A = typedArray.getString(index);
                    break;
                case 6:
                    b bVar5 = aVar.f20833e;
                    bVar5.f20854E = typedArray.getDimensionPixelOffset(index, bVar5.f20854E);
                    break;
                case 7:
                    b bVar6 = aVar.f20833e;
                    bVar6.f20855F = typedArray.getDimensionPixelOffset(index, bVar6.f20855F);
                    break;
                case 8:
                    b bVar7 = aVar.f20833e;
                    bVar7.f20861L = typedArray.getDimensionPixelSize(index, bVar7.f20861L);
                    break;
                case 9:
                    b bVar8 = aVar.f20833e;
                    bVar8.f20916x = m16060A(typedArray, index, bVar8.f20916x);
                    break;
                case 10:
                    b bVar9 = aVar.f20833e;
                    bVar9.f20915w = m16060A(typedArray, index, bVar9.f20915w);
                    break;
                case 11:
                    b bVar10 = aVar.f20833e;
                    bVar10.f20867R = typedArray.getDimensionPixelSize(index, bVar10.f20867R);
                    break;
                case 12:
                    b bVar11 = aVar.f20833e;
                    bVar11.f20868S = typedArray.getDimensionPixelSize(index, bVar11.f20868S);
                    break;
                case 13:
                    b bVar12 = aVar.f20833e;
                    bVar12.f20864O = typedArray.getDimensionPixelSize(index, bVar12.f20864O);
                    break;
                case 14:
                    b bVar13 = aVar.f20833e;
                    bVar13.f20866Q = typedArray.getDimensionPixelSize(index, bVar13.f20866Q);
                    break;
                case 15:
                    b bVar14 = aVar.f20833e;
                    bVar14.f20869T = typedArray.getDimensionPixelSize(index, bVar14.f20869T);
                    break;
                case 16:
                    b bVar15 = aVar.f20833e;
                    bVar15.f20865P = typedArray.getDimensionPixelSize(index, bVar15.f20865P);
                    break;
                case 17:
                    b bVar16 = aVar.f20833e;
                    bVar16.f20886f = typedArray.getDimensionPixelOffset(index, bVar16.f20886f);
                    break;
                case 18:
                    b bVar17 = aVar.f20833e;
                    bVar17.f20888g = typedArray.getDimensionPixelOffset(index, bVar17.f20888g);
                    break;
                case 19:
                    b bVar18 = aVar.f20833e;
                    bVar18.f20890h = typedArray.getFloat(index, bVar18.f20890h);
                    break;
                case 20:
                    b bVar19 = aVar.f20833e;
                    bVar19.f20917y = typedArray.getFloat(index, bVar19.f20917y);
                    break;
                case 21:
                    b bVar20 = aVar.f20833e;
                    bVar20.f20884e = typedArray.getLayoutDimension(index, bVar20.f20884e);
                    break;
                case 22:
                    d dVar = aVar.f20831c;
                    dVar.f20935b = typedArray.getInt(index, dVar.f20935b);
                    d dVar2 = aVar.f20831c;
                    dVar2.f20935b = f20819h[dVar2.f20935b];
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    b bVar21 = aVar.f20833e;
                    bVar21.f20882d = typedArray.getLayoutDimension(index, bVar21.f20882d);
                    break;
                case 24:
                    b bVar22 = aVar.f20833e;
                    bVar22.f20857H = typedArray.getDimensionPixelSize(index, bVar22.f20857H);
                    break;
                case 25:
                    b bVar23 = aVar.f20833e;
                    bVar23.f20894j = m16060A(typedArray, index, bVar23.f20894j);
                    break;
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                    b bVar24 = aVar.f20833e;
                    bVar24.f20896k = m16060A(typedArray, index, bVar24.f20896k);
                    break;
                case 27:
                    b bVar25 = aVar.f20833e;
                    bVar25.f20856G = typedArray.getInt(index, bVar25.f20856G);
                    break;
                case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                    b bVar26 = aVar.f20833e;
                    bVar26.f20858I = typedArray.getDimensionPixelSize(index, bVar26.f20858I);
                    break;
                case 29:
                    b bVar27 = aVar.f20833e;
                    bVar27.f20898l = m16060A(typedArray, index, bVar27.f20898l);
                    break;
                case 30:
                    b bVar28 = aVar.f20833e;
                    bVar28.f20900m = m16060A(typedArray, index, bVar28.f20900m);
                    break;
                case 31:
                    b bVar29 = aVar.f20833e;
                    bVar29.f20862M = typedArray.getDimensionPixelSize(index, bVar29.f20862M);
                    break;
                case 32:
                    b bVar30 = aVar.f20833e;
                    bVar30.f20913u = m16060A(typedArray, index, bVar30.f20913u);
                    break;
                case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                    b bVar31 = aVar.f20833e;
                    bVar31.f20914v = m16060A(typedArray, index, bVar31.f20914v);
                    break;
                case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                    b bVar32 = aVar.f20833e;
                    bVar32.f20859J = typedArray.getDimensionPixelSize(index, bVar32.f20859J);
                    break;
                case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                    b bVar33 = aVar.f20833e;
                    bVar33.f20904o = m16060A(typedArray, index, bVar33.f20904o);
                    break;
                case 36:
                    b bVar34 = aVar.f20833e;
                    bVar34.f20902n = m16060A(typedArray, index, bVar34.f20902n);
                    break;
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                    b bVar35 = aVar.f20833e;
                    bVar35.f20918z = typedArray.getFloat(index, bVar35.f20918z);
                    break;
                case 38:
                    aVar.f20829a = typedArray.getResourceId(index, aVar.f20829a);
                    break;
                case 39:
                    b bVar36 = aVar.f20833e;
                    bVar36.f20872W = typedArray.getFloat(index, bVar36.f20872W);
                    break;
                case 40:
                    b bVar37 = aVar.f20833e;
                    bVar37.f20871V = typedArray.getFloat(index, bVar37.f20871V);
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    b bVar38 = aVar.f20833e;
                    bVar38.f20873X = typedArray.getInt(index, bVar38.f20873X);
                    break;
                case 42:
                    b bVar39 = aVar.f20833e;
                    bVar39.f20874Y = typedArray.getInt(index, bVar39.f20874Y);
                    break;
                case 43:
                    d dVar3 = aVar.f20831c;
                    dVar3.f20937d = typedArray.getFloat(index, dVar3.f20937d);
                    break;
                case 44:
                    e eVar = aVar.f20834f;
                    eVar.f20952m = true;
                    eVar.f20953n = typedArray.getDimension(index, eVar.f20953n);
                    break;
                case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
                    e eVar2 = aVar.f20834f;
                    eVar2.f20942c = typedArray.getFloat(index, eVar2.f20942c);
                    break;
                case 46:
                    e eVar3 = aVar.f20834f;
                    eVar3.f20943d = typedArray.getFloat(index, eVar3.f20943d);
                    break;
                case 47:
                    e eVar4 = aVar.f20834f;
                    eVar4.f20944e = typedArray.getFloat(index, eVar4.f20944e);
                    break;
                case 48:
                    e eVar5 = aVar.f20834f;
                    eVar5.f20945f = typedArray.getFloat(index, eVar5.f20945f);
                    break;
                case 49:
                    e eVar6 = aVar.f20834f;
                    eVar6.f20946g = typedArray.getDimension(index, eVar6.f20946g);
                    break;
                case 50:
                    e eVar7 = aVar.f20834f;
                    eVar7.f20947h = typedArray.getDimension(index, eVar7.f20947h);
                    break;
                case 51:
                    e eVar8 = aVar.f20834f;
                    eVar8.f20949j = typedArray.getDimension(index, eVar8.f20949j);
                    break;
                case 52:
                    e eVar9 = aVar.f20834f;
                    eVar9.f20950k = typedArray.getDimension(index, eVar9.f20950k);
                    break;
                case 53:
                    e eVar10 = aVar.f20834f;
                    eVar10.f20951l = typedArray.getDimension(index, eVar10.f20951l);
                    break;
                case 54:
                    b bVar40 = aVar.f20833e;
                    bVar40.f20875Z = typedArray.getInt(index, bVar40.f20875Z);
                    break;
                case 55:
                    b bVar41 = aVar.f20833e;
                    bVar41.f20877a0 = typedArray.getInt(index, bVar41.f20877a0);
                    break;
                case 56:
                    b bVar42 = aVar.f20833e;
                    bVar42.f20879b0 = typedArray.getDimensionPixelSize(index, bVar42.f20879b0);
                    break;
                case 57:
                    b bVar43 = aVar.f20833e;
                    bVar43.f20881c0 = typedArray.getDimensionPixelSize(index, bVar43.f20881c0);
                    break;
                case 58:
                    b bVar44 = aVar.f20833e;
                    bVar44.f20883d0 = typedArray.getDimensionPixelSize(index, bVar44.f20883d0);
                    break;
                case 59:
                    b bVar45 = aVar.f20833e;
                    bVar45.f20885e0 = typedArray.getDimensionPixelSize(index, bVar45.f20885e0);
                    break;
                case 60:
                    e eVar11 = aVar.f20834f;
                    eVar11.f20941b = typedArray.getFloat(index, eVar11.f20941b);
                    break;
                case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
                    b bVar46 = aVar.f20833e;
                    bVar46.f20851B = m16060A(typedArray, index, bVar46.f20851B);
                    break;
                case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
                    b bVar47 = aVar.f20833e;
                    bVar47.f20852C = typedArray.getDimensionPixelSize(index, bVar47.f20852C);
                    break;
                case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
                    b bVar48 = aVar.f20833e;
                    bVar48.f20853D = typedArray.getFloat(index, bVar48.f20853D);
                    break;
                case 64:
                    c cVar = aVar.f20832d;
                    cVar.f20921b = m16060A(typedArray, index, cVar.f20921b);
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (typedArray.peekValue(index).type == 3) {
                        aVar.f20832d.f20923d = typedArray.getString(index);
                        break;
                    } else {
                        aVar.f20832d.f20923d = C63575c.f253625c[typedArray.getInteger(index, 0)];
                        break;
                    }
                case 66:
                    aVar.f20832d.f20925f = typedArray.getInt(index, 0);
                    break;
                case 67:
                    c cVar2 = aVar.f20832d;
                    cVar2.f20928i = typedArray.getFloat(index, cVar2.f20928i);
                    break;
                case 68:
                    d dVar4 = aVar.f20831c;
                    dVar4.f20938e = typedArray.getFloat(index, dVar4.f20938e);
                    break;
                case 69:
                    aVar.f20833e.f20887f0 = typedArray.getFloat(index, 1.0f);
                    break;
                case TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT /* 70 */:
                    aVar.f20833e.f20889g0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    b bVar49 = aVar.f20833e;
                    bVar49.f20891h0 = typedArray.getInt(index, bVar49.f20891h0);
                    break;
                case 73:
                    b bVar50 = aVar.f20833e;
                    bVar50.f20893i0 = typedArray.getDimensionPixelSize(index, bVar50.f20893i0);
                    break;
                case 74:
                    aVar.f20833e.f20899l0 = typedArray.getString(index);
                    break;
                case 75:
                    b bVar51 = aVar.f20833e;
                    bVar51.f20907p0 = typedArray.getBoolean(index, bVar51.f20907p0);
                    break;
                case 76:
                    c cVar3 = aVar.f20832d;
                    cVar3.f20924e = typedArray.getInt(index, cVar3.f20924e);
                    break;
                case 77:
                    aVar.f20833e.f20901m0 = typedArray.getString(index);
                    break;
                case 78:
                    d dVar5 = aVar.f20831c;
                    dVar5.f20936c = typedArray.getInt(index, dVar5.f20936c);
                    break;
                case 79:
                    c cVar4 = aVar.f20832d;
                    cVar4.f20926g = typedArray.getFloat(index, cVar4.f20926g);
                    break;
                case 80:
                    b bVar52 = aVar.f20833e;
                    bVar52.f20903n0 = typedArray.getBoolean(index, bVar52.f20903n0);
                    break;
                case 81:
                    b bVar53 = aVar.f20833e;
                    bVar53.f20905o0 = typedArray.getBoolean(index, bVar53.f20905o0);
                    break;
                case 82:
                    c cVar5 = aVar.f20832d;
                    cVar5.f20922c = typedArray.getInteger(index, cVar5.f20922c);
                    break;
                case 83:
                    e eVar12 = aVar.f20834f;
                    eVar12.f20948i = m16060A(typedArray, index, eVar12.f20948i);
                    break;
                case 84:
                    c cVar6 = aVar.f20832d;
                    cVar6.f20930k = typedArray.getInteger(index, cVar6.f20930k);
                    break;
                case 85:
                    c cVar7 = aVar.f20832d;
                    cVar7.f20929j = typedArray.getFloat(index, cVar7.f20929j);
                    break;
                case 86:
                    int i15 = typedArray.peekValue(index).type;
                    if (i15 == 1) {
                        aVar.f20832d.f20933n = typedArray.getResourceId(index, -1);
                        c cVar8 = aVar.f20832d;
                        if (cVar8.f20933n != -1) {
                            cVar8.f20932m = -2;
                            break;
                        } else {
                            break;
                        }
                    } else if (i15 == 3) {
                        aVar.f20832d.f20931l = typedArray.getString(index);
                        if (aVar.f20832d.f20931l.indexOf(AgentHeaderCreator.AGENT_DIVIDER) > 0) {
                            aVar.f20832d.f20933n = typedArray.getResourceId(index, -1);
                            aVar.f20832d.f20932m = -2;
                            break;
                        } else {
                            aVar.f20832d.f20932m = -1;
                            break;
                        }
                    } else {
                        c cVar9 = aVar.f20832d;
                        cVar9.f20932m = typedArray.getInteger(index, cVar9.f20933n);
                        break;
                    }
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + f20820i.get(index));
                    break;
                case 88:
                case 89:
                case 90:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + f20820i.get(index));
                    break;
                case 91:
                    b bVar54 = aVar.f20833e;
                    bVar54.f20911s = m16060A(typedArray, index, bVar54.f20911s);
                    break;
                case 92:
                    b bVar55 = aVar.f20833e;
                    bVar55.f20912t = m16060A(typedArray, index, bVar55.f20912t);
                    break;
                case 93:
                    b bVar56 = aVar.f20833e;
                    bVar56.f20863N = typedArray.getDimensionPixelSize(index, bVar56.f20863N);
                    break;
                case 94:
                    b bVar57 = aVar.f20833e;
                    bVar57.f20870U = typedArray.getDimensionPixelSize(index, bVar57.f20870U);
                    break;
                case TimeFormattersKt.CAR_MAX_TIME_INTERVAL_VALUE /* 95 */:
                    m16061B(aVar.f20833e, typedArray, index, 0);
                    break;
                case SuggestionResultType.FLIGHT /* 96 */:
                    m16061B(aVar.f20833e, typedArray, index, 1);
                    break;
                case 97:
                    b bVar58 = aVar.f20833e;
                    bVar58.f20909q0 = typedArray.getInt(index, bVar58.f20909q0);
                    break;
            }
        }
        b bVar59 = aVar.f20833e;
        if (bVar59.f20899l0 != null) {
            bVar59.f20897k0 = null;
        }
    }

    /* renamed from: G */
    public void m16077G(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = constraintLayout.getChildAt(i14);
            ConstraintLayout.C3708b c3708b = (ConstraintLayout.C3708b) childAt.getLayoutParams();
            int id4 = childAt.getId();
            if (this.f20827f && id4 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f20828g.containsKey(Integer.valueOf(id4))) {
                this.f20828g.put(Integer.valueOf(id4), new a());
            }
            a aVar = this.f20828g.get(Integer.valueOf(id4));
            if (aVar != null) {
                if (!aVar.f20833e.f20878b) {
                    aVar.m16109g(id4, c3708b);
                    if (childAt instanceof ConstraintHelper) {
                        aVar.f20833e.f20897k0 = ((ConstraintHelper) childAt).getReferencedIds();
                        if (childAt instanceof Barrier) {
                            Barrier barrier = (Barrier) childAt;
                            aVar.f20833e.f20907p0 = barrier.getAllowsGoneWidget();
                            aVar.f20833e.f20891h0 = barrier.getType();
                            aVar.f20833e.f20893i0 = barrier.getMargin();
                        }
                    }
                    aVar.f20833e.f20878b = true;
                }
                d dVar = aVar.f20831c;
                if (!dVar.f20934a) {
                    dVar.f20935b = childAt.getVisibility();
                    aVar.f20831c.f20937d = childAt.getAlpha();
                    aVar.f20831c.f20934a = true;
                }
                e eVar = aVar.f20834f;
                if (!eVar.f20940a) {
                    eVar.f20940a = true;
                    eVar.f20941b = childAt.getRotation();
                    aVar.f20834f.f20942c = childAt.getRotationX();
                    aVar.f20834f.f20943d = childAt.getRotationY();
                    aVar.f20834f.f20944e = childAt.getScaleX();
                    aVar.f20834f.f20945f = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (pivotX != MapConstants.DEFAULT_COORDINATE || pivotY != MapConstants.DEFAULT_COORDINATE) {
                        e eVar2 = aVar.f20834f;
                        eVar2.f20946g = pivotX;
                        eVar2.f20947h = pivotY;
                    }
                    aVar.f20834f.f20949j = childAt.getTranslationX();
                    aVar.f20834f.f20950k = childAt.getTranslationY();
                    aVar.f20834f.f20951l = childAt.getTranslationZ();
                    e eVar3 = aVar.f20834f;
                    if (eVar3.f20952m) {
                        eVar3.f20953n = childAt.getElevation();
                    }
                }
            }
        }
    }

    /* renamed from: H */
    public void m16078H(C3714c c3714c) {
        for (Integer num : c3714c.f20828g.keySet()) {
            num.intValue();
            a aVar = c3714c.f20828g.get(num);
            if (!this.f20828g.containsKey(num)) {
                this.f20828g.put(num, new a());
            }
            a aVar2 = this.f20828g.get(num);
            if (aVar2 != null) {
                b bVar = aVar2.f20833e;
                if (!bVar.f20878b) {
                    bVar.m16117a(aVar.f20833e);
                }
                d dVar = aVar2.f20831c;
                if (!dVar.f20934a) {
                    dVar.m16121a(aVar.f20831c);
                }
                e eVar = aVar2.f20834f;
                if (!eVar.f20940a) {
                    eVar.m16123a(aVar.f20834f);
                }
                c cVar = aVar2.f20832d;
                if (!cVar.f20920a) {
                    cVar.m16119a(aVar.f20832d);
                }
                for (String str : aVar.f20835g.keySet()) {
                    if (!aVar2.f20835g.containsKey(str)) {
                        aVar2.f20835g.put(str, aVar.f20835g.get(str));
                    }
                }
            }
        }
    }

    /* renamed from: M */
    public void m16079M(boolean z14) {
        this.f20827f = z14;
    }

    /* renamed from: N */
    public void m16080N(int i14, float f14) {
        m16099w(i14).f20833e.f20917y = f14;
    }

    /* renamed from: O */
    public void m16081O(int i14, int i15) {
        m16099w(i14).f20833e.f20873X = i15;
    }

    /* renamed from: P */
    public void m16082P(boolean z14) {
        this.f20822a = z14;
    }

    /* renamed from: Q */
    public final String m16083Q(int i14) {
        switch (i14) {
            case 1:
                return "left";
            case 2:
                return "right";
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return "undefined";
        }
    }

    /* renamed from: g */
    public void m16084g(ConstraintLayout constraintLayout) {
        a aVar;
        int childCount = constraintLayout.getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = constraintLayout.getChildAt(i14);
            int id4 = childAt.getId();
            if (!this.f20828g.containsKey(Integer.valueOf(id4))) {
                Log.w("ConstraintSet", "id unknown " + C84668a.m266465c(childAt));
            } else {
                if (this.f20827f && id4 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (this.f20828g.containsKey(Integer.valueOf(id4)) && (aVar = this.f20828g.get(Integer.valueOf(id4))) != null) {
                    C3712a.m16044i(childAt, aVar.f20835g);
                }
            }
        }
    }

    /* renamed from: h */
    public void m16085h(C3714c c3714c) {
        for (a aVar : c3714c.f20828g.values()) {
            if (aVar.f20836h != null) {
                if (aVar.f20830b != null) {
                    Iterator<Integer> it = this.f20828g.keySet().iterator();
                    while (it.hasNext()) {
                        a aVarM16100x = m16100x(it.next().intValue());
                        String str = aVarM16100x.f20833e.f20901m0;
                        if (str != null && aVar.f20830b.matches(str)) {
                            aVar.f20836h.m16116e(aVarM16100x);
                            aVarM16100x.f20835g.putAll((HashMap) aVar.f20835g.clone());
                        }
                    }
                } else {
                    aVar.f20836h.m16116e(m16100x(aVar.f20829a));
                }
            }
        }
    }

    /* renamed from: i */
    public void m16086i(ConstraintLayout constraintLayout) {
        m16087j(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    /* renamed from: j */
    public void m16087j(ConstraintLayout constraintLayout, boolean z14) {
        int childCount = constraintLayout.getChildCount();
        HashSet hashSet = new HashSet(this.f20828g.keySet());
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = constraintLayout.getChildAt(i14);
            int id4 = childAt.getId();
            if (!this.f20828g.containsKey(Integer.valueOf(id4))) {
                Log.w("ConstraintSet", "id unknown " + C84668a.m266465c(childAt));
            } else {
                if (this.f20827f && id4 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id4 != -1) {
                    if (this.f20828g.containsKey(Integer.valueOf(id4))) {
                        hashSet.remove(Integer.valueOf(id4));
                        a aVar = this.f20828g.get(Integer.valueOf(id4));
                        if (aVar != null) {
                            if (childAt instanceof Barrier) {
                                aVar.f20833e.f20895j0 = 1;
                                Barrier barrier = (Barrier) childAt;
                                barrier.setId(id4);
                                barrier.setType(aVar.f20833e.f20891h0);
                                barrier.setMargin(aVar.f20833e.f20893i0);
                                barrier.setAllowsGoneWidget(aVar.f20833e.f20907p0);
                                b bVar = aVar.f20833e;
                                int[] iArr = bVar.f20897k0;
                                if (iArr != null) {
                                    barrier.setReferencedIds(iArr);
                                } else {
                                    String str = bVar.f20899l0;
                                    if (str != null) {
                                        bVar.f20897k0 = m16097u(barrier, str);
                                        barrier.setReferencedIds(aVar.f20833e.f20897k0);
                                    }
                                }
                            }
                            ConstraintLayout.C3708b c3708b = (ConstraintLayout.C3708b) childAt.getLayoutParams();
                            c3708b.m16035b();
                            aVar.m16107e(c3708b);
                            if (z14) {
                                C3712a.m16044i(childAt, aVar.f20835g);
                            }
                            childAt.setLayoutParams(c3708b);
                            d dVar = aVar.f20831c;
                            if (dVar.f20936c == 0) {
                                childAt.setVisibility(dVar.f20935b);
                            }
                            childAt.setAlpha(aVar.f20831c.f20937d);
                            childAt.setRotation(aVar.f20834f.f20941b);
                            childAt.setRotationX(aVar.f20834f.f20942c);
                            childAt.setRotationY(aVar.f20834f.f20943d);
                            childAt.setScaleX(aVar.f20834f.f20944e);
                            childAt.setScaleY(aVar.f20834f.f20945f);
                            e eVar = aVar.f20834f;
                            if (eVar.f20948i != -1) {
                                if (((View) childAt.getParent()).findViewById(aVar.f20834f.f20948i) != null) {
                                    float top = (r4.getTop() + r4.getBottom()) / 2.0f;
                                    float left = (r4.getLeft() + r4.getRight()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        childAt.setPivotX(left - childAt.getLeft());
                                        childAt.setPivotY(top - childAt.getTop());
                                    }
                                }
                            } else {
                                if (!Float.isNaN(eVar.f20946g)) {
                                    childAt.setPivotX(aVar.f20834f.f20946g);
                                }
                                if (!Float.isNaN(aVar.f20834f.f20947h)) {
                                    childAt.setPivotY(aVar.f20834f.f20947h);
                                }
                            }
                            childAt.setTranslationX(aVar.f20834f.f20949j);
                            childAt.setTranslationY(aVar.f20834f.f20950k);
                            childAt.setTranslationZ(aVar.f20834f.f20951l);
                            e eVar2 = aVar.f20834f;
                            if (eVar2.f20952m) {
                                childAt.setElevation(eVar2.f20953n);
                            }
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id4);
                    }
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            a aVar2 = this.f20828g.get(num);
            if (aVar2 != null) {
                if (aVar2.f20833e.f20895j0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    b bVar2 = aVar2.f20833e;
                    int[] iArr2 = bVar2.f20897k0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = bVar2.f20899l0;
                        if (str2 != null) {
                            bVar2.f20897k0 = m16097u(barrier2, str2);
                            barrier2.setReferencedIds(aVar2.f20833e.f20897k0);
                        }
                    }
                    barrier2.setType(aVar2.f20833e.f20891h0);
                    barrier2.setMargin(aVar2.f20833e.f20893i0);
                    ConstraintLayout.C3708b c3708bGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.m16033t();
                    aVar2.m16107e(c3708bGenerateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, c3708bGenerateDefaultLayoutParams);
                }
                if (aVar2.f20833e.f20876a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    ConstraintLayout.C3708b c3708bGenerateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                    aVar2.m16107e(c3708bGenerateDefaultLayoutParams2);
                    constraintLayout.addView(guideline, c3708bGenerateDefaultLayoutParams2);
                }
            }
        }
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt2 = constraintLayout.getChildAt(i15);
            if (childAt2 instanceof ConstraintHelper) {
                ((ConstraintHelper) childAt2).mo16025j(constraintLayout);
            }
        }
    }

    /* renamed from: l */
    public void m16088l(int i14, int i15) {
        a aVar;
        if (!this.f20828g.containsKey(Integer.valueOf(i14)) || (aVar = this.f20828g.get(Integer.valueOf(i14))) == null) {
            return;
        }
        switch (i15) {
            case 1:
                b bVar = aVar.f20833e;
                bVar.f20896k = -1;
                bVar.f20894j = -1;
                bVar.f20857H = -1;
                bVar.f20864O = Integer.MIN_VALUE;
                return;
            case 2:
                b bVar2 = aVar.f20833e;
                bVar2.f20900m = -1;
                bVar2.f20898l = -1;
                bVar2.f20858I = -1;
                bVar2.f20866Q = Integer.MIN_VALUE;
                return;
            case 3:
                b bVar3 = aVar.f20833e;
                bVar3.f20904o = -1;
                bVar3.f20902n = -1;
                bVar3.f20859J = 0;
                bVar3.f20865P = Integer.MIN_VALUE;
                return;
            case 4:
                b bVar4 = aVar.f20833e;
                bVar4.f20906p = -1;
                bVar4.f20908q = -1;
                bVar4.f20860K = 0;
                bVar4.f20867R = Integer.MIN_VALUE;
                return;
            case 5:
                b bVar5 = aVar.f20833e;
                bVar5.f20910r = -1;
                bVar5.f20911s = -1;
                bVar5.f20912t = -1;
                bVar5.f20863N = 0;
                bVar5.f20870U = Integer.MIN_VALUE;
                return;
            case 6:
                b bVar6 = aVar.f20833e;
                bVar6.f20913u = -1;
                bVar6.f20914v = -1;
                bVar6.f20862M = 0;
                bVar6.f20869T = Integer.MIN_VALUE;
                return;
            case 7:
                b bVar7 = aVar.f20833e;
                bVar7.f20915w = -1;
                bVar7.f20916x = -1;
                bVar7.f20861L = 0;
                bVar7.f20868S = Integer.MIN_VALUE;
                return;
            case 8:
                b bVar8 = aVar.f20833e;
                bVar8.f20853D = -1.0f;
                bVar8.f20852C = -1;
                bVar8.f20851B = -1;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    /* renamed from: m */
    public void m16089m(Context context, int i14) {
        m16090n((ConstraintLayout) LayoutInflater.from(context).inflate(i14, (ViewGroup) null));
    }

    /* renamed from: n */
    public void m16090n(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f20828g.clear();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = constraintLayout.getChildAt(i14);
            ConstraintLayout.C3708b c3708b = (ConstraintLayout.C3708b) childAt.getLayoutParams();
            int id4 = childAt.getId();
            if (this.f20827f && id4 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f20828g.containsKey(Integer.valueOf(id4))) {
                this.f20828g.put(Integer.valueOf(id4), new a());
            }
            a aVar = this.f20828g.get(Integer.valueOf(id4));
            if (aVar != null) {
                aVar.f20835g = C3712a.m16042b(this.f20826e, childAt);
                aVar.m16109g(id4, c3708b);
                aVar.f20831c.f20935b = childAt.getVisibility();
                aVar.f20831c.f20937d = childAt.getAlpha();
                aVar.f20834f.f20941b = childAt.getRotation();
                aVar.f20834f.f20942c = childAt.getRotationX();
                aVar.f20834f.f20943d = childAt.getRotationY();
                aVar.f20834f.f20944e = childAt.getScaleX();
                aVar.f20834f.f20945f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != MapConstants.DEFAULT_COORDINATE || pivotY != MapConstants.DEFAULT_COORDINATE) {
                    e eVar = aVar.f20834f;
                    eVar.f20946g = pivotX;
                    eVar.f20947h = pivotY;
                }
                aVar.f20834f.f20949j = childAt.getTranslationX();
                aVar.f20834f.f20950k = childAt.getTranslationY();
                aVar.f20834f.f20951l = childAt.getTranslationZ();
                e eVar2 = aVar.f20834f;
                if (eVar2.f20952m) {
                    eVar2.f20953n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    aVar.f20833e.f20907p0 = barrier.getAllowsGoneWidget();
                    aVar.f20833e.f20897k0 = barrier.getReferencedIds();
                    aVar.f20833e.f20891h0 = barrier.getType();
                    aVar.f20833e.f20893i0 = barrier.getMargin();
                }
            }
        }
    }

    /* renamed from: o */
    public void m16091o(C3714c c3714c) {
        this.f20828g.clear();
        for (Integer num : c3714c.f20828g.keySet()) {
            a aVar = c3714c.f20828g.get(num);
            if (aVar != null) {
                this.f20828g.put(num, aVar.clone());
            }
        }
    }

    /* renamed from: p */
    public void m16092p(Constraints constraints) {
        int childCount = constraints.getChildCount();
        this.f20828g.clear();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = constraints.getChildAt(i14);
            Constraints.C3710a c3710a = (Constraints.C3710a) childAt.getLayoutParams();
            int id4 = childAt.getId();
            if (this.f20827f && id4 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f20828g.containsKey(Integer.valueOf(id4))) {
                this.f20828g.put(Integer.valueOf(id4), new a());
            }
            a aVar = this.f20828g.get(Integer.valueOf(id4));
            if (aVar != null) {
                if (childAt instanceof ConstraintHelper) {
                    aVar.m16111i((ConstraintHelper) childAt, id4, c3710a);
                }
                aVar.m16110h(id4, c3710a);
            }
        }
    }

    /* renamed from: q */
    public void m16093q(int i14, int i15, int i16, int i17) {
        if (!this.f20828g.containsKey(Integer.valueOf(i14))) {
            this.f20828g.put(Integer.valueOf(i14), new a());
        }
        a aVar = this.f20828g.get(Integer.valueOf(i14));
        if (aVar == null) {
            return;
        }
        switch (i15) {
            case 1:
                if (i17 == 1) {
                    b bVar = aVar.f20833e;
                    bVar.f20894j = i16;
                    bVar.f20896k = -1;
                    return;
                } else if (i17 == 2) {
                    b bVar2 = aVar.f20833e;
                    bVar2.f20896k = i16;
                    bVar2.f20894j = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("left to " + m16083Q(i17) + " undefined");
                }
            case 2:
                if (i17 == 1) {
                    b bVar3 = aVar.f20833e;
                    bVar3.f20898l = i16;
                    bVar3.f20900m = -1;
                    return;
                } else if (i17 == 2) {
                    b bVar4 = aVar.f20833e;
                    bVar4.f20900m = i16;
                    bVar4.f20898l = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m16083Q(i17) + " undefined");
                }
            case 3:
                if (i17 == 3) {
                    b bVar5 = aVar.f20833e;
                    bVar5.f20902n = i16;
                    bVar5.f20904o = -1;
                    bVar5.f20910r = -1;
                    bVar5.f20911s = -1;
                    bVar5.f20912t = -1;
                    return;
                }
                if (i17 != 4) {
                    throw new IllegalArgumentException("right to " + m16083Q(i17) + " undefined");
                }
                b bVar6 = aVar.f20833e;
                bVar6.f20904o = i16;
                bVar6.f20902n = -1;
                bVar6.f20910r = -1;
                bVar6.f20911s = -1;
                bVar6.f20912t = -1;
                return;
            case 4:
                if (i17 == 4) {
                    b bVar7 = aVar.f20833e;
                    bVar7.f20908q = i16;
                    bVar7.f20906p = -1;
                    bVar7.f20910r = -1;
                    bVar7.f20911s = -1;
                    bVar7.f20912t = -1;
                    return;
                }
                if (i17 != 3) {
                    throw new IllegalArgumentException("right to " + m16083Q(i17) + " undefined");
                }
                b bVar8 = aVar.f20833e;
                bVar8.f20906p = i16;
                bVar8.f20908q = -1;
                bVar8.f20910r = -1;
                bVar8.f20911s = -1;
                bVar8.f20912t = -1;
                return;
            case 5:
                if (i17 == 5) {
                    b bVar9 = aVar.f20833e;
                    bVar9.f20910r = i16;
                    bVar9.f20908q = -1;
                    bVar9.f20906p = -1;
                    bVar9.f20902n = -1;
                    bVar9.f20904o = -1;
                    return;
                }
                if (i17 == 3) {
                    b bVar10 = aVar.f20833e;
                    bVar10.f20911s = i16;
                    bVar10.f20908q = -1;
                    bVar10.f20906p = -1;
                    bVar10.f20902n = -1;
                    bVar10.f20904o = -1;
                    return;
                }
                if (i17 != 4) {
                    throw new IllegalArgumentException("right to " + m16083Q(i17) + " undefined");
                }
                b bVar11 = aVar.f20833e;
                bVar11.f20912t = i16;
                bVar11.f20908q = -1;
                bVar11.f20906p = -1;
                bVar11.f20902n = -1;
                bVar11.f20904o = -1;
                return;
            case 6:
                if (i17 == 6) {
                    b bVar12 = aVar.f20833e;
                    bVar12.f20914v = i16;
                    bVar12.f20913u = -1;
                    return;
                } else if (i17 == 7) {
                    b bVar13 = aVar.f20833e;
                    bVar13.f20913u = i16;
                    bVar13.f20914v = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m16083Q(i17) + " undefined");
                }
            case 7:
                if (i17 == 7) {
                    b bVar14 = aVar.f20833e;
                    bVar14.f20916x = i16;
                    bVar14.f20915w = -1;
                    return;
                } else if (i17 == 6) {
                    b bVar15 = aVar.f20833e;
                    bVar15.f20915w = i16;
                    bVar15.f20916x = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m16083Q(i17) + " undefined");
                }
            default:
                throw new IllegalArgumentException(m16083Q(i15) + " to " + m16083Q(i17) + " unknown");
        }
    }

    /* renamed from: r */
    public void m16094r(int i14, int i15, int i16, int i17, int i18) {
        if (!this.f20828g.containsKey(Integer.valueOf(i14))) {
            this.f20828g.put(Integer.valueOf(i14), new a());
        }
        a aVar = this.f20828g.get(Integer.valueOf(i14));
        if (aVar == null) {
            return;
        }
        switch (i15) {
            case 1:
                if (i17 == 1) {
                    b bVar = aVar.f20833e;
                    bVar.f20894j = i16;
                    bVar.f20896k = -1;
                } else {
                    if (i17 != 2) {
                        throw new IllegalArgumentException("Left to " + m16083Q(i17) + " undefined");
                    }
                    b bVar2 = aVar.f20833e;
                    bVar2.f20896k = i16;
                    bVar2.f20894j = -1;
                }
                aVar.f20833e.f20857H = i18;
                return;
            case 2:
                if (i17 == 1) {
                    b bVar3 = aVar.f20833e;
                    bVar3.f20898l = i16;
                    bVar3.f20900m = -1;
                } else {
                    if (i17 != 2) {
                        throw new IllegalArgumentException("right to " + m16083Q(i17) + " undefined");
                    }
                    b bVar4 = aVar.f20833e;
                    bVar4.f20900m = i16;
                    bVar4.f20898l = -1;
                }
                aVar.f20833e.f20858I = i18;
                return;
            case 3:
                if (i17 == 3) {
                    b bVar5 = aVar.f20833e;
                    bVar5.f20902n = i16;
                    bVar5.f20904o = -1;
                    bVar5.f20910r = -1;
                    bVar5.f20911s = -1;
                    bVar5.f20912t = -1;
                } else {
                    if (i17 != 4) {
                        throw new IllegalArgumentException("right to " + m16083Q(i17) + " undefined");
                    }
                    b bVar6 = aVar.f20833e;
                    bVar6.f20904o = i16;
                    bVar6.f20902n = -1;
                    bVar6.f20910r = -1;
                    bVar6.f20911s = -1;
                    bVar6.f20912t = -1;
                }
                aVar.f20833e.f20859J = i18;
                return;
            case 4:
                if (i17 == 4) {
                    b bVar7 = aVar.f20833e;
                    bVar7.f20908q = i16;
                    bVar7.f20906p = -1;
                    bVar7.f20910r = -1;
                    bVar7.f20911s = -1;
                    bVar7.f20912t = -1;
                } else {
                    if (i17 != 3) {
                        throw new IllegalArgumentException("right to " + m16083Q(i17) + " undefined");
                    }
                    b bVar8 = aVar.f20833e;
                    bVar8.f20906p = i16;
                    bVar8.f20908q = -1;
                    bVar8.f20910r = -1;
                    bVar8.f20911s = -1;
                    bVar8.f20912t = -1;
                }
                aVar.f20833e.f20860K = i18;
                return;
            case 5:
                if (i17 == 5) {
                    b bVar9 = aVar.f20833e;
                    bVar9.f20910r = i16;
                    bVar9.f20908q = -1;
                    bVar9.f20906p = -1;
                    bVar9.f20902n = -1;
                    bVar9.f20904o = -1;
                    return;
                }
                if (i17 == 3) {
                    b bVar10 = aVar.f20833e;
                    bVar10.f20911s = i16;
                    bVar10.f20908q = -1;
                    bVar10.f20906p = -1;
                    bVar10.f20902n = -1;
                    bVar10.f20904o = -1;
                    return;
                }
                if (i17 != 4) {
                    throw new IllegalArgumentException("right to " + m16083Q(i17) + " undefined");
                }
                b bVar11 = aVar.f20833e;
                bVar11.f20912t = i16;
                bVar11.f20908q = -1;
                bVar11.f20906p = -1;
                bVar11.f20902n = -1;
                bVar11.f20904o = -1;
                return;
            case 6:
                if (i17 == 6) {
                    b bVar12 = aVar.f20833e;
                    bVar12.f20914v = i16;
                    bVar12.f20913u = -1;
                } else {
                    if (i17 != 7) {
                        throw new IllegalArgumentException("right to " + m16083Q(i17) + " undefined");
                    }
                    b bVar13 = aVar.f20833e;
                    bVar13.f20913u = i16;
                    bVar13.f20914v = -1;
                }
                aVar.f20833e.f20862M = i18;
                return;
            case 7:
                if (i17 == 7) {
                    b bVar14 = aVar.f20833e;
                    bVar14.f20916x = i16;
                    bVar14.f20915w = -1;
                } else {
                    if (i17 != 6) {
                        throw new IllegalArgumentException("right to " + m16083Q(i17) + " undefined");
                    }
                    b bVar15 = aVar.f20833e;
                    bVar15.f20915w = i16;
                    bVar15.f20916x = -1;
                }
                aVar.f20833e.f20861L = i18;
                return;
            default:
                throw new IllegalArgumentException(m16083Q(i15) + " to " + m16083Q(i17) + " unknown");
        }
    }

    /* renamed from: s */
    public void m16095s(int i14, int i15, int i16, float f14) {
        b bVar = m16099w(i14).f20833e;
        bVar.f20851B = i15;
        bVar.f20852C = i16;
        bVar.f20853D = f14;
    }

    /* renamed from: t */
    public void m16096t(int i14, boolean z14) {
        m16099w(i14).f20833e.f20903n0 = z14;
    }

    /* renamed from: u */
    public final int[] m16097u(View view, String str) throws IllegalAccessException, IllegalArgumentException {
        int iIntValue;
        Object designInformation;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i14 = 0;
        int i15 = 0;
        while (i14 < strArrSplit.length) {
            String strTrim = strArrSplit[i14].trim();
            try {
                iIntValue = C3711R.id.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (designInformation = ((ConstraintLayout) view.getParent()).getDesignInformation(0, strTrim)) != null && (designInformation instanceof Integer)) {
                iIntValue = ((Integer) designInformation).intValue();
            }
            iArr[i15] = iIntValue;
            i14++;
            i15++;
        }
        return i15 != strArrSplit.length ? Arrays.copyOf(iArr, i15) : iArr;
    }

    /* renamed from: v */
    public final a m16098v(Context context, AttributeSet attributeSet, boolean z14) {
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z14 ? C3711R.styleable.ConstraintOverride : C3711R.styleable.Constraint);
        m16076E(context, aVar, typedArrayObtainStyledAttributes, z14);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    /* renamed from: w */
    public final a m16099w(int i14) {
        if (!this.f20828g.containsKey(Integer.valueOf(i14))) {
            this.f20828g.put(Integer.valueOf(i14), new a());
        }
        return this.f20828g.get(Integer.valueOf(i14));
    }

    /* renamed from: x */
    public a m16100x(int i14) {
        if (this.f20828g.containsKey(Integer.valueOf(i14))) {
            return this.f20828g.get(Integer.valueOf(i14));
        }
        return null;
    }

    /* renamed from: y */
    public void m16101y(Context context, int i14) {
        XmlResourceParser xml = context.getResources().getXml(i14);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a aVarM16098v = m16098v(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarM16098v.f20833e.f20876a = true;
                    }
                    this.f20828g.put(Integer.valueOf(aVarM16098v.f20829a), aVarM16098v);
                }
            }
        } catch (IOException e14) {
            e14.printStackTrace();
        } catch (XmlPullParserException e15) {
            e15.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:120:0x01c8, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m16102z(android.content.Context r10, org.xmlpull.v1.XmlPullParser r11) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.C3714c.m16102z(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }
}
