package kotlin;

import android.util.DisplayMetrics;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p375k9.InterfaceC38884b;

/* compiled from: TooLargeImageInterceptor.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lc53/f0;", "Lk9/b;", "Landroid/util/DisplayMetrics;", "metrics", "<init>", "(Landroid/util/DisplayMetrics;)V", "Lk9/b$a;", Constants.HOTEL_FILTER_CHAIN, "Lo9/j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lk9/b$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/util/DisplayMetrics;", "getMetrics", "()Landroid/util/DisplayMetrics;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c53.f0 */
/* loaded from: classes3.dex */
public final class C7541f0 implements InterfaceC38884b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final DisplayMetrics metrics;

    /* compiled from: TooLargeImageInterceptor.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.egcomponents.utils.TooLargeImageInterceptor", m123675f = "TooLargeImageInterceptor.kt", m123676l = {14}, m123677m = "intercept")
    /* renamed from: c53.f0$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f38861d;

        /* renamed from: e */
        public Object f38862e;

        /* renamed from: f */
        public /* synthetic */ Object f38863f;

        /* renamed from: h */
        public int f38865h;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f38863f = obj;
            this.f38865h |= Integer.MIN_VALUE;
            return C7541f0.this.mo31523a(null, this);
        }
    }

    public C7541f0(@NotNull DisplayMetrics metrics) {
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        this.metrics = metrics;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // p375k9.InterfaceC38884b
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo31523a(@org.jetbrains.annotations.NotNull p375k9.InterfaceC38884b.a r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p469o9.AbstractC57179j> r9) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C7541f0.mo31523a(k9.b$a, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
