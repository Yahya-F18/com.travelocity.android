package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeSystemCommonBackendContext.kt */
/* loaded from: classes11.dex */
public interface TypeSystemCommonBackendContext extends TypeSystemContext {
    @NotNull
    /* renamed from: C */
    KotlinTypeMarker mo128697C(@NotNull TypeParameterMarker typeParameterMarker);

    /* renamed from: S */
    boolean mo128722S(@NotNull KotlinTypeMarker kotlinTypeMarker, @NotNull FqName fqName);

    @NotNull
    /* renamed from: U */
    KotlinTypeMarker mo128724U(@NotNull KotlinTypeMarker kotlinTypeMarker);

    /* renamed from: f0 */
    boolean mo128741f0(@NotNull TypeConstructorMarker typeConstructorMarker);

    /* renamed from: h */
    boolean mo128744h(@NotNull TypeConstructorMarker typeConstructorMarker);

    /* renamed from: j0 */
    PrimitiveType mo128749j0(@NotNull TypeConstructorMarker typeConstructorMarker);

    /* renamed from: p0 */
    PrimitiveType mo128761p0(@NotNull TypeConstructorMarker typeConstructorMarker);

    /* renamed from: w0 */
    FqNameUnsafe mo128775w0(@NotNull TypeConstructorMarker typeConstructorMarker);

    /* renamed from: z0 */
    KotlinTypeMarker mo128781z0(@NotNull KotlinTypeMarker kotlinTypeMarker);
}
