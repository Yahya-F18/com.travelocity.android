package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.DefaultBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;

/* compiled from: ErrorTypeConstructor.kt */
/* loaded from: classes11.dex */
public final class ErrorTypeConstructor implements TypeConstructor {

    /* renamed from: a */
    @NotNull
    public final ErrorTypeKind f163949a;

    /* renamed from: b */
    @NotNull
    public final String[] f163950b;

    /* renamed from: c */
    @NotNull
    public final String f163951c;

    public ErrorTypeConstructor(@NotNull ErrorTypeKind kind, @NotNull String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        this.f163949a = kind;
        this.f163950b = formatParams;
        String strM129878b = ErrorEntity.f163914j.m129878b();
        String strM129895b = kind.m129895b();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        String str = String.format(strM129895b, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String str2 = String.format(strM129878b, Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        this.f163951c = str2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    @NotNull
    /* renamed from: a */
    public TypeConstructor mo125051a(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    @NotNull
    /* renamed from: c */
    public ClassifierDescriptor mo124677c() {
        return ErrorUtils.f164040a.m129906h();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* renamed from: d */
    public boolean mo124678d() {
        return false;
    }

    @NotNull
    /* renamed from: e */
    public final ErrorTypeKind m129892e() {
        return this.f163949a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    @NotNull
    /* renamed from: f */
    public Collection<KotlinType> mo125053f() {
        return C41063f.m123527n();
    }

    @NotNull
    /* renamed from: g */
    public final String m129893g(int i14) {
        return this.f163950b[i14];
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    @NotNull
    public List<TypeParameterDescriptor> getParameters() {
        return C41063f.m123527n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    @NotNull
    /* renamed from: q */
    public KotlinBuiltIns mo125054q() {
        return DefaultBuiltIns.f160655h.m124487a();
    }

    @NotNull
    public String toString() {
        return this.f163951c;
    }
}
