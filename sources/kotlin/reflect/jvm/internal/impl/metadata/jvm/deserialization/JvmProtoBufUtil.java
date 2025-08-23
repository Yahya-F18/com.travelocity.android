package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import org.jetbrains.annotations.NotNull;

/* compiled from: JvmProtoBufUtil.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class JvmProtoBufUtil {

    /* renamed from: a */
    @NotNull
    public static final JvmProtoBufUtil f162842a = new JvmProtoBufUtil();

    /* renamed from: b */
    @NotNull
    public static final ExtensionRegistryLite f162843b;

    static {
        ExtensionRegistryLite extensionRegistryLiteM128103d = ExtensionRegistryLite.m128103d();
        JvmProtoBuf.m127639a(extensionRegistryLiteM128103d);
        Intrinsics.checkNotNullExpressionValue(extensionRegistryLiteM128103d, "apply(...)");
        f162843b = extensionRegistryLiteM128103d;
    }

    private JvmProtoBufUtil() {
    }

    /* renamed from: d */
    public static /* synthetic */ JvmMemberSignature.Field m127823d(JvmProtoBufUtil jvmProtoBufUtil, ProtoBuf.Property property, NameResolver nameResolver, TypeTable typeTable, boolean z14, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            z14 = true;
        }
        return jvmProtoBufUtil.m127832c(property, nameResolver, typeTable, z14);
    }

    @JvmStatic
    /* renamed from: f */
    public static final boolean m127824f(@NotNull ProtoBuf.Property proto) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Flags.BooleanFlagField booleanFlagFieldM127806a = JvmFlags.f162820a.m127806a();
        Object objM128154p = proto.m128154p(JvmProtoBuf.f162729e);
        Intrinsics.checkNotNullExpressionValue(objM128154p, "getExtension(...)");
        Boolean boolMo127597d = booleanFlagFieldM127806a.mo127597d(((Number) objM128154p).intValue());
        Intrinsics.checkNotNullExpressionValue(boolMo127597d, "get(...)");
        return boolMo127597d.booleanValue();
    }

    @JvmStatic
    @NotNull
    /* renamed from: h */
    public static final Pair<JvmNameResolver, ProtoBuf.Class> m127825h(@NotNull byte[] bytes, @NotNull String[] strings) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        return new Pair<>(f162842a.m127835k(byteArrayInputStream, strings), ProtoBuf.Class.m126658s1(byteArrayInputStream, f162843b));
    }

    @JvmStatic
    @NotNull
    /* renamed from: i */
    public static final Pair<JvmNameResolver, ProtoBuf.Class> m127826i(@NotNull String[] data, @NotNull String[] strings) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(strings, "strings");
        byte[] bArrM127802e = BitEncoding.m127802e(data);
        Intrinsics.checkNotNullExpressionValue(bArrM127802e, "decodeBytes(...)");
        return m127825h(bArrM127802e, strings);
    }

    @JvmStatic
    @NotNull
    /* renamed from: j */
    public static final Pair<JvmNameResolver, ProtoBuf.Function> m127827j(@NotNull String[] data, @NotNull String[] strings) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(BitEncoding.m127802e(data));
        return new Pair<>(f162842a.m127835k(byteArrayInputStream, strings), ProtoBuf.Function.m126918A0(byteArrayInputStream, f162843b));
    }

    @JvmStatic
    @NotNull
    /* renamed from: l */
    public static final Pair<JvmNameResolver, ProtoBuf.Package> m127828l(@NotNull byte[] bytes, @NotNull String[] strings) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        return new Pair<>(f162842a.m127835k(byteArrayInputStream, strings), ProtoBuf.Package.m127012Z(byteArrayInputStream, f162843b));
    }

    @JvmStatic
    @NotNull
    /* renamed from: m */
    public static final Pair<JvmNameResolver, ProtoBuf.Package> m127829m(@NotNull String[] data, @NotNull String[] strings) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(strings, "strings");
        byte[] bArrM127802e = BitEncoding.m127802e(data);
        Intrinsics.checkNotNullExpressionValue(bArrM127802e, "decodeBytes(...)");
        return m127828l(bArrM127802e, strings);
    }

    @NotNull
    /* renamed from: a */
    public final ExtensionRegistryLite m127830a() {
        return f162843b;
    }

    /* renamed from: b */
    public final JvmMemberSignature.Method m127831b(@NotNull ProtoBuf.Constructor proto, @NotNull NameResolver nameResolver, @NotNull TypeTable typeTable) {
        String strE0;
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        GeneratedMessageLite.GeneratedExtension<ProtoBuf.Constructor, JvmProtoBuf.JvmMethodSignature> constructorSignature = JvmProtoBuf.f162725a;
        Intrinsics.checkNotNullExpressionValue(constructorSignature, "constructorSignature");
        JvmProtoBuf.JvmMethodSignature jvmMethodSignature = (JvmProtoBuf.JvmMethodSignature) ProtoBufUtilKt.m127611a(proto, constructorSignature);
        String string = (jvmMethodSignature == null || !jvmMethodSignature.m127677v()) ? "<init>" : nameResolver.getString(jvmMethodSignature.m127675t());
        if (jvmMethodSignature == null || !jvmMethodSignature.m127676u()) {
            List<ProtoBuf.ValueParameter> listM126770I = proto.m126770I();
            Intrinsics.checkNotNullExpressionValue(listM126770I, "getValueParameterList(...)");
            List<ProtoBuf.ValueParameter> list = listM126770I;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (ProtoBuf.ValueParameter valueParameter : list) {
                JvmProtoBufUtil jvmProtoBufUtil = f162842a;
                Intrinsics.m123812g(valueParameter);
                String strM127834g = jvmProtoBufUtil.m127834g(ProtoTypeTableUtilKt.m127629q(valueParameter, typeTable), nameResolver);
                if (strM127834g == null) {
                    return null;
                }
                arrayList.add(strM127834g);
            }
            strE0 = CollectionsKt.m123302E0(arrayList, "", "(", ")V", 0, null, null, 56, null);
        } else {
            strE0 = nameResolver.getString(jvmMethodSignature.m127674r());
        }
        return new JvmMemberSignature.Method(string, strE0);
    }

    /* renamed from: c */
    public final JvmMemberSignature.Field m127832c(@NotNull ProtoBuf.Property proto, @NotNull NameResolver nameResolver, @NotNull TypeTable typeTable, boolean z14) {
        String strM127834g;
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, JvmProtoBuf.JvmPropertySignature> propertySignature = JvmProtoBuf.f162728d;
        Intrinsics.checkNotNullExpressionValue(propertySignature, "propertySignature");
        JvmProtoBuf.JvmPropertySignature jvmPropertySignature = (JvmProtoBuf.JvmPropertySignature) ProtoBufUtilKt.m127611a(proto, propertySignature);
        if (jvmPropertySignature == null) {
            return null;
        }
        JvmProtoBuf.JvmFieldSignature jvmFieldSignatureM127709w = jvmPropertySignature.m127702B() ? jvmPropertySignature.m127709w() : null;
        if (jvmFieldSignatureM127709w == null && z14) {
            return null;
        }
        int iM127115Y = (jvmFieldSignatureM127709w == null || !jvmFieldSignatureM127709w.m127652v()) ? proto.m127115Y() : jvmFieldSignatureM127709w.m127650t();
        if (jvmFieldSignatureM127709w == null || !jvmFieldSignatureM127709w.m127651u()) {
            strM127834g = m127834g(ProtoTypeTableUtilKt.m127626n(proto, typeTable), nameResolver);
            if (strM127834g == null) {
                return null;
            }
        } else {
            strM127834g = nameResolver.getString(jvmFieldSignatureM127709w.m127649r());
        }
        return new JvmMemberSignature.Field(nameResolver.getString(iM127115Y), strM127834g);
    }

    /* renamed from: e */
    public final JvmMemberSignature.Method m127833e(@NotNull ProtoBuf.Function proto, @NotNull NameResolver nameResolver, @NotNull TypeTable typeTable) {
        String string;
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        GeneratedMessageLite.GeneratedExtension<ProtoBuf.Function, JvmProtoBuf.JvmMethodSignature> methodSignature = JvmProtoBuf.f162726b;
        Intrinsics.checkNotNullExpressionValue(methodSignature, "methodSignature");
        JvmProtoBuf.JvmMethodSignature jvmMethodSignature = (JvmProtoBuf.JvmMethodSignature) ProtoBufUtilKt.m127611a(proto, methodSignature);
        int iM126951Z = (jvmMethodSignature == null || !jvmMethodSignature.m127677v()) ? proto.m126951Z() : jvmMethodSignature.m127675t();
        if (jvmMethodSignature == null || !jvmMethodSignature.m127676u()) {
            List listM123531r = C41063f.m123531r(ProtoTypeTableUtilKt.m127623k(proto, typeTable));
            List<ProtoBuf.ValueParameter> listM126963l0 = proto.m126963l0();
            Intrinsics.checkNotNullExpressionValue(listM126963l0, "getValueParameterList(...)");
            List<ProtoBuf.ValueParameter> list = listM126963l0;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (ProtoBuf.ValueParameter valueParameter : list) {
                Intrinsics.m123812g(valueParameter);
                arrayList.add(ProtoTypeTableUtilKt.m127629q(valueParameter, typeTable));
            }
            List listV0 = CollectionsKt.m123319V0(listM123531r, arrayList);
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listV0, 10));
            Iterator it = listV0.iterator();
            while (it.hasNext()) {
                String strM127834g = f162842a.m127834g((ProtoBuf.Type) it.next(), nameResolver);
                if (strM127834g == null) {
                    return null;
                }
                arrayList2.add(strM127834g);
            }
            String strM127834g2 = m127834g(ProtoTypeTableUtilKt.m127625m(proto, typeTable), nameResolver);
            if (strM127834g2 == null) {
                return null;
            }
            string = CollectionsKt.m123302E0(arrayList2, "", "(", ")", 0, null, null, 56, null) + strM127834g2;
        } else {
            string = nameResolver.getString(jvmMethodSignature.m127674r());
        }
        return new JvmMemberSignature.Method(nameResolver.getString(iM126951Z), string);
    }

    /* renamed from: g */
    public final String m127834g(ProtoBuf.Type type, NameResolver nameResolver) {
        if (type.m127275h0()) {
            return ClassMapperLite.m127805b(nameResolver.mo127608a(type.m127261S()));
        }
        return null;
    }

    /* renamed from: k */
    public final JvmNameResolver m127835k(InputStream inputStream, String[] strArr) throws IOException {
        JvmProtoBuf.StringTableTypes stringTableTypesM127736z = JvmProtoBuf.StringTableTypes.m127736z(inputStream, f162843b);
        Intrinsics.checkNotNullExpressionValue(stringTableTypesM127736z, "parseDelimitedFrom(...)");
        return new JvmNameResolver(stringTableTypesM127736z, strArr);
    }
}
