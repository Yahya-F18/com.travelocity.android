package kotlin.reflect.jvm.internal;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.full.IllegalPropertyDelegateAccessException;
import kotlin.reflect.jvm.KCallablesJvm;
import kotlin.reflect.jvm.internal.JvmPropertySignature;
import kotlin.reflect.jvm.internal.ReflectProperties;
import kotlin.reflect.jvm.internal.calls.Caller;
import kotlin.reflect.jvm.internal.calls.ValueClassAwareCallerKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.DescriptorsJvmAbiUtil;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import nu3.C56226m1;
import nu3.C56229n1;
import nu3.C56232o1;
import nu3.C56235p1;
import nu3.C56238q1;
import nu3.C56241r1;
import org.jetbrains.annotations.NotNull;

/* compiled from: KPropertyImpl.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b \u0018\u0000 N*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0004OPQRB5\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eB\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u0010B+\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000bH\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010#R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b+\u0010)\u001a\u0004\b,\u0010#R\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001c\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\"\u00108\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010\t0\t048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0014\u0010=\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0013\u0010@\u001a\u0004\u0018\u0001008F¢\u0006\u0006\u001a\u0004\b>\u0010?R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000A8&X¦\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0018\u0010H\u001a\u0006\u0012\u0002\b\u00030E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u001a\u0010J\u001a\b\u0012\u0002\b\u0003\u0018\u00010E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010GR\u0014\u0010K\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010<R\u0014\u0010\u000f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010M¨\u0006S"}, m122960d2 = {"Lkotlin/reflect/jvm/internal/KPropertyImpl;", "V", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "Lkotlin/reflect/KProperty;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "container", "", "name", "signature", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "descriptorInitialValue", "", "rawBoundReceiver", "<init>", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;Ljava/lang/Object;)V", "descriptor", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "boundReceiver", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "Ljava/lang/reflect/Member;", "l0", "()Ljava/lang/reflect/Member;", "fieldOrMethod", "receiver1", "receiver2", "n0", "(Ljava/lang/reflect/Member;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "j", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "a0", "()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "k", "Ljava/lang/String;", "getName", "l", "r0", "m", "Ljava/lang/Object;", "Lkotlin/Lazy;", "Ljava/lang/reflect/Field;", "n", "Lkotlin/Lazy;", "_javaField", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "kotlin.jvm.PlatformType", "o", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "_descriptor", "m0", "()Ljava/lang/Object;", "f0", "()Z", "isBound", "q0", "()Ljava/lang/reflect/Field;", "javaField", "Lkotlin/reflect/jvm/internal/KPropertyImpl$Getter;", "p0", "()Lkotlin/reflect/jvm/internal/KPropertyImpl$Getter;", "getter", "Lkotlin/reflect/jvm/internal/calls/Caller;", "Z", "()Lkotlin/reflect/jvm/internal/calls/Caller;", "caller", "b0", "defaultCaller", "isSuspend", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;", "p", "Accessor", "Getter", "Setter", "Companion", "kotlin-reflection"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public abstract class KPropertyImpl<V> extends KCallableImpl<V> implements KProperty<V> {

    /* renamed from: q */
    @NotNull
    public static final Object f160563q = new Object();

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final KDeclarationContainerImpl container;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final String name;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final String signature;

    /* renamed from: m, reason: from kotlin metadata */
    public final Object rawBoundReceiver;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy<Field> _javaField;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final ReflectProperties.LazySoftVal<PropertyDescriptor> _descriptor;

    /* compiled from: KPropertyImpl.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u0001*\u0006\b\u0002\u0010\u0002 \u00012\b\u0012\u0004\u0012\u00028\u00020\u00032\b\u0012\u0004\u0012\u00028\u00010\u00042\b\u0012\u0004\u0012\u00028\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0016R\u0014\u0010\u001c\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0016R\u0014\u0010 \u001a\u00020\u001d8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m122960d2 = {"Lkotlin/reflect/jvm/internal/KPropertyImpl$Accessor;", "PropertyType", "ReturnType", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "Lkotlin/reflect/KProperty$Accessor;", "Lkotlin/reflect/KFunction;", "<init>", "()V", "Lkotlin/reflect/jvm/internal/KPropertyImpl;", "i0", "()Lkotlin/reflect/jvm/internal/KPropertyImpl;", "property", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "a0", "()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "container", "Lkotlin/reflect/jvm/internal/calls/Caller;", "b0", "()Lkotlin/reflect/jvm/internal/calls/Caller;", "defaultCaller", "", "f0", "()Z", "isBound", "isInline", "isExternal", "isOperator", "isInfix", "isSuspend", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyAccessorDescriptor;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertyAccessorDescriptor;", "descriptor", "kotlin-reflection"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static abstract class Accessor<PropertyType, ReturnType> extends KCallableImpl<ReturnType> implements KFunction<ReturnType>, KProperty.Accessor<PropertyType> {
        @Override // kotlin.reflect.jvm.internal.KCallableImpl
        @NotNull
        /* renamed from: a0 */
        public KDeclarationContainerImpl getContainer() {
            return mo123994k().getContainer();
        }

        @Override // kotlin.reflect.jvm.internal.KCallableImpl
        /* renamed from: b0 */
        public Caller<?> mo124130b0() {
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.KCallableImpl
        /* renamed from: f0 */
        public boolean mo124134f0() {
            return mo123994k().mo124134f0();
        }

        @NotNull
        /* renamed from: h0 */
        public abstract PropertyAccessorDescriptor mo124318h0();

        @NotNull
        /* renamed from: i0 */
        public abstract KPropertyImpl<PropertyType> mo123994k();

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
    }

    /* compiled from: KPropertyImpl.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001f\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u00178VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\b¨\u0006\u001f"}, m122960d2 = {"Lkotlin/reflect/jvm/internal/KPropertyImpl$Getter;", "V", "Lkotlin/reflect/jvm/internal/KPropertyImpl$Accessor;", "Lkotlin/reflect/KProperty$Getter;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyGetterDescriptor;", "j", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;", "descriptor", "Lkotlin/reflect/jvm/internal/calls/Caller;", "k", "Lkotlin/Lazy;", "Z", "()Lkotlin/reflect/jvm/internal/calls/Caller;", "caller", "getName", "name", "kotlin-reflection"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static abstract class Getter<V> extends Accessor<V, V> implements KProperty.Getter<V> {

        /* renamed from: l */
        public static final /* synthetic */ KProperty<Object>[] f160570l = {Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(Getter.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;"))};

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final ReflectProperties.LazySoftVal descriptor = ReflectProperties.m124355c(new C56232o1(this));

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final Lazy caller = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new C56235p1(this));

        /* renamed from: l0 */
        public static final Caller m124321l0(Getter getter) {
            return KPropertyImplKt.m124330b(getter, true);
        }

        /* renamed from: m0 */
        public static final PropertyGetterDescriptor m124322m0(Getter getter) {
            PropertyGetterDescriptor propertyGetterDescriptorMo124956f = getter.mo123994k().mo124318h0().mo124956f();
            if (propertyGetterDescriptorMo124956f != null) {
                return propertyGetterDescriptorMo124956f;
            }
            PropertyGetterDescriptorImpl propertyGetterDescriptorImplM128569d = DescriptorFactory.m128569d(getter.mo123994k().mo124318h0(), Annotations.f161070o0.m125012b());
            Intrinsics.checkNotNullExpressionValue(propertyGetterDescriptorImplM128569d, "createDefaultGetter(...)");
            return propertyGetterDescriptorImplM128569d;
        }

        @Override // kotlin.reflect.jvm.internal.KCallableImpl
        @NotNull
        /* renamed from: Z */
        public Caller<?> mo124128Z() {
            return (Caller) this.caller.getValue();
        }

        public boolean equals(Object other) {
            return (other instanceof Getter) && Intrinsics.m123810e(mo123994k(), ((Getter) other).mo123994k());
        }

        @Override // kotlin.reflect.KCallable
        @NotNull
        public String getName() {
            return "<get-" + mo123994k().getName() + '>';
        }

        public int hashCode() {
            return mo123994k().hashCode();
        }

        @Override // kotlin.reflect.jvm.internal.KPropertyImpl.Accessor
        @NotNull
        /* renamed from: n0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public PropertyGetterDescriptor mo124318h0() {
            T tM124358g = this.descriptor.m124358g(this, f160570l[0]);
            Intrinsics.checkNotNullExpressionValue(tM124358g, "getValue(...)");
            return (PropertyGetterDescriptor) tM124358g;
        }

        @NotNull
        public String toString() {
            return "getter of " + mo123994k();
        }
    }

    /* compiled from: KPropertyImpl.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\u0004\b\u0001\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00010\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001f\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u00188VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\t¨\u0006 "}, m122960d2 = {"Lkotlin/reflect/jvm/internal/KPropertyImpl$Setter;", "V", "Lkotlin/reflect/jvm/internal/KPropertyImpl$Accessor;", "", "Lkotlin/reflect/KMutableProperty$Setter;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertySetterDescriptor;", "j", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;", "descriptor", "Lkotlin/reflect/jvm/internal/calls/Caller;", "k", "Lkotlin/Lazy;", "Z", "()Lkotlin/reflect/jvm/internal/calls/Caller;", "caller", "getName", "name", "kotlin-reflection"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static abstract class Setter<V> extends Accessor<V, Unit> implements KMutableProperty.Setter<V> {

        /* renamed from: l */
        public static final /* synthetic */ KProperty<Object>[] f160573l = {Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(Setter.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;"))};

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final ReflectProperties.LazySoftVal descriptor = ReflectProperties.m124355c(new C56238q1(this));

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final Lazy caller = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new C56241r1(this));

        /* renamed from: l0 */
        public static final Caller m124326l0(Setter setter) {
            return KPropertyImplKt.m124330b(setter, false);
        }

        /* renamed from: m0 */
        public static final PropertySetterDescriptor m124327m0(Setter setter) {
            PropertySetterDescriptor propertySetterDescriptorMo124955d = setter.mo123994k().mo124318h0().mo124955d();
            if (propertySetterDescriptorMo124955d != null) {
                return propertySetterDescriptorMo124955d;
            }
            PropertyDescriptor propertyDescriptorMo124318h0 = setter.mo123994k().mo124318h0();
            Annotations.Companion companion = Annotations.f161070o0;
            PropertySetterDescriptorImpl propertySetterDescriptorImplM128570e = DescriptorFactory.m128570e(propertyDescriptorMo124318h0, companion.m125012b(), companion.m125012b());
            Intrinsics.checkNotNullExpressionValue(propertySetterDescriptorImplM128570e, "createDefaultSetter(...)");
            return propertySetterDescriptorImplM128570e;
        }

        @Override // kotlin.reflect.jvm.internal.KCallableImpl
        @NotNull
        /* renamed from: Z */
        public Caller<?> mo124128Z() {
            return (Caller) this.caller.getValue();
        }

        public boolean equals(Object other) {
            return (other instanceof Setter) && Intrinsics.m123810e(mo123994k(), ((Setter) other).mo123994k());
        }

        @Override // kotlin.reflect.KCallable
        @NotNull
        public String getName() {
            return "<set-" + mo123994k().getName() + '>';
        }

        public int hashCode() {
            return mo123994k().hashCode();
        }

        @Override // kotlin.reflect.jvm.internal.KPropertyImpl.Accessor
        @NotNull
        /* renamed from: n0, reason: merged with bridge method [inline-methods] */
        public PropertySetterDescriptor mo124318h0() {
            T tM124358g = this.descriptor.m124358g(this, f160573l[0]);
            Intrinsics.checkNotNullExpressionValue(tM124358g, "getValue(...)");
            return (PropertySetterDescriptor) tM124358g;
        }

        @NotNull
        public String toString() {
            return "setter of " + mo123994k();
        }
    }

    public KPropertyImpl(KDeclarationContainerImpl kDeclarationContainerImpl, String str, String str2, PropertyDescriptor propertyDescriptor, Object obj) {
        this.container = kDeclarationContainerImpl;
        this.name = str;
        this.signature = str2;
        this.rawBoundReceiver = obj;
        this._javaField = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new C56226m1(this));
        ReflectProperties.LazySoftVal<PropertyDescriptor> lazySoftValM124354b = ReflectProperties.m124354b(propertyDescriptor, new C56229n1(this));
        Intrinsics.checkNotNullExpressionValue(lazySoftValM124354b, "lazySoft(...)");
        this._descriptor = lazySoftValM124354b;
    }

    /* renamed from: h0 */
    public static final PropertyDescriptor m124308h0(KPropertyImpl kPropertyImpl) {
        return kPropertyImpl.getContainer().m124207B(kPropertyImpl.getName(), kPropertyImpl.signature);
    }

    /* renamed from: i0 */
    public static final Field m124309i0(KPropertyImpl kPropertyImpl) {
        Class<?> enclosingClass;
        JvmPropertySignature jvmPropertySignatureM124378f = RuntimeTypeMapper.f160594a.m124378f(kPropertyImpl.mo124318h0());
        if (!(jvmPropertySignatureM124378f instanceof JvmPropertySignature.KotlinProperty)) {
            if (jvmPropertySignatureM124378f instanceof JvmPropertySignature.JavaField) {
                return ((JvmPropertySignature.JavaField) jvmPropertySignatureM124378f).getField();
            }
            if ((jvmPropertySignatureM124378f instanceof JvmPropertySignature.JavaMethodProperty) || (jvmPropertySignatureM124378f instanceof JvmPropertySignature.MappedKotlinProperty)) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        JvmPropertySignature.KotlinProperty kotlinProperty = (JvmPropertySignature.KotlinProperty) jvmPropertySignatureM124378f;
        PropertyDescriptor propertyDescriptorM124095b = kotlinProperty.getDescriptor();
        JvmMemberSignature.Field fieldM127823d = JvmProtoBufUtil.m127823d(JvmProtoBufUtil.f162842a, kotlinProperty.getProto(), kotlinProperty.getNameResolver(), kotlinProperty.getTypeTable(), false, 8, null);
        if (fieldM127823d == null) {
            return null;
        }
        if (DescriptorsJvmAbiUtil.m125533e(propertyDescriptorM124095b) || JvmProtoBufUtil.m127824f(kotlinProperty.getProto())) {
            enclosingClass = kPropertyImpl.getContainer().mo123786b().getEnclosingClass();
        } else {
            DeclarationDescriptor declarationDescriptorMo124658b = propertyDescriptorM124095b.mo124658b();
            enclosingClass = declarationDescriptorMo124658b instanceof ClassDescriptor ? UtilKt.m124402q((ClassDescriptor) declarationDescriptorMo124658b) : kPropertyImpl.getContainer().mo123786b();
        }
        if (enclosingClass == null) {
            return null;
        }
        try {
            return enclosingClass.getDeclaredField(fieldM127823d.m127811e());
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    @NotNull
    /* renamed from: Z */
    public Caller<?> mo124128Z() {
        return mo124293p0().mo124128Z();
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    @NotNull
    /* renamed from: a0, reason: from getter */
    public KDeclarationContainerImpl getContainer() {
        return this.container;
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    /* renamed from: b0 */
    public Caller<?> mo124130b0() {
        return mo124293p0().mo124130b0();
    }

    public boolean equals(Object other) {
        KPropertyImpl<?> kPropertyImplM124389d = UtilKt.m124389d(other);
        return kPropertyImplM124389d != null && Intrinsics.m123810e(getContainer(), kPropertyImplM124389d.getContainer()) && Intrinsics.m123810e(getName(), kPropertyImplM124389d.getName()) && Intrinsics.m123810e(this.signature, kPropertyImplM124389d.signature) && Intrinsics.m123810e(this.rawBoundReceiver, kPropertyImplM124389d.rawBoundReceiver);
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    /* renamed from: f0 */
    public boolean mo124134f0() {
        return this.rawBoundReceiver != CallableReference.NO_RECEIVER;
    }

    @Override // kotlin.reflect.KCallable
    @NotNull
    public String getName() {
        return this.name;
    }

    public int hashCode() {
        return (((getContainer().hashCode() * 31) + getName().hashCode()) * 31) + this.signature.hashCode();
    }

    @Override // kotlin.reflect.KCallable
    public boolean isSuspend() {
        return false;
    }

    /* renamed from: l0 */
    public final Member m124312l0() {
        if (!mo124318h0().mo124995Z()) {
            return null;
        }
        JvmPropertySignature jvmPropertySignatureM124378f = RuntimeTypeMapper.f160594a.m124378f(mo124318h0());
        if (jvmPropertySignatureM124378f instanceof JvmPropertySignature.KotlinProperty) {
            JvmPropertySignature.KotlinProperty kotlinProperty = (JvmPropertySignature.KotlinProperty) jvmPropertySignatureM124378f;
            if (kotlinProperty.getSignature().m127701A()) {
                JvmProtoBuf.JvmMethodSignature jvmMethodSignatureM127708v = kotlinProperty.getSignature().m127708v();
                if (!jvmMethodSignatureM127708v.m127677v() || !jvmMethodSignatureM127708v.m127676u()) {
                    return null;
                }
                return getContainer().m124220z(kotlinProperty.getNameResolver().getString(jvmMethodSignatureM127708v.m127675t()), kotlinProperty.getNameResolver().getString(jvmMethodSignatureM127708v.m127674r()));
            }
        }
        return m124316q0();
    }

    /* renamed from: m0 */
    public final Object m124313m0() {
        return ValueClassAwareCallerKt.m124458h(this.rawBoundReceiver, mo124318h0());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n0 */
    public final Object m124314n0(Member fieldOrMethod, Object receiver1, Object receiver2) throws IllegalPropertyDelegateAccessException, SecurityException {
        try {
            Object obj = f160563q;
            if ((receiver1 == obj || receiver2 == obj) && mo124318h0().mo124813h0() == null) {
                throw new RuntimeException('\'' + this + "' is not an extension property and thus getExtensionDelegate() is not going to work, use getDelegate() instead");
            }
            Object objM124313m0 = mo124134f0() ? m124313m0() : receiver1;
            if (objM124313m0 == obj) {
                objM124313m0 = null;
            }
            if (!mo124134f0()) {
                receiver1 = receiver2;
            }
            if (receiver1 == obj) {
                receiver1 = null;
            }
            AccessibleObject accessibleObject = fieldOrMethod instanceof AccessibleObject ? (AccessibleObject) fieldOrMethod : null;
            if (accessibleObject != null) {
                accessibleObject.setAccessible(KCallablesJvm.m124023a(this));
            }
            if (fieldOrMethod == 0) {
                return null;
            }
            if (fieldOrMethod instanceof Field) {
                return ((Field) fieldOrMethod).get(objM124313m0);
            }
            if (!(fieldOrMethod instanceof Method)) {
                throw new AssertionError("delegate field/method " + fieldOrMethod + " neither field nor method");
            }
            int length = ((Method) fieldOrMethod).getParameterTypes().length;
            if (length == 0) {
                return ((Method) fieldOrMethod).invoke(null, null);
            }
            if (length == 1) {
                Method method = (Method) fieldOrMethod;
                if (objM124313m0 == null) {
                    Class<?> cls = ((Method) fieldOrMethod).getParameterTypes()[0];
                    Intrinsics.checkNotNullExpressionValue(cls, "get(...)");
                    objM124313m0 = UtilKt.m124392g(cls);
                }
                return method.invoke(null, objM124313m0);
            }
            if (length != 2) {
                throw new AssertionError("delegate method " + fieldOrMethod + " should take 0, 1, or 2 parameters");
            }
            Method method2 = (Method) fieldOrMethod;
            if (receiver1 == null) {
                Class<?> cls2 = ((Method) fieldOrMethod).getParameterTypes()[1];
                Intrinsics.checkNotNullExpressionValue(cls2, "get(...)");
                receiver1 = UtilKt.m124392g(cls2);
            }
            return method2.invoke(null, objM124313m0, receiver1);
        } catch (IllegalAccessException e14) {
            throw new IllegalPropertyDelegateAccessException(e14);
        }
    }

    @Override // kotlin.reflect.jvm.internal.KCallableImpl
    @NotNull
    /* renamed from: o0, reason: merged with bridge method [inline-methods] */
    public PropertyDescriptor mo124318h0() {
        PropertyDescriptor propertyDescriptorInvoke = this._descriptor.invoke();
        Intrinsics.checkNotNullExpressionValue(propertyDescriptorInvoke, "invoke(...)");
        return propertyDescriptorInvoke;
    }

    @NotNull
    /* renamed from: p0 */
    public abstract Getter<V> mo124293p0();

    /* renamed from: q0 */
    public final Field m124316q0() {
        return this._javaField.getValue();
    }

    @NotNull
    /* renamed from: r0, reason: from getter */
    public final String getSignature() {
        return this.signature;
    }

    @NotNull
    public String toString() {
        return ReflectionObjectRenderer.f160591a.m124371k(mo124318h0());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KPropertyImpl(@NotNull KDeclarationContainerImpl container, @NotNull String name, @NotNull String signature, Object obj) {
        this(container, name, signature, null, obj);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signature, "signature");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public KPropertyImpl(@NotNull KDeclarationContainerImpl container, @NotNull PropertyDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        String strM127888b = descriptor.getName().m127888b();
        Intrinsics.checkNotNullExpressionValue(strM127888b, "asString(...)");
        this(container, strM127888b, RuntimeTypeMapper.f160594a.m124378f(descriptor).getString(), descriptor, CallableReference.NO_RECEIVER);
    }
}
