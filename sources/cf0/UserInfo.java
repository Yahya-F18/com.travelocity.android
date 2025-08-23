package cf0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19435m;
import com.google.gson.C19436n;
import com.google.gson.JsonParseException;
import gg0.C29925c;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41077t;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserInfo.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001\u0019BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\rJX\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\u001c\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u0011R%\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010!\u001a\u0004\b\u001f\u0010\"¨\u0006#"}, m122960d2 = {"Lcf0/g;", "", "", "anonymousId", "id", "name", "email", "", "additionalProperties", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lcf0/g;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "d", PhoneLaunchActivity.TAG, "Ljava/util/Map;", "()Ljava/util/Map;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cf0.g, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class UserInfo {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    @NotNull
    public static final String[] f41724g = {"id", "name", "email"};

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String anonymousId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String id;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String name;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String email;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, Object> additionalProperties;

    /* compiled from: UserInfo.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcf0/g$a;", "", "<init>", "()V", "", "jsonString", "Lcf0/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lcf0/g;", "Lcom/google/gson/m;", "jsonObject", "b", "(Lcom/google/gson/m;)Lcf0/g;", "", "RESERVED_PROPERTIES", "[Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()[Ljava/lang/String;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: cf0.g$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final UserInfo m33390a(@NotNull String jsonString) throws JsonParseException {
            Intrinsics.checkNotNullParameter(jsonString, "jsonString");
            try {
                C19435m jsonObject = C19436n.m53978d(jsonString).m53956k();
                Intrinsics.checkNotNullExpressionValue(jsonObject, "jsonObject");
                return m33391b(jsonObject);
            } catch (IllegalStateException e14) {
                throw new JsonParseException("Unable to parse json into type UserInfo", e14);
            }
        }

        @JvmStatic
        @NotNull
        /* renamed from: b */
        public final UserInfo m33391b(@NotNull C19435m jsonObject) throws JsonParseException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            try {
                AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("anonymous_id");
                String strMo53949o = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53949o() : null;
                AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("id");
                String strMo53949o2 = abstractC19433kM53965D2 != null ? abstractC19433kM53965D2.mo53949o() : null;
                AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D("name");
                String strMo53949o3 = abstractC19433kM53965D3 != null ? abstractC19433kM53965D3.mo53949o() : null;
                AbstractC19433k abstractC19433kM53965D4 = jsonObject.m53965D("email");
                String strMo53949o4 = abstractC19433kM53965D4 != null ? abstractC19433kM53965D4.mo53949o() : null;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, AbstractC19433k> entry : jsonObject.m53964C()) {
                    if (!ArraysKt___ArraysKt.m123221O(m33392c(), entry.getKey())) {
                        String key = entry.getKey();
                        Intrinsics.checkNotNullExpressionValue(key, "entry.key");
                        linkedHashMap.put(key, entry.getValue());
                    }
                }
                return new UserInfo(strMo53949o, strMo53949o2, strMo53949o3, strMo53949o4, linkedHashMap);
            } catch (IllegalStateException e14) {
                throw new JsonParseException("Unable to parse json into type UserInfo", e14);
            } catch (NullPointerException e15) {
                throw new JsonParseException("Unable to parse json into type UserInfo", e15);
            } catch (NumberFormatException e16) {
                throw new JsonParseException("Unable to parse json into type UserInfo", e16);
            }
        }

        @NotNull
        /* renamed from: c */
        public final String[] m33392c() {
            return UserInfo.f41724g;
        }

        public Companion() {
        }
    }

    public UserInfo() {
        this(null, null, null, null, null, 31, null);
    }

    /* renamed from: c */
    public static /* synthetic */ UserInfo m33382c(UserInfo userInfo, String str, String str2, String str3, String str4, Map map, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = userInfo.anonymousId;
        }
        if ((i14 & 2) != 0) {
            str2 = userInfo.id;
        }
        if ((i14 & 4) != 0) {
            str3 = userInfo.name;
        }
        if ((i14 & 8) != 0) {
            str4 = userInfo.email;
        }
        if ((i14 & 16) != 0) {
            map = userInfo.additionalProperties;
        }
        Map map2 = map;
        String str5 = str3;
        return userInfo.m33383b(str, str2, str5, str4, map2);
    }

    @NotNull
    /* renamed from: b */
    public final UserInfo m33383b(String anonymousId, String id4, String name, String email, @NotNull Map<String, ? extends Object> additionalProperties) {
        Intrinsics.checkNotNullParameter(additionalProperties, "additionalProperties");
        return new UserInfo(anonymousId, id4, name, email, additionalProperties);
    }

    @NotNull
    /* renamed from: d */
    public final Map<String, Object> m33384d() {
        return this.additionalProperties;
    }

    /* renamed from: e, reason: from getter */
    public final String getAnonymousId() {
        return this.anonymousId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserInfo)) {
            return false;
        }
        UserInfo userInfo = (UserInfo) other;
        return Intrinsics.m123810e(this.anonymousId, userInfo.anonymousId) && Intrinsics.m123810e(this.id, userInfo.id) && Intrinsics.m123810e(this.name, userInfo.name) && Intrinsics.m123810e(this.email, userInfo.email) && Intrinsics.m123810e(this.additionalProperties, userInfo.additionalProperties);
    }

    /* renamed from: f, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* renamed from: g, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: h, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        String str = this.anonymousId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.id;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.email;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.additionalProperties.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC19433k m33389i() {
        C19435m c19435m = new C19435m();
        String str = this.anonymousId;
        if (str != null) {
            c19435m.m53962A("anonymous_id", str);
        }
        String str2 = this.id;
        if (str2 != null) {
            c19435m.m53962A("id", str2);
        }
        String str3 = this.name;
        if (str3 != null) {
            c19435m.m53962A("name", str3);
        }
        String str4 = this.email;
        if (str4 != null) {
            c19435m.m53962A("email", str4);
        }
        for (Map.Entry<String, Object> entry : this.additionalProperties.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (!ArraysKt___ArraysKt.m123221O(f41724g, key)) {
                c19435m.m53972u(key, C29925c.f111649a.m89291b(value));
            }
        }
        return c19435m;
    }

    @NotNull
    public String toString() {
        return "UserInfo(anonymousId=" + this.anonymousId + ", id=" + this.id + ", name=" + this.name + ", email=" + this.email + ", additionalProperties=" + this.additionalProperties + ")";
    }

    public UserInfo(String str, String str2, String str3, String str4, @NotNull Map<String, ? extends Object> additionalProperties) {
        Intrinsics.checkNotNullParameter(additionalProperties, "additionalProperties");
        this.anonymousId = str;
        this.id = str2;
        this.name = str3;
        this.email = str4;
        this.additionalProperties = additionalProperties;
    }

    public /* synthetic */ UserInfo(String str, String str2, String str3, String str4, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? C41077t.m123590j() : map);
    }
}
