package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import bv3.C7058a;
import bv3.C7060b;
import bv3.C7062c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.load.java.AbstractAnnotationTypeQualifierResolver;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.JavaDefaultQualifiers;
import kotlin.reflect.jvm.internal.impl.load.java.JavaTypeQualifiersByElementType;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import org.jetbrains.annotations.NotNull;

/* compiled from: AbstractSignatureParts.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public abstract class AbstractSignatureParts<TAnnotation> {

    /* compiled from: AbstractSignatureParts.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$a */
    public static final class C41192a {

        /* renamed from: a */
        public final KotlinTypeMarker f161881a;

        /* renamed from: b */
        public final JavaTypeQualifiersByElementType f161882b;

        /* renamed from: c */
        public final TypeParameterMarker f161883c;

        public C41192a(KotlinTypeMarker kotlinTypeMarker, JavaTypeQualifiersByElementType javaTypeQualifiersByElementType, TypeParameterMarker typeParameterMarker) {
            this.f161881a = kotlinTypeMarker;
            this.f161882b = javaTypeQualifiersByElementType;
            this.f161883c = typeParameterMarker;
        }

        /* renamed from: a */
        public final JavaTypeQualifiersByElementType m126096a() {
            return this.f161882b;
        }

        /* renamed from: b */
        public final KotlinTypeMarker m126097b() {
            return this.f161881a;
        }

        /* renamed from: c */
        public final TypeParameterMarker m126098c() {
            return this.f161883c;
        }
    }

    /* renamed from: I */
    public static final Iterable m126079I(AbstractSignatureParts abstractSignatureParts, TypeSystemContext typeSystemContext, C41192a it) {
        KotlinTypeMarker kotlinTypeMarkerM126097b;
        TypeConstructorMarker typeConstructorMarkerMo128707H;
        List<TypeParameterMarker> listMo128694A0;
        C41192a c41192a;
        KotlinTypeMarker kotlinTypeMarkerM126097b2;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((abstractSignatureParts.mo30141z() && (kotlinTypeMarkerM126097b2 = it.m126097b()) != null && typeSystemContext.mo128760p(kotlinTypeMarkerM126097b2)) || (kotlinTypeMarkerM126097b = it.m126097b()) == null || (typeConstructorMarkerMo128707H = typeSystemContext.mo128707H(kotlinTypeMarkerM126097b)) == null || (listMo128694A0 = typeSystemContext.mo128694A0(typeConstructorMarkerMo128707H)) == null) {
            return null;
        }
        List<TypeParameterMarker> list = listMo128694A0;
        List<TypeArgumentMarker> listMo128739e0 = typeSystemContext.mo128739e0(it.m126097b());
        Iterator<T> it4 = list.iterator();
        Iterator<T> it5 = listMo128739e0.iterator();
        ArrayList arrayList = new ArrayList(Math.min(C41064g.m123540y(list, 10), C41064g.m123540y(listMo128739e0, 10)));
        while (it4.hasNext() && it5.hasNext()) {
            Object next = it4.next();
            TypeArgumentMarker typeArgumentMarker = (TypeArgumentMarker) it5.next();
            TypeParameterMarker typeParameterMarker = (TypeParameterMarker) next;
            if (typeSystemContext.mo128758o(typeArgumentMarker)) {
                c41192a = new C41192a(null, it.m126096a(), typeParameterMarker);
            } else {
                KotlinTypeMarker kotlinTypeMarkerMo128723T = typeSystemContext.mo128723T(typeArgumentMarker);
                c41192a = new C41192a(kotlinTypeMarkerMo128723T, abstractSignatureParts.m126088f(kotlinTypeMarkerMo128723T, it.m126096a()), typeParameterMarker);
            }
            arrayList.add(c41192a);
        }
        return arrayList;
    }

    /* renamed from: e */
    public static final JavaTypeQualifiers m126083e(TypeEnhancementInfo typeEnhancementInfo, JavaTypeQualifiers[] javaTypeQualifiersArr, int i14) {
        Map<Integer, JavaTypeQualifiers> mapM126243b;
        JavaTypeQualifiers javaTypeQualifiers;
        return (typeEnhancementInfo == null || (mapM126243b = typeEnhancementInfo.m126243b()) == null || (javaTypeQualifiers = mapM126243b.get(Integer.valueOf(i14))) == null) ? (i14 < 0 || i14 >= javaTypeQualifiersArr.length) ? JavaTypeQualifiers.f161890e.m126116a() : javaTypeQualifiersArr[i14] : javaTypeQualifiers;
    }

    /* renamed from: i */
    public static final boolean m126084i(AbstractSignatureParts abstractSignatureParts, C41192a c41192a, Object extractNullability) {
        Intrinsics.checkNotNullParameter(extractNullability, "$this$extractNullability");
        return abstractSignatureParts.mo30130l(extractNullability, c41192a.m126097b());
    }

    @NotNull
    /* renamed from: A */
    public abstract TypeSystemContext mo30120A();

    /* renamed from: B */
    public abstract boolean mo30121B(@NotNull KotlinTypeMarker kotlinTypeMarker);

    /* renamed from: C */
    public abstract boolean mo30122C();

    /* renamed from: D */
    public abstract boolean mo30123D(@NotNull KotlinTypeMarker kotlinTypeMarker, @NotNull KotlinTypeMarker kotlinTypeMarker2);

    /* renamed from: E */
    public abstract boolean mo30124E(@NotNull TypeParameterMarker typeParameterMarker);

    /* renamed from: F */
    public boolean mo30125F(@NotNull KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
        return false;
    }

    /* renamed from: G */
    public final NullabilityQualifierWithMigrationStatus m126085G(NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus, NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus2) {
        return nullabilityQualifierWithMigrationStatus == null ? nullabilityQualifierWithMigrationStatus2 : (nullabilityQualifierWithMigrationStatus2 != null && ((nullabilityQualifierWithMigrationStatus.m126132d() && !nullabilityQualifierWithMigrationStatus2.m126132d()) || ((nullabilityQualifierWithMigrationStatus.m126132d() || !nullabilityQualifierWithMigrationStatus2.m126132d()) && (nullabilityQualifierWithMigrationStatus.m126131c().compareTo(nullabilityQualifierWithMigrationStatus2.m126131c()) < 0 || nullabilityQualifierWithMigrationStatus.m126131c().compareTo(nullabilityQualifierWithMigrationStatus2.m126131c()) <= 0)))) ? nullabilityQualifierWithMigrationStatus2 : nullabilityQualifierWithMigrationStatus;
    }

    /* renamed from: H */
    public final List<C41192a> m126086H(KotlinTypeMarker kotlinTypeMarker) {
        return m126091j(new C41192a(kotlinTypeMarker, m126088f(kotlinTypeMarker, mo30135r()), null), new C7062c(this, mo30120A()));
    }

    @NotNull
    /* renamed from: d */
    public final Function1<Integer, JavaTypeQualifiers> m126087d(@NotNull KotlinTypeMarker kotlinTypeMarker, @NotNull Iterable<? extends KotlinTypeMarker> overrides, TypeEnhancementInfo typeEnhancementInfo, boolean z14) {
        int size;
        KotlinTypeMarker kotlinTypeMarkerM126097b;
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
        Intrinsics.checkNotNullParameter(overrides, "overrides");
        List<C41192a> listM126086H = m126086H(kotlinTypeMarker);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(overrides, 10));
        Iterator<? extends KotlinTypeMarker> it = overrides.iterator();
        while (it.hasNext()) {
            arrayList.add(m126086H(it.next()));
        }
        if (m126094w()) {
            size = 1;
            break;
        }
        if (mo30122C() && (!(overrides instanceof Collection) || !((Collection) overrides).isEmpty())) {
            Iterator<? extends KotlinTypeMarker> it4 = overrides.iterator();
            while (it4.hasNext()) {
                if (!mo30123D(kotlinTypeMarker, it4.next())) {
                    size = 1;
                    break;
                }
            }
        }
        size = listM126086H.size();
        JavaTypeQualifiers[] javaTypeQualifiersArr = new JavaTypeQualifiers[size];
        int i14 = 0;
        while (i14 < size) {
            JavaTypeQualifiers javaTypeQualifiersM126090h = m126090h(listM126086H.get(i14));
            ArrayList arrayList2 = new ArrayList();
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                C41192a c41192a = (C41192a) CollectionsKt.m123365x0((List) it5.next(), i14);
                JavaTypeQualifiers javaTypeQualifiersM126089g = (c41192a == null || (kotlinTypeMarkerM126097b = c41192a.m126097b()) == null) ? null : m126089g(kotlinTypeMarkerM126097b);
                if (javaTypeQualifiersM126089g != null) {
                    arrayList2.add(javaTypeQualifiersM126089g);
                }
            }
            javaTypeQualifiersArr[i14] = TypeEnhancementUtilsKt.m126253a(javaTypeQualifiersM126090h, arrayList2, i14 == 0 && mo30122C(), i14 == 0 && mo30136s(), z14);
            i14++;
        }
        return new C7060b(typeEnhancementInfo, javaTypeQualifiersArr);
    }

    /* renamed from: f */
    public final JavaTypeQualifiersByElementType m126088f(KotlinTypeMarker kotlinTypeMarker, JavaTypeQualifiersByElementType javaTypeQualifiersByElementType) {
        return mo30131m().m125476d(javaTypeQualifiersByElementType, mo30132n(kotlinTypeMarker));
    }

    /* renamed from: g */
    public final JavaTypeQualifiers m126089g(KotlinTypeMarker kotlinTypeMarker) {
        NullabilityQualifier nullabilityQualifierM126095y;
        NullabilityQualifier nullabilityQualifierM126095y2 = m126095y(kotlinTypeMarker);
        MutabilityQualifier mutabilityQualifier = null;
        if (nullabilityQualifierM126095y2 == null) {
            KotlinTypeMarker kotlinTypeMarkerMo30139v = mo30139v(kotlinTypeMarker);
            nullabilityQualifierM126095y = kotlinTypeMarkerMo30139v != null ? m126095y(kotlinTypeMarkerMo30139v) : null;
        } else {
            nullabilityQualifierM126095y = nullabilityQualifierM126095y2;
        }
        TypeSystemContext typeSystemContextMo30120A = mo30120A();
        JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.f160894a;
        if (javaToKotlinClassMap.m124716l(mo30140x(typeSystemContextMo30120A.mo128720Q(kotlinTypeMarker)))) {
            mutabilityQualifier = MutabilityQualifier.f161896d;
        } else if (javaToKotlinClassMap.m124715k(mo30140x(typeSystemContextMo30120A.mo128764r(kotlinTypeMarker)))) {
            mutabilityQualifier = MutabilityQualifier.f161897e;
        }
        return new JavaTypeQualifiers(nullabilityQualifierM126095y, mutabilityQualifier, mo30120A().mo128711J(kotlinTypeMarker) || mo30125F(kotlinTypeMarker), nullabilityQualifierM126095y != nullabilityQualifierM126095y2);
    }

    /* renamed from: h */
    public final JavaTypeQualifiers m126090h(C41192a c41192a) {
        List listM123527n;
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM126093o;
        KotlinTypeMarker kotlinTypeMarkerM126097b;
        TypeConstructorMarker typeConstructorMarkerMo128707H;
        if (c41192a.m126097b() == null) {
            TypeSystemContext typeSystemContextMo30120A = mo30120A();
            TypeParameterMarker typeParameterMarkerM126098c = c41192a.m126098c();
            if ((typeParameterMarkerM126098c != null ? typeSystemContextMo30120A.mo128735c0(typeParameterMarkerM126098c) : null) == TypeVariance.f164054e) {
                return JavaTypeQualifiers.f161890e.m126116a();
            }
        }
        boolean z14 = false;
        boolean z15 = c41192a.m126098c() == null;
        KotlinTypeMarker kotlinTypeMarkerM126097b2 = c41192a.m126097b();
        if (kotlinTypeMarkerM126097b2 == null || (listM123527n = mo30132n(kotlinTypeMarkerM126097b2)) == null) {
            listM123527n = C41063f.m123527n();
        }
        TypeSystemContext typeSystemContextMo30120A2 = mo30120A();
        KotlinTypeMarker kotlinTypeMarkerM126097b3 = c41192a.m126097b();
        TypeParameterMarker typeParameterMarkerMo128731a0 = (kotlinTypeMarkerM126097b3 == null || (typeConstructorMarkerMo128707H = typeSystemContextMo30120A2.mo128707H(kotlinTypeMarkerM126097b3)) == null) ? null : typeSystemContextMo30120A2.mo128731a0(typeConstructorMarkerMo128707H);
        boolean z16 = mo30134q() == AnnotationQualifierApplicabilityType.f161504i;
        if (z15) {
            if (z16 || !mo30138u() || (kotlinTypeMarkerM126097b = c41192a.m126097b()) == null || !mo30121B(kotlinTypeMarkerM126097b)) {
                listM123527n = CollectionsKt.m123317T0(mo30133p(), listM123527n);
            } else {
                Iterable<TAnnotation> iterableMo30133p = mo30133p();
                ArrayList arrayList = new ArrayList();
                for (TAnnotation tannotation : iterableMo30133p) {
                    if (!mo30131m().m125487p(tannotation)) {
                        arrayList.add(tannotation);
                    }
                }
                listM123527n = CollectionsKt.m123319V0(arrayList, listM123527n);
            }
        }
        MutabilityQualifier mutabilityQualifierM125478g = mo30131m().m125478g(listM123527n);
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM125479h = mo30131m().m125479h(listM123527n, new C7058a(this, c41192a));
        if (nullabilityQualifierWithMigrationStatusM125479h != null) {
            NullabilityQualifier nullabilityQualifierM126131c = nullabilityQualifierWithMigrationStatusM125479h.m126131c();
            if (nullabilityQualifierWithMigrationStatusM125479h.m126131c() == NullabilityQualifier.f161903f && typeParameterMarkerMo128731a0 != null) {
                z14 = true;
            }
            return new JavaTypeQualifiers(nullabilityQualifierM126131c, mutabilityQualifierM125478g, z14, nullabilityQualifierWithMigrationStatusM125479h.m126132d());
        }
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityTypeMo30134q = (z15 || z16) ? mo30134q() : AnnotationQualifierApplicabilityType.f161503h;
        JavaTypeQualifiersByElementType javaTypeQualifiersByElementTypeM126096a = c41192a.m126096a();
        JavaDefaultQualifiers javaDefaultQualifiersM125585a = javaTypeQualifiersByElementTypeM126096a != null ? javaTypeQualifiersByElementTypeM126096a.m125585a(annotationQualifierApplicabilityTypeMo30134q) : null;
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM126093o2 = typeParameterMarkerMo128731a0 != null ? m126093o(typeParameterMarkerMo128731a0) : null;
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusMo30137t = mo30137t(nullabilityQualifierWithMigrationStatusM126093o2, javaDefaultQualifiersM125585a);
        boolean z17 = (nullabilityQualifierWithMigrationStatusM126093o2 != null ? nullabilityQualifierWithMigrationStatusM126093o2.m126131c() : null) == NullabilityQualifier.f161903f || !(typeParameterMarkerMo128731a0 == null || javaDefaultQualifiersM125585a == null || !javaDefaultQualifiersM125585a.m125546c());
        TypeParameterMarker typeParameterMarkerM126098c2 = c41192a.m126098c();
        if (typeParameterMarkerM126098c2 == null || (nullabilityQualifierWithMigrationStatusM126093o = m126093o(typeParameterMarkerM126098c2)) == null) {
            nullabilityQualifierWithMigrationStatusM126093o = null;
        } else if (nullabilityQualifierWithMigrationStatusM126093o.m126131c() == NullabilityQualifier.f161902e) {
            nullabilityQualifierWithMigrationStatusM126093o = NullabilityQualifierWithMigrationStatus.m126129b(nullabilityQualifierWithMigrationStatusM126093o, NullabilityQualifier.f161901d, false, 2, null);
        }
        NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatusM126085G = m126085G(nullabilityQualifierWithMigrationStatusM126093o, nullabilityQualifierWithMigrationStatusMo30137t);
        NullabilityQualifier nullabilityQualifierM126131c2 = nullabilityQualifierWithMigrationStatusM126085G != null ? nullabilityQualifierWithMigrationStatusM126085G.m126131c() : null;
        if (nullabilityQualifierWithMigrationStatusM126085G != null && nullabilityQualifierWithMigrationStatusM126085G.m126132d()) {
            z14 = true;
        }
        return new JavaTypeQualifiers(nullabilityQualifierM126131c2, mutabilityQualifierM125478g, z17, z14);
    }

    /* renamed from: j */
    public final <T> List<T> m126091j(T t14, Function1<? super T, ? extends Iterable<? extends T>> function1) {
        ArrayList arrayList = new ArrayList(1);
        m126092k(t14, arrayList, function1);
        return arrayList;
    }

    /* renamed from: k */
    public final <T> void m126092k(T t14, List<T> list, Function1<? super T, ? extends Iterable<? extends T>> function1) {
        list.add(t14);
        Iterable<? extends T> iterableInvoke = function1.invoke(t14);
        if (iterableInvoke != null) {
            Iterator<? extends T> it = iterableInvoke.iterator();
            while (it.hasNext()) {
                m126092k(it.next(), list, function1);
            }
        }
    }

    /* renamed from: l */
    public abstract boolean mo30130l(@NotNull TAnnotation tannotation, KotlinTypeMarker kotlinTypeMarker);

    @NotNull
    /* renamed from: m */
    public abstract AbstractAnnotationTypeQualifierResolver<TAnnotation> mo30131m();

    @NotNull
    /* renamed from: n */
    public abstract Iterable<TAnnotation> mo30132n(@NotNull KotlinTypeMarker kotlinTypeMarker);

    /* renamed from: o */
    public final NullabilityQualifierWithMigrationStatus m126093o(TypeParameterMarker typeParameterMarker) {
        List<KotlinTypeMarker> arrayList;
        NullabilityQualifier nullabilityQualifier;
        TypeSystemContext typeSystemContextMo30120A = mo30120A();
        if (!mo30124E(typeParameterMarker)) {
            return null;
        }
        List<KotlinTypeMarker> listMo128695B = typeSystemContextMo30120A.mo128695B(typeParameterMarker);
        List<KotlinTypeMarker> list = listMo128695B;
        boolean z14 = list instanceof Collection;
        if (!z14 || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (!typeSystemContextMo30120A.mo128768t((KotlinTypeMarker) it.next())) {
                    if (!z14 || !list.isEmpty()) {
                        Iterator<T> it4 = list.iterator();
                        while (it4.hasNext()) {
                            if (m126095y((KotlinTypeMarker) it4.next()) != null) {
                                arrayList = listMo128695B;
                                break;
                            }
                        }
                    }
                    if (!z14 || !list.isEmpty()) {
                        Iterator<T> it5 = list.iterator();
                        while (it5.hasNext()) {
                            if (mo30139v((KotlinTypeMarker) it5.next()) != null) {
                                arrayList = new ArrayList<>();
                                Iterator<T> it6 = list.iterator();
                                while (it6.hasNext()) {
                                    KotlinTypeMarker kotlinTypeMarkerMo30139v = mo30139v((KotlinTypeMarker) it6.next());
                                    if (kotlinTypeMarkerMo30139v != null) {
                                        arrayList.add(kotlinTypeMarkerMo30139v);
                                    }
                                }
                                List<KotlinTypeMarker> list2 = arrayList;
                                if ((list2 instanceof Collection) && list2.isEmpty()) {
                                    nullabilityQualifier = NullabilityQualifier.f161902e;
                                } else {
                                    Iterator<T> it7 = list2.iterator();
                                    while (it7.hasNext()) {
                                        if (!typeSystemContextMo30120A.mo128751k0((KotlinTypeMarker) it7.next())) {
                                            nullabilityQualifier = NullabilityQualifier.f161903f;
                                            break;
                                        }
                                    }
                                    nullabilityQualifier = NullabilityQualifier.f161902e;
                                }
                                return new NullabilityQualifierWithMigrationStatus(nullabilityQualifier, arrayList != listMo128695B);
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: p */
    public abstract Iterable<TAnnotation> mo30133p();

    @NotNull
    /* renamed from: q */
    public abstract AnnotationQualifierApplicabilityType mo30134q();

    /* renamed from: r */
    public abstract JavaTypeQualifiersByElementType mo30135r();

    /* renamed from: s */
    public abstract boolean mo30136s();

    /* renamed from: t */
    public abstract NullabilityQualifierWithMigrationStatus mo30137t(NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus, JavaDefaultQualifiers javaDefaultQualifiers);

    /* renamed from: u */
    public abstract boolean mo30138u();

    /* renamed from: v */
    public abstract KotlinTypeMarker mo30139v(@NotNull KotlinTypeMarker kotlinTypeMarker);

    /* renamed from: w */
    public boolean m126094w() {
        return false;
    }

    /* renamed from: x */
    public abstract FqNameUnsafe mo30140x(@NotNull KotlinTypeMarker kotlinTypeMarker);

    /* renamed from: y */
    public final NullabilityQualifier m126095y(KotlinTypeMarker kotlinTypeMarker) {
        TypeSystemContext typeSystemContextMo30120A = mo30120A();
        if (typeSystemContextMo30120A.mo128766s(typeSystemContextMo30120A.mo128720Q(kotlinTypeMarker))) {
            return NullabilityQualifier.f161902e;
        }
        if (typeSystemContextMo30120A.mo128766s(typeSystemContextMo30120A.mo128764r(kotlinTypeMarker))) {
            return null;
        }
        return NullabilityQualifier.f161903f;
    }

    /* renamed from: z */
    public abstract boolean mo30141z();
}
