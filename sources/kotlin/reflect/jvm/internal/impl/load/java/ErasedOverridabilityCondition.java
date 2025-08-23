package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawSubstitution;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import wu3.C80955f;

/* compiled from: ErasedOverridabilityCondition.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class ErasedOverridabilityCondition implements ExternalOverridabilityCondition {

    /* compiled from: ErasedOverridabilityCondition.kt */
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f161519a;

        static {
            int[] iArr = new int[OverridingUtil.OverrideCompatibilityInfo.Result.values().length];
            try {
                iArr[OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f161519a = iArr;
        }
    }

    /* renamed from: d */
    public static final KotlinType m125535d(ValueParameterDescriptor valueParameterDescriptor) {
        return valueParameterDescriptor.getType();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition
    @NotNull
    /* renamed from: a */
    public ExternalOverridabilityCondition.Contract mo125536a() {
        return ExternalOverridabilityCondition.Contract.SUCCESS_ONLY;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition
    @NotNull
    /* renamed from: b */
    public ExternalOverridabilityCondition.Result mo125537b(@NotNull CallableDescriptor superDescriptor, @NotNull CallableDescriptor subDescriptor, ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullParameter(superDescriptor, "superDescriptor");
        Intrinsics.checkNotNullParameter(subDescriptor, "subDescriptor");
        if (subDescriptor instanceof JavaMethodDescriptor) {
            JavaMethodDescriptor javaMethodDescriptor = (JavaMethodDescriptor) subDescriptor;
            List<TypeParameterDescriptor> typeParameters = javaMethodDescriptor.getTypeParameters();
            Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
            if (typeParameters.isEmpty()) {
                OverridingUtil.OverrideCompatibilityInfo overrideCompatibilityInfoM128670w = OverridingUtil.m128670w(superDescriptor, subDescriptor);
                TypeParameterUpperBoundEraser typeParameterUpperBoundEraser = null;
                Object[] objArr = 0;
                if ((overrideCompatibilityInfoM128670w != null ? overrideCompatibilityInfoM128670w.m128684c() : null) != null) {
                    return ExternalOverridabilityCondition.Result.UNKNOWN;
                }
                List<ValueParameterDescriptor> listMo124814j = javaMethodDescriptor.mo124814j();
                Intrinsics.checkNotNullExpressionValue(listMo124814j, "getValueParameters(...)");
                Sequence sequenceM130121A = SequencesKt___SequencesKt.m130121A(CollectionsKt.m123333h0(listMo124814j), C80955f.f334416d);
                KotlinType returnType = javaMethodDescriptor.getReturnType();
                Intrinsics.m123812g(returnType);
                Sequence sequenceM130125E = SequencesKt___SequencesKt.m130125E(sequenceM130121A, returnType);
                ReceiverParameterDescriptor receiverParameterDescriptorMo124813h0 = javaMethodDescriptor.mo124813h0();
                for (KotlinType kotlinType : SequencesKt___SequencesKt.m130124D(sequenceM130125E, C41063f.m123531r(receiverParameterDescriptorMo124813h0 != null ? receiverParameterDescriptorMo124813h0.getType() : null))) {
                    if (!kotlinType.mo128790K0().isEmpty() && !(kotlinType.mo129532P0() instanceof RawTypeImpl)) {
                        return ExternalOverridabilityCondition.Result.UNKNOWN;
                    }
                }
                CallableDescriptor callableDescriptorMo124820c = superDescriptor.mo124820c(new RawSubstitution(typeParameterUpperBoundEraser, 1, objArr == true ? 1 : 0).m129666c());
                if (callableDescriptorMo124820c == null) {
                    return ExternalOverridabilityCondition.Result.UNKNOWN;
                }
                if (callableDescriptorMo124820c instanceof SimpleFunctionDescriptor) {
                    SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) callableDescriptorMo124820c;
                    List<TypeParameterDescriptor> typeParameters2 = simpleFunctionDescriptor.getTypeParameters();
                    Intrinsics.checkNotNullExpressionValue(typeParameters2, "getTypeParameters(...)");
                    if (!typeParameters2.isEmpty()) {
                        callableDescriptorMo124820c = simpleFunctionDescriptor.mo124884n().mo124895k(C41063f.m123527n()).build();
                        Intrinsics.m123812g(callableDescriptorMo124820c);
                    }
                }
                OverridingUtil.OverrideCompatibilityInfo.Result resultM128684c = OverridingUtil.f163284f.m128676F(callableDescriptorMo124820c, subDescriptor, false).m128684c();
                Intrinsics.checkNotNullExpressionValue(resultM128684c, "getResult(...)");
                return WhenMappings.f161519a[resultM128684c.ordinal()] == 1 ? ExternalOverridabilityCondition.Result.OVERRIDABLE : ExternalOverridabilityCondition.Result.UNKNOWN;
            }
        }
        return ExternalOverridabilityCondition.Result.UNKNOWN;
    }
}
