package kotlin.reflect.jvm.internal.impl.name;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;

/* compiled from: StandardClassIds.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class StandardClassIdsKt {
    /* renamed from: k */
    public static final ClassId m127920k(String str) {
        FqName fqNameM127897b = StandardClassIds.f162928a.m127897b();
        Name nameM127885m = Name.m127885m(str);
        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
        return new ClassId(fqNameM127897b, nameM127885m);
    }

    /* renamed from: l */
    public static final ClassId m127921l(String str) {
        FqName fqNameM127901f = StandardClassIds.f162928a.m127901f();
        Name nameM127885m = Name.m127885m(str);
        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
        return new ClassId(fqNameM127901f, nameM127885m);
    }

    /* renamed from: m */
    public static final ClassId m127922m(String str) {
        FqName fqNameM127898c = StandardClassIds.f162928a.m127898c();
        Name nameM127885m = Name.m127885m(str);
        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
        return new ClassId(fqNameM127898c, nameM127885m);
    }

    /* renamed from: n */
    public static final ClassId m127923n(String str) {
        FqName fqNameM127899d = StandardClassIds.f162928a.m127899d();
        Name nameM127885m = Name.m127885m(str);
        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
        return new ClassId(fqNameM127899d, nameM127885m);
    }

    /* renamed from: o */
    public static final ClassId m127924o(String str) {
        FqName fqNameM127900e = StandardClassIds.f162928a.m127900e();
        Name nameM127885m = Name.m127885m(str);
        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
        return new ClassId(fqNameM127900e, nameM127885m);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: p */
    public static final <K, V> Map<V, K> m127925p(Map<K, ? extends V> map) {
        Set<Map.Entry<K, ? extends V>> setEntrySet = map.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(setEntrySet, 10)), 16));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Pair pairM122991a = TuplesKt.m122991a(entry.getValue(), entry.getKey());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        return linkedHashMap;
    }

    /* renamed from: q */
    public static final ClassId m127926q(Name name) {
        StandardClassIds standardClassIds = StandardClassIds.f162928a;
        FqName fqNameM127843f = standardClassIds.m127896a().m127843f();
        Name nameM127885m = Name.m127885m(name.m127890k() + standardClassIds.m127896a().m127845h().m127890k());
        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
        return new ClassId(fqNameM127843f, nameM127885m);
    }

    /* renamed from: r */
    public static final ClassId m127927r(String str) {
        FqName fqNameM127902g = StandardClassIds.f162928a.m127902g();
        Name nameM127885m = Name.m127885m(str);
        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
        return new ClassId(fqNameM127902g, nameM127885m);
    }

    /* renamed from: s */
    public static final ClassId m127928s(String str) {
        FqName fqNameM127903h = StandardClassIds.f162928a.m127903h();
        Name nameM127885m = Name.m127885m(str);
        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
        return new ClassId(fqNameM127903h, nameM127885m);
    }

    /* renamed from: t */
    public static final ClassId m127929t(ClassId classId) {
        FqName fqNameM127901f = StandardClassIds.f162928a.m127901f();
        Name nameM127885m = Name.m127885m('U' + classId.m127845h().m127890k());
        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
        return new ClassId(fqNameM127901f, nameM127885m);
    }
}
