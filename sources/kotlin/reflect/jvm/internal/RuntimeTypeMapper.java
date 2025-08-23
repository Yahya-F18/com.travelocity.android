package kotlin.reflect.jvm.internal;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.JvmFunctionSignature;
import kotlin.reflect.jvm.internal.JvmPropertySignature;
import kotlin.reflect.jvm.internal.calls.ValueClassAwareCallerKt;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.CloneableClassScope;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaConstructor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaField;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAbi;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElement;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedCallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: RuntimeTypeMapper.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001eR\u001e\u0010#\u001a\u0004\u0018\u00010 *\u0006\u0012\u0002\b\u00030\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"Lkotlin/reflect/jvm/internal/RuntimeTypeMapper;", "", "<init>", "()V", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "possiblySubstitutedFunction", "Lkotlin/reflect/jvm/internal/JvmFunctionSignature;", "g", "(Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Lkotlin/reflect/jvm/internal/JvmFunctionSignature;", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "possiblyOverriddenProperty", "Lkotlin/reflect/jvm/internal/JvmPropertySignature;", PhoneLaunchActivity.TAG, "(Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;)Lkotlin/reflect/jvm/internal/JvmPropertySignature;", "Ljava/lang/Class;", "klass", "Lkotlin/reflect/jvm/internal/impl/name/ClassId;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Class;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;", "descriptor", "", "b", "(Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Z", "Lkotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;", "d", "(Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Lkotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "", "e", "(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Ljava/lang/String;", "Lkotlin/reflect/jvm/internal/impl/name/ClassId;", "JAVA_LANG_VOID", "Lkotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;", "getPrimitiveType", "(Ljava/lang/Class;)Lorg/jetbrains/kotlin/builtins/PrimitiveType;", "primitiveType", "kotlin-reflection"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class RuntimeTypeMapper {

    /* renamed from: a */
    @NotNull
    public static final RuntimeTypeMapper f160594a = new RuntimeTypeMapper();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final ClassId JAVA_LANG_VOID = ClassId.f162852d.m127850c(new FqName("java.lang.Void"));

    private RuntimeTypeMapper() {
    }

    /* renamed from: a */
    public final PrimitiveType m124373a(Class<?> cls) {
        if (cls.isPrimitive()) {
            return JvmPrimitiveType.m128927b(cls.getSimpleName()).m128931p();
        }
        return null;
    }

    /* renamed from: b */
    public final boolean m124374b(FunctionDescriptor descriptor) {
        if (DescriptorFactory.m128581p(descriptor) || DescriptorFactory.m128582q(descriptor)) {
            return true;
        }
        return Intrinsics.m123810e(descriptor.getName(), CloneableClassScope.f160890e.m124701a()) && descriptor.mo124814j().isEmpty();
    }

    @NotNull
    /* renamed from: c */
    public final ClassId m124375c(@NotNull Class<?> klass) {
        ClassId classIdM124717m;
        Intrinsics.checkNotNullParameter(klass, "klass");
        if (!klass.isArray()) {
            if (Intrinsics.m123810e(klass, Void.TYPE)) {
                return JAVA_LANG_VOID;
            }
            PrimitiveType primitiveTypeM124373a = m124373a(klass);
            if (primitiveTypeM124373a != null) {
                return new ClassId(StandardNames.f160701A, primitiveTypeM124373a.m124605r());
            }
            ClassId classIdM125366e = ReflectClassUtilKt.m125366e(klass);
            return (classIdM125366e.m127846i() || (classIdM124717m = JavaToKotlinClassMap.f160894a.m124717m(classIdM125366e.m127839a())) == null) ? classIdM125366e : classIdM124717m;
        }
        Class<?> componentType = klass.getComponentType();
        Intrinsics.checkNotNullExpressionValue(componentType, "getComponentType(...)");
        PrimitiveType primitiveTypeM124373a2 = m124373a(componentType);
        if (primitiveTypeM124373a2 != null) {
            return new ClassId(StandardNames.f160701A, primitiveTypeM124373a2.m124603p());
        }
        ClassId.Companion companion = ClassId.f162852d;
        FqName fqNameM127874l = StandardNames.FqNames.f160792i.m127874l();
        Intrinsics.checkNotNullExpressionValue(fqNameM127874l, "toSafe(...)");
        return companion.m127850c(fqNameM127874l);
    }

    /* renamed from: d */
    public final JvmFunctionSignature.KotlinFunction m124376d(FunctionDescriptor descriptor) {
        return new JvmFunctionSignature.KotlinFunction(new JvmMemberSignature.Method(m124377e(descriptor), MethodSignatureMappingKt.m126418c(descriptor, false, false, 1, null)));
    }

    /* renamed from: e */
    public final String m124377e(CallableMemberDescriptor descriptor) {
        String strM125633e = SpecialBuiltinMembers.m125633e(descriptor);
        if (strM125633e != null) {
            return strM125633e;
        }
        if (descriptor instanceof PropertyGetterDescriptor) {
            String strM127888b = DescriptorUtilsKt.m128893w(descriptor).getName().m127888b();
            Intrinsics.checkNotNullExpressionValue(strM127888b, "asString(...)");
            return JvmAbi.m125593b(strM127888b);
        }
        if (descriptor instanceof PropertySetterDescriptor) {
            String strM127888b2 = DescriptorUtilsKt.m128893w(descriptor).getName().m127888b();
            Intrinsics.checkNotNullExpressionValue(strM127888b2, "asString(...)");
            return JvmAbi.m125596e(strM127888b2);
        }
        String strM127888b3 = descriptor.getName().m127888b();
        Intrinsics.checkNotNullExpressionValue(strM127888b3, "asString(...)");
        return strM127888b3;
    }

    @NotNull
    /* renamed from: f */
    public final JvmPropertySignature m124378f(@NotNull PropertyDescriptor possiblyOverriddenProperty) {
        Intrinsics.checkNotNullParameter(possiblyOverriddenProperty, "possiblyOverriddenProperty");
        PropertyDescriptor propertyDescriptorMo124810a = ((PropertyDescriptor) DescriptorUtils.m128595L(possiblyOverriddenProperty)).mo125214K0();
        Intrinsics.checkNotNullExpressionValue(propertyDescriptorMo124810a, "getOriginal(...)");
        if (propertyDescriptorMo124810a instanceof DeserializedPropertyDescriptor) {
            DeserializedPropertyDescriptor deserializedPropertyDescriptor = (DeserializedPropertyDescriptor) propertyDescriptorMo124810a;
            ProtoBuf.Property propertyM129336g1 = deserializedPropertyDescriptor.mo129196M();
            GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, JvmProtoBuf.JvmPropertySignature> propertySignature = JvmProtoBuf.f162728d;
            Intrinsics.checkNotNullExpressionValue(propertySignature, "propertySignature");
            JvmProtoBuf.JvmPropertySignature jvmPropertySignature = (JvmProtoBuf.JvmPropertySignature) ProtoBufUtilKt.m127611a(propertyM129336g1, propertySignature);
            if (jvmPropertySignature != null) {
                return new JvmPropertySignature.KotlinProperty(propertyDescriptorMo124810a, propertyM129336g1, jvmPropertySignature, deserializedPropertyDescriptor.mo129197c0(), deserializedPropertyDescriptor.mo129195B());
            }
        } else if (propertyDescriptorMo124810a instanceof JavaPropertyDescriptor) {
            JavaPropertyDescriptor javaPropertyDescriptor = (JavaPropertyDescriptor) propertyDescriptorMo124810a;
            SourceElement sourceElementMo124660i = javaPropertyDescriptor.mo124660i();
            JavaSourceElement javaSourceElement = sourceElementMo124660i instanceof JavaSourceElement ? (JavaSourceElement) sourceElementMo124660i : null;
            JavaElement javaElementMo125340c = javaSourceElement != null ? javaSourceElement.mo125340c() : null;
            if (javaElementMo125340c instanceof ReflectJavaField) {
                return new JvmPropertySignature.JavaField(((ReflectJavaField) javaElementMo125340c).mo125431P());
            }
            if (javaElementMo125340c instanceof ReflectJavaMethod) {
                Method methodMo125431P = ((ReflectJavaMethod) javaElementMo125340c).mo125431P();
                PropertySetterDescriptor propertySetterDescriptorMo124955d = javaPropertyDescriptor.mo124955d();
                SourceElement sourceElementMo124660i2 = propertySetterDescriptorMo124955d != null ? propertySetterDescriptorMo124955d.mo124660i() : null;
                JavaSourceElement javaSourceElement2 = sourceElementMo124660i2 instanceof JavaSourceElement ? (JavaSourceElement) sourceElementMo124660i2 : null;
                JavaElement javaElementMo125340c2 = javaSourceElement2 != null ? javaSourceElement2.mo125340c() : null;
                ReflectJavaMethod reflectJavaMethod = javaElementMo125340c2 instanceof ReflectJavaMethod ? (ReflectJavaMethod) javaElementMo125340c2 : null;
                return new JvmPropertySignature.JavaMethodProperty(methodMo125431P, reflectJavaMethod != null ? reflectJavaMethod.mo125431P() : null);
            }
            throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java field " + propertyDescriptorMo124810a + " (source = " + javaElementMo125340c + ')');
        }
        PropertyGetterDescriptor propertyGetterDescriptorMo124956f = propertyDescriptorMo124810a.mo124956f();
        Intrinsics.m123812g(propertyGetterDescriptorMo124956f);
        JvmFunctionSignature.KotlinFunction kotlinFunctionM124376d = m124376d(propertyGetterDescriptorMo124956f);
        PropertySetterDescriptor propertySetterDescriptorMo124955d2 = propertyDescriptorMo124810a.mo124955d();
        return new JvmPropertySignature.MappedKotlinProperty(kotlinFunctionM124376d, propertySetterDescriptorMo124955d2 != null ? m124376d(propertySetterDescriptorMo124955d2) : null);
    }

    @NotNull
    /* renamed from: g */
    public final JvmFunctionSignature m124379g(@NotNull FunctionDescriptor possiblySubstitutedFunction) {
        Method methodMo125431P;
        JvmMemberSignature.Method methodM127831b;
        JvmMemberSignature.Method methodM127833e;
        Intrinsics.checkNotNullParameter(possiblySubstitutedFunction, "possiblySubstitutedFunction");
        FunctionDescriptor functionDescriptorMo124810a = ((FunctionDescriptor) DescriptorUtils.m128595L(possiblySubstitutedFunction)).mo125214K0();
        Intrinsics.checkNotNullExpressionValue(functionDescriptorMo124810a, "getOriginal(...)");
        if (!(functionDescriptorMo124810a instanceof DeserializedCallableMemberDescriptor)) {
            if (functionDescriptorMo124810a instanceof JavaMethodDescriptor) {
                SourceElement sourceElementMo124660i = ((JavaMethodDescriptor) functionDescriptorMo124810a).mo124660i();
                JavaSourceElement javaSourceElement = sourceElementMo124660i instanceof JavaSourceElement ? (JavaSourceElement) sourceElementMo124660i : null;
                JavaElement javaElementMo125340c = javaSourceElement != null ? javaSourceElement.mo125340c() : null;
                ReflectJavaMethod reflectJavaMethod = javaElementMo125340c instanceof ReflectJavaMethod ? (ReflectJavaMethod) javaElementMo125340c : null;
                if (reflectJavaMethod != null && (methodMo125431P = reflectJavaMethod.mo125431P()) != null) {
                    return new JvmFunctionSignature.JavaMethod(methodMo125431P);
                }
                throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java method " + functionDescriptorMo124810a);
            }
            if (!(functionDescriptorMo124810a instanceof JavaClassConstructorDescriptor)) {
                if (m124374b(functionDescriptorMo124810a)) {
                    return m124376d(functionDescriptorMo124810a);
                }
                throw new KotlinReflectionInternalError("Unknown origin of " + functionDescriptorMo124810a + " (" + functionDescriptorMo124810a.getClass() + ')');
            }
            SourceElement sourceElementMo124660i2 = ((JavaClassConstructorDescriptor) functionDescriptorMo124810a).mo124660i();
            JavaSourceElement javaSourceElement2 = sourceElementMo124660i2 instanceof JavaSourceElement ? (JavaSourceElement) sourceElementMo124660i2 : null;
            JavaElement javaElementMo125340c2 = javaSourceElement2 != null ? javaSourceElement2.mo125340c() : null;
            if (javaElementMo125340c2 instanceof ReflectJavaConstructor) {
                return new JvmFunctionSignature.JavaConstructor(((ReflectJavaConstructor) javaElementMo125340c2).mo125431P());
            }
            if (javaElementMo125340c2 instanceof ReflectJavaClass) {
                ReflectJavaClass reflectJavaClass = (ReflectJavaClass) javaElementMo125340c2;
                if (reflectJavaClass.mo125414m()) {
                    return new JvmFunctionSignature.FakeJavaAnnotationConstructor(reflectJavaClass.getElement());
                }
            }
            throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java constructor " + functionDescriptorMo124810a + " (" + javaElementMo125340c2 + ')');
        }
        DeserializedMemberDescriptor deserializedMemberDescriptor = (DeserializedMemberDescriptor) functionDescriptorMo124810a;
        MessageLite messageLiteMo129196M = deserializedMemberDescriptor.mo129196M();
        if ((messageLiteMo129196M instanceof ProtoBuf.Function) && (methodM127833e = JvmProtoBufUtil.f162842a.m127833e((ProtoBuf.Function) messageLiteMo129196M, deserializedMemberDescriptor.mo129197c0(), deserializedMemberDescriptor.mo129195B())) != null) {
            return new JvmFunctionSignature.KotlinFunction(methodM127833e);
        }
        if (!(messageLiteMo129196M instanceof ProtoBuf.Constructor) || (methodM127831b = JvmProtoBufUtil.f162842a.m127831b((ProtoBuf.Constructor) messageLiteMo129196M, deserializedMemberDescriptor.mo129197c0(), deserializedMemberDescriptor.mo129195B())) == null) {
            return m124376d(functionDescriptorMo124810a);
        }
        DeclarationDescriptor declarationDescriptorMo124658b = possiblySubstitutedFunction.mo124658b();
        Intrinsics.checkNotNullExpressionValue(declarationDescriptorMo124658b, "getContainingDeclaration(...)");
        if (InlineClassesUtilsKt.m128624b(declarationDescriptorMo124658b)) {
            return new JvmFunctionSignature.KotlinFunction(methodM127831b);
        }
        DeclarationDescriptor declarationDescriptorMo124658b2 = possiblySubstitutedFunction.mo124658b();
        Intrinsics.checkNotNullExpressionValue(declarationDescriptorMo124658b2, "getContainingDeclaration(...)");
        if (!InlineClassesUtilsKt.m128626d(declarationDescriptorMo124658b2)) {
            return new JvmFunctionSignature.KotlinConstructor(methodM127831b);
        }
        ConstructorDescriptor constructorDescriptor = (ConstructorDescriptor) possiblySubstitutedFunction;
        if (constructorDescriptor.mo124832o0()) {
            if (!Intrinsics.m123810e(methodM127831b.m127815e(), "constructor-impl") || !C41405k.m130421z(methodM127831b.m127814d(), ")V", false, 2, null)) {
                throw new IllegalArgumentException(("Invalid signature: " + methodM127831b).toString());
            }
        } else {
            if (!Intrinsics.m123810e(methodM127831b.m127815e(), "constructor-impl")) {
                throw new IllegalArgumentException(("Invalid signature: " + methodM127831b).toString());
            }
            ClassDescriptor classDescriptorMo124831L = constructorDescriptor.mo124831L();
            Intrinsics.checkNotNullExpressionValue(classDescriptorMo124831L, "getConstructedClass(...)");
            String strM124471u = ValueClassAwareCallerKt.m124471u(classDescriptorMo124831L);
            if (C41405k.m130421z(methodM127831b.m127814d(), ")V", false, 2, null)) {
                methodM127831b = JvmMemberSignature.Method.m127812c(methodM127831b, null, StringsKt.m130283G0(methodM127831b.m127814d(), "V") + strM124471u, 1, null);
            } else if (!C41405k.m130421z(methodM127831b.m127814d(), strM124471u, false, 2, null)) {
                throw new IllegalArgumentException(("Invalid signature: " + methodM127831b).toString());
            }
        }
        return new JvmFunctionSignature.KotlinFunction(methodM127831b);
    }
}
