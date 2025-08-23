package nj3;

import ak3.C1276u;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import bj3.EnumC6663n;
import ij3.AbstractC34818g;
import ij3.AbstractC34823l;
import ij3.C34817f;
import ij3.EnumC34819h;
import java.io.IOException;
import java.util.Arrays;
import sj3.AbstractC68909e;
import vj3.AbstractC77868f;
import vj3.C77863a;
import vj3.C77874l;
import vj3.C77881s;
import zj3.EnumC87919f;

/* compiled from: JsonNodeDeserializer.java */
/* renamed from: nj3.f */
/* loaded from: classes10.dex */
public abstract class AbstractC55322f<T extends AbstractC34823l> extends AbstractC55315b0<T> {

    /* renamed from: h */
    public final Boolean f219031h;

    /* compiled from: JsonNodeDeserializer.java */
    /* renamed from: nj3.f$a */
    public static final class a {

        /* renamed from: a */
        public AbstractC77868f[] f219032a;

        /* renamed from: b */
        public int f219033b;

        /* renamed from: c */
        public int f219034c;

        /* renamed from: a */
        public AbstractC77868f m172219a() {
            int i14 = this.f219033b;
            if (i14 == 0) {
                return null;
            }
            AbstractC77868f[] abstractC77868fArr = this.f219032a;
            int i15 = i14 - 1;
            this.f219033b = i15;
            return abstractC77868fArr[i15];
        }

        /* renamed from: b */
        public void m172220b(AbstractC77868f abstractC77868f) {
            int i14 = this.f219033b;
            int i15 = this.f219034c;
            if (i14 < i15) {
                AbstractC77868f[] abstractC77868fArr = this.f219032a;
                this.f219033b = i14 + 1;
                abstractC77868fArr[i14] = abstractC77868f;
                return;
            }
            if (this.f219032a == null) {
                this.f219034c = 10;
                this.f219032a = new AbstractC77868f[10];
            } else {
                int iMin = i15 + Math.min(4000, Math.max(20, i15 >> 1));
                this.f219034c = iMin;
                this.f219032a = (AbstractC77868f[]) Arrays.copyOf(this.f219032a, iMin);
            }
            AbstractC77868f[] abstractC77868fArr2 = this.f219032a;
            int i16 = this.f219033b;
            this.f219033b = i16 + 1;
            abstractC77868fArr2[i16] = abstractC77868f;
        }
    }

    public AbstractC55322f(Class<T> cls, Boolean bool) {
        super((Class<?>) cls);
        this.f219031h = bool;
    }

    /* renamed from: A0 */
    public final AbstractC34823l m172209A0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, C77874l c77874l) throws IOException {
        int iM103976V = abstractC34818g.m103976V();
        AbstractC6657h.b bVarMo4119c0 = (AbstractC55315b0.f219013f & iM103976V) != 0 ? EnumC34819h.USE_BIG_INTEGER_FOR_INTS.m104017i(iM103976V) ? AbstractC6657h.b.BIG_INTEGER : EnumC34819h.USE_LONG_FOR_INTS.m104017i(iM103976V) ? AbstractC6657h.b.LONG : abstractC6657h.mo4119c0() : abstractC6657h.mo4119c0();
        return bVarMo4119c0 == AbstractC6657h.b.INT ? c77874l.m244829g(abstractC6657h.mo4111Y()) : bVarMo4119c0 == AbstractC6657h.b.LONG ? c77874l.m244830h(abstractC6657h.mo4113Z()) : c77874l.m244832j(abstractC6657h.mo4126l());
    }

    /* renamed from: B0 */
    public void m172210B0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, C77874l c77874l, String str, C77881s c77881s, AbstractC34823l abstractC34823l, AbstractC34823l abstractC34823l2) throws IOException {
        if (abstractC34818g.m104002t0(EnumC34819h.FAIL_ON_READING_DUP_TREE_KEY)) {
            abstractC34818g.m103949H0(AbstractC34823l.class, "Duplicate field '%s' for `ObjectNode`: not allowed when `DeserializationFeature.FAIL_ON_READING_DUP_TREE_KEY` enabled", str);
        }
        if (abstractC34818g.m104000s0(EnumC6663n.DUPLICATE_PROPERTIES)) {
            if (abstractC34823l.mo104075w()) {
                ((C77863a) abstractC34823l).m244805G(abstractC34823l2);
                c77881s.m244848H(str, abstractC34823l);
            } else {
                C77863a c77863aM244823a = c77874l.m244823a();
                c77863aM244823a.m244805G(abstractC34823l);
                c77863aM244823a.m244805G(abstractC34823l2);
                c77881s.m244848H(str, c77863aM244823a);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    /* renamed from: C0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final ij3.AbstractC34823l m172211C0(bj3.AbstractC6657h r8, ij3.AbstractC34818g r9, vj3.C77881s r10, nj3.AbstractC55322f.a r11) throws java.io.IOException {
        /*
            r7 = this;
            boolean r0 = r8.mo28930g1()
            if (r0 == 0) goto Lb
            java.lang.String r0 = r8.mo4125i1()
            goto L1e
        Lb:
            bj3.j r0 = bj3.EnumC6659j.FIELD_NAME
            boolean r0 = r8.mo28923b1(r0)
            if (r0 != 0) goto L1a
            java.lang.Object r7 = r7.deserialize(r8, r9)
            ij3.l r7 = (ij3.AbstractC34823l) r7
            return r7
        L1a:
            java.lang.String r0 = r8.mo4122f()
        L1e:
            vj3.l r4 = r9.m103979X()
        L22:
            if (r0 == 0) goto Lba
            bj3.j r1 = r8.mo4128l1()
            ij3.l r2 = r10.mo104073u(r0)
            if (r2 == 0) goto L48
            boolean r3 = r2 instanceof vj3.C77881s
            if (r3 == 0) goto L4c
            bj3.j r3 = bj3.EnumC6659j.START_OBJECT
            if (r1 != r3) goto L48
            r1 = r2
            vj3.s r1 = (vj3.C77881s) r1
            ij3.l r1 = r7.m172211C0(r8, r9, r1, r11)
            if (r1 == r2) goto L42
            r10.m244849J(r0, r1)
        L42:
            r1 = r7
            r2 = r8
            r3 = r9
            r5 = r11
            goto Lb0
        L48:
            r2 = r8
            r3 = r9
            r5 = r11
            goto L5f
        L4c:
            boolean r3 = r2 instanceof vj3.C77863a
            if (r3 == 0) goto L48
            bj3.j r3 = bj3.EnumC6659j.START_ARRAY
            if (r1 != r3) goto L48
            r6 = r2
            vj3.a r6 = (vj3.C77863a) r6
            r1 = r7
            r2 = r8
            r3 = r9
            r5 = r11
            r1.m172213u0(r2, r3, r4, r5, r6)
            goto Lb0
        L5f:
            if (r1 != 0) goto L63
            bj3.j r1 = bj3.EnumC6659j.NOT_AVAILABLE
        L63:
            int r8 = r1.m28959i()
            r9 = 1
            if (r8 == r9) goto La4
            r11 = 3
            if (r8 == r11) goto L9a
            r11 = 6
            if (r8 == r11) goto L91
            r11 = 7
            if (r8 == r11) goto L8c
            switch(r8) {
                case 9: goto L87;
                case 10: goto L81;
                case 11: goto L7c;
                default: goto L76;
            }
        L76:
            ij3.l r8 = r7.m172215w0(r2, r3)
        L7a:
            r1 = r7
            goto Lad
        L7c:
            vj3.q r8 = r4.m244826d()
            goto L7a
        L81:
            r8 = 0
            vj3.e r8 = r4.m244825c(r8)
            goto L7a
        L87:
            vj3.e r8 = r4.m244825c(r9)
            goto L7a
        L8c:
            ij3.l r8 = r7.m172209A0(r2, r3, r4)
            goto L7a
        L91:
            java.lang.String r8 = r2.mo4132q0()
            vj3.u r8 = r4.m244836o(r8)
            goto L7a
        L9a:
            vj3.a r6 = r4.m244823a()
            r1 = r7
            vj3.f r8 = r1.m172213u0(r2, r3, r4, r5, r6)
            goto Lad
        La4:
            r1 = r7
            vj3.s r6 = r4.m244833l()
            vj3.f r8 = r1.m172213u0(r2, r3, r4, r5, r6)
        Lad:
            r10.m244849J(r0, r8)
        Lb0:
            java.lang.String r0 = r2.mo4125i1()
            r7 = r1
            r8 = r2
            r9 = r3
            r11 = r5
            goto L22
        Lba:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: nj3.AbstractC55322f.m172211C0(bj3.h, ij3.g, vj3.s, nj3.f$a):ij3.l");
    }

    @Override // nj3.AbstractC55315b0, ij3.AbstractC34822k
    public Object deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
        return abstractC68909e.mo215294c(abstractC6657h, abstractC34818g);
    }

    @Override // ij3.AbstractC34822k
    public boolean isCachable() {
        return true;
    }

    @Override // ij3.AbstractC34822k
    public EnumC87919f logicalType() {
        return EnumC87919f.Untyped;
    }

    @Override // ij3.AbstractC34822k
    public Boolean supportsUpdate(C34817f c34817f) {
        return this.f219031h;
    }

    /* renamed from: t0 */
    public final AbstractC34823l m172212t0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        C77874l c77874lM103979X = abstractC34818g.m103979X();
        int iMo28931h = abstractC6657h.mo28931h();
        if (iMo28931h == 2) {
            return c77874lM103979X.m244833l();
        }
        switch (iMo28931h) {
            case 6:
                return c77874lM103979X.m244836o(abstractC6657h.mo4132q0());
            case 7:
                return m172209A0(abstractC6657h, abstractC34818g, c77874lM103979X);
            case 8:
                return m172217y0(abstractC6657h, abstractC34818g, c77874lM103979X);
            case 9:
                return c77874lM103979X.m244825c(true);
            case 10:
                return c77874lM103979X.m244825c(false);
            case 11:
                return c77874lM103979X.m244826d();
            case 12:
                return m172216x0(abstractC6657h, abstractC34818g);
            default:
                return (AbstractC34823l) abstractC34818g.m103990i0(handledType(), abstractC6657h);
        }
    }

    /* renamed from: u0 */
    public final AbstractC77868f<?> m172213u0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, C77874l c77874l, a aVar, AbstractC77868f<?> abstractC77868f) throws IOException {
        AbstractC34823l abstractC34823lM244836o;
        C77874l c77874l2 = c77874l;
        int iM103976V = abstractC34818g.m103976V() & AbstractC55315b0.f219013f;
        AbstractC77868f<?> abstractC77868fM244833l = abstractC77868f;
        do {
            if (abstractC77868fM244833l instanceof C77881s) {
                AbstractC77868f<?> abstractC77868f2 = abstractC77868fM244833l;
                C77881s c77881s = (C77881s) abstractC77868fM244833l;
                String strMo4125i1 = abstractC6657h.mo4125i1();
                while (strMo4125i1 != null) {
                    EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
                    if (enumC6659jMo4128l1 == null) {
                        enumC6659jMo4128l1 = EnumC6659j.NOT_AVAILABLE;
                    }
                    int iM28959i = enumC6659jMo4128l1.m28959i();
                    if (iM28959i == 1) {
                        C77881s c77881sM244833l = c77874l.m244833l();
                        AbstractC34823l abstractC34823lM244848H = c77881s.m244848H(strMo4125i1, c77881sM244833l);
                        if (abstractC34823lM244848H != null) {
                            c77874l2 = c77874l;
                            m172210B0(abstractC6657h, abstractC34818g, c77874l2, strMo4125i1, c77881s, abstractC34823lM244848H, c77881sM244833l);
                        } else {
                            c77874l2 = c77874l;
                        }
                        aVar.m172220b(abstractC77868f2);
                        c77881s = c77881sM244833l;
                        abstractC77868f2 = c77881s;
                    } else if (iM28959i != 3) {
                        switch (iM28959i) {
                            case 6:
                                abstractC34823lM244836o = c77874l2.m244836o(abstractC6657h.mo4132q0());
                                break;
                            case 7:
                                abstractC34823lM244836o = m172218z0(abstractC6657h, iM103976V, c77874l2);
                                break;
                            case 8:
                                abstractC34823lM244836o = m172217y0(abstractC6657h, abstractC34818g, c77874l);
                                break;
                            case 9:
                                abstractC34823lM244836o = c77874l2.m244825c(true);
                                break;
                            case 10:
                                abstractC34823lM244836o = c77874l2.m244825c(false);
                                break;
                            case 11:
                                abstractC34823lM244836o = c77874l2.m244826d();
                                break;
                            default:
                                abstractC34823lM244836o = m172215w0(abstractC6657h, abstractC34818g);
                                break;
                        }
                        AbstractC34823l abstractC34823l = abstractC34823lM244836o;
                        AbstractC34823l abstractC34823lM244848H2 = c77881s.m244848H(strMo4125i1, abstractC34823l);
                        if (abstractC34823lM244848H2 != null) {
                            m172210B0(abstractC6657h, abstractC34818g, c77874l2, strMo4125i1, c77881s, abstractC34823lM244848H2, abstractC34823l);
                        }
                        c77874l2 = c77874l;
                    } else {
                        C77863a c77863aM244823a = c77874l.m244823a();
                        AbstractC34823l abstractC34823lM244848H3 = c77881s.m244848H(strMo4125i1, c77863aM244823a);
                        if (abstractC34823lM244848H3 != null) {
                            m172210B0(abstractC6657h, abstractC34818g, c77874l, strMo4125i1, c77881s, abstractC34823lM244848H3, c77863aM244823a);
                        }
                        aVar.m172220b(abstractC77868f2);
                        c77874l2 = c77874l;
                        abstractC77868fM244833l = c77863aM244823a;
                    }
                    strMo4125i1 = abstractC6657h.mo4125i1();
                }
                abstractC77868fM244833l = aVar.m172219a();
            } else {
                C77863a c77863a = (C77863a) abstractC77868fM244833l;
                while (true) {
                    EnumC6659j enumC6659jMo4128l12 = abstractC6657h.mo4128l1();
                    if (enumC6659jMo4128l12 == null) {
                        enumC6659jMo4128l12 = EnumC6659j.NOT_AVAILABLE;
                    }
                    switch (enumC6659jMo4128l12.m28959i()) {
                        case 1:
                            aVar.m172220b(abstractC77868fM244833l);
                            abstractC77868fM244833l = c77874l2.m244833l();
                            c77863a.m244805G(abstractC77868fM244833l);
                            break;
                        case 2:
                        case 5:
                        default:
                            c77863a.m244805G(m172215w0(abstractC6657h, abstractC34818g));
                        case 3:
                            aVar.m172220b(abstractC77868fM244833l);
                            abstractC77868fM244833l = c77874l2.m244823a();
                            c77863a.m244805G(abstractC77868fM244833l);
                            break;
                        case 4:
                            break;
                        case 6:
                            c77863a.m244805G(c77874l2.m244836o(abstractC6657h.mo4132q0()));
                        case 7:
                            c77863a.m244805G(m172218z0(abstractC6657h, iM103976V, c77874l2));
                        case 8:
                            c77863a.m244805G(m172217y0(abstractC6657h, abstractC34818g, c77874l));
                        case 9:
                            c77863a.m244805G(c77874l2.m244825c(true));
                        case 10:
                            c77863a.m244805G(c77874l2.m244825c(false));
                        case 11:
                            c77863a.m244805G(c77874l2.m244826d());
                    }
                }
            }
        } while (abstractC77868fM244833l != null);
        return abstractC77868f;
    }

    /* renamed from: v0 */
    public final C77881s m172214v0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, C77874l c77874l, a aVar) throws IOException {
        C77881s c77881sM244833l = c77874l.m244833l();
        String strMo4122f = abstractC6657h.mo4122f();
        while (strMo4122f != null) {
            EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
            if (enumC6659jMo4128l1 == null) {
                enumC6659jMo4128l1 = EnumC6659j.NOT_AVAILABLE;
            }
            int iM28959i = enumC6659jMo4128l1.m28959i();
            AbstractC34823l abstractC34823lM172212t0 = iM28959i != 1 ? iM28959i != 3 ? m172212t0(abstractC6657h, abstractC34818g) : m172213u0(abstractC6657h, abstractC34818g, c77874l, aVar, c77874l.m244823a()) : m172213u0(abstractC6657h, abstractC34818g, c77874l, aVar, c77874l.m244833l());
            AbstractC34823l abstractC34823lM244848H = c77881sM244833l.m244848H(strMo4122f, abstractC34823lM172212t0);
            if (abstractC34823lM244848H != null) {
                m172210B0(abstractC6657h, abstractC34818g, c77874l, strMo4122f, c77881sM244833l, abstractC34823lM244848H, abstractC34823lM172212t0);
            }
            strMo4122f = abstractC6657h.mo4125i1();
        }
        return c77881sM244833l;
    }

    /* renamed from: w0 */
    public final AbstractC34823l m172215w0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        int iMo28931h = abstractC6657h.mo28931h();
        return iMo28931h != 2 ? iMo28931h != 8 ? iMo28931h != 12 ? (AbstractC34823l) abstractC34818g.m103990i0(handledType(), abstractC6657h) : m172216x0(abstractC6657h, abstractC34818g) : m172217y0(abstractC6657h, abstractC34818g, abstractC34818g.m103979X()) : abstractC34818g.m103979X().m244833l();
    }

    /* renamed from: x0 */
    public final AbstractC34823l m172216x0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        C77874l c77874lM103979X = abstractC34818g.m103979X();
        Object objMo4107O = abstractC6657h.mo4107O();
        return objMo4107O == null ? c77874lM103979X.m244826d() : objMo4107O.getClass() == byte[].class ? c77874lM103979X.m244824b((byte[]) objMo4107O) : objMo4107O instanceof C1276u ? c77874lM103979X.m244835n((C1276u) objMo4107O) : objMo4107O instanceof AbstractC34823l ? (AbstractC34823l) objMo4107O : c77874lM103979X.m244834m(objMo4107O);
    }

    /* renamed from: y0 */
    public final AbstractC34823l m172217y0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, C77874l c77874l) throws IOException {
        AbstractC6657h.b bVarMo4119c0 = abstractC6657h.mo4119c0();
        return bVarMo4119c0 == AbstractC6657h.b.BIG_DECIMAL ? c77874l.m244831i(abstractC6657h.mo4105I()) : abstractC34818g.m104002t0(EnumC34819h.USE_BIG_DECIMAL_FOR_FLOATS) ? abstractC6657h.mo4123h1() ? c77874l.m244827e(abstractC6657h.mo4106J()) : c77874l.m244831i(abstractC6657h.mo4105I()) : bVarMo4119c0 == AbstractC6657h.b.FLOAT ? c77874l.m244828f(abstractC6657h.mo4108Q()) : c77874l.m244827e(abstractC6657h.mo4106J());
    }

    /* renamed from: z0 */
    public final AbstractC34823l m172218z0(AbstractC6657h abstractC6657h, int i14, C77874l c77874l) throws IOException {
        if (i14 != 0) {
            return EnumC34819h.USE_BIG_INTEGER_FOR_INTS.m104017i(i14) ? c77874l.m244832j(abstractC6657h.mo4126l()) : c77874l.m244830h(abstractC6657h.mo4113Z());
        }
        AbstractC6657h.b bVarMo4119c0 = abstractC6657h.mo4119c0();
        return bVarMo4119c0 == AbstractC6657h.b.INT ? c77874l.m244829g(abstractC6657h.mo4111Y()) : bVarMo4119c0 == AbstractC6657h.b.LONG ? c77874l.m244830h(abstractC6657h.mo4113Z()) : c77874l.m244832j(abstractC6657h.mo4126l());
    }
}
