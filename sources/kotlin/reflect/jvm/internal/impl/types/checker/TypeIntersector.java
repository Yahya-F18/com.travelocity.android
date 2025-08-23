package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.StubTypeForBuilderInference;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import org.jetbrains.annotations.NotNull;
import pv3.C61201g;

/* compiled from: IntersectionType.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class TypeIntersector {

    /* renamed from: a */
    @NotNull
    public static final TypeIntersector f163900a = new TypeIntersector();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: IntersectionType.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector$a */
    public static final class EnumC41329a {

        /* renamed from: d */
        public static final EnumC41329a f163901d = new c("START", 0);

        /* renamed from: e */
        public static final EnumC41329a f163902e = new a("ACCEPT_NULL", 1);

        /* renamed from: f */
        public static final EnumC41329a f163903f = new d("UNKNOWN", 2);

        /* renamed from: g */
        public static final EnumC41329a f163904g = new b("NOT_NULL", 3);

        /* renamed from: h */
        public static final /* synthetic */ EnumC41329a[] f163905h;

        /* renamed from: i */
        public static final /* synthetic */ EnumEntries f163906i;

        /* compiled from: IntersectionType.kt */
        /* renamed from: kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector$a$a */
        public static final class a extends EnumC41329a {
            public a(String str, int i14) {
                super(str, i14, null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector.EnumC41329a
            @NotNull
            /* renamed from: b */
            public EnumC41329a mo129866b(@NotNull UnwrappedType nextType) {
                Intrinsics.checkNotNullParameter(nextType, "nextType");
                return m129867i(nextType);
            }
        }

        /* compiled from: IntersectionType.kt */
        /* renamed from: kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector$a$b */
        public static final class b extends EnumC41329a {
            public b(String str, int i14) {
                super(str, i14, null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector.EnumC41329a
            @NotNull
            /* renamed from: l, reason: merged with bridge method [inline-methods] */
            public b mo129866b(@NotNull UnwrappedType nextType) {
                Intrinsics.checkNotNullParameter(nextType, "nextType");
                return this;
            }
        }

        /* compiled from: IntersectionType.kt */
        /* renamed from: kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector$a$c */
        public static final class c extends EnumC41329a {
            public c(String str, int i14) {
                super(str, i14, null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector.EnumC41329a
            @NotNull
            /* renamed from: b */
            public EnumC41329a mo129866b(@NotNull UnwrappedType nextType) {
                Intrinsics.checkNotNullParameter(nextType, "nextType");
                return m129867i(nextType);
            }
        }

        /* compiled from: IntersectionType.kt */
        /* renamed from: kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector$a$d */
        public static final class d extends EnumC41329a {
            public d(String str, int i14) {
                super(str, i14, null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector.EnumC41329a
            @NotNull
            /* renamed from: b */
            public EnumC41329a mo129866b(@NotNull UnwrappedType nextType) {
                Intrinsics.checkNotNullParameter(nextType, "nextType");
                EnumC41329a enumC41329aM129867i = m129867i(nextType);
                return enumC41329aM129867i == EnumC41329a.f163902e ? this : enumC41329aM129867i;
            }
        }

        static {
            EnumC41329a[] enumC41329aArrM129865a = m129865a();
            f163905h = enumC41329aArrM129865a;
            f163906i = EnumEntriesKt.m123683a(enumC41329aArrM129865a);
        }

        public /* synthetic */ EnumC41329a(String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i14);
        }

        /* renamed from: a */
        public static final /* synthetic */ EnumC41329a[] m129865a() {
            return new EnumC41329a[]{f163901d, f163902e, f163903f, f163904g};
        }

        public static EnumC41329a valueOf(String str) {
            return (EnumC41329a) Enum.valueOf(EnumC41329a.class, str);
        }

        public static EnumC41329a[] values() {
            return (EnumC41329a[]) f163905h.clone();
        }

        @NotNull
        /* renamed from: b */
        public abstract EnumC41329a mo129866b(@NotNull UnwrappedType unwrappedType);

        @NotNull
        /* renamed from: i */
        public final EnumC41329a m129867i(@NotNull UnwrappedType unwrappedType) {
            Intrinsics.checkNotNullParameter(unwrappedType, "<this>");
            return unwrappedType.mo126119N0() ? f163902e : ((unwrappedType instanceof DefinitelyNotNullType) && (((DefinitelyNotNullType) unwrappedType).m129484Y0() instanceof StubTypeForBuilderInference)) ? f163904g : unwrappedType instanceof StubTypeForBuilderInference ? f163903f : NullabilityChecker.f163896a.m129850a(unwrappedType) ? f163904g : f163903f;
        }

        public EnumC41329a(String str, int i14) {
        }
    }

    /* compiled from: IntersectionType.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector$b */
    public /* synthetic */ class C41330b extends FunctionReference implements Function2<KotlinType, KotlinType, Boolean> {
        public C41330b(Object obj) {
            super(2, obj);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "isStrictSupertype";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m123839c(TypeIntersector.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(KotlinType p04, KotlinType p14) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            Intrinsics.checkNotNullParameter(p14, "p1");
            return Boolean.valueOf(((TypeIntersector) this.receiver).m129864g(p04, p14));
        }
    }

    /* compiled from: IntersectionType.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.checker.TypeIntersector$c */
    public /* synthetic */ class C41331c extends FunctionReference implements Function2<KotlinType, KotlinType, Boolean> {
        public C41331c(Object obj) {
            super(2, obj);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "equalTypes";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m123839c(NewKotlinTypeCheckerImpl.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "equalTypes(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(KotlinType p04, KotlinType p14) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            Intrinsics.checkNotNullParameter(p14, "p1");
            return Boolean.valueOf(((NewKotlinTypeCheckerImpl) this.receiver).mo129807a(p04, p14));
        }
    }

    private TypeIntersector() {
    }

    /* renamed from: f */
    public static final String m129860f(Set set) {
        return "This collections cannot be empty! input types: " + CollectionsKt.m123302E0(set, null, null, null, 0, null, null, 63, null);
    }

    /* renamed from: c */
    public final Collection<SimpleType> m129861c(Collection<? extends SimpleType> collection, Function2<? super SimpleType, ? super SimpleType, Boolean> function2) {
        ArrayList arrayList = new ArrayList(collection);
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            SimpleType simpleType = (SimpleType) it.next();
            if (!arrayList.isEmpty()) {
                Iterator it4 = arrayList.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    }
                    SimpleType simpleType2 = (SimpleType) it4.next();
                    if (simpleType2 != simpleType) {
                        Intrinsics.m123812g(simpleType2);
                        Intrinsics.m123812g(simpleType);
                        if (function2.invoke(simpleType2, simpleType).booleanValue()) {
                            it.remove();
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: d */
    public final SimpleType m129862d(@NotNull List<? extends SimpleType> types) {
        Intrinsics.checkNotNullParameter(types, "types");
        types.size();
        ArrayList<SimpleType> arrayList = new ArrayList();
        for (SimpleType simpleType : types) {
            if (simpleType.mo128792M0() instanceof IntersectionTypeConstructor) {
                Collection<KotlinType> collectionMo125053f = simpleType.mo128792M0().mo125053f();
                Intrinsics.checkNotNullExpressionValue(collectionMo125053f, "getSupertypes(...)");
                Collection<KotlinType> collection = collectionMo125053f;
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(collection, 10));
                for (KotlinType kotlinType : collection) {
                    Intrinsics.m123812g(kotlinType);
                    SimpleType simpleTypeM129515d = FlexibleTypesKt.m129515d(kotlinType);
                    if (simpleType.mo126119N0()) {
                        simpleTypeM129515d = simpleTypeM129515d.mo126120T0(true);
                    }
                    arrayList2.add(simpleTypeM129515d);
                }
                arrayList.addAll(arrayList2);
            } else {
                arrayList.add(simpleType);
            }
        }
        EnumC41329a enumC41329aMo129866b = EnumC41329a.f163901d;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            enumC41329aMo129866b = enumC41329aMo129866b.mo129866b((UnwrappedType) it.next());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (SimpleType simpleTypeM129571i : arrayList) {
            if (enumC41329aMo129866b == EnumC41329a.f163904g) {
                if (simpleTypeM129571i instanceof NewCapturedType) {
                    simpleTypeM129571i = SpecialTypesKt.m129573k((NewCapturedType) simpleTypeM129571i);
                }
                simpleTypeM129571i = SpecialTypesKt.m129571i(simpleTypeM129571i, false, 1, null);
            }
            linkedHashSet.add(simpleTypeM129571i);
        }
        List<? extends SimpleType> list = types;
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it4 = list.iterator();
        while (it4.hasNext()) {
            arrayList3.add(((SimpleType) it4.next()).mo128791L0());
        }
        Iterator it5 = arrayList3.iterator();
        if (!it5.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it5.next();
        while (it5.hasNext()) {
            next = ((TypeAttributes) next).m129612s((TypeAttributes) it5.next());
        }
        return m129863e(linkedHashSet).mo126067S0((TypeAttributes) next);
    }

    /* renamed from: e */
    public final SimpleType m129863e(Set<? extends SimpleType> set) {
        if (set.size() == 1) {
            return (SimpleType) CollectionsKt.m123323Z0(set);
        }
        new C61201g(set);
        Set<? extends SimpleType> set2 = set;
        Collection<SimpleType> collectionM129861c = m129861c(set2, new C41330b(this));
        collectionM129861c.isEmpty();
        SimpleType simpleTypeM128844b = IntegerLiteralTypeConstructor.f163328f.m128844b(collectionM129861c);
        if (simpleTypeM128844b != null) {
            return simpleTypeM128844b;
        }
        Collection<SimpleType> collectionM129861c2 = m129861c(collectionM129861c, new C41331c(NewKotlinTypeChecker.f163890b.m129845a()));
        collectionM129861c2.isEmpty();
        return collectionM129861c2.size() < 2 ? (SimpleType) CollectionsKt.m123323Z0(collectionM129861c2) : new IntersectionTypeConstructor(set2).m129526j();
    }

    /* renamed from: g */
    public final boolean m129864g(KotlinType kotlinType, KotlinType kotlinType2) {
        NewKotlinTypeCheckerImpl newKotlinTypeCheckerImplM129845a = NewKotlinTypeChecker.f163890b.m129845a();
        return newKotlinTypeCheckerImplM129845a.mo129808d(kotlinType, kotlinType2) && !newKotlinTypeCheckerImplM129845a.mo129808d(kotlinType2, kotlinType);
    }
}
