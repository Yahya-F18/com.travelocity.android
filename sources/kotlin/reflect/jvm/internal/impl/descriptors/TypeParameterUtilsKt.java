package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import ru3.C66054a;
import ru3.C66062i;
import ru3.C66063j;
import ru3.C66064k;

/* compiled from: typeParameterUtils.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class TypeParameterUtilsKt {
    /* renamed from: d */
    public static final PossiblyInnerType m124978d(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        ClassifierDescriptor classifierDescriptorMo124677c = kotlinType.mo128792M0().mo124677c();
        return m124979e(kotlinType, classifierDescriptorMo124677c instanceof ClassifierDescriptorWithTypeParameters ? (ClassifierDescriptorWithTypeParameters) classifierDescriptorMo124677c : null, 0);
    }

    /* renamed from: e */
    public static final PossiblyInnerType m124979e(KotlinType kotlinType, ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters, int i14) {
        if (classifierDescriptorWithTypeParameters == null || ErrorUtils.m129900m(classifierDescriptorWithTypeParameters)) {
            return null;
        }
        int size = classifierDescriptorWithTypeParameters.mo124670u().size() + i14;
        if (classifierDescriptorWithTypeParameters.mo124674y()) {
            List<TypeProjection> listSubList = kotlinType.mo128790K0().subList(i14, size);
            DeclarationDescriptor declarationDescriptorMo124658b = classifierDescriptorWithTypeParameters.mo124658b();
            return new PossiblyInnerType(classifierDescriptorWithTypeParameters, listSubList, m124979e(kotlinType, declarationDescriptorMo124658b instanceof ClassifierDescriptorWithTypeParameters ? (ClassifierDescriptorWithTypeParameters) declarationDescriptorMo124658b : null, size));
        }
        if (size != kotlinType.mo128790K0().size()) {
            DescriptorUtils.m128588E(classifierDescriptorWithTypeParameters);
        }
        return new PossiblyInnerType(classifierDescriptorWithTypeParameters, kotlinType.mo128790K0().subList(i14, kotlinType.mo128790K0().size()), null);
    }

    /* renamed from: f */
    public static final C66054a m124980f(TypeParameterDescriptor typeParameterDescriptor, DeclarationDescriptor declarationDescriptor, int i14) {
        return new C66054a(typeParameterDescriptor, declarationDescriptor, i14);
    }

    @NotNull
    /* renamed from: g */
    public static final List<TypeParameterDescriptor> m124981g(@NotNull ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters) {
        List<TypeParameterDescriptor> listM123527n;
        DeclarationDescriptor next;
        TypeConstructor typeConstructorMo124665o;
        Intrinsics.checkNotNullParameter(classifierDescriptorWithTypeParameters, "<this>");
        List<TypeParameterDescriptor> listMo124670u = classifierDescriptorWithTypeParameters.mo124670u();
        Intrinsics.checkNotNullExpressionValue(listMo124670u, "getDeclaredTypeParameters(...)");
        if (!classifierDescriptorWithTypeParameters.mo124674y() && !(classifierDescriptorWithTypeParameters.mo124658b() instanceof CallableDescriptor)) {
            return listMo124670u;
        }
        List listM130130J = SequencesKt___SequencesKt.m130130J(SequencesKt___SequencesKt.m130142v(SequencesKt___SequencesKt.m130138r(SequencesKt___SequencesKt.m130128H(DescriptorUtilsKt.m128891u(classifierDescriptorWithTypeParameters), C66062i.f265292d), C66063j.f265293d), C66064k.f265294d));
        Iterator<DeclarationDescriptor> it = DescriptorUtilsKt.m128891u(classifierDescriptorWithTypeParameters).iterator();
        while (true) {
            listM123527n = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next instanceof ClassDescriptor) {
                break;
            }
        }
        ClassDescriptor classDescriptor = (ClassDescriptor) next;
        if (classDescriptor != null && (typeConstructorMo124665o = classDescriptor.mo124665o()) != null) {
            listM123527n = typeConstructorMo124665o.getParameters();
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        if (listM130130J.isEmpty() && listM123527n.isEmpty()) {
            List<TypeParameterDescriptor> listMo124670u2 = classifierDescriptorWithTypeParameters.mo124670u();
            Intrinsics.checkNotNullExpressionValue(listMo124670u2, "getDeclaredTypeParameters(...)");
            return listMo124670u2;
        }
        List<TypeParameterDescriptor> listV0 = CollectionsKt.m123319V0(listM130130J, listM123527n);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listV0, 10));
        for (TypeParameterDescriptor typeParameterDescriptor : listV0) {
            Intrinsics.m123812g(typeParameterDescriptor);
            arrayList.add(m124980f(typeParameterDescriptor, classifierDescriptorWithTypeParameters, listMo124670u.size()));
        }
        return CollectionsKt.m123319V0(listMo124670u, arrayList);
    }

    /* renamed from: h */
    public static final boolean m124982h(DeclarationDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it instanceof CallableDescriptor;
    }

    /* renamed from: i */
    public static final boolean m124983i(DeclarationDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !(it instanceof ConstructorDescriptor);
    }

    /* renamed from: j */
    public static final Sequence m124984j(DeclarationDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List<TypeParameterDescriptor> typeParameters = ((CallableDescriptor) it).getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
        return CollectionsKt.m123333h0(typeParameters);
    }
}
