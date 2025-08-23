package kotlin.reflect.jvm.internal.impl.load.kotlin;

import cv3.C20728d;
import java.util.Collection;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.collections.C41080w;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmNameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassData;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.IncompatibleVersionErrorData;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerAbiStability;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPackageMemberScope;
import kotlin.reflect.jvm.internal.impl.utils.DeserializationHelpersKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeserializedDescriptorResolver.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class DeserializedDescriptorResolver {

    /* renamed from: b */
    @NotNull
    public static final Companion f161985b = new Companion(null);

    /* renamed from: c */
    @NotNull
    public static final Set<KotlinClassHeader.Kind> f161986c = C41080w.m123628d(KotlinClassHeader.Kind.f162065h);

    /* renamed from: d */
    @NotNull
    public static final Set<KotlinClassHeader.Kind> f161987d = C41081x.m123634j(KotlinClassHeader.Kind.f162066i, KotlinClassHeader.Kind.f162069l);

    /* renamed from: e */
    @NotNull
    public static final JvmMetadataVersion f161988e = new JvmMetadataVersion(1, 1, 2);

    /* renamed from: f */
    @NotNull
    public static final JvmMetadataVersion f161989f = new JvmMetadataVersion(1, 1, 11);

    /* renamed from: g */
    @NotNull
    public static final JvmMetadataVersion f161990g = new JvmMetadataVersion(1, 1, 13);

    /* renamed from: a */
    public DeserializationComponents f161991a;

    /* compiled from: DeserializedDescriptorResolver.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final JvmMetadataVersion m126358a() {
            return DeserializedDescriptorResolver.f161990g;
        }

        private Companion() {
        }
    }

    /* renamed from: d */
    public static final Collection m126344d() {
        return C41063f.m123527n();
    }

    /* renamed from: c */
    public final MemberScope m126345c(@NotNull PackageFragmentDescriptor descriptor, @NotNull KotlinJvmBinaryClass kotlinClass) {
        String[] strArrM126458g;
        Pair<JvmNameResolver, ProtoBuf.Package> pairM127829m;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(kotlinClass, "kotlinClass");
        String[] strArrM126354m = m126354m(kotlinClass, f161987d);
        if (strArrM126354m == null || (strArrM126458g = kotlinClass.mo125322d().m126458g()) == null) {
            return null;
        }
        try {
            try {
                pairM127829m = JvmProtoBufUtil.m127829m(strArrM126354m, strArrM126458g);
            } catch (InvalidProtocolBufferException e14) {
                throw new IllegalStateException("Could not read data from " + kotlinClass.mo125320b(), e14);
            }
        } catch (Throwable th4) {
            if (m126350i() || kotlinClass.mo125322d().m126455d().m127816h(m126349h())) {
                throw th4;
            }
            pairM127829m = null;
        }
        if (pairM127829m == null) {
            return null;
        }
        JvmNameResolver jvmNameResolverM122967a = pairM127829m.m122967a();
        ProtoBuf.Package packageM122968b = pairM127829m.m122968b();
        JvmPackagePartSource jvmPackagePartSource = new JvmPackagePartSource(kotlinClass, packageM122968b, jvmNameResolverM122967a, m126348g(kotlinClass), m126352k(kotlinClass), m126346e(kotlinClass));
        return new DeserializedPackageMemberScope(descriptor, packageM122968b, jvmNameResolverM122967a, kotlinClass.mo125322d().m126455d(), jvmPackagePartSource, m126347f(), "scope for " + jvmPackagePartSource + " in " + descriptor, C20728d.f71488d);
    }

    /* renamed from: e */
    public final DeserializedContainerAbiStability m126346e(KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        return m126347f().m129066g().mo129083b() ? DeserializedContainerAbiStability.f163630d : kotlinJvmBinaryClass.mo125322d().m126461j() ? DeserializedContainerAbiStability.f163631e : DeserializedContainerAbiStability.f163630d;
    }

    @NotNull
    /* renamed from: f */
    public final DeserializationComponents m126347f() {
        DeserializationComponents deserializationComponents = this.f161991a;
        if (deserializationComponents != null) {
            return deserializationComponents;
        }
        Intrinsics.m123828w("components");
        return null;
    }

    /* renamed from: g */
    public final IncompatibleVersionErrorData<JvmMetadataVersion> m126348g(KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        if (m126350i() || kotlinJvmBinaryClass.mo125322d().m126455d().m127816h(m126349h())) {
            return null;
        }
        return new IncompatibleVersionErrorData<>(kotlinJvmBinaryClass.mo125322d().m126455d(), JvmMetadataVersion.f162829i, m126349h(), m126349h().m127819k(kotlinJvmBinaryClass.mo125322d().m126455d().m127818j()), kotlinJvmBinaryClass.mo125320b(), kotlinJvmBinaryClass.mo125319a());
    }

    /* renamed from: h */
    public final JvmMetadataVersion m126349h() {
        return DeserializationHelpersKt.m130040a(m126347f().m129066g());
    }

    /* renamed from: i */
    public final boolean m126350i() {
        return m126347f().m129066g().mo129088g();
    }

    /* renamed from: j */
    public final boolean m126351j(KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        return !m126347f().m129066g().mo129086e() && kotlinJvmBinaryClass.mo125322d().m126460i() && Intrinsics.m123810e(kotlinJvmBinaryClass.mo125322d().m126455d(), f161989f);
    }

    /* renamed from: k */
    public final boolean m126352k(KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        return (m126347f().m129066g().mo129084c() && (kotlinJvmBinaryClass.mo125322d().m126460i() || Intrinsics.m123810e(kotlinJvmBinaryClass.mo125322d().m126455d(), f161988e))) || m126351j(kotlinJvmBinaryClass);
    }

    /* renamed from: l */
    public final ClassData m126353l(@NotNull KotlinJvmBinaryClass kotlinClass) {
        String[] strArrM126458g;
        Pair<JvmNameResolver, ProtoBuf.Class> pairM127826i;
        Intrinsics.checkNotNullParameter(kotlinClass, "kotlinClass");
        String[] strArrM126354m = m126354m(kotlinClass, f161986c);
        if (strArrM126354m == null || (strArrM126458g = kotlinClass.mo125322d().m126458g()) == null) {
            return null;
        }
        try {
            try {
                pairM127826i = JvmProtoBufUtil.m127826i(strArrM126354m, strArrM126458g);
            } catch (InvalidProtocolBufferException e14) {
                throw new IllegalStateException("Could not read data from " + kotlinClass.mo125320b(), e14);
            }
        } catch (Throwable th4) {
            if (m126350i() || kotlinClass.mo125322d().m126455d().m127816h(m126349h())) {
                throw th4;
            }
            pairM127826i = null;
        }
        if (pairM127826i == null) {
            return null;
        }
        return new ClassData(pairM127826i.m122967a(), pairM127826i.m122968b(), kotlinClass.mo125322d().m126455d(), new KotlinJvmBinarySourceElement(kotlinClass, m126348g(kotlinClass), m126352k(kotlinClass), m126346e(kotlinClass)));
    }

    /* renamed from: m */
    public final String[] m126354m(KotlinJvmBinaryClass kotlinJvmBinaryClass, Set<? extends KotlinClassHeader.Kind> set) {
        KotlinClassHeader kotlinClassHeaderMo125322d = kotlinJvmBinaryClass.mo125322d();
        String[] strArrM126452a = kotlinClassHeaderMo125322d.m126452a();
        if (strArrM126452a == null) {
            strArrM126452a = kotlinClassHeaderMo125322d.m126453b();
        }
        if (strArrM126452a == null || !set.contains(kotlinClassHeaderMo125322d.m126454c())) {
            return null;
        }
        return strArrM126452a;
    }

    /* renamed from: n */
    public final ClassDescriptor m126355n(@NotNull KotlinJvmBinaryClass kotlinClass) {
        Intrinsics.checkNotNullParameter(kotlinClass, "kotlinClass");
        ClassData classDataM126353l = m126353l(kotlinClass);
        if (classDataM126353l == null) {
            return null;
        }
        return m126347f().m129065f().m129054e(kotlinClass.mo125319a(), classDataM126353l);
    }

    /* renamed from: o */
    public final void m126356o(@NotNull DeserializationComponentsForJava components) {
        Intrinsics.checkNotNullParameter(components, "components");
        m126357p(components.m126335a());
    }

    /* renamed from: p */
    public final void m126357p(@NotNull DeserializationComponents deserializationComponents) {
        Intrinsics.checkNotNullParameter(deserializationComponents, "<set-?>");
        this.f161991a = deserializationComponents;
    }
}
