package com.google.protobuf;

import com.google.protobuf.AbstractC19527x;
import com.google.protobuf.C19523v1;
import com.google.protobuf.InterfaceC19513s0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: ExtensionSchemaLite.java */
/* renamed from: com.google.protobuf.q */
/* loaded from: classes11.dex */
public final class C19506q extends AbstractC19503p<AbstractC19527x.d> {

    /* compiled from: ExtensionSchemaLite.java */
    /* renamed from: com.google.protobuf.q$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f64551a;

        static {
            int[] iArr = new int[C19523v1.b.values().length];
            f64551a = iArr;
            try {
                iArr[C19523v1.b.f64692f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f64551a[C19523v1.b.f64693g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f64551a[C19523v1.b.f64694h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f64551a[C19523v1.b.f64695i.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f64551a[C19523v1.b.f64696j.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f64551a[C19523v1.b.f64697k.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f64551a[C19523v1.b.f64698l.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f64551a[C19523v1.b.f64699m.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f64551a[C19523v1.b.f64704r.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f64551a[C19523v1.b.f64706t.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f64551a[C19523v1.b.f64707u.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f64551a[C19523v1.b.f64708v.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f64551a[C19523v1.b.f64709w.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f64551a[C19523v1.b.f64705s.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f64551a[C19523v1.b.f64703q.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f64551a[C19523v1.b.f64700n.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f64551a[C19523v1.b.f64701o.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f64551a[C19523v1.b.f64702p.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    @Override // com.google.protobuf.AbstractC19503p
    /* renamed from: a */
    public int mo54692a(Map.Entry<?, ?> entry) {
        return ((AbstractC19527x.d) entry.getKey()).getNumber();
    }

    @Override // com.google.protobuf.AbstractC19503p
    /* renamed from: b */
    public Object mo54693b(C19500o c19500o, InterfaceC19513s0 interfaceC19513s0, int i14) {
        return c19500o.m54685a(interfaceC19513s0, i14);
    }

    @Override // com.google.protobuf.AbstractC19503p
    /* renamed from: c */
    public C19515t<AbstractC19527x.d> mo54694c(Object obj) {
        return ((AbstractC19527x.c) obj).extensions;
    }

    @Override // com.google.protobuf.AbstractC19503p
    /* renamed from: d */
    public C19515t<AbstractC19527x.d> mo54695d(Object obj) {
        return ((AbstractC19527x.c) obj).m55040b();
    }

    @Override // com.google.protobuf.AbstractC19503p
    /* renamed from: e */
    public boolean mo54696e(InterfaceC19513s0 interfaceC19513s0) {
        return interfaceC19513s0 instanceof AbstractC19527x.c;
    }

    @Override // com.google.protobuf.AbstractC19503p
    /* renamed from: f */
    public void mo54697f(Object obj) {
        mo54694c(obj).m54796u();
    }

    @Override // com.google.protobuf.AbstractC19503p
    /* renamed from: g */
    public <UT, UB> UB mo54698g(Object obj, InterfaceC19481h1 interfaceC19481h1, Object obj2, C19500o c19500o, C19515t<AbstractC19527x.d> c19515t, UB ub4, AbstractC19505p1<UT, UB> abstractC19505p1) throws IOException {
        Object objValueOf;
        Object objM54788i;
        ArrayList arrayList;
        AbstractC19527x.e eVar = (AbstractC19527x.e) obj2;
        int iM55045d = eVar.m55045d();
        if (eVar.f64741d.mo54804f() && eVar.f64741d.mo54805g()) {
            switch (a.f64551a[eVar.m55043b().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    interfaceC19481h1.mo54336r(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    interfaceC19481h1.mo54333o(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    interfaceC19481h1.mo54342x(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    interfaceC19481h1.mo54341w(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    interfaceC19481h1.mo54329k(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    interfaceC19481h1.mo54305B(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    interfaceC19481h1.mo54330l(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    interfaceC19481h1.mo54324f(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    interfaceC19481h1.mo54306C(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    interfaceC19481h1.mo54339u(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    interfaceC19481h1.mo54328j(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    interfaceC19481h1.mo54326h(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    interfaceC19481h1.mo54319a(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    interfaceC19481h1.mo54343y(arrayList);
                    ub4 = (UB) C19493l1.m54629z(obj, iM55045d, arrayList, eVar.f64741d.m55042b(), ub4, abstractC19505p1);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + eVar.f64741d.mo54802d());
            }
            c19515t.m54799y(eVar.f64741d, arrayList);
            return ub4;
        }
        if (eVar.m55043b() != C19523v1.b.f64705s) {
            switch (a.f64551a[eVar.m55043b().ordinal()]) {
                case 1:
                    objValueOf = Double.valueOf(interfaceC19481h1.readDouble());
                    break;
                case 2:
                    objValueOf = Float.valueOf(interfaceC19481h1.readFloat());
                    break;
                case 3:
                    objValueOf = Long.valueOf(interfaceC19481h1.mo54337s());
                    break;
                case 4:
                    objValueOf = Long.valueOf(interfaceC19481h1.mo54327i());
                    break;
                case 5:
                    objValueOf = Integer.valueOf(interfaceC19481h1.mo54304A());
                    break;
                case 6:
                    objValueOf = Long.valueOf(interfaceC19481h1.mo54338t());
                    break;
                case 7:
                    objValueOf = Integer.valueOf(interfaceC19481h1.mo54307D());
                    break;
                case 8:
                    objValueOf = Boolean.valueOf(interfaceC19481h1.mo54340v());
                    break;
                case 9:
                    objValueOf = Integer.valueOf(interfaceC19481h1.mo54321c());
                    break;
                case 10:
                    objValueOf = Integer.valueOf(interfaceC19481h1.mo54310G());
                    break;
                case 11:
                    objValueOf = Long.valueOf(interfaceC19481h1.mo54320b());
                    break;
                case 12:
                    objValueOf = Integer.valueOf(interfaceC19481h1.mo54323e());
                    break;
                case 13:
                    objValueOf = Long.valueOf(interfaceC19481h1.mo54308E());
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    objValueOf = interfaceC19481h1.mo54325g();
                    break;
                case 16:
                    objValueOf = interfaceC19481h1.mo54309F();
                    break;
                case 17:
                    if (!eVar.m55046e()) {
                        Object objM54788i2 = c19515t.m54788i(eVar.f64741d);
                        if (objM54788i2 instanceof AbstractC19527x) {
                            InterfaceC19487j1 interfaceC19487j1M54232d = C19472e1.m54229a().m54232d(objM54788i2);
                            if (!((AbstractC19527x) objM54788i2).isMutable()) {
                                Object objMo54497f = interfaceC19487j1M54232d.mo54497f();
                                interfaceC19487j1M54232d.mo54492a(objMo54497f, objM54788i2);
                                c19515t.m54799y(eVar.f64741d, objMo54497f);
                                objM54788i2 = objMo54497f;
                            }
                            interfaceC19481h1.mo54313J(objM54788i2, interfaceC19487j1M54232d, c19500o);
                            return ub4;
                        }
                    }
                    objValueOf = interfaceC19481h1.mo54317N(eVar.m55044c().getClass(), c19500o);
                    break;
                case 18:
                    if (!eVar.m55046e()) {
                        Object objM54788i3 = c19515t.m54788i(eVar.f64741d);
                        if (objM54788i3 instanceof AbstractC19527x) {
                            InterfaceC19487j1 interfaceC19487j1M54232d2 = C19472e1.m54229a().m54232d(objM54788i3);
                            if (!((AbstractC19527x) objM54788i3).isMutable()) {
                                Object objMo54497f2 = interfaceC19487j1M54232d2.mo54497f();
                                interfaceC19487j1M54232d2.mo54492a(objMo54497f2, objM54788i3);
                                c19515t.m54799y(eVar.f64741d, objMo54497f2);
                                objM54788i3 = objMo54497f2;
                            }
                            interfaceC19481h1.mo54314K(objM54788i3, interfaceC19487j1M54232d2, c19500o);
                            return ub4;
                        }
                    }
                    objValueOf = interfaceC19481h1.mo54318O(eVar.m55044c().getClass(), c19500o);
                    break;
                default:
                    objValueOf = null;
                    break;
            }
        } else {
            int iMo54304A = interfaceC19481h1.mo54304A();
            if (eVar.f64741d.m55042b().findValueByNumber(iMo54304A) == null) {
                return (UB) C19493l1.m54583J(obj, iM55045d, iMo54304A, ub4, abstractC19505p1);
            }
            objValueOf = Integer.valueOf(iMo54304A);
        }
        if (eVar.m55046e()) {
            c19515t.m54785a(eVar.f64741d, objValueOf);
            return ub4;
        }
        int i14 = a.f64551a[eVar.m55043b().ordinal()];
        if ((i14 == 17 || i14 == 18) && (objM54788i = c19515t.m54788i(eVar.f64741d)) != null) {
            objValueOf = C19531z.m55066h(objM54788i, objValueOf);
        }
        c19515t.m54799y(eVar.f64741d, objValueOf);
        return ub4;
    }

    @Override // com.google.protobuf.AbstractC19503p
    /* renamed from: h */
    public void mo54699h(InterfaceC19481h1 interfaceC19481h1, Object obj, C19500o c19500o, C19515t<AbstractC19527x.d> c19515t) throws IOException {
        AbstractC19527x.e eVar = (AbstractC19527x.e) obj;
        c19515t.m54799y(eVar.f64741d, interfaceC19481h1.mo54318O(eVar.m55044c().getClass(), c19500o));
    }

    @Override // com.google.protobuf.AbstractC19503p
    /* renamed from: i */
    public void mo54700i(AbstractC19479h abstractC19479h, Object obj, C19500o c19500o, C19515t<AbstractC19527x.d> c19515t) throws IOException {
        AbstractC19527x.e eVar = (AbstractC19527x.e) obj;
        InterfaceC19513s0.a aVarNewBuilderForType = eVar.m55044c().newBuilderForType();
        AbstractC19482i abstractC19482iMo54150G = abstractC19479h.mo54150G();
        aVarNewBuilderForType.mergeFrom(abstractC19482iMo54150G, c19500o);
        c19515t.m54799y(eVar.f64741d, aVarNewBuilderForType.buildPartial());
        abstractC19482iMo54150G.mo54367a(0);
    }

    @Override // com.google.protobuf.AbstractC19503p
    /* renamed from: j */
    public void mo54701j(InterfaceC19526w1 interfaceC19526w1, Map.Entry<?, ?> entry) throws IOException {
        AbstractC19527x.d dVar = (AbstractC19527x.d) entry.getKey();
        if (!dVar.mo54804f()) {
            switch (a.f64551a[dVar.mo54802d().ordinal()]) {
                case 1:
                    interfaceC19526w1.mo54549z(dVar.getNumber(), ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    interfaceC19526w1.mo54508F(dVar.getNumber(), ((Float) entry.getValue()).floatValue());
                    break;
                case 3:
                    interfaceC19526w1.mo54505C(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    interfaceC19526w1.mo54528e(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    interfaceC19526w1.mo54530g(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 6:
                    interfaceC19526w1.mo54536m(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 7:
                    interfaceC19526w1.mo54526c(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 8:
                    interfaceC19526w1.mo54537n(dVar.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 9:
                    interfaceC19526w1.mo54534k(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 10:
                    interfaceC19526w1.mo54538o(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 11:
                    interfaceC19526w1.mo54546w(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 12:
                    interfaceC19526w1.mo54511I(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    interfaceC19526w1.mo54533j(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    interfaceC19526w1.mo54530g(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 15:
                    interfaceC19526w1.mo54512J(dVar.getNumber(), (AbstractC19479h) entry.getValue());
                    break;
                case 16:
                    interfaceC19526w1.mo54527d(dVar.getNumber(), (String) entry.getValue());
                    break;
                case 17:
                    interfaceC19526w1.mo54515M(dVar.getNumber(), entry.getValue(), C19472e1.m54229a().m54231c(entry.getValue().getClass()));
                    break;
                case 18:
                    interfaceC19526w1.mo54517O(dVar.getNumber(), entry.getValue(), C19472e1.m54229a().m54231c(entry.getValue().getClass()));
                    break;
            }
        }
        switch (a.f64551a[dVar.mo54802d().ordinal()]) {
            case 1:
                C19493l1.m54588O(dVar.getNumber(), (List) entry.getValue(), interfaceC19526w1, dVar.mo54805g());
                break;
            case 2:
                C19493l1.m54592S(dVar.getNumber(), (List) entry.getValue(), interfaceC19526w1, dVar.mo54805g());
                break;
            case 3:
                C19493l1.m54595V(dVar.getNumber(), (List) entry.getValue(), interfaceC19526w1, dVar.mo54805g());
                break;
            case 4:
                C19493l1.m54607d0(dVar.getNumber(), (List) entry.getValue(), interfaceC19526w1, dVar.mo54805g());
                break;
            case 5:
                C19493l1.m54594U(dVar.getNumber(), (List) entry.getValue(), interfaceC19526w1, dVar.mo54805g());
                break;
            case 6:
                C19493l1.m54591R(dVar.getNumber(), (List) entry.getValue(), interfaceC19526w1, dVar.mo54805g());
                break;
            case 7:
                C19493l1.m54590Q(dVar.getNumber(), (List) entry.getValue(), interfaceC19526w1, dVar.mo54805g());
                break;
            case 8:
                C19493l1.m54586M(dVar.getNumber(), (List) entry.getValue(), interfaceC19526w1, dVar.mo54805g());
                break;
            case 9:
                C19493l1.m54605c0(dVar.getNumber(), (List) entry.getValue(), interfaceC19526w1, dVar.mo54805g());
                break;
            case 10:
                C19493l1.m54597X(dVar.getNumber(), (List) entry.getValue(), interfaceC19526w1, dVar.mo54805g());
                break;
            case 11:
                C19493l1.m54598Y(dVar.getNumber(), (List) entry.getValue(), interfaceC19526w1, dVar.mo54805g());
                break;
            case 12:
                C19493l1.m54599Z(dVar.getNumber(), (List) entry.getValue(), interfaceC19526w1, dVar.mo54805g());
                break;
            case 13:
                C19493l1.m54601a0(dVar.getNumber(), (List) entry.getValue(), interfaceC19526w1, dVar.mo54805g());
                break;
            case 14:
                C19493l1.m54594U(dVar.getNumber(), (List) entry.getValue(), interfaceC19526w1, dVar.mo54805g());
                break;
            case 15:
                C19493l1.m54587N(dVar.getNumber(), (List) entry.getValue(), interfaceC19526w1);
                break;
            case 16:
                C19493l1.m54603b0(dVar.getNumber(), (List) entry.getValue(), interfaceC19526w1);
                break;
            case 17:
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    C19493l1.m54593T(dVar.getNumber(), (List) entry.getValue(), interfaceC19526w1, C19472e1.m54229a().m54231c(list.get(0).getClass()));
                    break;
                }
                break;
            case 18:
                List list2 = (List) entry.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    C19493l1.m54596W(dVar.getNumber(), (List) entry.getValue(), interfaceC19526w1, C19472e1.m54229a().m54231c(list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }
}
