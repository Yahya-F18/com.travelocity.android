package kotlin.reflect.full;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.SinceKotlin;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;
import kotlin.reflect.jvm.internal.KClassifierImpl;
import kotlin.reflect.jvm.internal.KTypeImpl;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionBase;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;

/* compiled from: KClassifiers.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a=\u0010\t\u001a\u00020\b*\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001H\u0007¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lkotlin/reflect/KClassifier;", "", "Lkotlin/reflect/KTypeProjection;", Condition.JSON_PROPERTY_ARGUMENTS, "", "nullable", "", "annotations", "Lkotlin/reflect/KType;", "b", "(Lkotlin/reflect/KClassifier;Ljava/util/List;ZLjava/util/List;)Lkotlin/reflect/KType;", "Lkotlin/reflect/jvm/internal/impl/types/TypeAttributes;", C20314k.a.f69536h, "Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;", "typeConstructor", "Lkotlin/reflect/jvm/internal/impl/types/SimpleType;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/reflect/jvm/internal/impl/types/TypeAttributes;Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;Ljava/util/List;Z)Lkotlin/reflect/jvm/internal/impl/types/SimpleType;", "kotlin-reflection"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmName
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class KClassifiers {

    /* compiled from: KClassifiers.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f160451a;

        static {
            int[] iArr = new int[KVariance.values().length];
            try {
                iArr[KVariance.f160434d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KVariance.f160435e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KVariance.f160436f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f160451a = iArr;
        }
    }

    /* renamed from: a */
    public static final SimpleType m124021a(TypeAttributes typeAttributes, TypeConstructor typeConstructor, List<KTypeProjection> list, boolean z14) {
        TypeProjectionBase starProjectionImpl;
        List<TypeParameterDescriptor> parameters = typeConstructor.getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        List<KTypeProjection> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        int i14 = 0;
        for (Object obj : list2) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            KTypeProjection kTypeProjection = (KTypeProjection) obj;
            KTypeImpl kTypeImpl = (KTypeImpl) kTypeProjection.m123997c();
            KotlinType kotlinTypeM124346s = kTypeImpl != null ? kTypeImpl.getType() : null;
            KVariance kVarianceM123998d = kTypeProjection.m123998d();
            int i16 = kVarianceM123998d == null ? -1 : WhenMappings.f160451a[kVarianceM123998d.ordinal()];
            if (i16 == -1) {
                TypeParameterDescriptor typeParameterDescriptor = parameters.get(i14);
                Intrinsics.checkNotNullExpressionValue(typeParameterDescriptor, "get(...)");
                starProjectionImpl = new StarProjectionImpl(typeParameterDescriptor);
            } else if (i16 == 1) {
                Variance variance = Variance.f163859h;
                Intrinsics.m123812g(kotlinTypeM124346s);
                starProjectionImpl = new TypeProjectionImpl(variance, kotlinTypeM124346s);
            } else if (i16 == 2) {
                Variance variance2 = Variance.f163860i;
                Intrinsics.m123812g(kotlinTypeM124346s);
                starProjectionImpl = new TypeProjectionImpl(variance2, kotlinTypeM124346s);
            } else {
                if (i16 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                Variance variance3 = Variance.f163861j;
                Intrinsics.m123812g(kotlinTypeM124346s);
                starProjectionImpl = new TypeProjectionImpl(variance3, kotlinTypeM124346s);
            }
            arrayList.add(starProjectionImpl);
            i14 = i15;
        }
        return KotlinTypeFactory.m129543m(typeAttributes, typeConstructor, arrayList, z14, null, 16, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SinceKotlin
    @NotNull
    /* renamed from: b */
    public static final KType m124022b(@NotNull KClassifier kClassifier, @NotNull List<KTypeProjection> arguments, boolean z14, @NotNull List<? extends Annotation> annotations) {
        ClassifierDescriptor descriptor;
        Intrinsics.checkNotNullParameter(kClassifier, "<this>");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Function0 function0 = null;
        Object[] objArr = 0;
        KClassifierImpl kClassifierImpl = kClassifier instanceof KClassifierImpl ? (KClassifierImpl) kClassifier : null;
        if (kClassifierImpl == null || (descriptor = kClassifierImpl.getDescriptor()) == null) {
            throw new KotlinReflectionInternalError("Cannot create type for an unsupported classifier: " + kClassifier + " (" + kClassifier.getClass() + ')');
        }
        TypeConstructor typeConstructorMo124665o = descriptor.mo124665o();
        Intrinsics.checkNotNullExpressionValue(typeConstructorMo124665o, "getTypeConstructor(...)");
        List<TypeParameterDescriptor> parameters = typeConstructorMo124665o.getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        if (parameters.size() == arguments.size()) {
            return new KTypeImpl(m124021a(annotations.isEmpty() ? TypeAttributes.f163804e.m129618j() : TypeAttributes.f163804e.m129618j(), typeConstructorMo124665o, arguments, z14), function0, 2, objArr == true ? 1 : 0);
        }
        throw new IllegalArgumentException("Class declares " + parameters.size() + " type parameters, but " + arguments.size() + " were provided.");
    }
}
