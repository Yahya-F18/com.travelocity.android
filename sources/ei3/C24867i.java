package ei3;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTimeConstants;
import org.json.JSONException;
import org.json.JSONObject;
import ti3.C72602a;

/* compiled from: InAppPurchaseEventManager.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\b\u0010\tJM\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J1\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0016\u0010\u0015J1\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u0019\u0010\u0003J\u0015\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u001cJM\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001d\u0010\u0013J3\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u001e2\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fH\u0002¢\u0006\u0004\b\u001f\u0010 J#\u0010\"\u001a\u00020\u00182\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u0011H\u0002¢\u0006\u0004\b\"\u0010#J)\u0010%\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u0006\u0010$\u001a\u00020\u000bH\u0002¢\u0006\u0004\b%\u0010&J9\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u0006\u0010$\u001a\u00020\u000bH\u0002¢\u0006\u0004\b'\u0010(J7\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u000bH\u0002¢\u0006\u0004\b)\u0010(J7\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0016\u0010*\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fH\u0002¢\u0006\u0004\b+\u0010,J%\u00101\u001a\u0004\u0018\u0001002\n\u0010.\u001a\u0006\u0012\u0002\b\u00030-2\u0006\u0010/\u001a\u00020\u000bH\u0002¢\u0006\u0004\b1\u00102J%\u00104\u001a\b\u0012\u0002\b\u0003\u0018\u00010-2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u000bH\u0002¢\u0006\u0004\b4\u00105JC\u00109\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u000b2\b\u00106\u001a\u0004\u0018\u00010\u00012\u000e\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000107H\u0002¢\u0006\u0004\b9\u0010:R0\u0010>\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u0002000;j\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u000200`<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010=R8\u0010?\u001a&\u0012\u0004\u0012\u00020\u000b\u0012\b\u0012\u0006\u0012\u0002\b\u00030-0;j\u0012\u0012\u0004\u0012\u00020\u000b\u0012\b\u0012\u0006\u0012\u0002\b\u00030-`<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010=R\u001c\u0010B\u001a\n @*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010AR\u001c\u0010E\u001a\n @*\u0004\u0018\u00010C0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010DR\u001c\u0010F\u001a\n @*\u0004\u0018\u00010C0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010D¨\u0006G"}, m122960d2 = {"Lei3/i;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/os/IBinder;", "service", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Landroid/os/IBinder;)Ljava/lang/Object;", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "skuList", "inAppBillingObj", "", "isSubscription", "", "k", "(Landroid/content/Context;Ljava/util/ArrayList;Ljava/lang/Object;Z)Ljava/util/Map;", "i", "(Landroid/content/Context;Ljava/lang/Object;)Ljava/util/ArrayList;", "j", "g", "", "b", "skuDetail", "m", "(Ljava/lang/String;)Z", "l", "", "p", "(Ljava/util/ArrayList;)Ljava/util/Map;", "skuDetailsMap", "q", "(Ljava/util/Map;)V", "type", "o", "(Landroid/content/Context;Ljava/lang/Object;Ljava/lang/String;)Z", "h", "(Landroid/content/Context;Ljava/lang/Object;Ljava/lang/String;)Ljava/util/ArrayList;", PhoneLaunchActivity.TAG, "purchases", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/ArrayList;)Ljava/util/ArrayList;", "Ljava/lang/Class;", "classObj", "methodName", "Ljava/lang/reflect/Method;", "e", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Method;", "className", "d", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Class;", "obj", "", "args", "n", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "methodMap", "classMap", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "PACKAGE_NAME", "Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences;", "skuDetailSharedPrefs", "purchaseInappSharedPrefs", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: ei3.i */
/* loaded from: classes7.dex */
public final class C24867i {

    /* renamed from: a */
    @NotNull
    public static final C24867i f89170a = new C24867i();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final HashMap<String, Method> methodMap = new HashMap<>();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final HashMap<String, Class<?>> classMap = new HashMap<>();

    /* renamed from: d, reason: from kotlin metadata */
    public static final String PACKAGE_NAME = C18749v.m49442l().getPackageName();

    /* renamed from: e, reason: from kotlin metadata */
    public static final SharedPreferences skuDetailSharedPrefs = C18749v.m49442l().getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);

    /* renamed from: f, reason: from kotlin metadata */
    public static final SharedPreferences purchaseInappSharedPrefs = C18749v.m49442l().getSharedPreferences("com.facebook.internal.PURCHASE", 0);

    @JvmStatic
    /* renamed from: a */
    public static final Object m73778a(@NotNull Context context, IBinder service) {
        if (C72602a.m228783d(C24867i.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            return f89170a.m73791n(context, "com.android.vending.billing.IInAppBillingService$Stub", "asInterface", null, new Object[]{service});
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24867i.class);
            return null;
        }
    }

    @JvmStatic
    /* renamed from: b */
    public static final void m73779b() {
        if (C72602a.m228783d(C24867i.class)) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences sharedPreferences = skuDetailSharedPrefs;
            long j14 = sharedPreferences.getLong("LAST_CLEARED_TIME", 0L);
            if (j14 == 0) {
                sharedPreferences.edit().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
            } else if (jCurrentTimeMillis - j14 > DateTimeConstants.SECONDS_PER_WEEK) {
                sharedPreferences.edit().clear().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24867i.class);
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: g */
    public static final ArrayList<String> m73780g(@NotNull Context context, Object inAppBillingObj) {
        C24867i c24867i;
        Class<?> clsM73785d;
        if (C72602a.m228783d(C24867i.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            ArrayList<String> arrayList = new ArrayList<>();
            if (inAppBillingObj != null && (clsM73785d = (c24867i = f89170a).m73785d(context, "com.android.vending.billing.IInAppBillingService")) != null && c24867i.m73786e(clsM73785d, "getPurchaseHistory") != null) {
                return c24867i.m73784c(c24867i.m73787f(context, inAppBillingObj, "inapp"));
            }
            return arrayList;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24867i.class);
            return null;
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: i */
    public static final ArrayList<String> m73781i(@NotNull Context context, Object inAppBillingObj) {
        if (C72602a.m228783d(C24867i.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            C24867i c24867i = f89170a;
            return c24867i.m73784c(c24867i.m73788h(context, inAppBillingObj, "inapp"));
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24867i.class);
            return null;
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: j */
    public static final ArrayList<String> m73782j(@NotNull Context context, Object inAppBillingObj) {
        if (C72602a.m228783d(C24867i.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            C24867i c24867i = f89170a;
            return c24867i.m73784c(c24867i.m73788h(context, inAppBillingObj, "subs"));
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24867i.class);
            return null;
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: k */
    public static final Map<String, String> m73783k(@NotNull Context context, @NotNull ArrayList<String> skuList, Object inAppBillingObj, boolean isSubscription) {
        if (C72602a.m228783d(C24867i.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(skuList, "skuList");
            Map<String, String> mapM73793p = f89170a.m73793p(skuList);
            ArrayList<String> arrayList = new ArrayList<>();
            Iterator<String> it = skuList.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (!mapM73793p.containsKey(next)) {
                    arrayList.add(next);
                }
            }
            mapM73793p.putAll(f89170a.m73789l(context, arrayList, inAppBillingObj, isSubscription));
            return mapM73793p;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24867i.class);
            return null;
        }
    }

    /* renamed from: c */
    public final ArrayList<String> m73784c(ArrayList<String> purchases) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            ArrayList<String> arrayList = new ArrayList<>();
            SharedPreferences.Editor editorEdit = purchaseInappSharedPrefs.edit();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            Iterator<String> it = purchases.iterator();
            while (it.hasNext()) {
                String next = it.next();
                try {
                    JSONObject jSONObject = new JSONObject(next);
                    String string = jSONObject.getString("productId");
                    long j14 = jSONObject.getLong("purchaseTime");
                    String string2 = jSONObject.getString("purchaseToken");
                    if (jCurrentTimeMillis - (j14 / 1000) <= 86400 && !Intrinsics.m123810e(purchaseInappSharedPrefs.getString(string, ""), string2)) {
                        editorEdit.putString(string, string2);
                        arrayList.add(next);
                    }
                } catch (JSONException unused) {
                }
            }
            editorEdit.apply();
            return arrayList;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* renamed from: d */
    public final Class<?> m73785d(Context context, String className) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            HashMap<String, Class<?>> map = classMap;
            Class<?> cls = map.get(className);
            if (cls != null) {
                return cls;
            }
            Class<?> clsM73813b = C24871m.m73813b(context, className);
            if (clsM73813b == null) {
                return clsM73813b;
            }
            map.put(className, clsM73813b);
            return clsM73813b;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0070  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.reflect.Method m73786e(java.lang.Class<?> r8, java.lang.String r9) {
        /*
            r7 = this;
            boolean r0 = ti3.C72602a.m228783d(r7)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            java.util.HashMap<java.lang.String, java.lang.reflect.Method> r0 = ei3.C24867i.methodMap     // Catch: java.lang.Throwable -> L34
            java.lang.Object r2 = r0.get(r9)     // Catch: java.lang.Throwable -> L34
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch: java.lang.Throwable -> L34
            if (r2 == 0) goto L13
            return r2
        L13:
            int r2 = r9.hashCode()     // Catch: java.lang.Throwable -> L34
            java.lang.Class<android.os.Bundle> r3 = android.os.Bundle.class
            java.lang.String r4 = "TYPE"
            java.lang.Class r5 = java.lang.Integer.TYPE
            java.lang.Class<java.lang.String> r6 = java.lang.String.class
            switch(r2) {
                case -1801122596: goto L68;
                case -1450694211: goto L57;
                case -1123215065: goto L47;
                case -594356707: goto L36;
                case -573310373: goto L23;
                default: goto L22;
            }
        L22:
            goto L70
        L23:
            java.lang.String r2 = "getSkuDetails"
            boolean r2 = r9.equals(r2)     // Catch: java.lang.Throwable -> L34
            if (r2 != 0) goto L2c
            goto L70
        L2c:
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r4)     // Catch: java.lang.Throwable -> L34
            java.lang.Class[] r2 = new java.lang.Class[]{r5, r6, r6, r3}     // Catch: java.lang.Throwable -> L34
            goto L79
        L34:
            r8 = move-exception
            goto L97
        L36:
            java.lang.String r2 = "getPurchaseHistory"
            boolean r2 = r9.equals(r2)     // Catch: java.lang.Throwable -> L34
            if (r2 != 0) goto L3f
            goto L70
        L3f:
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r4)     // Catch: java.lang.Throwable -> L34
            java.lang.Class[] r2 = new java.lang.Class[]{r5, r6, r6, r6, r3}     // Catch: java.lang.Throwable -> L34
            goto L79
        L47:
            java.lang.String r2 = "asInterface"
            boolean r2 = r9.equals(r2)     // Catch: java.lang.Throwable -> L34
            if (r2 != 0) goto L50
            goto L70
        L50:
            java.lang.Class<android.os.IBinder> r2 = android.os.IBinder.class
            java.lang.Class[] r2 = new java.lang.Class[]{r2}     // Catch: java.lang.Throwable -> L34
            goto L79
        L57:
            java.lang.String r2 = "isBillingSupported"
            boolean r2 = r9.equals(r2)     // Catch: java.lang.Throwable -> L34
            if (r2 != 0) goto L60
            goto L70
        L60:
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r4)     // Catch: java.lang.Throwable -> L34
            java.lang.Class[] r2 = new java.lang.Class[]{r5, r6, r6}     // Catch: java.lang.Throwable -> L34
            goto L79
        L68:
            java.lang.String r2 = "getPurchases"
            boolean r2 = r9.equals(r2)     // Catch: java.lang.Throwable -> L34
            if (r2 != 0) goto L72
        L70:
            r2 = r1
            goto L79
        L72:
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r4)     // Catch: java.lang.Throwable -> L34
            java.lang.Class[] r2 = new java.lang.Class[]{r5, r6, r6, r6}     // Catch: java.lang.Throwable -> L34
        L79:
            if (r2 != 0) goto L84
            java.lang.Class[] r2 = new java.lang.Class[]{r1}     // Catch: java.lang.Throwable -> L34
            java.lang.reflect.Method r8 = ei3.C24871m.m73814c(r8, r9, r2)     // Catch: java.lang.Throwable -> L34
            goto L91
        L84:
            ei3.m r3 = ei3.C24871m.f89191a     // Catch: java.lang.Throwable -> L34
            int r3 = r2.length     // Catch: java.lang.Throwable -> L34
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r3)     // Catch: java.lang.Throwable -> L34
            java.lang.Class[] r2 = (java.lang.Class[]) r2     // Catch: java.lang.Throwable -> L34
            java.lang.reflect.Method r8 = ei3.C24871m.m73814c(r8, r9, r2)     // Catch: java.lang.Throwable -> L34
        L91:
            if (r8 == 0) goto L96
            r0.put(r9, r8)     // Catch: java.lang.Throwable -> L34
        L96:
            return r8
        L97:
            ti3.C72602a.m228781b(r8, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ei3.C24867i.m73786e(java.lang.Class, java.lang.String):java.lang.reflect.Method");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0089  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList<java.lang.String> m73787f(android.content.Context r17, java.lang.Object r18, java.lang.String r19) {
        /*
            r16 = this;
            boolean r0 = ti3.C72602a.m228783d(r16)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L7e
            r0.<init>()     // Catch: java.lang.Throwable -> L7e
            boolean r2 = r16.m73792o(r17, r18, r19)     // Catch: java.lang.Throwable -> L7e
            if (r2 == 0) goto L92
            r2 = 0
            r4 = r1
            r3 = r2
        L16:
            r5 = 6
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r6 = ei3.C24867i.PACKAGE_NAME     // Catch: java.lang.Throwable -> L7e
            android.os.Bundle r7 = new android.os.Bundle     // Catch: java.lang.Throwable -> L7e
            r7.<init>()     // Catch: java.lang.Throwable -> L7e
            r8 = r19
            java.lang.Object[] r14 = new java.lang.Object[]{r5, r6, r8, r4, r7}     // Catch: java.lang.Throwable -> L7e
            java.lang.String r11 = "com.android.vending.billing.IInAppBillingService"
            java.lang.String r12 = "getPurchaseHistory"
            r9 = r16
            r10 = r17
            r13 = r18
            java.lang.Object r4 = r9.m73791n(r10, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> L7e
            if (r4 == 0) goto L89
            long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L7e
            r9 = 1000(0x3e8, double:4.94E-321)
            long r5 = r5 / r9
            android.os.Bundle r4 = (android.os.Bundle) r4     // Catch: java.lang.Throwable -> L7e
            java.lang.String r7 = "RESPONSE_CODE"
            int r7 = r4.getInt(r7)     // Catch: java.lang.Throwable -> L7e
            if (r7 != 0) goto L89
            java.lang.String r7 = "INAPP_PURCHASE_DATA_LIST"
            java.util.ArrayList r7 = r4.getStringArrayList(r7)     // Catch: java.lang.Throwable -> L7e
            if (r7 != 0) goto L52
            goto L89
        L52:
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> L7e
        L56:
            boolean r11 = r7.hasNext()     // Catch: java.lang.Throwable -> L7e
            if (r11 == 0) goto L82
            java.lang.Object r11 = r7.next()     // Catch: java.lang.Throwable -> L7e
            java.lang.String r11 = (java.lang.String) r11     // Catch: java.lang.Throwable -> L7e
            org.json.JSONObject r12 = new org.json.JSONObject     // Catch: org.json.JSONException -> L56 java.lang.Throwable -> L7e
            r12.<init>(r11)     // Catch: org.json.JSONException -> L56 java.lang.Throwable -> L7e
            java.lang.String r13 = "purchaseTime"
            long r12 = r12.getLong(r13)     // Catch: org.json.JSONException -> L56 java.lang.Throwable -> L7e
            long r12 = r12 / r9
            long r12 = r5 - r12
            r14 = 1200(0x4b0, double:5.93E-321)
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 <= 0) goto L78
            r3 = 1
            goto L82
        L78:
            r0.add(r11)     // Catch: org.json.JSONException -> L56 java.lang.Throwable -> L7e
            int r2 = r2 + 1
            goto L56
        L7e:
            r0 = move-exception
            r9 = r16
            goto L93
        L82:
            java.lang.String r5 = "INAPP_CONTINUATION_TOKEN"
            java.lang.String r4 = r4.getString(r5)     // Catch: java.lang.Throwable -> L7e
            goto L8a
        L89:
            r4 = r1
        L8a:
            r5 = 30
            if (r2 >= r5) goto L92
            if (r4 == 0) goto L92
            if (r3 == 0) goto L16
        L92:
            return r0
        L93:
            ti3.C72602a.m228781b(r0, r9)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ei3.C24867i.m73787f(android.content.Context, java.lang.Object, java.lang.String):java.util.ArrayList");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0055  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList<java.lang.String> m73788h(android.content.Context r13, java.lang.Object r14, java.lang.String r15) {
        /*
            r12 = this;
            boolean r0 = ti3.C72602a.m228783d(r12)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L61
            r0.<init>()     // Catch: java.lang.Throwable -> L61
            if (r14 != 0) goto L10
            goto L64
        L10:
            boolean r2 = r12.m73792o(r13, r14, r15)     // Catch: java.lang.Throwable -> L61
            if (r2 == 0) goto L64
            r2 = 0
            r3 = r1
        L18:
            r4 = 3
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L61
            java.lang.String r5 = ei3.C24867i.PACKAGE_NAME     // Catch: java.lang.Throwable -> L61
            java.lang.Object[] r11 = new java.lang.Object[]{r4, r5, r15, r3}     // Catch: java.lang.Throwable -> L61
            java.lang.String r8 = "com.android.vending.billing.IInAppBillingService"
            java.lang.String r9 = "getPurchases"
            r6 = r12
            r7 = r13
            r10 = r14
            java.lang.Object r12 = r6.m73791n(r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L52
            if (r12 == 0) goto L55
            android.os.Bundle r12 = (android.os.Bundle) r12     // Catch: java.lang.Throwable -> L52
            java.lang.String r13 = "RESPONSE_CODE"
            int r13 = r12.getInt(r13)     // Catch: java.lang.Throwable -> L52
            if (r13 != 0) goto L55
            java.lang.String r13 = "INAPP_PURCHASE_DATA_LIST"
            java.util.ArrayList r13 = r12.getStringArrayList(r13)     // Catch: java.lang.Throwable -> L52
            if (r13 == 0) goto L64
            int r14 = r13.size()     // Catch: java.lang.Throwable -> L52
            int r2 = r2 + r14
            r0.addAll(r13)     // Catch: java.lang.Throwable -> L52
            java.lang.String r13 = "INAPP_CONTINUATION_TOKEN"
            java.lang.String r12 = r12.getString(r13)     // Catch: java.lang.Throwable -> L52
            r3 = r12
            goto L56
        L52:
            r0 = move-exception
        L53:
            r12 = r0
            goto L65
        L55:
            r3 = r1
        L56:
            r12 = 30
            if (r2 >= r12) goto L64
            if (r3 != 0) goto L5d
            goto L64
        L5d:
            r12 = r6
            r13 = r7
            r14 = r10
            goto L18
        L61:
            r0 = move-exception
            r6 = r12
            goto L53
        L64:
            return r0
        L65:
            ti3.C72602a.m228781b(r12, r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ei3.C24867i.m73788h(android.content.Context, java.lang.Object, java.lang.String):java.util.ArrayList");
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /* renamed from: l */
    public final Map<String, String> m73789l(Context context, ArrayList<String> skuList, Object inAppBillingObj, boolean isSubscription) {
        C24867i c24867i;
        int size;
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (inAppBillingObj != null && !skuList.isEmpty()) {
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("ITEM_ID_LIST", skuList);
                c24867i = this;
                try {
                    Object objM73791n = c24867i.m73791n(context, "com.android.vending.billing.IInAppBillingService", "getSkuDetails", inAppBillingObj, new Object[]{3, PACKAGE_NAME, isSubscription ? "subs" : "inapp", bundle});
                    if (objM73791n != null) {
                        Bundle bundle2 = (Bundle) objM73791n;
                        if (bundle2.getInt("RESPONSE_CODE") == 0) {
                            ArrayList<String> stringArrayList = bundle2.getStringArrayList("DETAILS_LIST");
                            if (stringArrayList != null && skuList.size() == stringArrayList.size() && skuList.size() - 1 >= 0) {
                                int i14 = 0;
                                while (true) {
                                    int i15 = i14 + 1;
                                    String str = skuList.get(i14);
                                    Intrinsics.checkNotNullExpressionValue(str, "skuList[i]");
                                    String str2 = stringArrayList.get(i14);
                                    Intrinsics.checkNotNullExpressionValue(str2, "skuDetailsList[i]");
                                    linkedHashMap.put(str, str2);
                                    if (i15 > size) {
                                        break;
                                    }
                                    i14 = i15;
                                }
                            }
                            c24867i.m73794q(linkedHashMap);
                            return linkedHashMap;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    C72602a.m228781b(th, c24867i);
                    return null;
                }
            }
            return linkedHashMap;
        } catch (Throwable th5) {
            th = th5;
            c24867i = this;
            C72602a.m228781b(th, c24867i);
            return null;
        }
    }

    /* renamed from: m */
    public final boolean m73790m(@NotNull String skuDetail) {
        if (C72602a.m228783d(this)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(skuDetail, "skuDetail");
            try {
                String strOptString = new JSONObject(skuDetail).optString("freeTrialPeriod");
                if (strOptString != null) {
                    if (strOptString.length() > 0) {
                        return true;
                    }
                }
            } catch (JSONException unused) {
            }
            return false;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return false;
        }
    }

    /* renamed from: n */
    public final Object m73791n(Context context, String className, String methodName, Object obj, Object[] args) {
        Method methodM73786e;
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            Class<?> clsM73785d = m73785d(context, className);
            if (clsM73785d == null || (methodM73786e = m73786e(clsM73785d, methodName)) == null) {
                return null;
            }
            C24871m c24871m = C24871m.f89191a;
            return C24871m.m73816e(clsM73785d, methodM73786e, obj, Arrays.copyOf(args, args.length));
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* renamed from: o */
    public final boolean m73792o(Context context, Object inAppBillingObj, String type) {
        C24867i c24867i;
        if (C72602a.m228783d(this) || inAppBillingObj == null) {
            return false;
        }
        try {
            c24867i = this;
        } catch (Throwable th4) {
            th = th4;
            c24867i = this;
        }
        try {
            Object objM73791n = c24867i.m73791n(context, "com.android.vending.billing.IInAppBillingService", "isBillingSupported", inAppBillingObj, new Object[]{3, PACKAGE_NAME, type});
            if (objM73791n != null) {
                if (((Integer) objM73791n).intValue() == 0) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th5) {
            th = th5;
            C72602a.m228781b(th, c24867i);
            return false;
        }
    }

    /* renamed from: p */
    public final Map<String, String> m73793p(ArrayList<String> skuList) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            Iterator<String> it = skuList.iterator();
            while (it.hasNext()) {
                String sku = it.next();
                String string = skuDetailSharedPrefs.getString(sku, null);
                if (string != null) {
                    List listSplit$default = StringsKt.split$default(string, new String[]{";"}, false, 2, 2, null);
                    if (jCurrentTimeMillis - Long.parseLong((String) listSplit$default.get(0)) < 43200) {
                        Intrinsics.checkNotNullExpressionValue(sku, "sku");
                        linkedHashMap.put(sku, listSplit$default.get(1));
                    }
                }
            }
            return linkedHashMap;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* renamed from: q */
    public final void m73794q(Map<String, String> skuDetailsMap) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences.Editor editorEdit = skuDetailSharedPrefs.edit();
            for (Map.Entry<String, String> entry : skuDetailsMap.entrySet()) {
                editorEdit.putString(entry.getKey(), jCurrentTimeMillis + ';' + entry.getValue());
            }
            editorEdit.apply();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }
}
