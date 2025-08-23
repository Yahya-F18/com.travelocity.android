package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.UnsignedTypes;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConstUtil.kt */
/* loaded from: classes11.dex */
public final class ConstUtilKt {
    /* renamed from: a */
    public static final boolean m124830a(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        return ((KotlinBuiltIns.m124540s0(kotlinType) || UnsignedTypes.m124633d(kotlinType)) && !TypeUtils.m129710l(kotlinType)) || KotlinBuiltIns.m124543v0(kotlinType);
    }
}
