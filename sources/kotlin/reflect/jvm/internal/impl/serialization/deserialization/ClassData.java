package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClassData.kt */
/* loaded from: classes11.dex */
public final class ClassData {

    /* renamed from: a */
    @NotNull
    public final NameResolver f163485a;

    /* renamed from: b */
    @NotNull
    public final ProtoBuf.Class f163486b;

    /* renamed from: c */
    @NotNull
    public final BinaryVersion f163487c;

    /* renamed from: d */
    @NotNull
    public final SourceElement f163488d;

    public ClassData(@NotNull NameResolver nameResolver, @NotNull ProtoBuf.Class classProto, @NotNull BinaryVersion metadataVersion, @NotNull SourceElement sourceElement) {
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(classProto, "classProto");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        Intrinsics.checkNotNullParameter(sourceElement, "sourceElement");
        this.f163485a = nameResolver;
        this.f163486b = classProto;
        this.f163487c = metadataVersion;
        this.f163488d = sourceElement;
    }

    @NotNull
    /* renamed from: a */
    public final NameResolver m129045a() {
        return this.f163485a;
    }

    @NotNull
    /* renamed from: b */
    public final ProtoBuf.Class m129046b() {
        return this.f163486b;
    }

    @NotNull
    /* renamed from: c */
    public final BinaryVersion m129047c() {
        return this.f163487c;
    }

    @NotNull
    /* renamed from: d */
    public final SourceElement m129048d() {
        return this.f163488d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClassData)) {
            return false;
        }
        ClassData classData = (ClassData) obj;
        return Intrinsics.m123810e(this.f163485a, classData.f163485a) && Intrinsics.m123810e(this.f163486b, classData.f163486b) && Intrinsics.m123810e(this.f163487c, classData.f163487c) && Intrinsics.m123810e(this.f163488d, classData.f163488d);
    }

    public int hashCode() {
        return (((((this.f163485a.hashCode() * 31) + this.f163486b.hashCode()) * 31) + this.f163487c.hashCode()) * 31) + this.f163488d.hashCode();
    }

    @NotNull
    public String toString() {
        return "ClassData(nameResolver=" + this.f163485a + ", classProto=" + this.f163486b + ", metadataVersion=" + this.f163487c + ", sourceElement=" + this.f163488d + ')';
    }
}
