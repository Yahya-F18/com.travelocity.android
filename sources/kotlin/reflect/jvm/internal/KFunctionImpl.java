package kotlin.reflect.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionBase;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlin.reflect.KParameter;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.FunctionWithAllInvokes;
import kotlin.reflect.jvm.internal.JvmFunctionSignature;
import kotlin.reflect.jvm.internal.ReflectProperties;
import kotlin.reflect.jvm.internal.calls.AnnotationConstructorCaller;
import kotlin.reflect.jvm.internal.calls.Caller;
import kotlin.reflect.jvm.internal.calls.CallerImpl;
import kotlin.reflect.jvm.internal.calls.CallerKt;
import kotlin.reflect.jvm.internal.calls.ValueClassAwareCaller;
import kotlin.reflect.jvm.internal.calls.ValueClassAwareCallerKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.InlineClassManglingRulesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import nu3.C56243s0;
import nu3.C56246t0;
import nu3.C56249u0;
import org.jetbrains.annotations.NotNull;

/* compiled from: KFunctionImpl.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00032\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00042\u00020\u0005B7\b\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fB\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u0011B+\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u0013J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ5\u0010#\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030 0\"2\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030 2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b#\u0010$J\u001a\u0010&\u001a\u00020\u00182\b\u0010%\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\bH\u0016¢\u0006\u0004\b+\u0010,R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u0010\r\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001b\u0010\u0010\u001a\u00020\u000b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001f\u0010>\u001a\u0006\u0012\u0002\b\u0003098VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R!\u0010A\u001a\b\u0012\u0002\b\u0003\u0018\u0001098VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b?\u0010;\u001a\u0004\b@\u0010=R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0014\u0010F\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER\u0014\u0010\t\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010,R\u0014\u0010I\u001a\u00020(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010*R\u0014\u0010J\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010ER\u0014\u0010K\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010ER\u0014\u0010L\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010ER\u0014\u0010M\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bM\u0010ER\u0014\u0010N\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010E¨\u0006O"}, m122960d2 = {"Lkotlin/reflect/jvm/internal/KFunctionImpl;", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "", "Lkotlin/reflect/KFunction;", "Lkotlin/jvm/internal/FunctionBase;", "Lkotlin/reflect/jvm/internal/FunctionWithAllInvokes;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "container", "", "name", "signature", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "descriptorInitialValue", "rawBoundReceiver", "<init>", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;Ljava/lang/Object;)V", "descriptor", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;)V", "boundReceiver", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "t0", "(Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "Ljava/lang/reflect/Method;", "member", "", "u0", "(Ljava/lang/reflect/Method;)Z", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "o0", "(Ljava/lang/reflect/Method;)Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "n0", "m0", "Ljava/lang/reflect/Constructor;", "isDefault", "Lkotlin/reflect/jvm/internal/calls/CallerImpl;", "l0", "(Ljava/lang/reflect/Constructor;Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;Z)Lkotlin/reflect/jvm/internal/calls/CallerImpl;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "j", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "a0", "()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "k", "Ljava/lang/String;", "l", "Ljava/lang/Object;", "m", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;", "Lkotlin/reflect/jvm/internal/calls/Caller;", "n", "Lkotlin/Lazy;", "Z", "()Lkotlin/reflect/jvm/internal/calls/Caller;", "caller", "o", "b0", "defaultCaller", "r0", "()Ljava/lang/Object;", "f0", "()Z", "isBound", "getName", "getArity", "arity", "isInline", "isExternal", "isOperator", "isInfix", "isSuspend", "kotlin-reflection"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class KFunctionImpl extends KCallableImpl<Object> implements FunctionBase<Object>, KFunction<Object>, FunctionWithAllInvokes {

    /* renamed from: p */
    public static final /* synthetic */ KProperty<Object>[] f160522p = {Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(KFunctionImpl.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;"))};

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final KDeclarationContainerImpl container;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final String signature;

    /* renamed from: l, reason: from kotlin metadata */
    public final Object rawBoundReceiver;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final ReflectProperties.LazySoftVal descriptor;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy caller;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Lazy defaultCaller;

    public /* synthetic */ KFunctionImpl(KDeclarationContainerImpl kDeclarationContainerImpl, String str, String str2, FunctionDescriptor functionDescriptor, Object obj, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(kDeclarationContainerImpl, str, str2, functionDescriptor, (i14 & 16) != 0 ? CallableReference.NO_RECEIVER : obj);
    }

    /* renamed from: k0 */
    public static final Caller m124234k0(KFunctionImpl kFunctionImpl) throws NoSuchMethodException, SecurityException {
        Object objM124086d;
        CallerImpl<Constructor<?>> callerImplM124239m0;
        JvmFunctionSignature jvmFunctionSignatureM124379g = RuntimeTypeMapper.f160594a.m124379g(kFunctionImpl.mo124318h0());
        if (jvmFunctionSignatureM124379g instanceof JvmFunctionSignature.KotlinConstructor) {
            if (kFunctionImpl.m124133e0()) {
                Class<?> clsMo123786b = kFunctionImpl.getContainer().mo123786b();
                List<KParameter> parameters = kFunctionImpl.getParameters();
                ArrayList arrayList = new ArrayList(C41064g.m123540y(parameters, 10));
                Iterator<T> it = parameters.iterator();
                while (it.hasNext()) {
                    String name = ((KParameter) it.next()).getName();
                    Intrinsics.m123812g(name);
                    arrayList.add(name);
                }
                return new AnnotationConstructorCaller(clsMo123786b, arrayList, AnnotationConstructorCaller.CallMode.f160606e, AnnotationConstructorCaller.Origin.f160610e, null, 16, null);
            }
            objM124086d = kFunctionImpl.getContainer().m124216q(((JvmFunctionSignature.KotlinConstructor) jvmFunctionSignatureM124379g).m124088b());
        } else if (jvmFunctionSignatureM124379g instanceof JvmFunctionSignature.KotlinFunction) {
            FunctionDescriptor functionDescriptorMo124318h0 = kFunctionImpl.mo124318h0();
            DeclarationDescriptor declarationDescriptorMo124658b = functionDescriptorMo124318h0.mo124658b();
            Intrinsics.checkNotNullExpressionValue(declarationDescriptorMo124658b, "getContainingDeclaration(...)");
            if (InlineClassesUtilsKt.m128626d(declarationDescriptorMo124658b) && (functionDescriptorMo124318h0 instanceof ConstructorDescriptor) && ((ConstructorDescriptor) functionDescriptorMo124318h0).mo124832o0()) {
                FunctionDescriptor functionDescriptorMo124318h02 = kFunctionImpl.mo124318h0();
                KDeclarationContainerImpl container = kFunctionImpl.getContainer();
                String strM124089b = ((JvmFunctionSignature.KotlinFunction) jvmFunctionSignatureM124379g).m124089b();
                List<ValueParameterDescriptor> listMo124814j = kFunctionImpl.mo124318h0().mo124814j();
                Intrinsics.checkNotNullExpressionValue(listMo124814j, "getValueParameters(...)");
                return new ValueClassAwareCaller.MultiFieldValueClassPrimaryConstructorCaller(functionDescriptorMo124318h02, container, strM124089b, listMo124814j);
            }
            JvmFunctionSignature.KotlinFunction kotlinFunction = (JvmFunctionSignature.KotlinFunction) jvmFunctionSignatureM124379g;
            objM124086d = kFunctionImpl.getContainer().m124220z(kotlinFunction.m124090c(), kotlinFunction.m124089b());
        } else if (jvmFunctionSignatureM124379g instanceof JvmFunctionSignature.JavaMethod) {
            objM124086d = ((JvmFunctionSignature.JavaMethod) jvmFunctionSignatureM124379g).getMethod();
            Intrinsics.m123813h(objM124086d, "null cannot be cast to non-null type java.lang.reflect.Member");
        } else {
            if (!(jvmFunctionSignatureM124379g instanceof JvmFunctionSignature.JavaConstructor)) {
                if (!(jvmFunctionSignatureM124379g instanceof JvmFunctionSignature.FakeJavaAnnotationConstructor)) {
                    throw new NoWhenBranchMatchedException();
                }
                List<Method> listM124083d = ((JvmFunctionSignature.FakeJavaAnnotationConstructor) jvmFunctionSignatureM124379g).m124083d();
                Class<?> clsMo123786b2 = kFunctionImpl.getContainer().mo123786b();
                List<Method> list = listM124083d;
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it4 = list.iterator();
                while (it4.hasNext()) {
                    arrayList2.add(((Method) it4.next()).getName());
                }
                return new AnnotationConstructorCaller(clsMo123786b2, arrayList2, AnnotationConstructorCaller.CallMode.f160606e, AnnotationConstructorCaller.Origin.f160609d, listM124083d);
            }
            objM124086d = ((JvmFunctionSignature.JavaConstructor) jvmFunctionSignatureM124379g).m124086d();
            Intrinsics.m123813h(objM124086d, "null cannot be cast to non-null type java.lang.reflect.Member");
        }
        if (objM124086d instanceof Constructor) {
            callerImplM124239m0 = kFunctionImpl.m124238l0((Constructor) objM124086d, kFunctionImpl.mo124318h0(), false);
        } else {
            if (!(objM124086d instanceof Method)) {
                throw new KotlinReflectionInternalError("Could not compute caller for function: " + kFunctionImpl.mo124318h0() + " (member = " + objM124086d + ')');
            }
            Method method = (Method) objM124086d;
            callerImplM124239m0 = !Modifier.isStatic(method.getModifiers()) ? kFunctionImpl.m124239m0(method) : kFunctionImpl.mo124318h0().getAnnotations().mo30119c(UtilKt.m124395j()) != null ? kFunctionImpl.m124240n0(method) : kFunctionImpl.m124241o0(method);
        }
        return ValueClassAwareCallerKt.m124460j(callerImplM124239m0, kFunctionImpl.mo124318h0(), false, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x017b  */
    /* renamed from: p0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.reflect.jvm.internal.calls.Caller m124235p0(kotlin.reflect.jvm.internal.KFunctionImpl r11) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.KFunctionImpl.m124235p0(kotlin.reflect.jvm.internal.KFunctionImpl):kotlin.reflect.jvm.internal.calls.Caller");
    }

    /* renamed from: q0 */
    public static final FunctionDescriptor m124236q0(KFunctionImpl kFunctionImpl, String str) {
        return kFunctionImpl.getContainer().m124219t(str, kFunctionImpl.signature);
    }

    /* renamed from: r0 */
    private final Object m124237r0() {
        return ValueClassAwareCallerKt.m124458h(this.rawBoundReceiver, mo124318h0());
    }

    @Override // kotlin.jvm.functions.Function10
    /* renamed from: B */
    public Object mo123766B(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
        return FunctionWithAllInvokes.DefaultImpls.m124070k(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10);
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    @NotNull
    /* renamed from: Z */
    public Caller<?> mo124128Z() {
        return (Caller) this.caller.getValue();
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    @NotNull
    /* renamed from: a0, reason: from getter */
    public KDeclarationContainerImpl getContainer() {
        return this.container;
    }

    @Override // kotlin.jvm.functions.Function11
    /* renamed from: b */
    public Object mo123767b(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11) {
        return FunctionWithAllInvokes.DefaultImpls.m124071l(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11);
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    /* renamed from: b0 */
    public Caller<?> mo124130b0() {
        return (Caller) this.defaultCaller.getValue();
    }

    @Override // kotlin.jvm.functions.Function12
    /* renamed from: e */
    public Object mo123768e(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12) {
        return FunctionWithAllInvokes.DefaultImpls.m124072m(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12);
    }

    public boolean equals(Object other) {
        KFunctionImpl kFunctionImplM124388c = UtilKt.m124388c(other);
        return kFunctionImplM124388c != null && Intrinsics.m123810e(getContainer(), kFunctionImplM124388c.getContainer()) && Intrinsics.m123810e(getName(), kFunctionImplM124388c.getName()) && Intrinsics.m123810e(this.signature, kFunctionImplM124388c.signature) && Intrinsics.m123810e(this.rawBoundReceiver, kFunctionImplM124388c.rawBoundReceiver);
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    /* renamed from: f0 */
    public boolean mo124134f0() {
        return this.rawBoundReceiver != CallableReference.NO_RECEIVER;
    }

    @Override // kotlin.jvm.internal.FunctionBase
    public int getArity() {
        return CallerKt.m124437a(mo124128Z());
    }

    @Override // kotlin.reflect.KCallable
    @NotNull
    public String getName() {
        String strM127888b = mo124318h0().getName().m127888b();
        Intrinsics.checkNotNullExpressionValue(strM127888b, "asString(...)");
        return strM127888b;
    }

    public int hashCode() {
        return (((getContainer().hashCode() * 31) + getName().hashCode()) * 31) + this.signature.hashCode();
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return FunctionWithAllInvokes.DefaultImpls.m124060a(this);
    }

    @Override // kotlin.reflect.KFunction
    public boolean isExternal() {
        return mo124318h0().isExternal();
    }

    @Override // kotlin.reflect.KFunction
    public boolean isInfix() {
        return mo124318h0().isInfix();
    }

    @Override // kotlin.reflect.KFunction
    public boolean isInline() {
        return mo124318h0().isInline();
    }

    @Override // kotlin.reflect.KFunction
    public boolean isOperator() {
        return mo124318h0().isOperator();
    }

    @Override // kotlin.reflect.KCallable
    public boolean isSuspend() {
        return mo124318h0().isSuspend();
    }

    @Override // kotlin.jvm.functions.Function21
    /* renamed from: l */
    public Object mo123772l(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18, Object obj19, Object obj20, Object obj21) {
        return FunctionWithAllInvokes.DefaultImpls.m124078s(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18, obj19, obj20, obj21);
    }

    /* renamed from: l0 */
    public final CallerImpl<Constructor<?>> m124238l0(Constructor<?> member, FunctionDescriptor descriptor, boolean isDefault) {
        return (isDefault || !InlineClassManglingRulesKt.m128915f(descriptor)) ? mo124134f0() ? new CallerImpl.BoundConstructor(member, m124237r0()) : new CallerImpl.Constructor(member) : mo124134f0() ? new CallerImpl.AccessorForHiddenBoundConstructor(member, m124237r0()) : new CallerImpl.AccessorForHiddenConstructor(member);
    }

    /* renamed from: m0 */
    public final CallerImpl.Method m124239m0(Method member) {
        return mo124134f0() ? new CallerImpl.Method.BoundInstance(member, m124237r0()) : new CallerImpl.Method.Instance(member);
    }

    /* renamed from: n0 */
    public final CallerImpl.Method m124240n0(Method member) {
        return mo124134f0() ? new CallerImpl.Method.BoundJvmStaticInObject(member) : new CallerImpl.Method.JvmStaticInObject(member);
    }

    @Override // kotlin.jvm.functions.Function8
    /* renamed from: o */
    public Object mo123773o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        return FunctionWithAllInvokes.DefaultImpls.m124068i(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8);
    }

    /* renamed from: o0 */
    public final CallerImpl.Method m124241o0(Method member) {
        if (mo124134f0()) {
            return new CallerImpl.Method.BoundStatic(member, m124244u0(member) ? this.rawBoundReceiver : m124237r0());
        }
        return new CallerImpl.Method.Static(member);
    }

    @Override // kotlin.jvm.functions.Function6
    /* renamed from: p */
    public Object mo10115p(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return FunctionWithAllInvokes.DefaultImpls.m124066g(this, obj, obj2, obj3, obj4, obj5, obj6);
    }

    @Override // kotlin.jvm.functions.Function14
    /* renamed from: q */
    public Object mo123769q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14) {
        return FunctionWithAllInvokes.DefaultImpls.m124074o(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14);
    }

    @Override // kotlin.jvm.functions.Function15
    /* renamed from: s */
    public Object mo123770s(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15) {
        return FunctionWithAllInvokes.DefaultImpls.m124075p(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15);
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    @NotNull
    /* renamed from: s0, reason: merged with bridge method [inline-methods] */
    public FunctionDescriptor mo124318h0() {
        T tM124358g = this.descriptor.m124358g(this, f160522p[0]);
        Intrinsics.checkNotNullExpressionValue(tM124358g, "getValue(...)");
        return (FunctionDescriptor) tM124358g;
    }

    @Override // kotlin.jvm.functions.Function18
    /* renamed from: t */
    public Object mo123771t(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18) {
        return FunctionWithAllInvokes.DefaultImpls.m124076q(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /* renamed from: t0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor m124243t0(kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor r5) {
        /*
            r4 = this;
            java.util.List r0 = r5.mo124814j()
            java.lang.String r1 = "getValueParameters(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r2 = r0 instanceof java.util.Collection
            r3 = 0
            if (r2 == 0) goto L1a
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L1a
            goto L32
        L1a:
            java.util.Iterator r0 = r0.iterator()
        L1e:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L32
            java.lang.Object r2 = r0.next()
            kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor r2 = (kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor) r2
            boolean r2 = r2.mo124988S()
            if (r2 == 0) goto L1e
            goto La2
        L32:
            kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor r0 = r5.mo124658b()
            java.lang.String r2 = "getContainingDeclaration(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            boolean r0 = kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt.m128629g(r0)
            if (r0 == 0) goto La2
            kotlin.reflect.jvm.internal.calls.Caller r4 = r4.mo124128Z()
            java.lang.reflect.Member r4 = r4.mo124406a()
            kotlin.jvm.internal.Intrinsics.m123812g(r4)
            int r4 = r4.getModifiers()
            boolean r4 = java.lang.reflect.Modifier.isStatic(r4)
            if (r4 == 0) goto La2
            r4 = 0
            kotlin.sequences.Sequence r4 = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt.m128896z(r5, r4)
            java.util.Iterator r4 = r4.iterator()
        L5f:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L9a
            java.lang.Object r5 = r4.next()
            r0 = r5
            kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor r0 = (kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor) r0
            java.util.List r0 = r0.mo124814j()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r2 = r0 instanceof java.util.Collection
            if (r2 == 0) goto L83
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L83
            goto L5f
        L83:
            java.util.Iterator r0 = r0.iterator()
        L87:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L5f
            java.lang.Object r2 = r0.next()
            kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor r2 = (kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor) r2
            boolean r2 = r2.mo124988S()
            if (r2 == 0) goto L87
            goto L9b
        L9a:
            r5 = r3
        L9b:
            boolean r4 = r5 instanceof kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
            if (r4 == 0) goto La2
            kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor r5 = (kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor) r5
            return r5
        La2:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.KFunctionImpl.m124243t0(kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor):kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor");
    }

    @NotNull
    public String toString() {
        return ReflectionObjectRenderer.f160591a.m124368f(mo124318h0());
    }

    /* renamed from: u0 */
    public final boolean m124244u0(Method member) {
        KotlinType type;
        ReceiverParameterDescriptor receiverParameterDescriptorMo124811e0 = mo124318h0().mo124811e0();
        if (receiverParameterDescriptorMo124811e0 == null || (type = receiverParameterDescriptorMo124811e0.getType()) == null || !InlineClassesUtilsKt.m128625c(type)) {
            return false;
        }
        Class<?>[] parameterTypes = member.getParameterTypes();
        Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
        Class cls = (Class) ArraysKt___ArraysKt.m123239X(parameterTypes);
        return cls != null && cls.isInterface();
    }

    @Override // kotlin.jvm.functions.Function9
    /* renamed from: z */
    public Object mo123774z(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9) {
        return FunctionWithAllInvokes.DefaultImpls.m124069j(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9);
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return FunctionWithAllInvokes.DefaultImpls.m124061b(this, obj);
    }

    public KFunctionImpl(KDeclarationContainerImpl kDeclarationContainerImpl, String str, String str2, FunctionDescriptor functionDescriptor, Object obj) {
        this.container = kDeclarationContainerImpl;
        this.signature = str2;
        this.rawBoundReceiver = obj;
        this.descriptor = ReflectProperties.m124354b(functionDescriptor, new C56243s0(this, str));
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.f159890e;
        this.caller = LazyKt__LazyJVMKt.m122955a(lazyThreadSafetyMode, new C56246t0(this));
        this.defaultCaller = LazyKt__LazyJVMKt.m122955a(lazyThreadSafetyMode, new C56249u0(this));
    }

    @Override // kotlin.jvm.functions.Function2
    public Object invoke(Object obj, Object obj2) {
        return FunctionWithAllInvokes.DefaultImpls.m124062c(this, obj, obj2);
    }

    @Override // kotlin.jvm.functions.Function3
    public Object invoke(Object obj, Object obj2, Object obj3) {
        return FunctionWithAllInvokes.DefaultImpls.m124063d(this, obj, obj2, obj3);
    }

    @Override // kotlin.jvm.functions.Function4
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return FunctionWithAllInvokes.DefaultImpls.m124064e(this, obj, obj2, obj3, obj4);
    }

    @Override // kotlin.jvm.functions.Function5
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return FunctionWithAllInvokes.DefaultImpls.m124065f(this, obj, obj2, obj3, obj4, obj5);
    }

    @Override // kotlin.jvm.functions.Function7
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        return FunctionWithAllInvokes.DefaultImpls.m124067h(this, obj, obj2, obj3, obj4, obj5, obj6, obj7);
    }

    @Override // kotlin.jvm.functions.Function13
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13) {
        return FunctionWithAllInvokes.DefaultImpls.m124073n(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13);
    }

    @Override // kotlin.jvm.functions.Function20
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18, Object obj19, Object obj20) {
        return FunctionWithAllInvokes.DefaultImpls.m124077r(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18, obj19, obj20);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KFunctionImpl(@NotNull KDeclarationContainerImpl container, @NotNull String name, @NotNull String signature, Object obj) {
        this(container, name, signature, null, obj);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signature, "signature");
    }

    @Override // kotlin.jvm.functions.Function22
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18, Object obj19, Object obj20, Object obj21, Object obj22) {
        return FunctionWithAllInvokes.DefaultImpls.m124079t(this, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18, obj19, obj20, obj21, obj22);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public KFunctionImpl(@NotNull KDeclarationContainerImpl container, @NotNull FunctionDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        String strM127888b = descriptor.getName().m127888b();
        Intrinsics.checkNotNullExpressionValue(strM127888b, "asString(...)");
        this(container, strM127888b, RuntimeTypeMapper.f160594a.m124379g(descriptor).get_signature(), descriptor, null, 16, null);
    }
}
