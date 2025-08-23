package xj3;

import aj3.InterfaceC1160r;
import ak3.InterfaceC1256b;
import bj3.AbstractC6655f;
import ij3.AbstractC34812a0;
import ij3.AbstractC34821j;
import kj3.AbstractC40607m;
import pj3.AbstractC60362t;
import pj3.C60339d;
import wj3.AbstractC79591s;

/* compiled from: AttributePropertyWriter.java */
/* renamed from: xj3.a */
/* loaded from: classes10.dex */
public class C83047a extends AbstractC79591s {
    private static final long serialVersionUID = 1;

    /* renamed from: x */
    public final String f342721x;

    public C83047a(String str, AbstractC60362t abstractC60362t, InterfaceC1256b interfaceC1256b, AbstractC34821j abstractC34821j) {
        this(str, abstractC60362t, interfaceC1256b, abstractC34821j, abstractC60362t.mo4013p());
    }

    /* renamed from: H */
    public static C83047a m262204H(String str, AbstractC60362t abstractC60362t, InterfaceC1256b interfaceC1256b, AbstractC34821j abstractC34821j) {
        return new C83047a(str, abstractC60362t, interfaceC1256b, abstractC34821j);
    }

    @Override // wj3.AbstractC79591s
    /* renamed from: F */
    public Object mo250902F(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws Exception {
        return abstractC34812a0.m103749Z(this.f342721x);
    }

    @Override // wj3.AbstractC79591s
    /* renamed from: G */
    public AbstractC79591s mo250903G(AbstractC40607m<?> abstractC40607m, C60339d c60339d, AbstractC60362t abstractC60362t, AbstractC34821j abstractC34821j) {
        throw new IllegalStateException("Should not be called on this type");
    }

    public C83047a(String str, AbstractC60362t abstractC60362t, InterfaceC1256b interfaceC1256b, AbstractC34821j abstractC34821j, InterfaceC1160r.b bVar) {
        super(abstractC60362t, interfaceC1256b, abstractC34821j, null, null, null, bVar, null);
        this.f342721x = str;
    }
}
