package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.util.Check;
import org.jetbrains.annotations.NotNull;

/* compiled from: modifierChecks.kt */
/* loaded from: classes11.dex */
public abstract class ValueParameterCountCheck implements Check {

    /* renamed from: a */
    @NotNull
    public final String f164163a;

    /* compiled from: modifierChecks.kt */
    public static final class AtLeast extends ValueParameterCountCheck {

        /* renamed from: b */
        public final int f164164b;

        public AtLeast(int i14) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("must have at least ");
            sb4.append(i14);
            sb4.append(" value parameter");
            sb4.append(i14 > 1 ? "s" : "");
            super(sb4.toString(), null);
            this.f164164b = i14;
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.Check
        /* renamed from: b */
        public boolean mo129980b(@NotNull FunctionDescriptor functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo124814j().size() >= this.f164164b;
        }
    }

    /* compiled from: modifierChecks.kt */
    public static final class Equals extends ValueParameterCountCheck {

        /* renamed from: b */
        public final int f164165b;

        public Equals(int i14) {
            super("must have exactly " + i14 + " value parameters", null);
            this.f164165b = i14;
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.Check
        /* renamed from: b */
        public boolean mo129980b(@NotNull FunctionDescriptor functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo124814j().size() == this.f164165b;
        }
    }

    /* compiled from: modifierChecks.kt */
    public static final class NoValueParameters extends ValueParameterCountCheck {

        /* renamed from: b */
        @NotNull
        public static final NoValueParameters f164166b = new NoValueParameters();

        private NoValueParameters() {
            super("must have no value parameters", null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.Check
        /* renamed from: b */
        public boolean mo129980b(@NotNull FunctionDescriptor functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo124814j().isEmpty();
        }
    }

    /* compiled from: modifierChecks.kt */
    public static final class SingleValueParameter extends ValueParameterCountCheck {

        /* renamed from: b */
        @NotNull
        public static final SingleValueParameter f164167b = new SingleValueParameter();

        private SingleValueParameter() {
            super("must have a single value parameter", null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.Check
        /* renamed from: b */
        public boolean mo129980b(@NotNull FunctionDescriptor functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo124814j().size() == 1;
        }
    }

    public /* synthetic */ ValueParameterCountCheck(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    /* renamed from: a */
    public String mo129979a(@NotNull FunctionDescriptor functionDescriptor) {
        return Check.DefaultImpls.m129981a(this, functionDescriptor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    @NotNull
    public String getDescription() {
        return this.f164163a;
    }

    public ValueParameterCountCheck(String str) {
        this.f164163a = str;
    }
}
