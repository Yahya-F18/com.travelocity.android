package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.AbstractC19284y;
import com.google.crypto.tink.shaded.protobuf.C19270r1;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: ExtensionSchemaLite.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.r */
/* loaded from: classes10.dex */
public final class C19268r extends AbstractC19265q<AbstractC19284y.d> {

    /* compiled from: ExtensionSchemaLite.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.r$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f63621a;

        static {
            int[] iArr = new int[C19270r1.b.values().length];
            f63621a = iArr;
            try {
                iArr[C19270r1.b.f63626f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f63621a[C19270r1.b.f63627g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f63621a[C19270r1.b.f63628h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f63621a[C19270r1.b.f63629i.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f63621a[C19270r1.b.f63630j.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f63621a[C19270r1.b.f63631k.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f63621a[C19270r1.b.f63632l.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f63621a[C19270r1.b.f63633m.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f63621a[C19270r1.b.f63638r.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f63621a[C19270r1.b.f63640t.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f63621a[C19270r1.b.f63641u.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f63621a[C19270r1.b.f63642v.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f63621a[C19270r1.b.f63643w.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f63621a[C19270r1.b.f63639s.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f63621a[C19270r1.b.f63637q.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f63621a[C19270r1.b.f63634n.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f63621a[C19270r1.b.f63635o.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f63621a[C19270r1.b.f63636p.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19265q
    /* renamed from: a */
    public int mo53006a(Map.Entry<?, ?> entry) {
        return ((AbstractC19284y.d) entry.getKey()).getNumber();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19265q
    /* renamed from: b */
    public Object mo53007b(C19262p c19262p, InterfaceC19266q0 interfaceC19266q0, int i14) {
        return c19262p.m52944a(interfaceC19266q0, i14);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19265q
    /* renamed from: c */
    public C19276u<AbstractC19284y.d> mo53008c(Object obj) {
        return ((AbstractC19284y.c) obj).extensions;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19265q
    /* renamed from: d */
    public C19276u<AbstractC19284y.d> mo53009d(Object obj) {
        return ((AbstractC19284y.c) obj).m53222C();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19265q
    /* renamed from: e */
    public boolean mo53010e(InterfaceC19266q0 interfaceC19266q0) {
        return interfaceC19266q0 instanceof AbstractC19284y.c;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19265q
    /* renamed from: f */
    public void mo53011f(Object obj) {
        mo53008c(obj).m53156s();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19265q
    /* renamed from: g */
    public <UT, UB> UB mo53012g(InterfaceC19231e1 interfaceC19231e1, Object obj, C19262p c19262p, C19276u<AbstractC19284y.d> c19276u, UB ub4, AbstractC19252l1<UT, UB> abstractC19252l1) throws IOException {
        Object objValueOf;
        Object objM53148i;
        ArrayList arrayList;
        AbstractC19284y.e eVar = (AbstractC19284y.e) obj;
        int iM53227c = eVar.m53227c();
        if (eVar.f63775b.mo53163f() && eVar.f63775b.mo53164g()) {
            switch (a.f63621a[eVar.m53225a().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    interfaceC19231e1.mo52540r(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    interfaceC19231e1.mo52537o(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    interfaceC19231e1.mo52546x(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    interfaceC19231e1.mo52545w(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    interfaceC19231e1.mo52533k(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    interfaceC19231e1.mo52509B(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    interfaceC19231e1.mo52534l(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    interfaceC19231e1.mo52528f(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    interfaceC19231e1.mo52510C(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    interfaceC19231e1.mo52543u(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    interfaceC19231e1.mo52532j(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    interfaceC19231e1.mo52530h(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    interfaceC19231e1.mo52523a(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    interfaceC19231e1.mo52547y(arrayList);
                    ub4 = (UB) C19240h1.m52671z(iM53227c, arrayList, eVar.f63775b.m53224b(), ub4, abstractC19252l1);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + eVar.f63775b.mo53161d());
            }
            c19276u.m53159w(eVar.f63775b, arrayList);
            return ub4;
        }
        if (eVar.m53225a() != C19270r1.b.f63639s) {
            switch (a.f63621a[eVar.m53225a().ordinal()]) {
                case 1:
                    objValueOf = Double.valueOf(interfaceC19231e1.readDouble());
                    break;
                case 2:
                    objValueOf = Float.valueOf(interfaceC19231e1.readFloat());
                    break;
                case 3:
                    objValueOf = Long.valueOf(interfaceC19231e1.mo52541s());
                    break;
                case 4:
                    objValueOf = Long.valueOf(interfaceC19231e1.mo52531i());
                    break;
                case 5:
                    objValueOf = Integer.valueOf(interfaceC19231e1.mo52508A());
                    break;
                case 6:
                    objValueOf = Long.valueOf(interfaceC19231e1.mo52542t());
                    break;
                case 7:
                    objValueOf = Integer.valueOf(interfaceC19231e1.mo52511D());
                    break;
                case 8:
                    objValueOf = Boolean.valueOf(interfaceC19231e1.mo52544v());
                    break;
                case 9:
                    objValueOf = Integer.valueOf(interfaceC19231e1.mo52525c());
                    break;
                case 10:
                    objValueOf = Integer.valueOf(interfaceC19231e1.mo52514G());
                    break;
                case 11:
                    objValueOf = Long.valueOf(interfaceC19231e1.mo52524b());
                    break;
                case 12:
                    objValueOf = Integer.valueOf(interfaceC19231e1.mo52527e());
                    break;
                case 13:
                    objValueOf = Long.valueOf(interfaceC19231e1.mo52512E());
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    objValueOf = interfaceC19231e1.mo52529g();
                    break;
                case 16:
                    objValueOf = interfaceC19231e1.mo52513F();
                    break;
                case 17:
                    objValueOf = interfaceC19231e1.mo52517J(eVar.m53226b().getClass(), c19262p);
                    break;
                case 18:
                    objValueOf = interfaceC19231e1.mo52521N(eVar.m53226b().getClass(), c19262p);
                    break;
                default:
                    objValueOf = null;
                    break;
            }
        } else {
            int iMo52508A = interfaceC19231e1.mo52508A();
            if (eVar.f63775b.m53224b().findValueByNumber(iMo52508A) == null) {
                return (UB) C19240h1.m52626L(iM53227c, iMo52508A, ub4, abstractC19252l1);
            }
            objValueOf = Integer.valueOf(iMo52508A);
        }
        if (eVar.m53228d()) {
            c19276u.m53145a(eVar.f63775b, objValueOf);
            return ub4;
        }
        int i14 = a.f63621a[eVar.m53225a().ordinal()];
        if ((i14 == 17 || i14 == 18) && (objM53148i = c19276u.m53148i(eVar.f63775b)) != null) {
            objValueOf = C19218a0.m52419h(objM53148i, objValueOf);
        }
        c19276u.m53159w(eVar.f63775b, objValueOf);
        return ub4;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19265q
    /* renamed from: h */
    public void mo53013h(InterfaceC19231e1 interfaceC19231e1, Object obj, C19262p c19262p, C19276u<AbstractC19284y.d> c19276u) throws IOException {
        AbstractC19284y.e eVar = (AbstractC19284y.e) obj;
        c19276u.m53159w(eVar.f63775b, interfaceC19231e1.mo52521N(eVar.m53226b().getClass(), c19262p));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19265q
    /* renamed from: i */
    public void mo53014i(AbstractC19241i abstractC19241i, Object obj, C19262p c19262p, C19276u<AbstractC19284y.d> c19276u) throws IOException {
        AbstractC19284y.e eVar = (AbstractC19284y.e) obj;
        InterfaceC19266q0 interfaceC19266q0BuildPartial = eVar.m53226b().newBuilderForType().buildPartial();
        AbstractC19232f abstractC19232fM52549P = AbstractC19232f.m52549P(ByteBuffer.wrap(abstractC19241i.m52683B()), true);
        C19222b1.m52431a().m52432b(interfaceC19266q0BuildPartial, abstractC19232fM52549P, c19262p);
        c19276u.m53159w(eVar.f63775b, interfaceC19266q0BuildPartial);
        if (abstractC19232fM52549P.mo52535m() != Integer.MAX_VALUE) {
            throw InvalidProtocolBufferException.m52392a();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19265q
    /* renamed from: j */
    public void mo53015j(InterfaceC19273s1 interfaceC19273s1, Map.Entry<?, ?> entry) throws IOException {
        AbstractC19284y.d dVar = (AbstractC19284y.d) entry.getKey();
        if (!dVar.mo53163f()) {
            switch (a.f63621a[dVar.mo53161d().ordinal()]) {
                case 1:
                    interfaceC19273s1.mo52854z(dVar.getNumber(), ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    interfaceC19273s1.mo52817F(dVar.getNumber(), ((Float) entry.getValue()).floatValue());
                    break;
                case 3:
                    interfaceC19273s1.mo52814C(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    interfaceC19273s1.mo52833e(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    interfaceC19273s1.mo52835g(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 6:
                    interfaceC19273s1.mo52841m(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 7:
                    interfaceC19273s1.mo52831c(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 8:
                    interfaceC19273s1.mo52842n(dVar.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 9:
                    interfaceC19273s1.mo52839k(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 10:
                    interfaceC19273s1.mo52843o(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 11:
                    interfaceC19273s1.mo52851w(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 12:
                    interfaceC19273s1.mo52820I(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    interfaceC19273s1.mo52838j(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    interfaceC19273s1.mo52835g(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 15:
                    interfaceC19273s1.mo52826O(dVar.getNumber(), (AbstractC19241i) entry.getValue());
                    break;
                case 16:
                    interfaceC19273s1.mo52832d(dVar.getNumber(), (String) entry.getValue());
                    break;
                case 17:
                    interfaceC19273s1.mo52822K(dVar.getNumber(), entry.getValue(), C19222b1.m52431a().m52434d(entry.getValue().getClass()));
                    break;
                case 18:
                    interfaceC19273s1.mo52824M(dVar.getNumber(), entry.getValue(), C19222b1.m52431a().m52434d(entry.getValue().getClass()));
                    break;
            }
        }
        switch (a.f63621a[dVar.mo53161d().ordinal()]) {
            case 1:
                C19240h1.m52630P(dVar.getNumber(), (List) entry.getValue(), interfaceC19273s1, dVar.mo53164g());
                break;
            case 2:
                C19240h1.m52634T(dVar.getNumber(), (List) entry.getValue(), interfaceC19273s1, dVar.mo53164g());
                break;
            case 3:
                C19240h1.m52637W(dVar.getNumber(), (List) entry.getValue(), interfaceC19273s1, dVar.mo53164g());
                break;
            case 4:
                C19240h1.m52650e0(dVar.getNumber(), (List) entry.getValue(), interfaceC19273s1, dVar.mo53164g());
                break;
            case 5:
                C19240h1.m52636V(dVar.getNumber(), (List) entry.getValue(), interfaceC19273s1, dVar.mo53164g());
                break;
            case 6:
                C19240h1.m52633S(dVar.getNumber(), (List) entry.getValue(), interfaceC19273s1, dVar.mo53164g());
                break;
            case 7:
                C19240h1.m52632R(dVar.getNumber(), (List) entry.getValue(), interfaceC19273s1, dVar.mo53164g());
                break;
            case 8:
                C19240h1.m52628N(dVar.getNumber(), (List) entry.getValue(), interfaceC19273s1, dVar.mo53164g());
                break;
            case 9:
                C19240h1.m52648d0(dVar.getNumber(), (List) entry.getValue(), interfaceC19273s1, dVar.mo53164g());
                break;
            case 10:
                C19240h1.m52639Y(dVar.getNumber(), (List) entry.getValue(), interfaceC19273s1, dVar.mo53164g());
                break;
            case 11:
                C19240h1.m52640Z(dVar.getNumber(), (List) entry.getValue(), interfaceC19273s1, dVar.mo53164g());
                break;
            case 12:
                C19240h1.m52642a0(dVar.getNumber(), (List) entry.getValue(), interfaceC19273s1, dVar.mo53164g());
                break;
            case 13:
                C19240h1.m52644b0(dVar.getNumber(), (List) entry.getValue(), interfaceC19273s1, dVar.mo53164g());
                break;
            case 14:
                C19240h1.m52636V(dVar.getNumber(), (List) entry.getValue(), interfaceC19273s1, dVar.mo53164g());
                break;
            case 15:
                C19240h1.m52629O(dVar.getNumber(), (List) entry.getValue(), interfaceC19273s1);
                break;
            case 16:
                C19240h1.m52646c0(dVar.getNumber(), (List) entry.getValue(), interfaceC19273s1);
                break;
            case 17:
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    C19240h1.m52635U(dVar.getNumber(), (List) entry.getValue(), interfaceC19273s1, C19222b1.m52431a().m52434d(list.get(0).getClass()));
                    break;
                }
                break;
            case 18:
                List list2 = (List) entry.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    C19240h1.m52638X(dVar.getNumber(), (List) entry.getValue(), interfaceC19273s1, C19222b1.m52431a().m52434d(list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }
}
