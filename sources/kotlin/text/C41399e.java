package kotlin.text;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.internal.IntrinsicConstEvaluation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Indent.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\t\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\t\u0010\u0003\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u000e2\u0006\u0010\r\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"", "marginPrefix", "g", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "newIndent", "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Ljava/lang/String;", "d", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)I", ListElement.JSON_PROPERTY_INDENT, "Lkotlin/Function1;", "b", "(Ljava/lang/String;)Lkotlin/jvm/functions/Function1;", "kotlin-stdlib"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/text/StringsKt")
@SourceDebugExtension
/* renamed from: kotlin.text.e */
/* loaded from: classes11.dex */
public class C41399e extends C41398d {

    /* compiled from: Indent.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "line", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: kotlin.text.e$a */
    public static final class a extends Lambda implements Function1<String, String> {

        /* renamed from: d */
        public static final a f164515d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String line) {
            Intrinsics.checkNotNullParameter(line, "line");
            return line;
        }
    }

    /* compiled from: Indent.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "line", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: kotlin.text.e$b */
    public static final class b extends Lambda implements Function1<String, String> {

        /* renamed from: d */
        public final /* synthetic */ String f164516d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(1);
            this.f164516d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String line) {
            Intrinsics.checkNotNullParameter(line, "line");
            return this.f164516d + line;
        }
    }

    /* renamed from: b */
    public static final Function1<String, String> m130383b(String str) {
        return str.length() == 0 ? a.f164515d : new b(str);
    }

    /* renamed from: c */
    public static final int m130384c(String str) {
        int length = str.length();
        int i14 = 0;
        while (true) {
            if (i14 >= length) {
                i14 = -1;
                break;
            }
            if (!CharsKt__CharJVMKt.m130183b(str.charAt(i14))) {
                break;
            }
            i14++;
        }
        return i14 == -1 ? str.length() : i14;
    }

    @NotNull
    /* renamed from: d */
    public static final String m130385d(@NotNull String str, @NotNull String newIndent) {
        String strInvoke;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(newIndent, "newIndent");
        List<String> listM130355v0 = StringsKt__StringsKt.m130355v0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM130355v0) {
            if (!StringsKt__StringsKt.m130339n0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(m130384c((String) it.next())));
        }
        Integer num = (Integer) CollectionsKt.m123312O0(arrayList2);
        int i14 = 0;
        int iIntValue = num != null ? num.intValue() : 0;
        int length = str.length() + (newIndent.length() * listM130355v0.size());
        Function1<String, String> function1M130383b = m130383b(newIndent);
        int iM123529p = C41063f.m123529p(listM130355v0);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listM130355v0) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            String str2 = (String) obj2;
            if ((i14 == 0 || i14 == iM123529p) && StringsKt__StringsKt.m130339n0(str2)) {
                str2 = null;
            } else {
                String strM130422A1 = C41407m.m130422A1(str2, iIntValue);
                if (strM130422A1 != null && (strInvoke = function1M130383b.invoke(strM130422A1)) != null) {
                    str2 = strInvoke;
                }
            }
            if (str2 != null) {
                arrayList3.add(str2);
            }
            i14 = i15;
        }
        String string = ((StringBuilder) CollectionsKt___CollectionsKt.m123298B0(arrayList3, new StringBuilder(length), (124 & 2) != 0 ? ", " : "\n", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    /* renamed from: e */
    public static final String m130386e(@NotNull String str, @NotNull String newIndent, @NotNull String marginPrefix) {
        String str2;
        String strInvoke;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(newIndent, "newIndent");
        Intrinsics.checkNotNullParameter(marginPrefix, "marginPrefix");
        if (StringsKt__StringsKt.m130339n0(marginPrefix)) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List<String> listM130355v0 = StringsKt__StringsKt.m130355v0(str);
        int length = str.length() + (newIndent.length() * listM130355v0.size());
        Function1<String, String> function1M130383b = m130383b(newIndent);
        int iM123529p = C41063f.m123529p(listM130355v0);
        ArrayList arrayList = new ArrayList();
        int i14 = 0;
        for (Object obj : listM130355v0) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            String str3 = (String) obj;
            String strSubstring = null;
            if ((i14 == 0 || i14 == iM123529p) && StringsKt__StringsKt.m130339n0(str3)) {
                str2 = marginPrefix;
                str3 = null;
            } else {
                int length2 = str3.length();
                int i16 = 0;
                while (true) {
                    if (i16 >= length2) {
                        i16 = -1;
                        break;
                    }
                    if (!CharsKt__CharJVMKt.m130183b(str3.charAt(i16))) {
                        break;
                    }
                    i16++;
                }
                if (i16 == -1) {
                    str2 = marginPrefix;
                } else {
                    int i17 = i16;
                    str2 = marginPrefix;
                    if (C41405k.m130412O(str3, str2, i17, false, 4, null)) {
                        int length3 = str2.length() + i17;
                        Intrinsics.m123813h(str3, "null cannot be cast to non-null type java.lang.String");
                        strSubstring = str3.substring(length3);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    }
                }
                if (strSubstring != null && (strInvoke = function1M130383b.invoke(strSubstring)) != null) {
                    str3 = strInvoke;
                }
            }
            if (str3 != null) {
                arrayList.add(str3);
            }
            i14 = i15;
            marginPrefix = str2;
        }
        String string = ((StringBuilder) CollectionsKt___CollectionsKt.m123298B0(arrayList, new StringBuilder(length), (124 & 2) != 0 ? ", " : "\n", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @IntrinsicConstEvaluation
    @NotNull
    /* renamed from: f */
    public static String m130387f(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return m130385d(str, "");
    }

    @IntrinsicConstEvaluation
    @NotNull
    /* renamed from: g */
    public static final String m130388g(@NotNull String str, @NotNull String marginPrefix) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(marginPrefix, "marginPrefix");
        return m130386e(str, "", marginPrefix);
    }

    /* renamed from: h */
    public static /* synthetic */ String m130389h(String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str2 = "|";
        }
        return m130388g(str, str2);
    }
}
