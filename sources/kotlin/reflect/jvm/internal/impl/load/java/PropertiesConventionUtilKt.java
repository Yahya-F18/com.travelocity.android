package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: propertiesConventionUtil.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class PropertiesConventionUtilKt {
    @NotNull
    /* renamed from: a */
    public static final List<Name> m125619a(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String strM127888b = name.m127888b();
        Intrinsics.checkNotNullExpressionValue(strM127888b, "asString(...)");
        return JvmAbi.m125594c(strM127888b) ? C41063f.m123531r(m125620b(name)) : JvmAbi.m125595d(strM127888b) ? m125624f(name) : BuiltinSpecialProperties.f161511a.m125516b(name);
    }

    /* renamed from: b */
    public static final Name m125620b(@NotNull Name methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Name nameM125623e = m125623e(methodName, "get", false, null, 12, null);
        return nameM125623e == null ? m125623e(methodName, "is", false, null, 8, null) : nameM125623e;
    }

    /* renamed from: c */
    public static final Name m125621c(@NotNull Name methodName, boolean z14) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        return m125623e(methodName, "set", false, z14 ? "is" : null, 4, null);
    }

    /* renamed from: d */
    public static final Name m125622d(Name name, String str, boolean z14, String str2) {
        if (name.m127891p()) {
            return null;
        }
        String strM127890k = name.m127890k();
        Intrinsics.checkNotNullExpressionValue(strM127890k, "getIdentifier(...)");
        if (!C41405k.m130413P(strM127890k, str, false, 2, null) || strM127890k.length() == str.length()) {
            return null;
        }
        char cCharAt = strM127890k.charAt(str.length());
        if ('a' <= cCharAt && cCharAt < '{') {
            return null;
        }
        if (str2 != null) {
            return Name.m127885m(str2 + StringsKt.m130280D0(strM127890k, str));
        }
        if (!z14) {
            return name;
        }
        String strM130017c = CapitalizeDecapitalizeKt.m130017c(StringsKt.m130280D0(strM127890k, str), true);
        if (Name.m127886q(strM130017c)) {
            return Name.m127885m(strM130017c);
        }
        return null;
    }

    /* renamed from: e */
    public static /* synthetic */ Name m125623e(Name name, String str, boolean z14, String str2, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = true;
        }
        if ((i14 & 8) != 0) {
            str2 = null;
        }
        return m125622d(name, str, z14, str2);
    }

    @NotNull
    /* renamed from: f */
    public static final List<Name> m125624f(@NotNull Name methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        return C41063f.m123532s(m125621c(methodName, false), m125621c(methodName, true));
    }
}
