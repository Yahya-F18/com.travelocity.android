package com.google.firebase.messaging;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.appsflyer.AppsFlyerProperties;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.cloudmessaging.Rpc;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import dp3.InterfaceC22896i;
import eo3.InterfaceC25366j;
import go3.InterfaceC30523b;
import ho3.AbstractC32562k;
import ho3.InterfaceC32558g;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;
import p594s3.ExecutorC67140i;

/* compiled from: GmsRpc.java */
/* renamed from: com.google.firebase.messaging.e0 */
/* loaded from: classes10.dex */
public class C19351e0 {

    /* renamed from: a */
    public final FirebaseApp f63960a;

    /* renamed from: b */
    public final C19365j0 f63961b;

    /* renamed from: c */
    public final Rpc f63962c;

    /* renamed from: d */
    public final InterfaceC30523b<InterfaceC22896i> f63963d;

    /* renamed from: e */
    public final InterfaceC30523b<InterfaceC25366j> f63964e;

    /* renamed from: f */
    public final InterfaceC32558g f63965f;

    public C19351e0(FirebaseApp firebaseApp, C19365j0 c19365j0, InterfaceC30523b<InterfaceC22896i> interfaceC30523b, InterfaceC30523b<InterfaceC25366j> interfaceC30523b2, InterfaceC32558g interfaceC32558g) {
        this(firebaseApp, c19365j0, new Rpc(firebaseApp.m53256k()), interfaceC30523b, interfaceC30523b2, interfaceC32558g);
    }

    /* renamed from: a */
    public static /* synthetic */ String m53466a(C19351e0 c19351e0, Task task) {
        c19351e0.getClass();
        return c19351e0.m53474h((Bundle) task.getResult(IOException.class));
    }

    /* renamed from: b */
    public static String m53467b(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    /* renamed from: i */
    public static boolean m53468i(String str) {
        return "SERVICE_NOT_AVAILABLE".equals(str) || "INTERNAL_SERVER_ERROR".equals(str) || "InternalServerError".equals(str);
    }

    /* renamed from: c */
    public Task<?> m53469c() {
        Bundle bundle = new Bundle();
        bundle.putString("delete", "1");
        return m53470d(m53477l(C19365j0.m53532c(this.f63960a), "*", bundle));
    }

    /* renamed from: d */
    public final Task<String> m53470d(Task<Bundle> task) {
        return task.continueWith(new ExecutorC67140i(), new Continuation() { // from class: com.google.firebase.messaging.d0
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task2) {
                return C19351e0.m53466a(this.f63955a, task2);
            }
        });
    }

    /* renamed from: e */
    public final String m53471e() {
        try {
            return m53467b(MessageDigest.getInstance("SHA-1").digest(this.f63960a.m53257n().getBytes()));
        } catch (NoSuchAlgorithmException unused) {
            return "[HASH-ERROR]";
        }
    }

    /* renamed from: f */
    public Task<CloudMessage> m53472f() {
        return this.f63962c.getProxiedNotificationData();
    }

    /* renamed from: g */
    public Task<String> m53473g() {
        return m53470d(m53477l(C19365j0.m53532c(this.f63960a), "*", new Bundle()));
    }

    /* renamed from: h */
    public final String m53474h(Bundle bundle) throws IOException {
        if (bundle == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString("error");
        if ("RST".equals(string3)) {
            throw new IOException("INSTANCE_ID_RESET");
        }
        if (string3 != null) {
            throw new IOException(string3);
        }
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    /* renamed from: j */
    public final void m53475j(String str, String str2, Bundle bundle) throws ExecutionException, InterruptedException {
        InterfaceC25366j.a aVarMo75240a;
        bundle.putString("scope", str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        bundle.putString("gmp_app_id", this.f63960a.m53258o().m53351c());
        bundle.putString("gmsv", Integer.toString(this.f63961b.m53535d()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.f63961b.m53533a());
        bundle.putString("app_ver_name", this.f63961b.m53534b());
        bundle.putString("firebase-app-name-hash", m53471e());
        try {
            String strMo96400b = ((AbstractC32562k) Tasks.await(this.f63965f.mo53324a(false))).mo96400b();
            if (TextUtils.isEmpty(strMo96400b)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", strMo96400b);
            }
        } catch (InterruptedException | ExecutionException e14) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e14);
        }
        bundle.putString(AppsFlyerProperties.APP_ID, (String) Tasks.await(this.f63965f.getId()));
        bundle.putString("cliv", "fcm-24.1.0");
        InterfaceC25366j interfaceC25366j = this.f63964e.get();
        InterfaceC22896i interfaceC22896i = this.f63963d.get();
        if (interfaceC25366j == null || interfaceC22896i == null || (aVarMo75240a = interfaceC25366j.mo75240a("fire-iid")) == InterfaceC25366j.a.NONE) {
            return;
        }
        bundle.putString("Firebase-Client-Log-Type", Integer.toString(aVarMo75240a.m75245b()));
        bundle.putString("Firebase-Client", interfaceC22896i.getUserAgent());
    }

    /* renamed from: k */
    public Task<Void> m53476k(boolean z14) {
        return this.f63962c.setRetainProxiedNotifications(z14);
    }

    /* renamed from: l */
    public final Task<Bundle> m53477l(String str, String str2, Bundle bundle) {
        try {
            m53475j(str, str2, bundle);
            return this.f63962c.send(bundle);
        } catch (InterruptedException | ExecutionException e14) {
            return Tasks.forException(e14);
        }
    }

    /* renamed from: m */
    public Task<?> m53478m(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        return m53470d(m53477l(str, "/topics/" + str2, bundle));
    }

    /* renamed from: n */
    public Task<?> m53479n(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        bundle.putString("delete", "1");
        return m53470d(m53477l(str, "/topics/" + str2, bundle));
    }

    public C19351e0(FirebaseApp firebaseApp, C19365j0 c19365j0, Rpc rpc, InterfaceC30523b<InterfaceC22896i> interfaceC30523b, InterfaceC30523b<InterfaceC25366j> interfaceC30523b2, InterfaceC32558g interfaceC32558g) {
        this.f63960a = firebaseApp;
        this.f63961b = c19365j0;
        this.f63962c = rpc;
        this.f63963d = interfaceC30523b;
        this.f63964e = interfaceC30523b2;
        this.f63965f = interfaceC32558g;
    }
}
