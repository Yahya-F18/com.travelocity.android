package yh3;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import android.util.Patterns;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.facebook.C18749v;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.C41081x;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import oi3.C57569k0;
import org.jetbrains.annotations.NotNull;
import ti3.C72602a;
import zh3.C87383d;

/* compiled from: UserDataStore.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000b\u001a\u00020\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0018\u001a\n \u0016*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001eR$\u0010\"\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R$\u0010#\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010!R$\u0010%\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010$¨\u0006&"}, m122960d2 = {"Lyh3/g0;", "", "<init>", "()V", "", "e", "", "b", "()Ljava/lang/String;", "", "ud", "g", "(Ljava/util/Map;)V", Element.JSON_PROPERTY_KEY, "value", "h", "(Ljava/lang/String;Ljava/lang/String;)V", "d", "type", "data", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "TAG", "Landroid/content/SharedPreferences;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroid/content/SharedPreferences;", "sharedPreferences", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "initialized", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "externalHashedUserData", "internalHashedUserData", "()Ljava/util/Map;", "enabledInternalUserData", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: yh3.g0 */
/* loaded from: classes7.dex */
public final class C85464g0 {

    /* renamed from: c, reason: from kotlin metadata */
    public static SharedPreferences sharedPreferences;

    /* renamed from: a */
    @NotNull
    public static final C85464g0 f352768a = new C85464g0();

    /* renamed from: b, reason: from kotlin metadata */
    public static final String TAG = C85464g0.class.getSimpleName();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final AtomicBoolean initialized = new AtomicBoolean(false);

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, String> externalHashedUserData = new ConcurrentHashMap<>();

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, String> internalHashedUserData = new ConcurrentHashMap<>();

    @JvmStatic
    @NotNull
    /* renamed from: b */
    public static final String m268536b() {
        if (C72602a.m228783d(C85464g0.class)) {
            return null;
        }
        try {
            if (!initialized.get()) {
                f352768a.m268541d();
            }
            HashMap map = new HashMap();
            map.putAll(externalHashedUserData);
            map.putAll(f352768a.m268540c());
            return C57569k0.m179932g0(map);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85464g0.class);
            return null;
        }
    }

    @JvmStatic
    /* renamed from: e */
    public static final void m268537e() {
        if (C72602a.m228783d(C85464g0.class)) {
            return;
        }
        try {
            if (initialized.get()) {
                return;
            }
            f352768a.m268541d();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85464g0.class);
        }
    }

    @JvmStatic
    /* renamed from: g */
    public static final void m268538g(@NotNull Map<String, String> ud4) {
        List<String> listM130255j;
        if (C72602a.m228783d(C85464g0.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(ud4, "ud");
            if (!initialized.get()) {
                f352768a.m268541d();
            }
            for (Map.Entry<String, String> entry : ud4.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                C57569k0 c57569k0 = C57569k0.f228819a;
                C85464g0 c85464g0 = f352768a;
                int i14 = 1;
                int length = value.length() - 1;
                int i15 = 0;
                boolean z14 = false;
                while (i15 <= length) {
                    boolean z15 = Intrinsics.m123814i(value.charAt(!z14 ? i15 : length), 32) <= 0;
                    if (z14) {
                        if (!z15) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z15) {
                        i15++;
                    } else {
                        z14 = true;
                    }
                }
                String strM179899A0 = C57569k0.m179899A0(c85464g0.m268542f(key, value.subSequence(i15, length + 1).toString()));
                ConcurrentHashMap<String, String> concurrentHashMap = internalHashedUserData;
                if (concurrentHashMap.containsKey(key)) {
                    String str = concurrentHashMap.get(key);
                    String[] strArr = null;
                    if (str != null && (listM130255j = new Regex(",").m130255j(str, 0)) != null) {
                        Object[] array = listM130255j.toArray(new String[0]);
                        if (array == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                        }
                        strArr = (String[]) array;
                    }
                    if (strArr == null) {
                        strArr = new String[0];
                    }
                    Set setM123632h = C41081x.m123632h(Arrays.copyOf(strArr, strArr.length));
                    if (setM123632h.contains(strM179899A0)) {
                        return;
                    }
                    StringBuilder sb4 = new StringBuilder();
                    if (strArr.length == 0) {
                        sb4.append(strM179899A0);
                    } else if (strArr.length < 5) {
                        sb4.append(str);
                        sb4.append(",");
                        sb4.append(strM179899A0);
                    } else {
                        while (true) {
                            int i16 = i14 + 1;
                            sb4.append(strArr[i14]);
                            sb4.append(",");
                            if (i16 >= 5) {
                                break;
                            } else {
                                i14 = i16;
                            }
                        }
                        sb4.append(strM179899A0);
                        setM123632h.remove(strArr[0]);
                    }
                    internalHashedUserData.put(key, sb4.toString());
                } else {
                    concurrentHashMap.put(key, strM179899A0);
                }
            }
            C85464g0 c85464g02 = f352768a;
            C57569k0 c57569k02 = C57569k0.f228819a;
            c85464g02.m268543h("com.facebook.appevents.UserDataStore.internalUserData", C57569k0.m179932g0(internalHashedUserData));
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85464g0.class);
        }
    }

    /* renamed from: i */
    public static final void m268539i(String key, String value) {
        if (C72602a.m228783d(C85464g0.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(key, "$key");
            Intrinsics.checkNotNullParameter(value, "$value");
            if (!initialized.get()) {
                f352768a.m268541d();
            }
            SharedPreferences sharedPreferences2 = sharedPreferences;
            if (sharedPreferences2 != null) {
                sharedPreferences2.edit().putString(key, value).apply();
            } else {
                Intrinsics.m123828w("sharedPreferences");
                throw null;
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C85464g0.class);
        }
    }

    /* renamed from: c */
    public final Map<String, String> m268540c() {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            Set<String> setM274463b = C87383d.INSTANCE.m274463b();
            for (String str : internalHashedUserData.keySet()) {
                if (setM274463b.contains(str)) {
                    map.put(str, internalHashedUserData.get(str));
                }
            }
            return map;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* renamed from: d */
    public final synchronized void m268541d() {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = initialized;
            if (atomicBoolean.get()) {
                return;
            }
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(C18749v.m49442l());
            Intrinsics.checkNotNullExpressionValue(defaultSharedPreferences, "getDefaultSharedPreferences(FacebookSdk.getApplicationContext())");
            sharedPreferences = defaultSharedPreferences;
            if (defaultSharedPreferences == null) {
                Intrinsics.m123828w("sharedPreferences");
                throw null;
            }
            String string = defaultSharedPreferences.getString("com.facebook.appevents.UserDataStore.userData", "");
            if (string == null) {
                string = "";
            }
            SharedPreferences sharedPreferences2 = sharedPreferences;
            if (sharedPreferences2 == null) {
                Intrinsics.m123828w("sharedPreferences");
                throw null;
            }
            String string2 = sharedPreferences2.getString("com.facebook.appevents.UserDataStore.internalUserData", "");
            if (string2 == null) {
                string2 = "";
            }
            externalHashedUserData.putAll(C57569k0.m179925c0(string));
            internalHashedUserData.putAll(C57569k0.m179925c0(string2));
            atomicBoolean.set(true);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: f */
    public final String m268542f(String type, String data) {
        String strSubstring;
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            int length = data.length() - 1;
            int i14 = 0;
            boolean z14 = false;
            while (i14 <= length) {
                boolean z15 = Intrinsics.m123814i(data.charAt(!z14 ? i14 : length), 32) <= 0;
                if (z14) {
                    if (!z15) {
                        break;
                    }
                    length--;
                } else if (z15) {
                    i14++;
                } else {
                    z14 = true;
                }
            }
            String string = data.subSequence(i14, length + 1).toString();
            if (string == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = string.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
            if (Intrinsics.m123810e("em", type)) {
                if (!Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
                    Log.e(TAG, "Setting email failure: this is not a valid email address");
                    return "";
                }
            } else {
                if (Intrinsics.m123810e("ph", type)) {
                    return new Regex("[^0-9]").replace(lowerCase, "");
                }
                if (Intrinsics.m123810e("ge", type)) {
                    if (lowerCase.length() <= 0) {
                        strSubstring = "";
                    } else {
                        if (lowerCase == null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        strSubstring = lowerCase.substring(0, 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    }
                    if (!Intrinsics.m123810e(PhoneLaunchActivity.TAG, strSubstring) && !Intrinsics.m123810e("m", strSubstring)) {
                        Log.e(TAG, "Setting gender failure: the supported value for gender is f or m");
                        return "";
                    }
                    return strSubstring;
                }
            }
            return lowerCase;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* renamed from: h */
    public final void m268543h(final String key, final String value) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            C18749v.m49450t().execute(new Runnable() { // from class: yh3.f0
                @Override // java.lang.Runnable
                public final void run() {
                    C85464g0.m268539i(key, value);
                }
            });
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }
}
