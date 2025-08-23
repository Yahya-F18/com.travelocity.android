package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeCapabilities.kt */
/* loaded from: classes11.dex */
public final class TypeCapabilitiesKt {
    /* renamed from: a */
    public static final CustomTypeParameter m129621a(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        Object objMo129532P0 = kotlinType.mo129532P0();
        CustomTypeParameter customTypeParameter = objMo129532P0 instanceof CustomTypeParameter ? (CustomTypeParameter) objMo129532P0 : null;
        if (customTypeParameter == null || !customTypeParameter.mo126118H0()) {
            return null;
        }
        return customTypeParameter;
    }

    /* renamed from: b */
    public static final boolean m129622b(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        Object objMo129532P0 = kotlinType.mo129532P0();
        CustomTypeParameter customTypeParameter = objMo129532P0 instanceof CustomTypeParameter ? (CustomTypeParameter) objMo129532P0 : null;
        if (customTypeParameter != null) {
            return customTypeParameter.mo126118H0();
        }
        return false;
    }
}
