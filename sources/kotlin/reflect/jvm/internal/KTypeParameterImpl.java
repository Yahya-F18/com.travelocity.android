package kotlin.reflect.jvm.internal;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeParameterReference;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KVariance;
import kotlin.reflect.jvm.internal.ReflectProperties;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.JvmPackagePartSource;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import nu3.C56256w1;
import org.jetbrains.annotations.NotNull;

/* compiled from: KTypeParameterImpl.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u0015*\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u0019*\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR!\u0010%\u001a\b\u0012\u0004\u0012\u00020 0\u001f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u0013R\u0014\u0010-\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006."}, m122960d2 = {"Lkotlin/reflect/jvm/internal/KTypeParameterImpl;", "Lkotlin/reflect/KTypeParameter;", "Lkotlin/reflect/jvm/internal/KClassifierImpl;", "Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;", "container", "Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;", "descriptor", "<init>", "(Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;Lorg/jetbrains/kotlin/descriptors/TypeParameterDescriptor;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "Lkotlin/reflect/jvm/internal/KClassImpl;", "d", "(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Lkotlin/reflect/jvm/internal/KClassImpl;", "Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor;", "Ljava/lang/Class;", "b", "(Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedMemberDescriptor;)Ljava/lang/Class;", "Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/TypeParameterDescriptor;", "", "Lkotlin/reflect/KType;", "e", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "getUpperBounds", "()Ljava/util/List;", "upperBounds", PhoneLaunchActivity.TAG, "Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;", "getName", "name", "Lkotlin/reflect/KVariance;", "k", "()Lkotlin/reflect/KVariance;", "variance", "kotlin-reflection"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class KTypeParameterImpl implements KTypeParameter, KClassifierImpl {

    /* renamed from: g */
    public static final /* synthetic */ KProperty<Object>[] f160582g = {Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(KTypeParameterImpl.class), "upperBounds", "getUpperBounds()Ljava/util/List;"))};

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final TypeParameterDescriptor descriptor;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ReflectProperties.LazySoftVal upperBounds;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final KTypeParameterOwnerImpl container;

    /* compiled from: KTypeParameterImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f160586a;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.f163859h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variance.f163860i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Variance.f163861j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f160586a = iArr;
        }
    }

    public KTypeParameterImpl(KTypeParameterOwnerImpl kTypeParameterOwnerImpl, @NotNull TypeParameterDescriptor descriptor) {
        KClassImpl<?> kClassImplM124351d;
        Object objMo124833Y;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.descriptor = descriptor;
        this.upperBounds = ReflectProperties.m124355c(new C56256w1(this));
        if (kTypeParameterOwnerImpl == null) {
            DeclarationDescriptor declarationDescriptorMo124658b = getDescriptor().mo124658b();
            Intrinsics.checkNotNullExpressionValue(declarationDescriptorMo124658b, "getContainingDeclaration(...)");
            if (declarationDescriptorMo124658b instanceof ClassDescriptor) {
                objMo124833Y = m124351d((ClassDescriptor) declarationDescriptorMo124658b);
            } else {
                if (!(declarationDescriptorMo124658b instanceof CallableMemberDescriptor)) {
                    throw new KotlinReflectionInternalError("Unknown type parameter container: " + declarationDescriptorMo124658b);
                }
                DeclarationDescriptor declarationDescriptorMo124658b2 = ((CallableMemberDescriptor) declarationDescriptorMo124658b).mo124658b();
                Intrinsics.checkNotNullExpressionValue(declarationDescriptorMo124658b2, "getContainingDeclaration(...)");
                if (declarationDescriptorMo124658b2 instanceof ClassDescriptor) {
                    kClassImplM124351d = m124351d((ClassDescriptor) declarationDescriptorMo124658b2);
                } else {
                    DeserializedMemberDescriptor deserializedMemberDescriptor = declarationDescriptorMo124658b instanceof DeserializedMemberDescriptor ? (DeserializedMemberDescriptor) declarationDescriptorMo124658b : null;
                    if (deserializedMemberDescriptor == null) {
                        throw new KotlinReflectionInternalError("Non-class callable descriptor must be deserialized: " + declarationDescriptorMo124658b);
                    }
                    KClass kClassM123765e = JvmClassMappingKt.m123765e(m124349b(deserializedMemberDescriptor));
                    Intrinsics.m123813h(kClassM123765e, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
                    kClassImplM124351d = (KClassImpl) kClassM123765e;
                }
                objMo124833Y = declarationDescriptorMo124658b.mo124833Y(new CreateKCallableVisitor(kClassImplM124351d), Unit.f159932a);
            }
            kTypeParameterOwnerImpl = (KTypeParameterOwnerImpl) objMo124833Y;
        }
        this.container = kTypeParameterOwnerImpl;
    }

    /* renamed from: e */
    public static final List m124348e(KTypeParameterImpl kTypeParameterImpl) {
        List<KotlinType> upperBounds = kTypeParameterImpl.getDescriptor().getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
        List<KotlinType> list = upperBounds;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new KTypeImpl((KotlinType) it.next(), null, 2, null));
        }
        return arrayList;
    }

    /* renamed from: b */
    public final Class<?> m124349b(DeserializedMemberDescriptor deserializedMemberDescriptor) {
        Class<?> clsM125324f;
        DeserializedContainerSource deserializedContainerSourceMo129198d0 = deserializedMemberDescriptor.mo129198d0();
        JvmPackagePartSource jvmPackagePartSource = deserializedContainerSourceMo129198d0 instanceof JvmPackagePartSource ? (JvmPackagePartSource) deserializedContainerSourceMo129198d0 : null;
        Object objM126370g = jvmPackagePartSource != null ? jvmPackagePartSource.m126370g() : null;
        ReflectKotlinClass reflectKotlinClass = objM126370g instanceof ReflectKotlinClass ? (ReflectKotlinClass) objM126370g : null;
        if (reflectKotlinClass != null && (clsM125324f = reflectKotlinClass.m125324f()) != null) {
            return clsM125324f;
        }
        throw new KotlinReflectionInternalError("Container of deserialized member is not resolved: " + deserializedMemberDescriptor);
    }

    @Override // kotlin.reflect.jvm.internal.KClassifierImpl
    @NotNull
    /* renamed from: c, reason: from getter */
    public TypeParameterDescriptor getDescriptor() {
        return this.descriptor;
    }

    /* renamed from: d */
    public final KClassImpl<?> m124351d(ClassDescriptor classDescriptor) {
        Class<?> clsM124402q = UtilKt.m124402q(classDescriptor);
        KClassImpl<?> kClassImpl = (KClassImpl) (clsM124402q != null ? JvmClassMappingKt.m123765e(clsM124402q) : null);
        if (kClassImpl != null) {
            return kClassImpl;
        }
        throw new KotlinReflectionInternalError("Type parameter container is not resolved: " + classDescriptor.mo124658b());
    }

    public boolean equals(Object other) {
        if (!(other instanceof KTypeParameterImpl)) {
            return false;
        }
        KTypeParameterImpl kTypeParameterImpl = (KTypeParameterImpl) other;
        return Intrinsics.m123810e(this.container, kTypeParameterImpl.container) && Intrinsics.m123810e(getName(), kTypeParameterImpl.getName());
    }

    @Override // kotlin.reflect.KTypeParameter
    @NotNull
    public String getName() {
        String strM127888b = getDescriptor().getName().m127888b();
        Intrinsics.checkNotNullExpressionValue(strM127888b, "asString(...)");
        return strM127888b;
    }

    @Override // kotlin.reflect.KTypeParameter
    @NotNull
    public List<KType> getUpperBounds() {
        T tM124358g = this.upperBounds.m124358g(this, f160582g[0]);
        Intrinsics.checkNotNullExpressionValue(tM124358g, "getValue(...)");
        return (List) tM124358g;
    }

    public int hashCode() {
        return (this.container.hashCode() * 31) + getName().hashCode();
    }

    @Override // kotlin.reflect.KTypeParameter
    @NotNull
    /* renamed from: k */
    public KVariance getVariance() {
        int i14 = WhenMappings.f160586a[getDescriptor().mo124973k().ordinal()];
        if (i14 == 1) {
            return KVariance.f160434d;
        }
        if (i14 == 2) {
            return KVariance.f160435e;
        }
        if (i14 == 3) {
            return KVariance.f160436f;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public String toString() {
        return TypeParameterReference.INSTANCE.m123894a(this);
    }
}
