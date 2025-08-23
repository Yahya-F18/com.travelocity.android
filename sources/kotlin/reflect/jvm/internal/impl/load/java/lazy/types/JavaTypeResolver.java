package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import av3.C5466a;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMapper;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations;
import kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotations;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.TypeParameterResolver;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifier;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPrimitiveType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypesKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaWildcardType;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: JavaTypeResolver.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class JavaTypeResolver {

    /* renamed from: a */
    @NotNull
    public final LazyJavaResolverContext f161866a;

    /* renamed from: b */
    @NotNull
    public final TypeParameterResolver f161867b;

    /* renamed from: c */
    @NotNull
    public final RawProjectionComputer f161868c;

    /* renamed from: d */
    @NotNull
    public final TypeParameterUpperBoundEraser f161869d;

    /* JADX WARN: Multi-variable type inference failed */
    public JavaTypeResolver(@NotNull LazyJavaResolverContext c14, @NotNull TypeParameterResolver typeParameterResolver) {
        Intrinsics.checkNotNullParameter(c14, "c");
        Intrinsics.checkNotNullParameter(typeParameterResolver, "typeParameterResolver");
        this.f161866a = c14;
        this.f161867b = typeParameterResolver;
        RawProjectionComputer rawProjectionComputer = new RawProjectionComputer();
        this.f161868c = rawProjectionComputer;
        this.f161869d = new TypeParameterUpperBoundEraser(rawProjectionComputer, null, 2, 0 == true ? 1 : 0);
    }

    /* renamed from: e */
    public static final KotlinType m126033e(JavaTypeResolver javaTypeResolver, TypeParameterDescriptor typeParameterDescriptor, JavaTypeAttributes javaTypeAttributes, TypeConstructor typeConstructor, JavaClassifierType javaClassifierType) {
        TypeParameterUpperBoundEraser typeParameterUpperBoundEraser = javaTypeResolver.f161869d;
        ClassifierDescriptor classifierDescriptorMo124677c = typeConstructor.mo124677c();
        return typeParameterUpperBoundEraser.m129658e(typeParameterDescriptor, javaTypeAttributes.m126026k(classifierDescriptorMo124677c != null ? classifierDescriptorMo124677c.mo124825t() : null).m126025j(javaClassifierType.mo125426F()));
    }

    /* renamed from: m */
    public static /* synthetic */ KotlinType m126034m(JavaTypeResolver javaTypeResolver, JavaArrayType javaArrayType, JavaTypeAttributes javaTypeAttributes, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        return javaTypeResolver.m126045l(javaArrayType, javaTypeAttributes, z14);
    }

    /* renamed from: o */
    public static final ErrorType m126035o(JavaClassifierType javaClassifierType) {
        return ErrorUtils.m129899d(ErrorTypeKind.f164014i, javaClassifierType.mo125429w());
    }

    /* renamed from: b */
    public final boolean m126036b(JavaClassifierType javaClassifierType, ClassDescriptor classDescriptor) {
        Variance varianceMo124973k;
        if (!JavaTypesKt.m126077a((JavaType) CollectionsKt.m123306I0(javaClassifierType.mo125428r()))) {
            return false;
        }
        List<TypeParameterDescriptor> parameters = JavaToKotlinClassMapper.f160914a.m124727b(classDescriptor).mo124665o().getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) CollectionsKt.m123306I0(parameters);
        return (typeParameterDescriptor == null || (varianceMo124973k = typeParameterDescriptor.mo124973k()) == null || varianceMo124973k == Variance.f163861j) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<kotlin.reflect.jvm.internal.impl.types.TypeProjection> m126037c(kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType r10, kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributes r11, kotlin.reflect.jvm.internal.impl.types.TypeConstructor r12) {
        /*
            r9 = this;
            boolean r0 = r10.mo125426F()
            java.lang.String r1 = "getParameters(...)"
            if (r0 != 0) goto L24
            java.util.List r0 = r10.mo125428r()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L22
            java.util.List r0 = r12.getParameters()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L22
            goto L24
        L22:
            r0 = 0
            goto L25
        L24:
            r0 = 1
        L25:
            java.util.List r2 = r12.getParameters()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
            if (r0 == 0) goto L33
            java.util.List r9 = r9.m126038d(r10, r2, r12, r11)
            return r9
        L33:
            int r11 = r2.size()
            java.util.List r12 = r10.mo125428r()
            int r12 = r12.size()
            r0 = 10
            if (r11 == r12) goto L7e
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r9 = new java.util.ArrayList
            int r10 = kotlin.collections.C41064g.m123540y(r2, r0)
            r9.<init>(r10)
            java.util.Iterator r10 = r2.iterator()
        L52:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L79
            java.lang.Object r11 = r10.next()
            kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor r11 = (kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor) r11
            kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl r12 = new kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl
            kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind r0 = kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind.f164002Z
            kotlin.reflect.jvm.internal.impl.name.Name r11 = r11.getName()
            java.lang.String r11 = r11.m127888b()
            java.lang.String[] r11 = new java.lang.String[]{r11}
            kotlin.reflect.jvm.internal.impl.types.error.ErrorType r11 = kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils.m129899d(r0, r11)
            r12.<init>(r11)
            r9.add(r12)
            goto L52
        L79:
            java.util.List r9 = kotlin.collections.CollectionsKt.m123352q1(r9)
            return r9
        L7e:
            java.util.List r10 = r10.mo125428r()
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.lang.Iterable r10 = kotlin.collections.CollectionsKt.m123297A1(r10)
            java.util.ArrayList r11 = new java.util.ArrayList
            int r12 = kotlin.collections.C41064g.m123540y(r10, r0)
            r11.<init>(r12)
            java.util.Iterator r10 = r10.iterator()
        L95:
            boolean r12 = r10.hasNext()
            if (r12 == 0) goto Lca
            java.lang.Object r12 = r10.next()
            kotlin.collections.IndexedValue r12 = (kotlin.collections.IndexedValue) r12
            int r0 = r12.getIndex()
            java.lang.Object r12 = r12.m123383b()
            kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType r12 = (kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType) r12
            r2.size()
            java.lang.Object r0 = r2.get(r0)
            kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor r0 = (kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor) r0
            kotlin.reflect.jvm.internal.impl.types.TypeUsage r3 = kotlin.reflect.jvm.internal.impl.types.TypeUsage.f163851e
            r7 = 7
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributes r1 = kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributesKt.m126030b(r3, r4, r5, r6, r7, r8)
            kotlin.jvm.internal.Intrinsics.m123812g(r0)
            kotlin.reflect.jvm.internal.impl.types.TypeProjection r12 = r9.m126048q(r12, r1, r0)
            r11.add(r12)
            goto L95
        Lca:
            java.util.List r9 = kotlin.collections.CollectionsKt.m123352q1(r11)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolver.m126037c(kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType, kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributes, kotlin.reflect.jvm.internal.impl.types.TypeConstructor):java.util.List");
    }

    /* renamed from: d */
    public final List<TypeProjection> m126038d(JavaClassifierType javaClassifierType, List<? extends TypeParameterDescriptor> list, TypeConstructor typeConstructor, JavaTypeAttributes javaTypeAttributes) {
        JavaTypeResolver javaTypeResolver;
        JavaClassifierType javaClassifierType2;
        TypeConstructor typeConstructor2;
        JavaTypeAttributes javaTypeAttributes2;
        TypeProjection typeProjectionMo126050a;
        List<? extends TypeParameterDescriptor> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (TypeParameterDescriptor typeParameterDescriptor : list2) {
            if (TypeUtilsKt.m129944q(typeParameterDescriptor, null, javaTypeAttributes.mo126019c())) {
                typeProjectionMo126050a = TypeUtils.m129718t(typeParameterDescriptor, javaTypeAttributes);
                javaTypeResolver = this;
                javaClassifierType2 = javaClassifierType;
                typeConstructor2 = typeConstructor;
                javaTypeAttributes2 = javaTypeAttributes;
            } else {
                javaTypeResolver = this;
                javaClassifierType2 = javaClassifierType;
                typeConstructor2 = typeConstructor;
                javaTypeAttributes2 = javaTypeAttributes;
                typeProjectionMo126050a = javaTypeResolver.f161868c.mo126050a(typeParameterDescriptor, javaTypeAttributes2.m126025j(javaClassifierType2.mo125426F()), javaTypeResolver.f161869d, new LazyWrappedType(this.f161866a.m125791e(), new C5466a(javaTypeResolver, typeParameterDescriptor, javaTypeAttributes2, typeConstructor2, javaClassifierType2)));
            }
            arrayList.add(typeProjectionMo126050a);
            this = javaTypeResolver;
            javaTypeAttributes = javaTypeAttributes2;
            typeConstructor = typeConstructor2;
            javaClassifierType = javaClassifierType2;
        }
        return arrayList;
    }

    /* renamed from: f */
    public final SimpleType m126039f(JavaClassifierType javaClassifierType, JavaTypeAttributes javaTypeAttributes, SimpleType simpleType) {
        JavaClassifierType javaClassifierType2;
        TypeAttributes typeAttributesM129620b;
        if (simpleType == null || (typeAttributesM129620b = simpleType.mo128791L0()) == null) {
            javaClassifierType2 = javaClassifierType;
            typeAttributesM129620b = TypeAttributesKt.m129620b(new LazyJavaAnnotations(this.f161866a, javaClassifierType2, false, 4, null));
        } else {
            javaClassifierType2 = javaClassifierType;
        }
        TypeAttributes typeAttributes = typeAttributesM129620b;
        TypeConstructor typeConstructorM126040g = m126040g(javaClassifierType2, javaTypeAttributes);
        if (typeConstructorM126040g == null) {
            return null;
        }
        boolean zM126043j = m126043j(javaTypeAttributes);
        return (Intrinsics.m123810e(simpleType != null ? simpleType.mo128792M0() : null, typeConstructorM126040g) && !javaClassifierType2.mo125426F() && zM126043j) ? simpleType.mo126120T0(true) : KotlinTypeFactory.m129543m(typeAttributes, typeConstructorM126040g, m126037c(javaClassifierType2, javaTypeAttributes, typeConstructorM126040g), zM126043j, null, 16, null);
    }

    /* renamed from: g */
    public final TypeConstructor m126040g(JavaClassifierType javaClassifierType, JavaTypeAttributes javaTypeAttributes) {
        TypeConstructor typeConstructorMo124665o;
        JavaClassifier javaClassifierMo125427g = javaClassifierType.mo125427g();
        if (javaClassifierMo125427g == null) {
            return m126041h(javaClassifierType);
        }
        if (!(javaClassifierMo125427g instanceof JavaClass)) {
            if (javaClassifierMo125427g instanceof JavaTypeParameter) {
                TypeParameterDescriptor typeParameterDescriptorMo125796a = this.f161867b.mo125796a((JavaTypeParameter) javaClassifierMo125427g);
                if (typeParameterDescriptorMo125796a != null) {
                    return typeParameterDescriptorMo125796a.mo124665o();
                }
                return null;
            }
            throw new IllegalStateException("Unknown classifier kind: " + javaClassifierMo125427g);
        }
        JavaClass javaClass = (JavaClass) javaClassifierMo125427g;
        FqName fqNameMo125410e = javaClass.mo125410e();
        if (fqNameMo125410e != null) {
            ClassDescriptor classDescriptorM126044k = m126044k(javaClassifierType, javaTypeAttributes, fqNameMo125410e);
            if (classDescriptorM126044k == null) {
                classDescriptorM126044k = this.f161866a.m125787a().m125765n().mo125797a(javaClass);
            }
            return (classDescriptorM126044k == null || (typeConstructorMo124665o = classDescriptorM126044k.mo124665o()) == null) ? m126041h(javaClassifierType) : typeConstructorMo124665o;
        }
        throw new AssertionError("Class type should have a FQ name: " + javaClassifierMo125427g);
    }

    /* renamed from: h */
    public final TypeConstructor m126041h(JavaClassifierType javaClassifierType) {
        TypeConstructor typeConstructorMo124665o = this.f161866a.m125787a().m125753b().m126347f().m129077r().m124926d(ClassId.f162852d.m127850c(new FqName(javaClassifierType.mo125430y())), C41062e.m123518e(0)).mo124665o();
        Intrinsics.checkNotNullExpressionValue(typeConstructorMo124665o, "getTypeConstructor(...)");
        return typeConstructorMo124665o;
    }

    /* renamed from: i */
    public final boolean m126042i(Variance variance, TypeParameterDescriptor typeParameterDescriptor) {
        return (typeParameterDescriptor.mo124973k() == Variance.f163859h || variance == typeParameterDescriptor.mo124973k()) ? false : true;
    }

    /* renamed from: j */
    public final boolean m126043j(JavaTypeAttributes javaTypeAttributes) {
        return (javaTypeAttributes.m126022g() == JavaTypeFlexibility.f161863f || javaTypeAttributes.m126023h() || javaTypeAttributes.mo126018b() == TypeUsage.f163850d) ? false : true;
    }

    /* renamed from: k */
    public final ClassDescriptor m126044k(JavaClassifierType javaClassifierType, JavaTypeAttributes javaTypeAttributes, FqName fqName) {
        if (javaTypeAttributes.m126023h() && Intrinsics.m123810e(fqName, JavaTypeResolverKt.f161870a)) {
            return this.f161866a.m125787a().m125767p().m124610d();
        }
        JavaToKotlinClassMapper javaToKotlinClassMapper = JavaToKotlinClassMapper.f160914a;
        ClassDescriptor classDescriptorM124725f = JavaToKotlinClassMapper.m124725f(javaToKotlinClassMapper, fqName, this.f161866a.m125790d().mo124917q(), null, 4, null);
        if (classDescriptorM124725f == null) {
            return null;
        }
        return (javaToKotlinClassMapper.m124729d(classDescriptorM124725f) && (javaTypeAttributes.m126022g() == JavaTypeFlexibility.f161863f || javaTypeAttributes.mo126018b() == TypeUsage.f163850d || m126036b(javaClassifierType, classDescriptorM124725f))) ? javaToKotlinClassMapper.m124727b(classDescriptorM124725f) : classDescriptorM124725f;
    }

    @NotNull
    /* renamed from: l */
    public final KotlinType m126045l(@NotNull JavaArrayType arrayType, @NotNull JavaTypeAttributes attr, boolean z14) {
        Intrinsics.checkNotNullParameter(arrayType, "arrayType");
        Intrinsics.checkNotNullParameter(attr, "attr");
        JavaType javaTypeMo125388l = arrayType.mo125388l();
        JavaPrimitiveType javaPrimitiveType = javaTypeMo125388l instanceof JavaPrimitiveType ? (JavaPrimitiveType) javaTypeMo125388l : null;
        PrimitiveType type = javaPrimitiveType != null ? javaPrimitiveType.getType() : null;
        LazyJavaAnnotations lazyJavaAnnotations = new LazyJavaAnnotations(this.f161866a, arrayType, true);
        if (type != null) {
            SimpleType simpleTypeM124561O = this.f161866a.m125790d().mo124917q().m124561O(type);
            Intrinsics.m123812g(simpleTypeM124561O);
            KotlinType kotlinTypeM129924C = TypeUtilsKt.m129924C(simpleTypeM124561O, new CompositeAnnotations(simpleTypeM124561O.getAnnotations(), lazyJavaAnnotations));
            Intrinsics.m123813h(kotlinTypeM129924C, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
            SimpleType simpleType = (SimpleType) kotlinTypeM129924C;
            return attr.m126023h() ? simpleType : KotlinTypeFactory.m129536e(simpleType, simpleType.mo126120T0(true));
        }
        KotlinType kotlinTypeM126047p = m126047p(javaTypeMo125388l, JavaTypeAttributesKt.m126030b(TypeUsage.f163851e, attr.m126023h(), false, null, 6, null));
        if (attr.m126023h()) {
            SimpleType simpleTypeM124578m = this.f161866a.m125790d().mo124917q().m124578m(z14 ? Variance.f163861j : Variance.f163859h, kotlinTypeM126047p, lazyJavaAnnotations);
            Intrinsics.checkNotNullExpressionValue(simpleTypeM124578m, "getArrayType(...)");
            return simpleTypeM124578m;
        }
        SimpleType simpleTypeM124578m2 = this.f161866a.m125790d().mo124917q().m124578m(Variance.f163859h, kotlinTypeM126047p, lazyJavaAnnotations);
        Intrinsics.checkNotNullExpressionValue(simpleTypeM124578m2, "getArrayType(...)");
        return KotlinTypeFactory.m129536e(simpleTypeM124578m2, this.f161866a.m125790d().mo124917q().m124578m(Variance.f163861j, kotlinTypeM126047p, lazyJavaAnnotations).mo126120T0(true));
    }

    /* renamed from: n */
    public final KotlinType m126046n(JavaClassifierType javaClassifierType, JavaTypeAttributes javaTypeAttributes) {
        boolean z14 = (javaTypeAttributes.m126023h() || javaTypeAttributes.mo126018b() == TypeUsage.f163850d) ? false : true;
        boolean zMo125426F = javaClassifierType.mo125426F();
        if (!zMo125426F && !z14) {
            SimpleType simpleTypeM126039f = m126039f(javaClassifierType, javaTypeAttributes, null);
            return simpleTypeM126039f != null ? simpleTypeM126039f : m126035o(javaClassifierType);
        }
        SimpleType simpleTypeM126039f2 = m126039f(javaClassifierType, javaTypeAttributes.m126027l(JavaTypeFlexibility.f161863f), null);
        if (simpleTypeM126039f2 == null) {
            return m126035o(javaClassifierType);
        }
        SimpleType simpleTypeM126039f3 = m126039f(javaClassifierType, javaTypeAttributes.m126027l(JavaTypeFlexibility.f161862e), simpleTypeM126039f2);
        return simpleTypeM126039f3 == null ? m126035o(javaClassifierType) : zMo125426F ? new RawTypeImpl(simpleTypeM126039f2, simpleTypeM126039f3) : KotlinTypeFactory.m129536e(simpleTypeM126039f2, simpleTypeM126039f3);
    }

    @NotNull
    /* renamed from: p */
    public final KotlinType m126047p(JavaType javaType, @NotNull JavaTypeAttributes attr) {
        KotlinType kotlinTypeM126047p;
        Intrinsics.checkNotNullParameter(attr, "attr");
        if (javaType instanceof JavaPrimitiveType) {
            PrimitiveType type = ((JavaPrimitiveType) javaType).getType();
            SimpleType simpleTypeM124563R = type != null ? this.f161866a.m125790d().mo124917q().m124563R(type) : this.f161866a.m125790d().mo124917q().m124570Z();
            Intrinsics.m123812g(simpleTypeM124563R);
            return simpleTypeM124563R;
        }
        if (javaType instanceof JavaClassifierType) {
            return m126046n((JavaClassifierType) javaType, attr);
        }
        if (javaType instanceof JavaArrayType) {
            return m126034m(this, (JavaArrayType) javaType, attr, false, 4, null);
        }
        if (javaType instanceof JavaWildcardType) {
            JavaType javaTypeMo125460q = ((JavaWildcardType) javaType).mo125460q();
            if (javaTypeMo125460q != null && (kotlinTypeM126047p = m126047p(javaTypeMo125460q, attr)) != null) {
                return kotlinTypeM126047p;
            }
            SimpleType simpleTypeM124590y = this.f161866a.m125790d().mo124917q().m124590y();
            Intrinsics.checkNotNullExpressionValue(simpleTypeM124590y, "getDefaultBound(...)");
            return simpleTypeM124590y;
        }
        if (javaType == null) {
            SimpleType simpleTypeM124590y2 = this.f161866a.m125790d().mo124917q().m124590y();
            Intrinsics.checkNotNullExpressionValue(simpleTypeM124590y2, "getDefaultBound(...)");
            return simpleTypeM124590y2;
        }
        throw new UnsupportedOperationException("Unsupported type: " + javaType);
    }

    /* renamed from: q */
    public final TypeProjection m126048q(JavaType javaType, JavaTypeAttributes javaTypeAttributes, TypeParameterDescriptor typeParameterDescriptor) {
        if (!(javaType instanceof JavaWildcardType)) {
            return new TypeProjectionImpl(Variance.f163859h, m126047p(javaType, javaTypeAttributes));
        }
        JavaWildcardType javaWildcardType = (JavaWildcardType) javaType;
        JavaType javaTypeMo125460q = javaWildcardType.mo125460q();
        Variance variance = javaWildcardType.mo125457M() ? Variance.f163861j : Variance.f163860i;
        if (javaTypeMo125460q == null || m126042i(variance, typeParameterDescriptor)) {
            TypeProjection typeProjectionM129718t = TypeUtils.m129718t(typeParameterDescriptor, javaTypeAttributes);
            Intrinsics.checkNotNullExpressionValue(typeProjectionM129718t, "makeStarProjection(...)");
            return typeProjectionM129718t;
        }
        AnnotationDescriptor annotationDescriptorM125670a = UtilsKt.m125670a(this.f161866a, javaWildcardType);
        KotlinType kotlinTypeM126047p = m126047p(javaTypeMo125460q, JavaTypeAttributesKt.m126030b(TypeUsage.f163851e, false, false, null, 7, null));
        if (annotationDescriptorM125670a != null) {
            kotlinTypeM126047p = TypeUtilsKt.m129924C(kotlinTypeM126047p, Annotations.f161070o0.m125011a(CollectionsKt.m123318U0(kotlinTypeM126047p.getAnnotations(), annotationDescriptorM125670a)));
        }
        return TypeUtilsKt.m129938k(kotlinTypeM126047p, variance, typeParameterDescriptor);
    }
}
