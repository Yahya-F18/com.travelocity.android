package kotlin.reflect.jvm.internal.impl.types;

import java.util.HashMap;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class DescriptorSubstitutor {
    /* renamed from: a */
    public static /* synthetic */ void m129493a(int i14) {
        String str = i14 != 4 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i14 != 4 ? 3 : 2];
        switch (i14) {
            case 1:
            case 6:
                objArr[0] = "originalSubstitution";
                break;
            case 2:
            case 7:
                objArr[0] = "newContainingDeclaration";
                break;
            case 3:
            case 8:
                objArr[0] = "result";
                break;
            case 4:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            case 5:
            default:
                objArr[0] = "typeParameters";
                break;
        }
        if (i14 != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
        } else {
            objArr[1] = "substituteTypeParameters";
        }
        if (i14 != 4) {
            objArr[2] = "substituteTypeParameters";
        }
        String str2 = String.format(str, objArr);
        if (i14 == 4) {
            throw new IllegalStateException(str2);
        }
    }

    @NotNull
    /* renamed from: b */
    public static TypeSubstitutor m129494b(@NotNull List<TypeParameterDescriptor> list, @NotNull TypeSubstitution typeSubstitution, @NotNull DeclarationDescriptor declarationDescriptor, @NotNull List<TypeParameterDescriptor> list2) {
        if (list == null) {
            m129493a(0);
        }
        if (typeSubstitution == null) {
            m129493a(1);
        }
        if (declarationDescriptor == null) {
            m129493a(2);
        }
        if (list2 == null) {
            m129493a(3);
        }
        TypeSubstitutor typeSubstitutorM129495c = m129495c(list, typeSubstitution, declarationDescriptor, list2, null);
        if (typeSubstitutorM129495c != null) {
            return typeSubstitutorM129495c;
        }
        throw new AssertionError("Substitution failed");
    }

    /* renamed from: c */
    public static TypeSubstitutor m129495c(@NotNull List<TypeParameterDescriptor> list, @NotNull TypeSubstitution typeSubstitution, @NotNull DeclarationDescriptor declarationDescriptor, @NotNull List<TypeParameterDescriptor> list2, boolean[] zArr) {
        if (list == null) {
            m129493a(5);
        }
        if (typeSubstitution == null) {
            m129493a(6);
        }
        if (declarationDescriptor == null) {
            m129493a(7);
        }
        if (list2 == null) {
            m129493a(8);
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        int i14 = 0;
        for (TypeParameterDescriptor typeParameterDescriptor : list) {
            TypeParameterDescriptorImpl typeParameterDescriptorImplM125291Q0 = TypeParameterDescriptorImpl.m125291Q0(declarationDescriptor, typeParameterDescriptor.getAnnotations(), typeParameterDescriptor.mo124974x(), typeParameterDescriptor.mo124973k(), typeParameterDescriptor.getName(), i14, SourceElement.f161032a, typeParameterDescriptor.mo124972f0());
            map.put(typeParameterDescriptor.mo124665o(), new TypeProjectionImpl(typeParameterDescriptorImplM125291Q0.mo124825t()));
            map2.put(typeParameterDescriptor, typeParameterDescriptorImplM125291Q0);
            list2.add(typeParameterDescriptorImplM125291Q0);
            i14++;
        }
        TypeConstructorSubstitution typeConstructorSubstitutionM129645j = TypeConstructorSubstitution.m129645j(map);
        TypeSubstitutor typeSubstitutorM129682h = TypeSubstitutor.m129682h(typeSubstitution, typeConstructorSubstitutionM129645j);
        TypeSubstitutor typeSubstitutorM129682h2 = TypeSubstitutor.m129682h(typeSubstitution.m129667h(), typeConstructorSubstitutionM129645j);
        for (TypeParameterDescriptor typeParameterDescriptor2 : list) {
            TypeParameterDescriptorImpl typeParameterDescriptorImpl = (TypeParameterDescriptorImpl) map2.get(typeParameterDescriptor2);
            for (KotlinType kotlinType : typeParameterDescriptor2.getUpperBounds()) {
                ClassifierDescriptor classifierDescriptorMo124677c = kotlinType.mo128792M0().mo124677c();
                KotlinType kotlinTypeM129690p = (((classifierDescriptorMo124677c instanceof TypeParameterDescriptor) && TypeUtilsKt.m129943p((TypeParameterDescriptor) classifierDescriptorMo124677c)) ? typeSubstitutorM129682h : typeSubstitutorM129682h2).m129690p(kotlinType, Variance.f163861j);
                if (kotlinTypeM129690p == null) {
                    return null;
                }
                if (kotlinTypeM129690p != kotlinType && zArr != null) {
                    zArr[0] = true;
                }
                typeParameterDescriptorImpl.m125294M0(kotlinTypeM129690p);
            }
            typeParameterDescriptorImpl.m125300V0();
        }
        return typeSubstitutorM129682h;
    }
}
