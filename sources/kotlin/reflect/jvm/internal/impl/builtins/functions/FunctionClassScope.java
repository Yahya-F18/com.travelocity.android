package kotlin.reflect.jvm.internal.impl.builtins.functions;

import java.util.List;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionTypeKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;

/* compiled from: FunctionClassScope.kt */
/* loaded from: classes11.dex */
public final class FunctionClassScope extends GivenFunctionsMemberScope {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FunctionClassScope(@NotNull StorageManager storageManager, @NotNull FunctionClassDescriptor containingClass) {
        super(storageManager, containingClass);
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingClass, "containingClass");
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope
    @NotNull
    /* renamed from: j */
    public List<FunctionDescriptor> mo124197j() {
        ClassDescriptor classDescriptorM128970m = m128970m();
        Intrinsics.m123813h(classDescriptorM128970m, "null cannot be cast to non-null type org.jetbrains.kotlin.builtins.functions.FunctionClassDescriptor");
        FunctionTypeKind functionTypeKindM124652U0 = ((FunctionClassDescriptor) classDescriptorM128970m).m124652U0();
        return Intrinsics.m123810e(functionTypeKindM124652U0, FunctionTypeKind.Function.f160880e) ? C41062e.m123518e(FunctionInvokeDescriptor.f160875H.m124687a((FunctionClassDescriptor) m128970m(), false)) : Intrinsics.m123810e(functionTypeKindM124652U0, FunctionTypeKind.SuspendFunction.f160883e) ? C41062e.m123518e(FunctionInvokeDescriptor.f160875H.m124687a((FunctionClassDescriptor) m128970m(), true)) : C41063f.m123527n();
    }
}
