package com.google.android.play.core.review;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import gm3.C30376i;
import gm3.C30387t;
import gm3.C30389v;

/* compiled from: com.google.android.play:review@@2.0.1 */
@SuppressLint({"RestrictedApi"})
/* renamed from: com.google.android.play.core.review.i */
/* loaded from: classes10.dex */
public final class C19181i {

    /* renamed from: c */
    public static final C30376i f63336c = new C30376i("ReviewService");

    /* renamed from: a */
    public C30387t f63337a;

    /* renamed from: b */
    public final String f63338b;

    public C19181i(Context context) {
        this.f63338b = context.getPackageName();
        if (C30389v.m90765a(context)) {
            this.f63337a = new C30387t(context, f63336c, "com.google.android.finsky.inappreviewservice.InAppReviewService", new Intent("com.google.android.finsky.BIND_IN_APP_REVIEW_SERVICE").setPackage("com.android.vending"), C19177e.f63329a, null, null);
        }
    }

    /* renamed from: a */
    public final Task m52218a() {
        C30376i c30376i = f63336c;
        c30376i.m90740d("requestInAppReview (%s)", this.f63338b);
        if (this.f63337a == null) {
            c30376i.m90738b("Play Store app is either not installed or not the official version", new Object[0]);
            return Tasks.forException(new ReviewException(-1));
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f63337a.m90759p(new C19178f(this, taskCompletionSource, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }
}
