package ap3;

import androidx.annotation.NonNull;
import cp3.C20436i;
import go3.InterfaceC30523b;
import mk3.AbstractC52411d;
import mk3.C52410c;
import mk3.InterfaceC52415h;
import mk3.InterfaceC52416i;
import mk3.InterfaceC52417j;
import uo3.C76121a;

/* compiled from: FlgTransport.java */
/* renamed from: ap3.b */
/* loaded from: classes10.dex */
public final class C5058b {

    /* renamed from: d */
    public static final C76121a f27468d = C76121a.m238306e();

    /* renamed from: a */
    public final String f27469a;

    /* renamed from: b */
    public final InterfaceC30523b<InterfaceC52417j> f27470b;

    /* renamed from: c */
    public InterfaceC52416i<C20436i> f27471c;

    public C5058b(InterfaceC30523b<InterfaceC52417j> interfaceC30523b, String str) {
        this.f27469a = str;
        this.f27470b = interfaceC30523b;
    }

    /* renamed from: a */
    public final boolean m23943a() {
        if (this.f27471c == null) {
            InterfaceC52417j interfaceC52417j = this.f27470b.get();
            if (interfaceC52417j != null) {
                this.f27471c = interfaceC52417j.mo164866a(this.f27469a, C20436i.class, C52410c.m164858b("proto"), new InterfaceC52415h() { // from class: ap3.a
                    @Override // mk3.InterfaceC52415h
                    public final Object apply(Object obj) {
                        return ((C20436i) obj).toByteArray();
                    }
                });
            } else {
                f27468d.m238315j("Flg TransportFactory is not available at the moment");
            }
        }
        return this.f27471c != null;
    }

    /* renamed from: b */
    public void m23944b(@NonNull C20436i c20436i) {
        if (m23943a()) {
            this.f27471c.mo164864a(AbstractC52411d.m164860f(c20436i));
        } else {
            f27468d.m238315j("Unable to dispatch event because Flg Transport is not available");
        }
    }
}
