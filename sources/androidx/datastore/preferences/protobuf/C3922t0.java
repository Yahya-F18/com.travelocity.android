package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C3869b0;
import androidx.datastore.preferences.protobuf.C3915q1;
import androidx.datastore.preferences.protobuf.C3921t;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* compiled from: MessageSetSchema.java */
/* renamed from: androidx.datastore.preferences.protobuf.t0 */
/* loaded from: classes.dex */
public final class C3922t0<T> implements InterfaceC3879e1<T> {

    /* renamed from: a */
    public final InterfaceC3911p0 f21729a;

    /* renamed from: b */
    public final AbstractC3897k1<?, ?> f21730b;

    /* renamed from: c */
    public final boolean f21731c;

    /* renamed from: d */
    public final AbstractC3910p<?> f21732d;

    public C3922t0(AbstractC3897k1<?, ?> abstractC3897k1, AbstractC3910p<?> abstractC3910p, InterfaceC3911p0 interfaceC3911p0) {
        this.f21730b = abstractC3897k1;
        this.f21731c = abstractC3910p.mo17655e(interfaceC3911p0);
        this.f21732d = abstractC3910p;
        this.f21729a = interfaceC3911p0;
    }

    /* renamed from: j */
    private <UT, UB> int m17807j(AbstractC3897k1<UT, UB> abstractC3897k1, T t14) {
        return abstractC3897k1.mo17515i(abstractC3897k1.mo17513g(t14));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k */
    private <UT, UB, ET extends C3921t.b<ET>> void m17808k(AbstractC3897k1<UT, UB> abstractC3897k1, AbstractC3910p<ET> abstractC3910p, T t14, InterfaceC3876d1 interfaceC3876d1, C3907o c3907o) throws Throwable {
        AbstractC3897k1<UT, UB> abstractC3897k12;
        UB ubMo17512f = abstractC3897k1.mo17512f(t14);
        Object objMo17654d = abstractC3910p.mo17654d(t14);
        while (interfaceC3876d1.mo17153m() != Integer.MAX_VALUE) {
            try {
                C3922t0 c3922t0 = this;
                abstractC3897k12 = abstractC3897k1;
                AbstractC3910p<ET> abstractC3910p2 = abstractC3910p;
                InterfaceC3876d1 interfaceC3876d12 = interfaceC3876d1;
                C3907o c3907o2 = c3907o;
                try {
                    if (!c3922t0.m17810m(interfaceC3876d12, c3907o2, abstractC3910p2, objMo17654d, abstractC3897k12, ubMo17512f)) {
                        abstractC3897k12.mo17521o(t14, ubMo17512f);
                        return;
                    }
                    this = c3922t0;
                    interfaceC3876d1 = interfaceC3876d12;
                    c3907o = c3907o2;
                    abstractC3910p = abstractC3910p2;
                    abstractC3897k1 = abstractC3897k12;
                } catch (Throwable th4) {
                    th = th4;
                    Throwable th5 = th;
                    abstractC3897k12.mo17521o(t14, ubMo17512f);
                    throw th5;
                }
            } catch (Throwable th6) {
                th = th6;
                abstractC3897k12 = abstractC3897k1;
            }
        }
        abstractC3897k1.mo17521o(t14, ubMo17512f);
    }

    /* renamed from: l */
    public static <T> C3922t0<T> m17809l(AbstractC3897k1<?, ?> abstractC3897k1, AbstractC3910p<?> abstractC3910p, InterfaceC3911p0 interfaceC3911p0) {
        return new C3922t0<>(abstractC3897k1, abstractC3910p, interfaceC3911p0);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3879e1
    /* renamed from: a */
    public void mo17191a(T t14, T t15) {
        C3885g1.m17239G(this.f21730b, t14, t15);
        if (this.f21731c) {
            C3885g1.m17237E(this.f21732d, t14, t15);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3879e1
    /* renamed from: b */
    public final boolean mo17192b(T t14) {
        return this.f21732d.mo17653c(t14).m17795p();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3879e1
    /* renamed from: c */
    public boolean mo17193c(T t14, T t15) {
        if (!this.f21730b.mo17513g(t14).equals(this.f21730b.mo17513g(t15))) {
            return false;
        }
        if (this.f21731c) {
            return this.f21732d.mo17653c(t14).equals(this.f21732d.mo17653c(t15));
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3879e1
    /* renamed from: d */
    public void mo17194d(T t14) {
        this.f21730b.mo17516j(t14);
        this.f21732d.mo17656f(t14);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3879e1
    /* renamed from: e */
    public int mo17195e(T t14) {
        int iM17807j = m17807j(this.f21730b, t14);
        return this.f21731c ? iM17807j + this.f21732d.mo17653c(t14).m17790j() : iM17807j;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3879e1
    /* renamed from: f */
    public T mo17196f() {
        return (T) this.f21729a.newBuilderForType().buildPartial();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3879e1
    /* renamed from: g */
    public int mo17197g(T t14) {
        int iHashCode = this.f21730b.mo17513g(t14).hashCode();
        return this.f21731c ? (iHashCode * 53) + this.f21732d.mo17653c(t14).hashCode() : iHashCode;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3879e1
    /* renamed from: h */
    public void mo17198h(T t14, InterfaceC3918r1 interfaceC3918r1) throws IOException {
        Iterator itM17796s = this.f21732d.mo17653c(t14).m17796s();
        while (itM17796s.hasNext()) {
            Map.Entry entry = (Map.Entry) itM17796s.next();
            C3921t.b bVar = (C3921t.b) entry.getKey();
            if (bVar.mo17803e() != C3915q1.c.MESSAGE || bVar.mo17804f() || bVar.mo17805g()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof C3869b0.b) {
                interfaceC3918r1.mo17474b(bVar.getNumber(), ((C3869b0.b) entry).m17092a().m17107e());
            } else {
                interfaceC3918r1.mo17474b(bVar.getNumber(), entry.getValue());
            }
        }
        m17811n(this.f21730b, t14, interfaceC3918r1);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3879e1
    /* renamed from: i */
    public void mo17199i(T t14, InterfaceC3876d1 interfaceC3876d1, C3907o c3907o) throws Throwable {
        m17808k(this.f21730b, this.f21732d, t14, interfaceC3876d1, c3907o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    public final <UT, UB, ET extends C3921t.b<ET>> boolean m17810m(InterfaceC3876d1 interfaceC3876d1, C3907o c3907o, AbstractC3910p<ET> abstractC3910p, C3921t<ET> c3921t, AbstractC3897k1<UT, UB> abstractC3897k1, UB ub4) throws IOException {
        int tag = interfaceC3876d1.getTag();
        if (tag != C3915q1.f21663a) {
            if (C3915q1.m17705b(tag) != 2) {
                return interfaceC3876d1.mo17156p();
            }
            Object objMo17652b = abstractC3910p.mo17652b(c3907o, this.f21729a, C3915q1.m17704a(tag));
            if (objMo17652b == null) {
                return abstractC3897k1.m17519m(ub4, interfaceC3876d1);
            }
            abstractC3910p.mo17658h(interfaceC3876d1, objMo17652b, c3907o, c3921t);
            return true;
        }
        Object objMo17652b2 = null;
        int iMo17143c = 0;
        AbstractC3886h abstractC3886hMo17147g = null;
        while (interfaceC3876d1.mo17153m() != Integer.MAX_VALUE) {
            int tag2 = interfaceC3876d1.getTag();
            if (tag2 == C3915q1.f21665c) {
                iMo17143c = interfaceC3876d1.mo17143c();
                objMo17652b2 = abstractC3910p.mo17652b(c3907o, this.f21729a, iMo17143c);
            } else if (tag2 == C3915q1.f21666d) {
                if (objMo17652b2 != null) {
                    abstractC3910p.mo17658h(interfaceC3876d1, objMo17652b2, c3907o, c3921t);
                } else {
                    abstractC3886hMo17147g = interfaceC3876d1.mo17147g();
                }
            } else if (!interfaceC3876d1.mo17156p()) {
                break;
            }
        }
        if (interfaceC3876d1.getTag() != C3915q1.f21664b) {
            throw InvalidProtocolBufferException.m17055a();
        }
        if (abstractC3886hMo17147g != null) {
            if (objMo17652b2 != null) {
                abstractC3910p.mo17659i(abstractC3886hMo17147g, objMo17652b2, c3907o, c3921t);
            } else {
                abstractC3897k1.mo17510d(ub4, iMo17143c, abstractC3886hMo17147g);
            }
        }
        return true;
    }

    /* renamed from: n */
    public final <UT, UB> void m17811n(AbstractC3897k1<UT, UB> abstractC3897k1, T t14, InterfaceC3918r1 interfaceC3918r1) throws IOException {
        abstractC3897k1.mo17525s(abstractC3897k1.mo17513g(t14), interfaceC3918r1);
    }
}
