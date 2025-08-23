package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMapper;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.java.components.DescriptorResolverUtils;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.PossiblyExternalAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElement;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationAsAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassObjectAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaEnumValueAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaLiteralAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValueFactory;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.NullValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import org.jetbrains.annotations.NotNull;
import zu3.C88591c;
import zu3.C88593d;
import zu3.C88595e;

/* compiled from: LazyJavaAnnotationDescriptor.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class LazyJavaAnnotationDescriptor implements PossiblyExternalAnnotationDescriptor {

    /* renamed from: i */
    public static final /* synthetic */ KProperty<Object>[] f161772i = {Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(LazyJavaAnnotationDescriptor.class), "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(LazyJavaAnnotationDescriptor.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(LazyJavaAnnotationDescriptor.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};

    /* renamed from: a */
    @NotNull
    public final LazyJavaResolverContext f161773a;

    /* renamed from: b */
    @NotNull
    public final JavaAnnotation f161774b;

    /* renamed from: c */
    @NotNull
    public final NullableLazyValue f161775c;

    /* renamed from: d */
    @NotNull
    public final NotNullLazyValue f161776d;

    /* renamed from: e */
    @NotNull
    public final JavaSourceElement f161777e;

    /* renamed from: f */
    @NotNull
    public final NotNullLazyValue f161778f;

    /* renamed from: g */
    public final boolean f161779g;

    /* renamed from: h */
    public final boolean f161780h;

    public LazyJavaAnnotationDescriptor(@NotNull LazyJavaResolverContext c14, @NotNull JavaAnnotation javaAnnotation, boolean z14) {
        Intrinsics.checkNotNullParameter(c14, "c");
        Intrinsics.checkNotNullParameter(javaAnnotation, "javaAnnotation");
        this.f161773a = c14;
        this.f161774b = javaAnnotation;
        this.f161775c = c14.m125791e().mo129361g(new C88591c(this));
        this.f161776d = c14.m125791e().mo129359e(new C88593d(this));
        this.f161777e = c14.m125787a().m125771t().mo125339a(javaAnnotation);
        this.f161778f = c14.m125791e().mo129359e(new C88595e(this));
        this.f161779g = javaAnnotation.mo125378b();
        this.f161780h = javaAnnotation.mo125379x() || z14;
    }

    /* renamed from: g */
    public static final Map m125819g(LazyJavaAnnotationDescriptor lazyJavaAnnotationDescriptor) {
        Collection<JavaAnnotationArgument> arguments = lazyJavaAnnotationDescriptor.f161774b.getArguments();
        ArrayList arrayList = new ArrayList();
        for (JavaAnnotationArgument javaAnnotationArgument : arguments) {
            Name name = javaAnnotationArgument.getName();
            if (name == null) {
                name = JvmAnnotationNames.f161572c;
            }
            ConstantValue<?> constantValueM125826n = lazyJavaAnnotationDescriptor.m125826n(javaAnnotationArgument);
            Pair pairM122991a = constantValueM125826n != null ? TuplesKt.m122991a(name, constantValueM125826n) : null;
            if (pairM122991a != null) {
                arrayList.add(pairM122991a);
            }
        }
        return C41077t.m123602v(arrayList);
    }

    /* renamed from: j */
    public static final FqName m125820j(LazyJavaAnnotationDescriptor lazyJavaAnnotationDescriptor) {
        ClassId classIdMo125377a = lazyJavaAnnotationDescriptor.f161774b.mo125377a();
        if (classIdMo125377a != null) {
            return classIdMo125377a.m127839a();
        }
        return null;
    }

    /* renamed from: s */
    public static final SimpleType m125821s(LazyJavaAnnotationDescriptor lazyJavaAnnotationDescriptor) {
        FqName fqNameMo30115e = lazyJavaAnnotationDescriptor.mo30115e();
        if (fqNameMo30115e == null) {
            return ErrorUtils.m129899d(ErrorTypeKind.f164006c1, lazyJavaAnnotationDescriptor.f161774b.toString());
        }
        ClassDescriptor classDescriptorM124725f = JavaToKotlinClassMapper.m124725f(JavaToKotlinClassMapper.f160914a, fqNameMo30115e, lazyJavaAnnotationDescriptor.f161773a.m125790d().mo124917q(), null, 4, null);
        if (classDescriptorM124725f == null) {
            JavaClass javaClassMo125374G = lazyJavaAnnotationDescriptor.f161774b.mo125374G();
            classDescriptorM124725f = javaClassMo125374G != null ? lazyJavaAnnotationDescriptor.f161773a.m125787a().m125765n().mo125797a(javaClassMo125374G) : null;
            if (classDescriptorM124725f == null) {
                classDescriptorM124725f = lazyJavaAnnotationDescriptor.m125822h(fqNameMo30115e);
            }
        }
        return classDescriptorM124725f.mo124825t();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    @NotNull
    /* renamed from: a */
    public Map<Name, ConstantValue<?>> mo30113a() {
        return (Map) StorageKt.m129397a(this.f161778f, this, f161772i[2]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.descriptors.PossiblyExternalAnnotationDescriptor
    /* renamed from: b */
    public boolean mo125685b() {
        return this.f161779g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    /* renamed from: e */
    public FqName mo30115e() {
        return (FqName) StorageKt.m129398b(this.f161775c, this, f161772i[0]);
    }

    /* renamed from: h */
    public final ClassDescriptor m125822h(FqName fqName) {
        return FindClassInModuleKt.m124878d(this.f161773a.m125790d(), ClassId.f162852d.m127850c(fqName), this.f161773a.m125787a().m125753b().m126347f().m129077r());
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    @NotNull
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public JavaSourceElement mo30116i() {
        return this.f161777e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    @NotNull
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public SimpleType getType() {
        return (SimpleType) StorageKt.m129397a(this.f161776d, this, f161772i[1]);
    }

    /* renamed from: m */
    public final boolean m125825m() {
        return this.f161780h;
    }

    /* renamed from: n */
    public final ConstantValue<?> m125826n(JavaAnnotationArgument javaAnnotationArgument) {
        if (javaAnnotationArgument instanceof JavaLiteralAnnotationArgument) {
            return ConstantValueFactory.m128822f(ConstantValueFactory.f163323a, ((JavaLiteralAnnotationArgument) javaAnnotationArgument).getValue(), null, 2, null);
        }
        if (javaAnnotationArgument instanceof JavaEnumValueAnnotationArgument) {
            JavaEnumValueAnnotationArgument javaEnumValueAnnotationArgument = (JavaEnumValueAnnotationArgument) javaAnnotationArgument;
            return m125829q(javaEnumValueAnnotationArgument.mo125434d(), javaEnumValueAnnotationArgument.mo125435e());
        }
        if (!(javaAnnotationArgument instanceof JavaArrayAnnotationArgument)) {
            if (javaAnnotationArgument instanceof JavaAnnotationAsAnnotationArgument) {
                return m125827o(((JavaAnnotationAsAnnotationArgument) javaAnnotationArgument).mo125381a());
            }
            if (javaAnnotationArgument instanceof JavaClassObjectAnnotationArgument) {
                return m125830r(((JavaClassObjectAnnotationArgument) javaAnnotationArgument).mo125425c());
            }
            return null;
        }
        JavaArrayAnnotationArgument javaArrayAnnotationArgument = (JavaArrayAnnotationArgument) javaAnnotationArgument;
        Name name = javaArrayAnnotationArgument.getName();
        if (name == null) {
            name = JvmAnnotationNames.f161572c;
        }
        Intrinsics.m123812g(name);
        return m125828p(name, javaArrayAnnotationArgument.mo125385b());
    }

    /* renamed from: o */
    public final ConstantValue<?> m125827o(JavaAnnotation javaAnnotation) {
        return new AnnotationValue(new LazyJavaAnnotationDescriptor(this.f161773a, javaAnnotation, false, 4, null));
    }

    /* renamed from: p */
    public final ConstantValue<?> m125828p(Name name, List<? extends JavaAnnotationArgument> list) {
        KotlinType kotlinTypeM124577l;
        if (KotlinTypeKt.m129553a(getType())) {
            return null;
        }
        ClassDescriptor classDescriptorM128882l = DescriptorUtilsKt.m128882l(this);
        Intrinsics.m123812g(classDescriptorM128882l);
        ValueParameterDescriptor valueParameterDescriptorM125675b = DescriptorResolverUtils.m125675b(name, classDescriptorM128882l);
        if (valueParameterDescriptorM125675b == null || (kotlinTypeM124577l = valueParameterDescriptorM125675b.getType()) == null) {
            kotlinTypeM124577l = this.f161773a.m125787a().m125764m().mo124917q().m124577l(Variance.f163859h, ErrorUtils.m129899d(ErrorTypeKind.f164005b1, new String[0]));
            Intrinsics.checkNotNullExpressionValue(kotlinTypeM124577l, "getArrayType(...)");
        }
        List<? extends JavaAnnotationArgument> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            ConstantValue<?> constantValueM125826n = m125826n((JavaAnnotationArgument) it.next());
            if (constantValueM125826n == null) {
                constantValueM125826n = new NullValue();
            }
            arrayList.add(constantValueM125826n);
        }
        return ConstantValueFactory.f163323a.m128824c(arrayList, kotlinTypeM124577l);
    }

    /* renamed from: q */
    public final ConstantValue<?> m125829q(ClassId classId, Name name) {
        if (classId == null || name == null) {
            return null;
        }
        return new EnumValue(classId, name);
    }

    /* renamed from: r */
    public final ConstantValue<?> m125830r(JavaType javaType) {
        return KClassValue.f163342b.m128851a(this.f161773a.m125793g().m126047p(javaType, JavaTypeAttributesKt.m126030b(TypeUsage.f163851e, false, false, null, 7, null)));
    }

    @NotNull
    public String toString() {
        return DescriptorRenderer.m128282S(DescriptorRenderer.f163159h, this, null, 2, null);
    }

    public /* synthetic */ LazyJavaAnnotationDescriptor(LazyJavaResolverContext lazyJavaResolverContext, JavaAnnotation javaAnnotation, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(lazyJavaResolverContext, javaAnnotation, (i14 & 4) != 0 ? false : z14);
    }
}
