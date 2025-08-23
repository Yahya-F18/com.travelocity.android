package mj3;

import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.C34833v;
import ij3.C34834w;
import ij3.InterfaceC34815d;
import java.io.IOException;
import pj3.AbstractC60351j;

/* compiled from: ValueInjector.java */
/* renamed from: mj3.e0 */
/* loaded from: classes10.dex */
public class C52353e0 extends InterfaceC34815d.b {
    private static final long serialVersionUID = 1;

    /* renamed from: i */
    public final Object f209674i;

    public C52353e0(C34834w c34834w, AbstractC34821j abstractC34821j, AbstractC60351j abstractC60351j, Object obj) {
        super(c34834w, abstractC34821j, null, abstractC60351j, C34833v.f132495l);
        this.f209674i = obj;
    }

    /* renamed from: d */
    public Object m164670d(AbstractC34818g abstractC34818g, Object obj) throws JsonMappingException {
        return abstractC34818g.m103952J(this.f209674i, this, obj);
    }

    /* renamed from: e */
    public void m164671e(AbstractC34818g abstractC34818g, Object obj) throws UnsupportedOperationException, IOException, IllegalArgumentException {
        this.f132360h.mo188380p(obj, m164670d(abstractC34818g, obj));
    }
}
