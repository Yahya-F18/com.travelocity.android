package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import org.jetbrains.annotations.NotNull;

/* compiled from: typeParameterUtils.kt */
/* loaded from: classes11.dex */
public final class PossiblyInnerType {

    /* renamed from: a */
    @NotNull
    public final ClassifierDescriptorWithTypeParameters f161023a;

    /* renamed from: b */
    @NotNull
    public final List<TypeProjection> f161024b;

    /* renamed from: c */
    public final PossiblyInnerType f161025c;

    /* JADX WARN: Multi-variable type inference failed */
    public PossiblyInnerType(@NotNull ClassifierDescriptorWithTypeParameters classifierDescriptor, @NotNull List<? extends TypeProjection> arguments, PossiblyInnerType possiblyInnerType) {
        Intrinsics.checkNotNullParameter(classifierDescriptor, "classifierDescriptor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.f161023a = classifierDescriptor;
        this.f161024b = arguments;
        this.f161025c = possiblyInnerType;
    }

    @NotNull
    /* renamed from: a */
    public final List<TypeProjection> m124948a() {
        return this.f161024b;
    }

    @NotNull
    /* renamed from: b */
    public final ClassifierDescriptorWithTypeParameters m124949b() {
        return this.f161023a;
    }

    /* renamed from: c */
    public final PossiblyInnerType m124950c() {
        return this.f161025c;
    }
}
