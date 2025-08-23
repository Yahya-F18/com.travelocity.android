package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.name.CallableId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

/* compiled from: suspendFunctionTypeUtil.kt */
/* loaded from: classes11.dex */
public final class SuspendFunctionTypeUtilKt {

    /* renamed from: a */
    @JvmField
    @NotNull
    public static final FqName f163576a = new FqName("kotlin.suspend");

    /* renamed from: b */
    @JvmField
    @NotNull
    public static final CallableId f163577b;

    static {
        FqName fqName = StandardNames.f160701A;
        Name nameM127885m = Name.m127885m("suspend");
        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
        f163577b = new CallableId(fqName, nameM127885m);
    }
}
