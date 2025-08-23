package com.expedia.bookings.androidcommon.animation;

import android.content.Context;
import com.airbnb.lottie.C8619h;
import com.airbnb.lottie.C8632n0;
import com.airbnb.lottie.C8640s;
import com.airbnb.lottie.InterfaceC8620h0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import ws3.AbstractC80849q;

/* compiled from: LottieCompositionFactoryImpl.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/animation/LottieCompositionFactoryImpl;", "Lcom/expedia/bookings/androidcommon/animation/LottieCompositionFactory;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "animationResId", "Lws3/q;", "Lcom/airbnb/lottie/h;", "fromRawRes", "(I)Lws3/q;", "Landroid/content/Context;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class LottieCompositionFactoryImpl implements LottieCompositionFactory {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    public LottieCompositionFactoryImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fromRawRes$lambda$1(C78331a c78331a, int i14, Throwable th4) {
        c78331a.onError(new Exception("Failed to load animation: " + i14, th4));
    }

    @Override // com.expedia.bookings.androidcommon.animation.LottieCompositionFactory
    @NotNull
    public AbstractC80849q<C8619h> fromRawRes(final int animationResId) {
        C8632n0<C8619h> c8632n0M34924w = C8640s.m34924w(this.context, animationResId);
        final C78331a c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        c8632n0M34924w.m34878d(new InterfaceC8620h0() { // from class: com.expedia.bookings.androidcommon.animation.c
            @Override // com.airbnb.lottie.InterfaceC8620h0
            public final void onResult(Object obj) {
                c78331aM246046c.onNext((C8619h) obj);
            }
        });
        c8632n0M34924w.m34877c(new InterfaceC8620h0() { // from class: com.expedia.bookings.androidcommon.animation.d
            @Override // com.airbnb.lottie.InterfaceC8620h0
            public final void onResult(Object obj) {
                LottieCompositionFactoryImpl.fromRawRes$lambda$1(c78331aM246046c, animationResId, (Throwable) obj);
            }
        });
        return c78331aM246046c;
    }
}
