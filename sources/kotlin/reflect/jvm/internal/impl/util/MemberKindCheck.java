package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.util.Check;
import org.jetbrains.annotations.NotNull;

/* compiled from: modifierChecks.kt */
/* loaded from: classes11.dex */
public abstract class MemberKindCheck implements Check {

    /* renamed from: a */
    @NotNull
    public final String f164083a;

    /* compiled from: modifierChecks.kt */
    public static final class Member extends MemberKindCheck {

        /* renamed from: b */
        @NotNull
        public static final Member f164084b = new Member();

        private Member() {
            super("must be a member function", null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.Check
        /* renamed from: b */
        public boolean mo129980b(@NotNull FunctionDescriptor functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return functionDescriptor.mo124811e0() != null;
        }
    }

    /* compiled from: modifierChecks.kt */
    public static final class MemberOrExtension extends MemberKindCheck {

        /* renamed from: b */
        @NotNull
        public static final MemberOrExtension f164085b = new MemberOrExtension();

        private MemberOrExtension() {
            super("must be a member or an extension function", null);
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.Check
        /* renamed from: b */
        public boolean mo129980b(@NotNull FunctionDescriptor functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return (functionDescriptor.mo124811e0() == null && functionDescriptor.mo124813h0() == null) ? false : true;
        }
    }

    public /* synthetic */ MemberKindCheck(String str, DefaultConstructorMarker defaultConstructorMarker) {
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
        return this.f164083a;
    }

    public MemberKindCheck(String str) {
        this.f164083a = str;
    }
}
