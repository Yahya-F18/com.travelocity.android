package com.salesforce.marketingcloud.storage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.util.Crypto;
import java.io.UnsupportedEncodingException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.storage.b */
/* loaded from: classes11.dex */
public interface InterfaceC20301b {

    /* renamed from: a */
    public static final String f69426a = "mcsdk_custprefs_%s";

    /* renamed from: b */
    public static final String f69427b = "et_attributes_cache";

    /* renamed from: c */
    public static final String f69428c = "et_tags_cache";

    /* renamed from: d */
    public static final String f69429d = "et_subscriber_cache";

    /* renamed from: e */
    public static final String f69430e = "gcm_reg_id_key";

    /* renamed from: f */
    public static final String f69431f = "et_session_id_cache";

    /* renamed from: g */
    public static final String f69432g = "et_user_id_cache";

    /* renamed from: h */
    public static final String f69433h = "mc_last_sent_registration";

    /* renamed from: i */
    public static final String f69434i = "sender_id";

    /* renamed from: j */
    public static final String f69435j = "subscriber_jwt";

    /* renamed from: k */
    public static final String f69436k = "predictive_intelligence_identifier";

    /* renamed from: l */
    public static final String f69437l = "data_migration_complete";

    /* renamed from: com.salesforce.marketingcloud.storage.b$a */
    public static class a implements InterfaceC20301b {

        /* renamed from: p */
        public static final String f69438p = "true";

        /* renamed from: m */
        private final SharedPreferences f69439m;

        /* renamed from: n */
        private final Crypto f69440n;

        /* renamed from: o */
        private final Crypto f69441o;

        public a(@NonNull Context context, @NonNull Crypto crypto, @NonNull String str) {
            this(context, crypto, str, null);
        }

        /* renamed from: b */
        private void m58736b() {
            if (this.f69439m.contains("gcm_sender_id")) {
                this.f69439m.edit().remove("gcm_sender_id").apply();
            }
        }

        /* renamed from: c */
        private String m58737c(@NonNull String str, String str2) {
            return m58733a(str, str2, this.f69440n);
        }

        /* renamed from: d */
        private void m58739d(@NonNull String str, @NonNull String str2) throws GeneralSecurityException, UnsupportedEncodingException {
            this.f69439m.edit().putString(str, this.f69440n.encString(str2)).apply();
        }

        @Override // com.salesforce.marketingcloud.storage.InterfaceC20301b
        /* renamed from: a */
        public final void mo58655a() {
            this.f69439m.edit().clear().apply();
        }

        public a(@NonNull Context context, @NonNull Crypto crypto, @NonNull String str, Crypto crypto2) {
            this(context, crypto, str, crypto2, false);
        }

        /* renamed from: a */
        private String m58733a(@NonNull String str, String str2, @NonNull Crypto crypto) {
            String strDecString = null;
            String string = this.f69439m.getString(str, null);
            if (string != null) {
                try {
                    strDecString = crypto.decString(string);
                } catch (Exception e14) {
                    C20144g.m57938e(AbstractC20339l.f69615f, e14, "Failed to encrypt %s", str);
                }
            }
            return strDecString == null ? str2 : strDecString;
        }

        /* renamed from: c */
        private boolean m58738c() {
            return !this.f69439m.contains(InterfaceC20301b.f69437l);
        }

        @Override // com.salesforce.marketingcloud.storage.InterfaceC20301b
        /* renamed from: b */
        public final String mo58658b(String str, String str2) {
            return m58737c(str, str2);
        }

        public a(@NonNull Context context, @NonNull Crypto crypto, @NonNull String str, Crypto crypto2, boolean z14) {
            this.f69439m = context.getSharedPreferences(m58735b(str), 0);
            if (z14) {
                C20144g.m57923a(AbstractC20339l.f69615f, "SFMC New Installation or Encryption Change detected. Resetting the SDK data.", new Object[0]);
                mo58655a();
            }
            this.f69440n = crypto;
            this.f69441o = crypto2;
            m58736b();
            m58734a(z14);
        }

        /* renamed from: a */
        private void m58734a(boolean z14) {
            if (z14) {
                C20144g.m57923a(AbstractC20339l.f69615f, "migration not needed skipping ...", new Object[0]);
                mo58657a(InterfaceC20301b.f69437l, f69438p);
                return;
            }
            boolean zM58738c = m58738c();
            if (zM58738c && this.f69441o == null) {
                mo58655a();
                return;
            }
            if (!zM58738c || this.f69441o == null) {
                return;
            }
            try {
                Iterator<Map.Entry<String, ?>> it = this.f69439m.getAll().entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    String strM58733a = m58733a(key, null, this.f69441o);
                    if (strM58733a != null) {
                        mo58657a(key, strM58733a);
                    }
                }
                mo58657a(InterfaceC20301b.f69437l, f69438p);
            } catch (Exception e14) {
                C20144g.m57928b(AbstractC20339l.f69615f, e14, "Unable to migrate preferences. Starting fresh ...", new Object[0]);
                mo58655a();
            }
        }

        /* renamed from: b */
        public static String m58735b(String str) {
            return String.format(Locale.ENGLISH, InterfaceC20301b.f69426a, str);
        }

        @Override // com.salesforce.marketingcloud.storage.InterfaceC20301b
        /* renamed from: a */
        public final void mo58657a(String str, String str2) {
            try {
                m58739d(str, str2);
            } catch (UnsupportedEncodingException | GeneralSecurityException e14) {
                C20144g.m57937e(AbstractC20339l.f69615f, String.format(Locale.ENGLISH, "Value for key %s not stored.", str), e14);
            }
        }

        @Override // com.salesforce.marketingcloud.storage.InterfaceC20301b
        /* renamed from: a */
        public final void mo58656a(@NonNull String str) {
            this.f69439m.edit().remove(str).apply();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.salesforce.marketingcloud.storage.b$b */
    public @interface b {
    }

    /* renamed from: a */
    void mo58655a();

    /* renamed from: a */
    void mo58656a(String str);

    /* renamed from: a */
    void mo58657a(String str, String str2);

    /* renamed from: b */
    String mo58658b(String str, String str2);
}
