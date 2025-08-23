package kotlin.reflect.jvm.internal.impl.types.checker;

import org.jetbrains.annotations.NotNull;

/* compiled from: KotlinTypeRefiner.kt */
/* loaded from: classes11.dex */
public abstract class TypeRefinementSupport {

    /* renamed from: a */
    public final boolean f163907a;

    /* compiled from: KotlinTypeRefiner.kt */
    public static final class Enabled extends TypeRefinementSupport {

        /* renamed from: b */
        @NotNull
        public final KotlinTypeRefiner f163908b;

        @NotNull
        /* renamed from: b */
        public final KotlinTypeRefiner m129872b() {
            return this.f163908b;
        }
    }

    /* renamed from: a */
    public final boolean m129871a() {
        return this.f163907a;
    }
}
