package pj3;

import aj3.InterfaceC1160r;
import ak3.C1263h;
import ak3.InterfaceC1273r;
import ij3.AbstractC34813b;
import ij3.AbstractC34821j;
import ij3.C34833v;
import ij3.C34834w;
import java.util.Iterator;

/* compiled from: BeanPropertyDefinition.java */
/* renamed from: pj3.t */
/* loaded from: classes10.dex */
public abstract class AbstractC60362t implements InterfaceC1273r {

    /* renamed from: d */
    public static final InterfaceC1160r.b f240068d = InterfaceC1160r.b.m3698c();

    /* renamed from: A */
    public AbstractC60351j m188566A() {
        C60353k c60353kMo4004E = mo4004E();
        return c60353kMo4004E == null ? mo4016x() : c60353kMo4004E;
    }

    /* renamed from: B */
    public abstract AbstractC60351j mo4001B();

    /* renamed from: C */
    public abstract AbstractC34821j mo4002C();

    /* renamed from: D */
    public abstract Class<?> mo4003D();

    /* renamed from: E */
    public abstract C60353k mo4004E();

    /* renamed from: F */
    public abstract C34834w mo4005F();

    /* renamed from: G */
    public abstract boolean mo4006G();

    /* renamed from: H */
    public abstract boolean mo4007H();

    /* renamed from: I */
    public boolean mo4008I(C34834w c34834w) {
        return mo4012l().equals(c34834w);
    }

    /* renamed from: J */
    public abstract boolean mo4009J();

    /* renamed from: K */
    public abstract boolean mo4010K();

    /* renamed from: L */
    public boolean mo4011L() {
        return mo4010K();
    }

    /* renamed from: M */
    public boolean mo188395M() {
        return false;
    }

    public abstract C34833v getMetadata();

    @Override // ak3.InterfaceC1273r
    public abstract String getName();

    /* renamed from: k */
    public boolean mo188419k() {
        return m188569z() != null;
    }

    /* renamed from: l */
    public abstract C34834w mo4012l();

    /* renamed from: m */
    public boolean mo188422m() {
        return m188568u() != null;
    }

    /* renamed from: p */
    public abstract InterfaceC1160r.b mo4013p();

    /* renamed from: q */
    public C60338c0 mo188427q() {
        return null;
    }

    /* renamed from: r */
    public String m188567r() {
        AbstractC34813b.a aVarMo188430s = mo188430s();
        if (aVarMo188430s == null) {
            return null;
        }
        return aVarMo188430s.m103861b();
    }

    /* renamed from: s */
    public AbstractC34813b.a mo188430s() {
        return null;
    }

    /* renamed from: t */
    public Class<?>[] mo188432t() {
        return null;
    }

    /* renamed from: u */
    public AbstractC60351j m188568u() {
        C60353k c60353kMo4017y = mo4017y();
        return c60353kMo4017y == null ? mo4016x() : c60353kMo4017y;
    }

    /* renamed from: v */
    public abstract C60356n mo4014v();

    /* renamed from: w */
    public Iterator<C60356n> mo4015w() {
        return C1263h.m3906n();
    }

    /* renamed from: x */
    public abstract C60347h mo4016x();

    /* renamed from: y */
    public abstract C60353k mo4017y();

    /* renamed from: z */
    public AbstractC60351j m188569z() {
        AbstractC60351j abstractC60351jMo4014v = mo4014v();
        return (abstractC60351jMo4014v == null && (abstractC60351jMo4014v = mo4004E()) == null) ? mo4016x() : abstractC60351jMo4014v;
    }
}
