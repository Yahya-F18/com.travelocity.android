package com.expedia.bookings.launch.referral;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: ShortJourneyActivity.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class ShortJourneyActivity$setConfirmationPage$3$1$1 extends FunctionReferenceImpl implements Function1<Uri, Unit> {
    public ShortJourneyActivity$setConfirmationPage$3$1$1(Object obj) {
        super(1, obj, ShortJourneyActivity.class, "startNextScreenUsingDeeplink", "startNextScreenUsingDeeplink(Landroid/net/Uri;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Uri uri) {
        invoke2(uri);
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Uri uri) {
        ((ShortJourneyActivity) this.receiver).startNextScreenUsingDeeplink(uri);
    }
}
