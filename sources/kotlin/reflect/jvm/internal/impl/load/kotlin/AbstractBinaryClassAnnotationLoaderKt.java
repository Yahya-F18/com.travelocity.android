package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MemberSignature;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import org.jetbrains.annotations.NotNull;

/* compiled from: AbstractBinaryClassAnnotationLoader.kt */
/* loaded from: classes11.dex */
public final class AbstractBinaryClassAnnotationLoaderKt {
    /* renamed from: a */
    public static final MemberSignature m126304a(@NotNull ProtoBuf.Property proto, @NotNull NameResolver nameResolver, @NotNull TypeTable typeTable, boolean z14, boolean z15, boolean z16) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, JvmProtoBuf.JvmPropertySignature> propertySignature = JvmProtoBuf.f162728d;
        Intrinsics.checkNotNullExpressionValue(propertySignature, "propertySignature");
        JvmProtoBuf.JvmPropertySignature jvmPropertySignature = (JvmProtoBuf.JvmPropertySignature) ProtoBufUtilKt.m127611a(proto, propertySignature);
        if (jvmPropertySignature == null) {
            return null;
        }
        if (z14) {
            JvmMemberSignature.Field fieldM127832c = JvmProtoBufUtil.f162842a.m127832c(proto, nameResolver, typeTable, z16);
            if (fieldM127832c == null) {
                return null;
            }
            return MemberSignature.f162027b.m126411b(fieldM127832c);
        }
        if (!z15 || !jvmPropertySignature.m127705E()) {
            return null;
        }
        MemberSignature.Companion companion = MemberSignature.f162027b;
        JvmProtoBuf.JvmMethodSignature jvmMethodSignatureM127712z = jvmPropertySignature.m127712z();
        Intrinsics.checkNotNullExpressionValue(jvmMethodSignatureM127712z, "getSyntheticMethod(...)");
        return companion.m126412c(nameResolver, jvmMethodSignatureM127712z);
    }

    /* renamed from: b */
    public static /* synthetic */ MemberSignature m126305b(ProtoBuf.Property property, NameResolver nameResolver, TypeTable typeTable, boolean z14, boolean z15, boolean z16, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            z14 = false;
        }
        if ((i14 & 16) != 0) {
            z15 = false;
        }
        if ((i14 & 32) != 0) {
            z16 = true;
        }
        return m126304a(property, nameResolver, typeTable, z14, z15, z16);
    }
}
