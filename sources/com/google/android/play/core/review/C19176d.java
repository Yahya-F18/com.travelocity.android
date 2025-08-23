package com.google.android.play.core.review;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;

/* compiled from: com.google.android.play:review@@2.0.1 */
@SuppressLint({"RestrictedApi"})
/* renamed from: com.google.android.play.core.review.d */
/* loaded from: classes10.dex */
public final class C19176d implements InterfaceC19173a {

    /* renamed from: a */
    public final C19181i f63327a;

    /* renamed from: b */
    public final Handler f63328b = new Handler(Looper.getMainLooper());

    public C19176d(C19181i c19181i) {
        this.f63327a = c19181i;
    }

    @Override // com.google.android.play.core.review.InterfaceC19173a
    @NonNull
    /* renamed from: a */
    public final Task<ReviewInfo> mo52211a() {
        return this.f63327a.m52218a();
    }

    @Override // com.google.android.play.core.review.InterfaceC19173a
    @NonNull
    /* renamed from: b */
    public final Task<Void> mo52212b(@NonNull Activity activity, @NonNull ReviewInfo reviewInfo) {
        if (reviewInfo.mo52210b()) {
            return Tasks.forResult(null);
        }
        Intent intent = new Intent(activity, (Class<?>) PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", reviewInfo.mo52209a());
        intent.putExtra("window_flags", activity.getWindow().getDecorView().getWindowSystemUiVisibility());
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        intent.putExtra("result_receiver", new zzc(this, this.f63328b, taskCompletionSource));
        activity.startActivity(intent);
        return taskCompletionSource.getTask();
    }
}
