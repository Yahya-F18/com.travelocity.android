package pv3;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

/* compiled from: utils.kt */
/* renamed from: pv3.e */
/* loaded from: classes11.dex */
public final class C61199e {

    /* renamed from: a */
    @NotNull
    public final KotlinType f243401a;

    /* renamed from: b */
    public final C61199e f243402b;

    public C61199e(@NotNull KotlinType type, C61199e c61199e) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.f243401a = type;
        this.f243402b = c61199e;
    }

    /* renamed from: a */
    public final C61199e m191163a() {
        return this.f243402b;
    }

    @NotNull
    /* renamed from: b */
    public final KotlinType m191164b() {
        return this.f243401a;
    }
}
