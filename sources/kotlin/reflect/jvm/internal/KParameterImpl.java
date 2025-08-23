package kotlin.reflect.jvm.internal;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.reflect.KParameter;
import kotlin.reflect.KProperty;
import kotlin.reflect.KType;
import kotlin.reflect.jvm.internal.ReflectProperties;
import kotlin.reflect.jvm.internal.calls.Caller;
import kotlin.reflect.jvm.internal.calls.ValueClassAwareCaller;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import nu3.C56202e1;
import nu3.C56205f1;
import org.jetbrains.annotations.NotNull;

/* compiled from: KParameterImpl.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001:\u0001<B1\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001a\u001a\u00020\u00182\u0012\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u0017\"\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u001b\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001b\u0010+\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R!\u00100\u001a\b\u0012\u0004\u0012\u00020-0,8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b%\u0010(\u001a\u0004\b.\u0010/R\u0016\u00102\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u0016R\u0014\u00106\u001a\u0002038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0014\u00109\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010;\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u00108¨\u0006="}, m122960d2 = {"Lkotlin/reflect/jvm/internal/KParameterImpl;", "Lkotlin/reflect/KParameter;", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "callable", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lkotlin/reflect/KParameter$Kind;", "kind", "Lkotlin/Function0;", "Lkotlin/reflect/jvm/internal/impl/descriptors/ParameterDescriptor;", "computeDescriptor", "<init>", "(Lkotlin/reflect/jvm/internal/KCallableImpl;ILkotlin/reflect/KParameter$Kind;Lkotlin/jvm/functions/Function0;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "", "Ljava/lang/reflect/Type;", "types", "k", "([Ljava/lang/reflect/Type;)Ljava/lang/reflect/Type;", "d", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "l", "()Lkotlin/reflect/jvm/internal/KCallableImpl;", "e", "I", "getIndex", PhoneLaunchActivity.TAG, "Lkotlin/reflect/KParameter$Kind;", "h", "()Lkotlin/reflect/KParameter$Kind;", "g", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;", "descriptor", "", "", "getAnnotations", "()Ljava/util/List;", "annotations", "getName", "name", "Lkotlin/reflect/KType;", "getType", "()Lkotlin/reflect/KType;", "type", "m", "()Z", "isOptional", "i", "isVararg", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlin-reflection"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class KParameterImpl implements KParameter {

    /* renamed from: i */
    public static final /* synthetic */ KProperty<Object>[] f160545i = {Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(KParameterImpl.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(KParameterImpl.class), "annotations", "getAnnotations()Ljava/util/List;"))};

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final KCallableImpl<?> callable;

    /* renamed from: e, reason: from kotlin metadata */
    public final int index;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final KParameter.Kind kind;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final ReflectProperties.LazySoftVal descriptor;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final ReflectProperties.LazySoftVal annotations;

    /* compiled from: KParameterImpl.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\bR\u001f\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lkotlin/reflect/jvm/internal/KParameterImpl$a;", "Ljava/lang/reflect/Type;", "", "types", "<init>", "([Ljava/lang/reflect/Type;)V", "", "getTypeName", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "d", "[Ljava/lang/reflect/Type;", "getTypes", "()[Ljava/lang/reflect/Type;", "e", "I", "kotlin-reflection"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kotlin.reflect.jvm.internal.KParameterImpl$a */
    public static final class C41132a implements Type {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final Type[] types;

        /* renamed from: e, reason: from kotlin metadata */
        public final int hashCode;

        public C41132a(@NotNull Type[] types) {
            Intrinsics.checkNotNullParameter(types, "types");
            this.types = types;
            this.hashCode = Arrays.hashCode(types);
        }

        public boolean equals(Object other) {
            return (other instanceof C41132a) && Arrays.equals(this.types, ((C41132a) other).types);
        }

        @Override // java.lang.reflect.Type
        @NotNull
        public String getTypeName() {
            return ArraysKt___ArraysKt.m123285w0(this.types, ", ", "[", "]", 0, null, null, 56, null);
        }

        /* renamed from: hashCode, reason: from getter */
        public int getHashCode() {
            return this.hashCode;
        }

        @NotNull
        public String toString() {
            return getTypeName();
        }
    }

    public KParameterImpl(@NotNull KCallableImpl<?> callable, int i14, @NotNull KParameter.Kind kind, @NotNull Function0<? extends ParameterDescriptor> computeDescriptor) {
        Intrinsics.checkNotNullParameter(callable, "callable");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(computeDescriptor, "computeDescriptor");
        this.callable = callable;
        this.index = i14;
        this.kind = kind;
        this.descriptor = ReflectProperties.m124355c(computeDescriptor);
        this.annotations = ReflectProperties.m124355c(new C56202e1(this));
    }

    /* renamed from: b */
    public static final Type m124282b(KParameterImpl kParameterImpl) {
        List listD1;
        ParameterDescriptor parameterDescriptorM124288o = kParameterImpl.m124288o();
        if ((parameterDescriptorM124288o instanceof ReceiverParameterDescriptor) && Intrinsics.m123810e(UtilKt.m124394i(kParameterImpl.callable.mo124318h0()), parameterDescriptorM124288o) && kParameterImpl.callable.mo124318h0().mo124818h() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
            DeclarationDescriptor declarationDescriptorMo124658b = kParameterImpl.callable.mo124318h0().mo124658b();
            Intrinsics.m123813h(declarationDescriptorMo124658b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            Class<?> clsM124402q = UtilKt.m124402q((ClassDescriptor) declarationDescriptorMo124658b);
            if (clsM124402q != null) {
                return clsM124402q;
            }
            throw new KotlinReflectionInternalError("Cannot determine receiver Java type of inherited declaration: " + parameterDescriptorM124288o);
        }
        Caller<?> callerMo124128Z = kParameterImpl.callable.mo124128Z();
        if (!(callerMo124128Z instanceof ValueClassAwareCaller)) {
            if (!(callerMo124128Z instanceof ValueClassAwareCaller.MultiFieldValueClassPrimaryConstructorCaller)) {
                return callerMo124128Z.mo124407b().get(kParameterImpl.getIndex());
            }
            Class[] clsArr = (Class[]) ((ValueClassAwareCaller.MultiFieldValueClassPrimaryConstructorCaller) callerMo124128Z).m124447d().get(kParameterImpl.getIndex()).toArray(new Class[0]);
            return kParameterImpl.m124286k((Type[]) Arrays.copyOf(clsArr, clsArr.length));
        }
        if (kParameterImpl.callable.mo124134f0()) {
            ValueClassAwareCaller valueClassAwareCaller = (ValueClassAwareCaller) callerMo124128Z;
            IntRange intRangeM124445f = valueClassAwareCaller.m124445f(kParameterImpl.getIndex() + 1);
            int last = valueClassAwareCaller.m124445f(0).getLast() + 1;
            listD1 = CollectionsKt.m123327d1(valueClassAwareCaller.mo124407b(), new IntRange(intRangeM124445f.getFirst() - last, intRangeM124445f.getLast() - last));
        } else {
            ValueClassAwareCaller valueClassAwareCaller2 = (ValueClassAwareCaller) callerMo124128Z;
            listD1 = CollectionsKt.m123327d1(valueClassAwareCaller2.mo124407b(), valueClassAwareCaller2.m124445f(kParameterImpl.getIndex()));
        }
        Type[] typeArr = (Type[]) listD1.toArray(new Type[0]);
        return kParameterImpl.m124286k((Type[]) Arrays.copyOf(typeArr, typeArr.length));
    }

    /* renamed from: j */
    public static final List m124285j(KParameterImpl kParameterImpl) {
        return UtilKt.m124390e(kParameterImpl.m124288o());
    }

    public boolean equals(Object other) {
        if (!(other instanceof KParameterImpl)) {
            return false;
        }
        KParameterImpl kParameterImpl = (KParameterImpl) other;
        return Intrinsics.m123810e(this.callable, kParameterImpl.callable) && getIndex() == kParameterImpl.getIndex();
    }

    @Override // kotlin.reflect.KParameter
    public int getIndex() {
        return this.index;
    }

    @Override // kotlin.reflect.KParameter
    public String getName() {
        ParameterDescriptor parameterDescriptorM124288o = m124288o();
        ValueParameterDescriptor valueParameterDescriptor = parameterDescriptorM124288o instanceof ValueParameterDescriptor ? (ValueParameterDescriptor) parameterDescriptorM124288o : null;
        if (valueParameterDescriptor == null || valueParameterDescriptor.mo124658b().mo124815q0()) {
            return null;
        }
        Name name = valueParameterDescriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (name.m127891p()) {
            return null;
        }
        return name.m127888b();
    }

    @Override // kotlin.reflect.KParameter
    @NotNull
    public KType getType() {
        KotlinType type = m124288o().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return new KTypeImpl(type, new C56205f1(this));
    }

    @Override // kotlin.reflect.KParameter
    @NotNull
    /* renamed from: h, reason: from getter */
    public KParameter.Kind getKind() {
        return this.kind;
    }

    public int hashCode() {
        return (this.callable.hashCode() * 31) + Integer.hashCode(getIndex());
    }

    @Override // kotlin.reflect.KParameter
    /* renamed from: i */
    public boolean mo123991i() {
        ParameterDescriptor parameterDescriptorM124288o = m124288o();
        return (parameterDescriptorM124288o instanceof ValueParameterDescriptor) && ((ValueParameterDescriptor) parameterDescriptorM124288o).mo124986C0() != null;
    }

    /* renamed from: k */
    public final Type m124286k(Type... types) {
        int length = types.length;
        if (length != 0) {
            return length != 1 ? new C41132a(types) : (Type) ArraysKt___ArraysKt.m123218M0(types);
        }
        throw new KotlinReflectionNotSupportedError("Expected at least 1 type for compound type");
    }

    @NotNull
    /* renamed from: l */
    public final KCallableImpl<?> m124287l() {
        return this.callable;
    }

    @Override // kotlin.reflect.KParameter
    /* renamed from: m */
    public boolean mo123992m() {
        ParameterDescriptor parameterDescriptorM124288o = m124288o();
        ValueParameterDescriptor valueParameterDescriptor = parameterDescriptorM124288o instanceof ValueParameterDescriptor ? (ValueParameterDescriptor) parameterDescriptorM124288o : null;
        if (valueParameterDescriptor != null) {
            return DescriptorUtilsKt.m128876f(valueParameterDescriptor);
        }
        return false;
    }

    /* renamed from: o */
    public final ParameterDescriptor m124288o() {
        T tM124358g = this.descriptor.m124358g(this, f160545i[0]);
        Intrinsics.checkNotNullExpressionValue(tM124358g, "getValue(...)");
        return (ParameterDescriptor) tM124358g;
    }

    @NotNull
    public String toString() {
        return ReflectionObjectRenderer.f160591a.m124370j(this);
    }
}
