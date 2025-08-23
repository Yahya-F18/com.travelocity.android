package kotlin.reflect.jvm.internal.impl.util;

import java.util.List;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ImplicitClassReceiver;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.util.MemberKindCheck;
import kotlin.reflect.jvm.internal.impl.util.ReturnsCheck;
import kotlin.reflect.jvm.internal.impl.util.ValueParameterCountCheck;
import org.jetbrains.annotations.NotNull;
import tv3.C74275a;
import tv3.C74276b;
import tv3.C74277c;

/* compiled from: modifierChecks.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class OperatorChecks extends AbstractModifierChecks {

    /* renamed from: a */
    @NotNull
    public static final OperatorChecks f164091a = new OperatorChecks();

    /* renamed from: b */
    @NotNull
    public static final List<Checks> f164092b;

    static {
        Name name = OperatorNameConventions.f164139k;
        MemberKindCheck.MemberOrExtension memberOrExtension = MemberKindCheck.MemberOrExtension.f164085b;
        Checks checks = new Checks(name, new Check[]{memberOrExtension, new ValueParameterCountCheck.AtLeast(1)}, (Function1) null, 4, (DefaultConstructorMarker) null);
        Checks checks2 = new Checks(OperatorNameConventions.f164140l, new Check[]{memberOrExtension, new ValueParameterCountCheck.AtLeast(2)}, C74275a.f300134d);
        Name name2 = OperatorNameConventions.f164121b;
        C41340b c41340b = C41340b.f164170a;
        ValueParameterCountCheck.AtLeast atLeast = new ValueParameterCountCheck.AtLeast(2);
        C41339a c41339a = C41339a.f164168a;
        Checks checks3 = new Checks(name2, new Check[]{memberOrExtension, c41340b, atLeast, c41339a}, (Function1) null, 4, (DefaultConstructorMarker) null);
        Checks checks4 = new Checks(OperatorNameConventions.f164123c, new Check[]{memberOrExtension, c41340b, new ValueParameterCountCheck.AtLeast(3), c41339a}, (Function1) null, 4, (DefaultConstructorMarker) null);
        Checks checks5 = new Checks(OperatorNameConventions.f164125d, new Check[]{memberOrExtension, c41340b, new ValueParameterCountCheck.Equals(2), c41339a}, (Function1) null, 4, (DefaultConstructorMarker) null);
        Checks checks6 = new Checks(OperatorNameConventions.f164135i, new Check[]{memberOrExtension}, (Function1) null, 4, (DefaultConstructorMarker) null);
        Name name3 = OperatorNameConventions.f164133h;
        ValueParameterCountCheck.SingleValueParameter singleValueParameter = ValueParameterCountCheck.SingleValueParameter.f164167b;
        ReturnsCheck.ReturnsBoolean returnsBoolean = ReturnsCheck.ReturnsBoolean.f164158d;
        Checks checks7 = new Checks(name3, new Check[]{memberOrExtension, singleValueParameter, c41340b, returnsBoolean}, (Function1) null, 4, (DefaultConstructorMarker) null);
        Name name4 = OperatorNameConventions.f164137j;
        ValueParameterCountCheck.NoValueParameters noValueParameters = ValueParameterCountCheck.NoValueParameters.f164166b;
        f164092b = C41063f.m123530q(checks, checks2, checks3, checks4, checks5, checks6, checks7, new Checks(name4, new Check[]{memberOrExtension, noValueParameters}, (Function1) null, 4, (DefaultConstructorMarker) null), new Checks(OperatorNameConventions.f164141m, new Check[]{memberOrExtension, noValueParameters}, (Function1) null, 4, (DefaultConstructorMarker) null), new Checks(OperatorNameConventions.f164142n, new Check[]{memberOrExtension, noValueParameters, returnsBoolean}, (Function1) null, 4, (DefaultConstructorMarker) null), new Checks(OperatorNameConventions.f164101I, new Check[]{memberOrExtension, singleValueParameter, c41340b}, (Function1) null, 4, (DefaultConstructorMarker) null), new Checks(OperatorNameConventions.f164102J, new Check[]{memberOrExtension, singleValueParameter, c41340b}, (Function1) null, 4, (DefaultConstructorMarker) null), new Checks(OperatorNameConventions.f164127e, new Check[]{MemberKindCheck.Member.f164084b}, C74276b.f300135d), new Checks(OperatorNameConventions.f164131g, new Check[]{memberOrExtension, ReturnsCheck.ReturnsInt.f164159d, singleValueParameter, c41340b}, (Function1) null, 4, (DefaultConstructorMarker) null), new Checks(OperatorNameConventions.f164118Z, new Check[]{memberOrExtension, singleValueParameter, c41340b}, (Function1) null, 4, (DefaultConstructorMarker) null), new Checks(OperatorNameConventions.f164117Y, new Check[]{memberOrExtension, noValueParameters}, (Function1) null, 4, (DefaultConstructorMarker) null), new Checks(C41063f.m123530q(OperatorNameConventions.f164152x, OperatorNameConventions.f164153y), new Check[]{memberOrExtension}, C74277c.f300136d), new Checks(OperatorNameConventions.f164128e0, new Check[]{memberOrExtension, ReturnsCheck.ReturnsUnit.f164160d, singleValueParameter, c41340b}, (Function1) null, 4, (DefaultConstructorMarker) null), new Checks(OperatorNameConventions.f164144p, new Check[]{memberOrExtension, noValueParameters}, (Function1) null, 4, (DefaultConstructorMarker) null));
    }

    private OperatorChecks() {
    }

    /* renamed from: f */
    public static final String m129998f(FunctionDescriptor Checks) {
        Intrinsics.checkNotNullParameter(Checks, "$this$Checks");
        List<ValueParameterDescriptor> listMo124814j = Checks.mo124814j();
        Intrinsics.checkNotNullExpressionValue(listMo124814j, "getValueParameters(...)");
        ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) CollectionsKt.m123306I0(listMo124814j);
        boolean z14 = false;
        if (valueParameterDescriptor != null && !DescriptorUtilsKt.m128876f(valueParameterDescriptor) && valueParameterDescriptor.mo124986C0() == null) {
            z14 = true;
        }
        if (z14) {
            return null;
        }
        return "last parameter should not have a default value or be a vararg";
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0050 A[EDGE_INSN: B:27:0x0050->B:17:0x0050 BREAK  A[LOOP:0: B:8:0x002d->B:28:?]] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String m129999g(kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor r3) {
        /*
            java.lang.String r0 = "$this$Checks"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor r0 = r3.mo124658b()
            java.lang.String r1 = "getContainingDeclaration(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            boolean r0 = m130000h(r0)
            if (r0 != 0) goto L50
            java.util.Collection r0 = r3.mo124812g()
            java.lang.String r2 = "getOverriddenDescriptors(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L29
            goto L47
        L29:
            java.util.Iterator r0 = r0.iterator()
        L2d:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L47
            java.lang.Object r2 = r0.next()
            kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor r2 = (kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor) r2
            kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor r2 = r2.mo124658b()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
            boolean r2 = m130000h(r2)
            if (r2 == 0) goto L2d
            goto L50
        L47:
            boolean r0 = kotlin.reflect.jvm.internal.impl.descriptors.DescriptorUtilKt.m124849c(r3)
            if (r0 == 0) goto L4e
            goto L50
        L4e:
            r0 = 0
            goto L51
        L50:
            r0 = 1
        L51:
            if (r0 != 0) goto Lab
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "must override ''equals()'' in Any"
            r0.append(r2)
            kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor r2 = r3.mo124658b()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
            boolean r1 = kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt.m128629g(r2)
            if (r1 == 0) goto La1
            kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer r1 = kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer.f163161j
            kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor r3 = r3.mo124658b()
            java.lang.String r2 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
            kotlin.jvm.internal.Intrinsics.m123813h(r3, r2)
            kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor r3 = (kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor) r3
            kotlin.reflect.jvm.internal.impl.types.SimpleType r3 = r3.mo124825t()
            java.lang.String r2 = "getDefaultType(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)
            kotlin.reflect.jvm.internal.impl.types.KotlinType r3 = kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt.m129925D(r3)
            java.lang.String r3 = r1.mo128294W(r3)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = " or define ''equals(other: "
            r1.append(r2)
            r1.append(r3)
            java.lang.String r3 = "): Boolean''"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.append(r3)
        La1:
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            return r3
        Lab:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.util.OperatorChecks.m129999g(kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor):java.lang.String");
    }

    /* renamed from: h */
    public static final boolean m130000h(DeclarationDescriptor declarationDescriptor) {
        return (declarationDescriptor instanceof ClassDescriptor) && KotlinBuiltIns.m124518a0((ClassDescriptor) declarationDescriptor);
    }

    /* renamed from: i */
    public static final String m130001i(FunctionDescriptor Checks) {
        boolean zM129950w;
        Intrinsics.checkNotNullParameter(Checks, "$this$Checks");
        ReceiverParameterDescriptor receiverParameterDescriptorMo124811e0 = Checks.mo124811e0();
        if (receiverParameterDescriptorMo124811e0 == null) {
            receiverParameterDescriptorMo124811e0 = Checks.mo124813h0();
        }
        OperatorChecks operatorChecks = f164091a;
        boolean z14 = false;
        if (receiverParameterDescriptorMo124811e0 != null) {
            KotlinType returnType = Checks.getReturnType();
            if (returnType != null) {
                KotlinType type = receiverParameterDescriptorMo124811e0.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                zM129950w = TypeUtilsKt.m129950w(returnType, type);
            } else {
                zM129950w = false;
            }
            if (zM129950w || operatorChecks.m130002j(Checks, receiverParameterDescriptorMo124811e0)) {
                z14 = true;
            }
        }
        if (z14) {
            return null;
        }
        return "receiver must be a supertype of the return type";
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractModifierChecks
    @NotNull
    /* renamed from: b */
    public List<Checks> mo129974b() {
        return f164092b;
    }

    /* renamed from: j */
    public final boolean m130002j(FunctionDescriptor functionDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor) {
        ClassId classIdM128884n;
        KotlinType returnType;
        ReceiverValue value = receiverParameterDescriptor.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (!(value instanceof ImplicitClassReceiver)) {
            return false;
        }
        ClassDescriptor classDescriptorMo129008m = ((ImplicitClassReceiver) value).mo129008m();
        if (!classDescriptorMo129008m.mo124669t0() || (classIdM128884n = DescriptorUtilsKt.m128884n(classDescriptorMo129008m)) == null) {
            return false;
        }
        ClassifierDescriptor classifierDescriptorM124877c = FindClassInModuleKt.m124877c(DescriptorUtilsKt.m128889s(classDescriptorMo129008m), classIdM128884n);
        TypeAliasDescriptor typeAliasDescriptor = classifierDescriptorM124877c instanceof TypeAliasDescriptor ? (TypeAliasDescriptor) classifierDescriptorM124877c : null;
        if (typeAliasDescriptor == null || (returnType = functionDescriptor.getReturnType()) == null) {
            return false;
        }
        return TypeUtilsKt.m129950w(returnType, typeAliasDescriptor.mo124969b0());
    }
}
