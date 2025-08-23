package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.reflect.jvm.internal.impl.descriptors.DeserializedDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeserializedMemberDescriptor.kt */
/* loaded from: classes11.dex */
public interface DeserializedMemberDescriptor extends DeserializedDescriptor, DescriptorWithContainerSource {
    @NotNull
    /* renamed from: B */
    TypeTable mo129195B();

    @NotNull
    /* renamed from: M */
    MessageLite mo129196M();

    @NotNull
    /* renamed from: c0 */
    NameResolver mo129197c0();

    /* renamed from: d0 */
    DeserializedContainerSource mo129198d0();
}
