package com.expedia.bookings.privacy.gdpr.tcf;

import com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl;
import com.google.firebase.analytics.C19303a;
import com.google.firebase.analytics.FirebaseAnalytics;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import xv3.InterfaceC84103o0;

/* compiled from: GdprConsentManagerImpl.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$update$2$2", m123675f = "GdprConsentManagerImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class GdprConsentManagerImpl$update$2$2 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ GdprConsentManagerImpl $this_runCatching;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GdprConsentManagerImpl$update$2$2(GdprConsentManagerImpl gdprConsentManagerImpl, Continuation<? super GdprConsentManagerImpl$update$2$2> continuation) {
        super(2, continuation);
        this.$this_runCatching = gdprConsentManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GdprConsentManagerImpl$update$2$2(this.$this_runCatching, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        FirebaseAnalytics firebaseAnalytics = this.$this_runCatching.firebaseAnalytics;
        GdprConsentManagerImpl gdprConsentManagerImpl = this.$this_runCatching;
        C19303a c19303a = new C19303a();
        GdprConsentManagerImpl.CookieConsentGroup.Companion companion = GdprConsentManagerImpl.CookieConsentGroup.INSTANCE;
        c19303a.m53294e(gdprConsentManagerImpl.m279888isFirebaseConsentGranted3_bQAY8(companion.m279897getPERFORMANCEGc7WAQg()));
        c19303a.m53292c(gdprConsentManagerImpl.m279888isFirebaseConsentGranted3_bQAY8(companion.m279899getTARGETINGGc7WAQg()));
        c19303a.m53293d(gdprConsentManagerImpl.m279888isFirebaseConsentGranted3_bQAY8(companion.m279899getTARGETINGGc7WAQg()));
        c19303a.m53291b(gdprConsentManagerImpl.m279888isFirebaseConsentGranted3_bQAY8(companion.m279899getTARGETINGGc7WAQg()));
        firebaseAnalytics.m53288b(c19303a.m53290a());
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((GdprConsentManagerImpl$update$2$2) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
