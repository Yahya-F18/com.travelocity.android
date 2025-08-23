package nj3;

import ak3.C1263h;
import ak3.EnumC1254a;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.C34817f;
import ij3.EnumC34819h;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import lj3.AbstractC44148u;
import lj3.AbstractC44150w;
import lj3.InterfaceC44145r;
import mj3.C52365q;

/* compiled from: ContainerDeserializerBase.java */
/* renamed from: nj3.i */
/* loaded from: classes10.dex */
public abstract class AbstractC55328i<T> extends AbstractC55315b0<T> {

    /* renamed from: h */
    public final AbstractC34821j f219068h;

    /* renamed from: i */
    public final InterfaceC44145r f219069i;

    /* renamed from: j */
    public final boolean f219070j;

    /* renamed from: k */
    public final Boolean f219071k;

    public AbstractC55328i(AbstractC34821j abstractC34821j, InterfaceC44145r interfaceC44145r, Boolean bool) {
        super(abstractC34821j);
        this.f219068h = abstractC34821j;
        this.f219071k = bool;
        this.f219069i = interfaceC44145r;
        this.f219070j = C52365q.m164704b(interfaceC44145r);
    }

    @Override // ij3.AbstractC34822k
    public AbstractC44148u findBackReference(String str) {
        AbstractC34822k<Object> abstractC34822kMo172240t0 = mo172240t0();
        if (abstractC34822kMo172240t0 != null) {
            return abstractC34822kMo172240t0.findBackReference(str);
        }
        throw new IllegalArgumentException(String.format("Cannot handle managed/back reference '%s': type: container deserializer of type %s returned null for 'getContentDeserializer()'", str, getClass().getName()));
    }

    @Override // ij3.AbstractC34822k
    public EnumC1254a getEmptyAccessPattern() {
        return EnumC1254a.DYNAMIC;
    }

    @Override // ij3.AbstractC34822k
    public Object getEmptyValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
        AbstractC44150w abstractC44150wMo138790m0 = mo138790m0();
        if (abstractC44150wMo138790m0 == null || !abstractC44150wMo138790m0.mo138968j()) {
            AbstractC34821j abstractC34821jMo138791n0 = mo138791n0();
            abstractC34818g.mo103769q(abstractC34821jMo138791n0, String.format("Cannot create empty instance of %s, no default Creator", abstractC34821jMo138791n0));
        }
        try {
            return abstractC44150wMo138790m0.mo138982y(abstractC34818g);
        } catch (IOException e14) {
            return C1263h.m3893g0(abstractC34818g, e14);
        }
    }

    @Override // nj3.AbstractC55315b0
    /* renamed from: n0 */
    public AbstractC34821j mo138791n0() {
        return this.f219068h;
    }

    @Override // ij3.AbstractC34822k
    public Boolean supportsUpdate(C34817f c34817f) {
        return Boolean.TRUE;
    }

    /* renamed from: t0 */
    public abstract AbstractC34822k<Object> mo172240t0();

    /* renamed from: u0 */
    public <BOGUS> BOGUS m172251u0(AbstractC34818g abstractC34818g, Throwable th4, Object obj, String str) throws IOException {
        while ((th4 instanceof InvocationTargetException) && th4.getCause() != null) {
            th4 = th4.getCause();
        }
        C1263h.m3895h0(th4);
        if (abstractC34818g != null && !abstractC34818g.m104002t0(EnumC34819h.WRAP_EXCEPTIONS)) {
            C1263h.m3899j0(th4);
        }
        if (!(th4 instanceof IOException) || (th4 instanceof JsonMappingException)) {
            throw JsonMappingException.m49481t(th4, obj, (String) C1263h.m3878Y(str, "N/A"));
        }
        throw ((IOException) th4);
    }

    public AbstractC55328i(AbstractC34821j abstractC34821j) {
        this(abstractC34821j, (InterfaceC44145r) null, (Boolean) null);
    }

    public AbstractC55328i(AbstractC55328i<?> abstractC55328i) {
        this(abstractC55328i, abstractC55328i.f219069i, abstractC55328i.f219071k);
    }

    public AbstractC55328i(AbstractC55328i<?> abstractC55328i, InterfaceC44145r interfaceC44145r, Boolean bool) {
        super(abstractC55328i.f219068h);
        this.f219068h = abstractC55328i.f219068h;
        this.f219069i = interfaceC44145r;
        this.f219071k = bool;
        this.f219070j = C52365q.m164704b(interfaceC44145r);
    }
}
