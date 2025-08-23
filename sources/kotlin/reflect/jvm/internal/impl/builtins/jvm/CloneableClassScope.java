package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.List;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;

/* compiled from: CloneableClassScope.kt */
/* loaded from: classes11.dex */
public final class CloneableClassScope extends GivenFunctionsMemberScope {

    /* renamed from: e */
    @NotNull
    public static final Companion f160890e = new Companion(null);

    /* renamed from: f */
    @NotNull
    public static final Name f160891f;

    /* compiled from: CloneableClassScope.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Name m124701a() {
            return CloneableClassScope.f160891f;
        }

        private Companion() {
        }
    }

    static {
        Name nameM127885m = Name.m127885m("clone");
        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
        f160891f = nameM127885m;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloneableClassScope(@NotNull StorageManager storageManager, @NotNull ClassDescriptor containingClass) {
        super(storageManager, containingClass);
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingClass, "containingClass");
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope
    @NotNull
    /* renamed from: j */
    public List<FunctionDescriptor> mo124197j() {
        SimpleFunctionDescriptorImpl simpleFunctionDescriptorImplM125271l1 = SimpleFunctionDescriptorImpl.m125271l1(m128970m(), Annotations.f161070o0.m125012b(), f160891f, CallableMemberDescriptor.Kind.DECLARATION, SourceElement.f161032a);
        simpleFunctionDescriptorImplM125271l1.mo125117R0(null, m128970m().mo124823W(), C41063f.m123527n(), C41063f.m123527n(), C41063f.m123527n(), DescriptorUtilsKt.m128883m(m128970m()).m124574i(), Modality.f161006g, DescriptorVisibilities.f160983c);
        return C41062e.m123518e(simpleFunctionDescriptorImplM125271l1);
    }
}
