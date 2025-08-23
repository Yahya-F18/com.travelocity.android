package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.sam.SamConversionResolver;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.EnumEntriesDeserializationSupport;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.DefaultTypeAttributeTranslator;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributeTranslator;
import kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeChecker;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: context.kt */
/* loaded from: classes11.dex */
public final class DeserializationComponents {

    /* renamed from: a */
    @NotNull
    public final StorageManager f163498a;

    /* renamed from: b */
    @NotNull
    public final ModuleDescriptor f163499b;

    /* renamed from: c */
    @NotNull
    public final DeserializationConfiguration f163500c;

    /* renamed from: d */
    @NotNull
    public final ClassDataFinder f163501d;

    /* renamed from: e */
    @NotNull
    public final AnnotationAndConstantLoader<AnnotationDescriptor, ConstantValue<?>> f163502e;

    /* renamed from: f */
    @NotNull
    public final PackageFragmentProvider f163503f;

    /* renamed from: g */
    @NotNull
    public final LocalClassifierTypeSettings f163504g;

    /* renamed from: h */
    @NotNull
    public final ErrorReporter f163505h;

    /* renamed from: i */
    @NotNull
    public final LookupTracker f163506i;

    /* renamed from: j */
    @NotNull
    public final FlexibleTypeDeserializer f163507j;

    /* renamed from: k */
    @NotNull
    public final Iterable<ClassDescriptorFactory> f163508k;

    /* renamed from: l */
    @NotNull
    public final NotFoundClasses f163509l;

    /* renamed from: m */
    @NotNull
    public final ContractDeserializer f163510m;

    /* renamed from: n */
    @NotNull
    public final AdditionalClassPartsProvider f163511n;

    /* renamed from: o */
    @NotNull
    public final PlatformDependentDeclarationFilter f163512o;

    /* renamed from: p */
    @NotNull
    public final ExtensionRegistryLite f163513p;

    /* renamed from: q */
    @NotNull
    public final NewKotlinTypeChecker f163514q;

    /* renamed from: r */
    @NotNull
    public final SamConversionResolver f163515r;

    /* renamed from: s */
    @NotNull
    public final List<TypeAttributeTranslator> f163516s;

    /* renamed from: t */
    @NotNull
    public final EnumEntriesDeserializationSupport f163517t;

    /* renamed from: u */
    @NotNull
    public final ClassDeserializer f163518u;

    /* JADX WARN: Multi-variable type inference failed */
    public DeserializationComponents(@NotNull StorageManager storageManager, @NotNull ModuleDescriptor moduleDescriptor, @NotNull DeserializationConfiguration configuration, @NotNull ClassDataFinder classDataFinder, @NotNull AnnotationAndConstantLoader<? extends AnnotationDescriptor, ? extends ConstantValue<?>> annotationAndConstantLoader, @NotNull PackageFragmentProvider packageFragmentProvider, @NotNull LocalClassifierTypeSettings localClassifierTypeSettings, @NotNull ErrorReporter errorReporter, @NotNull LookupTracker lookupTracker, @NotNull FlexibleTypeDeserializer flexibleTypeDeserializer, @NotNull Iterable<? extends ClassDescriptorFactory> fictitiousClassDescriptorFactories, @NotNull NotFoundClasses notFoundClasses, @NotNull ContractDeserializer contractDeserializer, @NotNull AdditionalClassPartsProvider additionalClassPartsProvider, @NotNull PlatformDependentDeclarationFilter platformDependentDeclarationFilter, @NotNull ExtensionRegistryLite extensionRegistryLite, @NotNull NewKotlinTypeChecker kotlinTypeChecker, @NotNull SamConversionResolver samConversionResolver, @NotNull List<? extends TypeAttributeTranslator> typeAttributeTranslators, @NotNull EnumEntriesDeserializationSupport enumEntriesDeserializationSupport) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(classDataFinder, "classDataFinder");
        Intrinsics.checkNotNullParameter(annotationAndConstantLoader, "annotationAndConstantLoader");
        Intrinsics.checkNotNullParameter(packageFragmentProvider, "packageFragmentProvider");
        Intrinsics.checkNotNullParameter(localClassifierTypeSettings, "localClassifierTypeSettings");
        Intrinsics.checkNotNullParameter(errorReporter, "errorReporter");
        Intrinsics.checkNotNullParameter(lookupTracker, "lookupTracker");
        Intrinsics.checkNotNullParameter(flexibleTypeDeserializer, "flexibleTypeDeserializer");
        Intrinsics.checkNotNullParameter(fictitiousClassDescriptorFactories, "fictitiousClassDescriptorFactories");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        Intrinsics.checkNotNullParameter(contractDeserializer, "contractDeserializer");
        Intrinsics.checkNotNullParameter(additionalClassPartsProvider, "additionalClassPartsProvider");
        Intrinsics.checkNotNullParameter(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        Intrinsics.checkNotNullParameter(extensionRegistryLite, "extensionRegistryLite");
        Intrinsics.checkNotNullParameter(kotlinTypeChecker, "kotlinTypeChecker");
        Intrinsics.checkNotNullParameter(samConversionResolver, "samConversionResolver");
        Intrinsics.checkNotNullParameter(typeAttributeTranslators, "typeAttributeTranslators");
        Intrinsics.checkNotNullParameter(enumEntriesDeserializationSupport, "enumEntriesDeserializationSupport");
        this.f163498a = storageManager;
        this.f163499b = moduleDescriptor;
        this.f163500c = configuration;
        this.f163501d = classDataFinder;
        this.f163502e = annotationAndConstantLoader;
        this.f163503f = packageFragmentProvider;
        this.f163504g = localClassifierTypeSettings;
        this.f163505h = errorReporter;
        this.f163506i = lookupTracker;
        this.f163507j = flexibleTypeDeserializer;
        this.f163508k = fictitiousClassDescriptorFactories;
        this.f163509l = notFoundClasses;
        this.f163510m = contractDeserializer;
        this.f163511n = additionalClassPartsProvider;
        this.f163512o = platformDependentDeclarationFilter;
        this.f163513p = extensionRegistryLite;
        this.f163514q = kotlinTypeChecker;
        this.f163515r = samConversionResolver;
        this.f163516s = typeAttributeTranslators;
        this.f163517t = enumEntriesDeserializationSupport;
        this.f163518u = new ClassDeserializer(this);
    }

    @NotNull
    /* renamed from: a */
    public final DeserializationContext m129060a(@NotNull PackageFragmentDescriptor descriptor, @NotNull NameResolver nameResolver, @NotNull TypeTable typeTable, @NotNull VersionRequirementTable versionRequirementTable, @NotNull BinaryVersion metadataVersion, DeserializedContainerSource deserializedContainerSource) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(versionRequirementTable, "versionRequirementTable");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        return new DeserializationContext(this, nameResolver, descriptor, typeTable, versionRequirementTable, metadataVersion, deserializedContainerSource, null, C41063f.m123527n());
    }

    /* renamed from: b */
    public final ClassDescriptor m129061b(@NotNull ClassId classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        return ClassDeserializer.m129052f(this.f163518u, classId, null, 2, null);
    }

    @NotNull
    /* renamed from: c */
    public final AdditionalClassPartsProvider m129062c() {
        return this.f163511n;
    }

    @NotNull
    /* renamed from: d */
    public final AnnotationAndConstantLoader<AnnotationDescriptor, ConstantValue<?>> m129063d() {
        return this.f163502e;
    }

    @NotNull
    /* renamed from: e */
    public final ClassDataFinder m129064e() {
        return this.f163501d;
    }

    @NotNull
    /* renamed from: f */
    public final ClassDeserializer m129065f() {
        return this.f163518u;
    }

    @NotNull
    /* renamed from: g */
    public final DeserializationConfiguration m129066g() {
        return this.f163500c;
    }

    @NotNull
    /* renamed from: h */
    public final ContractDeserializer m129067h() {
        return this.f163510m;
    }

    @NotNull
    /* renamed from: i */
    public final EnumEntriesDeserializationSupport m129068i() {
        return this.f163517t;
    }

    @NotNull
    /* renamed from: j */
    public final ErrorReporter m129069j() {
        return this.f163505h;
    }

    @NotNull
    /* renamed from: k */
    public final ExtensionRegistryLite m129070k() {
        return this.f163513p;
    }

    @NotNull
    /* renamed from: l */
    public final Iterable<ClassDescriptorFactory> m129071l() {
        return this.f163508k;
    }

    @NotNull
    /* renamed from: m */
    public final FlexibleTypeDeserializer m129072m() {
        return this.f163507j;
    }

    @NotNull
    /* renamed from: n */
    public final NewKotlinTypeChecker m129073n() {
        return this.f163514q;
    }

    @NotNull
    /* renamed from: o */
    public final LocalClassifierTypeSettings m129074o() {
        return this.f163504g;
    }

    @NotNull
    /* renamed from: p */
    public final LookupTracker m129075p() {
        return this.f163506i;
    }

    @NotNull
    /* renamed from: q */
    public final ModuleDescriptor m129076q() {
        return this.f163499b;
    }

    @NotNull
    /* renamed from: r */
    public final NotFoundClasses m129077r() {
        return this.f163509l;
    }

    @NotNull
    /* renamed from: s */
    public final PackageFragmentProvider m129078s() {
        return this.f163503f;
    }

    @NotNull
    /* renamed from: t */
    public final PlatformDependentDeclarationFilter m129079t() {
        return this.f163512o;
    }

    @NotNull
    /* renamed from: u */
    public final StorageManager m129080u() {
        return this.f163498a;
    }

    @NotNull
    /* renamed from: v */
    public final List<TypeAttributeTranslator> m129081v() {
        return this.f163516s;
    }

    public /* synthetic */ DeserializationComponents(StorageManager storageManager, ModuleDescriptor moduleDescriptor, DeserializationConfiguration deserializationConfiguration, ClassDataFinder classDataFinder, AnnotationAndConstantLoader annotationAndConstantLoader, PackageFragmentProvider packageFragmentProvider, LocalClassifierTypeSettings localClassifierTypeSettings, ErrorReporter errorReporter, LookupTracker lookupTracker, FlexibleTypeDeserializer flexibleTypeDeserializer, Iterable iterable, NotFoundClasses notFoundClasses, ContractDeserializer contractDeserializer, AdditionalClassPartsProvider additionalClassPartsProvider, PlatformDependentDeclarationFilter platformDependentDeclarationFilter, ExtensionRegistryLite extensionRegistryLite, NewKotlinTypeChecker newKotlinTypeChecker, SamConversionResolver samConversionResolver, List list, EnumEntriesDeserializationSupport enumEntriesDeserializationSupport, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(storageManager, moduleDescriptor, deserializationConfiguration, classDataFinder, annotationAndConstantLoader, packageFragmentProvider, localClassifierTypeSettings, errorReporter, lookupTracker, flexibleTypeDeserializer, iterable, notFoundClasses, contractDeserializer, (i14 & Segment.SIZE) != 0 ? AdditionalClassPartsProvider.None.f161152a : additionalClassPartsProvider, (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? PlatformDependentDeclarationFilter.All.f161153a : platformDependentDeclarationFilter, extensionRegistryLite, (65536 & i14) != 0 ? NewKotlinTypeChecker.f163890b.m129845a() : newKotlinTypeChecker, samConversionResolver, (262144 & i14) != 0 ? C41062e.m123518e(DefaultTypeAttributeTranslator.f163750a) : list, (i14 & 524288) != 0 ? EnumEntriesDeserializationSupport.Default.f163537a : enumEntriesDeserializationSupport);
    }
}
