package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnnotationTypeQualifierResolver.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class AnnotationTypeQualifierResolver extends AbstractAnnotationTypeQualifierResolver<AnnotationDescriptor> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnotationTypeQualifierResolver(@NotNull JavaTypeEnhancementState javaTypeEnhancementState) {
        super(javaTypeEnhancementState);
        Intrinsics.checkNotNullParameter(javaTypeEnhancementState, "javaTypeEnhancementState");
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.AbstractAnnotationTypeQualifierResolver
    @NotNull
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public Iterable<AnnotationDescriptor> mo125484m(@NotNull AnnotationDescriptor annotationDescriptor) {
        Annotations annotations;
        Intrinsics.checkNotNullParameter(annotationDescriptor, "<this>");
        ClassDescriptor classDescriptorM128882l = DescriptorUtilsKt.m128882l(annotationDescriptor);
        return (classDescriptorM128882l == null || (annotations = classDescriptorM128882l.getAnnotations()) == null) ? C41063f.m123527n() : annotations;
    }

    /* renamed from: B */
    public final List<String> m125498B(ConstantValue<?> constantValue) {
        if (!(constantValue instanceof ArrayValue)) {
            return constantValue instanceof EnumValue ? C41062e.m123518e(((EnumValue) constantValue).m128827c().m127890k()) : C41063f.m123527n();
        }
        List<? extends ConstantValue<?>> listMo128819b = ((ArrayValue) constantValue).mo128819b();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listMo128819b.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, m125498B((ConstantValue) it.next()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.AbstractAnnotationTypeQualifierResolver
    /* renamed from: o */
    public boolean mo125486o() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.AbstractAnnotationTypeQualifierResolver
    @NotNull
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public Iterable<String> mo125475c(@NotNull AnnotationDescriptor annotationDescriptor, boolean z14) {
        Intrinsics.checkNotNullParameter(annotationDescriptor, "<this>");
        Map<Name, ConstantValue<?>> mapMo30113a = annotationDescriptor.mo30113a();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Name, ConstantValue<?>> entry : mapMo30113a.entrySet()) {
            C41068k.m123544E(arrayList, (!z14 || Intrinsics.m123810e(entry.getKey(), JvmAnnotationNames.f161572c)) ? m125498B(entry.getValue()) : C41063f.m123527n());
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.AbstractAnnotationTypeQualifierResolver
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public FqName mo125482k(@NotNull AnnotationDescriptor annotationDescriptor) {
        Intrinsics.checkNotNullParameter(annotationDescriptor, "<this>");
        return annotationDescriptor.mo30115e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.AbstractAnnotationTypeQualifierResolver
    @NotNull
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public Object mo125483l(@NotNull AnnotationDescriptor annotationDescriptor) {
        Intrinsics.checkNotNullParameter(annotationDescriptor, "<this>");
        ClassDescriptor classDescriptorM128882l = DescriptorUtilsKt.m128882l(annotationDescriptor);
        Intrinsics.m123812g(classDescriptorM128882l);
        return classDescriptorM128882l;
    }
}
