package com.arkoselabs.sdk.activities;

import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import com.arkoselabs.sdk.C8777R;
import java.util.Objects;
import p316ib.C33975a;
import p316ib.C33976b;
import p316ib.C33979e;

/* loaded from: classes12.dex */
public class ShowEnforcementActivity extends AppCompatActivity {
    /* renamed from: a */
    public final C33975a m35121a() {
        try {
            return C33979e.m101131a(this).m101095b(new C33975a.a() { // from class: jb.a
                @Override // p316ib.C33975a.a
                /* renamed from: a */
                public final void mo27231a(C33976b c33976b) {
                    this.f139618a.m35122a(c33976b);
                }
            }).m101097d(new C33975a.c() { // from class: jb.b
                @Override // p316ib.C33975a.c
                /* renamed from: a */
                public final void mo27232a(C33976b c33976b) {
                    this.f139619a.m35124b(c33976b);
                }
            }).m101096c(new C33975a.b() { // from class: jb.c
                @Override // p316ib.C33975a.b
                /* renamed from: a */
                public final void mo27233a(C33976b c33976b) {
                    this.f139620a.m35126c(c33976b);
                }
            }).m101101h(new C33975a.g() { // from class: jb.d
                @Override // p316ib.C33975a.g
                /* renamed from: a */
                public final void mo101106a(C33976b c33976b) {
                    this.f139621a.m35128d(c33976b);
                }
            }).m101104l(new C33975a.k() { // from class: jb.e
                @Override // p316ib.C33975a.k
                /* renamed from: a */
                public final void mo101108a(C33976b c33976b) {
                    this.f139622a.m35130e(c33976b);
                }
            }).m101099f(new C33975a.e() { // from class: jb.f
                @Override // p316ib.C33975a.e
                public final void onReady() {
                    this.f139623a.m35123b();
                }
            }).m101102i(new C33975a.h() { // from class: jb.g
                @Override // p316ib.C33975a.h
                public final void onShow() {
                    this.f139624a.m35125c();
                }
            }).m101098e(new C33975a.d() { // from class: jb.h
                @Override // p316ib.C33975a.d
                public final void onHide() {
                    this.f139625a.m35127d();
                }
            }).m101100g(new C33975a.f() { // from class: jb.i
                @Override // p316ib.C33975a.f
                public final void onReset() {
                    this.f139626a.m35129e();
                }
            }).m101103j(new C33975a.j() { // from class: jb.j
                @Override // p316ib.C33975a.j
                /* renamed from: a */
                public final void mo101107a() {
                    this.f139627a.m35131f();
                }
            });
        } catch (Exception e14) {
            String message = e14.getMessage();
            Objects.requireNonNull(message);
            Log.e("ArkoseChallenge", message);
            return null;
        }
    }

    /* renamed from: b */
    public final /* synthetic */ void m35124b(C33976b c33976b) {
        Log.i("ArkoseChallenge", "Arkose Enforcement Challenge Fail -> ShowEnforcementActivity : " + c33976b.m101110a().toString() + ")");
        throw null;
    }

    /* renamed from: c */
    public final /* synthetic */ void m35126c(C33976b c33976b) {
        Log.i("ArkoseChallenge", "Arkose Enforcement Challenge Error -> ShowEnforcementActivity : " + c33976b.m101110a().toString() + ")");
        throw null;
    }

    /* renamed from: d */
    public final /* synthetic */ void m35128d(C33976b c33976b) {
        Log.i("ArkoseChallenge", "Arkose Enforcement Challenge Resize -> ShowEnforcementActivity : " + c33976b.m101110a().toString() + ")");
        throw null;
    }

    /* renamed from: e */
    public final /* synthetic */ void m35130e(C33976b c33976b) {
        throw null;
    }

    /* renamed from: f */
    public final /* synthetic */ void m35131f() {
        throw null;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C8777R.layout.activity_show_enforcement);
        if (getIntent() != null && getIntent().hasExtra("callback") && getIntent().getSerializableExtra("callback") != null) {
            throw new ClassCastException();
        }
        C33975a c33975aM35121a = m35121a();
        if (c33975aM35121a != null) {
            c33975aM35121a.m101105p();
        }
    }

    /* renamed from: e */
    public final /* synthetic */ void m35129e() {
        throw null;
    }

    /* renamed from: b */
    public final /* synthetic */ void m35123b() {
        throw null;
    }

    /* renamed from: c */
    public final /* synthetic */ void m35125c() {
        throw null;
    }

    /* renamed from: d */
    public final /* synthetic */ void m35127d() {
        throw null;
    }

    /* renamed from: a */
    public final /* synthetic */ void m35122a(C33976b c33976b) {
        Log.i("ArkoseChallenge", "Arkose Enforcement Challenge Completed -> ShowEnforcementActivity : " + c33976b.m101110a().toString() + ")");
        throw null;
    }
}
