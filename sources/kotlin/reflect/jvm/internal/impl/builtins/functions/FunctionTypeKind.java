package kotlin.reflect.jvm.internal.impl.builtins.functions;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

/* compiled from: FunctionTypeKind.kt */
/* loaded from: classes11.dex */
public abstract class FunctionTypeKind {

    /* renamed from: a */
    @NotNull
    public final FqName f160876a;

    /* renamed from: b */
    @NotNull
    public final String f160877b;

    /* renamed from: c */
    public final boolean f160878c;

    /* renamed from: d */
    public final ClassId f160879d;

    /* compiled from: FunctionTypeKind.kt */
    public static final class Function extends FunctionTypeKind {

        /* renamed from: e */
        @NotNull
        public static final Function f160880e = new Function();

        private Function() {
            super(StandardNames.f160701A, "Function", false, null);
        }
    }

    /* compiled from: FunctionTypeKind.kt */
    public static final class KFunction extends FunctionTypeKind {

        /* renamed from: e */
        @NotNull
        public static final KFunction f160881e = new KFunction();

        private KFunction() {
            super(StandardNames.f160732x, "KFunction", true, null);
        }
    }

    /* compiled from: FunctionTypeKind.kt */
    public static final class KSuspendFunction extends FunctionTypeKind {

        /* renamed from: e */
        @NotNull
        public static final KSuspendFunction f160882e = new KSuspendFunction();

        private KSuspendFunction() {
            super(StandardNames.f160732x, "KSuspendFunction", true, null);
        }
    }

    /* compiled from: FunctionTypeKind.kt */
    public static final class SuspendFunction extends FunctionTypeKind {

        /* renamed from: e */
        @NotNull
        public static final SuspendFunction f160883e = new SuspendFunction();

        private SuspendFunction() {
            super(StandardNames.f160727s, "SuspendFunction", false, null);
        }
    }

    public FunctionTypeKind(@NotNull FqName packageFqName, @NotNull String classNamePrefix, boolean z14, ClassId classId) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(classNamePrefix, "classNamePrefix");
        this.f160876a = packageFqName;
        this.f160877b = classNamePrefix;
        this.f160878c = z14;
        this.f160879d = classId;
    }

    @NotNull
    /* renamed from: a */
    public final String m124689a() {
        return this.f160877b;
    }

    @NotNull
    /* renamed from: b */
    public final FqName m124690b() {
        return this.f160876a;
    }

    @NotNull
    /* renamed from: c */
    public final Name m124691c(int i14) {
        Name nameM127885m = Name.m127885m(this.f160877b + i14);
        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
        return nameM127885m;
    }

    @NotNull
    public String toString() {
        return this.f160876a + '.' + this.f160877b + 'N';
    }
}
