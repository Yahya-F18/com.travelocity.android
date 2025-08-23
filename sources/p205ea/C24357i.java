package p205ea;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.collection.C1789y;
import ba.C6259b;
import ba.C6260c;
import ba.C6261d;
import ca.C7780a;
import ca.C7781b;
import ca.C7790k;
import com.airbnb.lottie.C8619h;
import com.airbnb.lottie.InterfaceC8626k0;
import com.airbnb.lottie.LottieDrawable;
import com.expedia.bookings.data.SuggestionResultType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p174da.C21404p;
import p315ia.C33944h;
import p341ja.C36310c;
import p732x9.C81831d;
import p769y9.AbstractC85093a;
import p769y9.C85107o;
import p769y9.C85109q;

/* compiled from: TextLayer.java */
/* renamed from: ea.i */
/* loaded from: classes12.dex */
public class C24357i extends AbstractC24350b {

    /* renamed from: D */
    public final StringBuilder f86605D;

    /* renamed from: E */
    public final RectF f86606E;

    /* renamed from: F */
    public final Matrix f86607F;

    /* renamed from: G */
    public final Paint f86608G;

    /* renamed from: H */
    public final Paint f86609H;

    /* renamed from: I */
    public final Map<C6261d, List<C81831d>> f86610I;

    /* renamed from: J */
    public final C1789y<String> f86611J;

    /* renamed from: K */
    public final List<d> f86612K;

    /* renamed from: L */
    public final C85107o f86613L;

    /* renamed from: M */
    public final LottieDrawable f86614M;

    /* renamed from: N */
    public final C8619h f86615N;

    /* renamed from: O */
    public AbstractC85093a<Integer, Integer> f86616O;

    /* renamed from: P */
    public AbstractC85093a<Integer, Integer> f86617P;

    /* renamed from: Q */
    public AbstractC85093a<Integer, Integer> f86618Q;

    /* renamed from: R */
    public AbstractC85093a<Integer, Integer> f86619R;

    /* renamed from: S */
    public AbstractC85093a<Float, Float> f86620S;

    /* renamed from: T */
    public AbstractC85093a<Float, Float> f86621T;

    /* renamed from: U */
    public AbstractC85093a<Float, Float> f86622U;

    /* renamed from: V */
    public AbstractC85093a<Float, Float> f86623V;

    /* renamed from: W */
    public AbstractC85093a<Float, Float> f86624W;

    /* renamed from: X */
    public AbstractC85093a<Typeface, Typeface> f86625X;

    /* compiled from: TextLayer.java */
    /* renamed from: ea.i$a */
    public class a extends Paint {
        public a(int i14) {
            super(i14);
            setStyle(Paint.Style.FILL);
        }
    }

    /* compiled from: TextLayer.java */
    /* renamed from: ea.i$b */
    public class b extends Paint {
        public b(int i14) {
            super(i14);
            setStyle(Paint.Style.STROKE);
        }
    }

    /* compiled from: TextLayer.java */
    /* renamed from: ea.i$c */
    public static /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f86628a;

        static {
            int[] iArr = new int[C6259b.a.values().length];
            f86628a = iArr;
            try {
                iArr[C6259b.a.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86628a[C6259b.a.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86628a[C6259b.a.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C24357i(LottieDrawable lottieDrawable, C24353e c24353e) {
        C7781b c7781b;
        C7781b c7781b2;
        C7780a c7780a;
        C7780a c7780a2;
        super(lottieDrawable, c24353e);
        this.f86605D = new StringBuilder(2);
        this.f86606E = new RectF();
        this.f86607F = new Matrix();
        this.f86608G = new a(1);
        this.f86609H = new b(1);
        this.f86610I = new HashMap();
        this.f86611J = new C1789y<>();
        this.f86612K = new ArrayList();
        this.f86614M = lottieDrawable;
        this.f86615N = c24353e.m71993b();
        C85107o c85107oMo32148i = c24353e.m72010s().mo32148i();
        this.f86613L = c85107oMo32148i;
        c85107oMo32148i.m267545a(this);
        m71973i(c85107oMo32148i);
        C7790k c7790kM72011t = c24353e.m72011t();
        if (c7790kM72011t != null && (c7780a2 = c7790kM72011t.f39940a) != null) {
            AbstractC85093a<Integer, Integer> abstractC85093aMo32148i = c7780a2.mo32148i();
            this.f86616O = abstractC85093aMo32148i;
            abstractC85093aMo32148i.m267545a(this);
            m71973i(this.f86616O);
        }
        if (c7790kM72011t != null && (c7780a = c7790kM72011t.f39941b) != null) {
            AbstractC85093a<Integer, Integer> abstractC85093aMo32148i2 = c7780a.mo32148i();
            this.f86618Q = abstractC85093aMo32148i2;
            abstractC85093aMo32148i2.m267545a(this);
            m71973i(this.f86618Q);
        }
        if (c7790kM72011t != null && (c7781b2 = c7790kM72011t.f39942c) != null) {
            AbstractC85093a<Float, Float> abstractC85093aMo32148i3 = c7781b2.mo32148i();
            this.f86620S = abstractC85093aMo32148i3;
            abstractC85093aMo32148i3.m267545a(this);
            m71973i(this.f86620S);
        }
        if (c7790kM72011t == null || (c7781b = c7790kM72011t.f39943d) == null) {
            return;
        }
        AbstractC85093a<Float, Float> abstractC85093aMo32148i4 = c7781b.mo32148i();
        this.f86622U = abstractC85093aMo32148i4;
        abstractC85093aMo32148i4.m267545a(this);
        m71973i(this.f86622U);
    }

    /* renamed from: N */
    public final String m72019N(String str, int i14) {
        int iCodePointAt = str.codePointAt(i14);
        int iCharCount = Character.charCount(iCodePointAt) + i14;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!m72033b0(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j14 = iCodePointAt;
        if (this.f86611J.m6283d(j14)) {
            return this.f86611J.m6284e(j14);
        }
        this.f86605D.setLength(0);
        while (i14 < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i14);
            this.f86605D.appendCodePoint(iCodePointAt3);
            i14 += Character.charCount(iCodePointAt3);
        }
        String string = this.f86605D.toString();
        this.f86611J.m6288i(j14, string);
        return string;
    }

    /* renamed from: O */
    public final void m72020O(C6259b c6259b, Matrix matrix) {
        AbstractC85093a<Integer, Integer> abstractC85093a = this.f86617P;
        if (abstractC85093a != null) {
            this.f86608G.setColor(abstractC85093a.mo267552h().intValue());
        } else {
            AbstractC85093a<Integer, Integer> abstractC85093a2 = this.f86616O;
            if (abstractC85093a2 != null) {
                this.f86608G.setColor(abstractC85093a2.mo267552h().intValue());
            } else {
                this.f86608G.setColor(c6259b.f32541h);
            }
        }
        AbstractC85093a<Integer, Integer> abstractC85093a3 = this.f86619R;
        if (abstractC85093a3 != null) {
            this.f86609H.setColor(abstractC85093a3.mo267552h().intValue());
        } else {
            AbstractC85093a<Integer, Integer> abstractC85093a4 = this.f86618Q;
            if (abstractC85093a4 != null) {
                this.f86609H.setColor(abstractC85093a4.mo267552h().intValue());
            } else {
                this.f86609H.setColor(c6259b.f32542i);
            }
        }
        int iIntValue = ((this.f86540x.m267607h() == null ? 100 : this.f86540x.m267607h().mo267552h().intValue()) * SuggestionResultType.REGION) / 100;
        this.f86608G.setAlpha(iIntValue);
        this.f86609H.setAlpha(iIntValue);
        AbstractC85093a<Float, Float> abstractC85093a5 = this.f86621T;
        if (abstractC85093a5 != null) {
            this.f86609H.setStrokeWidth(abstractC85093a5.mo267552h().floatValue());
            return;
        }
        AbstractC85093a<Float, Float> abstractC85093a6 = this.f86620S;
        if (abstractC85093a6 != null) {
            this.f86609H.setStrokeWidth(abstractC85093a6.mo267552h().floatValue());
        } else {
            this.f86609H.setStrokeWidth(c6259b.f32543j * C33944h.m101008e());
        }
    }

    /* renamed from: P */
    public final void m72021P(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    /* renamed from: Q */
    public final void m72022Q(C6261d c6261d, float f14, C6259b c6259b, Canvas canvas) {
        List<C81831d> listM72030Y = m72030Y(c6261d);
        for (int i14 = 0; i14 < listM72030Y.size(); i14++) {
            Path path = listM72030Y.get(i14).getPath();
            path.computeBounds(this.f86606E, false);
            this.f86607F.reset();
            this.f86607F.preTranslate(0.0f, (-c6259b.f32540g) * C33944h.m101008e());
            this.f86607F.preScale(f14, f14);
            path.transform(this.f86607F);
            if (c6259b.f32544k) {
                m72025T(path, this.f86608G, canvas);
                m72025T(path, this.f86609H, canvas);
            } else {
                m72025T(path, this.f86609H, canvas);
                m72025T(path, this.f86608G, canvas);
            }
        }
    }

    /* renamed from: R */
    public final void m72023R(String str, C6259b c6259b, Canvas canvas) {
        if (c6259b.f32544k) {
            m72021P(str, this.f86608G, canvas);
            m72021P(str, this.f86609H, canvas);
        } else {
            m72021P(str, this.f86609H, canvas);
            m72021P(str, this.f86608G, canvas);
        }
    }

    /* renamed from: S */
    public final void m72024S(String str, C6259b c6259b, Canvas canvas, float f14) {
        int length = 0;
        while (length < str.length()) {
            String strM72019N = m72019N(str, length);
            length += strM72019N.length();
            m72023R(strM72019N, c6259b, canvas);
            canvas.translate(this.f86608G.measureText(strM72019N) + f14, 0.0f);
        }
    }

    /* renamed from: T */
    public final void m72025T(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    /* renamed from: U */
    public final void m72026U(String str, C6259b c6259b, C6260c c6260c, Canvas canvas, float f14, float f15, float f16) {
        for (int i14 = 0; i14 < str.length(); i14++) {
            C6261d c6261dM5994g = this.f86615N.m34849c().m5994g(C6261d.m27522c(str.charAt(i14), c6260c.m27517a(), c6260c.m27519c()));
            if (c6261dM5994g != null) {
                m72022Q(c6261dM5994g, f15, c6259b, canvas);
                canvas.translate((((float) c6261dM5994g.m27524b()) * f15 * C33944h.m101008e()) + f16, 0.0f);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0082  */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m72027V(ba.C6259b r13, ba.C6260c r14, android.graphics.Canvas r15) {
        /*
            r12 = this;
            android.graphics.Typeface r0 = r12.m72032a0(r14)
            if (r0 != 0) goto L8
            goto Lc6
        L8:
            java.lang.String r1 = r13.f32534a
            com.airbnb.lottie.LottieDrawable r2 = r12.f86614M
            r2.m34792W()
            android.graphics.Paint r2 = r12.f86608G
            r2.setTypeface(r0)
            y9.a<java.lang.Float, java.lang.Float> r0 = r12.f86624W
            if (r0 == 0) goto L23
            java.lang.Object r0 = r0.mo267552h()
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            goto L25
        L23:
            float r0 = r13.f32536c
        L25:
            android.graphics.Paint r2 = r12.f86608G
            float r3 = p315ia.C33944h.m101008e()
            float r3 = r3 * r0
            r2.setTextSize(r3)
            android.graphics.Paint r2 = r12.f86609H
            android.graphics.Paint r3 = r12.f86608G
            android.graphics.Typeface r3 = r3.getTypeface()
            r2.setTypeface(r3)
            android.graphics.Paint r2 = r12.f86609H
            android.graphics.Paint r3 = r12.f86608G
            float r3 = r3.getTextSize()
            r2.setTextSize(r3)
            int r2 = r13.f32538e
            float r2 = (float) r2
            r3 = 1092616192(0x41200000, float:10.0)
            float r2 = r2 / r3
            y9.a<java.lang.Float, java.lang.Float> r3 = r12.f86623V
            if (r3 == 0) goto L5b
            java.lang.Object r3 = r3.mo267552h()
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
        L59:
            float r2 = r2 + r3
            goto L6a
        L5b:
            y9.a<java.lang.Float, java.lang.Float> r3 = r12.f86622U
            if (r3 == 0) goto L6a
            java.lang.Object r3 = r3.mo267552h()
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            goto L59
        L6a:
            float r3 = p315ia.C33944h.m101008e()
            float r2 = r2 * r3
            float r2 = r2 * r0
            r0 = 1120403456(0x42c80000, float:100.0)
            float r8 = r2 / r0
            java.util.List r0 = r12.m72031Z(r1)
            int r1 = r0.size()
            r2 = 0
            r3 = -1
            r11 = r2
            r10 = r3
        L80:
            if (r11 >= r1) goto Lc6
            java.lang.Object r3 = r0.get(r11)
            r4 = r3
            java.lang.String r4 = (java.lang.String) r4
            android.graphics.PointF r3 = r13.f32546m
            if (r3 != 0) goto L90
            r3 = 0
        L8e:
            r5 = r3
            goto L93
        L90:
            float r3 = r3.x
            goto L8e
        L93:
            r7 = 0
            r9 = 0
            r3 = r12
            r6 = r14
            java.util.List r12 = r3.m72035d0(r4, r5, r6, r7, r8, r9)
            r14 = r2
        L9c:
            int r4 = r12.size()
            if (r14 >= r4) goto Lc1
            java.lang.Object r4 = r12.get(r14)
            ea.i$d r4 = (p205ea.C24357i.d) r4
            int r10 = r10 + 1
            r15.save()
            float r5 = p205ea.C24357i.d.m72036a(r4)
            r3.m72034c0(r15, r13, r10, r5)
            java.lang.String r4 = p205ea.C24357i.d.m72037b(r4)
            r3.m72024S(r4, r13, r15, r8)
            r15.restore()
            int r14 = r14 + 1
            goto L9c
        Lc1:
            int r11 = r11 + 1
            r12 = r3
            r14 = r6
            goto L80
        Lc6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p205ea.C24357i.m72027V(ba.b, ba.c, android.graphics.Canvas):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /* renamed from: W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m72028W(ba.C6259b r17, android.graphics.Matrix r18, ba.C6260c r19, android.graphics.Canvas r20) {
        /*
            r16 = this;
            r0 = r16
            r7 = r17
            y9.a<java.lang.Float, java.lang.Float> r1 = r0.f86624W
            if (r1 == 0) goto L13
            java.lang.Object r1 = r1.mo267552h()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            goto L15
        L13:
            float r1 = r7.f32536c
        L15:
            r2 = 1120403456(0x42c80000, float:100.0)
            float r4 = r1 / r2
            float r8 = p315ia.C33944h.m101010g(r18)
            java.lang.String r1 = r7.f32534a
            java.util.List r9 = r0.m72031Z(r1)
            int r10 = r9.size()
            int r1 = r7.f32538e
            float r1 = (float) r1
            r2 = 1092616192(0x41200000, float:10.0)
            float r1 = r1 / r2
            y9.a<java.lang.Float, java.lang.Float> r2 = r0.f86623V
            if (r2 == 0) goto L3e
            java.lang.Object r2 = r2.mo267552h()
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
        L3b:
            float r1 = r1 + r2
        L3c:
            r5 = r1
            goto L4d
        L3e:
            y9.a<java.lang.Float, java.lang.Float> r2 = r0.f86622U
            if (r2 == 0) goto L3c
            java.lang.Object r2 = r2.mo267552h()
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            goto L3b
        L4d:
            r11 = 0
            r1 = -1
            r12 = r1
            r13 = r11
        L51:
            if (r13 >= r10) goto La7
            java.lang.Object r1 = r9.get(r13)
            java.lang.String r1 = (java.lang.String) r1
            android.graphics.PointF r2 = r7.f32546m
            if (r2 != 0) goto L5f
            r2 = 0
            goto L61
        L5f:
            float r2 = r2.x
        L61:
            r6 = 1
            r3 = r19
            java.util.List r14 = r0.m72035d0(r1, r2, r3, r4, r5, r6)
            r15 = r11
        L69:
            int r1 = r14.size()
            if (r15 >= r1) goto L9d
            java.lang.Object r1 = r14.get(r15)
            ea.i$d r1 = (p205ea.C24357i.d) r1
            int r12 = r12 + 1
            r20.save()
            float r2 = p205ea.C24357i.d.m72036a(r1)
            r3 = r20
            r0.m72034c0(r3, r7, r12, r2)
            java.lang.String r1 = p205ea.C24357i.d.m72037b(r1)
            r6 = r4
            r2 = r7
            r4 = r3
            r7 = r5
            r5 = r8
            r3 = r19
            r0.m72026U(r1, r2, r3, r4, r5, r6, r7)
            r4 = r6
            r20.restore()
            int r15 = r15 + 1
            r0 = r16
            r5 = r7
            r7 = r17
            goto L69
        L9d:
            r7 = r5
            r5 = r8
            int r13 = r13 + 1
            r0 = r16
            r5 = r7
            r7 = r17
            goto L51
        La7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p205ea.C24357i.m72028W(ba.b, android.graphics.Matrix, ba.c, android.graphics.Canvas):void");
    }

    /* renamed from: X */
    public final d m72029X(int i14) {
        for (int size = this.f86612K.size(); size < i14; size++) {
            this.f86612K.add(new d(null));
        }
        return this.f86612K.get(i14 - 1);
    }

    /* renamed from: Y */
    public final List<C81831d> m72030Y(C6261d c6261d) {
        if (this.f86610I.containsKey(c6261d)) {
            return this.f86610I.get(c6261d);
        }
        List<C21404p> listM27523a = c6261d.m27523a();
        int size = listM27523a.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i14 = 0; i14 < size; i14++) {
            arrayList.add(new C81831d(this.f86614M, this, listM27523a.get(i14), this.f86615N));
        }
        this.f86610I.put(c6261d, arrayList);
        return arrayList;
    }

    /* renamed from: Z */
    public final List<String> m72031Z(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
    }

    @Override // p205ea.AbstractC24350b, ba.InterfaceC6263f
    /* renamed from: a */
    public <T> void mo27534a(T t14, C36310c<T> c36310c) {
        super.mo27534a(t14, c36310c);
        if (t14 == InterfaceC8626k0.f43677a) {
            AbstractC85093a<Integer, Integer> abstractC85093a = this.f86617P;
            if (abstractC85093a != null) {
                m71962F(abstractC85093a);
            }
            if (c36310c == null) {
                this.f86617P = null;
                return;
            }
            C85109q c85109q = new C85109q(c36310c);
            this.f86617P = c85109q;
            c85109q.m267545a(this);
            m71973i(this.f86617P);
            return;
        }
        if (t14 == InterfaceC8626k0.f43678b) {
            AbstractC85093a<Integer, Integer> abstractC85093a2 = this.f86619R;
            if (abstractC85093a2 != null) {
                m71962F(abstractC85093a2);
            }
            if (c36310c == null) {
                this.f86619R = null;
                return;
            }
            C85109q c85109q2 = new C85109q(c36310c);
            this.f86619R = c85109q2;
            c85109q2.m267545a(this);
            m71973i(this.f86619R);
            return;
        }
        if (t14 == InterfaceC8626k0.f43695s) {
            AbstractC85093a<Float, Float> abstractC85093a3 = this.f86621T;
            if (abstractC85093a3 != null) {
                m71962F(abstractC85093a3);
            }
            if (c36310c == null) {
                this.f86621T = null;
                return;
            }
            C85109q c85109q3 = new C85109q(c36310c);
            this.f86621T = c85109q3;
            c85109q3.m267545a(this);
            m71973i(this.f86621T);
            return;
        }
        if (t14 == InterfaceC8626k0.f43696t) {
            AbstractC85093a<Float, Float> abstractC85093a4 = this.f86623V;
            if (abstractC85093a4 != null) {
                m71962F(abstractC85093a4);
            }
            if (c36310c == null) {
                this.f86623V = null;
                return;
            }
            C85109q c85109q4 = new C85109q(c36310c);
            this.f86623V = c85109q4;
            c85109q4.m267545a(this);
            m71973i(this.f86623V);
            return;
        }
        if (t14 == InterfaceC8626k0.f43667F) {
            AbstractC85093a<Float, Float> abstractC85093a5 = this.f86624W;
            if (abstractC85093a5 != null) {
                m71962F(abstractC85093a5);
            }
            if (c36310c == null) {
                this.f86624W = null;
                return;
            }
            C85109q c85109q5 = new C85109q(c36310c);
            this.f86624W = c85109q5;
            c85109q5.m267545a(this);
            m71973i(this.f86624W);
            return;
        }
        if (t14 != InterfaceC8626k0.f43674M) {
            if (t14 == InterfaceC8626k0.f43676O) {
                this.f86613L.m267598q(c36310c);
                return;
            }
            return;
        }
        AbstractC85093a<Typeface, Typeface> abstractC85093a6 = this.f86625X;
        if (abstractC85093a6 != null) {
            m71962F(abstractC85093a6);
        }
        if (c36310c == null) {
            this.f86625X = null;
            return;
        }
        C85109q c85109q6 = new C85109q(c36310c);
        this.f86625X = c85109q6;
        c85109q6.m267545a(this);
        m71973i(this.f86625X);
    }

    /* renamed from: a0 */
    public final Typeface m72032a0(C6260c c6260c) {
        Typeface typefaceMo267552h;
        AbstractC85093a<Typeface, Typeface> abstractC85093a = this.f86625X;
        if (abstractC85093a != null && (typefaceMo267552h = abstractC85093a.mo267552h()) != null) {
            return typefaceMo267552h;
        }
        Typeface typefaceM34793X = this.f86614M.m34793X(c6260c);
        return typefaceM34793X != null ? typefaceM34793X : c6260c.m27520d();
    }

    /* renamed from: b0 */
    public final boolean m72033b0(int i14) {
        return Character.getType(i14) == 16 || Character.getType(i14) == 27 || Character.getType(i14) == 6 || Character.getType(i14) == 28 || Character.getType(i14) == 8 || Character.getType(i14) == 19;
    }

    @Override // p205ea.AbstractC24350b, p732x9.InterfaceC81832e
    /* renamed from: c */
    public void mo71970c(RectF rectF, Matrix matrix, boolean z14) {
        super.mo71970c(rectF, matrix, z14);
        rectF.set(0.0f, 0.0f, this.f86615N.m34848b().width(), this.f86615N.m34848b().height());
    }

    /* renamed from: c0 */
    public final void m72034c0(Canvas canvas, C6259b c6259b, int i14, float f14) {
        PointF pointF = c6259b.f32545l;
        PointF pointF2 = c6259b.f32546m;
        float fM101008e = C33944h.m101008e();
        float f15 = (i14 * c6259b.f32539f * fM101008e) + (pointF == null ? 0.0f : (c6259b.f32539f * fM101008e) + pointF.y);
        float f16 = pointF == null ? 0.0f : pointF.x;
        float f17 = pointF2 != null ? pointF2.x : 0.0f;
        int i15 = c.f86628a[c6259b.f32537d.ordinal()];
        if (i15 == 1) {
            canvas.translate(f16, f15);
        } else if (i15 == 2) {
            canvas.translate((f16 + f17) - f14, f15);
        } else {
            if (i15 != 3) {
                return;
            }
            canvas.translate((f16 + (f17 / 2.0f)) - (f14 / 2.0f), f15);
        }
    }

    /* renamed from: d0 */
    public final List<d> m72035d0(String str, float f14, C6260c c6260c, float f15, float f16, boolean z14) {
        float fMeasureText;
        int i14 = 0;
        int i15 = 0;
        boolean z15 = false;
        int i16 = 0;
        float f17 = 0.0f;
        float f18 = 0.0f;
        float f19 = 0.0f;
        for (int i17 = 0; i17 < str.length(); i17++) {
            char cCharAt = str.charAt(i17);
            if (z14) {
                C6261d c6261dM5994g = this.f86615N.m34849c().m5994g(C6261d.m27522c(cCharAt, c6260c.m27517a(), c6260c.m27519c()));
                if (c6261dM5994g != null) {
                    fMeasureText = ((float) c6261dM5994g.m27524b()) * f15 * C33944h.m101008e();
                }
            } else {
                fMeasureText = this.f86608G.measureText(str.substring(i17, i17 + 1));
            }
            float f24 = fMeasureText + f16;
            if (cCharAt == ' ') {
                z15 = true;
                f19 = f24;
            } else if (z15) {
                z15 = false;
                i16 = i17;
                f18 = f24;
            } else {
                f18 += f24;
            }
            f17 += f24;
            if (f14 > 0.0f && f17 >= f14 && cCharAt != ' ') {
                i14++;
                d dVarM72029X = m72029X(i14);
                if (i16 == i15) {
                    dVarM72029X.m72038c(str.substring(i15, i17).trim(), (f17 - f24) - ((r9.length() - r7.length()) * f19));
                    i15 = i17;
                    i16 = i15;
                    f17 = f24;
                    f18 = f17;
                } else {
                    dVarM72029X.m72038c(str.substring(i15, i16 - 1).trim(), ((f17 - f18) - ((r7.length() - r13.length()) * f19)) - f19);
                    f17 = f18;
                    i15 = i16;
                }
            }
        }
        if (f17 > 0.0f) {
            i14++;
            m72029X(i14).m72038c(str.substring(i15), f17);
        }
        return this.f86612K.subList(0, i14);
    }

    @Override // p205ea.AbstractC24350b
    /* renamed from: t */
    public void mo71984t(Canvas canvas, Matrix matrix, int i14) {
        C6259b c6259bMo267552h = this.f86613L.mo267552h();
        C6260c c6260c = this.f86615N.m34853g().get(c6259bMo267552h.f32535b);
        if (c6260c == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        m72020O(c6259bMo267552h, matrix);
        if (this.f86614M.m34782M0()) {
            m72028W(c6259bMo267552h, matrix, c6260c, canvas);
        } else {
            m72027V(c6259bMo267552h, c6260c, canvas);
        }
        canvas.restore();
    }

    /* compiled from: TextLayer.java */
    /* renamed from: ea.i$d */
    public static class d {

        /* renamed from: a */
        public String f86629a;

        /* renamed from: b */
        public float f86630b;

        public d() {
            this.f86629a = "";
            this.f86630b = 0.0f;
        }

        /* renamed from: c */
        public void m72038c(String str, float f14) {
            this.f86629a = str;
            this.f86630b = f14;
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }
}
