package com.salesforce.marketingcloud.messages.iam;

import android.os.CountDownTimer;

/* renamed from: com.salesforce.marketingcloud.messages.iam.a */
/* loaded from: classes11.dex */
abstract class AbstractCountDownTimerC20227a extends CountDownTimer {

    /* renamed from: a */
    private long f69104a;

    /* renamed from: b */
    private long f69105b;

    public AbstractCountDownTimerC20227a(long j14, long j15) {
        super(j14 - j15, 500L);
        this.f69105b = j14;
    }

    /* renamed from: a */
    public long m58429a() {
        return this.f69105b - this.f69104a;
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        this.f69104a = 0L;
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j14) {
        this.f69104a = j14;
    }
}
