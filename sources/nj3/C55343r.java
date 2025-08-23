package nj3;

import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import ij3.AbstractC34818g;
import ij3.AbstractC34822k;
import ij3.AbstractC34823l;
import ij3.C34817f;
import java.io.IOException;
import nj3.AbstractC55322f;
import sj3.AbstractC68909e;
import vj3.C77863a;
import vj3.C77874l;
import vj3.C77881s;
import zj3.EnumC87919f;

/* compiled from: JsonNodeDeserializer.java */
/* renamed from: nj3.r */
/* loaded from: classes10.dex */
public class C55343r extends AbstractC55322f<AbstractC34823l> {

    /* renamed from: i */
    public static final C55343r f219121i = new C55343r();

    /* compiled from: JsonNodeDeserializer.java */
    /* renamed from: nj3.r$a */
    public static final class a extends AbstractC55322f<C77863a> {

        /* renamed from: i */
        public static final a f219122i = new a();
        private static final long serialVersionUID = 1;

        public a() {
            super(C77863a.class, Boolean.TRUE);
        }

        /* renamed from: F0 */
        public static a m172333F0() {
            return f219122i;
        }

        @Override // ij3.AbstractC34822k
        /* renamed from: D0, reason: merged with bridge method [inline-methods] */
        public C77863a deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            if (!abstractC6657h.mo28928f1()) {
                return (C77863a) abstractC34818g.m103990i0(C77863a.class, abstractC6657h);
            }
            C77874l c77874lM103979X = abstractC34818g.m103979X();
            C77863a c77863aM244823a = c77874lM103979X.m244823a();
            m172213u0(abstractC6657h, abstractC34818g, c77874lM103979X, new AbstractC55322f.a(), c77863aM244823a);
            return c77863aM244823a;
        }

        @Override // ij3.AbstractC34822k
        /* renamed from: E0, reason: merged with bridge method [inline-methods] */
        public C77863a deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, C77863a c77863a) throws IOException {
            if (!abstractC6657h.mo28928f1()) {
                return (C77863a) abstractC34818g.m103990i0(C77863a.class, abstractC6657h);
            }
            m172213u0(abstractC6657h, abstractC34818g, abstractC34818g.m103979X(), new AbstractC55322f.a(), c77863a);
            return c77863a;
        }
    }

    /* compiled from: JsonNodeDeserializer.java */
    /* renamed from: nj3.r$b */
    public static final class b extends AbstractC55322f<C77881s> {

        /* renamed from: i */
        public static final b f219123i = new b();
        private static final long serialVersionUID = 1;

        public b() {
            super(C77881s.class, Boolean.TRUE);
        }

        /* renamed from: F0 */
        public static b m172336F0() {
            return f219123i;
        }

        @Override // ij3.AbstractC34822k
        /* renamed from: D0, reason: merged with bridge method [inline-methods] */
        public C77881s deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            C77874l c77874lM103979X = abstractC34818g.m103979X();
            if (!abstractC6657h.mo28930g1()) {
                return abstractC6657h.mo28923b1(EnumC6659j.FIELD_NAME) ? m172214v0(abstractC6657h, abstractC34818g, c77874lM103979X, new AbstractC55322f.a()) : abstractC6657h.mo28923b1(EnumC6659j.END_OBJECT) ? c77874lM103979X.m244833l() : (C77881s) abstractC34818g.m103990i0(C77881s.class, abstractC6657h);
            }
            C77881s c77881sM244833l = c77874lM103979X.m244833l();
            m172213u0(abstractC6657h, abstractC34818g, c77874lM103979X, new AbstractC55322f.a(), c77881sM244833l);
            return c77881sM244833l;
        }

        @Override // ij3.AbstractC34822k
        /* renamed from: E0, reason: merged with bridge method [inline-methods] */
        public C77881s deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, C77881s c77881s) throws IOException {
            return (abstractC6657h.mo28930g1() || abstractC6657h.mo28923b1(EnumC6659j.FIELD_NAME)) ? (C77881s) m172211C0(abstractC6657h, abstractC34818g, c77881s, new AbstractC55322f.a()) : (C77881s) abstractC34818g.m103990i0(C77881s.class, abstractC6657h);
        }
    }

    public C55343r() {
        super(AbstractC34823l.class, null);
    }

    /* renamed from: E0 */
    public static AbstractC34822k<? extends AbstractC34823l> m172330E0(Class<?> cls) {
        return cls == C77881s.class ? b.m172336F0() : cls == C77863a.class ? a.m172333F0() : f219121i;
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: D0, reason: merged with bridge method [inline-methods] */
    public AbstractC34823l deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        AbstractC55322f.a aVar = new AbstractC55322f.a();
        C77874l c77874lM103979X = abstractC34818g.m103979X();
        int iMo28931h = abstractC6657h.mo28931h();
        return iMo28931h != 1 ? iMo28931h != 2 ? iMo28931h != 3 ? iMo28931h != 5 ? m172212t0(abstractC6657h, abstractC34818g) : m172214v0(abstractC6657h, abstractC34818g, c77874lM103979X, aVar) : m172213u0(abstractC6657h, abstractC34818g, c77874lM103979X, aVar, c77874lM103979X.m244823a()) : c77874lM103979X.m244833l() : m172213u0(abstractC6657h, abstractC34818g, c77874lM103979X, aVar, c77874lM103979X.m244833l());
    }

    @Override // ij3.AbstractC34822k, lj3.InterfaceC44145r
    /* renamed from: F0, reason: merged with bridge method [inline-methods] */
    public AbstractC34823l getNullValue(AbstractC34818g abstractC34818g) {
        return abstractC34818g.m103979X().m244826d();
    }

    @Override // nj3.AbstractC55322f, nj3.AbstractC55315b0, ij3.AbstractC34822k
    public /* bridge */ /* synthetic */ Object deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
        return super.deserializeWithType(abstractC6657h, abstractC34818g, abstractC68909e);
    }

    @Override // ij3.AbstractC34822k, lj3.InterfaceC44145r
    public Object getAbsentValue(AbstractC34818g abstractC34818g) {
        return null;
    }

    @Override // nj3.AbstractC55322f, ij3.AbstractC34822k
    public /* bridge */ /* synthetic */ boolean isCachable() {
        return super.isCachable();
    }

    @Override // nj3.AbstractC55322f, ij3.AbstractC34822k
    public /* bridge */ /* synthetic */ EnumC87919f logicalType() {
        return super.logicalType();
    }

    @Override // nj3.AbstractC55322f, ij3.AbstractC34822k
    public /* bridge */ /* synthetic */ Boolean supportsUpdate(C34817f c34817f) {
        return super.supportsUpdate(c34817f);
    }
}
