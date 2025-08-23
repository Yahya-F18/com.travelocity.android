package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProtoBasedClassDataFinder.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class ProtoBasedClassDataFinder implements ClassDataFinder {

    /* renamed from: a */
    @NotNull
    public final NameResolver f163550a;

    /* renamed from: b */
    @NotNull
    public final BinaryVersion f163551b;

    /* renamed from: c */
    @NotNull
    public final Function1<ClassId, SourceElement> f163552c;

    /* renamed from: d */
    @NotNull
    public final Map<ClassId, ProtoBuf.Class> f163553d;

    /* JADX WARN: Multi-variable type inference failed */
    public ProtoBasedClassDataFinder(@NotNull ProtoBuf.PackageFragment proto, @NotNull NameResolver nameResolver, @NotNull BinaryVersion metadataVersion, @NotNull Function1<? super ClassId, ? extends SourceElement> classSource) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        Intrinsics.checkNotNullParameter(classSource, "classSource");
        this.f163550a = nameResolver;
        this.f163551b = metadataVersion;
        this.f163552c = classSource;
        List<ProtoBuf.Class> listM127061F = proto.m127061F();
        Intrinsics.checkNotNullExpressionValue(listM127061F, "getClass_List(...)");
        List<ProtoBuf.Class> list = listM127061F;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(NameResolverUtilKt.m129140a(this.f163550a, ((ProtoBuf.Class) obj).m126664A0()), obj);
        }
        this.f163553d = linkedHashMap;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassDataFinder
    /* renamed from: a */
    public ClassData mo126359a(@NotNull ClassId classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        ProtoBuf.Class r04 = this.f163553d.get(classId);
        if (r04 == null) {
            return null;
        }
        return new ClassData(this.f163550a, r04, this.f163551b, this.f163552c.invoke(classId));
    }

    @NotNull
    /* renamed from: b */
    public final Collection<ClassId> m129142b() {
        return this.f163553d.keySet();
    }
}
