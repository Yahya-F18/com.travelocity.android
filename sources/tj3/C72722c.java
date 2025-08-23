package tj3;

import ak3.C1263h;
import ak3.C1280y;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.C34817f;
import ij3.EnumC34827p;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import pj3.AbstractC60362t;
import sj3.AbstractC68909e;
import sj3.C68906b;
import sj3.InterfaceC68910f;

/* compiled from: AsDeductionTypeDeserializer.java */
/* renamed from: tj3.c */
/* loaded from: classes10.dex */
public class C72722c extends C72726g {

    /* renamed from: p */
    public static final BitSet f293622p = new BitSet(0);
    private static final long serialVersionUID = 1;

    /* renamed from: n */
    public final Map<String, Integer> f293623n;

    /* renamed from: o */
    public final Map<BitSet, String> f293624o;

    public C72722c(AbstractC34821j abstractC34821j, InterfaceC68910f interfaceC68910f, AbstractC34821j abstractC34821j2, C34817f c34817f, Collection<C68906b> collection) {
        super(abstractC34821j, interfaceC68910f, null, false, abstractC34821j2, null);
        this.f293623n = new HashMap();
        this.f293624o = m229080z(c34817f, collection);
    }

    /* renamed from: A */
    public static void m229079A(List<BitSet> list, int i14) {
        Iterator<BitSet> it = list.iterator();
        while (it.hasNext()) {
            if (!it.next().get(i14)) {
                it.remove();
            }
        }
    }

    @Override // tj3.C72726g, tj3.C72720a, sj3.AbstractC68909e
    /* renamed from: e */
    public Object mo215296e(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        String str;
        EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
        if (enumC6659jMo28929g == EnumC6659j.START_OBJECT) {
            enumC6659jMo28929g = abstractC6657h.mo4128l1();
        } else if (enumC6659jMo28929g != EnumC6659j.FIELD_NAME) {
            return m229085y(abstractC6657h, abstractC34818g, null, "Unexpected input");
        }
        if (enumC6659jMo28929g == EnumC6659j.END_OBJECT && (str = this.f293624o.get(f293622p)) != null) {
            return m229084x(abstractC6657h, abstractC34818g, null, str);
        }
        LinkedList linkedList = new LinkedList(this.f293624o.keySet());
        C1280y c1280yM104011y = abstractC34818g.m104011y(abstractC6657h);
        boolean zM104004u0 = abstractC34818g.m104004u0(EnumC34827p.ACCEPT_CASE_INSENSITIVE_PROPERTIES);
        while (enumC6659jMo28929g == EnumC6659j.FIELD_NAME) {
            String strMo4122f = abstractC6657h.mo4122f();
            if (zM104004u0) {
                strMo4122f = strMo4122f.toLowerCase();
            }
            c1280yM104011y.m4061N1(abstractC6657h);
            Integer num = this.f293623n.get(strMo4122f);
            if (num != null) {
                m229079A(linkedList, num.intValue());
                if (linkedList.size() == 1) {
                    return m229084x(abstractC6657h, abstractC34818g, c1280yM104011y, this.f293624o.get(linkedList.get(0)));
                }
            }
            enumC6659jMo28929g = abstractC6657h.mo4128l1();
        }
        return m229085y(abstractC6657h, abstractC34818g, c1280yM104011y, String.format("Cannot deduce unique subtype of %s (%d candidates match)", C1263h.m3860G(this.f293646e), Integer.valueOf(linkedList.size())));
    }

    @Override // tj3.C72726g, tj3.C72720a, sj3.AbstractC68909e
    /* renamed from: g */
    public AbstractC68909e mo215298g(InterfaceC34815d interfaceC34815d) {
        return interfaceC34815d == this.f293647f ? this : new C72722c(this, interfaceC34815d);
    }

    /* renamed from: z */
    public Map<BitSet, String> m229080z(C34817f c34817f, Collection<C68906b> collection) {
        boolean zM121989F = c34817f.m121989F(EnumC34827p.ACCEPT_CASE_INSENSITIVE_PROPERTIES);
        HashMap map = new HashMap();
        int i14 = 0;
        for (C68906b c68906b : collection) {
            List<AbstractC60362t> listMo103880n = c34817f.m103926o0(c34817f.m121984A().m276593J(c68906b.m215284b())).mo103880n();
            BitSet bitSet = new BitSet(listMo103880n.size() + i14);
            Iterator<AbstractC60362t> it = listMo103880n.iterator();
            while (it.hasNext()) {
                String name = it.next().getName();
                if (zM121989F) {
                    name = name.toLowerCase();
                }
                Integer numValueOf = this.f293623n.get(name);
                if (numValueOf == null) {
                    numValueOf = Integer.valueOf(i14);
                    this.f293623n.put(name, Integer.valueOf(i14));
                    i14++;
                }
                bitSet.set(numValueOf.intValue());
            }
            String str = (String) map.put(bitSet, c68906b.m215284b().getName());
            if (str != null) {
                throw new IllegalStateException(String.format("Subtypes %s and %s have the same signature and cannot be uniquely deduced.", str, c68906b.m215284b().getName()));
            }
        }
        return map;
    }

    public C72722c(C72722c c72722c, InterfaceC34815d interfaceC34815d) {
        super(c72722c, interfaceC34815d);
        this.f293623n = c72722c.f293623n;
        this.f293624o = c72722c.f293624o;
    }
}
