package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnnotationLoader.kt */
/* loaded from: classes11.dex */
public interface AnnotationLoader<A> {
    @NotNull
    /* renamed from: a */
    List<A> mo126280a(@NotNull ProtoContainer protoContainer, @NotNull MessageLite messageLite, @NotNull AnnotatedCallableKind annotatedCallableKind, int i14, @NotNull ProtoBuf.ValueParameter valueParameter);

    @NotNull
    /* renamed from: b */
    List<A> mo126281b(@NotNull ProtoContainer.Class r14);

    @NotNull
    /* renamed from: c */
    List<A> mo126282c(@NotNull ProtoContainer protoContainer, @NotNull ProtoBuf.EnumEntry enumEntry);

    @NotNull
    /* renamed from: d */
    List<A> mo126283d(@NotNull ProtoBuf.TypeParameter typeParameter, @NotNull NameResolver nameResolver);

    @NotNull
    /* renamed from: f */
    List<A> mo126284f(@NotNull ProtoContainer protoContainer, @NotNull ProtoBuf.Property property);

    @NotNull
    /* renamed from: g */
    List<A> mo126285g(@NotNull ProtoContainer protoContainer, @NotNull MessageLite messageLite, @NotNull AnnotatedCallableKind annotatedCallableKind);

    @NotNull
    /* renamed from: h */
    List<A> mo126286h(@NotNull ProtoBuf.Type type, @NotNull NameResolver nameResolver);

    @NotNull
    /* renamed from: i */
    List<A> mo126287i(@NotNull ProtoContainer protoContainer, @NotNull MessageLite messageLite, @NotNull AnnotatedCallableKind annotatedCallableKind);

    @NotNull
    /* renamed from: k */
    A mo126288k(@NotNull ProtoBuf.Annotation annotation, @NotNull NameResolver nameResolver);

    @NotNull
    /* renamed from: l */
    List<A> mo126289l(@NotNull ProtoContainer protoContainer, @NotNull ProtoBuf.Property property);
}
