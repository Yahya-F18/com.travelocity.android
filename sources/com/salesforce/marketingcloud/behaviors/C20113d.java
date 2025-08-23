package com.salesforce.marketingcloud.behaviors;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4110l0;
import androidx.view.InterfaceC4147w;
import com.salesforce.marketingcloud.AbstractC20143f;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.InitializationStatus;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.behaviors.d */
/* loaded from: classes11.dex */
public final class C20113d extends AbstractC20143f implements InterfaceC4147w {

    /* renamed from: g */
    static C20113d f68478g;

    /* renamed from: d */
    private final Application f68479d;

    /* renamed from: e */
    private final AtomicBoolean f68480e = new AtomicBoolean(false);

    /* renamed from: f */
    AtomicBoolean f68481f = new AtomicBoolean(false);

    private C20113d(Application application) {
        this.f68479d = application;
    }

    /* renamed from: a */
    public static synchronized C20113d m57757a(Application application) {
        try {
            if (f68478g == null) {
                f68478g = new C20113d(application);
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f68478g;
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    @NonNull
    public String componentName() {
        return "LifecycleManager";
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    public JSONObject componentState() {
        return null;
    }

    @InterfaceC4110l0(AbstractC4126q.a.ON_STOP)
    public void onApplicationBackgrounded() {
        if (this.f68481f.getAndSet(false)) {
            C20144g.m57923a(C20112c.f68468k, "Application went into the background.", new Object[0]);
            C20112c.m57754a(this.f68479d, EnumC20110a.BEHAVIOR_APP_BACKGROUNDED, new Bundle());
        }
    }

    @InterfaceC4110l0(AbstractC4126q.a.ON_START)
    public void onApplicationForegrounded() {
        if (this.f68481f.getAndSet(true) || !this.f68480e.get()) {
            return;
        }
        C20144g.m57923a(C20112c.f68468k, "Application came into the foreground.", new Object[0]);
        C20112c.m57754a(this.f68479d, EnumC20110a.BEHAVIOR_APP_FOREGROUNDED, new Bundle());
    }

    @Override // com.salesforce.marketingcloud.AbstractC20143f, com.salesforce.marketingcloud.InterfaceC20119d
    public void tearDown(boolean z14) {
        this.f68480e.set(false);
    }

    @Override // com.salesforce.marketingcloud.AbstractC20143f
    /* renamed from: a */
    public void mo57578a(@NonNull InitializationStatus.C20051a c20051a) {
        this.f68480e.set(true);
        if (this.f68481f.get()) {
            C20112c.m57754a(this.f68479d, EnumC20110a.BEHAVIOR_APP_FOREGROUNDED, null);
        }
    }
}
