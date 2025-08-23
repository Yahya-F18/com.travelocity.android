package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import org.jetbrains.annotations.NotNull;
import wu3.C80954e;

/* compiled from: ClassicBuiltinSpecialProperties.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class ClassicBuiltinSpecialProperties {

    /* renamed from: a */
    @NotNull
    public static final ClassicBuiltinSpecialProperties f161517a = new ClassicBuiltinSpecialProperties();

    private ClassicBuiltinSpecialProperties() {
    }

    /* renamed from: c */
    public static final boolean m125524c(CallableMemberDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return f161517a.m125526d(it);
    }

    /* renamed from: b */
    public final String m125525b(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        Name name;
        Intrinsics.checkNotNullParameter(callableMemberDescriptor, "<this>");
        KotlinBuiltIns.m124528g0(callableMemberDescriptor);
        CallableMemberDescriptor callableMemberDescriptorM128879i = DescriptorUtilsKt.m128879i(DescriptorUtilsKt.m128893w(callableMemberDescriptor), false, C80954e.f334415d, 1, null);
        if (callableMemberDescriptorM128879i == null || (name = BuiltinSpecialProperties.f161511a.m125515a().get(DescriptorUtilsKt.m128885o(callableMemberDescriptorM128879i))) == null) {
            return null;
        }
        return name.m127888b();
    }

    /* renamed from: d */
    public final boolean m125526d(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.checkNotNullParameter(callableMemberDescriptor, "callableMemberDescriptor");
        if (BuiltinSpecialProperties.f161511a.m125518d().contains(callableMemberDescriptor.getName())) {
            return m125527e(callableMemberDescriptor);
        }
        return false;
    }

    /* renamed from: e */
    public final boolean m125527e(CallableMemberDescriptor callableMemberDescriptor) {
        if (CollectionsKt.m123339k0(BuiltinSpecialProperties.f161511a.m125517c(), DescriptorUtilsKt.m128881k(callableMemberDescriptor)) && callableMemberDescriptor.mo124814j().isEmpty()) {
            return true;
        }
        if (!KotlinBuiltIns.m124528g0(callableMemberDescriptor)) {
            return false;
        }
        Collection<? extends CallableMemberDescriptor> collectionMo124812g = callableMemberDescriptor.mo124812g();
        Intrinsics.checkNotNullExpressionValue(collectionMo124812g, "getOverriddenDescriptors(...)");
        Collection<? extends CallableMemberDescriptor> collection = collectionMo124812g;
        if (collection.isEmpty()) {
            return false;
        }
        for (CallableMemberDescriptor callableMemberDescriptor2 : collection) {
            ClassicBuiltinSpecialProperties classicBuiltinSpecialProperties = f161517a;
            Intrinsics.m123812g(callableMemberDescriptor2);
            if (classicBuiltinSpecialProperties.m125526d(callableMemberDescriptor2)) {
                return true;
            }
        }
        return false;
    }
}
