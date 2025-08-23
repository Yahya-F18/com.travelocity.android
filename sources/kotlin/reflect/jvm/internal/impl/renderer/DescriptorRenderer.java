package kotlin.reflect.jvm.internal.impl.renderer;

import fv3.C28093a;
import fv3.C28094b;
import fv3.C28095c;
import fv3.C28096d;
import fv3.C28097e;
import fv3.C28098f;
import fv3.C28099g;
import fv3.C28100h;
import fv3.C28101i;
import fv3.C28102j;
import fv3.C28103k;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41081x;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.renderer.ClassifierNamePolicy;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import org.jetbrains.annotations.NotNull;

/* compiled from: DescriptorRenderer.kt */
/* loaded from: classes11.dex */
public abstract class DescriptorRenderer {

    /* renamed from: a */
    @NotNull
    public static final Companion f163152a;

    /* renamed from: b */
    @JvmField
    @NotNull
    public static final DescriptorRenderer f163153b;

    /* renamed from: c */
    @JvmField
    @NotNull
    public static final DescriptorRenderer f163154c;

    /* renamed from: d */
    @JvmField
    @NotNull
    public static final DescriptorRenderer f163155d;

    /* renamed from: e */
    @JvmField
    @NotNull
    public static final DescriptorRenderer f163156e;

    /* renamed from: f */
    @JvmField
    @NotNull
    public static final DescriptorRenderer f163157f;

    /* renamed from: g */
    @JvmField
    @NotNull
    public static final DescriptorRenderer f163158g;

    /* renamed from: h */
    @JvmField
    @NotNull
    public static final DescriptorRenderer f163159h;

    /* renamed from: i */
    @JvmField
    @NotNull
    public static final DescriptorRenderer f163160i;

    /* renamed from: j */
    @JvmField
    @NotNull
    public static final DescriptorRenderer f163161j;

    /* renamed from: k */
    @JvmField
    @NotNull
    public static final DescriptorRenderer f163162k;

    /* renamed from: l */
    @JvmField
    @NotNull
    public static final DescriptorRenderer f163163l;

    /* compiled from: DescriptorRenderer.kt */
    public static final class Companion {

        /* compiled from: DescriptorRenderer.kt */
        public /* synthetic */ class WhenMappings {

            /* renamed from: a */
            public static final /* synthetic */ int[] f163164a;

            static {
                int[] iArr = new int[ClassKind.values().length];
                try {
                    iArr[ClassKind.f160970e.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ClassKind.f160971f.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ClassKind.f160972g.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ClassKind.f160975j.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ClassKind.f160974i.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[ClassKind.f160973h.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f163164a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m128297a(@NotNull ClassifierDescriptorWithTypeParameters classifier) {
            Intrinsics.checkNotNullParameter(classifier, "classifier");
            if (classifier instanceof TypeAliasDescriptor) {
                return "typealias";
            }
            if (!(classifier instanceof ClassDescriptor)) {
                throw new AssertionError("Unexpected classifier: " + classifier);
            }
            ClassDescriptor classDescriptor = (ClassDescriptor) classifier;
            if (classDescriptor.mo124664n0()) {
                return "companion object";
            }
            switch (WhenMappings.f163164a[classDescriptor.mo124659h().ordinal()]) {
                case 1:
                    return "class";
                case 2:
                    return "interface";
                case 3:
                    return "enum class";
                case 4:
                    return "object";
                case 5:
                    return "annotation class";
                case 6:
                    return "enum entry";
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        @NotNull
        /* renamed from: b */
        public final DescriptorRenderer m128298b(@NotNull Function1<? super DescriptorRendererOptions, Unit> changeOptions) {
            Intrinsics.checkNotNullParameter(changeOptions, "changeOptions");
            DescriptorRendererOptionsImpl descriptorRendererOptionsImpl = new DescriptorRendererOptionsImpl();
            changeOptions.invoke(descriptorRendererOptionsImpl);
            descriptorRendererOptionsImpl.m128529s0();
            return new DescriptorRendererImpl(descriptorRendererOptionsImpl);
        }

        private Companion() {
        }
    }

    /* compiled from: DescriptorRenderer.kt */
    public interface ValueParametersHandler {

        /* compiled from: DescriptorRenderer.kt */
        public static final class DEFAULT implements ValueParametersHandler {

            /* renamed from: a */
            @NotNull
            public static final DEFAULT f163165a = new DEFAULT();

            private DEFAULT() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer.ValueParametersHandler
            /* renamed from: a */
            public void mo128299a(int i14, @NotNull StringBuilder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                builder.append("(");
            }

            @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer.ValueParametersHandler
            /* renamed from: b */
            public void mo128300b(int i14, @NotNull StringBuilder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                builder.append(")");
            }

            @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer.ValueParametersHandler
            /* renamed from: c */
            public void mo128301c(@NotNull ValueParameterDescriptor parameter, int i14, int i15, @NotNull StringBuilder builder) {
                Intrinsics.checkNotNullParameter(parameter, "parameter");
                Intrinsics.checkNotNullParameter(builder, "builder");
            }

            @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer.ValueParametersHandler
            /* renamed from: d */
            public void mo128302d(@NotNull ValueParameterDescriptor parameter, int i14, int i15, @NotNull StringBuilder builder) {
                Intrinsics.checkNotNullParameter(parameter, "parameter");
                Intrinsics.checkNotNullParameter(builder, "builder");
                if (i14 != i15 - 1) {
                    builder.append(", ");
                }
            }
        }

        /* renamed from: a */
        void mo128299a(int i14, @NotNull StringBuilder sb4);

        /* renamed from: b */
        void mo128300b(int i14, @NotNull StringBuilder sb4);

        /* renamed from: c */
        void mo128301c(@NotNull ValueParameterDescriptor valueParameterDescriptor, int i14, int i15, @NotNull StringBuilder sb4);

        /* renamed from: d */
        void mo128302d(@NotNull ValueParameterDescriptor valueParameterDescriptor, int i14, int i15, @NotNull StringBuilder sb4);
    }

    static {
        Companion companion = new Companion(null);
        f163152a = companion;
        f163153b = companion.m128298b(C28093a.f104182d);
        f163154c = companion.m128298b(C28095c.f104184d);
        f163155d = companion.m128298b(C28096d.f104185d);
        f163156e = companion.m128298b(C28097e.f104186d);
        f163157f = companion.m128298b(C28098f.f104187d);
        f163158g = companion.m128298b(C28099g.f104188d);
        f163159h = companion.m128298b(C28100h.f104189d);
        f163160i = companion.m128298b(C28101i.f104190d);
        f163161j = companion.m128298b(C28102j.f104191d);
        f163162k = companion.m128298b(C28103k.f104192d);
        f163163l = companion.m128298b(C28094b.f104183d);
    }

    /* renamed from: A */
    public static final Unit m128266A(DescriptorRendererOptions withOptions) {
        Intrinsics.checkNotNullParameter(withOptions, "$this$withOptions");
        withOptions.mo128406g(DescriptorRendererModifier.f163174g);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m128267B(DescriptorRendererOptions withOptions) {
        Intrinsics.checkNotNullParameter(withOptions, "$this$withOptions");
        withOptions.mo128436q(RenderingFormat.f163264e);
        withOptions.mo128406g(DescriptorRendererModifier.f163174g);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m128268C(DescriptorRendererOptions withOptions) {
        Intrinsics.checkNotNullParameter(withOptions, "$this$withOptions");
        withOptions.mo128427n(false);
        withOptions.mo128406g(C41081x.m123629e());
        withOptions.mo128443s(ClassifierNamePolicy.SHORT.f163150a);
        withOptions.mo128418k(true);
        withOptions.mo128388a(ParameterNameRenderingPolicy.f163255f);
        withOptions.mo128433p(true);
        withOptions.mo128446t(true);
        withOptions.mo128430o(true);
        withOptions.mo128424m(true);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m128269D(DescriptorRendererOptions withOptions) {
        Intrinsics.checkNotNullParameter(withOptions, "$this$withOptions");
        withOptions.mo128443s(ClassifierNamePolicy.SHORT.f163150a);
        withOptions.mo128388a(ParameterNameRenderingPolicy.f163254e);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m128270E(DescriptorRendererOptions withOptions) {
        Intrinsics.checkNotNullParameter(withOptions, "$this$withOptions");
        withOptions.mo128406g(C41081x.m123629e());
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static /* synthetic */ String m128282S(DescriptorRenderer descriptorRenderer, AnnotationDescriptor annotationDescriptor, AnnotationUseSiteTarget annotationUseSiteTarget, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: renderAnnotation");
        }
        if ((i14 & 2) != 0) {
            annotationUseSiteTarget = null;
        }
        return descriptorRenderer.mo128290R(annotationDescriptor, annotationUseSiteTarget);
    }

    /* renamed from: u */
    public static final Unit m128283u(DescriptorRendererOptions withOptions) {
        Intrinsics.checkNotNullParameter(withOptions, "$this$withOptions");
        withOptions.mo128427n(false);
        withOptions.mo128406g(C41081x.m123629e());
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m128284v(DescriptorRendererOptions withOptions) {
        Intrinsics.checkNotNullParameter(withOptions, "$this$withOptions");
        withOptions.mo128427n(false);
        withOptions.mo128406g(C41081x.m123629e());
        withOptions.mo128430o(true);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m128285w(DescriptorRendererOptions withOptions) {
        Intrinsics.checkNotNullParameter(withOptions, "$this$withOptions");
        withOptions.mo128427n(false);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m128286x(DescriptorRendererOptions withOptions) {
        Intrinsics.checkNotNullParameter(withOptions, "$this$withOptions");
        withOptions.mo128406g(C41081x.m123629e());
        withOptions.mo128443s(ClassifierNamePolicy.SHORT.f163150a);
        withOptions.mo128388a(ParameterNameRenderingPolicy.f163254e);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m128287y(DescriptorRendererOptions withOptions) {
        Intrinsics.checkNotNullParameter(withOptions, "$this$withOptions");
        withOptions.mo128412i(true);
        withOptions.mo128443s(ClassifierNamePolicy.FULLY_QUALIFIED.f163149a);
        withOptions.mo128406g(DescriptorRendererModifier.f163174g);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m128288z(DescriptorRendererOptions withOptions) {
        Intrinsics.checkNotNullParameter(withOptions, "$this$withOptions");
        withOptions.mo128406g(DescriptorRendererModifier.f163173f);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: Q */
    public abstract String mo128289Q(@NotNull DeclarationDescriptor declarationDescriptor);

    @NotNull
    /* renamed from: R */
    public abstract String mo128290R(@NotNull AnnotationDescriptor annotationDescriptor, AnnotationUseSiteTarget annotationUseSiteTarget);

    @NotNull
    /* renamed from: T */
    public abstract String mo128291T(@NotNull String str, @NotNull String str2, @NotNull KotlinBuiltIns kotlinBuiltIns);

    @NotNull
    /* renamed from: U */
    public abstract String mo128292U(@NotNull FqNameUnsafe fqNameUnsafe);

    @NotNull
    /* renamed from: V */
    public abstract String mo128293V(@NotNull Name name, boolean z14);

    @NotNull
    /* renamed from: W */
    public abstract String mo128294W(@NotNull KotlinType kotlinType);

    @NotNull
    /* renamed from: X */
    public abstract String mo128295X(@NotNull TypeProjection typeProjection);

    @NotNull
    /* renamed from: Y */
    public final DescriptorRenderer m128296Y(@NotNull Function1<? super DescriptorRendererOptions, Unit> changeOptions) {
        Intrinsics.checkNotNullParameter(changeOptions, "changeOptions");
        Intrinsics.m123813h(this, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl");
        DescriptorRendererOptionsImpl descriptorRendererOptionsImplM128531w = ((DescriptorRendererImpl) this).m128360M0().m128531w();
        changeOptions.invoke(descriptorRendererOptionsImplM128531w);
        descriptorRendererOptionsImplM128531w.m128529s0();
        return new DescriptorRendererImpl(descriptorRendererOptionsImplM128531w);
    }
}
