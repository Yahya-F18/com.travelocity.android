package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypePreparator;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: NewCapturedType.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class NewCapturedTypeKt {
    /* renamed from: a */
    public static final List<TypeProjection> m129840a(UnwrappedType unwrappedType, CaptureStatus captureStatus) {
        if (unwrappedType.mo128790K0().size() != unwrappedType.mo128792M0().getParameters().size()) {
            return null;
        }
        List<TypeProjection> listMo128790K0 = unwrappedType.mo128790K0();
        List<TypeProjection> list = listMo128790K0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((TypeProjection) it.next()).mo129576c() != Variance.f163859h) {
                    List<TypeParameterDescriptor> parameters = unwrappedType.mo128792M0().getParameters();
                    Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
                    List<Pair> listB1 = CollectionsKt.m123299B1(list, parameters);
                    ArrayList arrayList = new ArrayList(C41064g.m123540y(listB1, 10));
                    for (Pair pair : listB1) {
                        TypeProjection typeProjectionM129931d = (TypeProjection) pair.m122967a();
                        TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) pair.m122968b();
                        if (typeProjectionM129931d.mo129576c() != Variance.f163859h) {
                            UnwrappedType unwrappedTypeMo129532P0 = (typeProjectionM129931d.mo129575b() || typeProjectionM129931d.mo129576c() != Variance.f163860i) ? null : typeProjectionM129931d.getType().mo129532P0();
                            Intrinsics.m123812g(typeParameterDescriptor);
                            typeProjectionM129931d = TypeUtilsKt.m129931d(new NewCapturedType(captureStatus, unwrappedTypeMo129532P0, typeProjectionM129931d, typeParameterDescriptor));
                        }
                        arrayList.add(typeProjectionM129931d);
                    }
                    TypeSubstitutor typeSubstitutorM129666c = TypeConstructorSubstitution.f163825c.m129648b(unwrappedType.mo128792M0(), arrayList).m129666c();
                    int size = listMo128790K0.size();
                    for (int i14 = 0; i14 < size; i14++) {
                        TypeProjection typeProjection = listMo128790K0.get(i14);
                        TypeProjection typeProjection2 = (TypeProjection) arrayList.get(i14);
                        if (typeProjection.mo129576c() != Variance.f163859h) {
                            List<KotlinType> upperBounds = unwrappedType.mo128792M0().getParameters().get(i14).getUpperBounds();
                            Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
                            ArrayList arrayList2 = new ArrayList();
                            Iterator<T> it4 = upperBounds.iterator();
                            while (it4.hasNext()) {
                                arrayList2.add(KotlinTypePreparator.Default.f163876a.mo129470a(typeSubstitutorM129666c.m129689n((KotlinType) it4.next(), Variance.f163859h).mo129532P0()));
                            }
                            if (!typeProjection.mo129575b() && typeProjection.mo129576c() == Variance.f163861j) {
                                arrayList2.add(KotlinTypePreparator.Default.f163876a.mo129470a(typeProjection.getType().mo129532P0()));
                            }
                            KotlinType type = typeProjection2.getType();
                            Intrinsics.m123813h(type, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedType");
                            ((NewCapturedType) type).mo128792M0().m129838n(arrayList2);
                        }
                    }
                    return arrayList;
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    public static final SimpleType m129841b(@NotNull SimpleType type, @NotNull CaptureStatus status) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(status, "status");
        List<TypeProjection> listM129840a = m129840a(type, status);
        if (listM129840a != null) {
            return m129842c(type, listM129840a);
        }
        return null;
    }

    /* renamed from: c */
    public static final SimpleType m129842c(UnwrappedType unwrappedType, List<? extends TypeProjection> list) {
        return KotlinTypeFactory.m129543m(unwrappedType.mo128791L0(), unwrappedType.mo128792M0(), list, unwrappedType.mo126119N0(), null, 16, null);
    }
}
