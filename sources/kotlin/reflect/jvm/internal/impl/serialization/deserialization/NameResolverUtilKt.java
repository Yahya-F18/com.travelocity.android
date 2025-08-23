package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

/* compiled from: NameResolverUtil.kt */
/* loaded from: classes11.dex */
public final class NameResolverUtilKt {
    @NotNull
    /* renamed from: a */
    public static final ClassId m129140a(@NotNull NameResolver nameResolver, int i14) {
        Intrinsics.checkNotNullParameter(nameResolver, "<this>");
        return ClassId.f162852d.m127849a(nameResolver.mo127608a(i14), nameResolver.mo127609b(i14));
    }

    @NotNull
    /* renamed from: b */
    public static final Name m129141b(@NotNull NameResolver nameResolver, int i14) {
        Intrinsics.checkNotNullParameter(nameResolver, "<this>");
        Name nameM127884l = Name.m127884l(nameResolver.getString(i14));
        Intrinsics.checkNotNullExpressionValue(nameM127884l, "guessByFirstCharacter(...)");
        return nameM127884l;
    }
}
