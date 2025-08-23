package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnnotationDescriptor.kt */
/* loaded from: classes11.dex */
public interface AnnotationDescriptor {

    /* compiled from: AnnotationDescriptor.kt */
    @SourceDebugExtension
    public static final class DefaultImpls {
        /* renamed from: a */
        public static FqName m125003a(@NotNull AnnotationDescriptor annotationDescriptor) {
            ClassDescriptor classDescriptorM128882l = DescriptorUtilsKt.m128882l(annotationDescriptor);
            if (classDescriptorM128882l != null) {
                if (ErrorUtils.m129900m(classDescriptorM128882l)) {
                    classDescriptorM128882l = null;
                }
                if (classDescriptorM128882l != null) {
                    return DescriptorUtilsKt.m128881k(classDescriptorM128882l);
                }
            }
            return null;
        }
    }

    @NotNull
    /* renamed from: a */
    Map<Name, ConstantValue<?>> mo30113a();

    /* renamed from: e */
    FqName mo30115e();

    @NotNull
    KotlinType getType();

    @NotNull
    /* renamed from: i */
    SourceElement mo30116i();
}
