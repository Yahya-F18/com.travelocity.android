package sv3;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import org.jetbrains.annotations.NotNull;

/* compiled from: CapturedTypeApproximation.kt */
/* renamed from: sv3.b */
/* loaded from: classes11.dex */
public final class C70032b {

    /* renamed from: a */
    @NotNull
    public final TypeParameterDescriptor f280355a;

    /* renamed from: b */
    @NotNull
    public final KotlinType f280356b;

    /* renamed from: c */
    @NotNull
    public final KotlinType f280357c;

    public C70032b(@NotNull TypeParameterDescriptor typeParameter, @NotNull KotlinType inProjection, @NotNull KotlinType outProjection) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        Intrinsics.checkNotNullParameter(inProjection, "inProjection");
        Intrinsics.checkNotNullParameter(outProjection, "outProjection");
        this.f280355a = typeParameter;
        this.f280356b = inProjection;
        this.f280357c = outProjection;
    }

    @NotNull
    /* renamed from: a */
    public final KotlinType m218527a() {
        return this.f280356b;
    }

    @NotNull
    /* renamed from: b */
    public final KotlinType m218528b() {
        return this.f280357c;
    }

    @NotNull
    /* renamed from: c */
    public final TypeParameterDescriptor m218529c() {
        return this.f280355a;
    }

    /* renamed from: d */
    public final boolean m218530d() {
        return KotlinTypeChecker.f163875a.mo129808d(this.f280356b, this.f280357c);
    }
}
