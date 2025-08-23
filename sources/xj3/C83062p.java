package xj3;

import bj3.AbstractC6655f;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34812a0;
import ij3.EnumC34837z;
import java.io.IOException;
import sj3.AbstractC68912h;
import yj3.C85631m0;

/* compiled from: UnknownSerializer.java */
/* renamed from: xj3.p */
/* loaded from: classes10.dex */
public class C83062p extends C85631m0 {
    public C83062p() {
        super((Class<?>) Object.class);
    }

    @Override // yj3.C85631m0, yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: f */
    public void mo74322f(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        if (abstractC34812a0.m103767o0(EnumC34837z.FAIL_ON_EMPTY_BEANS)) {
            m262270w(abstractC34812a0, obj);
        }
        super.mo74322f(obj, abstractC6655f, abstractC34812a0);
    }

    @Override // yj3.C85631m0, ij3.AbstractC34825n
    /* renamed from: g */
    public void mo74331g(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        if (abstractC34812a0.m103767o0(EnumC34837z.FAIL_ON_EMPTY_BEANS)) {
            m262270w(abstractC34812a0, obj);
        }
        super.mo74331g(obj, abstractC6655f, abstractC34812a0, abstractC68912h);
    }

    /* renamed from: w */
    public void m262270w(AbstractC34812a0 abstractC34812a0, Object obj) throws JsonMappingException {
        abstractC34812a0.m103910r(mo104078c(), String.format("No serializer found for class %s and no properties discovered to create BeanSerializer (to avoid exception, disable SerializationFeature.FAIL_ON_EMPTY_BEANS)", obj.getClass().getName()));
    }

    public C83062p(Class<?> cls) {
        super(cls);
    }
}
