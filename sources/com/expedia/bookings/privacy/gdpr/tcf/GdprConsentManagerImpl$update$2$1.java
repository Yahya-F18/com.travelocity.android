package com.expedia.bookings.privacy.gdpr.tcf;

import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p278h4.C31317a;

/* compiled from: GdprConsentManagerImpl.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lh4/a;", "it", "", "<anonymous>", "(Lh4/a;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.privacy.gdpr.tcf.GdprConsentManagerImpl$update$2$1", m123675f = "GdprConsentManagerImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes4.dex */
public final class GdprConsentManagerImpl$update$2$1 extends SuspendLambda implements Function2<C31317a, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $adsEnabled;
    final /* synthetic */ GdprConsentManagerImpl $this_runCatching;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GdprConsentManagerImpl$update$2$1(GdprConsentManagerImpl gdprConsentManagerImpl, boolean z14, Continuation<? super GdprConsentManagerImpl$update$2$1> continuation) {
        super(2, continuation);
        this.$this_runCatching = gdprConsentManagerImpl;
        this.$adsEnabled = z14;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GdprConsentManagerImpl$update$2$1 gdprConsentManagerImpl$update$2$1 = new GdprConsentManagerImpl$update$2$1(this.$this_runCatching, this.$adsEnabled, continuation);
        gdprConsentManagerImpl$update$2$1.L$0 = obj;
        return gdprConsentManagerImpl$update$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C31317a c31317a, Continuation<? super Unit> continuation) {
        return ((GdprConsentManagerImpl$update$2$1) create(c31317a, continuation)).invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        C31317a c31317a = (C31317a) this.L$0;
        PreferencesKeys preferencesKeys = PreferencesKeys.INSTANCE;
        c31317a.m93317j(preferencesKeys.getTC_STRING(), this.$this_runCatching.persistenceProvider.getString(OTIABTCFKeys.IABTCF_TCSTRING, ""));
        c31317a.m93317j(preferencesKeys.getADS_ENABLED(), Boxing.m123669a(this.$adsEnabled));
        return Unit.f159932a;
    }
}
