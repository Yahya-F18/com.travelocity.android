package kj3;

import aj3.InterfaceC1129b0;
import aj3.InterfaceC1146k;
import aj3.InterfaceC1160r;
import java.io.Serializable;
import java.util.Map;
import pj3.InterfaceC60352j0;

/* compiled from: ConfigOverrides.java */
/* renamed from: kj3.h */
/* loaded from: classes10.dex */
public class C40602h implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public Map<Class<?>, Object> f158053d;

    /* renamed from: e */
    public InterfaceC1160r.b f158054e;

    /* renamed from: f */
    public InterfaceC1129b0.a f158055f;

    /* renamed from: g */
    public InterfaceC60352j0<?> f158056g;

    /* renamed from: h */
    public Boolean f158057h;

    /* renamed from: i */
    public Boolean f158058i;

    public C40602h() {
        this(null, InterfaceC1160r.b.m3698c(), InterfaceC1129b0.a.m3632c(), InterfaceC60352j0.a.m188494q(), null, null);
    }

    /* renamed from: a */
    public InterfaceC1146k.d m121952a(Class<?> cls) {
        AbstractC40601g abstractC40601g;
        InterfaceC1146k.d dVarM121944b;
        Map<Class<?>, Object> map = this.f158053d;
        if (map != null && (abstractC40601g = (AbstractC40601g) map.get(cls)) != null && (dVarM121944b = abstractC40601g.m121944b()) != null) {
            return !dVarM121944b.m3663l() ? dVarM121944b.m3668r(this.f158058i) : dVarM121944b;
        }
        Boolean bool = this.f158058i;
        return bool == null ? InterfaceC1146k.d.m3653b() : InterfaceC1146k.d.m3654c(bool.booleanValue());
    }

    /* renamed from: b */
    public AbstractC40601g m121953b(Class<?> cls) {
        Map<Class<?>, Object> map = this.f158053d;
        if (map == null) {
            return null;
        }
        return (AbstractC40601g) map.get(cls);
    }

    /* renamed from: c */
    public InterfaceC1160r.b m121954c() {
        return this.f158054e;
    }

    /* renamed from: d */
    public Boolean m121955d() {
        return this.f158057h;
    }

    /* renamed from: e */
    public InterfaceC1129b0.a m121956e() {
        return this.f158055f;
    }

    /* renamed from: f */
    public InterfaceC60352j0<?> m121957f() {
        return this.f158056g;
    }

    public C40602h(Map<Class<?>, Object> map, InterfaceC1160r.b bVar, InterfaceC1129b0.a aVar, InterfaceC60352j0<?> interfaceC60352j0, Boolean bool, Boolean bool2) {
        this.f158053d = map;
        this.f158054e = bVar;
        this.f158055f = aVar;
        this.f158056g = interfaceC60352j0;
        this.f158057h = bool;
        this.f158058i = bool2;
    }
}
