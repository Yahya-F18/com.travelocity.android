package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMapping;
import kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMappingUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public final class DescriptorsJvmAbiUtil {
    /* renamed from: a */
    public static /* synthetic */ void m125529a(int i14) {
        Object[] objArr = new Object[3];
        if (i14 == 1 || i14 == 2) {
            objArr[0] = "companionObject";
        } else if (i14 != 3) {
            objArr[0] = "propertyDescriptor";
        } else {
            objArr[0] = "memberDescriptor";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/DescriptorsJvmAbiUtil";
        if (i14 == 1) {
            objArr[2] = "isClassCompanionObjectWithBackingFieldsInOuter";
        } else if (i14 == 2) {
            objArr[2] = "isMappedIntrinsicCompanionObject";
        } else if (i14 != 3) {
            objArr[2] = "isPropertyWithBackingFieldInOuterClass";
        } else {
            objArr[2] = "hasJvmFieldAnnotation";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* renamed from: b */
    public static boolean m125530b(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        FieldDescriptor fieldDescriptorMo124954Q;
        if (callableMemberDescriptor == null) {
            m125529a(3);
        }
        if ((callableMemberDescriptor instanceof PropertyDescriptor) && (fieldDescriptorMo124954Q = ((PropertyDescriptor) callableMemberDescriptor).mo124954Q()) != null && fieldDescriptorMo124954Q.getAnnotations().mo30117V0(JvmAbi.f161566b)) {
            return true;
        }
        return callableMemberDescriptor.getAnnotations().mo30117V0(JvmAbi.f161566b);
    }

    /* renamed from: c */
    public static boolean m125531c(@NotNull DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m125529a(1);
        }
        return DescriptorUtils.m128620x(declarationDescriptor) && DescriptorUtils.m128619w(declarationDescriptor.mo124658b()) && !m125532d((ClassDescriptor) declarationDescriptor);
    }

    /* renamed from: d */
    public static boolean m125532d(@NotNull ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m125529a(2);
        }
        return CompanionObjectMappingUtilsKt.m124483a(CompanionObjectMapping.f160653a, classDescriptor);
    }

    /* renamed from: e */
    public static boolean m125533e(@NotNull PropertyDescriptor propertyDescriptor) {
        if (propertyDescriptor == null) {
            m125529a(0);
        }
        if (propertyDescriptor.mo124818h() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
            return false;
        }
        if (m125531c(propertyDescriptor.mo124658b())) {
            return true;
        }
        return DescriptorUtils.m128620x(propertyDescriptor.mo124658b()) && m125530b(propertyDescriptor);
    }
}
