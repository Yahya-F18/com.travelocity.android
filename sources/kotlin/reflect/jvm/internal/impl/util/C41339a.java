package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.ReflectionTypes;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.util.Check;
import org.jetbrains.annotations.NotNull;

/* compiled from: modifierChecks.kt */
/* renamed from: kotlin.reflect.jvm.internal.impl.util.a */
/* loaded from: classes11.dex */
public final class C41339a implements Check {

    /* renamed from: a */
    @NotNull
    public static final C41339a f164168a = new C41339a();

    /* renamed from: b */
    @NotNull
    public static final String f164169b = "second parameter must be of type KProperty<*> or its supertype";

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    /* renamed from: a */
    public String mo129979a(@NotNull FunctionDescriptor functionDescriptor) {
        return Check.DefaultImpls.m129981a(this, functionDescriptor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    /* renamed from: b */
    public boolean mo129980b(@NotNull FunctionDescriptor functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        ValueParameterDescriptor valueParameterDescriptor = functionDescriptor.mo124814j().get(1);
        ReflectionTypes.Companion companion = ReflectionTypes.f160688k;
        Intrinsics.m123812g(valueParameterDescriptor);
        KotlinType kotlinTypeM124612a = companion.m124612a(DescriptorUtilsKt.m128889s(valueParameterDescriptor));
        if (kotlinTypeM124612a == null) {
            return false;
        }
        KotlinType type = valueParameterDescriptor.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return TypeUtilsKt.m129950w(kotlinTypeM124612a, TypeUtilsKt.m129922A(type));
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    @NotNull
    public String getDescription() {
        return f164169b;
    }
}
