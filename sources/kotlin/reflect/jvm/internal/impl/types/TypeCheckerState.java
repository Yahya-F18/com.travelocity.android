package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.Set;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;
import org.jetbrains.annotations.NotNull;

/* compiled from: AbstractTypeChecker.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public class TypeCheckerState {

    /* renamed from: a */
    public final boolean f163806a;

    /* renamed from: b */
    public final boolean f163807b;

    /* renamed from: c */
    public final boolean f163808c;

    /* renamed from: d */
    @NotNull
    public final TypeSystemContext f163809d;

    /* renamed from: e */
    @NotNull
    public final AbstractTypePreparator f163810e;

    /* renamed from: f */
    @NotNull
    public final AbstractTypeRefiner f163811f;

    /* renamed from: g */
    public int f163812g;

    /* renamed from: h */
    public boolean f163813h;

    /* renamed from: i */
    public ArrayDeque<SimpleTypeMarker> f163814i;

    /* renamed from: j */
    public Set<SimpleTypeMarker> f163815j;

    /* compiled from: AbstractTypeChecker.kt */
    public interface ForkPointContext {

        /* compiled from: AbstractTypeChecker.kt */
        public static final class Default implements ForkPointContext {

            /* renamed from: a */
            public boolean f163816a;

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.ForkPointContext
            /* renamed from: a */
            public void mo129639a(@NotNull Function0<Boolean> block) {
                Intrinsics.checkNotNullParameter(block, "block");
                if (this.f163816a) {
                    return;
                }
                this.f163816a = block.invoke().booleanValue();
            }

            /* renamed from: b */
            public final boolean m129640b() {
                return this.f163816a;
            }
        }

        /* renamed from: a */
        void mo129639a(@NotNull Function0<Boolean> function0);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: AbstractTypeChecker.kt */
    public static final class LowerCapturedTypePolicy {

        /* renamed from: d */
        public static final LowerCapturedTypePolicy f163817d = new LowerCapturedTypePolicy("CHECK_ONLY_LOWER", 0);

        /* renamed from: e */
        public static final LowerCapturedTypePolicy f163818e = new LowerCapturedTypePolicy("CHECK_SUBTYPE_AND_LOWER", 1);

        /* renamed from: f */
        public static final LowerCapturedTypePolicy f163819f = new LowerCapturedTypePolicy("SKIP_LOWER", 2);

        /* renamed from: g */
        public static final /* synthetic */ LowerCapturedTypePolicy[] f163820g;

        /* renamed from: h */
        public static final /* synthetic */ EnumEntries f163821h;

        static {
            LowerCapturedTypePolicy[] lowerCapturedTypePolicyArrM129641a = m129641a();
            f163820g = lowerCapturedTypePolicyArrM129641a;
            f163821h = EnumEntriesKt.m123683a(lowerCapturedTypePolicyArrM129641a);
        }

        public LowerCapturedTypePolicy(String str, int i14) {
        }

        /* renamed from: a */
        public static final /* synthetic */ LowerCapturedTypePolicy[] m129641a() {
            return new LowerCapturedTypePolicy[]{f163817d, f163818e, f163819f};
        }

        public static LowerCapturedTypePolicy valueOf(String str) {
            return (LowerCapturedTypePolicy) Enum.valueOf(LowerCapturedTypePolicy.class, str);
        }

        public static LowerCapturedTypePolicy[] values() {
            return (LowerCapturedTypePolicy[]) f163820g.clone();
        }
    }

    /* compiled from: AbstractTypeChecker.kt */
    public static abstract class SupertypesPolicy {

        /* compiled from: AbstractTypeChecker.kt */
        public static abstract class DoCustomTransform extends SupertypesPolicy {
            public DoCustomTransform() {
                super(null);
            }
        }

        /* compiled from: AbstractTypeChecker.kt */
        @SourceDebugExtension
        public static final class LowerIfFlexible extends SupertypesPolicy {

            /* renamed from: a */
            @NotNull
            public static final LowerIfFlexible f163822a = new LowerIfFlexible();

            private LowerIfFlexible() {
                super(null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.SupertypesPolicy
            @NotNull
            /* renamed from: a */
            public SimpleTypeMarker mo129642a(@NotNull TypeCheckerState state, @NotNull KotlinTypeMarker type) {
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(type, "type");
                return state.m129631j().mo128720Q(type);
            }
        }

        /* compiled from: AbstractTypeChecker.kt */
        public static final class None extends SupertypesPolicy {

            /* renamed from: a */
            @NotNull
            public static final None f163823a = new None();

            private None() {
                super(null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.SupertypesPolicy
            /* renamed from: a */
            public /* bridge */ /* synthetic */ SimpleTypeMarker mo129642a(TypeCheckerState typeCheckerState, KotlinTypeMarker kotlinTypeMarker) {
                return (SimpleTypeMarker) m129643b(typeCheckerState, kotlinTypeMarker);
            }

            @NotNull
            /* renamed from: b */
            public Void m129643b(@NotNull TypeCheckerState state, @NotNull KotlinTypeMarker type) {
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(type, "type");
                throw new UnsupportedOperationException("Should not be called");
            }
        }

        /* compiled from: AbstractTypeChecker.kt */
        @SourceDebugExtension
        public static final class UpperIfFlexible extends SupertypesPolicy {

            /* renamed from: a */
            @NotNull
            public static final UpperIfFlexible f163824a = new UpperIfFlexible();

            private UpperIfFlexible() {
                super(null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.SupertypesPolicy
            @NotNull
            /* renamed from: a */
            public SimpleTypeMarker mo129642a(@NotNull TypeCheckerState state, @NotNull KotlinTypeMarker type) {
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(type, "type");
                return state.m129631j().mo128764r(type);
            }
        }

        public /* synthetic */ SupertypesPolicy(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public abstract SimpleTypeMarker mo129642a(@NotNull TypeCheckerState typeCheckerState, @NotNull KotlinTypeMarker kotlinTypeMarker);

        private SupertypesPolicy() {
        }
    }

    public TypeCheckerState(boolean z14, boolean z15, boolean z16, @NotNull TypeSystemContext typeSystemContext, @NotNull AbstractTypePreparator kotlinTypePreparator, @NotNull AbstractTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "typeSystemContext");
        Intrinsics.checkNotNullParameter(kotlinTypePreparator, "kotlinTypePreparator");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        this.f163806a = z14;
        this.f163807b = z15;
        this.f163808c = z16;
        this.f163809d = typeSystemContext;
        this.f163810e = kotlinTypePreparator;
        this.f163811f = kotlinTypeRefiner;
    }

    /* renamed from: d */
    public static /* synthetic */ Boolean m129625d(TypeCheckerState typeCheckerState, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addSubtypeConstraint");
        }
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        return typeCheckerState.m129626c(kotlinTypeMarker, kotlinTypeMarker2, z14);
    }

    /* renamed from: c */
    public Boolean m129626c(@NotNull KotlinTypeMarker subType, @NotNull KotlinTypeMarker superType, boolean z14) {
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return null;
    }

    /* renamed from: e */
    public final void m129627e() {
        ArrayDeque<SimpleTypeMarker> arrayDeque = this.f163814i;
        Intrinsics.m123812g(arrayDeque);
        arrayDeque.clear();
        Set<SimpleTypeMarker> set = this.f163815j;
        Intrinsics.m123812g(set);
        set.clear();
        this.f163813h = false;
    }

    /* renamed from: f */
    public boolean mo128782f(@NotNull KotlinTypeMarker subType, @NotNull KotlinTypeMarker superType) {
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return true;
    }

    @NotNull
    /* renamed from: g */
    public LowerCapturedTypePolicy m129628g(@NotNull SimpleTypeMarker subType, @NotNull CapturedTypeMarker superType) {
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return LowerCapturedTypePolicy.f163818e;
    }

    /* renamed from: h */
    public final ArrayDeque<SimpleTypeMarker> m129629h() {
        return this.f163814i;
    }

    /* renamed from: i */
    public final Set<SimpleTypeMarker> m129630i() {
        return this.f163815j;
    }

    @NotNull
    /* renamed from: j */
    public final TypeSystemContext m129631j() {
        return this.f163809d;
    }

    /* renamed from: k */
    public final void m129632k() {
        this.f163813h = true;
        if (this.f163814i == null) {
            this.f163814i = new ArrayDeque<>(4);
        }
        if (this.f163815j == null) {
            this.f163815j = SmartSet.f164189f.m130066a();
        }
    }

    /* renamed from: l */
    public final boolean m129633l(@NotNull KotlinTypeMarker type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return this.f163808c && this.f163809d.mo128753l0(type);
    }

    /* renamed from: m */
    public final boolean m129634m() {
        return this.f163806a;
    }

    /* renamed from: n */
    public final boolean m129635n() {
        return this.f163807b;
    }

    @NotNull
    /* renamed from: o */
    public final KotlinTypeMarker m129636o(@NotNull KotlinTypeMarker type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return this.f163810e.mo129470a(type);
    }

    @NotNull
    /* renamed from: p */
    public final KotlinTypeMarker m129637p(@NotNull KotlinTypeMarker type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return this.f163811f.mo129471a(type);
    }

    /* renamed from: q */
    public boolean m129638q(@NotNull Function1<? super ForkPointContext, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ForkPointContext.Default r04 = new ForkPointContext.Default();
        block.invoke(r04);
        return r04.m129640b();
    }
}
