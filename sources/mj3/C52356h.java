package mj3;

import bj3.AbstractC6657h;
import ij3.AbstractC34818g;
import java.io.IOException;
import nj3.AbstractC55315b0;

/* compiled from: FailingDeserializer.java */
/* renamed from: mj3.h */
/* loaded from: classes10.dex */
public class C52356h extends AbstractC55315b0<Object> {
    private static final long serialVersionUID = 1;

    /* renamed from: h */
    public final String f209688h;

    public C52356h(String str) {
        this(Object.class, str);
    }

    @Override // ij3.AbstractC34822k
    public Object deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        abstractC34818g.m103947G0(this, this.f209688h, new Object[0]);
        return null;
    }

    public C52356h(Class<?> cls, String str) {
        super(cls);
        this.f209688h = str;
    }
}
