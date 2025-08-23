package com.salesforce.marketingcloud.messages.iam;

import android.R;
import android.app.PendingIntent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.salesforce.marketingcloud.C20059R;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.messages.iam.InAppMessage;

/* loaded from: classes11.dex */
public class IamBannerActivity extends AbstractViewOnClickListenerC20232f {

    /* renamed from: i */
    private static final String f69083i = C20144g.m57918a("IamBaseActivity");

    /* renamed from: f */
    private AbstractCountDownTimerC20227a f69084f;

    /* renamed from: g */
    private boolean f69085g;

    /* renamed from: h */
    private long f69086h;

    /* renamed from: com.salesforce.marketingcloud.messages.iam.IamBannerActivity$a */
    public class CountDownTimerC20216a extends AbstractCountDownTimerC20227a {
        public CountDownTimerC20216a(long j14, long j15) {
            super(j14, j15);
        }

        @Override // com.salesforce.marketingcloud.messages.iam.AbstractCountDownTimerC20227a, android.os.CountDownTimer
        public void onFinish() {
            IamBannerActivity.this.m58411h();
        }
    }

    /* renamed from: a */
    private int m58407a(InAppMessage inAppMessage) {
        return inAppMessage.type() == InAppMessage.Type.bannerTop ? C20059R.anim.mcsdk_iam_slide_in_from_top : C20059R.anim.mcsdk_iam_slide_in_from_bottom;
    }

    /* renamed from: b */
    private int m58409b(InAppMessage inAppMessage) {
        return inAppMessage.type() == InAppMessage.Type.bannerTop ? C20059R.anim.mcsdk_iam_slide_out_from_top : C20059R.anim.mcsdk_iam_slide_out_from_bottom;
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractViewOnClickListenerC20232f, android.app.Activity
    public /* bridge */ /* synthetic */ void finish() {
        super.finish();
    }

    /* renamed from: h */
    public void m58411h() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Fragment fragmentM18174n0 = supportFragmentManager.m18174n0(R.id.content);
        if (fragmentM18174n0 != null) {
            supportFragmentManager.m18184r().m18390u(0, m58409b(m58471c().m58496d())).mo18257q(fragmentM18174n0).mo18251j();
        }
        m58469a(C20236j.m58480a(m58471c().m58495c(), m58468a()));
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractViewOnClickListenerC20232f, androidx.view.ComponentActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractViewOnClickListenerC20232f, android.view.View.OnClickListener
    public /* bridge */ /* synthetic */ void onClick(View view) throws PendingIntent.CanceledException {
        super.onClick(view);
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractViewOnClickListenerC20232f, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (isFinishing()) {
            return;
        }
        C20237k c20237kM58471c = m58471c();
        InAppMessage inAppMessageM58496d = c20237kM58471c.m58496d();
        findViewById(R.id.content).setBackgroundDrawable(new ColorDrawable(C20233g.m58472a(this, inAppMessageM58496d.windowColor(), C20059R.color.mcsdk_iam_default_window_background)));
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager.m18174n0(R.id.content) == null) {
            this.f69085g = true;
            supportFragmentManager.m18184r().m18390u(m58407a(inAppMessageM58496d), 0).m18379b(R.id.content, C20229c.m58448a(c20237kM58471c)).mo18250i();
        }
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractViewOnClickListenerC20232f, com.salesforce.marketingcloud.messages.iam.SwipeDismissConstraintLayout.SwipeDismissListener
    public /* bridge */ /* synthetic */ void onDismissed() {
        super.onDismissed();
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractViewOnClickListenerC20232f, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        AbstractCountDownTimerC20227a abstractCountDownTimerC20227a = this.f69084f;
        if (abstractCountDownTimerC20227a != null) {
            abstractCountDownTimerC20227a.cancel();
            this.f69084f = null;
        }
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractViewOnClickListenerC20232f, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onRequestPermissionsResult(int i14, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i14, strArr, iArr);
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractViewOnClickListenerC20232f, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        long jDisplayDuration = m58470b().displayDuration();
        long integer = this.f69085g ? (long) (getResources().getInteger(C20059R.integer.mcsdk_iam_banner_animation_duration) * (-1.0d)) : 0L;
        this.f69085g = false;
        m58408a(jDisplayDuration, integer);
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractViewOnClickListenerC20232f, com.salesforce.marketingcloud.messages.iam.SwipeDismissConstraintLayout.SwipeDismissListener
    public void onSwipeStarted() {
        super.onSwipeStarted();
        AbstractCountDownTimerC20227a abstractCountDownTimerC20227a = this.f69084f;
        if (abstractCountDownTimerC20227a != null) {
            abstractCountDownTimerC20227a.cancel();
            this.f69086h = this.f69084f.m58429a();
            this.f69084f = null;
        }
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractViewOnClickListenerC20232f, com.salesforce.marketingcloud.messages.iam.SwipeDismissConstraintLayout.SwipeDismissListener
    public void onViewSettled() {
        super.onViewSettled();
        m58408a(m58470b().displayDuration(), this.f69086h);
    }

    /* renamed from: a */
    private void m58408a(long j14, long j15) {
        if (j14 > 0) {
            C20144g.m57934d(f69083i, "Banner dismiss timer set.  Will auto dismiss in %dms", Long.valueOf(j14 - j15));
            CountDownTimerC20216a countDownTimerC20216a = new CountDownTimerC20216a(j14, j15);
            this.f69084f = countDownTimerC20216a;
            countDownTimerC20216a.start();
        }
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractViewOnClickListenerC20232f
    /* renamed from: b */
    public /* bridge */ /* synthetic */ void mo58410b(InAppMessage.Button button) throws PendingIntent.CanceledException {
        super.mo58410b(button);
    }
}
