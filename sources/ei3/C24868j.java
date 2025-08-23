package ei3;

import android.content.SharedPreferences;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import gi3.C30162i;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTimeConstants;
import org.json.JSONObject;
import ti3.C72602a;

/* compiled from: InAppPurchaseLoggerManager.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0012\u0010\u0003JE\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\b2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\bH\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0003J#\u0010\u0016\u001a\u00020\n2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001cR \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001e0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001f¨\u0006!"}, m122960d2 = {"Lei3/j;", "", "<init>", "()V", "", "", "Lorg/json/JSONObject;", "purchaseDetailsMap", "", "skuDetailsMap", "", "e", "(Ljava/util/Map;Ljava/util/Map;)V", "", "d", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;)Ljava/util/Map;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;", "g", PhoneLaunchActivity.TAG, "(Ljava/util/Map;)V", "Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences;", "sharedPreferences", "", "Ljava/util/Set;", "cachedPurchaseSet", "", "Ljava/util/Map;", "cachedPurchaseMap", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: ei3.j */
/* loaded from: classes7.dex */
public final class C24868j {

    /* renamed from: b, reason: from kotlin metadata */
    public static SharedPreferences sharedPreferences;

    /* renamed from: a */
    @NotNull
    public static final C24868j f89176a = new C24868j();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> cachedPurchaseSet = new CopyOnWriteArraySet();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Map<String, Long> cachedPurchaseMap = new ConcurrentHashMap();

    @JvmStatic
    /* renamed from: d */
    public static final boolean m73795d() {
        if (C72602a.m228783d(C24868j.class)) {
            return false;
        }
        try {
            f89176a.m73801g();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences sharedPreferences2 = sharedPreferences;
            if (sharedPreferences2 == null) {
                Intrinsics.m123828w("sharedPreferences");
                throw null;
            }
            long j14 = sharedPreferences2.getLong("LAST_QUERY_PURCHASE_HISTORY_TIME", 0L);
            if (j14 != 0 && jCurrentTimeMillis - j14 < DateTimeConstants.SECONDS_PER_DAY) {
                return false;
            }
            SharedPreferences sharedPreferences3 = sharedPreferences;
            if (sharedPreferences3 != null) {
                sharedPreferences3.edit().putLong("LAST_QUERY_PURCHASE_HISTORY_TIME", jCurrentTimeMillis).apply();
                return true;
            }
            Intrinsics.m123828w("sharedPreferences");
            throw null;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24868j.class);
            return false;
        }
    }

    @JvmStatic
    /* renamed from: e */
    public static final void m73796e(@NotNull Map<String, JSONObject> purchaseDetailsMap, @NotNull Map<String, ? extends JSONObject> skuDetailsMap) {
        if (C72602a.m228783d(C24868j.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(purchaseDetailsMap, "purchaseDetailsMap");
            Intrinsics.checkNotNullParameter(skuDetailsMap, "skuDetailsMap");
            C24868j c24868j = f89176a;
            c24868j.m73801g();
            c24868j.m73800f(c24868j.m73799c(c24868j.m73797a(purchaseDetailsMap), skuDetailsMap));
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24868j.class);
        }
    }

    @NotNull
    /* renamed from: a */
    public final Map<String, JSONObject> m73797a(@NotNull Map<String, JSONObject> purchaseDetailsMap) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(purchaseDetailsMap, "purchaseDetailsMap");
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            for (Map.Entry entry : C41077t.m123604x(purchaseDetailsMap).entrySet()) {
                String str = (String) entry.getKey();
                JSONObject jSONObject = (JSONObject) entry.getValue();
                try {
                    if (jSONObject.has("purchaseToken")) {
                        String string = jSONObject.getString("purchaseToken");
                        if (cachedPurchaseMap.containsKey(string)) {
                            purchaseDetailsMap.remove(str);
                        } else {
                            Set<String> set = cachedPurchaseSet;
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append((Object) string);
                            sb4.append(';');
                            sb4.append(jCurrentTimeMillis);
                            set.add(sb4.toString());
                        }
                    }
                } catch (Exception unused) {
                }
            }
            SharedPreferences sharedPreferences2 = sharedPreferences;
            if (sharedPreferences2 != null) {
                sharedPreferences2.edit().putStringSet("PURCHASE_DETAILS_SET", cachedPurchaseSet).apply();
                return new HashMap(purchaseDetailsMap);
            }
            Intrinsics.m123828w("sharedPreferences");
            throw null;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* renamed from: b */
    public final void m73798b() {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences sharedPreferences2 = sharedPreferences;
            if (sharedPreferences2 == null) {
                Intrinsics.m123828w("sharedPreferences");
                throw null;
            }
            long j14 = sharedPreferences2.getLong("LAST_CLEARED_TIME", 0L);
            if (j14 == 0) {
                SharedPreferences sharedPreferences3 = sharedPreferences;
                if (sharedPreferences3 != null) {
                    sharedPreferences3.edit().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
                    return;
                } else {
                    Intrinsics.m123828w("sharedPreferences");
                    throw null;
                }
            }
            if (jCurrentTimeMillis - j14 > 604800) {
                for (Map.Entry entry : C41077t.m123604x(cachedPurchaseMap).entrySet()) {
                    String str = (String) entry.getKey();
                    long jLongValue = ((Number) entry.getValue()).longValue();
                    if (jCurrentTimeMillis - jLongValue > 86400) {
                        cachedPurchaseSet.remove(str + ';' + jLongValue);
                        cachedPurchaseMap.remove(str);
                    }
                }
                SharedPreferences sharedPreferences4 = sharedPreferences;
                if (sharedPreferences4 == null) {
                    Intrinsics.m123828w("sharedPreferences");
                    throw null;
                }
                sharedPreferences4.edit().putStringSet("PURCHASE_DETAILS_SET", cachedPurchaseSet).putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    @NotNull
    /* renamed from: c */
    public final Map<String, String> m73799c(@NotNull Map<String, ? extends JSONObject> purchaseDetailsMap, @NotNull Map<String, ? extends JSONObject> skuDetailsMap) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(purchaseDetailsMap, "purchaseDetailsMap");
            Intrinsics.checkNotNullParameter(skuDetailsMap, "skuDetailsMap");
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, ? extends JSONObject> entry : purchaseDetailsMap.entrySet()) {
                String key = entry.getKey();
                JSONObject value = entry.getValue();
                JSONObject jSONObject = skuDetailsMap.get(key);
                if (value != null && value.has("purchaseTime")) {
                    try {
                        if (jCurrentTimeMillis - (value.getLong("purchaseTime") / 1000) <= 86400 && jSONObject != null) {
                            String string = value.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "purchaseDetail.toString()");
                            String string2 = jSONObject.toString();
                            Intrinsics.checkNotNullExpressionValue(string2, "skuDetail.toString()");
                            linkedHashMap.put(string, string2);
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            return linkedHashMap;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* renamed from: f */
    public final void m73800f(Map<String, String> purchaseDetailsMap) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            for (Map.Entry<String, String> entry : purchaseDetailsMap.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key != null && value != null) {
                    C30162i.m90021f(key, value, false);
                }
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public final void m73801g() {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            SharedPreferences sharedPreferences2 = C18749v.m49442l().getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);
            SharedPreferences sharedPreferences3 = C18749v.m49442l().getSharedPreferences("com.facebook.internal.PURCHASE", 0);
            if (sharedPreferences2.contains("LAST_CLEARED_TIME")) {
                sharedPreferences2.edit().clear().apply();
                sharedPreferences3.edit().clear().apply();
            }
            SharedPreferences sharedPreferences4 = C18749v.m49442l().getSharedPreferences("com.facebook.internal.iap.PRODUCT_DETAILS", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences4, "getApplicationContext().getSharedPreferences(PRODUCT_DETAILS_STORE, Context.MODE_PRIVATE)");
            sharedPreferences = sharedPreferences4;
            Set<String> set = cachedPurchaseSet;
            if (sharedPreferences4 == null) {
                Intrinsics.m123828w("sharedPreferences");
                throw null;
            }
            Set<String> stringSet = sharedPreferences4.getStringSet("PURCHASE_DETAILS_SET", new HashSet());
            set.addAll(stringSet == null ? new HashSet<>() : stringSet);
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                List listSplit$default = StringsKt.split$default(it.next(), new String[]{";"}, false, 2, 2, null);
                cachedPurchaseMap.put(listSplit$default.get(0), Long.valueOf(Long.parseLong((String) listSplit$default.get(1))));
            }
            m73798b();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }
}
