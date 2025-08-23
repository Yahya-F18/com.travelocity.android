package uj0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import io.ably.lib.util.AgentHeaderCreator;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import vx3.C78546a;

/* compiled from: EgPlatformUrl.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0011\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0002\r\nB%\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\tR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0013\u001a\n \u0011*\u0004\u0018\u00010\u00020\u0002*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0012¨\u0006\u0015"}, m122960d2 = {"Luj0/b;", "", "", "path", "", "queryParams", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getPath", "b", "Ljava/util/Map;", "getQueryParams", "()Ljava/util/Map;", "kotlin.jvm.PlatformType", "(Ljava/lang/String;)Ljava/lang/String;", "urlEncode", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "navigation_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uj0.b */
/* loaded from: classes17.dex */
public final class C75804b {

    /* renamed from: d */
    public static final int f307039d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String path;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<String, String> queryParams;

    /* compiled from: EgPlatformUrl.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000fR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Luj0/b$a;", "", "<init>", "()V", "", "path", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Luj0/b$a;", Element.JSON_PROPERTY_KEY, "value", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Luj0/b$a;", "Luj0/b;", "b", "()Luj0/b;", "Ljava/lang/String;", "", "Ljava/util/Map;", "queryParams", "navigation_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uj0.b$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public String path;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final Map<String, String> queryParams = new LinkedHashMap();

        @NotNull
        /* renamed from: a */
        public final a m237459a(@NotNull String key, @NotNull String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.queryParams.put(key, value);
            return this;
        }

        @NotNull
        /* renamed from: b */
        public final C75804b m237460b() {
            String str = this.path;
            if (str != null) {
                return new C75804b(str, this.queryParams, null);
            }
            throw new IllegalStateException("path == null");
        }

        @NotNull
        /* renamed from: c */
        public final a m237461c(@NotNull String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            this.path = StringsKt.m130283G0(StringsKt.m130280D0(path, AgentHeaderCreator.AGENT_DIVIDER), AgentHeaderCreator.AGENT_DIVIDER);
            return this;
        }
    }

    public /* synthetic */ C75804b(String str, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, map);
    }

    /* renamed from: c */
    public static final CharSequence m237457c(C75804b c75804b, Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "<destruct>");
        String str = (String) entry.getKey();
        String str2 = (String) entry.getValue();
        return c75804b.m237458b(str) + "=" + c75804b.m237458b(str2);
    }

    /* renamed from: b */
    public final String m237458b(String str) {
        try {
            return URLEncoder.encode(str, "utf-8");
        } catch (Exception e14) {
            C78546a.INSTANCE.mo246640e(e14, "Unable to Encode URL to utf-8", new Object[0]);
            return str;
        }
    }

    @NotNull
    public String toString() {
        Set<Map.Entry<String, String>> setEntrySet = this.queryParams.entrySet();
        if (setEntrySet.isEmpty()) {
            setEntrySet = null;
        }
        String strE0 = setEntrySet != null ? CollectionsKt.m123302E0(setEntrySet, "&", "?", null, 0, null, new Function1() { // from class: uj0.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C75804b.m237457c(this.f307037d, (Map.Entry) obj);
            }
        }, 28, null) : null;
        if (strE0 == null) {
            strE0 = "";
        }
        return "eg:///" + this.path + strE0;
    }

    public C75804b(String str, Map<String, String> map) {
        this.path = str;
        this.queryParams = map;
    }
}
