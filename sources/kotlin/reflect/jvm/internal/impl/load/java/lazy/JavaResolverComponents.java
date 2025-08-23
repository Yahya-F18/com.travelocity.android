package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.ReflectionTypes;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationTypeQualifierResolver;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassesTracker;
import kotlin.reflect.jvm.internal.impl.load.java.JavaModuleAnnotationsProvider;
import kotlin.reflect.jvm.internal.impl.load.java.JavaTypeEnhancementState;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaPropertyInitializerEvaluator;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import kotlin.reflect.jvm.internal.impl.load.java.components.SignaturePropagator;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElementFactory;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializedDescriptorResolver;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder;
import kotlin.reflect.jvm.internal.impl.load.kotlin.PackagePartProvider;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider;
import kotlin.reflect.jvm.internal.impl.resolve.sam.SamConversionResolver;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeChecker;
import org.jetbrains.annotations.NotNull;

/* compiled from: context.kt */
/* loaded from: classes11.dex */
public final class JavaResolverComponents {

    /* renamed from: a */
    @NotNull
    public final StorageManager f161716a;

    /* renamed from: b */
    @NotNull
    public final JavaClassFinder f161717b;

    /* renamed from: c */
    @NotNull
    public final KotlinClassFinder f161718c;

    /* renamed from: d */
    @NotNull
    public final DeserializedDescriptorResolver f161719d;

    /* renamed from: e */
    @NotNull
    public final SignaturePropagator f161720e;

    /* renamed from: f */
    @NotNull
    public final ErrorReporter f161721f;

    /* renamed from: g */
    @NotNull
    public final JavaResolverCache f161722g;

    /* renamed from: h */
    @NotNull
    public final JavaPropertyInitializerEvaluator f161723h;

    /* renamed from: i */
    @NotNull
    public final SamConversionResolver f161724i;

    /* renamed from: j */
    @NotNull
    public final JavaSourceElementFactory f161725j;

    /* renamed from: k */
    @NotNull
    public final ModuleClassResolver f161726k;

    /* renamed from: l */
    @NotNull
    public final PackagePartProvider f161727l;

    /* renamed from: m */
    @NotNull
    public final SupertypeLoopChecker f161728m;

    /* renamed from: n */
    @NotNull
    public final LookupTracker f161729n;

    /* renamed from: o */
    @NotNull
    public final ModuleDescriptor f161730o;

    /* renamed from: p */
    @NotNull
    public final ReflectionTypes f161731p;

    /* renamed from: q */
    @NotNull
    public final AnnotationTypeQualifierResolver f161732q;

    /* renamed from: r */
    @NotNull
    public final SignatureEnhancement f161733r;

    /* renamed from: s */
    @NotNull
    public final JavaClassesTracker f161734s;

    /* renamed from: t */
    @NotNull
    public final JavaResolverSettings f161735t;

    /* renamed from: u */
    @NotNull
    public final NewKotlinTypeChecker f161736u;

    /* renamed from: v */
    @NotNull
    public final JavaTypeEnhancementState f161737v;

    /* renamed from: w */
    @NotNull
    public final JavaModuleAnnotationsProvider f161738w;

    /* renamed from: x */
    @NotNull
    public final SyntheticJavaPartsProvider f161739x;

    public JavaResolverComponents(@NotNull StorageManager storageManager, @NotNull JavaClassFinder finder, @NotNull KotlinClassFinder kotlinClassFinder, @NotNull DeserializedDescriptorResolver deserializedDescriptorResolver, @NotNull SignaturePropagator signaturePropagator, @NotNull ErrorReporter errorReporter, @NotNull JavaResolverCache javaResolverCache, @NotNull JavaPropertyInitializerEvaluator javaPropertyInitializerEvaluator, @NotNull SamConversionResolver samConversionResolver, @NotNull JavaSourceElementFactory sourceElementFactory, @NotNull ModuleClassResolver moduleClassResolver, @NotNull PackagePartProvider packagePartProvider, @NotNull SupertypeLoopChecker supertypeLoopChecker, @NotNull LookupTracker lookupTracker, @NotNull ModuleDescriptor module, @NotNull ReflectionTypes reflectionTypes, @NotNull AnnotationTypeQualifierResolver annotationTypeQualifierResolver, @NotNull SignatureEnhancement signatureEnhancement, @NotNull JavaClassesTracker javaClassesTracker, @NotNull JavaResolverSettings settings, @NotNull NewKotlinTypeChecker kotlinTypeChecker, @NotNull JavaTypeEnhancementState javaTypeEnhancementState, @NotNull JavaModuleAnnotationsProvider javaModuleResolver, @NotNull SyntheticJavaPartsProvider syntheticPartsProvider) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(finder, "finder");
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
        Intrinsics.checkNotNullParameter(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        Intrinsics.checkNotNullParameter(signaturePropagator, "signaturePropagator");
        Intrinsics.checkNotNullParameter(errorReporter, "errorReporter");
        Intrinsics.checkNotNullParameter(javaResolverCache, "javaResolverCache");
        Intrinsics.checkNotNullParameter(javaPropertyInitializerEvaluator, "javaPropertyInitializerEvaluator");
        Intrinsics.checkNotNullParameter(samConversionResolver, "samConversionResolver");
        Intrinsics.checkNotNullParameter(sourceElementFactory, "sourceElementFactory");
        Intrinsics.checkNotNullParameter(moduleClassResolver, "moduleClassResolver");
        Intrinsics.checkNotNullParameter(packagePartProvider, "packagePartProvider");
        Intrinsics.checkNotNullParameter(supertypeLoopChecker, "supertypeLoopChecker");
        Intrinsics.checkNotNullParameter(lookupTracker, "lookupTracker");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(reflectionTypes, "reflectionTypes");
        Intrinsics.checkNotNullParameter(annotationTypeQualifierResolver, "annotationTypeQualifierResolver");
        Intrinsics.checkNotNullParameter(signatureEnhancement, "signatureEnhancement");
        Intrinsics.checkNotNullParameter(javaClassesTracker, "javaClassesTracker");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(kotlinTypeChecker, "kotlinTypeChecker");
        Intrinsics.checkNotNullParameter(javaTypeEnhancementState, "javaTypeEnhancementState");
        Intrinsics.checkNotNullParameter(javaModuleResolver, "javaModuleResolver");
        Intrinsics.checkNotNullParameter(syntheticPartsProvider, "syntheticPartsProvider");
        this.f161716a = storageManager;
        this.f161717b = finder;
        this.f161718c = kotlinClassFinder;
        this.f161719d = deserializedDescriptorResolver;
        this.f161720e = signaturePropagator;
        this.f161721f = errorReporter;
        this.f161722g = javaResolverCache;
        this.f161723h = javaPropertyInitializerEvaluator;
        this.f161724i = samConversionResolver;
        this.f161725j = sourceElementFactory;
        this.f161726k = moduleClassResolver;
        this.f161727l = packagePartProvider;
        this.f161728m = supertypeLoopChecker;
        this.f161729n = lookupTracker;
        this.f161730o = module;
        this.f161731p = reflectionTypes;
        this.f161732q = annotationTypeQualifierResolver;
        this.f161733r = signatureEnhancement;
        this.f161734s = javaClassesTracker;
        this.f161735t = settings;
        this.f161736u = kotlinTypeChecker;
        this.f161737v = javaTypeEnhancementState;
        this.f161738w = javaModuleResolver;
        this.f161739x = syntheticPartsProvider;
    }

    @NotNull
    /* renamed from: a */
    public final AnnotationTypeQualifierResolver m125752a() {
        return this.f161732q;
    }

    @NotNull
    /* renamed from: b */
    public final DeserializedDescriptorResolver m125753b() {
        return this.f161719d;
    }

    @NotNull
    /* renamed from: c */
    public final ErrorReporter m125754c() {
        return this.f161721f;
    }

    @NotNull
    /* renamed from: d */
    public final JavaClassFinder m125755d() {
        return this.f161717b;
    }

    @NotNull
    /* renamed from: e */
    public final JavaClassesTracker m125756e() {
        return this.f161734s;
    }

    @NotNull
    /* renamed from: f */
    public final JavaModuleAnnotationsProvider m125757f() {
        return this.f161738w;
    }

    @NotNull
    /* renamed from: g */
    public final JavaPropertyInitializerEvaluator m125758g() {
        return this.f161723h;
    }

    @NotNull
    /* renamed from: h */
    public final JavaResolverCache m125759h() {
        return this.f161722g;
    }

    @NotNull
    /* renamed from: i */
    public final JavaTypeEnhancementState m125760i() {
        return this.f161737v;
    }

    @NotNull
    /* renamed from: j */
    public final KotlinClassFinder m125761j() {
        return this.f161718c;
    }

    @NotNull
    /* renamed from: k */
    public final NewKotlinTypeChecker m125762k() {
        return this.f161736u;
    }

    @NotNull
    /* renamed from: l */
    public final LookupTracker m125763l() {
        return this.f161729n;
    }

    @NotNull
    /* renamed from: m */
    public final ModuleDescriptor m125764m() {
        return this.f161730o;
    }

    @NotNull
    /* renamed from: n */
    public final ModuleClassResolver m125765n() {
        return this.f161726k;
    }

    @NotNull
    /* renamed from: o */
    public final PackagePartProvider m125766o() {
        return this.f161727l;
    }

    @NotNull
    /* renamed from: p */
    public final ReflectionTypes m125767p() {
        return this.f161731p;
    }

    @NotNull
    /* renamed from: q */
    public final JavaResolverSettings m125768q() {
        return this.f161735t;
    }

    @NotNull
    /* renamed from: r */
    public final SignatureEnhancement m125769r() {
        return this.f161733r;
    }

    @NotNull
    /* renamed from: s */
    public final SignaturePropagator m125770s() {
        return this.f161720e;
    }

    @NotNull
    /* renamed from: t */
    public final JavaSourceElementFactory m125771t() {
        return this.f161725j;
    }

    @NotNull
    /* renamed from: u */
    public final StorageManager m125772u() {
        return this.f161716a;
    }

    @NotNull
    /* renamed from: v */
    public final SupertypeLoopChecker m125773v() {
        return this.f161728m;
    }

    @NotNull
    /* renamed from: w */
    public final SyntheticJavaPartsProvider m125774w() {
        return this.f161739x;
    }

    @NotNull
    /* renamed from: x */
    public final JavaResolverComponents m125775x(@NotNull JavaResolverCache javaResolverCache) {
        Intrinsics.checkNotNullParameter(javaResolverCache, "javaResolverCache");
        return new JavaResolverComponents(this.f161716a, this.f161717b, this.f161718c, this.f161719d, this.f161720e, this.f161721f, javaResolverCache, this.f161723h, this.f161724i, this.f161725j, this.f161726k, this.f161727l, this.f161728m, this.f161729n, this.f161730o, this.f161731p, this.f161732q, this.f161733r, this.f161734s, this.f161735t, this.f161736u, this.f161737v, this.f161738w, null, 8388608, null);
    }

    public /* synthetic */ JavaResolverComponents(StorageManager storageManager, JavaClassFinder javaClassFinder, KotlinClassFinder kotlinClassFinder, DeserializedDescriptorResolver deserializedDescriptorResolver, SignaturePropagator signaturePropagator, ErrorReporter errorReporter, JavaResolverCache javaResolverCache, JavaPropertyInitializerEvaluator javaPropertyInitializerEvaluator, SamConversionResolver samConversionResolver, JavaSourceElementFactory javaSourceElementFactory, ModuleClassResolver moduleClassResolver, PackagePartProvider packagePartProvider, SupertypeLoopChecker supertypeLoopChecker, LookupTracker lookupTracker, ModuleDescriptor moduleDescriptor, ReflectionTypes reflectionTypes, AnnotationTypeQualifierResolver annotationTypeQualifierResolver, SignatureEnhancement signatureEnhancement, JavaClassesTracker javaClassesTracker, JavaResolverSettings javaResolverSettings, NewKotlinTypeChecker newKotlinTypeChecker, JavaTypeEnhancementState javaTypeEnhancementState, JavaModuleAnnotationsProvider javaModuleAnnotationsProvider, SyntheticJavaPartsProvider syntheticJavaPartsProvider, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(storageManager, javaClassFinder, kotlinClassFinder, deserializedDescriptorResolver, signaturePropagator, errorReporter, javaResolverCache, javaPropertyInitializerEvaluator, samConversionResolver, javaSourceElementFactory, moduleClassResolver, packagePartProvider, supertypeLoopChecker, lookupTracker, moduleDescriptor, reflectionTypes, annotationTypeQualifierResolver, signatureEnhancement, javaClassesTracker, javaResolverSettings, newKotlinTypeChecker, javaTypeEnhancementState, javaModuleAnnotationsProvider, (i14 & 8388608) != 0 ? SyntheticJavaPartsProvider.f163379a.m128933a() : syntheticJavaPartsProvider);
    }
}
