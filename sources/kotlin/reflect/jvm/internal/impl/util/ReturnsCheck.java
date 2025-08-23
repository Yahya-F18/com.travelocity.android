package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.util.Check;
import org.jetbrains.annotations.NotNull;
import tv3.C74278d;
import tv3.C74279e;
import tv3.C74280f;

/* compiled from: modifierChecks.kt */
/* loaded from: classes11.dex */
public abstract class ReturnsCheck implements Check {

    /* renamed from: a */
    @NotNull
    public final String f164155a;

    /* renamed from: b */
    @NotNull
    public final Function1<KotlinBuiltIns, KotlinType> f164156b;

    /* renamed from: c */
    @NotNull
    public final String f164157c;

    /* compiled from: modifierChecks.kt */
    public static final class ReturnsBoolean extends ReturnsCheck {

        /* renamed from: d */
        @NotNull
        public static final ReturnsBoolean f164158d = new ReturnsBoolean();

        private ReturnsBoolean() {
            super("Boolean", C74278d.f300137d, null);
        }

        /* renamed from: c */
        public static final KotlinType m130003c(KotlinBuiltIns kotlinBuiltIns) {
            Intrinsics.checkNotNullParameter(kotlinBuiltIns, "<this>");
            SimpleType simpleTypeM124579n = kotlinBuiltIns.m124579n();
            Intrinsics.checkNotNullExpressionValue(simpleTypeM124579n, "getBooleanType(...)");
            return simpleTypeM124579n;
        }
    }

    /* compiled from: modifierChecks.kt */
    public static final class ReturnsInt extends ReturnsCheck {

        /* renamed from: d */
        @NotNull
        public static final ReturnsInt f164159d = new ReturnsInt();

        private ReturnsInt() {
            super("Int", C74279e.f300138d, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public static final KotlinType m130005c(KotlinBuiltIns kotlinBuiltIns) {
            Intrinsics.checkNotNullParameter(kotlinBuiltIns, "<this>");
            SimpleType simpleTypeM124550D = kotlinBuiltIns.m124550D();
            Intrinsics.checkNotNullExpressionValue(simpleTypeM124550D, "getIntType(...)");
            return simpleTypeM124550D;
        }
    }

    /* compiled from: modifierChecks.kt */
    public static final class ReturnsUnit extends ReturnsCheck {

        /* renamed from: d */
        @NotNull
        public static final ReturnsUnit f164160d = new ReturnsUnit();

        private ReturnsUnit() {
            super("Unit", C74280f.f300139d, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public static final KotlinType m130007c(KotlinBuiltIns kotlinBuiltIns) {
            Intrinsics.checkNotNullParameter(kotlinBuiltIns, "<this>");
            SimpleType simpleTypeM124570Z = kotlinBuiltIns.m124570Z();
            Intrinsics.checkNotNullExpressionValue(simpleTypeM124570Z, "getUnitType(...)");
            return simpleTypeM124570Z;
        }
    }

    public /* synthetic */ ReturnsCheck(String str, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, function1);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    /* renamed from: a */
    public String mo129979a(@NotNull FunctionDescriptor functionDescriptor) {
        return Check.DefaultImpls.m129981a(this, functionDescriptor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    /* renamed from: b */
    public boolean mo129980b(@NotNull FunctionDescriptor functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        return Intrinsics.m123810e(functionDescriptor.getReturnType(), this.f164156b.invoke(DescriptorUtilsKt.m128883m(functionDescriptor)));
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.Check
    @NotNull
    public String getDescription() {
        return this.f164157c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReturnsCheck(String str, Function1<? super KotlinBuiltIns, ? extends KotlinType> function1) {
        this.f164155a = str;
        this.f164156b = function1;
        this.f164157c = "must return " + str;
    }
}
