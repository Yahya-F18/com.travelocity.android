package mj3;

import bj3.AbstractC6657h;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34818g;
import ij3.EnumC34819h;
import java.io.IOException;
import java.util.BitSet;
import lj3.AbstractC44148u;
import lj3.C44147t;
import mj3.AbstractC52372x;
import pj3.AbstractC60351j;

/* compiled from: PropertyValueBuffer.java */
/* renamed from: mj3.y */
/* loaded from: classes10.dex */
public class C52373y {

    /* renamed from: a */
    public final AbstractC6657h f209735a;

    /* renamed from: b */
    public final AbstractC34818g f209736b;

    /* renamed from: c */
    public final C52367s f209737c;

    /* renamed from: d */
    public final Object[] f209738d;

    /* renamed from: e */
    public int f209739e;

    /* renamed from: f */
    public int f209740f;

    /* renamed from: g */
    public final BitSet f209741g;

    /* renamed from: h */
    public AbstractC52372x f209742h;

    /* renamed from: i */
    public Object f209743i;

    public C52373y(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, int i14, C52367s c52367s) {
        this.f209735a = abstractC6657h;
        this.f209736b = abstractC34818g;
        this.f209739e = i14;
        this.f209737c = c52367s;
        this.f209738d = new Object[i14];
        if (i14 < 32) {
            this.f209741g = null;
        } else {
            this.f209741g = new BitSet();
        }
    }

    /* renamed from: a */
    public Object m164725a(AbstractC44148u abstractC44148u) throws DatabindException {
        if (abstractC44148u.mo138874s() != null) {
            return this.f209736b.m103952J(abstractC44148u.mo138874s(), abstractC44148u, null);
        }
        if (abstractC44148u.m188579d()) {
            this.f209736b.m103943E0(abstractC44148u, "Missing required creator property '%s' (index %d)", abstractC44148u.getName(), Integer.valueOf(abstractC44148u.mo138873q()));
        }
        if (this.f209736b.m104002t0(EnumC34819h.FAIL_ON_MISSING_CREATOR_PROPERTIES)) {
            this.f209736b.m103943E0(abstractC44148u, "Missing creator property '%s' (index %d); `DeserializationFeature.FAIL_ON_MISSING_CREATOR_PROPERTIES` enabled", abstractC44148u.getName(), Integer.valueOf(abstractC44148u.mo138873q()));
        }
        try {
            Object absentValue = abstractC44148u.m138944u().getAbsentValue(this.f209736b);
            return absentValue != null ? absentValue : abstractC44148u.mo138946w().getAbsentValue(this.f209736b);
        } catch (DatabindException e14) {
            AbstractC60351j abstractC60351jMo103893a = abstractC44148u.mo103893a();
            if (abstractC60351jMo103893a != null) {
                e14.mo49472e(abstractC60351jMo103893a.mo188377l(), abstractC44148u.getName());
            }
            throw e14;
        }
    }

    /* renamed from: b */
    public boolean m164726b(AbstractC44148u abstractC44148u, Object obj) {
        int iMo138873q = abstractC44148u.mo138873q();
        this.f209738d[iMo138873q] = obj;
        BitSet bitSet = this.f209741g;
        if (bitSet == null) {
            int i14 = this.f209740f;
            int i15 = (1 << iMo138873q) | i14;
            if (i14 != i15) {
                this.f209740f = i15;
                int i16 = this.f209739e - 1;
                this.f209739e = i16;
                if (i16 <= 0) {
                    return this.f209737c == null || this.f209743i != null;
                }
            }
        } else if (!bitSet.get(iMo138873q)) {
            this.f209741g.set(iMo138873q);
            this.f209739e--;
        }
        return false;
    }

    /* renamed from: c */
    public void m164727c(C44147t c44147t, String str, Object obj) {
        this.f209742h = new AbstractC52372x.a(this.f209742h, obj, c44147t, str);
    }

    /* renamed from: d */
    public void m164728d(Object obj, Object obj2) {
        this.f209742h = new AbstractC52372x.b(this.f209742h, obj2, obj);
    }

    /* renamed from: e */
    public void m164729e(AbstractC44148u abstractC44148u, Object obj) {
        this.f209742h = new AbstractC52372x.c(this.f209742h, obj, abstractC44148u);
    }

    /* renamed from: f */
    public AbstractC52372x m164730f() {
        return this.f209742h;
    }

    /* renamed from: g */
    public Object[] m164731g(AbstractC44148u[] abstractC44148uArr) throws JsonMappingException {
        if (this.f209739e > 0) {
            if (this.f209741g != null) {
                int length = this.f209738d.length;
                int i14 = 0;
                while (true) {
                    int iNextClearBit = this.f209741g.nextClearBit(i14);
                    if (iNextClearBit >= length) {
                        break;
                    }
                    this.f209738d[iNextClearBit] = m164725a(abstractC44148uArr[iNextClearBit]);
                    i14 = iNextClearBit + 1;
                }
            } else {
                int i15 = this.f209740f;
                int length2 = this.f209738d.length;
                int i16 = 0;
                while (i16 < length2) {
                    if ((i15 & 1) == 0) {
                        this.f209738d[i16] = m164725a(abstractC44148uArr[i16]);
                    }
                    i16++;
                    i15 >>= 1;
                }
            }
        }
        if (this.f209736b.m104002t0(EnumC34819h.FAIL_ON_NULL_CREATOR_PROPERTIES)) {
            for (int i17 = 0; i17 < abstractC44148uArr.length; i17++) {
                if (this.f209738d[i17] == null) {
                    AbstractC44148u abstractC44148u = abstractC44148uArr[i17];
                    this.f209736b.m103943E0(abstractC44148u, "Null value for creator property '%s' (index %d); `DeserializationFeature.FAIL_ON_NULL_CREATOR_PROPERTIES` enabled", abstractC44148u.getName(), Integer.valueOf(abstractC44148uArr[i17].mo138873q()));
                }
            }
        }
        return this.f209738d;
    }

    /* renamed from: h */
    public Object m164732h(AbstractC34818g abstractC34818g, Object obj) throws IOException {
        C52367s c52367s = this.f209737c;
        if (c52367s != null) {
            Object obj2 = this.f209743i;
            if (obj2 != null) {
                abstractC34818g.mo103958M(obj2, c52367s.f209716f, c52367s.f209717g).m164735b(obj);
                AbstractC44148u abstractC44148u = this.f209737c.f209719i;
                if (abstractC44148u != null) {
                    return abstractC44148u.mo138863F(obj, this.f209743i);
                }
            } else {
                abstractC34818g.m103957L0(c52367s, obj);
            }
        }
        return obj;
    }

    /* renamed from: i */
    public boolean m164733i(String str) throws IOException {
        C52367s c52367s = this.f209737c;
        if (c52367s == null || !str.equals(c52367s.f209715e.m104188c())) {
            return false;
        }
        this.f209743i = this.f209737c.m164715f(this.f209735a, this.f209736b);
        return true;
    }
}
