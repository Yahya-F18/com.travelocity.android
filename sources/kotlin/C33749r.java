package kotlin;

import android.net.Uri;
import android.os.Bundle;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.C41405k;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavDeepLink.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010!\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\b\u0003\u0018\u0000 %2\u00020\u0001:\u0004'+\u001f,B'\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00022\n\u0010\u001c\u001a\u00060\u001aj\u0002`\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J1\u0010%\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u00022\b\u0010$\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b%\u0010&R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010*R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010(\u001a\u0004\b-\u0010*R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010/R \u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00105\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010(R\u001d\u00109\u001a\u0004\u0018\u00010\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u00106\u001a\u0004\b7\u00108R\u0016\u0010;\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010:R\u0016\u0010=\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u0018\u0010>\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010(R\u001d\u0010?\u001a\u0004\u0018\u00010\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u00106\u001a\u0004\b<\u00108R*\u0010E\u001a\u00020\u00142\u0006\u0010@\u001a\u00020\u00148G@@X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010:\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00020F8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b2\u0010G¨\u0006I"}, m122960d2 = {"Li7/r;", "", "", "uriPattern", "action", "mimeType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "h", "(Ljava/lang/String;)I", "Landroid/net/Uri;", "deepLink", "", "Li7/l;", Condition.JSON_PROPERTY_ARGUMENTS, "Landroid/os/Bundle;", PhoneLaunchActivity.TAG, "(Landroid/net/Uri;Ljava/util/Map;)Landroid/os/Bundle;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "uri", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "uriRegex", "Ljava/util/regex/Pattern;", "fillInPattern", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/regex/Pattern;)Z", "bundle", "name", "value", "argument", "m", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;Li7/l;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "k", "()Ljava/lang/String;", "b", "d", "g", "", "Ljava/util/List;", "", "Li7/r$d;", "e", "Ljava/util/Map;", "paramArgMap", "patternFinalRegex", "Lkotlin/Lazy;", "j", "()Ljava/util/regex/Pattern;", "pattern", "Z", "isParameterizedQuery", "i", "isSingleQueryParamValueOnly", "mimeTypeFinalRegex", "mimeTypePattern", "<set-?>", "l", "()Z", "setExactDeepLink$navigation_common_release", "(Z)V", "isExactDeepLink", "", "()Ljava/util/List;", "argumentsNames", "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: i7.r */
/* loaded from: classes12.dex */
public final class C33749r {

    /* renamed from: n */
    @java.lang.Deprecated
    public static final Pattern f127527n = Pattern.compile("^[a-zA-Z]+[+\\w\\-.]*:");

    /* renamed from: a, reason: from kotlin metadata */
    public final String uriPattern;

    /* renamed from: b, reason: from kotlin metadata */
    public final String action;

    /* renamed from: c, reason: from kotlin metadata */
    public final String mimeType;

    /* renamed from: f, reason: from kotlin metadata */
    public String patternFinalRegex;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean isParameterizedQuery;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean isSingleQueryParamValueOnly;

    /* renamed from: j, reason: from kotlin metadata */
    public String mimeTypeFinalRegex;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean isExactDeepLink;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<String> arguments = new ArrayList();

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Map<String, d> paramArgMap = new LinkedHashMap();

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Lazy pattern = LazyKt__LazyJVMKt.m122956b(new f());

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy mimeTypePattern = LazyKt__LazyJVMKt.m122956b(new e());

    /* compiled from: NavDeepLink.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00062\u00020\u0001:\u0001\rB\t\b\u0017¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0007J\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u000fR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Li7/r$a;", "", "<init>", "()V", "", "uriPattern", "d", "(Ljava/lang/String;)Li7/r$a;", "action", "b", "mimeType", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Li7/r;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Li7/r;", "Ljava/lang/String;", "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: i7.r$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public String uriPattern;

        /* renamed from: b, reason: from kotlin metadata */
        public String action;

        /* renamed from: c, reason: from kotlin metadata */
        public String mimeType;

        @NotNull
        /* renamed from: a */
        public final C33749r m100342a() {
            return new C33749r(this.uriPattern, this.action, this.mimeType);
        }

        @NotNull
        /* renamed from: b */
        public final a m100343b(@NotNull String action) {
            Intrinsics.checkNotNullParameter(action, "action");
            if (action.length() <= 0) {
                throw new IllegalArgumentException("The NavDeepLink cannot have an empty action.");
            }
            this.action = action;
            return this;
        }

        @NotNull
        /* renamed from: c */
        public final a m100344c(@NotNull String mimeType) {
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            this.mimeType = mimeType;
            return this;
        }

        @NotNull
        /* renamed from: d */
        public final a m100345d(@NotNull String uriPattern) {
            Intrinsics.checkNotNullParameter(uriPattern, "uriPattern");
            this.uriPattern = uriPattern;
            return this;
        }
    }

    /* compiled from: NavDeepLink.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\b\u0010\tR\"\u0010\u000f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u0005R\"\u0010\u0013\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u0005¨\u0006\u0014"}, m122960d2 = {"Li7/r$c;", "", "", "mimeType", "<init>", "(Ljava/lang/String;)V", "other", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/r$c;)I", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "setType", "type", "e", "b", "setSubType", "subType", "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: i7.r$c */
    public static final class c implements Comparable<c> {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public String type;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public String subType;

        public c(@NotNull String mimeType) {
            List listM123527n;
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            List<String> listM130255j = new Regex(AgentHeaderCreator.AGENT_DIVIDER).m130255j(mimeType, 0);
            if (listM130255j.isEmpty()) {
                listM123527n = C41063f.m123527n();
            } else {
                ListIterator<String> listIterator = listM130255j.listIterator(listM130255j.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        listM123527n = CollectionsKt.m123336i1(listM130255j, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listM123527n = C41063f.m123527n();
            }
            this.type = (String) listM123527n.get(0);
            this.subType = (String) listM123527n.get(1);
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(@NotNull c other) {
            Intrinsics.checkNotNullParameter(other, "other");
            int i14 = Intrinsics.m123810e(this.type, other.type) ? 2 : 0;
            return Intrinsics.m123810e(this.subType, other.subType) ? i14 + 1 : i14;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getSubType() {
            return this.subType;
        }

        @NotNull
        /* renamed from: i, reason: from getter */
        public final String getType() {
            return this.type;
        }
    }

    /* compiled from: NavDeepLink.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eR$\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\bR\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00148\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Li7/r$d;", "", "<init>", "()V", "", "name", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "b", "(I)Ljava/lang/String;", PhoneLaunchActivity.TAG, "()I", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "e", "paramRegex", "", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", Condition.JSON_PROPERTY_ARGUMENTS, "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: i7.r$d */
    public static final class d {

        /* renamed from: a, reason: from kotlin metadata */
        public String paramRegex;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final List<String> arguments = new ArrayList();

        /* renamed from: a */
        public final void m100349a(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.arguments.add(name);
        }

        @NotNull
        /* renamed from: b */
        public final String m100350b(int index) {
            return this.arguments.get(index);
        }

        @NotNull
        /* renamed from: c */
        public final List<String> m100351c() {
            return this.arguments;
        }

        /* renamed from: d, reason: from getter */
        public final String getParamRegex() {
            return this.paramRegex;
        }

        /* renamed from: e */
        public final void m100353e(String str) {
            this.paramRegex = str;
        }

        /* renamed from: f */
        public final int m100354f() {
            return this.arguments.size();
        }
    }

    /* compiled from: NavDeepLink.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ljava/util/regex/Pattern;", "g", "()Ljava/util/regex/Pattern;"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: i7.r$e */
    public static final class e extends Lambda implements Function0<Pattern> {
        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Pattern invoke() {
            String str = C33749r.this.mimeTypeFinalRegex;
            if (str != null) {
                return Pattern.compile(str);
            }
            return null;
        }
    }

    /* compiled from: NavDeepLink.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ljava/util/regex/Pattern;", "g", "()Ljava/util/regex/Pattern;"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: i7.r$f */
    public static final class f extends Lambda implements Function0<Pattern> {
        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Pattern invoke() {
            String str = C33749r.this.patternFinalRegex;
            if (str != null) {
                return Pattern.compile(str, 2);
            }
            return null;
        }
    }

    public C33749r(String str, String str2, String str3) {
        this.uriPattern = str;
        this.action = str2;
        this.mimeType = str3;
        if (str != null) {
            Uri uri = Uri.parse(str);
            this.isParameterizedQuery = uri.getQuery() != null;
            StringBuilder sb4 = new StringBuilder("^");
            if (!f127527n.matcher(str).find()) {
                sb4.append("http[s]?://");
            }
            Pattern fillInPattern = Pattern.compile("\\{(.+?)\\}");
            if (this.isParameterizedQuery) {
                Matcher matcher = Pattern.compile("(\\?)").matcher(str);
                if (matcher.find()) {
                    String strSubstring = str.substring(0, matcher.start());
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    Intrinsics.checkNotNullExpressionValue(fillInPattern, "fillInPattern");
                    this.isExactDeepLink = m100331c(strSubstring, sb4, fillInPattern);
                }
                for (String paramName : uri.getQueryParameterNames()) {
                    StringBuilder sb5 = new StringBuilder();
                    String queryParam = uri.getQueryParameter(paramName);
                    if (queryParam == null) {
                        this.isSingleQueryParamValueOnly = true;
                        queryParam = paramName;
                    }
                    Matcher matcher2 = fillInPattern.matcher(queryParam);
                    d dVar = new d();
                    int iEnd = 0;
                    while (matcher2.find()) {
                        String strGroup = matcher2.group(1);
                        if (strGroup == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        dVar.m100349a(strGroup);
                        Intrinsics.checkNotNullExpressionValue(queryParam, "queryParam");
                        String strSubstring2 = queryParam.substring(iEnd, matcher2.start());
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb5.append(Pattern.quote(strSubstring2));
                        sb5.append("(.+?)?");
                        iEnd = matcher2.end();
                    }
                    if (iEnd < queryParam.length()) {
                        Intrinsics.checkNotNullExpressionValue(queryParam, "queryParam");
                        String strSubstring3 = queryParam.substring(iEnd);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "this as java.lang.String).substring(startIndex)");
                        sb5.append(Pattern.quote(strSubstring3));
                    }
                    String string = sb5.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "argRegex.toString()");
                    dVar.m100353e(C41405k.m130407J(string, ".*", "\\E.*\\Q", false, 4, null));
                    Map<String, d> map = this.paramArgMap;
                    Intrinsics.checkNotNullExpressionValue(paramName, "paramName");
                    map.put(paramName, dVar);
                }
            } else {
                Intrinsics.checkNotNullExpressionValue(fillInPattern, "fillInPattern");
                this.isExactDeepLink = m100331c(str, sb4, fillInPattern);
            }
            String string2 = sb4.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "uriRegex.toString()");
            this.patternFinalRegex = C41405k.m130407J(string2, ".*", "\\E.*\\Q", false, 4, null);
        }
        if (this.mimeType != null) {
            if (!Pattern.compile("^[\\s\\S]+/[\\s\\S]+$").matcher(this.mimeType).matches()) {
                throw new IllegalArgumentException(("The given mimeType " + this.mimeType + " does not match to required \"type/subtype\" format").toString());
            }
            c cVar = new c(this.mimeType);
            this.mimeTypeFinalRegex = C41405k.m130407J("^(" + cVar.getType() + "|[*]+)/(" + cVar.getSubType() + "|[*]+)$", "*|[*]", "[\\s\\S]", false, 4, null);
        }
    }

    /* renamed from: c */
    public final boolean m100331c(String uri, StringBuilder uriRegex, Pattern fillInPattern) {
        Matcher matcher = fillInPattern.matcher(uri);
        boolean z14 = !StringsKt.m130301U(uri, ".*", false, 2, null);
        int iEnd = 0;
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (strGroup == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            this.arguments.add(strGroup);
            String strSubstring = uri.substring(iEnd, matcher.start());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            uriRegex.append(Pattern.quote(strSubstring));
            uriRegex.append("([^/]+?)");
            iEnd = matcher.end();
            z14 = false;
        }
        if (iEnd < uri.length()) {
            String strSubstring2 = uri.substring(iEnd);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
            uriRegex.append(Pattern.quote(strSubstring2));
        }
        uriRegex.append("($|(\\?(.)*)|(\\#(.)*))");
        return z14;
    }

    /* renamed from: d, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: e */
    public final List<String> m100333e() {
        List<String> list = this.arguments;
        Collection<d> collectionValues = this.paramArgMap.values();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, ((d) it.next()).m100351c());
        }
        return CollectionsKt.m123319V0(list, arrayList);
    }

    public boolean equals(Object other) {
        if (other != null && (other instanceof C33749r)) {
            C33749r c33749r = (C33749r) other;
            if (Intrinsics.m123810e(this.uriPattern, c33749r.uriPattern) && Intrinsics.m123810e(this.action, c33749r.action) && Intrinsics.m123810e(this.mimeType, c33749r.mimeType)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.os.Bundle, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* renamed from: f */
    public final Bundle m100334f(@NotNull Uri deepLink, @NotNull Map<String, C33740l> arguments) {
        Matcher matcher;
        ?? r16;
        String strGroup;
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Pattern patternM100338j = m100338j();
        ?? r44 = 0;
        r44 = 0;
        Matcher matcher2 = patternM100338j != null ? patternM100338j.matcher(deepLink.toString()) : null;
        if (matcher2 == null || !matcher2.matches()) {
            return null;
        }
        Bundle bundle = new Bundle();
        int size = this.arguments.size();
        int i14 = 0;
        while (i14 < size) {
            String str = this.arguments.get(i14);
            i14++;
            String value = Uri.decode(matcher2.group(i14));
            C33740l c33740l = arguments.get(str);
            try {
                Intrinsics.checkNotNullExpressionValue(value, "value");
            } catch (IllegalArgumentException unused) {
            }
            if (m100341m(bundle, str, value, c33740l)) {
                return null;
            }
        }
        if (this.isParameterizedQuery) {
            for (String str2 : this.paramArgMap.keySet()) {
                d dVar = this.paramArgMap.get(str2);
                String queryParameter = deepLink.getQueryParameter(str2);
                if (this.isSingleQueryParamValueOnly) {
                    String string = deepLink.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "deepLink.toString()");
                    String strD1 = StringsKt.m130320d1(string, '?', r44, 2, r44);
                    if (!Intrinsics.m123810e(strD1, string)) {
                        queryParameter = strD1;
                    }
                }
                if (queryParameter != null) {
                    Intrinsics.m123812g(dVar);
                    matcher = Pattern.compile(dVar.getParamRegex(), 32).matcher(queryParameter);
                    if (!matcher.matches()) {
                        return r44;
                    }
                } else {
                    matcher = r44;
                }
                Bundle bundle2 = new Bundle();
                try {
                    Intrinsics.m123812g(dVar);
                    int iM100354f = dVar.m100354f();
                    int i15 = 0;
                    String str3 = r44;
                    while (i15 < iM100354f) {
                        if (matcher != null) {
                            strGroup = matcher.group(i15 + 1);
                            if (strGroup == null) {
                                strGroup = "";
                            }
                        } else {
                            strGroup = str3;
                        }
                        String strM100350b = dVar.m100350b(i15);
                        C33740l c33740l2 = arguments.get(strM100350b);
                        if (strGroup != null) {
                            StringBuilder sb4 = new StringBuilder();
                            r16 = str3;
                            try {
                                sb4.append('{');
                                sb4.append(strM100350b);
                                sb4.append('}');
                                if (!Intrinsics.m123810e(strGroup, sb4.toString()) && m100341m(bundle2, strM100350b, strGroup, c33740l2)) {
                                    return r16;
                                }
                            } catch (IllegalArgumentException unused2) {
                                continue;
                            }
                        } else {
                            r16 = str3;
                        }
                        i15++;
                        str3 = r16;
                    }
                    r16 = str3;
                    bundle.putAll(bundle2);
                } catch (IllegalArgumentException unused3) {
                    r16 = r44;
                }
                r44 = r16;
            }
        }
        Bundle bundle3 = r44;
        for (Map.Entry<String, C33740l> entry : arguments.entrySet()) {
            String key = entry.getKey();
            C33740l value2 = entry.getValue();
            if (value2 != null && !value2.getIsNullable() && !value2.getIsDefaultValuePresent() && !bundle.containsKey(key)) {
                return bundle3;
            }
        }
        return bundle;
    }

    /* renamed from: g, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    /* renamed from: h */
    public final int m100336h(@NotNull String mimeType) {
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        if (this.mimeType == null) {
            return -1;
        }
        Pattern patternM100337i = m100337i();
        Intrinsics.m123812g(patternM100337i);
        if (patternM100337i.matcher(mimeType).matches()) {
            return new c(this.mimeType).compareTo(new c(mimeType));
        }
        return -1;
    }

    public int hashCode() {
        String str = this.uriPattern;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.action;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.mimeType;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    /* renamed from: i */
    public final Pattern m100337i() {
        return (Pattern) this.mimeTypePattern.getValue();
    }

    /* renamed from: j */
    public final Pattern m100338j() {
        return (Pattern) this.pattern.getValue();
    }

    /* renamed from: k, reason: from getter */
    public final String getUriPattern() {
        return this.uriPattern;
    }

    /* renamed from: l, reason: from getter */
    public final boolean getIsExactDeepLink() {
        return this.isExactDeepLink;
    }

    /* renamed from: m */
    public final boolean m100341m(Bundle bundle, String name, String value, C33740l argument) {
        if (argument != null) {
            argument.m100182a().m100098d(bundle, name, value);
            return false;
        }
        bundle.putString(name, value);
        return false;
    }
}
