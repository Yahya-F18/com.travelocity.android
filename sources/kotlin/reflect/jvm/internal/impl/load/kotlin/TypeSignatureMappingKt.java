package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeEnhancementUtilsKt;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: typeSignatureMapping.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class TypeSignatureMappingKt {
    @NotNull
    /* renamed from: a */
    public static final <T> T m126450a(@NotNull JvmTypeFactory<T> jvmTypeFactory, @NotNull T possiblyPrimitiveType, boolean z14) {
        Intrinsics.checkNotNullParameter(jvmTypeFactory, "<this>");
        Intrinsics.checkNotNullParameter(possiblyPrimitiveType, "possiblyPrimitiveType");
        return z14 ? jvmTypeFactory.mo126393c(possiblyPrimitiveType) : possiblyPrimitiveType;
    }

    /* renamed from: b */
    public static final <T> T m126451b(@NotNull TypeSystemCommonBackendContext typeSystemCommonBackendContext, @NotNull KotlinTypeMarker type, @NotNull JvmTypeFactory<T> typeFactory, @NotNull TypeMappingMode mode) {
        Intrinsics.checkNotNullParameter(typeSystemCommonBackendContext, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(typeFactory, "typeFactory");
        Intrinsics.checkNotNullParameter(mode, "mode");
        TypeConstructorMarker typeConstructorMarkerMo128707H = typeSystemCommonBackendContext.mo128707H(type);
        if (!typeSystemCommonBackendContext.mo128718O(typeConstructorMarkerMo128707H)) {
            return null;
        }
        PrimitiveType primitiveTypeMo128749j0 = typeSystemCommonBackendContext.mo128749j0(typeConstructorMarkerMo128707H);
        if (primitiveTypeMo128749j0 != null) {
            return (T) m126450a(typeFactory, typeFactory.mo126394d(primitiveTypeMo128749j0), typeSystemCommonBackendContext.mo128751k0(type) || TypeEnhancementUtilsKt.m126255c(typeSystemCommonBackendContext, type));
        }
        PrimitiveType primitiveTypeMo128761p0 = typeSystemCommonBackendContext.mo128761p0(typeConstructorMarkerMo128707H);
        if (primitiveTypeMo128761p0 != null) {
            return typeFactory.mo126391a('[' + JvmPrimitiveType.m128928i(primitiveTypeMo128761p0).m128929l());
        }
        if (typeSystemCommonBackendContext.mo128744h(typeConstructorMarkerMo128707H)) {
            FqNameUnsafe fqNameUnsafeMo128775w0 = typeSystemCommonBackendContext.mo128775w0(typeConstructorMarkerMo128707H);
            ClassId classIdM124718n = fqNameUnsafeMo128775w0 != null ? JavaToKotlinClassMap.f160894a.m124718n(fqNameUnsafeMo128775w0) : null;
            if (classIdM124718n != null) {
                if (!mode.m126443a()) {
                    List<JavaToKotlinClassMap.PlatformMutabilityMapping> listM124713i = JavaToKotlinClassMap.f160894a.m124713i();
                    if (!(listM124713i instanceof Collection) || !listM124713i.isEmpty()) {
                        Iterator<T> it = listM124713i.iterator();
                        while (it.hasNext()) {
                            if (Intrinsics.m123810e(((JavaToKotlinClassMap.PlatformMutabilityMapping) it.next()).m124724d(), classIdM124718n)) {
                                return null;
                            }
                        }
                    }
                }
                String strM128922h = JvmClassName.m128922h(classIdM124718n);
                Intrinsics.checkNotNullExpressionValue(strM128922h, "internalNameByClassId(...)");
                return typeFactory.mo126396f(strM128922h);
            }
        }
        return null;
    }
}
