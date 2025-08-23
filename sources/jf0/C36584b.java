package jf0;

import bf0.InterfaceC6448a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import gg0.C29926d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.CharRange;
import kotlin.text.C41407m;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: DatadogDataConstraints.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 (2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JW\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u00072\b\u0010\n\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00110\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00110\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001f\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010 R2\u0010'\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\"j\u0002`#0!8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0013\u0010$\u0012\u0004\b%\u0010&¨\u0006)"}, m122960d2 = {"Ljf0/b;", "Ljf0/a;", "Lbf0/a;", "internalLogger", "<init>", "(Lbf0/a;)V", "T", "", "", C20314k.a.f69536h, "keyPrefix", "attributesGroupName", "", "reservedKeys", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)Ljava/util/Map;", "", "timings", "b", "(Ljava/util/Map;)Ljava/util/Map;", "", "discardedCount", PhoneLaunchActivity.TAG, "(Ljava/lang/String;I)Ljava/lang/String;", "tag", "", "e", "(Ljava/lang/String;)Z", "rawKey", "prefixDotCount", "d", "Lbf0/a;", "", "Lkotlin/Function1;", "Lcom/datadog/android/core/internal/constraints/StringTransform;", "Ljava/util/List;", "getTagTransforms$annotations", "()V", "tagTransforms", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jf0.b */
/* loaded from: classes17.dex */
public final class C36584b implements InterfaceC36583a {

    /* renamed from: d */
    @NotNull
    public static final Set<String> f140347d = C41081x.m123634j("host", "device", "source", "service");

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<Function1<String, String>> tagTransforms;

    /* compiled from: DatadogDataConstraints.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: jf0.b$b */
    public static final class b extends Lambda implements Function1<String, String> {

        /* renamed from: d */
        public static final b f140350d = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(@NotNull String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String lowerCase = it.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }
    }

    /* compiled from: DatadogDataConstraints.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: jf0.b$c */
    public static final class c extends Lambda implements Function1<String, String> {

        /* renamed from: d */
        public static final c f140351d = new c();

        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(@NotNull String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            CharRange charRange = new CharRange('a', 'z');
            Character chM130425D1 = C41407m.m130425D1(it, 0);
            if (chM130425D1 == null || !charRange.m123925s(chM130425D1.charValue())) {
                return null;
            }
            return it;
        }
    }

    /* compiled from: DatadogDataConstraints.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: jf0.b$d */
    public static final class d extends Lambda implements Function1<String, String> {

        /* renamed from: d */
        public static final d f140352d = new d();

        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(@NotNull String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new Regex("[^a-z0-9_:./-]").replace(it, "_");
        }
    }

    /* compiled from: DatadogDataConstraints.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: jf0.b$e */
    public static final class e extends Lambda implements Function1<String, String> {

        /* renamed from: d */
        public static final e f140353d = new e();

        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(@NotNull String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (!StringsKt.m130311Z(it, ':', false, 2, null)) {
                return it;
            }
            String strSubstring = it.substring(0, StringsKt.m130323f0(it));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
    }

    /* compiled from: DatadogDataConstraints.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: jf0.b$f */
    public static final class f extends Lambda implements Function1<String, String> {

        /* renamed from: d */
        public static final f f140354d = new f();

        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(@NotNull String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.length() <= 200) {
                return it;
            }
            String strSubstring = it.substring(0, 200);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
    }

    /* compiled from: DatadogDataConstraints.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: jf0.b$g */
    public static final class g extends Lambda implements Function1<String, String> {
        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(@NotNull String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C36584b.this.m109257e(it)) {
                return null;
            }
            return it;
        }
    }

    /* compiled from: DatadogDataConstraints.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, m122960d2 = {"<anonymous>", "", "T", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: jf0.b$h */
    public static final class h extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f140356d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str) {
            super(0);
            this.f140356d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return this.f140356d;
        }
    }

    /* compiled from: DatadogDataConstraints.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, m122960d2 = {"<anonymous>", "", "T", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: jf0.b$i */
    public static final class i extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ Map.Entry<String, T> f140357d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(Map.Entry<String, ? extends T> entry) {
            super(0);
            this.f140357d = entry;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "\"" + this.f140357d + "\" is an invalid attribute, and was ignored.";
        }
    }

    /* compiled from: DatadogDataConstraints.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, m122960d2 = {"<anonymous>", "", "T", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: jf0.b$j */
    public static final class j extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ Map.Entry<String, T> f140358d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(Map.Entry<String, ? extends T> entry) {
            super(0);
            this.f140358d = entry;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "\"" + this.f140358d + "\" key was in the reservedKeys set, and was dropped.";
        }
    }

    /* compiled from: DatadogDataConstraints.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, m122960d2 = {"<anonymous>", "", "T", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: jf0.b$k */
    public static final class k extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ Map.Entry<String, T> f140359d;

        /* renamed from: e */
        public final /* synthetic */ String f140360e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(Map.Entry<String, ? extends T> entry, String str) {
            super(0);
            this.f140359d = entry;
            this.f140360e = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String key = this.f140359d.getKey();
            return "Key \"" + ((Object) key) + "\" was modified to \"" + this.f140360e + "\" to match our constraints.";
        }
    }

    /* compiled from: DatadogDataConstraints.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: jf0.b$l */
    public static final class l extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ Map.Entry<String, Long> f140361d;

        /* renamed from: e */
        public final /* synthetic */ String f140362e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Map.Entry<String, Long> entry, String str) {
            super(0);
            this.f140361d = entry;
            this.f140362e = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "Invalid timing name: %s, sanitized to: %s", Arrays.copyOf(new Object[]{this.f140361d.getKey(), this.f140362e}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    public C36584b(@NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.internalLogger = internalLogger;
        this.tagTransforms = C41063f.m123530q(b.f140350d, c.f140351d, d.f140352d, e.f140353d, f.f140354d, new g());
    }

    @Override // jf0.InterfaceC36583a
    @NotNull
    /* renamed from: a */
    public <T> Map<String, T> mo109252a(@NotNull Map<String, ? extends T> attributes, String keyPrefix, String attributesGroupName, @NotNull Set<String> reservedKeys) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(reservedKeys, "reservedKeys");
        int i14 = 0;
        if (keyPrefix != null) {
            int i15 = 0;
            while (i14 < keyPrefix.length()) {
                if (keyPrefix.charAt(i14) == '.') {
                    i15++;
                }
                i14++;
            }
            i14 = i15 + 1;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, ? extends T> entry : attributes.entrySet()) {
            Pair pairM122991a = null;
            if (entry.getKey() == null) {
                InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, new i(entry), null, false, null, 56, null);
            } else if (reservedKeys.contains(entry.getKey())) {
                InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, new j(entry), null, false, null, 56, null);
            } else {
                String strM109256d = m109256d(entry.getKey(), i14);
                if (!Intrinsics.m123810e(strM109256d, entry.getKey())) {
                    InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, new k(entry, strM109256d), null, false, null, 56, null);
                }
                pairM122991a = TuplesKt.m122991a(strM109256d, entry.getValue());
            }
            if (pairM122991a != null) {
                arrayList.add(pairM122991a);
            }
        }
        int size = arrayList.size() - 128;
        if (size > 0) {
            InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, new h(m109258f(attributesGroupName, size)), null, false, null, 56, null);
        }
        return C29926d.m89293b(CollectionsKt.m123336i1(arrayList, 128));
    }

    @Override // jf0.InterfaceC36583a
    @NotNull
    /* renamed from: b */
    public Map<String, Long> mo109253b(@NotNull Map<String, Long> timings) {
        Intrinsics.checkNotNullParameter(timings, "timings");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41076s.m123583e(timings.size()));
        Iterator<T> it = timings.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String strReplace = new Regex("[^a-zA-Z0-9\\-_.@$]").replace((CharSequence) entry.getKey(), "_");
            if (!Intrinsics.m123810e(strReplace, entry.getKey())) {
                InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, new l(entry, strReplace), null, false, null, 56, null);
            }
            linkedHashMap.put(strReplace, entry.getValue());
        }
        return C41077t.m123589B(linkedHashMap);
    }

    /* renamed from: d */
    public final String m109256d(String rawKey, int prefixDotCount) {
        ArrayList arrayList = new ArrayList(rawKey.length());
        for (int i14 = 0; i14 < rawKey.length(); i14++) {
            char cCharAt = rawKey.charAt(i14);
            if (cCharAt == '.' && (prefixDotCount = prefixDotCount + 1) > 9) {
                cCharAt = '_';
            }
            arrayList.add(Character.valueOf(cCharAt));
        }
        return new String(CollectionsKt.m123342l1(arrayList));
    }

    /* renamed from: e */
    public final boolean m109257e(String tag) {
        int iK0 = StringsKt.m130333k0(tag, ':', 0, false, 6, null);
        if (iK0 <= 0) {
            return false;
        }
        String strSubstring = tag.substring(0, iK0);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return f140347d.contains(strSubstring);
    }

    /* renamed from: f */
    public final String m109258f(String attributesGroupName, int discardedCount) {
        if (attributesGroupName == null) {
            return "Too many attributes were added, " + discardedCount + " had to be discarded.";
        }
        return "Too many attributes were added for [" + attributesGroupName + "], " + discardedCount + " had to be discarded.";
    }
}
