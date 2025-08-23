package ei3;

import android.content.Context;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import ti3.C72602a;

/* compiled from: InAppPurchaseBillingClientWrapper.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u001b\n\u0002\u0010#\n\u0002\b\u0003\b\u0007\u0018\u0000 %2\u00020\u0001:\u0005*,.01B\u00ad\u0001\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0011\u001a\u00020\r\u0012\u0006\u0010\u0012\u001a\u00020\r\u0012\u0006\u0010\u0013\u001a\u00020\r\u0012\u0006\u0010\u0014\u001a\u00020\r\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010!\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u001b¢\u0006\u0004\b!\u0010\u001fJ/\u0010%\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\u000e\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\"2\u0006\u0010$\u001a\u00020\u001bH\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010'\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u001bH\u0002¢\u0006\u0004\b'\u0010\u001fJ\u000f\u0010(\u001a\u00020\u001dH\u0002¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0004\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010/R\u0018\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/R\u0018\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010/R\u0018\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010/R\u0018\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010/R\u0018\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010/R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00107R\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00107R\u0014\u0010\u0011\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00107R\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00107R\u0014\u0010\u0013\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u00107R\u0014\u0010\u0014\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00107R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001c\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010?¨\u0006A"}, m122960d2 = {"Lei3/h;", "", "Landroid/content/Context;", "context", "billingClient", "Ljava/lang/Class;", "billingClientClazz", "purchaseResultClazz", "purchaseClazz", "skuDetailsClazz", "purchaseHistoryRecordClazz", "skuDetailsResponseListenerClazz", "purchaseHistoryResponseListenerClazz", "Ljava/lang/reflect/Method;", "queryPurchasesMethod", "getPurchaseListMethod", "getOriginalJsonMethod", "getOriginalJsonSkuMethod", "getOriginalJsonPurchaseHistoryMethod", "querySkuDetailsAsyncMethod", "queryPurchaseHistoryAsyncMethod", "Lei3/l;", "inAppPurchaseSkuDetailsWrapper", "<init>", "(Landroid/content/Context;Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Lei3/l;)V", "", "skuType", "Ljava/lang/Runnable;", "queryPurchaseHistoryRunnable", "", "p", "(Ljava/lang/String;Ljava/lang/Runnable;)V", "querySkuRunnable", "o", "", "skuIDs", "runnable", "s", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Runnable;)V", "r", "t", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/content/Context;", "b", "Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Class;", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "Ljava/lang/reflect/Method;", "k", "l", "m", "n", "q", "Lei3/l;", "", "Ljava/util/Set;", "historyPurchaseSet", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: ei3.h */
/* loaded from: classes7.dex */
public final class C24866h {

    /* renamed from: u */
    public static C24866h f89144u;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Object billingClient;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Class<?> billingClientClazz;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Class<?> purchaseResultClazz;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Class<?> purchaseClazz;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Class<?> skuDetailsClazz;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Class<?> purchaseHistoryRecordClazz;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Class<?> skuDetailsResponseListenerClazz;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Class<?> purchaseHistoryResponseListenerClazz;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Method queryPurchasesMethod;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Method getPurchaseListMethod;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Method getOriginalJsonMethod;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Method getOriginalJsonSkuMethod;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Method getOriginalJsonPurchaseHistoryMethod;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Method querySkuDetailsAsyncMethod;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Method queryPurchaseHistoryAsyncMethod;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final C24870l inAppPurchaseSkuDetailsWrapper;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Set<String> historyPurchaseSet;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: t */
    @NotNull
    public static final AtomicBoolean f89143t = new AtomicBoolean(false);

    /* renamed from: v */
    @NotNull
    public static final AtomicBoolean f89145v = new AtomicBoolean(false);

    /* renamed from: w */
    @NotNull
    public static final Map<String, JSONObject> f89146w = new ConcurrentHashMap();

    /* renamed from: x */
    @NotNull
    public static final Map<String, JSONObject> f89147x = new ConcurrentHashMap();

    /* compiled from: InAppPurchaseBillingClientWrapper.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lei3/h$a;", "Ljava/lang/reflect/InvocationHandler;", "<init>", "()V", "", "proxy", "Ljava/lang/reflect/Method;", "m", "", "args", "invoke", "(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: ei3.h$a */
    public static final class a implements InvocationHandler {
        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(@NotNull Object proxy, @NotNull Method m14, Object[] args) {
            if (C72602a.m228783d(this)) {
                return null;
            }
            try {
                Intrinsics.checkNotNullParameter(proxy, "proxy");
                Intrinsics.checkNotNullParameter(m14, "m");
                if (Intrinsics.m123810e(m14.getName(), "onBillingSetupFinished")) {
                    C24866h.INSTANCE.m73775f().set(true);
                } else {
                    String name = m14.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "m.name");
                    if (C41405k.m130421z(name, "onBillingServiceDisconnected", false, 2, null)) {
                        C24866h.INSTANCE.m73775f().set(false);
                    }
                }
                return null;
            } catch (Throwable th4) {
                C72602a.m228781b(th4, this);
                return null;
            }
        }
    }

    /* compiled from: InAppPurchaseBillingClientWrapper.kt */
    @Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b&\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000e\u001a\u0004\u0018\u00010\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R#\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00158\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR#\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00158\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0014\u0010!\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0014\u0010\"\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u001fR\u0014\u0010#\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\u001fR\u0014\u0010$\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u001fR\u0014\u0010%\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010\u001fR\u0014\u0010&\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\u001fR\u0014\u0010'\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010\u001fR\u0014\u0010(\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010\u001fR\u0014\u0010)\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010\u001fR\u0014\u0010*\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010\u001fR\u0014\u0010+\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010\u001fR\u0014\u0010,\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010\u001fR\u0014\u0010-\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010\u001fR\u0014\u0010.\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010\u001fR\u0014\u0010/\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u0010\u001fR\u0014\u00100\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u0010\u001fR\u0014\u00101\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b1\u0010\u001fR\u0014\u00102\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b2\u0010\u001fR\u0014\u00103\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b3\u0010\u001fR\u0014\u00104\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b4\u0010\u001fR\u0014\u00105\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b5\u0010\u001fR\u0014\u00106\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b6\u0010\u001fR\u0014\u00107\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b7\u0010\u001fR\u0014\u00108\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b8\u0010\u001fR\u0014\u00109\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b9\u0010\u001fR\u0014\u0010:\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010\u0012R\u0018\u0010;\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006="}, m122960d2 = {"Lei3/h$b;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lei3/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;)Lei3/h;", "", "b", "(Landroid/content/Context;)V", "Ljava/lang/Class;", "billingClientClazz", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Ljava/lang/Class;)Ljava/lang/Object;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isServiceConnected", "Ljava/util/concurrent/atomic/AtomicBoolean;", PhoneLaunchActivity.TAG, "()Ljava/util/concurrent/atomic/AtomicBoolean;", "", "", "Lorg/json/JSONObject;", "purchaseDetailsMap", "Ljava/util/Map;", "d", "()Ljava/util/Map;", "skuDetailsMap", "e", "CLASSNAME_BILLING_CLIENT", "Ljava/lang/String;", "CLASSNAME_BILLING_CLIENT_BUILDER", "CLASSNAME_BILLING_CLIENT_STATE_LISTENER", "CLASSNAME_PURCHASE", "CLASSNAME_PURCHASES_RESULT", "CLASSNAME_PURCHASE_HISTORY_RECORD", "CLASSNAME_PURCHASE_HISTORY_RESPONSE_LISTENER", "CLASSNAME_PURCHASE_UPDATED_LISTENER", "CLASSNAME_SKU_DETAILS", "CLASSNAME_SKU_DETAILS_RESPONSE_LISTENER", "IN_APP", "METHOD_BUILD", "METHOD_ENABLE_PENDING_PURCHASES", "METHOD_GET_ORIGINAL_JSON", "METHOD_GET_PURCHASE_LIST", "METHOD_NEW_BUILDER", "METHOD_ON_BILLING_SERVICE_DISCONNECTED", "METHOD_ON_BILLING_SETUP_FINISHED", "METHOD_ON_PURCHASE_HISTORY_RESPONSE", "METHOD_ON_SKU_DETAILS_RESPONSE", "METHOD_QUERY_PURCHASES", "METHOD_QUERY_PURCHASE_HISTORY_ASYNC", "METHOD_QUERY_SKU_DETAILS_ASYNC", "METHOD_SET_LISTENER", "METHOD_START_CONNECTION", "PACKAGE_NAME", Codes.PRODUCT_ID, "initialized", "instance", "Lei3/h;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: ei3.h$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Object m73770a(Context context, Class<?> billingClientClazz) {
            Object objM73816e;
            Object objM73816e2;
            Object objM73816e3;
            Class<?> clsM73812a = C24871m.m73812a("com.android.billingclient.api.BillingClient$Builder");
            Class<?> clsM73812a2 = C24871m.m73812a("com.android.billingclient.api.PurchasesUpdatedListener");
            if (clsM73812a != null && clsM73812a2 != null) {
                Method methodM73815d = C24871m.m73815d(billingClientClazz, "newBuilder", Context.class);
                Method methodM73815d2 = C24871m.m73815d(clsM73812a, "enablePendingPurchases", new Class[0]);
                Method methodM73815d3 = C24871m.m73815d(clsM73812a, "setListener", clsM73812a2);
                Method methodM73815d4 = C24871m.m73815d(clsM73812a, "build", new Class[0]);
                if (methodM73815d == null || methodM73815d2 == null || methodM73815d3 == null || methodM73815d4 == null || (objM73816e = C24871m.m73816e(billingClientClazz, methodM73815d, null, context)) == null || (objM73816e2 = C24871m.m73816e(clsM73812a, methodM73815d3, objM73816e, Proxy.newProxyInstance(clsM73812a2.getClassLoader(), new Class[]{clsM73812a2}, new d()))) == null || (objM73816e3 = C24871m.m73816e(clsM73812a, methodM73815d2, objM73816e2, new Object[0])) == null) {
                    return null;
                }
                return C24871m.m73816e(clsM73812a, methodM73815d4, objM73816e3, new Object[0]);
            }
            return null;
        }

        /* renamed from: b */
        public final void m73771b(Context context) {
            Object objM73770a;
            C24870l c24870lM73811b = C24870l.INSTANCE.m73811b();
            if (c24870lM73811b == null) {
                return;
            }
            Class<?> clsM73812a = C24871m.m73812a("com.android.billingclient.api.BillingClient");
            Class<?> clsM73812a2 = C24871m.m73812a("com.android.billingclient.api.Purchase");
            Class<?> clsM73812a3 = C24871m.m73812a("com.android.billingclient.api.Purchase$PurchasesResult");
            Class<?> clsM73812a4 = C24871m.m73812a("com.android.billingclient.api.SkuDetails");
            Class<?> clsM73812a5 = C24871m.m73812a("com.android.billingclient.api.PurchaseHistoryRecord");
            Class<?> clsM73812a6 = C24871m.m73812a("com.android.billingclient.api.SkuDetailsResponseListener");
            Class<?> clsM73812a7 = C24871m.m73812a("com.android.billingclient.api.PurchaseHistoryResponseListener");
            if (clsM73812a == null || clsM73812a3 == null || clsM73812a2 == null || clsM73812a4 == null || clsM73812a6 == null || clsM73812a5 == null || clsM73812a7 == null) {
                return;
            }
            Method methodM73815d = C24871m.m73815d(clsM73812a, "queryPurchases", String.class);
            Method methodM73815d2 = C24871m.m73815d(clsM73812a3, "getPurchasesList", new Class[0]);
            Method methodM73815d3 = C24871m.m73815d(clsM73812a2, "getOriginalJson", new Class[0]);
            Method methodM73815d4 = C24871m.m73815d(clsM73812a4, "getOriginalJson", new Class[0]);
            Method methodM73815d5 = C24871m.m73815d(clsM73812a5, "getOriginalJson", new Class[0]);
            Method methodM73815d6 = C24871m.m73815d(clsM73812a, "querySkuDetailsAsync", c24870lM73811b.m73809e(), clsM73812a6);
            Method methodM73815d7 = C24871m.m73815d(clsM73812a, "queryPurchaseHistoryAsync", String.class, clsM73812a7);
            if (methodM73815d == null || methodM73815d2 == null || methodM73815d3 == null || methodM73815d4 == null || methodM73815d5 == null || methodM73815d6 == null || methodM73815d7 == null || (objM73770a = m73770a(context, clsM73812a)) == null) {
                return;
            }
            C24866h.m73762m(new C24866h(context, objM73770a, clsM73812a, clsM73812a3, clsM73812a2, clsM73812a4, clsM73812a5, clsM73812a6, clsM73812a7, methodM73815d, methodM73815d2, methodM73815d3, methodM73815d4, methodM73815d5, methodM73815d6, methodM73815d7, c24870lM73811b, null));
            C24866h c24866hM73756g = C24866h.m73756g();
            if (c24866hM73756g == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.iap.InAppPurchaseBillingClientWrapper");
            }
            C24866h.m73763n(c24866hM73756g);
        }

        @JvmStatic
        /* renamed from: c */
        public final synchronized C24866h m73772c(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (C24866h.m73755f().get()) {
                return C24866h.m73756g();
            }
            m73771b(context);
            C24866h.m73755f().set(true);
            return C24866h.m73756g();
        }

        @NotNull
        /* renamed from: d */
        public final Map<String, JSONObject> m73773d() {
            return C24866h.m73757h();
        }

        @NotNull
        /* renamed from: e */
        public final Map<String, JSONObject> m73774e() {
            return C24866h.m73760k();
        }

        @NotNull
        /* renamed from: f */
        public final AtomicBoolean m73775f() {
            return C24866h.m73761l();
        }

        public Companion() {
        }
    }

    /* compiled from: InAppPurchaseBillingClientWrapper.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0081\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u00020\u00102\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lei3/h$c;", "Ljava/lang/reflect/InvocationHandler;", "Ljava/lang/Runnable;", "runnable", "<init>", "(Lei3/h;Ljava/lang/Runnable;)V", "", "proxy", "Ljava/lang/reflect/Method;", "method", "", "args", "invoke", "(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;", "", "purchaseHistoryRecordList", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)V", "Ljava/lang/Runnable;", "getRunnable", "()Ljava/lang/Runnable;", "setRunnable", "(Ljava/lang/Runnable;)V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: ei3.h$c */
    public final class c implements InvocationHandler {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public Runnable runnable;

        /* renamed from: b */
        public final /* synthetic */ C24866h f89167b;

        public c(@NotNull C24866h this$0, Runnable runnable) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            this.f89167b = this$0;
            this.runnable = runnable;
        }

        /* renamed from: a */
        public final void m73776a(List<?> purchaseHistoryRecordList) {
            if (C72602a.m228783d(this)) {
                return;
            }
            try {
                for (Object obj : purchaseHistoryRecordList) {
                    try {
                        C24871m c24871m = C24871m.f89191a;
                        Object objM73816e = C24871m.m73816e(C24866h.m73758i(this.f89167b), C24866h.m73752c(this.f89167b), obj, new Object[0]);
                        String str = objM73816e instanceof String ? (String) objM73816e : null;
                        if (str != null) {
                            JSONObject jSONObject = new JSONObject(str);
                            jSONObject.put("packageName", C24866h.m73751b(this.f89167b).getPackageName());
                            if (jSONObject.has("productId")) {
                                String skuID = jSONObject.getString("productId");
                                C24866h.m73754e(this.f89167b).add(skuID);
                                Map<String, JSONObject> mapM73773d = C24866h.INSTANCE.m73773d();
                                Intrinsics.checkNotNullExpressionValue(skuID, "skuID");
                                mapM73773d.put(skuID, jSONObject);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                this.runnable.run();
            } catch (Throwable th4) {
                C72602a.m228781b(th4, this);
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(@NotNull Object proxy, @NotNull Method method, Object[] args) {
            if (C72602a.m228783d(this)) {
                return null;
            }
            try {
                Intrinsics.checkNotNullParameter(proxy, "proxy");
                Intrinsics.checkNotNullParameter(method, "method");
                if (Intrinsics.m123810e(method.getName(), "onPurchaseHistoryResponse")) {
                    Object obj = args == null ? null : args[1];
                    if (obj != null && (obj instanceof List)) {
                        m73776a((List) obj);
                    }
                }
                return null;
            } catch (Throwable th4) {
                C72602a.m228781b(th4, this);
                return null;
            }
        }
    }

    /* compiled from: InAppPurchaseBillingClientWrapper.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lei3/h$d;", "Ljava/lang/reflect/InvocationHandler;", "<init>", "()V", "", "proxy", "Ljava/lang/reflect/Method;", "m", "", "args", "invoke", "(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: ei3.h$d */
    public static final class d implements InvocationHandler {
        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(@NotNull Object proxy, @NotNull Method m14, Object[] args) {
            if (C72602a.m228783d(this)) {
                return null;
            }
            try {
                Intrinsics.checkNotNullParameter(proxy, "proxy");
                Intrinsics.checkNotNullParameter(m14, "m");
                return null;
            } catch (Throwable th4) {
                C72602a.m228781b(th4, this);
                return null;
            }
        }
    }

    /* compiled from: InAppPurchaseBillingClientWrapper.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0081\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lei3/h$e;", "Ljava/lang/reflect/InvocationHandler;", "Ljava/lang/Runnable;", "runnable", "<init>", "(Lei3/h;Ljava/lang/Runnable;)V", "", "proxy", "Ljava/lang/reflect/Method;", "m", "", "args", "invoke", "(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;", "", "skuDetailsObjectList", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)V", "Ljava/lang/Runnable;", "getRunnable", "()Ljava/lang/Runnable;", "setRunnable", "(Ljava/lang/Runnable;)V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: ei3.h$e */
    public final class e implements InvocationHandler {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public Runnable runnable;

        /* renamed from: b */
        public final /* synthetic */ C24866h f89169b;

        public e(@NotNull C24866h this$0, Runnable runnable) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            this.f89169b = this$0;
            this.runnable = runnable;
        }

        /* renamed from: a */
        public final void m73777a(@NotNull List<?> skuDetailsObjectList) {
            if (C72602a.m228783d(this)) {
                return;
            }
            try {
                Intrinsics.checkNotNullParameter(skuDetailsObjectList, "skuDetailsObjectList");
                for (Object obj : skuDetailsObjectList) {
                    try {
                        C24871m c24871m = C24871m.f89191a;
                        Object objM73816e = C24871m.m73816e(C24866h.m73759j(this.f89169b), C24866h.m73753d(this.f89169b), obj, new Object[0]);
                        String str = objM73816e instanceof String ? (String) objM73816e : null;
                        if (str != null) {
                            JSONObject jSONObject = new JSONObject(str);
                            if (jSONObject.has("productId")) {
                                String skuID = jSONObject.getString("productId");
                                Map<String, JSONObject> mapM73774e = C24866h.INSTANCE.m73774e();
                                Intrinsics.checkNotNullExpressionValue(skuID, "skuID");
                                mapM73774e.put(skuID, jSONObject);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                this.runnable.run();
            } catch (Throwable th4) {
                C72602a.m228781b(th4, this);
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(@NotNull Object proxy, @NotNull Method m14, Object[] args) {
            if (C72602a.m228783d(this)) {
                return null;
            }
            try {
                Intrinsics.checkNotNullParameter(proxy, "proxy");
                Intrinsics.checkNotNullParameter(m14, "m");
                if (Intrinsics.m123810e(m14.getName(), "onSkuDetailsResponse")) {
                    Object obj = args == null ? null : args[1];
                    if (obj != null && (obj instanceof List)) {
                        m73777a((List) obj);
                    }
                }
                return null;
            } catch (Throwable th4) {
                C72602a.m228781b(th4, this);
                return null;
            }
        }
    }

    public /* synthetic */ C24866h(Context context, Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, C24870l c24870l, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, obj, cls, cls2, cls3, cls4, cls5, cls6, cls7, method, method2, method3, method4, method5, method6, method7, c24870l);
    }

    /* renamed from: b */
    public static final /* synthetic */ Context m73751b(C24866h c24866h) {
        if (C72602a.m228783d(C24866h.class)) {
            return null;
        }
        try {
            return c24866h.context;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24866h.class);
            return null;
        }
    }

    /* renamed from: c */
    public static final /* synthetic */ Method m73752c(C24866h c24866h) {
        if (C72602a.m228783d(C24866h.class)) {
            return null;
        }
        try {
            return c24866h.getOriginalJsonPurchaseHistoryMethod;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24866h.class);
            return null;
        }
    }

    /* renamed from: d */
    public static final /* synthetic */ Method m73753d(C24866h c24866h) {
        if (C72602a.m228783d(C24866h.class)) {
            return null;
        }
        try {
            return c24866h.getOriginalJsonSkuMethod;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24866h.class);
            return null;
        }
    }

    /* renamed from: e */
    public static final /* synthetic */ Set m73754e(C24866h c24866h) {
        if (C72602a.m228783d(C24866h.class)) {
            return null;
        }
        try {
            return c24866h.historyPurchaseSet;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24866h.class);
            return null;
        }
    }

    /* renamed from: f */
    public static final /* synthetic */ AtomicBoolean m73755f() {
        if (C72602a.m228783d(C24866h.class)) {
            return null;
        }
        try {
            return f89143t;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24866h.class);
            return null;
        }
    }

    /* renamed from: g */
    public static final /* synthetic */ C24866h m73756g() {
        if (C72602a.m228783d(C24866h.class)) {
            return null;
        }
        try {
            return f89144u;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24866h.class);
            return null;
        }
    }

    /* renamed from: h */
    public static final /* synthetic */ Map m73757h() {
        if (C72602a.m228783d(C24866h.class)) {
            return null;
        }
        try {
            return f89146w;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24866h.class);
            return null;
        }
    }

    /* renamed from: i */
    public static final /* synthetic */ Class m73758i(C24866h c24866h) {
        if (C72602a.m228783d(C24866h.class)) {
            return null;
        }
        try {
            return c24866h.purchaseHistoryRecordClazz;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24866h.class);
            return null;
        }
    }

    /* renamed from: j */
    public static final /* synthetic */ Class m73759j(C24866h c24866h) {
        if (C72602a.m228783d(C24866h.class)) {
            return null;
        }
        try {
            return c24866h.skuDetailsClazz;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24866h.class);
            return null;
        }
    }

    /* renamed from: k */
    public static final /* synthetic */ Map m73760k() {
        if (C72602a.m228783d(C24866h.class)) {
            return null;
        }
        try {
            return f89147x;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24866h.class);
            return null;
        }
    }

    /* renamed from: l */
    public static final /* synthetic */ AtomicBoolean m73761l() {
        if (C72602a.m228783d(C24866h.class)) {
            return null;
        }
        try {
            return f89145v;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24866h.class);
            return null;
        }
    }

    /* renamed from: m */
    public static final /* synthetic */ void m73762m(C24866h c24866h) {
        if (C72602a.m228783d(C24866h.class)) {
            return;
        }
        try {
            f89144u = c24866h;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24866h.class);
        }
    }

    /* renamed from: n */
    public static final /* synthetic */ void m73763n(C24866h c24866h) {
        if (C72602a.m228783d(C24866h.class)) {
            return;
        }
        try {
            c24866h.m73769t();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24866h.class);
        }
    }

    /* renamed from: q */
    public static final void m73764q(C24866h this$0, Runnable queryPurchaseHistoryRunnable) {
        if (C72602a.m228783d(C24866h.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(queryPurchaseHistoryRunnable, "$queryPurchaseHistoryRunnable");
            this$0.m73768s("inapp", new ArrayList(this$0.historyPurchaseSet), queryPurchaseHistoryRunnable);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24866h.class);
        }
    }

    /* renamed from: o */
    public final void m73765o(@NotNull String skuType, @NotNull Runnable querySkuRunnable) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(skuType, "skuType");
            Intrinsics.checkNotNullParameter(querySkuRunnable, "querySkuRunnable");
            C24871m c24871m = C24871m.f89191a;
            Object objM73816e = C24871m.m73816e(this.purchaseResultClazz, this.getPurchaseListMethod, C24871m.m73816e(this.billingClientClazz, this.queryPurchasesMethod, this.billingClient, "inapp"), new Object[0]);
            List list = objM73816e instanceof List ? (List) objM73816e : null;
            if (list == null) {
                return;
            }
            try {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    C24871m c24871m2 = C24871m.f89191a;
                    Object objM73816e2 = C24871m.m73816e(this.purchaseClazz, this.getOriginalJsonMethod, obj, new Object[0]);
                    String str = objM73816e2 instanceof String ? (String) objM73816e2 : null;
                    if (str != null) {
                        JSONObject jSONObject = new JSONObject(str);
                        if (jSONObject.has("productId")) {
                            String skuID = jSONObject.getString("productId");
                            arrayList.add(skuID);
                            Map<String, JSONObject> map = f89146w;
                            Intrinsics.checkNotNullExpressionValue(skuID, "skuID");
                            map.put(skuID, jSONObject);
                        }
                    }
                }
                m73768s(skuType, arrayList, querySkuRunnable);
            } catch (JSONException unused) {
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: p */
    public final void m73766p(@NotNull String skuType, @NotNull final Runnable queryPurchaseHistoryRunnable) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(skuType, "skuType");
            Intrinsics.checkNotNullParameter(queryPurchaseHistoryRunnable, "queryPurchaseHistoryRunnable");
            m73767r(skuType, new Runnable() { // from class: ei3.g
                @Override // java.lang.Runnable
                public final void run() {
                    C24866h.m73764q(this.f89140d, queryPurchaseHistoryRunnable);
                }
            });
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: r */
    public final void m73767r(String skuType, Runnable runnable) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            Object objNewProxyInstance = Proxy.newProxyInstance(this.purchaseHistoryResponseListenerClazz.getClassLoader(), new Class[]{this.purchaseHistoryResponseListenerClazz}, new c(this, runnable));
            C24871m c24871m = C24871m.f89191a;
            C24871m.m73816e(this.billingClientClazz, this.queryPurchaseHistoryAsyncMethod, this.billingClient, skuType, objNewProxyInstance);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: s */
    public final void m73768s(String skuType, List<String> skuIDs, Runnable runnable) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            Object objNewProxyInstance = Proxy.newProxyInstance(this.skuDetailsResponseListenerClazz.getClassLoader(), new Class[]{this.skuDetailsResponseListenerClazz}, new e(this, runnable));
            Object objM73808d = this.inAppPurchaseSkuDetailsWrapper.m73808d(skuType, skuIDs);
            C24871m c24871m = C24871m.f89191a;
            C24871m.m73816e(this.billingClientClazz, this.querySkuDetailsAsyncMethod, this.billingClient, objM73808d, objNewProxyInstance);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: t */
    public final void m73769t() {
        Method methodM73815d;
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            Class<?> clsM73812a = C24871m.m73812a("com.android.billingclient.api.BillingClientStateListener");
            if (clsM73812a == null || (methodM73815d = C24871m.m73815d(this.billingClientClazz, "startConnection", clsM73812a)) == null) {
                return;
            }
            C24871m.m73816e(this.billingClientClazz, methodM73815d, this.billingClient, Proxy.newProxyInstance(clsM73812a.getClassLoader(), new Class[]{clsM73812a}, new a()));
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    public C24866h(Context context, Object obj, Class<?> cls, Class<?> cls2, Class<?> cls3, Class<?> cls4, Class<?> cls5, Class<?> cls6, Class<?> cls7, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, C24870l c24870l) {
        this.context = context;
        this.billingClient = obj;
        this.billingClientClazz = cls;
        this.purchaseResultClazz = cls2;
        this.purchaseClazz = cls3;
        this.skuDetailsClazz = cls4;
        this.purchaseHistoryRecordClazz = cls5;
        this.skuDetailsResponseListenerClazz = cls6;
        this.purchaseHistoryResponseListenerClazz = cls7;
        this.queryPurchasesMethod = method;
        this.getPurchaseListMethod = method2;
        this.getOriginalJsonMethod = method3;
        this.getOriginalJsonSkuMethod = method4;
        this.getOriginalJsonPurchaseHistoryMethod = method5;
        this.querySkuDetailsAsyncMethod = method6;
        this.queryPurchaseHistoryAsyncMethod = method7;
        this.inAppPurchaseSkuDetailsWrapper = c24870l;
        this.historyPurchaseSet = new CopyOnWriteArraySet();
    }
}
