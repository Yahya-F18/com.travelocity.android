package mj3;

import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34818g;
import ij3.AbstractC34822k;
import java.io.Serializable;
import lj3.InterfaceC44145r;

/* compiled from: NullsAsEmptyProvider.java */
/* renamed from: mj3.p */
/* loaded from: classes10.dex */
public class C52364p implements InterfaceC44145r, Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final AbstractC34822k<?> f209707d;

    public C52364p(AbstractC34822k<?> abstractC34822k) {
        this.f209707d = abstractC34822k;
    }

    @Override // lj3.InterfaceC44145r
    public Object getNullValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
        return this.f209707d.getEmptyValue(abstractC34818g);
    }
}
