package bl2;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import bl2.C6702d;
import com.affirm.android.Affirm;
import com.affirm.android.AffirmRequest;
import com.affirm.android.HtmlPromotionCallback;
import com.affirm.android.exception.AffirmException;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import zv3.C88759r;
import zv3.InterfaceC88761t;

/* compiled from: PriceAffirmRepo.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lbl2/d;", "Lbl2/b;", "", "inDebugMode", "<init>", "(Z)V", "Lcom/affirm/android/Affirm$PromoRequestData;", "requestData", "", "affirmApiKey", "Law3/i;", "Luz2/d;", "Lbl2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/affirm/android/Affirm$PromoRequestData;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)V", "Z", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bl2.d */
/* loaded from: classes2.dex */
public final class C6702d implements InterfaceC6700b {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean inDebugMode;

    /* compiled from: PriceAffirmRepo.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lzv3/t;", "Luz2/d;", "Lbl2/a;", "", "<anonymous>", "(Lzv3/t;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.priceaffirm.repository.PriceAffirmRepoImpl$fetchAffirmData$2", m123675f = "PriceAffirmRepo.kt", m123676l = {49}, m123677m = "invokeSuspend")
    /* renamed from: bl2.d$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC88761t<? super AbstractC76863d<? extends AffirmMessagingData>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f35136d;

        /* renamed from: e */
        public /* synthetic */ Object f35137e;

        /* renamed from: g */
        public final /* synthetic */ String f35139g;

        /* renamed from: h */
        public final /* synthetic */ Affirm.PromoRequestData f35140h;

        /* compiled from: PriceAffirmRepo.kt */
        @Metadata(m122959d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"bl2/d$a$a", "Lcom/affirm/android/HtmlPromotionCallback;", "", "string", "", "showPrequal", "", "onSuccess", "(Ljava/lang/String;Z)V", "Lcom/affirm/android/exception/AffirmException;", "exception", "onFailure", "(Lcom/affirm/android/exception/AffirmException;)V", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: bl2.d$a$a, reason: collision with other inner class name */
        public static final class C89327a implements HtmlPromotionCallback {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC88761t<AbstractC76863d<AffirmMessagingData>> f35141a;

            /* JADX WARN: Multi-variable type inference failed */
            public C89327a(InterfaceC88761t<? super AbstractC76863d<AffirmMessagingData>> interfaceC88761t) {
                this.f35141a = interfaceC88761t;
            }

            @Override // com.affirm.android.HtmlPromotionCallback
            public void onFailure(AffirmException exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                this.f35141a.mo136338j(new AbstractC76863d.Error(null, exception, null, null, 12, null));
            }

            @Override // com.affirm.android.HtmlPromotionCallback
            public void onSuccess(String string, boolean showPrequal) {
                if (string == null) {
                    string = "";
                }
                this.f35141a.mo136338j(new AbstractC76863d.Success(new AffirmMessagingData(string, showPrequal), false, null, null, 14, null));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Affirm.PromoRequestData promoRequestData, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f35139g = str;
            this.f35140h = promoRequestData;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public static final Unit m29043n(AffirmRequest affirmRequest) {
            if (affirmRequest != null) {
                affirmRequest.cancel();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C6702d.this.new a(this.f35139g, this.f35140h, continuation);
            aVar.f35137e = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC88761t<? super AbstractC76863d<? extends AffirmMessagingData>> interfaceC88761t, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC88761t<? super AbstractC76863d<AffirmMessagingData>>) interfaceC88761t, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f35136d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC88761t interfaceC88761t = (InterfaceC88761t) this.f35137e;
                interfaceC88761t.mo136338j(new AbstractC76863d.Loading(null, null, 2, null));
                C6702d.this.m29041c(this.f35139g);
                final AffirmRequest affirmRequestFetchHtmlPromotion = Affirm.fetchHtmlPromotion(this.f35140h, new C89327a(interfaceC88761t));
                if (affirmRequestFetchHtmlPromotion != null) {
                    affirmRequestFetchHtmlPromotion.create();
                }
                Function0 function0 = new Function0() { // from class: bl2.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C6702d.a.m29043n(affirmRequestFetchHtmlPromotion);
                    }
                };
                this.f35136d = 1;
                if (C88759r.m278961a(interfaceC88761t, function0, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC88761t<? super AbstractC76863d<AffirmMessagingData>> interfaceC88761t, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC88761t, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C6702d(boolean z14) {
        this.inDebugMode = z14;
    }

    @Override // bl2.InterfaceC6700b
    /* renamed from: a */
    public Object mo29039a(@NotNull Affirm.PromoRequestData promoRequestData, @NotNull String str, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<AffirmMessagingData>>> continuation) {
        return C5608k.m25684e(new a(str, promoRequestData, null));
    }

    /* renamed from: c */
    public final void m29041c(String affirmApiKey) {
        Affirm.initialize(new Affirm.Configuration.Builder(affirmApiKey).setEnvironment(this.inDebugMode ? Affirm.Environment.SANDBOX : Affirm.Environment.PRODUCTION).build());
    }
}
