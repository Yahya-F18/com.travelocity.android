package com.expedia.bookings.androidcommon.inappreview;

import com.expedia.bookings.androidcommon.utils.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.InterfaceC19173a;
import com.google.android.play.core.review.ReviewException;
import com.google.android.play.core.review.ReviewInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InAppReviewFactoryImpl.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JG\u0010\r\u001a\u00020\u000b26\u0010\f\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/inappreview/InAppReviewFactoryImpl;", "Lcom/expedia/bookings/androidcommon/inappreview/InAppReviewFactory;", "Lcom/google/android/play/core/review/a;", "reviewManager", "<init>", "(Lcom/google/android/play/core/review/a;)V", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "Lcom/google/android/play/core/review/ReviewInfo;", "reviewInfo", "", "callback", "create", "(Lkotlin/jvm/functions/Function2;)V", "Lcom/google/android/play/core/review/a;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class InAppReviewFactoryImpl implements InAppReviewFactory {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC19173a reviewManager;

    public InAppReviewFactoryImpl(@NotNull InterfaceC19173a reviewManager) {
        Intrinsics.checkNotNullParameter(reviewManager, "reviewManager");
        this.reviewManager = reviewManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void create$lambda$0(Function2 function2, InAppReviewFactoryImpl inAppReviewFactoryImpl, Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isSuccessful()) {
            ReviewInfo reviewInfo = (ReviewInfo) it.getResult();
            if (reviewInfo != null) {
                function2.invoke(inAppReviewFactoryImpl.reviewManager, reviewInfo);
                return;
            }
            return;
        }
        if (it.getException() instanceof ReviewException) {
            Exception exception = it.getException();
            Intrinsics.m123813h(exception, "null cannot be cast to non-null type com.google.android.play.core.review.ReviewException");
            Log.m40564v(String.valueOf(((ReviewException) exception).m52208a()));
        }
    }

    @Override // com.expedia.bookings.androidcommon.inappreview.InAppReviewFactory
    public void create(@NotNull final Function2<? super InterfaceC19173a, ? super ReviewInfo, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Task<ReviewInfo> taskMo52211a = this.reviewManager.mo52211a();
        Intrinsics.checkNotNullExpressionValue(taskMo52211a, "requestReviewFlow(...)");
        taskMo52211a.addOnCompleteListener(new OnCompleteListener() { // from class: com.expedia.bookings.androidcommon.inappreview.g
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                InAppReviewFactoryImpl.create$lambda$0(callback, this, task);
            }
        });
    }
}
