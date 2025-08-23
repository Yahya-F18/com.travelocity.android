package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: modifierChecks.kt */
/* loaded from: classes11.dex */
public abstract class CheckResult {

    /* renamed from: a */
    public final boolean f164070a;

    /* compiled from: modifierChecks.kt */
    public static final class IllegalFunctionName extends CheckResult {

        /* renamed from: b */
        @NotNull
        public static final IllegalFunctionName f164071b = new IllegalFunctionName();

        private IllegalFunctionName() {
            super(false, null);
        }
    }

    /* compiled from: modifierChecks.kt */
    public static final class IllegalSignature extends CheckResult {

        /* renamed from: b */
        @NotNull
        public final String f164072b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IllegalSignature(@NotNull String error) {
            super(false, null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.f164072b = error;
        }
    }

    /* compiled from: modifierChecks.kt */
    public static final class SuccessCheck extends CheckResult {

        /* renamed from: b */
        @NotNull
        public static final SuccessCheck f164073b = new SuccessCheck();

        private SuccessCheck() {
            super(true, null);
        }
    }

    public /* synthetic */ CheckResult(boolean z14, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14);
    }

    /* renamed from: a */
    public final boolean m129982a() {
        return this.f164070a;
    }

    public CheckResult(boolean z14) {
        this.f164070a = z14;
    }
}
