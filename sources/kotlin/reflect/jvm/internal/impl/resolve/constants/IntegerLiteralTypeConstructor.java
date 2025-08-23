package kotlin.reflect.jvm.internal.impl.resolve.constants;

import iv3.C35666b;
import iv3.C35667c;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;

/* compiled from: IntegerLiteralTypeConstructor.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class IntegerLiteralTypeConstructor implements TypeConstructor {

    /* renamed from: f */
    @NotNull
    public static final Companion f163328f = new Companion(null);

    /* renamed from: a */
    public final long f163329a;

    /* renamed from: b */
    @NotNull
    public final ModuleDescriptor f163330b;

    /* renamed from: c */
    @NotNull
    public final Set<KotlinType> f163331c;

    /* renamed from: d */
    @NotNull
    public final SimpleType f163332d;

    /* renamed from: e */
    @NotNull
    public final Lazy f163333e;

    /* compiled from: IntegerLiteralTypeConstructor.kt */
    @SourceDebugExtension
    public static final class Companion {

        /* compiled from: IntegerLiteralTypeConstructor.kt */
        public /* synthetic */ class WhenMappings {

            /* renamed from: a */
            public static final /* synthetic */ int[] f163334a;

            static {
                int[] iArr = new int[EnumC41286a.values().length];
                try {
                    iArr[EnumC41286a.f163335d.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC41286a.f163336e.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f163334a = iArr;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: IntegerLiteralTypeConstructor.kt */
        /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor$Companion$a */
        public static final class EnumC41286a {

            /* renamed from: d */
            public static final EnumC41286a f163335d = new EnumC41286a("COMMON_SUPER_TYPE", 0);

            /* renamed from: e */
            public static final EnumC41286a f163336e = new EnumC41286a("INTERSECTION_TYPE", 1);

            /* renamed from: f */
            public static final /* synthetic */ EnumC41286a[] f163337f;

            /* renamed from: g */
            public static final /* synthetic */ EnumEntries f163338g;

            static {
                EnumC41286a[] enumC41286aArrM128848a = m128848a();
                f163337f = enumC41286aArrM128848a;
                f163338g = EnumEntriesKt.m123683a(enumC41286aArrM128848a);
            }

            public EnumC41286a(String str, int i14) {
            }

            /* renamed from: a */
            public static final /* synthetic */ EnumC41286a[] m128848a() {
                return new EnumC41286a[]{f163335d, f163336e};
            }

            public static EnumC41286a valueOf(String str) {
                return (EnumC41286a) Enum.valueOf(EnumC41286a.class, str);
            }

            public static EnumC41286a[] values() {
                return (EnumC41286a[]) f163337f.clone();
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final SimpleType m128843a(Collection<? extends SimpleType> collection, EnumC41286a enumC41286a) {
            if (collection.isEmpty()) {
                return null;
            }
            Iterator<T> it = collection.iterator();
            if (!it.hasNext()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object next = it.next();
            while (it.hasNext()) {
                SimpleType simpleType = (SimpleType) it.next();
                next = IntegerLiteralTypeConstructor.f163328f.m128847e((SimpleType) next, simpleType, enumC41286a);
            }
            return (SimpleType) next;
        }

        /* renamed from: b */
        public final SimpleType m128844b(@NotNull Collection<? extends SimpleType> types) {
            Intrinsics.checkNotNullParameter(types, "types");
            return m128843a(types, EnumC41286a.f163336e);
        }

        /* renamed from: c */
        public final SimpleType m128845c(IntegerLiteralTypeConstructor integerLiteralTypeConstructor, IntegerLiteralTypeConstructor integerLiteralTypeConstructor2, EnumC41286a enumC41286a) {
            Set setA0;
            int i14 = WhenMappings.f163334a[enumC41286a.ordinal()];
            if (i14 == 1) {
                setA0 = CollectionsKt.m123296A0(integerLiteralTypeConstructor.m128840j(), integerLiteralTypeConstructor2.m128840j());
            } else {
                if (i14 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                setA0 = CollectionsKt.m123364w1(integerLiteralTypeConstructor.m128840j(), integerLiteralTypeConstructor2.m128840j());
            }
            return KotlinTypeFactory.m129537f(TypeAttributes.f163804e.m129618j(), new IntegerLiteralTypeConstructor(integerLiteralTypeConstructor.f163329a, integerLiteralTypeConstructor.f163330b, setA0, null), false);
        }

        /* renamed from: d */
        public final SimpleType m128846d(IntegerLiteralTypeConstructor integerLiteralTypeConstructor, SimpleType simpleType) {
            if (integerLiteralTypeConstructor.m128840j().contains(simpleType)) {
                return simpleType;
            }
            return null;
        }

        /* renamed from: e */
        public final SimpleType m128847e(SimpleType simpleType, SimpleType simpleType2, EnumC41286a enumC41286a) {
            if (simpleType != null && simpleType2 != null) {
                TypeConstructor typeConstructorMo128792M0 = simpleType.mo128792M0();
                TypeConstructor typeConstructorMo128792M02 = simpleType2.mo128792M0();
                boolean z14 = typeConstructorMo128792M0 instanceof IntegerLiteralTypeConstructor;
                if (z14 && (typeConstructorMo128792M02 instanceof IntegerLiteralTypeConstructor)) {
                    return m128845c((IntegerLiteralTypeConstructor) typeConstructorMo128792M0, (IntegerLiteralTypeConstructor) typeConstructorMo128792M02, enumC41286a);
                }
                if (z14) {
                    return m128846d((IntegerLiteralTypeConstructor) typeConstructorMo128792M0, simpleType2);
                }
                if (typeConstructorMo128792M02 instanceof IntegerLiteralTypeConstructor) {
                    return m128846d((IntegerLiteralTypeConstructor) typeConstructorMo128792M02, simpleType);
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    public /* synthetic */ IntegerLiteralTypeConstructor(long j14, ModuleDescriptor moduleDescriptor, Set set, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, moduleDescriptor, set);
    }

    /* renamed from: k */
    private final List<KotlinType> m128837k() {
        return (List) this.f163333e.getValue();
    }

    /* renamed from: m */
    public static final List m128838m(IntegerLiteralTypeConstructor integerLiteralTypeConstructor) {
        SimpleType simpleTypeMo124825t = integerLiteralTypeConstructor.mo125054q().m124589x().mo124825t();
        Intrinsics.checkNotNullExpressionValue(simpleTypeMo124825t, "getDefaultType(...)");
        List listM123533t = C41063f.m123533t(TypeSubstitutionKt.m129674f(simpleTypeMo124825t, C41062e.m123518e(new TypeProjectionImpl(Variance.f163860i, integerLiteralTypeConstructor.f163332d)), null, 2, null));
        if (!integerLiteralTypeConstructor.m128841l()) {
            listM123533t.add(integerLiteralTypeConstructor.mo125054q().m124559L());
        }
        return listM123533t;
    }

    /* renamed from: o */
    public static final CharSequence m128839o(KotlinType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    @NotNull
    /* renamed from: a */
    public TypeConstructor mo125051a(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* renamed from: c */
    public ClassifierDescriptor mo124677c() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* renamed from: d */
    public boolean mo124678d() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    @NotNull
    /* renamed from: f */
    public Collection<KotlinType> mo125053f() {
        return m128837k();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    @NotNull
    public List<TypeParameterDescriptor> getParameters() {
        return C41063f.m123527n();
    }

    @NotNull
    /* renamed from: j */
    public final Set<KotlinType> m128840j() {
        return this.f163331c;
    }

    /* renamed from: l */
    public final boolean m128841l() {
        Collection<KotlinType> collectionM128858a = PrimitiveTypeUtilKt.m128858a(this.f163330b);
        if ((collectionM128858a instanceof Collection) && collectionM128858a.isEmpty()) {
            return true;
        }
        Iterator<T> it = collectionM128858a.iterator();
        while (it.hasNext()) {
            if (this.f163331c.contains((KotlinType) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: n */
    public final String m128842n() {
        return '[' + CollectionsKt.m123302E0(this.f163331c, ",", null, null, 0, null, C35667c.f136566d, 30, null) + ']';
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    @NotNull
    /* renamed from: q */
    public KotlinBuiltIns mo125054q() {
        return this.f163330b.mo124917q();
    }

    @NotNull
    public String toString() {
        return "IntegerLiteralType" + m128842n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IntegerLiteralTypeConstructor(long j14, ModuleDescriptor moduleDescriptor, Set<? extends KotlinType> set) {
        this.f163332d = KotlinTypeFactory.m129537f(TypeAttributes.f163804e.m129618j(), this, false);
        this.f163333e = LazyKt__LazyJVMKt.m122956b(new C35666b(this));
        this.f163329a = j14;
        this.f163330b = moduleDescriptor;
        this.f163331c = set;
    }
}
