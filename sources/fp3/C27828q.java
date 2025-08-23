package fp3;

import com.expedia.p125lx.common.MapConstants;
import ep3.InterfaceC25409k;

/* compiled from: FirebaseRemoteConfigValueImpl.java */
/* renamed from: fp3.q */
/* loaded from: classes10.dex */
public class C27828q implements InterfaceC25409k {

    /* renamed from: a */
    public final String f103024a;

    /* renamed from: b */
    public final int f103025b;

    public C27828q(String str, int i14) {
        this.f103024a = str;
        this.f103025b = i14;
    }

    /* renamed from: a */
    public final String m82939a() {
        return mo75350k().trim();
    }

    /* renamed from: b */
    public final void m82940b() {
        if (this.f103024a == null) {
            throw new IllegalArgumentException("Value is null, and cannot be converted to the desired type.");
        }
    }

    @Override // ep3.InterfaceC25409k
    /* renamed from: i */
    public int mo75348i() {
        return this.f103025b;
    }

    @Override // ep3.InterfaceC25409k
    /* renamed from: j */
    public long mo75349j() {
        if (this.f103025b == 0) {
            return 0L;
        }
        String strM82939a = m82939a();
        try {
            return Long.valueOf(strM82939a).longValue();
        } catch (NumberFormatException e14) {
            throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", strM82939a, "long"), e14);
        }
    }

    @Override // ep3.InterfaceC25409k
    /* renamed from: k */
    public String mo75350k() {
        if (this.f103025b == 0) {
            return "";
        }
        m82940b();
        return this.f103024a;
    }

    @Override // ep3.InterfaceC25409k
    /* renamed from: l */
    public double mo75351l() {
        if (this.f103025b == 0) {
            return MapConstants.DEFAULT_COORDINATE;
        }
        String strM82939a = m82939a();
        try {
            return Double.valueOf(strM82939a).doubleValue();
        } catch (NumberFormatException e14) {
            throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", strM82939a, "double"), e14);
        }
    }

    @Override // ep3.InterfaceC25409k
    /* renamed from: m */
    public boolean mo75352m() throws IllegalArgumentException {
        if (this.f103025b == 0) {
            return false;
        }
        String strM82939a = m82939a();
        if (C27823l.f103000f.matcher(strM82939a).matches()) {
            return true;
        }
        if (C27823l.f103001g.matcher(strM82939a).matches()) {
            return false;
        }
        throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", strM82939a, "boolean"));
    }
}
