package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.SuspendFunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.ExpandedTypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.SimpleClassicTypeSystemContext;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.utils.FunctionsKt;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: descriptorBasedTypeSignatureMapping.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class DescriptorBasedTypeSignatureMappingKt {
    @NotNull
    /* renamed from: a */
    public static final String m126330a(@NotNull ClassDescriptor klass, @NotNull TypeMappingConfiguration<?> typeMappingConfiguration) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        Intrinsics.checkNotNullParameter(typeMappingConfiguration, "typeMappingConfiguration");
        String strMo126439d = typeMappingConfiguration.mo126439d(klass);
        if (strMo126439d != null) {
            return strMo126439d;
        }
        DeclarationDescriptor declarationDescriptorMo124658b = klass.mo124658b();
        Intrinsics.checkNotNullExpressionValue(declarationDescriptorMo124658b, "getContainingDeclaration(...)");
        String strM127890k = SpecialNames.m127894b(klass.getName()).m127890k();
        Intrinsics.checkNotNullExpressionValue(strM127890k, "getIdentifier(...)");
        if (declarationDescriptorMo124658b instanceof PackageFragmentDescriptor) {
            FqName fqNameMo124932e = ((PackageFragmentDescriptor) declarationDescriptorMo124658b).mo124932e();
            if (fqNameMo124932e.m127855d()) {
                return strM127890k;
            }
            StringBuilder sb4 = new StringBuilder();
            String strM127853b = fqNameMo124932e.m127853b();
            Intrinsics.checkNotNullExpressionValue(strM127853b, "asString(...)");
            sb4.append(C41405k.m130406I(strM127853b, '.', '/', false, 4, null));
            sb4.append('/');
            sb4.append(strM127890k);
            return sb4.toString();
        }
        ClassDescriptor classDescriptor = declarationDescriptorMo124658b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo124658b : null;
        if (classDescriptor == null) {
            throw new IllegalArgumentException("Unexpected container: " + declarationDescriptorMo124658b + " for " + klass);
        }
        String strMo126437b = typeMappingConfiguration.mo126437b(classDescriptor);
        if (strMo126437b == null) {
            strMo126437b = m126330a(classDescriptor, typeMappingConfiguration);
        }
        return strMo126437b + '$' + strM127890k;
    }

    /* renamed from: b */
    public static /* synthetic */ String m126331b(ClassDescriptor classDescriptor, TypeMappingConfiguration typeMappingConfiguration, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            typeMappingConfiguration = TypeMappingConfigurationImpl.f162031a;
        }
        return m126330a(classDescriptor, typeMappingConfiguration);
    }

    /* renamed from: c */
    public static final boolean m126332c(@NotNull CallableDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (descriptor instanceof ConstructorDescriptor) {
            return true;
        }
        KotlinType returnType = descriptor.getReturnType();
        Intrinsics.m123812g(returnType);
        if (!KotlinBuiltIns.m124512C0(returnType)) {
            return false;
        }
        KotlinType returnType2 = descriptor.getReturnType();
        Intrinsics.m123812g(returnType2);
        return (TypeUtils.m129710l(returnType2) || (descriptor instanceof PropertyGetterDescriptor)) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v31, types: [T, java.lang.Object] */
    @NotNull
    /* renamed from: d */
    public static final <T> T m126333d(@NotNull KotlinType kotlinType, @NotNull JvmTypeFactory<T> factory, @NotNull TypeMappingMode mode, @NotNull TypeMappingConfiguration<? extends T> typeMappingConfiguration, JvmDescriptorTypeWriter<T> jvmDescriptorTypeWriter, @NotNull Function3<? super KotlinType, ? super T, ? super TypeMappingMode, Unit> writeGenericType) {
        T tMo126436a;
        KotlinType kotlinType2;
        Object objM126333d;
        Intrinsics.checkNotNullParameter(kotlinType, "kotlinType");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(typeMappingConfiguration, "typeMappingConfiguration");
        Intrinsics.checkNotNullParameter(writeGenericType, "writeGenericType");
        KotlinType kotlinTypeMo126438c = typeMappingConfiguration.mo126438c(kotlinType);
        if (kotlinTypeMo126438c != null) {
            return (T) m126333d(kotlinTypeMo126438c, factory, mode, typeMappingConfiguration, jvmDescriptorTypeWriter, writeGenericType);
        }
        if (FunctionTypesKt.m124505r(kotlinType)) {
            return (T) m126333d(SuspendFunctionTypesKt.m124626a(kotlinType), factory, mode, typeMappingConfiguration, jvmDescriptorTypeWriter, writeGenericType);
        }
        SimpleClassicTypeSystemContext simpleClassicTypeSystemContext = SimpleClassicTypeSystemContext.f163898a;
        Object objM126451b = TypeSignatureMappingKt.m126451b(simpleClassicTypeSystemContext, kotlinType, factory, mode);
        if (objM126451b != null) {
            ?? r84 = (Object) TypeSignatureMappingKt.m126450a(factory, objM126451b, mode.m126446d());
            writeGenericType.invoke(kotlinType, r84, mode);
            return r84;
        }
        TypeConstructor typeConstructorMo128792M0 = kotlinType.mo128792M0();
        if (typeConstructorMo128792M0 instanceof IntersectionTypeConstructor) {
            IntersectionTypeConstructor intersectionTypeConstructor = (IntersectionTypeConstructor) typeConstructorMo128792M0;
            KotlinType kotlinTypeM129527l = intersectionTypeConstructor.m129527l();
            if (kotlinTypeM129527l == null) {
                kotlinTypeM129527l = typeMappingConfiguration.mo126441f(intersectionTypeConstructor.mo125053f());
            }
            return (T) m126333d(TypeUtilsKt.m129925D(kotlinTypeM129527l), factory, mode, typeMappingConfiguration, jvmDescriptorTypeWriter, writeGenericType);
        }
        ClassifierDescriptor classifierDescriptorMo124677c = typeConstructorMo128792M0.mo124677c();
        if (classifierDescriptorMo124677c == null) {
            throw new UnsupportedOperationException("no descriptor for type constructor of " + kotlinType);
        }
        if (ErrorUtils.m129900m(classifierDescriptorMo124677c)) {
            T t14 = (T) factory.mo126396f("error/NonExistentClass");
            typeMappingConfiguration.mo126440e(kotlinType, (ClassDescriptor) classifierDescriptorMo124677c);
            if (jvmDescriptorTypeWriter != 0) {
                jvmDescriptorTypeWriter.m126363c(t14);
            }
            return t14;
        }
        boolean z14 = classifierDescriptorMo124677c instanceof ClassDescriptor;
        if (z14 && KotlinBuiltIns.m124522c0(kotlinType)) {
            if (kotlinType.mo128790K0().size() != 1) {
                throw new UnsupportedOperationException("arrays must have one type argument");
            }
            TypeProjection typeProjection = kotlinType.mo128790K0().get(0);
            KotlinType type = typeProjection.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            if (typeProjection.mo129576c() == Variance.f163860i) {
                objM126333d = factory.mo126396f("java/lang/Object");
                if (jvmDescriptorTypeWriter != 0) {
                    jvmDescriptorTypeWriter.m126362b();
                    jvmDescriptorTypeWriter.m126363c(objM126333d);
                    jvmDescriptorTypeWriter.m126361a();
                }
            } else {
                if (jvmDescriptorTypeWriter != 0) {
                    jvmDescriptorTypeWriter.m126362b();
                }
                Variance varianceMo129576c = typeProjection.mo129576c();
                Intrinsics.checkNotNullExpressionValue(varianceMo129576c, "getProjectionKind(...)");
                objM126333d = m126333d(type, factory, mode.m126448f(varianceMo129576c, true), typeMappingConfiguration, jvmDescriptorTypeWriter, writeGenericType);
                if (jvmDescriptorTypeWriter != 0) {
                    jvmDescriptorTypeWriter.m126361a();
                }
            }
            return (T) factory.mo126391a('[' + factory.mo126395e(objM126333d));
        }
        if (!z14) {
            if (!(classifierDescriptorMo124677c instanceof TypeParameterDescriptor)) {
                if ((classifierDescriptorMo124677c instanceof TypeAliasDescriptor) && mode.m126444b()) {
                    return (T) m126333d(((TypeAliasDescriptor) classifierDescriptorMo124677c).mo124969b0(), factory, mode, typeMappingConfiguration, jvmDescriptorTypeWriter, writeGenericType);
                }
                throw new UnsupportedOperationException("Unknown type " + kotlinType);
            }
            KotlinType kotlinTypeM129942o = TypeUtilsKt.m129942o((TypeParameterDescriptor) classifierDescriptorMo124677c);
            if (kotlinType.mo126119N0()) {
                kotlinTypeM129942o = TypeUtilsKt.m129923B(kotlinTypeM129942o);
            }
            T t15 = (T) m126333d(kotlinTypeM129942o, factory, mode, typeMappingConfiguration, null, FunctionsKt.m130054l());
            if (jvmDescriptorTypeWriter != 0) {
                Name name = classifierDescriptorMo124677c.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                jvmDescriptorTypeWriter.m126365e(name, t15);
            }
            return t15;
        }
        if (InlineClassesUtilsKt.m128624b(classifierDescriptorMo124677c) && !mode.m126445c() && (kotlinType2 = (KotlinType) ExpandedTypeUtilsKt.m129503a(simpleClassicTypeSystemContext, kotlinType)) != null) {
            return (T) m126333d(kotlinType2, factory, mode.m126449g(), typeMappingConfiguration, jvmDescriptorTypeWriter, writeGenericType);
        }
        if (mode.m126447e() && KotlinBuiltIns.m124533l0((ClassDescriptor) classifierDescriptorMo124677c)) {
            tMo126436a = (Object) factory.mo126392b();
        } else {
            ClassDescriptor classDescriptor = (ClassDescriptor) classifierDescriptorMo124677c;
            ClassDescriptor classDescriptorMo124810a = classDescriptor.mo125214K0();
            Intrinsics.checkNotNullExpressionValue(classDescriptorMo124810a, "getOriginal(...)");
            tMo126436a = typeMappingConfiguration.mo126436a(classDescriptorMo124810a);
            if (tMo126436a == null) {
                if (classDescriptor.mo124659h() == ClassKind.f160973h) {
                    DeclarationDescriptor declarationDescriptorMo124658b = classDescriptor.mo124658b();
                    Intrinsics.m123813h(declarationDescriptorMo124658b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    classDescriptor = (ClassDescriptor) declarationDescriptorMo124658b;
                }
                ClassDescriptor classDescriptorMo124810a2 = classDescriptor.mo125214K0();
                Intrinsics.checkNotNullExpressionValue(classDescriptorMo124810a2, "getOriginal(...)");
                tMo126436a = (Object) factory.mo126396f(m126330a(classDescriptorMo124810a2, typeMappingConfiguration));
            }
        }
        writeGenericType.invoke(kotlinType, tMo126436a, mode);
        return tMo126436a;
    }

    /* renamed from: e */
    public static /* synthetic */ Object m126334e(KotlinType kotlinType, JvmTypeFactory jvmTypeFactory, TypeMappingMode typeMappingMode, TypeMappingConfiguration typeMappingConfiguration, JvmDescriptorTypeWriter jvmDescriptorTypeWriter, Function3 function3, int i14, Object obj) {
        if ((i14 & 32) != 0) {
            function3 = FunctionsKt.m130054l();
        }
        return m126333d(kotlinType, jvmTypeFactory, typeMappingMode, typeMappingConfiguration, jvmDescriptorTypeWriter, function3);
    }
}
