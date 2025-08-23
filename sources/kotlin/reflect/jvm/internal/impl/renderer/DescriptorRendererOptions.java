package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.Set;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;

/* compiled from: DescriptorRenderer.kt */
/* loaded from: classes11.dex */
public interface DescriptorRendererOptions {

    /* compiled from: DescriptorRenderer.kt */
    public static final class DefaultImpls {
        /* renamed from: a */
        public static boolean m128479a(@NotNull DescriptorRendererOptions descriptorRendererOptions) {
            return descriptorRendererOptions.mo128400e().m128261b();
        }

        /* renamed from: b */
        public static boolean m128480b(@NotNull DescriptorRendererOptions descriptorRendererOptions) {
            return descriptorRendererOptions.mo128400e().m128262i();
        }
    }

    /* renamed from: a */
    void mo128388a(@NotNull ParameterNameRenderingPolicy parameterNameRenderingPolicy);

    /* renamed from: b */
    boolean mo128391b();

    @NotNull
    /* renamed from: c */
    Set<FqName> mo128394c();

    /* renamed from: d */
    boolean mo128397d();

    @NotNull
    /* renamed from: e */
    AnnotationArgumentsRenderingPolicy mo128400e();

    /* renamed from: f */
    void mo128403f(@NotNull Set<FqName> set);

    /* renamed from: g */
    void mo128406g(@NotNull Set<? extends DescriptorRendererModifier> set);

    /* renamed from: h */
    void mo128409h(boolean z14);

    /* renamed from: i */
    void mo128412i(boolean z14);

    /* renamed from: j */
    boolean mo128415j();

    /* renamed from: k */
    void mo128418k(boolean z14);

    /* renamed from: l */
    boolean mo128421l();

    /* renamed from: m */
    void mo128424m(boolean z14);

    /* renamed from: n */
    void mo128427n(boolean z14);

    /* renamed from: o */
    void mo128430o(boolean z14);

    /* renamed from: p */
    void mo128433p(boolean z14);

    /* renamed from: q */
    void mo128436q(@NotNull RenderingFormat renderingFormat);

    /* renamed from: r */
    void mo128439r(@NotNull AnnotationArgumentsRenderingPolicy annotationArgumentsRenderingPolicy);

    /* renamed from: s */
    void mo128443s(@NotNull ClassifierNamePolicy classifierNamePolicy);

    /* renamed from: t */
    void mo128446t(boolean z14);
}
