package mj3;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.InvalidNullException;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.C34834w;
import ij3.InterfaceC34815d;
import java.io.Serializable;
import lj3.InterfaceC44145r;

/* compiled from: NullsFailProvider.java */
/* renamed from: mj3.r */
/* loaded from: classes10.dex */
public class C52366r implements InterfaceC44145r, Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final C34834w f209712d;

    /* renamed from: e */
    public final AbstractC34821j f209713e;

    public C52366r(C34834w c34834w, AbstractC34821j abstractC34821j) {
        this.f209712d = c34834w;
        this.f209713e = abstractC34821j;
    }

    /* renamed from: a */
    public static C52366r m164707a(InterfaceC34815d interfaceC34815d) {
        return m164708b(interfaceC34815d, interfaceC34815d.getType());
    }

    /* renamed from: b */
    public static C52366r m164708b(InterfaceC34815d interfaceC34815d, AbstractC34821j abstractC34821j) {
        return new C52366r(interfaceC34815d.mo103896l(), abstractC34821j);
    }

    /* renamed from: c */
    public static C52366r m164709c(AbstractC34821j abstractC34821j) {
        return new C52366r(null, abstractC34821j);
    }

    @Override // lj3.InterfaceC44145r
    public Object getNullValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
        throw InvalidNullException.m49497x(abstractC34818g, this.f209712d, this.f209713e);
    }
}
