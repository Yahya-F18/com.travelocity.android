package kotlin.reflect.jvm.internal.impl.name;

import dv3.EnumC23293a;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: FqNamesUtil.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class FqNamesUtilKt {

    /* compiled from: FqNamesUtil.kt */
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f162866a;

        static {
            int[] iArr = new int[EnumC23293a.values().length];
            try {
                iArr[EnumC23293a.f81244d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC23293a.f81246f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC23293a.f81245e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f162866a = iArr;
        }
    }

    /* renamed from: a */
    public static final <V> V m127876a(@NotNull FqName fqName, @NotNull Map<FqName, ? extends V> values) {
        Object next;
        Intrinsics.checkNotNullParameter(fqName, "<this>");
        Intrinsics.checkNotNullParameter(values, "values");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<FqName, ? extends V> entry : values.entrySet()) {
            FqName key = entry.getKey();
            if (Intrinsics.m123810e(fqName, key) || m127877b(fqName, key)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.isEmpty()) {
            linkedHashMap = null;
        }
        if (linkedHashMap == null) {
            return null;
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int length = m127882g((FqName) ((Map.Entry) next).getKey(), fqName).m127853b().length();
                do {
                    Object next2 = it.next();
                    int length2 = m127882g((FqName) ((Map.Entry) next2).getKey(), fqName).m127853b().length();
                    if (length > length2) {
                        next = next2;
                        length = length2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry2 = (Map.Entry) next;
        if (entry2 != null) {
            return (V) entry2.getValue();
        }
        return null;
    }

    /* renamed from: b */
    public static final boolean m127877b(@NotNull FqName fqName, @NotNull FqName packageName) {
        Intrinsics.checkNotNullParameter(fqName, "<this>");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return Intrinsics.m123810e(m127881f(fqName), packageName);
    }

    /* renamed from: c */
    public static final boolean m127878c(String str, String str2) {
        return C41405k.m130413P(str, str2, false, 2, null) && str.charAt(str2.length()) == '.';
    }

    /* renamed from: d */
    public static final boolean m127879d(@NotNull FqName fqName, @NotNull FqName packageName) {
        Intrinsics.checkNotNullParameter(fqName, "<this>");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (Intrinsics.m123810e(fqName, packageName) || packageName.m127855d()) {
            return true;
        }
        String strM127853b = fqName.m127853b();
        Intrinsics.checkNotNullExpressionValue(strM127853b, "asString(...)");
        String strM127853b2 = packageName.m127853b();
        Intrinsics.checkNotNullExpressionValue(strM127853b2, "asString(...)");
        return m127878c(strM127853b, strM127853b2);
    }

    /* renamed from: e */
    public static final boolean m127880e(String str) {
        if (str == null) {
            return false;
        }
        EnumC23293a enumC23293a = EnumC23293a.f81244d;
        for (int i14 = 0; i14 < str.length(); i14++) {
            char cCharAt = str.charAt(i14);
            int i15 = WhenMappings.f162866a[enumC23293a.ordinal()];
            if (i15 == 1 || i15 == 2) {
                if (!Character.isJavaIdentifierStart(cCharAt)) {
                    return false;
                }
                enumC23293a = EnumC23293a.f81245e;
            } else {
                if (i15 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (cCharAt == '.') {
                    enumC23293a = EnumC23293a.f81246f;
                } else if (!Character.isJavaIdentifierPart(cCharAt)) {
                    return false;
                }
            }
        }
        return enumC23293a != EnumC23293a.f81246f;
    }

    /* renamed from: f */
    public static final FqName m127881f(@NotNull FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "<this>");
        if (fqName.m127855d()) {
            return null;
        }
        return fqName.m127856e();
    }

    @NotNull
    /* renamed from: g */
    public static final FqName m127882g(@NotNull FqName fqName, @NotNull FqName prefix) {
        Intrinsics.checkNotNullParameter(fqName, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        if (!m127879d(fqName, prefix) || prefix.m127855d()) {
            return fqName;
        }
        if (Intrinsics.m123810e(fqName, prefix)) {
            FqName ROOT = FqName.f162856c;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            return ROOT;
        }
        String strM127853b = fqName.m127853b();
        Intrinsics.checkNotNullExpressionValue(strM127853b, "asString(...)");
        String strSubstring = strM127853b.substring(prefix.m127853b().length() + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return new FqName(strSubstring);
    }
}
