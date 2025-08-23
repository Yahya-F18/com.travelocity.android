package com.expedia.bookings.engagement.home;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.engagement.activity.TravelTriviaActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelTriviaActionHandler.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/engagement/home/TravelTriviaActionHandlerImpl;", "Lcom/expedia/bookings/engagement/home/TravelTriviaActionHandler;", "<init>", "()V", "openTravelTrivia", "", "context", "Landroid/content/Context;", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TravelTriviaActionHandlerImpl implements TravelTriviaActionHandler {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.engagement.home.TravelTriviaActionHandler
    public void openTravelTrivia(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent();
        intent.setClass(context, TravelTriviaActivity.class);
        context.startActivity(intent);
    }
}
