package ux3;

import java.io.ObjectStreamException;
import java.io.Serializable;
import sx3.C70231b;
import sx3.InterfaceC70230a;

/* compiled from: NamedLoggerBase.java */
/* renamed from: ux3.d */
/* loaded from: classes11.dex */
public abstract class AbstractC76785d implements InterfaceC70230a, Serializable {
    private static final long serialVersionUID = 7535258609338176893L;

    /* renamed from: d */
    public String f311510d;

    @Override // sx3.InterfaceC70230a
    public String getName() {
        return this.f311510d;
    }

    public Object readResolve() throws ObjectStreamException {
        return C70231b.m219084j(getName());
    }
}
