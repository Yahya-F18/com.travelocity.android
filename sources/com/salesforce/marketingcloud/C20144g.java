package com.salesforce.marketingcloud;

import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.salesforce.marketingcloud.g */
/* loaded from: classes11.dex */
public final class C20144g {

    /* renamed from: b */
    private static final int f68664b = 23;

    /* renamed from: c */
    private static String f68665c;

    /* renamed from: d */
    private static String f68666d;

    /* renamed from: e */
    private static String f68667e;

    /* renamed from: g */
    private static MCLogListener f68669g;

    /* renamed from: a */
    @NotNull
    public static final C20144g f68663a = new C20144g();

    /* renamed from: f */
    private static int f68668f = 6;

    /* renamed from: com.salesforce.marketingcloud.g$a */
    public static final class a extends Lambda implements Function0<String> {

        /* renamed from: a */
        final /* synthetic */ String f68670a;

        /* renamed from: b */
        final /* synthetic */ Object[] f68671b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Object[] objArr) {
            super(0);
            this.f68670a = str;
            this.f68671b = objArr;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            C20144g c20144g = C20144g.f68663a;
            String str = this.f68670a;
            Object[] objArr = this.f68671b;
            return c20144g.m57919a(str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    /* renamed from: com.salesforce.marketingcloud.g$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: a */
        final /* synthetic */ String f68672a;

        /* renamed from: b */
        final /* synthetic */ Object[] f68673b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Object[] objArr) {
            super(0);
            this.f68672a = str;
            this.f68673b = objArr;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            C20144g c20144g = C20144g.f68663a;
            String str = this.f68672a;
            Object[] objArr = this.f68673b;
            return c20144g.m57919a(str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    /* renamed from: com.salesforce.marketingcloud.g$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: a */
        final /* synthetic */ String f68674a;

        /* renamed from: b */
        final /* synthetic */ Object[] f68675b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, Object[] objArr) {
            super(0);
            this.f68674a = str;
            this.f68675b = objArr;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            C20144g c20144g = C20144g.f68663a;
            String str = this.f68674a;
            Object[] objArr = this.f68675b;
            return c20144g.m57919a(str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    /* renamed from: com.salesforce.marketingcloud.g$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: a */
        final /* synthetic */ String f68676a;

        /* renamed from: b */
        final /* synthetic */ Object[] f68677b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, Object[] objArr) {
            super(0);
            this.f68676a = str;
            this.f68677b = objArr;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            C20144g c20144g = C20144g.f68663a;
            String str = this.f68676a;
            Object[] objArr = this.f68677b;
            return c20144g.m57919a(str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    /* renamed from: com.salesforce.marketingcloud.g$e */
    public static final class e extends Lambda implements Function0<String> {

        /* renamed from: a */
        final /* synthetic */ Function0<String> f68678a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Function0<String> function0) {
            super(0);
            this.f68678a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            String strInvoke = this.f68678a.invoke();
            return ((Object) strInvoke) + " - Sdk Version: " + MarketingCloudSdk.getSdkVersionName();
        }
    }

    /* renamed from: com.salesforce.marketingcloud.g$f */
    public static final class f extends Lambda implements Function0<String> {

        /* renamed from: a */
        final /* synthetic */ String f68679a;

        /* renamed from: b */
        final /* synthetic */ Object[] f68680b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, Object[] objArr) {
            super(0);
            this.f68679a = str;
            this.f68680b = objArr;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            C20144g c20144g = C20144g.f68663a;
            String str = this.f68679a;
            Object[] objArr = this.f68680b;
            return c20144g.m57919a(str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    /* renamed from: com.salesforce.marketingcloud.g$g */
    public static final class g extends Lambda implements Function0<String> {

        /* renamed from: a */
        final /* synthetic */ String f68681a;

        /* renamed from: b */
        final /* synthetic */ Object[] f68682b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, Object[] objArr) {
            super(0);
            this.f68681a = str;
            this.f68682b = objArr;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            C20144g c20144g = C20144g.f68663a;
            String str = this.f68681a;
            Object[] objArr = this.f68682b;
            return c20144g.m57919a(str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    /* renamed from: com.salesforce.marketingcloud.g$h */
    public static final class h extends Lambda implements Function0<String> {

        /* renamed from: a */
        final /* synthetic */ String f68683a;

        /* renamed from: b */
        final /* synthetic */ Object[] f68684b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, Object[] objArr) {
            super(0);
            this.f68683a = str;
            this.f68684b = objArr;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            C20144g c20144g = C20144g.f68663a;
            String str = this.f68683a;
            Object[] objArr = this.f68684b;
            return c20144g.m57919a(str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    /* renamed from: com.salesforce.marketingcloud.g$i */
    public static final class i extends Lambda implements Function0<String> {

        /* renamed from: a */
        final /* synthetic */ String f68685a;

        /* renamed from: b */
        final /* synthetic */ Object[] f68686b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, Object[] objArr) {
            super(0);
            this.f68685a = str;
            this.f68686b = objArr;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            C20144g c20144g = C20144g.f68663a;
            String str = this.f68685a;
            Object[] objArr = this.f68686b;
            return c20144g.m57919a(str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    /* renamed from: com.salesforce.marketingcloud.g$j */
    public static final class j extends Lambda implements Function0<String> {

        /* renamed from: a */
        final /* synthetic */ String f68687a;

        /* renamed from: b */
        final /* synthetic */ Object[] f68688b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, Object[] objArr) {
            super(0);
            this.f68687a = str;
            this.f68688b = objArr;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            C20144g c20144g = C20144g.f68663a;
            String str = this.f68687a;
            Object[] objArr = this.f68688b;
            return c20144g.m57919a(str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    /* renamed from: com.salesforce.marketingcloud.g$k */
    public static final class k extends Lambda implements Function0<String> {

        /* renamed from: a */
        final /* synthetic */ String f68689a;

        /* renamed from: b */
        final /* synthetic */ Object[] f68690b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, Object[] objArr) {
            super(0);
            this.f68689a = str;
            this.f68690b = objArr;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            C20144g c20144g = C20144g.f68663a;
            String str = this.f68689a;
            Object[] objArr = this.f68690b;
            return c20144g.m57919a(str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    private C20144g() {
    }

    @JvmName
    /* renamed from: a */
    public final void m57942a(@NotNull String tag, Throwable th4, @NotNull Function0<String> lazyMsg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(lazyMsg, "lazyMsg");
        m57920a(3, tag, th4, lazyMsg);
    }

    @JvmName
    /* renamed from: b */
    public final void m57944b(@NotNull String tag, Throwable th4, @NotNull Function0<String> lazyMsg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(lazyMsg, "lazyMsg");
        m57920a(6, tag, th4, new e(lazyMsg));
    }

    @JvmName
    /* renamed from: c */
    public final void m57945c(@NotNull String tag, Throwable th4, @NotNull Function0<String> lazyMsg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(lazyMsg, "lazyMsg");
        m57920a(4, tag, th4, lazyMsg);
    }

    @JvmName
    /* renamed from: d */
    public final void m57946d(@NotNull String tag, Throwable th4, @NotNull Function0<String> lazyMsg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(lazyMsg, "lazyMsg");
        m57920a(2, tag, th4, lazyMsg);
    }

    @JvmName
    /* renamed from: e */
    public final void m57947e(@NotNull String tag, Throwable th4, @NotNull Function0<String> lazyMsg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(lazyMsg, "lazyMsg");
        m57920a(5, tag, th4, lazyMsg);
    }

    /* renamed from: a */
    public static /* synthetic */ void m57921a(C20144g c20144g, String str, Throwable th4, Function0 function0, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            th4 = null;
        }
        c20144g.m57942a(str, th4, (Function0<String>) function0);
    }

    /* renamed from: b */
    public static /* synthetic */ void m57926b(C20144g c20144g, String str, Throwable th4, Function0 function0, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            th4 = null;
        }
        c20144g.m57944b(str, th4, (Function0<String>) function0);
    }

    /* renamed from: c */
    public static /* synthetic */ void m57930c(C20144g c20144g, String str, Throwable th4, Function0 function0, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            th4 = null;
        }
        c20144g.m57945c(str, th4, (Function0<String>) function0);
    }

    /* renamed from: d */
    public static /* synthetic */ void m57933d(C20144g c20144g, String str, Throwable th4, Function0 function0, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            th4 = null;
        }
        c20144g.m57946d(str, th4, (Function0<String>) function0);
    }

    /* renamed from: e */
    public static /* synthetic */ void m57936e(C20144g c20144g, String str, Throwable th4, Function0 function0, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            th4 = null;
        }
        c20144g.m57947e(str, th4, (Function0<String>) function0);
    }

    @Deprecated
    @JvmStatic
    /* renamed from: b */
    public static final void m57927b(@NotNull String tag, @NotNull String msg, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(args, "args");
        m57926b(f68663a, tag, null, new c(msg, args), 2, null);
    }

    /* renamed from: c */
    private final String m57929c(String str) {
        if (!StringsKt.m130301U(str, "~!", false, 2, null)) {
            str = "~!" + str;
        }
        return str.length() <= 23 ? str : str.subSequence(0, 23).toString();
    }

    @Deprecated
    @JvmStatic
    /* renamed from: d */
    public static final void m57934d(@NotNull String tag, @NotNull String msg, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(args, "args");
        m57933d(f68663a, tag, null, new h(msg, args), 2, null);
    }

    @Deprecated
    @JvmStatic
    /* renamed from: e */
    public static final void m57937e(@NotNull String tag, @NotNull String msg, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(args, "args");
        m57936e(f68663a, tag, null, new j(msg, args), 2, null);
    }

    @JvmStatic
    @NotNull
    /* renamed from: a */
    public static final String m57918a(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return f68663a.m57929c(tag);
    }

    @Deprecated
    @JvmStatic
    /* renamed from: b */
    public static final void m57928b(@NotNull String tag, @NotNull Throwable throwable, @NotNull String msg, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(args, "args");
        f68663a.m57944b(tag, throwable, new d(msg, args));
    }

    @Deprecated
    @JvmStatic
    /* renamed from: c */
    public static final void m57931c(@NotNull String tag, @NotNull String msg, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(args, "args");
        m57930c(f68663a, tag, null, new f(msg, args), 2, null);
    }

    @Deprecated
    @JvmStatic
    /* renamed from: d */
    public static final void m57935d(@NotNull String tag, @NotNull Throwable throwable, @NotNull String msg, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(args, "args");
        f68663a.m57946d(tag, throwable, new i(msg, args));
    }

    @Deprecated
    @JvmStatic
    /* renamed from: e */
    public static final void m57938e(@NotNull String tag, @NotNull Throwable throwable, @NotNull String msg, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(args, "args");
        f68663a.m57947e(tag, throwable, new k(msg, args));
    }

    @Deprecated
    @JvmStatic
    /* renamed from: a */
    public static final void m57923a(@NotNull String tag, @NotNull String msg, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(args, "args");
        m57921a(f68663a, tag, null, new a(msg, args), 2, null);
    }

    /* renamed from: b */
    private final String m57925b(String str) {
        String str2;
        String strM130407J;
        String strM130407J2;
        if (TextUtils.getTrimmedLength(str) == 0) {
            return "Log message was empty";
        }
        String str3 = f68665c;
        if (str3 != null) {
            str2 = str;
            String strM130407J3 = C41405k.m130407J(str2, str3, "████████-████-████-████-████████████", false, 4, null);
            if (strM130407J3 != null) {
                str2 = strM130407J3;
            }
        } else {
            str2 = str;
        }
        String str4 = f68666d;
        String str5 = (str4 == null || (strM130407J2 = C41405k.m130407J(str2, str4, "███████████████████████", false, 4, null)) == null) ? str2 : strM130407J2;
        String str6 = f68667e;
        return (str6 == null || (strM130407J = C41405k.m130407J(str5, str6, "████████", false, 4, null)) == null) ? str5 : strM130407J;
    }

    @Deprecated
    @JvmStatic
    /* renamed from: c */
    public static final void m57932c(@NotNull String tag, @NotNull Throwable throwable, @NotNull String msg, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(args, "args");
        f68663a.m57945c(tag, throwable, new g(msg, args));
    }

    @Deprecated
    @JvmStatic
    /* renamed from: a */
    public static final void m57924a(@NotNull String tag, @NotNull Throwable throwable, @NotNull String msg, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(args, "args");
        f68663a.m57942a(tag, throwable, new b(msg, args));
    }

    /* renamed from: b */
    public final int m57943b() {
        return f68668f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final String m57919a(String str, Object... objArr) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        Locale locale = Locale.ENGLISH;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        String str2 = String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.checkNotNullExpressionValue(str2, "format(locale, format, *args)");
        return str2;
    }

    /* renamed from: a */
    public final MCLogListener m57939a() {
        return f68669g;
    }

    /* renamed from: a */
    private final void m57920a(int i14, String str, Throwable th4, Function0<String> function0) {
        MCLogListener mCLogListener = f68669g;
        if (mCLogListener == null || i14 < f68668f) {
            return;
        }
        try {
            mCLogListener.out(i14, m57929c(str), m57925b(function0.invoke()), th4);
        } catch (Exception e14) {
            Log.e("~!Logger", "Exception was thrown by " + mCLogListener.getClass().getName(), e14);
        }
    }

    /* renamed from: a */
    public final void m57941a(MCLogListener mCLogListener) {
        f68669g = mCLogListener;
    }

    /* renamed from: a */
    public final void m57940a(int i14) {
        f68668f = i14;
    }

    @JvmStatic
    /* renamed from: a */
    public static final void m57922a(String str, String str2, String str3) {
        f68665c = str;
        f68666d = str2;
        f68667e = str3;
    }
}
