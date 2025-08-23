package kotlin.reflect.jvm.internal;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.KTypeBase;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KProperty;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.jvm.KTypesJvm;
import kotlin.reflect.jvm.internal.ReflectProperties;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import nu3.C56244s1;
import nu3.C56247t1;
import nu3.C56250u1;
import nu3.C56253v1;
import org.jetbrains.annotations.NotNull;

/* compiled from: KTypeImpl.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001d\u0010!\u001a\u0004\u0018\u00010\u00148VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u001f\u0010 R!\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\"8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b$\u0010%R\u0016\u0010)\u001a\u0004\u0018\u00010\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006.²\u0006\u0012\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00050\"8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lkotlin/reflect/jvm/internal/KTypeImpl;", "Lkotlin/jvm/internal/KTypeBase;", "Lkotlin/reflect/jvm/internal/impl/types/KotlinType;", "type", "Lkotlin/Function0;", "Ljava/lang/reflect/Type;", "computeJavaType", "<init>", "(Lorg/jetbrains/kotlin/types/KotlinType;Lkotlin/jvm/functions/Function0;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lkotlin/reflect/KClassifier;", "r", "(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/KClassifier;", "d", "Lkotlin/reflect/jvm/internal/impl/types/KotlinType;", "getType", "()Lorg/jetbrains/kotlin/types/KotlinType;", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "e", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", PhoneLaunchActivity.TAG, "g", "()Lkotlin/reflect/KClassifier;", "classifier", "", "Lkotlin/reflect/KTypeProjection;", "getArguments", "()Ljava/util/List;", Condition.JSON_PROPERTY_ARGUMENTS, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/reflect/Type;", "javaType", "n", "()Z", "isMarkedNullable", "parameterizedTypeArguments", "kotlin-reflection"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class KTypeImpl implements KTypeBase {

    /* renamed from: h */
    public static final /* synthetic */ KProperty<Object>[] f160576h = {Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(KTypeImpl.class), "classifier", "getClassifier()Lkotlin/reflect/KClassifier;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(KTypeImpl.class), Condition.JSON_PROPERTY_ARGUMENTS, "getArguments()Ljava/util/List;"))};

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final KotlinType type;

    /* renamed from: e, reason: from kotlin metadata */
    public final ReflectProperties.LazySoftVal<Type> computeJavaType;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final ReflectProperties.LazySoftVal classifier;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final ReflectProperties.LazySoftVal arguments;

    /* compiled from: KTypeImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f160581a;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.f163859h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variance.f163860i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Variance.f163861j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f160581a = iArr;
        }
    }

    public KTypeImpl(@NotNull KotlinType type, Function0<? extends Type> function0) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        ReflectProperties.LazySoftVal<Type> lazySoftValM124355c = null;
        ReflectProperties.LazySoftVal<Type> lazySoftVal = function0 instanceof ReflectProperties.LazySoftVal ? (ReflectProperties.LazySoftVal) function0 : null;
        if (lazySoftVal != null) {
            lazySoftValM124355c = lazySoftVal;
        } else if (function0 != null) {
            lazySoftValM124355c = ReflectProperties.m124355c(function0);
        }
        this.computeJavaType = lazySoftValM124355c;
        this.classifier = ReflectProperties.m124355c(new C56244s1(this));
        this.arguments = ReflectProperties.m124355c(new C56247t1(this, function0));
    }

    /* renamed from: k */
    public static final List m124340k(KTypeImpl kTypeImpl, Function0 function0) {
        KTypeProjection kTypeProjectionM124002d;
        List<TypeProjection> listMo128790K0 = kTypeImpl.type.mo128790K0();
        if (listMo128790K0.isEmpty()) {
            return C41063f.m123527n();
        }
        Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new C56250u1(kTypeImpl));
        List<TypeProjection> list = listMo128790K0;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        int i14 = 0;
        for (Object obj : list) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            TypeProjection typeProjection = (TypeProjection) obj;
            if (typeProjection.mo129575b()) {
                kTypeProjectionM124002d = KTypeProjection.INSTANCE.m124001c();
            } else {
                KotlinType type = typeProjection.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                KTypeImpl kTypeImpl2 = new KTypeImpl(type, function0 == null ? null : new C56253v1(kTypeImpl, i14, lazyM122955a));
                int i16 = WhenMappings.f160581a[typeProjection.mo129576c().ordinal()];
                if (i16 == 1) {
                    kTypeProjectionM124002d = KTypeProjection.INSTANCE.m124002d(kTypeImpl2);
                } else if (i16 == 2) {
                    kTypeProjectionM124002d = KTypeProjection.INSTANCE.m123999a(kTypeImpl2);
                } else {
                    if (i16 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    kTypeProjectionM124002d = KTypeProjection.INSTANCE.m124000b(kTypeImpl2);
                }
            }
            arrayList.add(kTypeProjectionM124002d);
            i14 = i15;
        }
        return arrayList;
    }

    /* renamed from: l */
    public static final List m124341l(KTypeImpl kTypeImpl) {
        Type typeMo123829a = kTypeImpl.mo123829a();
        Intrinsics.m123812g(typeMo123829a);
        return ReflectClassUtilKt.m125369h(typeMo123829a);
    }

    /* renamed from: o */
    public static final List<Type> m124342o(Lazy<? extends List<? extends Type>> lazy) {
        return (List) lazy.getValue();
    }

    /* renamed from: p */
    public static final Type m124343p(KTypeImpl kTypeImpl, int i14, Lazy<? extends List<? extends Type>> lazy) {
        Type typeMo123829a = kTypeImpl.mo123829a();
        if (typeMo123829a instanceof Class) {
            Class cls = (Class) typeMo123829a;
            Class componentType = cls.isArray() ? cls.getComponentType() : Object.class;
            Intrinsics.m123812g(componentType);
            return componentType;
        }
        if (typeMo123829a instanceof GenericArrayType) {
            if (i14 == 0) {
                Type genericComponentType = ((GenericArrayType) typeMo123829a).getGenericComponentType();
                Intrinsics.m123812g(genericComponentType);
                return genericComponentType;
            }
            throw new KotlinReflectionInternalError("Array type has been queried for a non-0th argument: " + kTypeImpl);
        }
        if (!(typeMo123829a instanceof ParameterizedType)) {
            throw new KotlinReflectionInternalError("Non-generic type has been queried for arguments: " + kTypeImpl);
        }
        Type type = m124342o(lazy).get(i14);
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        Type[] lowerBounds = wildcardType.getLowerBounds();
        Intrinsics.checkNotNullExpressionValue(lowerBounds, "getLowerBounds(...)");
        Type type2 = (Type) ArraysKt___ArraysKt.m123239X(lowerBounds);
        if (type2 == null) {
            Type[] upperBounds = wildcardType.getUpperBounds();
            Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
            type2 = (Type) ArraysKt___ArraysKt.m123235V(upperBounds);
        }
        Intrinsics.m123812g(type2);
        return type2;
    }

    /* renamed from: q */
    public static final KClassifier m124344q(KTypeImpl kTypeImpl) {
        return kTypeImpl.m124345r(kTypeImpl.type);
    }

    @Override // kotlin.jvm.internal.KTypeBase
    /* renamed from: a */
    public Type mo123829a() {
        ReflectProperties.LazySoftVal<Type> lazySoftVal = this.computeJavaType;
        if (lazySoftVal != null) {
            return lazySoftVal.invoke();
        }
        return null;
    }

    public boolean equals(Object other) {
        if (!(other instanceof KTypeImpl)) {
            return false;
        }
        KTypeImpl kTypeImpl = (KTypeImpl) other;
        return Intrinsics.m123810e(this.type, kTypeImpl.type) && Intrinsics.m123810e(mo123898g(), kTypeImpl.mo123898g()) && Intrinsics.m123810e(getArguments(), kTypeImpl.getArguments());
    }

    @Override // kotlin.reflect.KType
    /* renamed from: g */
    public KClassifier mo123898g() {
        return (KClassifier) this.classifier.m124358g(this, f160576h[0]);
    }

    @Override // kotlin.reflect.KType
    @NotNull
    public List<KTypeProjection> getArguments() {
        T tM124358g = this.arguments.m124358g(this, f160576h[1]);
        Intrinsics.checkNotNullExpressionValue(tM124358g, "getValue(...)");
        return (List) tM124358g;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        KClassifier kClassifierMo123898g = mo123898g();
        return ((iHashCode + (kClassifierMo123898g != null ? kClassifierMo123898g.hashCode() : 0)) * 31) + getArguments().hashCode();
    }

    @Override // kotlin.reflect.KType
    /* renamed from: n */
    public boolean mo123902n() {
        return this.type.mo126119N0();
    }

    /* renamed from: r */
    public final KClassifier m124345r(KotlinType type) {
        KotlinType type2;
        ClassifierDescriptor classifierDescriptorMo124677c = type.mo128792M0().mo124677c();
        if (!(classifierDescriptorMo124677c instanceof ClassDescriptor)) {
            if (classifierDescriptorMo124677c instanceof TypeParameterDescriptor) {
                return new KTypeParameterImpl(null, (TypeParameterDescriptor) classifierDescriptorMo124677c);
            }
            if (!(classifierDescriptorMo124677c instanceof TypeAliasDescriptor)) {
                return null;
            }
            throw new NotImplementedError("An operation is not implemented: Type alias classifiers are not yet supported");
        }
        Class<?> clsM124402q = UtilKt.m124402q((ClassDescriptor) classifierDescriptorMo124677c);
        if (clsM124402q == null) {
            return null;
        }
        if (!clsM124402q.isArray()) {
            if (TypeUtils.m129710l(type)) {
                return new KClassImpl(clsM124402q);
            }
            Class<?> clsM125370i = ReflectClassUtilKt.m125370i(clsM124402q);
            if (clsM125370i != null) {
                clsM124402q = clsM125370i;
            }
            return new KClassImpl(clsM124402q);
        }
        TypeProjection typeProjection = (TypeProjection) CollectionsKt.m123326c1(type.mo128790K0());
        if (typeProjection == null || (type2 = typeProjection.getType()) == null) {
            return new KClassImpl(clsM124402q);
        }
        KClassifier kClassifierM124345r = m124345r(type2);
        if (kClassifierM124345r != null) {
            return new KClassImpl(UtilKt.m124391f(JvmClassMappingKt.m123762b(KTypesJvm.m124025a(kClassifierM124345r))));
        }
        throw new KotlinReflectionInternalError("Cannot determine classifier for array element type: " + this);
    }

    @NotNull
    /* renamed from: s, reason: from getter */
    public final KotlinType getType() {
        return this.type;
    }

    @NotNull
    public String toString() {
        return ReflectionObjectRenderer.f160591a.m124372l(this.type);
    }

    public /* synthetic */ KTypeImpl(KotlinType kotlinType, Function0 function0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(kotlinType, (i14 & 2) != 0 ? null : function0);
    }
}
