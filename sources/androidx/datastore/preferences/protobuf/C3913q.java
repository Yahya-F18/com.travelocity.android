package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC3929x;
import androidx.datastore.preferences.protobuf.C3915q1;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: ExtensionSchemaLite.java */
/* renamed from: androidx.datastore.preferences.protobuf.q */
/* loaded from: classes.dex */
public final class C3913q extends AbstractC3910p<AbstractC3929x.d> {

    /* compiled from: ExtensionSchemaLite.java */
    /* renamed from: androidx.datastore.preferences.protobuf.q$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f21662a;

        static {
            int[] iArr = new int[C3915q1.b.values().length];
            f21662a = iArr;
            try {
                iArr[C3915q1.b.f21667f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21662a[C3915q1.b.f21668g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21662a[C3915q1.b.f21669h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21662a[C3915q1.b.f21670i.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21662a[C3915q1.b.f21671j.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f21662a[C3915q1.b.f21672k.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f21662a[C3915q1.b.f21673l.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f21662a[C3915q1.b.f21674m.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f21662a[C3915q1.b.f21679r.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f21662a[C3915q1.b.f21681t.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f21662a[C3915q1.b.f21682u.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f21662a[C3915q1.b.f21683v.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f21662a[C3915q1.b.f21684w.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f21662a[C3915q1.b.f21680s.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f21662a[C3915q1.b.f21678q.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f21662a[C3915q1.b.f21675n.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f21662a[C3915q1.b.f21676o.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f21662a[C3915q1.b.f21677p.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3910p
    /* renamed from: a */
    public int mo17651a(Map.Entry<?, ?> entry) {
        return ((AbstractC3929x.d) entry.getKey()).getNumber();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3910p
    /* renamed from: b */
    public Object mo17652b(C3907o c3907o, InterfaceC3911p0 interfaceC3911p0, int i14) {
        return c3907o.m17589a(interfaceC3911p0, i14);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3910p
    /* renamed from: c */
    public C3921t<AbstractC3929x.d> mo17653c(Object obj) {
        return ((AbstractC3929x.c) obj).extensions;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3910p
    /* renamed from: d */
    public C3921t<AbstractC3929x.d> mo17654d(Object obj) {
        return ((AbstractC3929x.c) obj).m17859C();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3910p
    /* renamed from: e */
    public boolean mo17655e(InterfaceC3911p0 interfaceC3911p0) {
        return interfaceC3911p0 instanceof AbstractC3929x.c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3910p
    /* renamed from: f */
    public void mo17656f(Object obj) {
        mo17653c(obj).m17797t();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3910p
    /* renamed from: g */
    public <UT, UB> UB mo17657g(InterfaceC3876d1 interfaceC3876d1, Object obj, C3907o c3907o, C3921t<AbstractC3929x.d> c3921t, UB ub4, AbstractC3897k1<UT, UB> abstractC3897k1) throws IOException {
        Object objM17789i;
        ArrayList arrayList;
        AbstractC3929x.e eVar = (AbstractC3929x.e) obj;
        int iM17864c = eVar.m17864c();
        Object objM17884h = null;
        if (eVar.f21815b.mo17804f() && eVar.f21815b.mo17805g()) {
            switch (a.f21662a[eVar.m17862a().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    interfaceC3876d1.mo17158r(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    interfaceC3876d1.mo17155o(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    interfaceC3876d1.mo17164x(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    interfaceC3876d1.mo17163w(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    interfaceC3876d1.mo17151k(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    interfaceC3876d1.mo17127B(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    interfaceC3876d1.mo17152l(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    interfaceC3876d1.mo17146f(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    interfaceC3876d1.mo17128C(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    interfaceC3876d1.mo17161u(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    interfaceC3876d1.mo17150j(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    interfaceC3876d1.mo17148h(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    interfaceC3876d1.mo17141a(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    interfaceC3876d1.mo17165y(arrayList);
                    eVar.f21815b.m17861b();
                    ub4 = (UB) C3885g1.m17289z(iM17864c, arrayList, null, ub4, abstractC3897k1);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + eVar.f21815b.mo17802d());
            }
            c3921t.m17800x(eVar.f21815b, arrayList);
            return ub4;
        }
        if (eVar.m17862a() == C3915q1.b.f21680s) {
            interfaceC3876d1.mo17126A();
            eVar.f21815b.m17861b();
            throw null;
        }
        int[] iArr = a.f21662a;
        switch (iArr[eVar.m17862a().ordinal()]) {
            case 1:
                objM17884h = Double.valueOf(interfaceC3876d1.readDouble());
                break;
            case 2:
                objM17884h = Float.valueOf(interfaceC3876d1.readFloat());
                break;
            case 3:
                objM17884h = Long.valueOf(interfaceC3876d1.mo17159s());
                break;
            case 4:
                objM17884h = Long.valueOf(interfaceC3876d1.mo17149i());
                break;
            case 5:
                objM17884h = Integer.valueOf(interfaceC3876d1.mo17126A());
                break;
            case 6:
                objM17884h = Long.valueOf(interfaceC3876d1.mo17160t());
                break;
            case 7:
                objM17884h = Integer.valueOf(interfaceC3876d1.mo17129D());
                break;
            case 8:
                objM17884h = Boolean.valueOf(interfaceC3876d1.mo17162v());
                break;
            case 9:
                objM17884h = Integer.valueOf(interfaceC3876d1.mo17143c());
                break;
            case 10:
                objM17884h = Integer.valueOf(interfaceC3876d1.mo17132G());
                break;
            case 11:
                objM17884h = Long.valueOf(interfaceC3876d1.mo17142b());
                break;
            case 12:
                objM17884h = Integer.valueOf(interfaceC3876d1.mo17145e());
                break;
            case 13:
                objM17884h = Long.valueOf(interfaceC3876d1.mo17130E());
                break;
            case 14:
                throw new IllegalStateException("Shouldn't reach here.");
            case 15:
                objM17884h = interfaceC3876d1.mo17147g();
                break;
            case 16:
                objM17884h = interfaceC3876d1.mo17131F();
                break;
            case 17:
                objM17884h = interfaceC3876d1.mo17138M(eVar.m17863b().getClass(), c3907o);
                break;
            case 18:
                objM17884h = interfaceC3876d1.mo17135J(eVar.m17863b().getClass(), c3907o);
                break;
        }
        if (eVar.m17865d()) {
            c3921t.m17786a(eVar.f21815b, objM17884h);
            return ub4;
        }
        int i14 = iArr[eVar.m17862a().ordinal()];
        if ((i14 == 17 || i14 == 18) && (objM17789i = c3921t.m17789i(eVar.f21815b)) != null) {
            objM17884h = C3933z.m17884h(objM17789i, objM17884h);
        }
        c3921t.m17800x(eVar.f21815b, objM17884h);
        return ub4;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3910p
    /* renamed from: h */
    public void mo17658h(InterfaceC3876d1 interfaceC3876d1, Object obj, C3907o c3907o, C3921t<AbstractC3929x.d> c3921t) throws IOException {
        AbstractC3929x.e eVar = (AbstractC3929x.e) obj;
        c3921t.m17800x(eVar.f21815b, interfaceC3876d1.mo17135J(eVar.m17863b().getClass(), c3907o));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3910p
    /* renamed from: i */
    public void mo17659i(AbstractC3886h abstractC3886h, Object obj, C3907o c3907o, C3921t<AbstractC3929x.d> c3921t) throws IOException {
        AbstractC3929x.e eVar = (AbstractC3929x.e) obj;
        InterfaceC3911p0 interfaceC3911p0BuildPartial = eVar.m17863b().newBuilderForType().buildPartial();
        AbstractC3877e abstractC3877eM17167P = AbstractC3877e.m17167P(ByteBuffer.wrap(abstractC3886h.m17301B()), true);
        C3867a1.m17081a().m17082b(interfaceC3911p0BuildPartial, abstractC3877eM17167P, c3907o);
        c3921t.m17800x(eVar.f21815b, interfaceC3911p0BuildPartial);
        if (abstractC3877eM17167P.mo17153m() != Integer.MAX_VALUE) {
            throw InvalidProtocolBufferException.m17055a();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3910p
    /* renamed from: j */
    public void mo17660j(InterfaceC3918r1 interfaceC3918r1, Map.Entry<?, ?> entry) throws IOException {
        AbstractC3929x.d dVar = (AbstractC3929x.d) entry.getKey();
        if (!dVar.mo17804f()) {
            switch (a.f21662a[dVar.mo17802d().ordinal()]) {
                case 1:
                    interfaceC3918r1.mo17498z(dVar.getNumber(), ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    interfaceC3918r1.mo17457F(dVar.getNumber(), ((Float) entry.getValue()).floatValue());
                    break;
                case 3:
                    interfaceC3918r1.mo17454C(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    interfaceC3918r1.mo17477e(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    interfaceC3918r1.mo17479g(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 6:
                    interfaceC3918r1.mo17485m(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 7:
                    interfaceC3918r1.mo17475c(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 8:
                    interfaceC3918r1.mo17486n(dVar.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 9:
                    interfaceC3918r1.mo17483k(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 10:
                    interfaceC3918r1.mo17487o(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 11:
                    interfaceC3918r1.mo17495w(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 12:
                    interfaceC3918r1.mo17460I(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    interfaceC3918r1.mo17482j(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    interfaceC3918r1.mo17479g(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 15:
                    interfaceC3918r1.mo17461J(dVar.getNumber(), (AbstractC3886h) entry.getValue());
                    break;
                case 16:
                    interfaceC3918r1.mo17476d(dVar.getNumber(), (String) entry.getValue());
                    break;
                case 17:
                    interfaceC3918r1.mo17465N(dVar.getNumber(), entry.getValue(), C3867a1.m17081a().m17084d(entry.getValue().getClass()));
                    break;
                case 18:
                    interfaceC3918r1.mo17462K(dVar.getNumber(), entry.getValue(), C3867a1.m17081a().m17084d(entry.getValue().getClass()));
                    break;
            }
        }
        switch (a.f21662a[dVar.mo17802d().ordinal()]) {
            case 1:
                C3885g1.m17248P(dVar.getNumber(), (List) entry.getValue(), interfaceC3918r1, dVar.mo17805g());
                break;
            case 2:
                C3885g1.m17252T(dVar.getNumber(), (List) entry.getValue(), interfaceC3918r1, dVar.mo17805g());
                break;
            case 3:
                C3885g1.m17255W(dVar.getNumber(), (List) entry.getValue(), interfaceC3918r1, dVar.mo17805g());
                break;
            case 4:
                C3885g1.m17268e0(dVar.getNumber(), (List) entry.getValue(), interfaceC3918r1, dVar.mo17805g());
                break;
            case 5:
                C3885g1.m17254V(dVar.getNumber(), (List) entry.getValue(), interfaceC3918r1, dVar.mo17805g());
                break;
            case 6:
                C3885g1.m17251S(dVar.getNumber(), (List) entry.getValue(), interfaceC3918r1, dVar.mo17805g());
                break;
            case 7:
                C3885g1.m17250R(dVar.getNumber(), (List) entry.getValue(), interfaceC3918r1, dVar.mo17805g());
                break;
            case 8:
                C3885g1.m17246N(dVar.getNumber(), (List) entry.getValue(), interfaceC3918r1, dVar.mo17805g());
                break;
            case 9:
                C3885g1.m17266d0(dVar.getNumber(), (List) entry.getValue(), interfaceC3918r1, dVar.mo17805g());
                break;
            case 10:
                C3885g1.m17257Y(dVar.getNumber(), (List) entry.getValue(), interfaceC3918r1, dVar.mo17805g());
                break;
            case 11:
                C3885g1.m17258Z(dVar.getNumber(), (List) entry.getValue(), interfaceC3918r1, dVar.mo17805g());
                break;
            case 12:
                C3885g1.m17260a0(dVar.getNumber(), (List) entry.getValue(), interfaceC3918r1, dVar.mo17805g());
                break;
            case 13:
                C3885g1.m17262b0(dVar.getNumber(), (List) entry.getValue(), interfaceC3918r1, dVar.mo17805g());
                break;
            case 14:
                C3885g1.m17254V(dVar.getNumber(), (List) entry.getValue(), interfaceC3918r1, dVar.mo17805g());
                break;
            case 15:
                C3885g1.m17247O(dVar.getNumber(), (List) entry.getValue(), interfaceC3918r1);
                break;
            case 16:
                C3885g1.m17264c0(dVar.getNumber(), (List) entry.getValue(), interfaceC3918r1);
                break;
            case 17:
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    C3885g1.m17253U(dVar.getNumber(), (List) entry.getValue(), interfaceC3918r1, C3867a1.m17081a().m17084d(list.get(0).getClass()));
                    break;
                }
                break;
            case 18:
                List list2 = (List) entry.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    C3885g1.m17256X(dVar.getNumber(), (List) entry.getValue(), interfaceC3918r1, C3867a1.m17081a().m17084d(list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }
}
