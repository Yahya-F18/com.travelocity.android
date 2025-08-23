package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaStaticClassScope;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

/* compiled from: util.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class UtilKt {
    @NotNull
    /* renamed from: a */
    public static final List<ValueParameterDescriptor> m125737a(@NotNull Collection<? extends KotlinType> newValueParameterTypes, @NotNull Collection<? extends ValueParameterDescriptor> oldValueParameters, @NotNull CallableDescriptor callableDescriptor) {
        Intrinsics.checkNotNullParameter(newValueParameterTypes, "newValueParameterTypes");
        Intrinsics.checkNotNullParameter(oldValueParameters, "oldValueParameters");
        CallableDescriptor newOwner = callableDescriptor;
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        newValueParameterTypes.size();
        oldValueParameters.size();
        List<Pair> listB1 = CollectionsKt.m123299B1(newValueParameterTypes, oldValueParameters);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listB1, 10));
        for (Pair pair : listB1) {
            KotlinType kotlinType = (KotlinType) pair.m122967a();
            ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) pair.m122968b();
            int index = valueParameterDescriptor.getIndex();
            Annotations annotations = valueParameterDescriptor.getAnnotations();
            Name name = valueParameterDescriptor.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            boolean zMo124988S = valueParameterDescriptor.mo124988S();
            boolean zMo124990z0 = valueParameterDescriptor.mo124990z0();
            boolean zMo124989x0 = valueParameterDescriptor.mo124989x0();
            KotlinType kotlinTypeM124576k = valueParameterDescriptor.mo124986C0() != null ? DescriptorUtilsKt.m128889s(newOwner).mo124917q().m124576k(kotlinType) : null;
            SourceElement sourceElementMo124660i = valueParameterDescriptor.mo124660i();
            Intrinsics.checkNotNullExpressionValue(sourceElementMo124660i, "getSource(...)");
            arrayList.add(new ValueParameterDescriptorImpl(newOwner, null, index, annotations, name, kotlinType, zMo124988S, zMo124990z0, zMo124989x0, kotlinTypeM124576k, sourceElementMo124660i));
            newOwner = callableDescriptor;
        }
        return arrayList;
    }

    /* renamed from: b */
    public static final LazyJavaStaticClassScope m125738b(@NotNull ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "<this>");
        ClassDescriptor classDescriptorM128894x = DescriptorUtilsKt.m128894x(classDescriptor);
        if (classDescriptorM128894x == null) {
            return null;
        }
        MemberScope memberScopeMo124671u0 = classDescriptorM128894x.mo124671u0();
        LazyJavaStaticClassScope lazyJavaStaticClassScope = memberScopeMo124671u0 instanceof LazyJavaStaticClassScope ? (LazyJavaStaticClassScope) memberScopeMo124671u0 : null;
        return lazyJavaStaticClassScope == null ? m125738b(classDescriptorM128894x) : lazyJavaStaticClassScope;
    }
}
