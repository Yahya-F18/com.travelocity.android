package kotlin.reflect.jvm.internal.impl.types;

import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: expandedTypeUtils.kt */
/* loaded from: classes11.dex */
public final class ExpandedTypeUtilsKt {
    /* renamed from: a */
    public static final KotlinTypeMarker m129503a(@NotNull TypeSystemCommonBackendContext typeSystemCommonBackendContext, @NotNull KotlinTypeMarker inlineClassType) {
        Intrinsics.checkNotNullParameter(typeSystemCommonBackendContext, "<this>");
        Intrinsics.checkNotNullParameter(inlineClassType, "inlineClassType");
        return m129504b(typeSystemCommonBackendContext, inlineClassType, new HashSet());
    }

    /* renamed from: b */
    public static final KotlinTypeMarker m129504b(TypeSystemCommonBackendContext typeSystemCommonBackendContext, KotlinTypeMarker kotlinTypeMarker, HashSet<TypeConstructorMarker> hashSet) {
        KotlinTypeMarker kotlinTypeMarkerM129504b;
        TypeConstructorMarker typeConstructorMarkerMo128707H = typeSystemCommonBackendContext.mo128707H(kotlinTypeMarker);
        if (!hashSet.add(typeConstructorMarkerMo128707H)) {
            return null;
        }
        TypeParameterMarker typeParameterMarkerMo128731a0 = typeSystemCommonBackendContext.mo128731a0(typeConstructorMarkerMo128707H);
        if (typeParameterMarkerMo128731a0 != null) {
            KotlinTypeMarker kotlinTypeMarkerMo128697C = typeSystemCommonBackendContext.mo128697C(typeParameterMarkerMo128731a0);
            KotlinTypeMarker kotlinTypeMarkerM129504b2 = m129504b(typeSystemCommonBackendContext, kotlinTypeMarkerMo128697C, hashSet);
            if (kotlinTypeMarkerM129504b2 != null) {
                return ((kotlinTypeMarkerM129504b2 instanceof SimpleTypeMarker) && typeSystemCommonBackendContext.mo128757n0((SimpleTypeMarker) kotlinTypeMarkerM129504b2) && typeSystemCommonBackendContext.mo128751k0(kotlinTypeMarker) && (typeSystemCommonBackendContext.mo128741f0(typeSystemCommonBackendContext.mo128707H(kotlinTypeMarkerMo128697C)) || ((kotlinTypeMarkerMo128697C instanceof SimpleTypeMarker) && typeSystemCommonBackendContext.mo128757n0((SimpleTypeMarker) kotlinTypeMarkerMo128697C)))) ? typeSystemCommonBackendContext.mo128724U(kotlinTypeMarkerMo128697C) : (typeSystemCommonBackendContext.mo128751k0(kotlinTypeMarkerM129504b2) || !typeSystemCommonBackendContext.mo128700D0(kotlinTypeMarker)) ? kotlinTypeMarkerM129504b2 : typeSystemCommonBackendContext.mo128724U(kotlinTypeMarkerM129504b2);
            }
            return null;
        }
        if (typeSystemCommonBackendContext.mo128741f0(typeConstructorMarkerMo128707H)) {
            KotlinTypeMarker kotlinTypeMarkerMo128781z0 = typeSystemCommonBackendContext.mo128781z0(kotlinTypeMarker);
            if (kotlinTypeMarkerMo128781z0 == null || (kotlinTypeMarkerM129504b = m129504b(typeSystemCommonBackendContext, kotlinTypeMarkerMo128781z0, hashSet)) == null) {
                return null;
            }
            if (!typeSystemCommonBackendContext.mo128751k0(kotlinTypeMarker)) {
                return kotlinTypeMarkerM129504b;
            }
            if (!typeSystemCommonBackendContext.mo128751k0(kotlinTypeMarkerM129504b) && (!(kotlinTypeMarkerM129504b instanceof SimpleTypeMarker) || !typeSystemCommonBackendContext.mo128757n0((SimpleTypeMarker) kotlinTypeMarkerM129504b))) {
                return typeSystemCommonBackendContext.mo128724U(kotlinTypeMarkerM129504b);
            }
        }
        return kotlinTypeMarker;
    }
}
