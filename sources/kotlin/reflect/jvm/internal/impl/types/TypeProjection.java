package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public interface TypeProjection extends TypeArgumentMarker {
    @NotNull
    /* renamed from: a */
    TypeProjection mo129574a(@NotNull KotlinTypeRefiner kotlinTypeRefiner);

    /* renamed from: b */
    boolean mo129575b();

    @NotNull
    /* renamed from: c */
    Variance mo129576c();

    @NotNull
    KotlinType getType();
}
