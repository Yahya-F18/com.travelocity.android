package te0;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import ce0.C8014f;
import ce0.C8015g;
import ce0.InterfaceC8013e;
import ce0.InterfaceC8019k;
import com.bumptech.glide.EnumC8785g;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.expedia.bookings.utils.Constants;
import ee0.AbstractC24619j;
import java.util.Map;
import je0.C36555a;
import le0.AbstractC43694k;
import le0.C43692i;
import le0.C43693j;
import le0.C43697n;
import le0.C43699p;
import ne0.C54985e;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import pe0.C59960e;
import te0.AbstractC72482a;
import we0.C79351c;
import xe0.C82578b;
import xe0.C82587k;
import xe0.C82588l;

/* compiled from: BaseRequestOptions.java */
/* renamed from: te0.a */
/* loaded from: classes17.dex */
public abstract class AbstractC72482a<T extends AbstractC72482a<T>> implements Cloneable {

    /* renamed from: A */
    public boolean f290980A;

    /* renamed from: C */
    public boolean f290982C;

    /* renamed from: d */
    public int f290983d;

    /* renamed from: h */
    public Drawable f290987h;

    /* renamed from: i */
    public int f290988i;

    /* renamed from: j */
    public Drawable f290989j;

    /* renamed from: k */
    public int f290990k;

    /* renamed from: p */
    public boolean f290995p;

    /* renamed from: r */
    public Drawable f290997r;

    /* renamed from: s */
    public int f290998s;

    /* renamed from: w */
    public boolean f291002w;

    /* renamed from: x */
    public Resources.Theme f291003x;

    /* renamed from: y */
    public boolean f291004y;

    /* renamed from: z */
    public boolean f291005z;

    /* renamed from: e */
    public float f290984e = 1.0f;

    /* renamed from: f */
    @NonNull
    public AbstractC24619j f290985f = AbstractC24619j.f87840e;

    /* renamed from: g */
    @NonNull
    public EnumC8785g f290986g = EnumC8785g.NORMAL;

    /* renamed from: l */
    public boolean f290991l = true;

    /* renamed from: m */
    public int f290992m = -1;

    /* renamed from: n */
    public int f290993n = -1;

    /* renamed from: o */
    @NonNull
    public InterfaceC8013e f290994o = C79351c.m250109c();

    /* renamed from: q */
    public boolean f290996q = true;

    /* renamed from: t */
    @NonNull
    public C8015g f290999t = new C8015g();

    /* renamed from: u */
    @NonNull
    public Map<Class<?>, InterfaceC8019k<?>> f291000u = new C82578b();

    /* renamed from: v */
    @NonNull
    public Class<?> f291001v = Object.class;

    /* renamed from: B */
    public boolean f290981B = true;

    /* renamed from: J */
    public static boolean m226530J(int i14, int i15) {
        return (i14 & i15) != 0;
    }

    /* renamed from: A */
    public final Resources.Theme m226531A() {
        return this.f291003x;
    }

    @NonNull
    /* renamed from: B */
    public final Map<Class<?>, InterfaceC8019k<?>> m226532B() {
        return this.f291000u;
    }

    /* renamed from: C */
    public final boolean m226533C() {
        return this.f290982C;
    }

    /* renamed from: D */
    public final boolean m226534D() {
        return this.f291005z;
    }

    /* renamed from: E */
    public final boolean m226535E() {
        return this.f291004y;
    }

    /* renamed from: F */
    public final boolean m226536F() {
        return this.f290991l;
    }

    /* renamed from: G */
    public final boolean m226537G() {
        return m226539I(8);
    }

    /* renamed from: H */
    public boolean m226538H() {
        return this.f290981B;
    }

    /* renamed from: I */
    public final boolean m226539I(int i14) {
        return m226530J(this.f290983d, i14);
    }

    /* renamed from: K */
    public final boolean m226540K() {
        return this.f290996q;
    }

    /* renamed from: L */
    public final boolean m226541L() {
        return this.f290995p;
    }

    /* renamed from: M */
    public final boolean m226542M() {
        return m226539I(2048);
    }

    /* renamed from: N */
    public final boolean m226543N() {
        return C82588l.m260896s(this.f290993n, this.f290992m);
    }

    @NonNull
    /* renamed from: O */
    public T m226544O() {
        this.f291002w = true;
        return (T) m226556a0();
    }

    @NonNull
    /* renamed from: P */
    public T m226545P() {
        return (T) m226549T(AbstractC43694k.f174928e, new C43692i());
    }

    @NonNull
    /* renamed from: Q */
    public T m226546Q() {
        return (T) m226548S(AbstractC43694k.f174927d, new C43693j());
    }

    @NonNull
    /* renamed from: R */
    public T m226547R() {
        return (T) m226548S(AbstractC43694k.f174926c, new C43699p());
    }

    @NonNull
    /* renamed from: S */
    public final T m226548S(@NonNull AbstractC43694k abstractC43694k, @NonNull InterfaceC8019k<Bitmap> interfaceC8019k) {
        return (T) m226555Z(abstractC43694k, interfaceC8019k, false);
    }

    @NonNull
    /* renamed from: T */
    public final T m226549T(@NonNull AbstractC43694k abstractC43694k, @NonNull InterfaceC8019k<Bitmap> interfaceC8019k) {
        if (this.f291004y) {
            return (T) mo35204f().m226549T(abstractC43694k, interfaceC8019k);
        }
        m226569i(abstractC43694k);
        return (T) m226572j0(interfaceC8019k, false);
    }

    @NonNull
    /* renamed from: U */
    public T m226550U(int i14, int i15) {
        if (this.f291004y) {
            return (T) mo35204f().m226550U(i14, i15);
        }
        this.f290993n = i14;
        this.f290992m = i15;
        this.f290983d |= 512;
        return (T) m226557b0();
    }

    @NonNull
    /* renamed from: V */
    public T m226551V(Drawable drawable) {
        if (this.f291004y) {
            return (T) mo35204f().m226551V(drawable);
        }
        this.f290989j = drawable;
        int i14 = this.f290983d | 64;
        this.f290990k = 0;
        this.f290983d = i14 & (-129);
        return (T) m226557b0();
    }

    @NonNull
    /* renamed from: W */
    public T m226552W(@NonNull EnumC8785g enumC8785g) {
        if (this.f291004y) {
            return (T) mo35204f().m226552W(enumC8785g);
        }
        this.f290986g = (EnumC8785g) C82587k.m260876d(enumC8785g);
        this.f290983d |= 8;
        return (T) m226557b0();
    }

    /* renamed from: X */
    public T m226553X(@NonNull C8014f<?> c8014f) {
        if (this.f291004y) {
            return (T) mo35204f().m226553X(c8014f);
        }
        this.f290999t.m33022e(c8014f);
        return (T) m226557b0();
    }

    @NonNull
    /* renamed from: Y */
    public final T m226554Y(@NonNull AbstractC43694k abstractC43694k, @NonNull InterfaceC8019k<Bitmap> interfaceC8019k) {
        return (T) m226555Z(abstractC43694k, interfaceC8019k, true);
    }

    @NonNull
    /* renamed from: Z */
    public final T m226555Z(@NonNull AbstractC43694k abstractC43694k, @NonNull InterfaceC8019k<Bitmap> interfaceC8019k, boolean z14) {
        T t14 = z14 ? (T) m226576l0(abstractC43694k, interfaceC8019k) : (T) m226549T(abstractC43694k, interfaceC8019k);
        t14.f290981B = true;
        return t14;
    }

    @NonNull
    /* renamed from: a */
    public T mo35203a(@NonNull AbstractC72482a<?> abstractC72482a) {
        if (this.f291004y) {
            return (T) mo35204f().mo35203a(abstractC72482a);
        }
        if (m226530J(abstractC72482a.f290983d, 2)) {
            this.f290984e = abstractC72482a.f290984e;
        }
        if (m226530J(abstractC72482a.f290983d, 262144)) {
            this.f291005z = abstractC72482a.f291005z;
        }
        if (m226530J(abstractC72482a.f290983d, Constants.DEFAULT_MAX_CACHE_SIZE)) {
            this.f290982C = abstractC72482a.f290982C;
        }
        if (m226530J(abstractC72482a.f290983d, 4)) {
            this.f290985f = abstractC72482a.f290985f;
        }
        if (m226530J(abstractC72482a.f290983d, 8)) {
            this.f290986g = abstractC72482a.f290986g;
        }
        if (m226530J(abstractC72482a.f290983d, 16)) {
            this.f290987h = abstractC72482a.f290987h;
            this.f290988i = 0;
            this.f290983d &= -33;
        }
        if (m226530J(abstractC72482a.f290983d, 32)) {
            this.f290988i = abstractC72482a.f290988i;
            this.f290987h = null;
            this.f290983d &= -17;
        }
        if (m226530J(abstractC72482a.f290983d, 64)) {
            this.f290989j = abstractC72482a.f290989j;
            this.f290990k = 0;
            this.f290983d &= -129;
        }
        if (m226530J(abstractC72482a.f290983d, 128)) {
            this.f290990k = abstractC72482a.f290990k;
            this.f290989j = null;
            this.f290983d &= -65;
        }
        if (m226530J(abstractC72482a.f290983d, 256)) {
            this.f290991l = abstractC72482a.f290991l;
        }
        if (m226530J(abstractC72482a.f290983d, 512)) {
            this.f290993n = abstractC72482a.f290993n;
            this.f290992m = abstractC72482a.f290992m;
        }
        if (m226530J(abstractC72482a.f290983d, 1024)) {
            this.f290994o = abstractC72482a.f290994o;
        }
        if (m226530J(abstractC72482a.f290983d, 4096)) {
            this.f291001v = abstractC72482a.f291001v;
        }
        if (m226530J(abstractC72482a.f290983d, Segment.SIZE)) {
            this.f290997r = abstractC72482a.f290997r;
            this.f290998s = 0;
            this.f290983d &= -16385;
        }
        if (m226530J(abstractC72482a.f290983d, Http2.INITIAL_MAX_FRAME_SIZE)) {
            this.f290998s = abstractC72482a.f290998s;
            this.f290997r = null;
            this.f290983d &= -8193;
        }
        if (m226530J(abstractC72482a.f290983d, 32768)) {
            this.f291003x = abstractC72482a.f291003x;
        }
        if (m226530J(abstractC72482a.f290983d, 65536)) {
            this.f290996q = abstractC72482a.f290996q;
        }
        if (m226530J(abstractC72482a.f290983d, 131072)) {
            this.f290995p = abstractC72482a.f290995p;
        }
        if (m226530J(abstractC72482a.f290983d, 2048)) {
            this.f291000u.putAll(abstractC72482a.f291000u);
            this.f290981B = abstractC72482a.f290981B;
        }
        if (m226530J(abstractC72482a.f290983d, 524288)) {
            this.f290980A = abstractC72482a.f290980A;
        }
        if (!this.f290996q) {
            this.f291000u.clear();
            int i14 = this.f290983d;
            this.f290995p = false;
            this.f290983d = i14 & (-133121);
            this.f290981B = true;
        }
        this.f290983d |= abstractC72482a.f290983d;
        this.f290999t.m33021d(abstractC72482a.f290999t);
        return (T) m226557b0();
    }

    @NonNull
    /* renamed from: b0 */
    public final T m226557b0() {
        if (this.f291002w) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return (T) m226556a0();
    }

    @NonNull
    /* renamed from: c */
    public T m226558c() {
        if (this.f291002w && !this.f291004y) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.f291004y = true;
        return (T) m226544O();
    }

    @NonNull
    /* renamed from: c0 */
    public <Y> T m226559c0(@NonNull C8014f<Y> c8014f, @NonNull Y y14) {
        if (this.f291004y) {
            return (T) mo35204f().m226559c0(c8014f, y14);
        }
        C82587k.m260876d(c8014f);
        C82587k.m260876d(y14);
        this.f290999t.m33023f(c8014f, y14);
        return (T) m226557b0();
    }

    @NonNull
    /* renamed from: d */
    public T m226560d() {
        return (T) m226576l0(AbstractC43694k.f174928e, new C43692i());
    }

    @NonNull
    /* renamed from: d0 */
    public T m226561d0(@NonNull InterfaceC8013e interfaceC8013e) {
        if (this.f291004y) {
            return (T) mo35204f().m226561d0(interfaceC8013e);
        }
        this.f290994o = (InterfaceC8013e) C82587k.m260876d(interfaceC8013e);
        this.f290983d |= 1024;
        return (T) m226557b0();
    }

    @NonNull
    /* renamed from: e */
    public T m226562e() {
        return (T) m226554Y(AbstractC43694k.f174927d, new C43693j());
    }

    @NonNull
    /* renamed from: e0 */
    public T m226563e0(float f14) {
        if (this.f291004y) {
            return (T) mo35204f().m226563e0(f14);
        }
        if (f14 < 0.0f || f14 > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f290984e = f14;
        this.f290983d |= 2;
        return (T) m226557b0();
    }

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC72482a) {
            AbstractC72482a abstractC72482a = (AbstractC72482a) obj;
            if (Float.compare(abstractC72482a.f290984e, this.f290984e) == 0 && this.f290988i == abstractC72482a.f290988i && C82588l.m260880c(this.f290987h, abstractC72482a.f290987h) && this.f290990k == abstractC72482a.f290990k && C82588l.m260880c(this.f290989j, abstractC72482a.f290989j) && this.f290998s == abstractC72482a.f290998s && C82588l.m260880c(this.f290997r, abstractC72482a.f290997r) && this.f290991l == abstractC72482a.f290991l && this.f290992m == abstractC72482a.f290992m && this.f290993n == abstractC72482a.f290993n && this.f290995p == abstractC72482a.f290995p && this.f290996q == abstractC72482a.f290996q && this.f291005z == abstractC72482a.f291005z && this.f290980A == abstractC72482a.f290980A && this.f290985f.equals(abstractC72482a.f290985f) && this.f290986g == abstractC72482a.f290986g && this.f290999t.equals(abstractC72482a.f290999t) && this.f291000u.equals(abstractC72482a.f291000u) && this.f291001v.equals(abstractC72482a.f291001v) && C82588l.m260880c(this.f290994o, abstractC72482a.f290994o) && C82588l.m260880c(this.f291003x, abstractC72482a.f291003x)) {
                return true;
            }
        }
        return false;
    }

    @Override // 
    /* renamed from: f */
    public T mo35204f() {
        try {
            T t14 = (T) super.clone();
            C8015g c8015g = new C8015g();
            t14.f290999t = c8015g;
            c8015g.m33021d(this.f290999t);
            C82578b c82578b = new C82578b();
            t14.f291000u = c82578b;
            c82578b.putAll(this.f291000u);
            t14.f291002w = false;
            t14.f291004y = false;
            return t14;
        } catch (CloneNotSupportedException e14) {
            throw new RuntimeException(e14);
        }
    }

    @NonNull
    /* renamed from: f0 */
    public T m226564f0(boolean z14) {
        if (this.f291004y) {
            return (T) mo35204f().m226564f0(true);
        }
        this.f290991l = !z14;
        this.f290983d |= 256;
        return (T) m226557b0();
    }

    @NonNull
    /* renamed from: g */
    public T m226565g(@NonNull Class<?> cls) {
        if (this.f291004y) {
            return (T) mo35204f().m226565g(cls);
        }
        this.f291001v = (Class) C82587k.m260876d(cls);
        this.f290983d |= 4096;
        return (T) m226557b0();
    }

    @NonNull
    /* renamed from: g0 */
    public T m226566g0(Resources.Theme theme) {
        if (this.f291004y) {
            return (T) mo35204f().m226566g0(theme);
        }
        this.f291003x = theme;
        if (theme != null) {
            this.f290983d |= 32768;
            return (T) m226559c0(C54985e.f217524b, theme);
        }
        this.f290983d &= -32769;
        return (T) m226553X(C54985e.f217524b);
    }

    @NonNull
    /* renamed from: h */
    public T m226567h(@NonNull AbstractC24619j abstractC24619j) {
        if (this.f291004y) {
            return (T) mo35204f().m226567h(abstractC24619j);
        }
        this.f290985f = (AbstractC24619j) C82587k.m260876d(abstractC24619j);
        this.f290983d |= 4;
        return (T) m226557b0();
    }

    @NonNull
    /* renamed from: h0 */
    public T m226568h0(int i14) {
        return (T) m226559c0(C36555a.f140202b, Integer.valueOf(i14));
    }

    public int hashCode() {
        return C82588l.m260891n(this.f291003x, C82588l.m260891n(this.f290994o, C82588l.m260891n(this.f291001v, C82588l.m260891n(this.f291000u, C82588l.m260891n(this.f290999t, C82588l.m260891n(this.f290986g, C82588l.m260891n(this.f290985f, C82588l.m260892o(this.f290980A, C82588l.m260892o(this.f291005z, C82588l.m260892o(this.f290996q, C82588l.m260892o(this.f290995p, C82588l.m260890m(this.f290993n, C82588l.m260890m(this.f290992m, C82588l.m260892o(this.f290991l, C82588l.m260891n(this.f290997r, C82588l.m260890m(this.f290998s, C82588l.m260891n(this.f290989j, C82588l.m260890m(this.f290990k, C82588l.m260891n(this.f290987h, C82588l.m260890m(this.f290988i, C82588l.m260888k(this.f290984e)))))))))))))))))))));
    }

    @NonNull
    /* renamed from: i */
    public T m226569i(@NonNull AbstractC43694k abstractC43694k) {
        return (T) m226559c0(AbstractC43694k.f174931h, C82587k.m260876d(abstractC43694k));
    }

    @NonNull
    /* renamed from: i0 */
    public T m226570i0(@NonNull InterfaceC8019k<Bitmap> interfaceC8019k) {
        return (T) m226572j0(interfaceC8019k, true);
    }

    @NonNull
    /* renamed from: j */
    public T m226571j() {
        return (T) m226554Y(AbstractC43694k.f174926c, new C43699p());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    /* renamed from: j0 */
    public T m226572j0(@NonNull InterfaceC8019k<Bitmap> interfaceC8019k, boolean z14) {
        if (this.f291004y) {
            return (T) mo35204f().m226572j0(interfaceC8019k, z14);
        }
        C43697n c43697n = new C43697n(interfaceC8019k, z14);
        m226574k0(Bitmap.class, interfaceC8019k, z14);
        m226574k0(Drawable.class, c43697n, z14);
        m226574k0(BitmapDrawable.class, c43697n.m137186c(), z14);
        m226574k0(GifDrawable.class, new C59960e(interfaceC8019k), z14);
        return (T) m226557b0();
    }

    @NonNull
    /* renamed from: k */
    public final AbstractC24619j m226573k() {
        return this.f290985f;
    }

    @NonNull
    /* renamed from: k0 */
    public <Y> T m226574k0(@NonNull Class<Y> cls, @NonNull InterfaceC8019k<Y> interfaceC8019k, boolean z14) {
        if (this.f291004y) {
            return (T) mo35204f().m226574k0(cls, interfaceC8019k, z14);
        }
        C82587k.m260876d(cls);
        C82587k.m260876d(interfaceC8019k);
        this.f291000u.put(cls, interfaceC8019k);
        int i14 = this.f290983d;
        this.f290996q = true;
        this.f290983d = 67584 | i14;
        this.f290981B = false;
        if (z14) {
            this.f290983d = i14 | 198656;
            this.f290995p = true;
        }
        return (T) m226557b0();
    }

    /* renamed from: l */
    public final int m226575l() {
        return this.f290988i;
    }

    @NonNull
    /* renamed from: l0 */
    public final T m226576l0(@NonNull AbstractC43694k abstractC43694k, @NonNull InterfaceC8019k<Bitmap> interfaceC8019k) {
        if (this.f291004y) {
            return (T) mo35204f().m226576l0(abstractC43694k, interfaceC8019k);
        }
        m226569i(abstractC43694k);
        return (T) m226570i0(interfaceC8019k);
    }

    /* renamed from: m */
    public final Drawable m226577m() {
        return this.f290987h;
    }

    @NonNull
    /* renamed from: m0 */
    public T m226578m0(boolean z14) {
        if (this.f291004y) {
            return (T) mo35204f().m226578m0(z14);
        }
        this.f290982C = z14;
        this.f290983d |= Constants.DEFAULT_MAX_CACHE_SIZE;
        return (T) m226557b0();
    }

    /* renamed from: n */
    public final Drawable m226579n() {
        return this.f290997r;
    }

    /* renamed from: o */
    public final int m226580o() {
        return this.f290998s;
    }

    /* renamed from: p */
    public final boolean m226581p() {
        return this.f290980A;
    }

    @NonNull
    /* renamed from: q */
    public final C8015g m226582q() {
        return this.f290999t;
    }

    /* renamed from: r */
    public final int m226583r() {
        return this.f290992m;
    }

    /* renamed from: t */
    public final int m226584t() {
        return this.f290993n;
    }

    /* renamed from: u */
    public final Drawable m226585u() {
        return this.f290989j;
    }

    /* renamed from: v */
    public final int m226586v() {
        return this.f290990k;
    }

    @NonNull
    /* renamed from: w */
    public final EnumC8785g m226587w() {
        return this.f290986g;
    }

    @NonNull
    /* renamed from: x */
    public final Class<?> m226588x() {
        return this.f291001v;
    }

    @NonNull
    /* renamed from: y */
    public final InterfaceC8013e m226589y() {
        return this.f290994o;
    }

    /* renamed from: z */
    public final float m226590z() {
        return this.f290984e;
    }

    /* renamed from: a0 */
    public final T m226556a0() {
        return this;
    }
}
