package kotlin.reflect.jvm.internal;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.clickstream.serde.Key;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.KDeclarationContainerImpl;
import kotlin.reflect.jvm.internal.ReflectProperties;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmNameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.text.C41405k;
import nu3.C56188a1;
import nu3.C56192b1;
import nu3.C56196c1;
import nu3.C56199d1;
import nu3.C56261y0;
import nu3.C56264z0;
import org.jetbrains.annotations.NotNull;

/* compiled from: KPackageImpl.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001/B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001e\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001e\u0010$\u001a\f\u0012\b\u0012\u00060!R\u00020\u00000 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010&\u001a\u0006\u0012\u0002\b\u00030\u00028TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u001fR\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020'0\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u00060"}, m122960d2 = {"Lkotlin/reflect/jvm/internal/KPackageImpl;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "Ljava/lang/Class;", "jClass", "<init>", "(Ljava/lang/Class;)V", "Lkotlin/reflect/jvm/internal/impl/name/Name;", "name", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "K", "(Lkotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Collection;", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "G", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "H", "(I)Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "g", "Ljava/lang/Class;", "b", "()Ljava/lang/Class;", "Lkotlin/Lazy;", "Lkotlin/reflect/jvm/internal/KPackageImpl$a;", "h", "Lkotlin/Lazy;", "data", "J", "methodOwner", "Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;", "F", "()Ljava/util/Collection;", "constructorDescriptors", "Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;", "getScope", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", "scope", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlin-reflection"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class KPackageImpl extends KDeclarationContainerImpl {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Class<?> jClass;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Lazy<C41130a> data;

    /* compiled from: KPackageImpl.kt */
    @Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001d\u0010\n\u001a\u0004\u0018\u00010\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\u000eR!\u0010\u0015\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R/\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00168FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u001b\u0010\u001cR%\u0010#\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001f0\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0007\u001a\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"Lkotlin/reflect/jvm/internal/KPackageImpl$a;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$Data;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "<init>", "(Lkotlin/reflect/jvm/internal/KPackageImpl;)V", "Lkotlin/reflect/jvm/internal/impl/descriptors/runtime/components/ReflectKotlinClass;", "d", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "getKotlinClass", "()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;", "kotlinClass", "Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;", "e", "getScope", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", "scope", "Ljava/lang/Class;", PhoneLaunchActivity.TAG, "Lkotlin/Lazy;", "k", "()Ljava/lang/Class;", "multifileFacade", "Lkotlin/Triple;", "Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolver;", "Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package;", "Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMetadataVersion;", "g", "j", "()Lkotlin/Triple;", Key.METADATA, "", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "h", "getMembers", "()Ljava/util/Collection;", "members", "kotlin-reflection"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kotlin.reflect.jvm.internal.KPackageImpl$a */
    public final class C41130a extends KDeclarationContainerImpl.Data {

        /* renamed from: j */
        public static final /* synthetic */ KProperty<Object>[] f160537j = {Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(C41130a.class), "kotlinClass", "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(C41130a.class), "scope", "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(C41130a.class), "members", "getMembers()Ljava/util/Collection;"))};

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final ReflectProperties.LazySoftVal kotlinClass;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final ReflectProperties.LazySoftVal scope;

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final Lazy multifileFacade;

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public final Lazy metadata;

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public final ReflectProperties.LazySoftVal members;

        public C41130a() {
            super();
            this.kotlinClass = ReflectProperties.m124355c(new C56264z0(KPackageImpl.this));
            this.scope = ReflectProperties.m124355c(new C56188a1(this));
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.f159890e;
            this.multifileFacade = LazyKt__LazyJVMKt.m122955a(lazyThreadSafetyMode, new C56192b1(this, KPackageImpl.this));
            this.metadata = LazyKt__LazyJVMKt.m122955a(lazyThreadSafetyMode, new C56196c1(this));
            this.members = ReflectProperties.m124355c(new C56199d1(KPackageImpl.this, this));
        }

        /* renamed from: m */
        public static final ReflectKotlinClass m124272m(KPackageImpl kPackageImpl) {
            return ReflectKotlinClass.f161395c.m125325a(kPackageImpl.mo123786b());
        }

        /* renamed from: n */
        public static final Collection m124273n(KPackageImpl kPackageImpl, C41130a c41130a) {
            return kPackageImpl.m124208I(c41130a.m124280l(), KDeclarationContainerImpl.MemberBelonginess.f160516d);
        }

        /* renamed from: o */
        public static final Triple m124274o(C41130a c41130a) {
            KotlinClassHeader kotlinClassHeaderMo125322d;
            ReflectKotlinClass reflectKotlinClassM124277i = c41130a.m124277i();
            if (reflectKotlinClassM124277i != null && (kotlinClassHeaderMo125322d = reflectKotlinClassM124277i.mo125322d()) != null) {
                String[] strArrM126452a = kotlinClassHeaderMo125322d.m126452a();
                String[] strArrM126458g = kotlinClassHeaderMo125322d.m126458g();
                if (strArrM126452a != null && strArrM126458g != null) {
                    Pair<JvmNameResolver, ProtoBuf.Package> pairM127829m = JvmProtoBufUtil.m127829m(strArrM126452a, strArrM126458g);
                    return new Triple(pairM127829m.m122967a(), pairM127829m.m122968b(), kotlinClassHeaderMo125322d.m126455d());
                }
            }
            return null;
        }

        /* renamed from: p */
        public static final Class m124275p(C41130a c41130a, KPackageImpl kPackageImpl) {
            KotlinClassHeader kotlinClassHeaderMo125322d;
            ReflectKotlinClass reflectKotlinClassM124277i = c41130a.m124277i();
            String strM126456e = (reflectKotlinClassM124277i == null || (kotlinClassHeaderMo125322d = reflectKotlinClassM124277i.mo125322d()) == null) ? null : kotlinClassHeaderMo125322d.m126456e();
            if (strM126456e == null || strM126456e.length() <= 0) {
                return null;
            }
            return kPackageImpl.mo123786b().getClassLoader().loadClass(C41405k.m130406I(strM126456e, '/', '.', false, 4, null));
        }

        /* renamed from: q */
        public static final MemberScope m124276q(C41130a c41130a) {
            ReflectKotlinClass reflectKotlinClassM124277i = c41130a.m124277i();
            return reflectKotlinClassM124277i != null ? c41130a.m124224b().m125337c().m125313a(reflectKotlinClassM124277i) : MemberScope.Empty.f163428b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: i */
        public final ReflectKotlinClass m124277i() {
            return (ReflectKotlinClass) this.kotlinClass.m124358g(this, f160537j[0]);
        }

        /* renamed from: j */
        public final Triple<JvmNameResolver, ProtoBuf.Package, JvmMetadataVersion> m124278j() {
            return (Triple) this.metadata.getValue();
        }

        /* renamed from: k */
        public final Class<?> m124279k() {
            return (Class) this.multifileFacade.getValue();
        }

        @NotNull
        /* renamed from: l */
        public final MemberScope m124280l() {
            T tM124358g = this.scope.m124358g(this, f160537j[1]);
            Intrinsics.checkNotNullExpressionValue(tM124358g, "getValue(...)");
            return (MemberScope) tM124358g;
        }
    }

    /* compiled from: KPackageImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kotlin.reflect.jvm.internal.KPackageImpl$b */
    public /* synthetic */ class C41131b extends FunctionReference implements Function2<MemberDeserializer, ProtoBuf.Property, PropertyDescriptor> {

        /* renamed from: d */
        public static final C41131b f160544d = new C41131b();

        public C41131b() {
            super(2);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "loadProperty";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m123839c(MemberDeserializer.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "loadProperty(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;)Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;";
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final PropertyDescriptor invoke(MemberDeserializer p04, ProtoBuf.Property p14) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            Intrinsics.checkNotNullParameter(p14, "p1");
            return p04.m129138u(p14);
        }
    }

    public KPackageImpl(@NotNull Class<?> jClass) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        this.jClass = jClass;
        this.data = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new C56261y0(this));
    }

    /* renamed from: R */
    public static final C41130a m124265R(KPackageImpl kPackageImpl) {
        return kPackageImpl.new C41130a();
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    /* renamed from: F */
    public Collection<ConstructorDescriptor> mo124055F() {
        return C41063f.m123527n();
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    /* renamed from: G */
    public Collection<FunctionDescriptor> mo124056G(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return m124266S().mo125094b(name, NoLookupLocation.f161472k);
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    /* renamed from: H */
    public PropertyDescriptor mo124057H(int index) {
        Triple<JvmNameResolver, ProtoBuf.Package, JvmMetadataVersion> tripleM124278j = this.data.getValue().m124278j();
        if (tripleM124278j != null) {
            JvmNameResolver jvmNameResolverM122985a = tripleM124278j.m122985a();
            ProtoBuf.Package packageM122986b = tripleM124278j.m122986b();
            JvmMetadataVersion jvmMetadataVersionM122987c = tripleM124278j.m122987c();
            GeneratedMessageLite.GeneratedExtension<ProtoBuf.Package, List<ProtoBuf.Property>> packageLocalVariable = JvmProtoBuf.f162738n;
            Intrinsics.checkNotNullExpressionValue(packageLocalVariable, "packageLocalVariable");
            ProtoBuf.Property property = (ProtoBuf.Property) ProtoBufUtilKt.m127612b(packageM122986b, packageLocalVariable, index);
            if (property != null) {
                Class<?> clsMo123786b = mo123786b();
                ProtoBuf.TypeTable typeTableM127027R = packageM122986b.m127027R();
                Intrinsics.checkNotNullExpressionValue(typeTableM127027R, "getTypeTable(...)");
                return (PropertyDescriptor) UtilKt.m124393h(clsMo123786b, property, jvmNameResolverM122985a, new TypeTable(typeTableM127027R), jvmMetadataVersionM122987c, C41131b.f160544d);
            }
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    /* renamed from: J */
    public Class<?> mo124209J() {
        Class<?> clsM124279k = this.data.getValue().m124279k();
        return clsM124279k == null ? mo123786b() : clsM124279k;
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    /* renamed from: K */
    public Collection<PropertyDescriptor> mo124058K(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return m124266S().mo125095c(name, NoLookupLocation.f161472k);
    }

    /* renamed from: S */
    public final MemberScope m124266S() {
        return this.data.getValue().m124280l();
    }

    @Override // kotlin.jvm.internal.ClassBasedDeclarationContainer
    @NotNull
    /* renamed from: b */
    public Class<?> mo123786b() {
        return this.jClass;
    }

    public boolean equals(Object other) {
        return (other instanceof KPackageImpl) && Intrinsics.m123810e(mo123786b(), ((KPackageImpl) other).mo123786b());
    }

    public int hashCode() {
        return mo123786b().hashCode();
    }

    @NotNull
    public String toString() {
        return "file class " + ReflectClassUtilKt.m125366e(mo123786b()).m127839a();
    }
}
