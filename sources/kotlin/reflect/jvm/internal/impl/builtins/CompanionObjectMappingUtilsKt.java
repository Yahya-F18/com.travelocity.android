package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompanionObjectMappingUtils.kt */
/* loaded from: classes11.dex */
public final class CompanionObjectMappingUtilsKt {
    /* renamed from: a */
    public static final boolean m124483a(@NotNull CompanionObjectMapping companionObjectMapping, @NotNull ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullParameter(companionObjectMapping, "<this>");
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        if (!DescriptorUtils.m128620x(classDescriptor)) {
            return false;
        }
        Set<ClassId> setM124482b = companionObjectMapping.m124482b();
        ClassId classIdM128884n = DescriptorUtilsKt.m128884n(classDescriptor);
        return CollectionsKt.m123339k0(setM124482b, classIdM128884n != null ? classIdM128884n.m127842e() : null);
    }
}
