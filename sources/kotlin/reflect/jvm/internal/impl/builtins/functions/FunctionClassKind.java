package kotlin.reflect.jvm.internal.impl.builtins.functions;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionTypeKind;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FunctionClassKind.kt */
/* loaded from: classes11.dex */
public final class FunctionClassKind {

    /* renamed from: d */
    @NotNull
    public static final Companion f160867d;

    /* renamed from: e */
    public static final FunctionClassKind f160868e = new FunctionClassKind("Function", 0);

    /* renamed from: f */
    public static final FunctionClassKind f160869f = new FunctionClassKind("SuspendFunction", 1);

    /* renamed from: g */
    public static final FunctionClassKind f160870g = new FunctionClassKind("KFunction", 2);

    /* renamed from: h */
    public static final FunctionClassKind f160871h = new FunctionClassKind("KSuspendFunction", 3);

    /* renamed from: i */
    public static final FunctionClassKind f160872i = new FunctionClassKind("UNKNOWN", 4);

    /* renamed from: j */
    public static final /* synthetic */ FunctionClassKind[] f160873j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f160874k;

    /* compiled from: FunctionClassKind.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final FunctionClassKind m124682a(@NotNull FunctionTypeKind functionTypeKind) {
            Intrinsics.checkNotNullParameter(functionTypeKind, "functionTypeKind");
            return Intrinsics.m123810e(functionTypeKind, FunctionTypeKind.Function.f160880e) ? FunctionClassKind.f160868e : Intrinsics.m123810e(functionTypeKind, FunctionTypeKind.SuspendFunction.f160883e) ? FunctionClassKind.f160869f : Intrinsics.m123810e(functionTypeKind, FunctionTypeKind.KFunction.f160881e) ? FunctionClassKind.f160870g : Intrinsics.m123810e(functionTypeKind, FunctionTypeKind.KSuspendFunction.f160882e) ? FunctionClassKind.f160871h : FunctionClassKind.f160872i;
        }

        private Companion() {
        }
    }

    static {
        FunctionClassKind[] functionClassKindArrM124681a = m124681a();
        f160873j = functionClassKindArrM124681a;
        f160874k = EnumEntriesKt.m123683a(functionClassKindArrM124681a);
        f160867d = new Companion(null);
    }

    public FunctionClassKind(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ FunctionClassKind[] m124681a() {
        return new FunctionClassKind[]{f160868e, f160869f, f160870g, f160871h, f160872i};
    }

    public static FunctionClassKind valueOf(String str) {
        return (FunctionClassKind) Enum.valueOf(FunctionClassKind.class, str);
    }

    public static FunctionClassKind[] values() {
        return (FunctionClassKind[]) f160873j.clone();
    }
}
