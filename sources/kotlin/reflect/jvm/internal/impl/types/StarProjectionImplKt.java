package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: StarProjectionImpl.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class StarProjectionImplKt {
    /* renamed from: a */
    public static final KotlinType m129580a(final List<? extends TypeConstructor> list, List<? extends KotlinType> list2, KotlinBuiltIns kotlinBuiltIns) {
        KotlinType kotlinTypeM129690p = TypeSubstitutor.m129681g(new TypeConstructorSubstitution() { // from class: kotlin.reflect.jvm.internal.impl.types.StarProjectionImplKt$buildStarProjectionTypeByTypeParameters$1
            @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution
            /* renamed from: k */
            public TypeProjection mo129582k(TypeConstructor key) {
                Intrinsics.checkNotNullParameter(key, "key");
                if (!list.contains(key)) {
                    return null;
                }
                ClassifierDescriptor classifierDescriptorMo124677c = key.mo124677c();
                Intrinsics.m123813h(classifierDescriptorMo124677c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
                return TypeUtils.m129717s((TypeParameterDescriptor) classifierDescriptorMo124677c);
            }
        }).m129690p((KotlinType) CollectionsKt.m123361v0(list2), Variance.f163861j);
        if (kotlinTypeM129690p != null) {
            return kotlinTypeM129690p;
        }
        SimpleType simpleTypeM124590y = kotlinBuiltIns.m124590y();
        Intrinsics.checkNotNullExpressionValue(simpleTypeM124590y, "getDefaultBound(...)");
        return simpleTypeM124590y;
    }

    @NotNull
    /* renamed from: b */
    public static final KotlinType m129581b(@NotNull TypeParameterDescriptor typeParameterDescriptor) {
        Intrinsics.checkNotNullParameter(typeParameterDescriptor, "<this>");
        DeclarationDescriptor declarationDescriptorMo124658b = typeParameterDescriptor.mo124658b();
        Intrinsics.checkNotNullExpressionValue(declarationDescriptorMo124658b, "getContainingDeclaration(...)");
        if (declarationDescriptorMo124658b instanceof ClassifierDescriptorWithTypeParameters) {
            List<TypeParameterDescriptor> parameters = ((ClassifierDescriptorWithTypeParameters) declarationDescriptorMo124658b).mo124665o().getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
            List<TypeParameterDescriptor> list = parameters;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                TypeConstructor typeConstructorMo124665o = ((TypeParameterDescriptor) it.next()).mo124665o();
                Intrinsics.checkNotNullExpressionValue(typeConstructorMo124665o, "getTypeConstructor(...)");
                arrayList.add(typeConstructorMo124665o);
            }
            List<KotlinType> upperBounds = typeParameterDescriptor.getUpperBounds();
            Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
            return m129580a(arrayList, upperBounds, DescriptorUtilsKt.m128883m(typeParameterDescriptor));
        }
        if (!(declarationDescriptorMo124658b instanceof FunctionDescriptor)) {
            throw new IllegalArgumentException("Unsupported descriptor type to build star projection type based on type parameters of it");
        }
        List<TypeParameterDescriptor> typeParameters = ((FunctionDescriptor) declarationDescriptorMo124658b).getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
        List<TypeParameterDescriptor> list2 = typeParameters;
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it4 = list2.iterator();
        while (it4.hasNext()) {
            TypeConstructor typeConstructorMo124665o2 = ((TypeParameterDescriptor) it4.next()).mo124665o();
            Intrinsics.checkNotNullExpressionValue(typeConstructorMo124665o2, "getTypeConstructor(...)");
            arrayList2.add(typeConstructorMo124665o2);
        }
        List<KotlinType> upperBounds2 = typeParameterDescriptor.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds2, "getUpperBounds(...)");
        return m129580a(arrayList2, upperBounds2, DescriptorUtilsKt.m128883m(typeParameterDescriptor));
    }
}
