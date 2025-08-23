package kotlin.reflect.jvm.internal.impl.utils;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration;
import org.jetbrains.annotations.NotNull;

/* compiled from: deserializationHelpers.kt */
/* loaded from: classes11.dex */
public final class DeserializationHelpersKt {
    @NotNull
    /* renamed from: a */
    public static final JvmMetadataVersion m130040a(@NotNull DeserializationConfiguration deserializationConfiguration) {
        Intrinsics.checkNotNullParameter(deserializationConfiguration, "<this>");
        BinaryVersion binaryVersionMo129082a = deserializationConfiguration.mo129082a();
        JvmMetadataVersion jvmMetadataVersion = binaryVersionMo129082a instanceof JvmMetadataVersion ? (JvmMetadataVersion) binaryVersionMo129082a : null;
        return jvmMetadataVersion == null ? JvmMetadataVersion.f162829i : jvmMetadataVersion;
    }
}
