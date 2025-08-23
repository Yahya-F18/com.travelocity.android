package kr3;

import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: PersistenceManagerImpl.java */
/* renamed from: kr3.z */
/* loaded from: classes11.dex */
public final class C41616z implements InterfaceC41615y {

    /* renamed from: b */
    public static InterfaceC41615y f165430b;

    /* renamed from: a */
    public final SharedPreferences f165431a;

    public C41616z(Context context) {
        this.f165431a = context.getSharedPreferences("button_shared_preferences", 0);
    }

    /* renamed from: g */
    public static InterfaceC41615y m131194g(Context context) {
        if (f165430b == null) {
            f165430b = new C41616z(context);
        }
        return f165430b;
    }

    @Override // kr3.InterfaceC41615y
    /* renamed from: a */
    public String mo131188a() {
        return this.f165431a.getString("btn_session_id", null);
    }

    @Override // kr3.InterfaceC41615y
    /* renamed from: b */
    public void mo131189b(String str) {
        this.f165431a.edit().putString("btn_session_id", str).apply();
    }

    @Override // kr3.InterfaceC41615y
    /* renamed from: c */
    public void mo131190c(boolean z14) {
        this.f165431a.edit().putBoolean("btn_checked_deferred_deep_link", z14).apply();
    }

    @Override // kr3.InterfaceC41615y
    public void clear() {
        this.f165431a.edit().clear().apply();
    }

    @Override // kr3.InterfaceC41615y
    /* renamed from: d */
    public void mo131191d(String str) {
        this.f165431a.edit().putString("btn_source_token", str).apply();
    }

    @Override // kr3.InterfaceC41615y
    /* renamed from: e */
    public boolean mo131192e() {
        return this.f165431a.getBoolean("btn_checked_deferred_deep_link", false);
    }

    @Override // kr3.InterfaceC41615y
    /* renamed from: f */
    public String mo131193f() {
        return this.f165431a.getString("btn_source_token", null);
    }
}
