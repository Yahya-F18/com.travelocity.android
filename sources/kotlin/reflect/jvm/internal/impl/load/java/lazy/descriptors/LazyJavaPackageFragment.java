package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PackageFragmentDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinderKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryPackageSourceElement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.PackagePartProvider;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.utils.DeserializationHelpersKt;
import org.jetbrains.annotations.NotNull;
import zu3.C88621t;
import zu3.C88622u;
import zu3.C88623v;

/* compiled from: LazyJavaPackageFragment.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class LazyJavaPackageFragment extends PackageFragmentDescriptorImpl {

    /* renamed from: r */
    public static final /* synthetic */ KProperty<Object>[] f161809r = {Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(LazyJavaPackageFragment.class), "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(LazyJavaPackageFragment.class), "partToFacade", "getPartToFacade()Ljava/util/HashMap;"))};

    /* renamed from: j */
    @NotNull
    public final JavaPackage f161810j;

    /* renamed from: k */
    @NotNull
    public final LazyJavaResolverContext f161811k;

    /* renamed from: l */
    @NotNull
    public final JvmMetadataVersion f161812l;

    /* renamed from: m */
    @NotNull
    public final NotNullLazyValue f161813m;

    /* renamed from: n */
    @NotNull
    public final JvmPackageScope f161814n;

    /* renamed from: o */
    @NotNull
    public final NotNullLazyValue<List<FqName>> f161815o;

    /* renamed from: p */
    @NotNull
    public final Annotations f161816p;

    /* renamed from: q */
    @NotNull
    public final NotNullLazyValue f161817q;

    /* compiled from: LazyJavaPackageFragment.kt */
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f161818a;

        static {
            int[] iArr = new int[KotlinClassHeader.Kind.values().length];
            try {
                iArr[KotlinClassHeader.Kind.f162069l.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KotlinClassHeader.Kind.f162066i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f161818a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaPackageFragment(@NotNull LazyJavaResolverContext outerContext, @NotNull JavaPackage jPackage) {
        super(outerContext.m125790d(), jPackage.mo125449e());
        Intrinsics.checkNotNullParameter(outerContext, "outerContext");
        Intrinsics.checkNotNullParameter(jPackage, "jPackage");
        this.f161810j = jPackage;
        LazyJavaResolverContext lazyJavaResolverContextM125744f = ContextKt.m125744f(outerContext, this, null, 0, 6, null);
        this.f161811k = lazyJavaResolverContextM125744f;
        this.f161812l = DeserializationHelpersKt.m130040a(outerContext.m125787a().m125753b().m126347f().m129066g());
        this.f161813m = lazyJavaResolverContextM125744f.m125791e().mo129359e(new C88621t(this));
        this.f161814n = new JvmPackageScope(lazyJavaResolverContextM125744f, jPackage, this);
        this.f161815o = lazyJavaResolverContextM125744f.m125791e().mo129355a(new C88622u(this), C41063f.m123527n());
        this.f161816p = lazyJavaResolverContextM125744f.m125787a().m125760i().m125580b() ? Annotations.f161070o0.m125012b() : LazyJavaAnnotationsKt.m125782a(lazyJavaResolverContextM125744f, jPackage);
        this.f161817q = lazyJavaResolverContextM125744f.m125791e().mo129359e(new C88623v(this));
    }

    /* renamed from: M0 */
    public static final Map m125930M0(LazyJavaPackageFragment lazyJavaPackageFragment) {
        PackagePartProvider packagePartProviderM125766o = lazyJavaPackageFragment.f161811k.m125787a().m125766o();
        String strM127853b = lazyJavaPackageFragment.mo124932e().m127853b();
        Intrinsics.checkNotNullExpressionValue(strM127853b, "asString(...)");
        List<String> listMo126423a = packagePartProviderM125766o.mo126423a(strM127853b);
        ArrayList arrayList = new ArrayList();
        for (String str : listMo126423a) {
            ClassId.Companion companion = ClassId.f162852d;
            FqName fqNameM128923e = JvmClassName.m128921d(str).m128923e();
            Intrinsics.checkNotNullExpressionValue(fqNameM128923e, "getFqNameForTopLevelClassMaybeWithDollars(...)");
            KotlinJvmBinaryClass kotlinJvmBinaryClassM126407b = KotlinClassFinderKt.m126407b(lazyJavaPackageFragment.f161811k.m125787a().m125761j(), companion.m127850c(fqNameM128923e), lazyJavaPackageFragment.f161812l);
            Pair pairM122991a = kotlinJvmBinaryClassM126407b != null ? TuplesKt.m122991a(str, kotlinJvmBinaryClassM126407b) : null;
            if (pairM122991a != null) {
                arrayList.add(pairM122991a);
            }
        }
        return C41077t.m123602v(arrayList);
    }

    /* renamed from: R0 */
    public static final HashMap m125931R0(LazyJavaPackageFragment lazyJavaPackageFragment) {
        HashMap map = new HashMap();
        for (Map.Entry<String, KotlinJvmBinaryClass> entry : lazyJavaPackageFragment.m125934O0().entrySet()) {
            String key = entry.getKey();
            KotlinJvmBinaryClass value = entry.getValue();
            JvmClassName jvmClassNameM128921d = JvmClassName.m128921d(key);
            Intrinsics.checkNotNullExpressionValue(jvmClassNameM128921d, "byInternalName(...)");
            KotlinClassHeader kotlinClassHeaderMo125322d = value.mo125322d();
            int i14 = WhenMappings.f161818a[kotlinClassHeaderMo125322d.m126454c().ordinal()];
            if (i14 == 1) {
                String strM126456e = kotlinClassHeaderMo125322d.m126456e();
                if (strM126456e != null) {
                    map.put(jvmClassNameM128921d, JvmClassName.m128921d(strM126456e));
                }
            } else if (i14 == 2) {
                map.put(jvmClassNameM128921d, jvmClassNameM128921d);
            }
        }
        return map;
    }

    /* renamed from: S0 */
    public static final List m125932S0(LazyJavaPackageFragment lazyJavaPackageFragment) {
        Collection<JavaPackage> collectionMo125450o = lazyJavaPackageFragment.f161810j.mo125450o();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(collectionMo125450o, 10));
        Iterator<T> it = collectionMo125450o.iterator();
        while (it.hasNext()) {
            arrayList.add(((JavaPackage) it.next()).mo125449e());
        }
        return arrayList;
    }

    /* renamed from: N0 */
    public final ClassDescriptor m125933N0(@NotNull JavaClass jClass) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        return this.f161814n.m125813i().m125942k0(jClass);
    }

    @NotNull
    /* renamed from: O0 */
    public final Map<String, KotlinJvmBinaryClass> m125934O0() {
        return (Map) StorageKt.m129397a(this.f161813m, this, f161809r[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor
    @NotNull
    /* renamed from: P0, reason: merged with bridge method [inline-methods] */
    public JvmPackageScope mo124789s() {
        return this.f161814n;
    }

    @NotNull
    /* renamed from: Q0 */
    public final List<FqName> m125936Q0() {
        return this.f161815o.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotatedImpl, kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    @NotNull
    public Annotations getAnnotations() {
        return this.f161816p;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.PackageFragmentDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorNonRootImpl, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource
    @NotNull
    /* renamed from: i */
    public SourceElement mo124660i() {
        return new KotlinJvmBinaryPackageSourceElement(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.PackageFragmentDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorImpl
    @NotNull
    public String toString() {
        return "Lazy Java package fragment: " + mo124932e() + " of module " + this.f161811k.m125787a().m125764m();
    }
}
