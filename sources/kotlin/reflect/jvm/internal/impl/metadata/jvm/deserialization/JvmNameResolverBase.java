package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import org.jetbrains.annotations.NotNull;

/* compiled from: JvmNameResolverBase.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public class JvmNameResolverBase implements NameResolver {

    /* renamed from: d */
    @NotNull
    public static final Companion f162834d = new Companion(null);

    /* renamed from: e */
    @NotNull
    public static final String f162835e;

    /* renamed from: f */
    @NotNull
    public static final List<String> f162836f;

    /* renamed from: g */
    @NotNull
    public static final Map<String, Integer> f162837g;

    /* renamed from: a */
    @NotNull
    public final String[] f162838a;

    /* renamed from: b */
    @NotNull
    public final Set<Integer> f162839b;

    /* renamed from: c */
    @NotNull
    public final List<JvmProtoBuf.StringTableTypes.Record> f162840c;

    /* compiled from: JvmNameResolverBase.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: JvmNameResolverBase.kt */
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f162841a;

        static {
            int[] iArr = new int[JvmProtoBuf.StringTableTypes.Record.Operation.values().length];
            try {
                iArr[JvmProtoBuf.StringTableTypes.Record.Operation.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JvmProtoBuf.StringTableTypes.Record.Operation.INTERNAL_TO_CLASS_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[JvmProtoBuf.StringTableTypes.Record.Operation.DESC_TO_CLASS_ID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f162841a = iArr;
        }
    }

    static {
        String strE0 = CollectionsKt.m123302E0(C41063f.m123530q('k', 'o', 't', 'l', 'i', 'n'), "", null, null, 0, null, null, 62, null);
        f162835e = strE0;
        List<String> listM123530q = C41063f.m123530q(strE0 + "/Any", strE0 + "/Nothing", strE0 + "/Unit", strE0 + "/Throwable", strE0 + "/Number", strE0 + "/Byte", strE0 + "/Double", strE0 + "/Float", strE0 + "/Int", strE0 + "/Long", strE0 + "/Short", strE0 + "/Boolean", strE0 + "/Char", strE0 + "/CharSequence", strE0 + "/String", strE0 + "/Comparable", strE0 + "/Enum", strE0 + "/Array", strE0 + "/ByteArray", strE0 + "/DoubleArray", strE0 + "/FloatArray", strE0 + "/IntArray", strE0 + "/LongArray", strE0 + "/ShortArray", strE0 + "/BooleanArray", strE0 + "/CharArray", strE0 + "/Cloneable", strE0 + "/Annotation", strE0 + "/collections/Iterable", strE0 + "/collections/MutableIterable", strE0 + "/collections/Collection", strE0 + "/collections/MutableCollection", strE0 + "/collections/List", strE0 + "/collections/MutableList", strE0 + "/collections/Set", strE0 + "/collections/MutableSet", strE0 + "/collections/Map", strE0 + "/collections/MutableMap", strE0 + "/collections/Map.Entry", strE0 + "/collections/MutableMap.MutableEntry", strE0 + "/collections/Iterator", strE0 + "/collections/MutableIterator", strE0 + "/collections/ListIterator", strE0 + "/collections/MutableListIterator");
        f162836f = listM123530q;
        Iterable<IndexedValue> iterableA1 = CollectionsKt.m123297A1(listM123530q);
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(iterableA1, 10)), 16));
        for (IndexedValue indexedValue : iterableA1) {
            linkedHashMap.put((String) indexedValue.m123385d(), Integer.valueOf(indexedValue.m123384c()));
        }
        f162837g = linkedHashMap;
    }

    public JvmNameResolverBase(@NotNull String[] strings, @NotNull Set<Integer> localNameIndices, @NotNull List<JvmProtoBuf.StringTableTypes.Record> records) {
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(localNameIndices, "localNameIndices");
        Intrinsics.checkNotNullParameter(records, "records");
        this.f162838a = strings;
        this.f162839b = localNameIndices;
        this.f162840c = records;
    }

    @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    @NotNull
    /* renamed from: a */
    public String mo127608a(int i14) {
        return getString(i14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    /* renamed from: b */
    public boolean mo127609b(int i14) {
        return this.f162839b.contains(Integer.valueOf(i14));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    @Override // kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getString(int r14) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmNameResolverBase.getString(int):java.lang.String");
    }
}
