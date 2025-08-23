package com.google.android.material.shape;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import androidx.annotation.NonNull;
import com.google.android.material.C18818R;
import yl3.C85703a;
import yl3.C85706d;
import yl3.C85707e;
import yl3.C85708f;
import yl3.C85709g;
import yl3.C85710h;
import yl3.C85711i;
import yl3.InterfaceC85705c;

/* compiled from: ShapeAppearanceModel.java */
/* renamed from: com.google.android.material.shape.a */
/* loaded from: classes10.dex */
public class C19006a {

    /* renamed from: m */
    public static final InterfaceC85705c f62604m = new C85710h(0.5f);

    /* renamed from: a */
    public C85706d f62605a;

    /* renamed from: b */
    public C85706d f62606b;

    /* renamed from: c */
    public C85706d f62607c;

    /* renamed from: d */
    public C85706d f62608d;

    /* renamed from: e */
    public InterfaceC85705c f62609e;

    /* renamed from: f */
    public InterfaceC85705c f62610f;

    /* renamed from: g */
    public InterfaceC85705c f62611g;

    /* renamed from: h */
    public InterfaceC85705c f62612h;

    /* renamed from: i */
    public C85708f f62613i;

    /* renamed from: j */
    public C85708f f62614j;

    /* renamed from: k */
    public C85708f f62615k;

    /* renamed from: l */
    public C85708f f62616l;

    /* compiled from: ShapeAppearanceModel.java */
    /* renamed from: com.google.android.material.shape.a$c */
    public interface c {
        @NonNull
        /* renamed from: a */
        InterfaceC85705c mo51320a(@NonNull InterfaceC85705c interfaceC85705c);
    }

    @NonNull
    /* renamed from: a */
    public static b m51321a() {
        return new b();
    }

    @NonNull
    /* renamed from: b */
    public static b m51322b(Context context, int i14, int i15) {
        return m51323c(context, i14, i15, 0);
    }

    @NonNull
    /* renamed from: c */
    public static b m51323c(Context context, int i14, int i15, int i16) {
        return m51324d(context, i14, i15, new C85703a(i16));
    }

    @NonNull
    /* renamed from: d */
    public static b m51324d(Context context, int i14, int i15, @NonNull InterfaceC85705c interfaceC85705c) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i14);
        if (i15 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i15);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(C18818R.styleable.ShapeAppearance);
        try {
            int i16 = typedArrayObtainStyledAttributes.getInt(C18818R.styleable.ShapeAppearance_cornerFamily, 0);
            int i17 = typedArrayObtainStyledAttributes.getInt(C18818R.styleable.ShapeAppearance_cornerFamilyTopLeft, i16);
            int i18 = typedArrayObtainStyledAttributes.getInt(C18818R.styleable.ShapeAppearance_cornerFamilyTopRight, i16);
            int i19 = typedArrayObtainStyledAttributes.getInt(C18818R.styleable.ShapeAppearance_cornerFamilyBottomRight, i16);
            int i24 = typedArrayObtainStyledAttributes.getInt(C18818R.styleable.ShapeAppearance_cornerFamilyBottomLeft, i16);
            InterfaceC85705c interfaceC85705cM51328m = m51328m(typedArrayObtainStyledAttributes, C18818R.styleable.ShapeAppearance_cornerSize, interfaceC85705c);
            InterfaceC85705c interfaceC85705cM51328m2 = m51328m(typedArrayObtainStyledAttributes, C18818R.styleable.ShapeAppearance_cornerSizeTopLeft, interfaceC85705cM51328m);
            InterfaceC85705c interfaceC85705cM51328m3 = m51328m(typedArrayObtainStyledAttributes, C18818R.styleable.ShapeAppearance_cornerSizeTopRight, interfaceC85705cM51328m);
            InterfaceC85705c interfaceC85705cM51328m4 = m51328m(typedArrayObtainStyledAttributes, C18818R.styleable.ShapeAppearance_cornerSizeBottomRight, interfaceC85705cM51328m);
            return new b().m51376y(i17, interfaceC85705cM51328m2).m51361C(i18, interfaceC85705cM51328m3).m51372u(i19, interfaceC85705cM51328m4).m51368q(i24, m51328m(typedArrayObtainStyledAttributes, C18818R.styleable.ShapeAppearance_cornerSizeBottomLeft, interfaceC85705cM51328m));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @NonNull
    /* renamed from: e */
    public static b m51325e(@NonNull Context context, AttributeSet attributeSet, int i14, int i15) {
        return m51326f(context, attributeSet, i14, i15, 0);
    }

    @NonNull
    /* renamed from: f */
    public static b m51326f(@NonNull Context context, AttributeSet attributeSet, int i14, int i15, int i16) {
        return m51327g(context, attributeSet, i14, i15, new C85703a(i16));
    }

    @NonNull
    /* renamed from: g */
    public static b m51327g(@NonNull Context context, AttributeSet attributeSet, int i14, int i15, @NonNull InterfaceC85705c interfaceC85705c) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18818R.styleable.MaterialShape, i14, i15);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C18818R.styleable.MaterialShape_shapeAppearance, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(C18818R.styleable.MaterialShape_shapeAppearanceOverlay, 0);
        typedArrayObtainStyledAttributes.recycle();
        return m51324d(context, resourceId, resourceId2, interfaceC85705c);
    }

    @NonNull
    /* renamed from: m */
    public static InterfaceC85705c m51328m(TypedArray typedArray, int i14, @NonNull InterfaceC85705c interfaceC85705c) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i14);
        if (typedValuePeekValue != null) {
            int i15 = typedValuePeekValue.type;
            if (i15 == 5) {
                return new C85703a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i15 == 6) {
                return new C85710h(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return interfaceC85705c;
    }

    @NonNull
    /* renamed from: h */
    public C85708f m51329h() {
        return this.f62615k;
    }

    @NonNull
    /* renamed from: i */
    public C85706d m51330i() {
        return this.f62608d;
    }

    @NonNull
    /* renamed from: j */
    public InterfaceC85705c m51331j() {
        return this.f62612h;
    }

    @NonNull
    /* renamed from: k */
    public C85706d m51332k() {
        return this.f62607c;
    }

    @NonNull
    /* renamed from: l */
    public InterfaceC85705c m51333l() {
        return this.f62611g;
    }

    @NonNull
    /* renamed from: n */
    public C85708f m51334n() {
        return this.f62616l;
    }

    @NonNull
    /* renamed from: o */
    public C85708f m51335o() {
        return this.f62614j;
    }

    @NonNull
    /* renamed from: p */
    public C85708f m51336p() {
        return this.f62613i;
    }

    @NonNull
    /* renamed from: q */
    public C85706d m51337q() {
        return this.f62605a;
    }

    @NonNull
    /* renamed from: r */
    public InterfaceC85705c m51338r() {
        return this.f62609e;
    }

    @NonNull
    /* renamed from: s */
    public C85706d m51339s() {
        return this.f62606b;
    }

    @NonNull
    /* renamed from: t */
    public InterfaceC85705c m51340t() {
        return this.f62610f;
    }

    /* renamed from: u */
    public boolean m51341u(@NonNull RectF rectF) {
        boolean z14 = this.f62616l.getClass().equals(C85708f.class) && this.f62614j.getClass().equals(C85708f.class) && this.f62613i.getClass().equals(C85708f.class) && this.f62615k.getClass().equals(C85708f.class);
        float fMo269158a = this.f62609e.mo269158a(rectF);
        return z14 && ((this.f62610f.mo269158a(rectF) > fMo269158a ? 1 : (this.f62610f.mo269158a(rectF) == fMo269158a ? 0 : -1)) == 0 && (this.f62612h.mo269158a(rectF) > fMo269158a ? 1 : (this.f62612h.mo269158a(rectF) == fMo269158a ? 0 : -1)) == 0 && (this.f62611g.mo269158a(rectF) > fMo269158a ? 1 : (this.f62611g.mo269158a(rectF) == fMo269158a ? 0 : -1)) == 0) && ((this.f62606b instanceof C85711i) && (this.f62605a instanceof C85711i) && (this.f62607c instanceof C85711i) && (this.f62608d instanceof C85711i));
    }

    @NonNull
    /* renamed from: v */
    public b m51342v() {
        return new b(this);
    }

    @NonNull
    /* renamed from: w */
    public C19006a m51343w(float f14) {
        return m51342v().m51366o(f14).m51365m();
    }

    @NonNull
    /* renamed from: x */
    public C19006a m51344x(@NonNull InterfaceC85705c interfaceC85705c) {
        return m51342v().m51367p(interfaceC85705c).m51365m();
    }

    @NonNull
    /* renamed from: y */
    public C19006a m51345y(@NonNull c cVar) {
        return m51342v().m51360B(cVar.mo51320a(m51338r())).m51364F(cVar.mo51320a(m51340t())).m51371t(cVar.mo51320a(m51331j())).m51375x(cVar.mo51320a(m51333l())).m51365m();
    }

    public C19006a(@NonNull b bVar) {
        this.f62605a = bVar.f62617a;
        this.f62606b = bVar.f62618b;
        this.f62607c = bVar.f62619c;
        this.f62608d = bVar.f62620d;
        this.f62609e = bVar.f62621e;
        this.f62610f = bVar.f62622f;
        this.f62611g = bVar.f62623g;
        this.f62612h = bVar.f62624h;
        this.f62613i = bVar.f62625i;
        this.f62614j = bVar.f62626j;
        this.f62615k = bVar.f62627k;
        this.f62616l = bVar.f62628l;
    }

    /* compiled from: ShapeAppearanceModel.java */
    /* renamed from: com.google.android.material.shape.a$b */
    public static final class b {

        /* renamed from: a */
        @NonNull
        public C85706d f62617a;

        /* renamed from: b */
        @NonNull
        public C85706d f62618b;

        /* renamed from: c */
        @NonNull
        public C85706d f62619c;

        /* renamed from: d */
        @NonNull
        public C85706d f62620d;

        /* renamed from: e */
        @NonNull
        public InterfaceC85705c f62621e;

        /* renamed from: f */
        @NonNull
        public InterfaceC85705c f62622f;

        /* renamed from: g */
        @NonNull
        public InterfaceC85705c f62623g;

        /* renamed from: h */
        @NonNull
        public InterfaceC85705c f62624h;

        /* renamed from: i */
        @NonNull
        public C85708f f62625i;

        /* renamed from: j */
        @NonNull
        public C85708f f62626j;

        /* renamed from: k */
        @NonNull
        public C85708f f62627k;

        /* renamed from: l */
        @NonNull
        public C85708f f62628l;

        public b() {
            this.f62617a = C85709g.m269164b();
            this.f62618b = C85709g.m269164b();
            this.f62619c = C85709g.m269164b();
            this.f62620d = C85709g.m269164b();
            this.f62621e = new C85703a(0.0f);
            this.f62622f = new C85703a(0.0f);
            this.f62623g = new C85703a(0.0f);
            this.f62624h = new C85703a(0.0f);
            this.f62625i = C85709g.m269165c();
            this.f62626j = C85709g.m269165c();
            this.f62627k = C85709g.m269165c();
            this.f62628l = C85709g.m269165c();
        }

        /* renamed from: n */
        public static float m51358n(C85706d c85706d) {
            if (c85706d instanceof C85711i) {
                return ((C85711i) c85706d).f353548a;
            }
            if (c85706d instanceof C85707e) {
                return ((C85707e) c85706d).f353546a;
            }
            return -1.0f;
        }

        @NonNull
        /* renamed from: A */
        public b m51359A(float f14) {
            this.f62621e = new C85703a(f14);
            return this;
        }

        @NonNull
        /* renamed from: B */
        public b m51360B(@NonNull InterfaceC85705c interfaceC85705c) {
            this.f62621e = interfaceC85705c;
            return this;
        }

        @NonNull
        /* renamed from: C */
        public b m51361C(int i14, @NonNull InterfaceC85705c interfaceC85705c) {
            return m51362D(C85709g.m269163a(i14)).m51364F(interfaceC85705c);
        }

        @NonNull
        /* renamed from: D */
        public b m51362D(@NonNull C85706d c85706d) {
            this.f62618b = c85706d;
            float fM51358n = m51358n(c85706d);
            if (fM51358n != -1.0f) {
                m51363E(fM51358n);
            }
            return this;
        }

        @NonNull
        /* renamed from: E */
        public b m51363E(float f14) {
            this.f62622f = new C85703a(f14);
            return this;
        }

        @NonNull
        /* renamed from: F */
        public b m51364F(@NonNull InterfaceC85705c interfaceC85705c) {
            this.f62622f = interfaceC85705c;
            return this;
        }

        @NonNull
        /* renamed from: m */
        public C19006a m51365m() {
            return new C19006a(this);
        }

        @NonNull
        /* renamed from: o */
        public b m51366o(float f14) {
            return m51359A(f14).m51363E(f14).m51374w(f14).m51370s(f14);
        }

        @NonNull
        /* renamed from: p */
        public b m51367p(@NonNull InterfaceC85705c interfaceC85705c) {
            return m51360B(interfaceC85705c).m51364F(interfaceC85705c).m51375x(interfaceC85705c).m51371t(interfaceC85705c);
        }

        @NonNull
        /* renamed from: q */
        public b m51368q(int i14, @NonNull InterfaceC85705c interfaceC85705c) {
            return m51369r(C85709g.m269163a(i14)).m51371t(interfaceC85705c);
        }

        @NonNull
        /* renamed from: r */
        public b m51369r(@NonNull C85706d c85706d) {
            this.f62620d = c85706d;
            float fM51358n = m51358n(c85706d);
            if (fM51358n != -1.0f) {
                m51370s(fM51358n);
            }
            return this;
        }

        @NonNull
        /* renamed from: s */
        public b m51370s(float f14) {
            this.f62624h = new C85703a(f14);
            return this;
        }

        @NonNull
        /* renamed from: t */
        public b m51371t(@NonNull InterfaceC85705c interfaceC85705c) {
            this.f62624h = interfaceC85705c;
            return this;
        }

        @NonNull
        /* renamed from: u */
        public b m51372u(int i14, @NonNull InterfaceC85705c interfaceC85705c) {
            return m51373v(C85709g.m269163a(i14)).m51375x(interfaceC85705c);
        }

        @NonNull
        /* renamed from: v */
        public b m51373v(@NonNull C85706d c85706d) {
            this.f62619c = c85706d;
            float fM51358n = m51358n(c85706d);
            if (fM51358n != -1.0f) {
                m51374w(fM51358n);
            }
            return this;
        }

        @NonNull
        /* renamed from: w */
        public b m51374w(float f14) {
            this.f62623g = new C85703a(f14);
            return this;
        }

        @NonNull
        /* renamed from: x */
        public b m51375x(@NonNull InterfaceC85705c interfaceC85705c) {
            this.f62623g = interfaceC85705c;
            return this;
        }

        @NonNull
        /* renamed from: y */
        public b m51376y(int i14, @NonNull InterfaceC85705c interfaceC85705c) {
            return m51377z(C85709g.m269163a(i14)).m51360B(interfaceC85705c);
        }

        @NonNull
        /* renamed from: z */
        public b m51377z(@NonNull C85706d c85706d) {
            this.f62617a = c85706d;
            float fM51358n = m51358n(c85706d);
            if (fM51358n != -1.0f) {
                m51359A(fM51358n);
            }
            return this;
        }

        public b(@NonNull C19006a c19006a) {
            this.f62617a = C85709g.m269164b();
            this.f62618b = C85709g.m269164b();
            this.f62619c = C85709g.m269164b();
            this.f62620d = C85709g.m269164b();
            this.f62621e = new C85703a(0.0f);
            this.f62622f = new C85703a(0.0f);
            this.f62623g = new C85703a(0.0f);
            this.f62624h = new C85703a(0.0f);
            this.f62625i = C85709g.m269165c();
            this.f62626j = C85709g.m269165c();
            this.f62627k = C85709g.m269165c();
            this.f62628l = C85709g.m269165c();
            this.f62617a = c19006a.f62605a;
            this.f62618b = c19006a.f62606b;
            this.f62619c = c19006a.f62607c;
            this.f62620d = c19006a.f62608d;
            this.f62621e = c19006a.f62609e;
            this.f62622f = c19006a.f62610f;
            this.f62623g = c19006a.f62611g;
            this.f62624h = c19006a.f62612h;
            this.f62625i = c19006a.f62613i;
            this.f62626j = c19006a.f62614j;
            this.f62627k = c19006a.f62615k;
            this.f62628l = c19006a.f62616l;
        }
    }

    public C19006a() {
        this.f62605a = C85709g.m269164b();
        this.f62606b = C85709g.m269164b();
        this.f62607c = C85709g.m269164b();
        this.f62608d = C85709g.m269164b();
        this.f62609e = new C85703a(0.0f);
        this.f62610f = new C85703a(0.0f);
        this.f62611g = new C85703a(0.0f);
        this.f62612h = new C85703a(0.0f);
        this.f62613i = C85709g.m269165c();
        this.f62614j = C85709g.m269165c();
        this.f62615k = C85709g.m269165c();
        this.f62616l = C85709g.m269165c();
    }
}
