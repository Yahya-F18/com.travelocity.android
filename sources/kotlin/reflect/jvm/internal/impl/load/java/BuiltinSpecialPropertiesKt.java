package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* compiled from: BuiltinSpecialProperties.kt */
/* loaded from: classes11.dex */
public final class BuiltinSpecialPropertiesKt {
    /* renamed from: c */
    public static final FqName m125521c(FqName fqName, String str) {
        FqName fqNameM127854c = fqName.m127854c(Name.m127885m(str));
        Intrinsics.checkNotNullExpressionValue(fqNameM127854c, "child(...)");
        return fqNameM127854c;
    }

    /* renamed from: d */
    public static final FqName m125522d(FqNameUnsafe fqNameUnsafe, String str) {
        FqName fqNameM127874l = fqNameUnsafe.m127865c(Name.m127885m(str)).m127874l();
        Intrinsics.checkNotNullExpressionValue(fqNameM127874l, "toSafe(...)");
        return fqNameM127874l;
    }
}
