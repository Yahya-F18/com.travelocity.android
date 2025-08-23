package kotlin.reflect.jvm.internal;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KType;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import org.jetbrains.annotations.NotNull;

/* compiled from: typeOfImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lkotlin/reflect/KType;", "type", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/reflect/KType;)Lkotlin/reflect/KType;", "Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "b", "(Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "kotlin-reflection"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class TypeOfImplKt {
    @NotNull
    /* renamed from: a */
    public static final KType m124384a(@NotNull KType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        KotlinType type2 = ((KTypeImpl) type).getType();
        if (!(type2 instanceof SimpleType)) {
            throw new IllegalArgumentException(("Non-simple type cannot be a mutable collection type: " + type).toString());
        }
        ClassifierDescriptor classifierDescriptorMo124677c = type2.mo128792M0().mo124677c();
        ClassDescriptor classDescriptor = classifierDescriptorMo124677c instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo124677c : null;
        if (classDescriptor != null) {
            SimpleType simpleType = (SimpleType) type2;
            TypeConstructor typeConstructorMo124665o = m124385b(classDescriptor).mo124665o();
            Intrinsics.checkNotNullExpressionValue(typeConstructorMo124665o, "getTypeConstructor(...)");
            return new KTypeImpl(KotlinTypeFactory.m129542l(simpleType, null, typeConstructorMo124665o, null, false, 26, null), null, 2, null);
        }
        throw new IllegalArgumentException("Non-class type cannot be a mutable collection type: " + type);
    }

    /* renamed from: b */
    public static final ClassDescriptor m124385b(ClassDescriptor classDescriptor) {
        FqName fqNameM124720p = JavaToKotlinClassMap.f160894a.m124720p(DescriptorUtilsKt.m128886p(classDescriptor));
        if (fqNameM124720p != null) {
            ClassDescriptor classDescriptorM124580o = DescriptorUtilsKt.m128883m(classDescriptor).m124580o(fqNameM124720p);
            Intrinsics.checkNotNullExpressionValue(classDescriptorM124580o, "getBuiltInClassByFqName(...)");
            return classDescriptorM124580o;
        }
        throw new IllegalArgumentException("Not a readonly collection: " + classDescriptor);
    }
}
