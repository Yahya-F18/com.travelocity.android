package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProtoContainer.kt */
/* loaded from: classes11.dex */
public abstract class ProtoContainer {

    /* renamed from: a */
    @NotNull
    public final NameResolver f163554a;

    /* renamed from: b */
    @NotNull
    public final TypeTable f163555b;

    /* renamed from: c */
    public final SourceElement f163556c;

    /* compiled from: ProtoContainer.kt */
    public static final class Class extends ProtoContainer {

        /* renamed from: d */
        @NotNull
        public final ProtoBuf.Class f163557d;

        /* renamed from: e */
        public final Class f163558e;

        /* renamed from: f */
        @NotNull
        public final ClassId f163559f;

        /* renamed from: g */
        @NotNull
        public final ProtoBuf.Class.Kind f163560g;

        /* renamed from: h */
        public final boolean f163561h;

        /* renamed from: i */
        public final boolean f163562i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Class(@NotNull ProtoBuf.Class classProto, @NotNull NameResolver nameResolver, @NotNull TypeTable typeTable, SourceElement sourceElement, Class r64) {
            super(nameResolver, typeTable, sourceElement, null);
            Intrinsics.checkNotNullParameter(classProto, "classProto");
            Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
            Intrinsics.checkNotNullParameter(typeTable, "typeTable");
            this.f163557d = classProto;
            this.f163558e = r64;
            this.f163559f = NameResolverUtilKt.m129140a(nameResolver, classProto.m126664A0());
            ProtoBuf.Class.Kind kindMo127597d = Flags.f162694f.mo127597d(classProto.m126718z0());
            this.f163560g = kindMo127597d == null ? ProtoBuf.Class.Kind.CLASS : kindMo127597d;
            Boolean boolMo127597d = Flags.f162695g.mo127597d(classProto.m126718z0());
            Intrinsics.checkNotNullExpressionValue(boolMo127597d, "get(...)");
            this.f163561h = boolMo127597d.booleanValue();
            Boolean boolMo127597d2 = Flags.f162696h.mo127597d(classProto.m126718z0());
            Intrinsics.checkNotNullExpressionValue(boolMo127597d2, "get(...)");
            this.f163562i = boolMo127597d2.booleanValue();
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer
        @NotNull
        /* renamed from: a */
        public FqName mo129143a() {
            return this.f163559f.m127839a();
        }

        @NotNull
        /* renamed from: e */
        public final ClassId m129147e() {
            return this.f163559f;
        }

        @NotNull
        /* renamed from: f */
        public final ProtoBuf.Class m129148f() {
            return this.f163557d;
        }

        @NotNull
        /* renamed from: g */
        public final ProtoBuf.Class.Kind m129149g() {
            return this.f163560g;
        }

        /* renamed from: h */
        public final Class m129150h() {
            return this.f163558e;
        }

        /* renamed from: i */
        public final boolean m129151i() {
            return this.f163561h;
        }
    }

    /* compiled from: ProtoContainer.kt */
    public static final class Package extends ProtoContainer {

        /* renamed from: d */
        @NotNull
        public final FqName f163563d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Package(@NotNull FqName fqName, @NotNull NameResolver nameResolver, @NotNull TypeTable typeTable, SourceElement sourceElement) {
            super(nameResolver, typeTable, sourceElement, null);
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
            Intrinsics.checkNotNullParameter(typeTable, "typeTable");
            this.f163563d = fqName;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer
        @NotNull
        /* renamed from: a */
        public FqName mo129143a() {
            return this.f163563d;
        }
    }

    public /* synthetic */ ProtoContainer(NameResolver nameResolver, TypeTable typeTable, SourceElement sourceElement, DefaultConstructorMarker defaultConstructorMarker) {
        this(nameResolver, typeTable, sourceElement);
    }

    @NotNull
    /* renamed from: a */
    public abstract FqName mo129143a();

    @NotNull
    /* renamed from: b */
    public final NameResolver m129144b() {
        return this.f163554a;
    }

    /* renamed from: c */
    public final SourceElement m129145c() {
        return this.f163556c;
    }

    @NotNull
    /* renamed from: d */
    public final TypeTable m129146d() {
        return this.f163555b;
    }

    @NotNull
    public String toString() {
        return getClass().getSimpleName() + ": " + mo129143a();
    }

    public ProtoContainer(NameResolver nameResolver, TypeTable typeTable, SourceElement sourceElement) {
        this.f163554a = nameResolver;
        this.f163555b = typeTable;
        this.f163556c = sourceElement;
    }
}
