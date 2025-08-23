package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotations;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaWildcardType;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;

/* compiled from: utils.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class UtilsKt {
    /* renamed from: a */
    public static final AnnotationDescriptor m125670a(@NotNull LazyJavaResolverContext c14, @NotNull JavaWildcardType wildcardType) {
        AnnotationDescriptor next;
        Intrinsics.checkNotNullParameter(c14, "c");
        Intrinsics.checkNotNullParameter(wildcardType, "wildcardType");
        if (wildcardType.mo125460q() == null) {
            throw new IllegalArgumentException("Nullability annotations on unbounded wildcards aren't supported");
        }
        Iterator<AnnotationDescriptor> it = new LazyJavaAnnotations(c14, wildcardType, false, 4, null).iterator();
        loop0: while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            AnnotationDescriptor annotationDescriptor = next;
            for (FqName fqName : JavaNullabilityAnnotationSettingsKt.m125571f()) {
                if (Intrinsics.m123810e(annotationDescriptor.mo30115e(), fqName)) {
                    break loop0;
                }
            }
        }
        return next;
    }

    /* renamed from: b */
    public static final boolean m125671b(@NotNull CallableMemberDescriptor memberDescriptor) {
        Intrinsics.checkNotNullParameter(memberDescriptor, "memberDescriptor");
        return (memberDescriptor instanceof FunctionDescriptor) && Intrinsics.m123810e(memberDescriptor.mo124809P(JavaMethodDescriptor.f161703K), Boolean.TRUE);
    }

    /* renamed from: c */
    public static final boolean m125672c(@NotNull JavaTypeEnhancementState javaTypeEnhancementState) {
        Intrinsics.checkNotNullParameter(javaTypeEnhancementState, "javaTypeEnhancementState");
        return javaTypeEnhancementState.m125581c().invoke(JavaNullabilityAnnotationSettingsKt.m125570e()) == ReportLevel.f161627h;
    }

    @NotNull
    /* renamed from: d */
    public static final DescriptorVisibility m125673d(@NotNull Visibility visibility) {
        Intrinsics.checkNotNullParameter(visibility, "<this>");
        DescriptorVisibility descriptorVisibilityM125557g = JavaDescriptorVisibilities.m125557g(visibility);
        Intrinsics.checkNotNullExpressionValue(descriptorVisibilityM125557g, "toDescriptorVisibility(...)");
        return descriptorVisibilityM125557g;
    }
}
