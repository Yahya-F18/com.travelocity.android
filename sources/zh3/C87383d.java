package zh3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import ti3.C72602a;

/* compiled from: MetadataRule.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\r\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\tB'\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048F¢\u0006\f\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\r\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lzh3/d;", "", "", "name", "", "keyRules", "valRule", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "b", "d", "Ljava/util/List;", "()Ljava/util/List;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: zh3.d */
/* loaded from: classes7.dex */
public final class C87383d {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    @NotNull
    public static final Set<C87383d> f361797e = new CopyOnWriteArraySet();

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String name;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String valRule;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<String> keyRules;

    /* compiled from: MetadataRule.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0004H\u0007¢\u0006\u0004\b\r\u0010\u0007J\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lzh3/d$a;", "", "<init>", "()V", "", "Lzh3/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/Set;", "", "rulesFromServer", "", "d", "(Ljava/lang/String;)V", "b", "Lorg/json/JSONObject;", "jsonObject", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lorg/json/JSONObject;)V", "FIELD_K", "Ljava/lang/String;", "FIELD_K_DELIMITER", "FIELD_V", "", "rules", "Ljava/util/Set;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: zh3.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m274462a(JSONObject jsonObject) {
            Iterator<String> itKeys = jsonObject.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                JSONObject jSONObjectOptJSONObject = jsonObject.optJSONObject(key);
                if (jSONObjectOptJSONObject != null) {
                    String k14 = jSONObjectOptJSONObject.optString("k");
                    String v14 = jSONObjectOptJSONObject.optString(Defaults.ABLY_VERSION_PARAM);
                    Intrinsics.checkNotNullExpressionValue(k14, "k");
                    if (k14.length() != 0) {
                        Set setM274458a = C87383d.m274458a();
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        List listSplit$default = StringsKt.split$default(k14, new String[]{","}, false, 0, 6, null);
                        Intrinsics.checkNotNullExpressionValue(v14, "v");
                        setM274458a.add(new C87383d(key, listSplit$default, v14, null));
                    }
                }
            }
        }

        @JvmStatic
        @NotNull
        /* renamed from: b */
        public final Set<String> m274463b() {
            HashSet hashSet = new HashSet();
            Iterator it = C87383d.m274458a().iterator();
            while (it.hasNext()) {
                hashSet.add(((C87383d) it.next()).m274460c());
            }
            return hashSet;
        }

        @JvmStatic
        @NotNull
        /* renamed from: c */
        public final Set<C87383d> m274464c() {
            return new HashSet(C87383d.m274458a());
        }

        @JvmStatic
        /* renamed from: d */
        public final void m274465d(@NotNull String rulesFromServer) {
            Intrinsics.checkNotNullParameter(rulesFromServer, "rulesFromServer");
            try {
                C87383d.m274458a().clear();
                m274462a(new JSONObject(rulesFromServer));
            } catch (JSONException unused) {
            }
        }

        public Companion() {
        }
    }

    public /* synthetic */ C87383d(String str, List list, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, str2);
    }

    /* renamed from: a */
    public static final /* synthetic */ Set m274458a() {
        if (C72602a.m228783d(C87383d.class)) {
            return null;
        }
        try {
            return f361797e;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C87383d.class);
            return null;
        }
    }

    @NotNull
    /* renamed from: b */
    public final List<String> m274459b() {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            return new ArrayList(this.keyRules);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    @NotNull
    /* renamed from: c */
    public final String m274460c() {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            return this.name;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    @NotNull
    /* renamed from: d */
    public final String m274461d() {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            return this.valRule;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    public C87383d(String str, List<String> list, String str2) {
        this.name = str;
        this.valRule = str2;
        this.keyRules = list;
    }
}
