package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeSubstitution.kt */
/* loaded from: classes11.dex */
public abstract class TypeSubstitution {

    /* renamed from: a */
    @NotNull
    public static final Companion f163840a = new Companion(null);

    /* renamed from: b */
    @JvmField
    @NotNull
    public static final TypeSubstitution f163841b = new TypeSubstitution() { // from class: kotlin.reflect.jvm.internal.impl.types.TypeSubstitution$Companion$EMPTY$1
        @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
        /* renamed from: e */
        public /* bridge */ /* synthetic */ TypeProjection mo126054e(KotlinType kotlinType) {
            return (TypeProjection) m129668i(kotlinType);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
        /* renamed from: f */
        public boolean mo126055f() {
            return true;
        }

        /* renamed from: i */
        public Void m129668i(KotlinType key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return null;
        }

        public String toString() {
            return "Empty TypeSubstitution";
        }
    };

    /* compiled from: TypeSubstitution.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* renamed from: a */
    public boolean mo129490a() {
        return false;
    }

    /* renamed from: b */
    public boolean mo128808b() {
        return false;
    }

    @NotNull
    /* renamed from: c */
    public final TypeSubstitutor m129666c() {
        TypeSubstitutor typeSubstitutorM129681g = TypeSubstitutor.m129681g(this);
        Intrinsics.checkNotNullExpressionValue(typeSubstitutorM129681g, "create(...)");
        return typeSubstitutorM129681g;
    }

    @NotNull
    /* renamed from: d */
    public Annotations mo129491d(@NotNull Annotations annotations) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        return annotations;
    }

    /* renamed from: e */
    public abstract TypeProjection mo126054e(@NotNull KotlinType kotlinType);

    /* renamed from: f */
    public boolean mo126055f() {
        return false;
    }

    @NotNull
    /* renamed from: g */
    public KotlinType mo129492g(@NotNull KotlinType topLevelType, @NotNull Variance position) {
        Intrinsics.checkNotNullParameter(topLevelType, "topLevelType");
        Intrinsics.checkNotNullParameter(position, "position");
        return topLevelType;
    }

    @NotNull
    /* renamed from: h */
    public final TypeSubstitution m129667h() {
        return new TypeSubstitution() { // from class: kotlin.reflect.jvm.internal.impl.types.TypeSubstitution$replaceWithNonApproximating$1
            @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
            /* renamed from: a */
            public boolean mo129490a() {
                return false;
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
            /* renamed from: b */
            public boolean mo128808b() {
                return false;
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
            /* renamed from: d */
            public Annotations mo129491d(Annotations annotations) {
                Intrinsics.checkNotNullParameter(annotations, "annotations");
                return this.f163842c.mo129491d(annotations);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
            /* renamed from: e */
            public TypeProjection mo126054e(KotlinType key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return this.f163842c.mo126054e(key);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
            /* renamed from: f */
            public boolean mo126055f() {
                return this.f163842c.mo126055f();
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
            /* renamed from: g */
            public KotlinType mo129492g(KotlinType topLevelType, Variance position) {
                Intrinsics.checkNotNullParameter(topLevelType, "topLevelType");
                Intrinsics.checkNotNullParameter(position, "position");
                return this.f163842c.mo129492g(topLevelType, position);
            }
        };
    }
}
