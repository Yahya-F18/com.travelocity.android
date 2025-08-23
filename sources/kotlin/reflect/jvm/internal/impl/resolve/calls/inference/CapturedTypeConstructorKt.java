package kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import hv3.C33159a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.DelegatedTypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.IndexedParametersSubstitution;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;

/* compiled from: CapturedTypeConstructor.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class CapturedTypeConstructorKt {
    /* renamed from: c */
    public static final TypeProjection m128802c(TypeProjection typeProjection, TypeParameterDescriptor typeParameterDescriptor) {
        if (typeParameterDescriptor == null || typeProjection.mo129576c() == Variance.f163859h) {
            return typeProjection;
        }
        if (typeParameterDescriptor.mo124973k() != typeProjection.mo129576c()) {
            return new TypeProjectionImpl(m128804e(typeProjection));
        }
        if (!typeProjection.mo129575b()) {
            return new TypeProjectionImpl(typeProjection.getType());
        }
        StorageManager NO_LOCKS = LockBasedStorageManager.f163697e;
        Intrinsics.checkNotNullExpressionValue(NO_LOCKS, "NO_LOCKS");
        return new TypeProjectionImpl(new LazyWrappedType(NO_LOCKS, new C33159a(typeProjection)));
    }

    /* renamed from: d */
    public static final KotlinType m128803d(TypeProjection typeProjection) {
        KotlinType type = typeProjection.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return type;
    }

    @NotNull
    /* renamed from: e */
    public static final KotlinType m128804e(@NotNull TypeProjection typeProjection) {
        Intrinsics.checkNotNullParameter(typeProjection, "typeProjection");
        return new CapturedType(typeProjection, null, false, null, 14, null);
    }

    /* renamed from: f */
    public static final boolean m128805f(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        return kotlinType.mo128792M0() instanceof CapturedTypeConstructor;
    }

    @NotNull
    /* renamed from: g */
    public static final TypeSubstitution m128806g(@NotNull final TypeSubstitution typeSubstitution, final boolean z14) {
        Intrinsics.checkNotNullParameter(typeSubstitution, "<this>");
        if (!(typeSubstitution instanceof IndexedParametersSubstitution)) {
            return new DelegatedTypeSubstitution(typeSubstitution) { // from class: kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt$wrapWithCapturingSubstitution$2
                @Override // kotlin.reflect.jvm.internal.impl.types.DelegatedTypeSubstitution, kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
                /* renamed from: b */
                public boolean mo128808b() {
                    return z14;
                }

                @Override // kotlin.reflect.jvm.internal.impl.types.DelegatedTypeSubstitution, kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
                /* renamed from: e */
                public TypeProjection mo126054e(KotlinType key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    TypeProjection typeProjectionMo126054e = super.mo126054e(key);
                    if (typeProjectionMo126054e == null) {
                        return null;
                    }
                    ClassifierDescriptor classifierDescriptorMo124677c = key.mo128792M0().mo124677c();
                    return CapturedTypeConstructorKt.m128802c(typeProjectionMo126054e, classifierDescriptorMo124677c instanceof TypeParameterDescriptor ? (TypeParameterDescriptor) classifierDescriptorMo124677c : null);
                }
            };
        }
        IndexedParametersSubstitution indexedParametersSubstitution = (IndexedParametersSubstitution) typeSubstitution;
        TypeParameterDescriptor[] typeParameterDescriptorArrM129517j = indexedParametersSubstitution.m129517j();
        List<Pair> listM123280r1 = ArraysKt___ArraysKt.m123280r1(indexedParametersSubstitution.m129516i(), indexedParametersSubstitution.m129517j());
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM123280r1, 10));
        for (Pair pair : listM123280r1) {
            arrayList.add(m128802c((TypeProjection) pair.m122970e(), (TypeParameterDescriptor) pair.m122971f()));
        }
        return new IndexedParametersSubstitution(typeParameterDescriptorArrM129517j, (TypeProjection[]) arrayList.toArray(new TypeProjection[0]), z14);
    }

    /* renamed from: h */
    public static /* synthetic */ TypeSubstitution m128807h(TypeSubstitution typeSubstitution, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        return m128806g(typeSubstitution, z14);
    }
}
