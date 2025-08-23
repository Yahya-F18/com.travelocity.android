package kotlin.reflect.jvm.internal.impl.load.kotlin;

import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceFile;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.IncompatibleVersionErrorData;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerAbiStability;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: JvmPackagePartSource.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class JvmPackagePartSource implements DeserializedContainerSource {

    /* renamed from: b */
    @NotNull
    public final JvmClassName f161998b;

    /* renamed from: c */
    public final JvmClassName f161999c;

    /* renamed from: d */
    public final IncompatibleVersionErrorData<JvmMetadataVersion> f162000d;

    /* renamed from: e */
    public final boolean f162001e;

    /* renamed from: f */
    @NotNull
    public final DeserializedContainerAbiStability f162002f;

    /* renamed from: g */
    public final KotlinJvmBinaryClass f162003g;

    /* renamed from: h */
    @NotNull
    public final String f162004h;

    public JvmPackagePartSource(@NotNull JvmClassName className, JvmClassName jvmClassName, @NotNull ProtoBuf.Package packageProto, @NotNull NameResolver nameResolver, IncompatibleVersionErrorData<JvmMetadataVersion> incompatibleVersionErrorData, boolean z14, @NotNull DeserializedContainerAbiStability abiStability, KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        String string;
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(packageProto, "packageProto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(abiStability, "abiStability");
        this.f161998b = className;
        this.f161999c = jvmClassName;
        this.f162000d = incompatibleVersionErrorData;
        this.f162001e = z14;
        this.f162002f = abiStability;
        this.f162003g = kotlinJvmBinaryClass;
        GeneratedMessageLite.GeneratedExtension<ProtoBuf.Package, Integer> packageModuleName = JvmProtoBuf.f162737m;
        Intrinsics.checkNotNullExpressionValue(packageModuleName, "packageModuleName");
        Integer num = (Integer) ProtoBufUtilKt.m127611a(packageProto, packageModuleName);
        this.f162004h = (num == null || (string = nameResolver.getString(num.intValue())) == null) ? CommunicationCenterScreenKt.MAIN_DESTINATION : string;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource
    @NotNull
    /* renamed from: a */
    public String mo126366a() {
        return "Class '" + m126367d().m127839a().m127853b() + '\'';
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.SourceElement
    @NotNull
    /* renamed from: b */
    public SourceFile mo124965b() {
        SourceFile NO_SOURCE_FILE = SourceFile.f161033a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    @NotNull
    /* renamed from: d */
    public final ClassId m126367d() {
        FqName fqNameM128925g = m126368e().m128925g();
        Intrinsics.checkNotNullExpressionValue(fqNameM128925g, "getPackageFqName(...)");
        return new ClassId(fqNameM128925g, m126371h());
    }

    @NotNull
    /* renamed from: e */
    public JvmClassName m126368e() {
        return this.f161998b;
    }

    /* renamed from: f */
    public JvmClassName m126369f() {
        return this.f161999c;
    }

    /* renamed from: g */
    public final KotlinJvmBinaryClass m126370g() {
        return this.f162003g;
    }

    @NotNull
    /* renamed from: h */
    public final Name m126371h() {
        String strM128924f = m126368e().m128924f();
        Intrinsics.checkNotNullExpressionValue(strM128924f, "getInternalName(...)");
        Name nameM127885m = Name.m127885m(StringsKt.m130328h1(strM128924f, '/', null, 2, null));
        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
        return nameM127885m;
    }

    @NotNull
    public String toString() {
        return JvmPackagePartSource.class.getSimpleName() + ": " + m126368e();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public JvmPackagePartSource(@NotNull KotlinJvmBinaryClass kotlinClass, @NotNull ProtoBuf.Package packageProto, @NotNull NameResolver nameResolver, IncompatibleVersionErrorData<JvmMetadataVersion> incompatibleVersionErrorData, boolean z14, @NotNull DeserializedContainerAbiStability abiStability) {
        Intrinsics.checkNotNullParameter(kotlinClass, "kotlinClass");
        Intrinsics.checkNotNullParameter(packageProto, "packageProto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(abiStability, "abiStability");
        JvmClassName jvmClassNameM128919b = JvmClassName.m128919b(kotlinClass.mo125319a());
        Intrinsics.checkNotNullExpressionValue(jvmClassNameM128919b, "byClassId(...)");
        String strM126456e = kotlinClass.mo125322d().m126456e();
        JvmClassName jvmClassNameM128921d = null;
        if (strM126456e != null && strM126456e.length() > 0) {
            jvmClassNameM128921d = JvmClassName.m128921d(strM126456e);
        }
        this(jvmClassNameM128919b, jvmClassNameM128921d, packageProto, nameResolver, incompatibleVersionErrorData, z14, abiStability, kotlinClass);
    }
}
