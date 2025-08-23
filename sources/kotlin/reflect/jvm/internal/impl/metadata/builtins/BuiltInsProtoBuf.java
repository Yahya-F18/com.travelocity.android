package kotlin.reflect.jvm.internal.impl.metadata.builtins;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.WireFormat;

/* loaded from: classes11.dex */
public final class BuiltInsProtoBuf {

    /* renamed from: a */
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Package, Integer> f162655a = GeneratedMessageLite.m128141i(ProtoBuf.Package.m127008G(), 0, null, null, 151, WireFormat.FieldType.f163068j, Integer.class);

    /* renamed from: b */
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Class, List<ProtoBuf.Annotation>> f162656b;

    /* renamed from: c */
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Constructor, List<ProtoBuf.Annotation>> f162657c;

    /* renamed from: d */
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Function, List<ProtoBuf.Annotation>> f162658d;

    /* renamed from: e */
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, List<ProtoBuf.Annotation>> f162659e;

    /* renamed from: f */
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, List<ProtoBuf.Annotation>> f162660f;

    /* renamed from: g */
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, List<ProtoBuf.Annotation>> f162661g;

    /* renamed from: h */
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, ProtoBuf.Annotation.Argument.Value> f162662h;

    /* renamed from: i */
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.EnumEntry, List<ProtoBuf.Annotation>> f162663i;

    /* renamed from: j */
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.ValueParameter, List<ProtoBuf.Annotation>> f162664j;

    /* renamed from: k */
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Type, List<ProtoBuf.Annotation>> f162665k;

    /* renamed from: l */
    public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.TypeParameter, List<ProtoBuf.Annotation>> f162666l;

    static {
        ProtoBuf.Class classM126659u0 = ProtoBuf.Class.m126659u0();
        ProtoBuf.Annotation annotationM126499v = ProtoBuf.Annotation.m126499v();
        WireFormat.FieldType fieldType = WireFormat.FieldType.f163074p;
        f162656b = GeneratedMessageLite.m128140h(classM126659u0, annotationM126499v, null, 150, fieldType, false, ProtoBuf.Annotation.class);
        f162657c = GeneratedMessageLite.m128140h(ProtoBuf.Constructor.m126758D(), ProtoBuf.Annotation.m126499v(), null, 150, fieldType, false, ProtoBuf.Annotation.class);
        f162658d = GeneratedMessageLite.m128140h(ProtoBuf.Function.m126935W(), ProtoBuf.Annotation.m126499v(), null, 150, fieldType, false, ProtoBuf.Annotation.class);
        f162659e = GeneratedMessageLite.m128140h(ProtoBuf.Property.m127100U(), ProtoBuf.Annotation.m126499v(), null, 150, fieldType, false, ProtoBuf.Annotation.class);
        f162660f = GeneratedMessageLite.m128140h(ProtoBuf.Property.m127100U(), ProtoBuf.Annotation.m126499v(), null, 152, fieldType, false, ProtoBuf.Annotation.class);
        f162661g = GeneratedMessageLite.m128140h(ProtoBuf.Property.m127100U(), ProtoBuf.Annotation.m126499v(), null, 153, fieldType, false, ProtoBuf.Annotation.class);
        f162662h = GeneratedMessageLite.m128141i(ProtoBuf.Property.m127100U(), ProtoBuf.Annotation.Argument.Value.m126540H(), ProtoBuf.Annotation.Argument.Value.m126540H(), null, 151, fieldType, ProtoBuf.Annotation.Argument.Value.class);
        f162663i = GeneratedMessageLite.m128140h(ProtoBuf.EnumEntry.m126852z(), ProtoBuf.Annotation.m126499v(), null, 150, fieldType, false, ProtoBuf.Annotation.class);
        f162664j = GeneratedMessageLite.m128140h(ProtoBuf.ValueParameter.m127478E(), ProtoBuf.Annotation.m126499v(), null, 150, fieldType, false, ProtoBuf.Annotation.class);
        f162665k = GeneratedMessageLite.m128140h(ProtoBuf.Type.m127248T(), ProtoBuf.Annotation.m126499v(), null, 150, fieldType, false, ProtoBuf.Annotation.class);
        f162666l = GeneratedMessageLite.m128140h(ProtoBuf.TypeParameter.m127407G(), ProtoBuf.Annotation.m126499v(), null, 150, fieldType, false, ProtoBuf.Annotation.class);
    }

    /* renamed from: a */
    public static void m127586a(ExtensionRegistryLite extensionRegistryLite) {
        extensionRegistryLite.m128104a(f162655a);
        extensionRegistryLite.m128104a(f162656b);
        extensionRegistryLite.m128104a(f162657c);
        extensionRegistryLite.m128104a(f162658d);
        extensionRegistryLite.m128104a(f162659e);
        extensionRegistryLite.m128104a(f162660f);
        extensionRegistryLite.m128104a(f162661g);
        extensionRegistryLite.m128104a(f162662h);
        extensionRegistryLite.m128104a(f162663i);
        extensionRegistryLite.m128104a(f162664j);
        extensionRegistryLite.m128104a(f162665k);
        extensionRegistryLite.m128104a(f162666l);
    }
}
