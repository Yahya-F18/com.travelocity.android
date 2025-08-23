package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.Set;
import kotlin.collections.C41081x;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;

/* compiled from: DescriptorRenderer.kt */
/* loaded from: classes11.dex */
public final class ExcludedTypeAnnotations {

    /* renamed from: a */
    @NotNull
    public static final ExcludedTypeAnnotations f163245a = new ExcludedTypeAnnotations();

    /* renamed from: b */
    @NotNull
    public static final Set<FqName> f163246b = C41081x.m123634j(new FqName("kotlin.internal.NoInfer"), new FqName("kotlin.internal.Exact"));

    private ExcludedTypeAnnotations() {
    }

    @NotNull
    /* renamed from: a */
    public final Set<FqName> m128534a() {
        return f163246b;
    }
}
