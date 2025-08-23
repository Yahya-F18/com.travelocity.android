package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import org.jetbrains.annotations.NotNull;

/* compiled from: constantValues.kt */
/* loaded from: classes11.dex */
public final class UByteValue extends UnsignedValueConstant<Byte> {
    public UByteValue(byte b14) {
        super(Byte.valueOf(b14));
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
    @NotNull
    /* renamed from: a */
    public KotlinType mo128809a(@NotNull ModuleDescriptor module) {
        SimpleType simpleTypeMo124825t;
        Intrinsics.checkNotNullParameter(module, "module");
        ClassDescriptor classDescriptorM124876b = FindClassInModuleKt.m124876b(module, StandardNames.FqNames.f160742D0);
        return (classDescriptorM124876b == null || (simpleTypeMo124825t = classDescriptorM124876b.mo124825t()) == null) ? ErrorUtils.m129899d(ErrorTypeKind.f163993U0, "UByte") : simpleTypeMo124825t;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
    @NotNull
    public String toString() {
        return mo128819b().intValue() + ".toUByte()";
    }
}
