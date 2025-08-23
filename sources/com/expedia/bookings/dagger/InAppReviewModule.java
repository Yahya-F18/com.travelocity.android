package com.expedia.bookings.dagger;

import android.content.Context;
import com.google.android.play.core.review.C19174b;
import com.google.android.play.core.review.InterfaceC19173a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InAppReviewModule.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/dagger/InAppReviewModule;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/google/android/play/core/review/a;", "provideReviewManager", "(Landroid/content/Context;)Lcom/google/android/play/core/review/a;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class InAppReviewModule {
    public static final int $stable = 0;

    @NotNull
    public final InterfaceC19173a provideReviewManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC19173a interfaceC19173aM52213a = C19174b.m52213a(context);
        Intrinsics.checkNotNullExpressionValue(interfaceC19173aM52213a, "create(...)");
        return interfaceC19173aM52213a;
    }
}
