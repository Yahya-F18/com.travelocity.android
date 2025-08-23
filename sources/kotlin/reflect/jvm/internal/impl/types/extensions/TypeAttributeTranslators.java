package kotlin.reflect.jvm.internal.impl.types.extensions;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributeTranslator;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeAttributeTranslators.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class TypeAttributeTranslators {

    /* renamed from: a */
    @NotNull
    public final List<TypeAttributeTranslator> f164047a;

    /* JADX WARN: Multi-variable type inference failed */
    public TypeAttributeTranslators(@NotNull List<? extends TypeAttributeTranslator> translators) {
        Intrinsics.checkNotNullParameter(translators, "translators");
        this.f164047a = translators;
    }

    @NotNull
    /* renamed from: a */
    public final List<TypeAttributeTranslator> m129913a() {
        return this.f164047a;
    }
}
