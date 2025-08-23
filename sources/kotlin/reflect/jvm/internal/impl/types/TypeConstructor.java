package kotlin.reflect.jvm.internal.impl.types;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public interface TypeConstructor extends TypeConstructorMarker {
    @NotNull
    /* renamed from: a */
    TypeConstructor mo125051a(@NotNull KotlinTypeRefiner kotlinTypeRefiner);

    /* renamed from: c */
    ClassifierDescriptor mo124677c();

    /* renamed from: d */
    boolean mo124678d();

    @NotNull
    /* renamed from: f */
    Collection<KotlinType> mo125053f();

    @NotNull
    List<TypeParameterDescriptor> getParameters();

    @NotNull
    /* renamed from: q */
    KotlinBuiltIns mo125054q();
}
