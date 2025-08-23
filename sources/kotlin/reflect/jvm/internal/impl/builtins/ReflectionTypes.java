package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.C41062e;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;
import org.jetbrains.annotations.NotNull;
import pu3.C61064e;

/* compiled from: ReflectionTypes.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class ReflectionTypes {

    /* renamed from: a */
    @NotNull
    public final NotFoundClasses f160690a;

    /* renamed from: b */
    @NotNull
    public final Lazy f160691b;

    /* renamed from: c */
    @NotNull
    public final C41140a f160692c;

    /* renamed from: d */
    @NotNull
    public final C41140a f160693d;

    /* renamed from: e */
    @NotNull
    public final C41140a f160694e;

    /* renamed from: f */
    @NotNull
    public final C41140a f160695f;

    /* renamed from: g */
    @NotNull
    public final C41140a f160696g;

    /* renamed from: h */
    @NotNull
    public final C41140a f160697h;

    /* renamed from: i */
    @NotNull
    public final C41140a f160698i;

    /* renamed from: j */
    @NotNull
    public final C41140a f160699j;

    /* renamed from: l */
    public static final /* synthetic */ KProperty<Object>[] f160689l = {Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(ReflectionTypes.class), "kClass", "getKClass()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(ReflectionTypes.class), "kProperty", "getKProperty()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(ReflectionTypes.class), "kProperty0", "getKProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(ReflectionTypes.class), "kProperty1", "getKProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(ReflectionTypes.class), "kProperty2", "getKProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(ReflectionTypes.class), "kMutableProperty0", "getKMutableProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(ReflectionTypes.class), "kMutableProperty1", "getKMutableProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(ReflectionTypes.class), "kMutableProperty2", "getKMutableProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;"))};

    /* renamed from: k */
    @NotNull
    public static final Companion f160688k = new Companion(null);

    /* compiled from: ReflectionTypes.kt */
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final KotlinType m124612a(@NotNull ModuleDescriptor module) {
            Intrinsics.checkNotNullParameter(module, "module");
            ClassDescriptor classDescriptorM124876b = FindClassInModuleKt.m124876b(module, StandardNames.FqNames.f160821w0);
            if (classDescriptorM124876b == null) {
                return null;
            }
            TypeAttributes typeAttributesM129618j = TypeAttributes.f163804e.m129618j();
            List<TypeParameterDescriptor> parameters = classDescriptorM124876b.mo124665o().getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
            Object objA1 = CollectionsKt.m123324a1(parameters);
            Intrinsics.checkNotNullExpressionValue(objA1, "single(...)");
            return KotlinTypeFactory.m129538h(typeAttributesM129618j, classDescriptorM124876b, C41062e.m123518e(new StarProjectionImpl((TypeParameterDescriptor) objA1)));
        }

        private Companion() {
        }
    }

    /* compiled from: ReflectionTypes.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.ReflectionTypes$a */
    public static final class C41140a {

        /* renamed from: a */
        public final int f160700a;

        public C41140a(int i14) {
            this.f160700a = i14;
        }

        @NotNull
        /* renamed from: a */
        public final ClassDescriptor m124613a(@NotNull ReflectionTypes types, @NotNull KProperty<?> property) {
            Intrinsics.checkNotNullParameter(types, "types");
            Intrinsics.checkNotNullParameter(property, "property");
            return types.m124609c(CapitalizeDecapitalizeKt.m130015a(property.getName()), this.f160700a);
        }
    }

    public ReflectionTypes(@NotNull ModuleDescriptor module, @NotNull NotFoundClasses notFoundClasses) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        this.f160690a = notFoundClasses;
        this.f160691b = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new C61064e(module));
        this.f160692c = new C41140a(1);
        this.f160693d = new C41140a(1);
        this.f160694e = new C41140a(1);
        this.f160695f = new C41140a(2);
        this.f160696g = new C41140a(3);
        this.f160697h = new C41140a(1);
        this.f160698i = new C41140a(2);
        this.f160699j = new C41140a(3);
    }

    /* renamed from: f */
    public static final MemberScope m124608f(ModuleDescriptor moduleDescriptor) {
        return moduleDescriptor.mo124914O(StandardNames.f160732x).mo124947s();
    }

    /* renamed from: c */
    public final ClassDescriptor m124609c(String str, int i14) {
        Name nameM127885m = Name.m127885m(str);
        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
        ClassifierDescriptor classifierDescriptorMo125812f = m124611e().mo125812f(nameM127885m, NoLookupLocation.f161472k);
        ClassDescriptor classDescriptor = classifierDescriptorMo125812f instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo125812f : null;
        return classDescriptor == null ? this.f160690a.m124926d(new ClassId(StandardNames.f160732x, nameM127885m), C41062e.m123518e(Integer.valueOf(i14))) : classDescriptor;
    }

    @NotNull
    /* renamed from: d */
    public final ClassDescriptor m124610d() {
        return this.f160692c.m124613a(this, f160689l[0]);
    }

    /* renamed from: e */
    public final MemberScope m124611e() {
        return (MemberScope) this.f160691b.getValue();
    }
}
