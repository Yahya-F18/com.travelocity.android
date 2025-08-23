package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.Iterator;
import java.util.Set;
import kotlin.collections.C41080w;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderKt;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import lv3.C45450b;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClassDeserializer.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class ClassDeserializer {

    /* renamed from: c */
    @NotNull
    public static final Companion f163489c = new Companion(null);

    /* renamed from: d */
    @NotNull
    public static final Set<ClassId> f163490d;

    /* renamed from: a */
    @NotNull
    public final DeserializationComponents f163491a;

    /* renamed from: b */
    @NotNull
    public final Function1<C41289a, ClassDescriptor> f163492b;

    /* compiled from: ClassDeserializer.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Set<ClassId> m129055a() {
            return ClassDeserializer.f163490d;
        }

        private Companion() {
        }
    }

    /* compiled from: ClassDeserializer.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassDeserializer$a */
    public static final class C41289a {

        /* renamed from: a */
        @NotNull
        public final ClassId f163493a;

        /* renamed from: b */
        public final ClassData f163494b;

        public C41289a(@NotNull ClassId classId, ClassData classData) {
            Intrinsics.checkNotNullParameter(classId, "classId");
            this.f163493a = classId;
            this.f163494b = classData;
        }

        /* renamed from: a */
        public final ClassData m129056a() {
            return this.f163494b;
        }

        @NotNull
        /* renamed from: b */
        public final ClassId m129057b() {
            return this.f163493a;
        }

        public boolean equals(Object obj) {
            return (obj instanceof C41289a) && Intrinsics.m123810e(this.f163493a, ((C41289a) obj).f163493a);
        }

        public int hashCode() {
            return this.f163493a.hashCode();
        }
    }

    static {
        ClassId.Companion companion = ClassId.f162852d;
        FqName fqNameM127874l = StandardNames.FqNames.f160782d.m127874l();
        Intrinsics.checkNotNullExpressionValue(fqNameM127874l, "toSafe(...)");
        f163490d = C41080w.m123628d(companion.m127850c(fqNameM127874l));
    }

    public ClassDeserializer(@NotNull DeserializationComponents components) {
        Intrinsics.checkNotNullParameter(components, "components");
        this.f163491a = components;
        this.f163492b = components.m129080u().mo129357c(new C45450b(this));
    }

    /* renamed from: c */
    public static final ClassDescriptor m129051c(ClassDeserializer classDeserializer, C41289a key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return classDeserializer.m129053d(key);
    }

    /* renamed from: f */
    public static /* synthetic */ ClassDescriptor m129052f(ClassDeserializer classDeserializer, ClassId classId, ClassData classData, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            classData = null;
        }
        return classDeserializer.m129054e(classId, classData);
    }

    /* renamed from: d */
    public final ClassDescriptor m129053d(C41289a c41289a) {
        Object next;
        DeserializationContext deserializationContextM129060a;
        ClassId classIdM129057b = c41289a.m129057b();
        Iterator<ClassDescriptorFactory> it = this.f163491a.m129071l().iterator();
        while (it.hasNext()) {
            ClassDescriptor classDescriptorMo124638b = it.next().mo124638b(classIdM129057b);
            if (classDescriptorMo124638b != null) {
                return classDescriptorMo124638b;
            }
        }
        if (f163490d.contains(classIdM129057b)) {
            return null;
        }
        ClassData classDataM129056a = c41289a.m129056a();
        if (classDataM129056a == null && (classDataM129056a = this.f163491a.m129064e().mo126359a(classIdM129057b)) == null) {
            return null;
        }
        NameResolver nameResolverM129045a = classDataM129056a.m129045a();
        ProtoBuf.Class classM129046b = classDataM129056a.m129046b();
        BinaryVersion binaryVersionM129047c = classDataM129056a.m129047c();
        SourceElement sourceElementM129048d = classDataM129056a.m129048d();
        ClassId classIdM127842e = classIdM129057b.m127842e();
        if (classIdM127842e != null) {
            ClassDescriptor classDescriptorM129052f = m129052f(this, classIdM127842e, null, 2, null);
            DeserializedClassDescriptor deserializedClassDescriptor = classDescriptorM129052f instanceof DeserializedClassDescriptor ? (DeserializedClassDescriptor) classDescriptorM129052f : null;
            if (deserializedClassDescriptor == null || !deserializedClassDescriptor.m129231k1(classIdM129057b.m127845h())) {
                return null;
            }
            deserializationContextM129060a = deserializedClassDescriptor.m129224d1();
        } else {
            Iterator<T> it4 = PackageFragmentProviderKt.m124943c(this.f163491a.m129078s(), classIdM129057b.m127843f()).iterator();
            while (true) {
                if (!it4.hasNext()) {
                    next = null;
                    break;
                }
                next = it4.next();
                PackageFragmentDescriptor packageFragmentDescriptor = (PackageFragmentDescriptor) next;
                if (!(packageFragmentDescriptor instanceof DeserializedPackageFragment) || ((DeserializedPackageFragment) packageFragmentDescriptor).m129101K0(classIdM129057b.m127845h())) {
                    break;
                }
            }
            PackageFragmentDescriptor packageFragmentDescriptor2 = (PackageFragmentDescriptor) next;
            if (packageFragmentDescriptor2 == null) {
                return null;
            }
            DeserializationComponents deserializationComponents = this.f163491a;
            ProtoBuf.TypeTable typeTableM126693d1 = classM129046b.m126693d1();
            Intrinsics.checkNotNullExpressionValue(typeTableM126693d1, "getTypeTable(...)");
            TypeTable typeTable = new TypeTable(typeTableM126693d1);
            VersionRequirementTable.Companion companion = VersionRequirementTable.f162722b;
            ProtoBuf.VersionRequirementTable versionRequirementTableM126695f1 = classM129046b.m126695f1();
            Intrinsics.checkNotNullExpressionValue(versionRequirementTableM126695f1, "getVersionRequirementTable(...)");
            deserializationContextM129060a = deserializationComponents.m129060a(packageFragmentDescriptor2, nameResolverM129045a, typeTable, companion.m127635a(versionRequirementTableM126695f1), binaryVersionM129047c, null);
            binaryVersionM129047c = binaryVersionM129047c;
        }
        return new DeserializedClassDescriptor(deserializationContextM129060a, classM129046b, nameResolverM129045a, binaryVersionM129047c, sourceElementM129048d);
    }

    /* renamed from: e */
    public final ClassDescriptor m129054e(@NotNull ClassId classId, ClassData classData) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        return this.f163492b.invoke(new C41289a(classId, classData));
    }
}
