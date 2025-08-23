package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractLazyTypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoEnumFlags;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import mv3.C53263e0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeserializedTypeParameterDescriptor.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class DeserializedTypeParameterDescriptor extends AbstractLazyTypeParameterDescriptor {

    /* renamed from: n */
    @NotNull
    public final DeserializationContext f163689n;

    /* renamed from: o */
    @NotNull
    public final ProtoBuf.TypeParameter f163690o;

    /* renamed from: p */
    @NotNull
    public final DeserializedAnnotations f163691p;

    /* JADX WARN: Illegal instructions before constructor call */
    public DeserializedTypeParameterDescriptor(@NotNull DeserializationContext c14, @NotNull ProtoBuf.TypeParameter proto, int i14) {
        Intrinsics.checkNotNullParameter(c14, "c");
        Intrinsics.checkNotNullParameter(proto, "proto");
        StorageManager storageManagerM129096h = c14.m129096h();
        DeclarationDescriptor declarationDescriptorM129093e = c14.m129093e();
        Annotations annotationsM125012b = Annotations.f161070o0.m125012b();
        Name nameM129141b = NameResolverUtilKt.m129141b(c14.m129095g(), proto.m127417J());
        ProtoEnumFlags protoEnumFlags = ProtoEnumFlags.f163564a;
        ProtoBuf.TypeParameter.Variance varianceM127423P = proto.m127423P();
        Intrinsics.checkNotNullExpressionValue(varianceM127423P, "getVariance(...)");
        super(storageManagerM129096h, declarationDescriptorM129093e, annotationsM125012b, nameM129141b, protoEnumFlags.m129155d(varianceM127423P), proto.m127418K(), i14, SourceElement.f161032a, SupertypeLoopChecker.EMPTY.f161034a);
        this.f163689n = c14;
        this.f163690o = proto;
        this.f163691p = new DeserializedAnnotations(c14.m129096h(), new C53263e0(this));
    }

    /* renamed from: N0 */
    public static final List m129345N0(DeserializedTypeParameterDescriptor deserializedTypeParameterDescriptor) {
        return CollectionsKt.m123352q1(deserializedTypeParameterDescriptor.f163689n.m129091c().m129063d().mo126283d(deserializedTypeParameterDescriptor.f163690o, deserializedTypeParameterDescriptor.f163689n.m129095g()));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeParameterDescriptor
    @NotNull
    /* renamed from: L0 */
    public List<KotlinType> mo125058L0() {
        List<ProtoBuf.Type> listM127631s = ProtoTypeTableUtilKt.m127631s(this.f163690o, this.f163689n.m129098j());
        if (listM127631s.isEmpty()) {
            return C41062e.m123518e(DescriptorUtilsKt.m128883m(this).m124590y());
        }
        List<ProtoBuf.Type> list = listM127631s;
        TypeDeserializer typeDeserializerM129097i = this.f163689n.m129097i();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(typeDeserializerM129097i.m129182u((ProtoBuf.Type) it.next()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotatedImpl, kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    @NotNull
    /* renamed from: O0, reason: merged with bridge method [inline-methods] */
    public DeserializedAnnotations getAnnotations() {
        return this.f163691p;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeParameterDescriptor
    @NotNull
    /* renamed from: P0, reason: merged with bridge method [inline-methods] */
    public Void mo125057K0(@NotNull KotlinType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        throw new IllegalStateException("There should be no cycles for deserialized type parameters, but found for: " + this);
    }
}
