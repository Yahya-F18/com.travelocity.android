package nn3;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.annotation.NonNull;
import com.expedia.android.foundation.remotelogger.model.ConfigurationKt;
import com.google.android.gms.tasks.Tasks;
import ho3.AbstractC32562k;
import ho3.InterfaceC32558g;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kn3.C40948g;
import nn3.InterfaceC55705l0;
import on3.C57977f;

/* compiled from: IdManager.java */
/* renamed from: nn3.k0 */
/* loaded from: classes10.dex */
public class C55703k0 implements InterfaceC55705l0 {

    /* renamed from: g */
    public static final Pattern f220793g = Pattern.compile("[^\\p{Alnum}]");

    /* renamed from: h */
    public static final String f220794h = Pattern.quote(AgentHeaderCreator.AGENT_DIVIDER);

    /* renamed from: a */
    public final C55707m0 f220795a;

    /* renamed from: b */
    public final Context f220796b;

    /* renamed from: c */
    public final String f220797c;

    /* renamed from: d */
    public final InterfaceC32558g f220798d;

    /* renamed from: e */
    public final C55693f0 f220799e;

    /* renamed from: f */
    public InterfaceC55705l0.a f220800f;

    public C55703k0(Context context, String str, InterfaceC32558g interfaceC32558g, C55693f0 c55693f0) {
        if (context == null) {
            throw new IllegalArgumentException("appContext must not be null");
        }
        if (str == null) {
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
        this.f220796b = context;
        this.f220797c = str;
        this.f220798d = interfaceC32558g;
        this.f220799e = c55693f0;
        this.f220795a = new C55707m0();
    }

    /* renamed from: c */
    public static String m173763c() {
        return "SYN_" + UUID.randomUUID().toString();
    }

    @NonNull
    /* renamed from: e */
    public static String m173764e(@NonNull String str) {
        return f220793g.matcher(str).replaceAll("").toLowerCase(Locale.US);
    }

    /* renamed from: k */
    public static boolean m173765k(String str) {
        return str != null && str.startsWith("SYN_");
    }

    @Override // nn3.InterfaceC55705l0
    @NonNull
    /* renamed from: a */
    public synchronized InterfaceC55705l0.a mo173766a() {
        if (!m173776n()) {
            return this.f220800f;
        }
        C40948g.m122788f().m122796i("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferencesM173748q = C55698i.m173748q(this.f220796b);
        String string = sharedPreferencesM173748q.getString("firebase.installation.id", null);
        C40948g.m122788f().m122796i("Cached Firebase Installation ID: " + string);
        if (this.f220799e.m173706d()) {
            FirebaseInstallationId firebaseInstallationIdM173768d = m173768d(false);
            C40948g.m122788f().m122796i("Fetched Firebase Installation ID: " + firebaseInstallationIdM173768d.getFid());
            if (firebaseInstallationIdM173768d.getFid() == null) {
                firebaseInstallationIdM173768d = new FirebaseInstallationId(string == null ? m173763c() : string, null);
            }
            if (Objects.equals(firebaseInstallationIdM173768d.getFid(), string)) {
                this.f220800f = InterfaceC55705l0.a.m173784a(m173774l(sharedPreferencesM173748q), firebaseInstallationIdM173768d);
            } else {
                this.f220800f = InterfaceC55705l0.a.m173784a(m173767b(firebaseInstallationIdM173768d.getFid(), sharedPreferencesM173748q), firebaseInstallationIdM173768d);
            }
        } else if (m173765k(string)) {
            this.f220800f = InterfaceC55705l0.a.m173785b(m173774l(sharedPreferencesM173748q));
        } else {
            this.f220800f = InterfaceC55705l0.a.m173785b(m173767b(m173763c(), sharedPreferencesM173748q));
        }
        C40948g.m122788f().m122796i("Install IDs: " + this.f220800f);
        return this.f220800f;
    }

    @NonNull
    /* renamed from: b */
    public final synchronized String m173767b(String str, SharedPreferences sharedPreferences) {
        String strM173764e;
        strM173764e = m173764e(UUID.randomUUID().toString());
        C40948g.m122788f().m122796i("Created new Crashlytics installation ID: " + strM173764e + " for FID: " + str);
        sharedPreferences.edit().putString("crashlytics.installation.id", strM173764e).putString("firebase.installation.id", str).apply();
        return strM173764e;
    }

    @NonNull
    /* renamed from: d */
    public FirebaseInstallationId m173768d(boolean z14) {
        String strMo96400b;
        C57977f.m181331e();
        String str = null;
        if (z14) {
            try {
                strMo96400b = ((AbstractC32562k) Tasks.await(this.f220798d.mo53324a(false), ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY, TimeUnit.MILLISECONDS)).mo96400b();
            } catch (Exception e14) {
                C40948g.m122788f().m122799l("Error getting Firebase authentication token.", e14);
            }
        } else {
            strMo96400b = null;
        }
        try {
            str = (String) Tasks.await(this.f220798d.getId(), ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY, TimeUnit.MILLISECONDS);
        } catch (Exception e15) {
            C40948g.m122788f().m122799l("Error getting Firebase installation id.", e15);
        }
        return new FirebaseInstallationId(str, strMo96400b);
    }

    /* renamed from: f */
    public String m173769f() {
        return this.f220797c;
    }

    /* renamed from: g */
    public String m173770g() {
        return this.f220795a.m173789a(this.f220796b);
    }

    /* renamed from: h */
    public String m173771h() {
        return String.format(Locale.US, "%s/%s", m173775m(Build.MANUFACTURER), m173775m(Build.MODEL));
    }

    /* renamed from: i */
    public String m173772i() {
        return m173775m(Build.VERSION.INCREMENTAL);
    }

    /* renamed from: j */
    public String m173773j() {
        return m173775m(Build.VERSION.RELEASE);
    }

    /* renamed from: l */
    public final String m173774l(SharedPreferences sharedPreferences) {
        return sharedPreferences.getString("crashlytics.installation.id", null);
    }

    /* renamed from: m */
    public final String m173775m(String str) {
        return str.replaceAll(f220794h, "");
    }

    /* renamed from: n */
    public final boolean m173776n() {
        InterfaceC55705l0.a aVar = this.f220800f;
        if (aVar != null) {
            return aVar.mo173684e() == null && this.f220799e.m173706d();
        }
        return true;
    }
}
