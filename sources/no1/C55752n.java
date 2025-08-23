package no1;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.affirm.android.Affirm;
import com.affirm.android.AffirmRequest;
import com.affirm.android.HtmlPromotionCallback;
import com.affirm.android.exception.AffirmException;
import com.affirm.android.model.Billing;
import com.affirm.android.model.Checkout;
import com.affirm.android.model.Item;
import com.affirm.android.model.Name;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import du3.C23268a;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import no1.C55752n;
import org.jetbrains.annotations.NotNull;
import p513pi.AffirmCheckoutDetails;
import p513pi.ItemDetails;
import zv3.C88759r;
import zv3.InterfaceC88761t;

/* compiled from: AffirmWrapper.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lno1/n;", "", "<init>", "()V", "", "isProduction", "", "e", "(Z)V", "Lpi/a;", "checkoutDetails", "d", "(Lpi/a;)V", "Law3/i;", "Lno1/k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lpi/a;)Law3/i;", "smartformDetails", "Lcom/affirm/android/model/Checkout;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lpi/a;Ljava/lang/Object;)Lcom/affirm/android/model/Checkout;", "Lcom/affirm/android/Affirm$PromoRequestData;", "requestData", "Lno1/j;", "b", "(Lcom/affirm/android/Affirm$PromoRequestData;)Law3/i;", "Z", "isInitialized", "Lcom/affirm/android/Affirm$Environment;", "Lcom/affirm/android/Affirm$Environment;", "environment", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: no1.n */
/* loaded from: classes18.dex */
public final class C55752n {

    /* renamed from: b, reason: from kotlin metadata */
    public static boolean isInitialized;

    /* renamed from: a */
    @NotNull
    public static final C55752n f220955a = new C55752n();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static Affirm.Environment environment = Affirm.Environment.PRODUCTION;

    /* renamed from: d */
    public static final int f220958d = 8;

    /* compiled from: AffirmWrapper.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lzv3/t;", "Lno1/j;", "", "<anonymous>", "(Lzv3/t;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.fop.affirm.AffirmWrapper$fetchAffirmHtmlData$1", m123675f = "AffirmWrapper.kt", m123676l = {94}, m123677m = "invokeSuspend")
    /* renamed from: no1.n$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC88761t<? super AffirmPromotionalMessagingData>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f220959d;

        /* renamed from: e */
        public /* synthetic */ Object f220960e;

        /* renamed from: f */
        public final /* synthetic */ Affirm.PromoRequestData f220961f;

        /* compiled from: AffirmWrapper.kt */
        @Metadata(m122959d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"no1/n$a$a", "Lcom/affirm/android/HtmlPromotionCallback;", "", "string", "", "showPrequal", "", "onSuccess", "(Ljava/lang/String;Z)V", "Lcom/affirm/android/exception/AffirmException;", "exception", "onFailure", "(Lcom/affirm/android/exception/AffirmException;)V", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: no1.n$a$a, reason: collision with other inner class name */
        public static final class C90009a implements HtmlPromotionCallback {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC88761t<AffirmPromotionalMessagingData> f220962a;

            /* JADX WARN: Multi-variable type inference failed */
            public C90009a(InterfaceC88761t<? super AffirmPromotionalMessagingData> interfaceC88761t) {
                this.f220962a = interfaceC88761t;
            }

            @Override // com.affirm.android.HtmlPromotionCallback
            public void onFailure(AffirmException exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                this.f220962a.mo136338j(null);
            }

            @Override // com.affirm.android.HtmlPromotionCallback
            public void onSuccess(String string, boolean showPrequal) {
                this.f220962a.mo136338j(new AffirmPromotionalMessagingData(string, showPrequal));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Affirm.PromoRequestData promoRequestData, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f220961f = promoRequestData;
        }

        /* renamed from: n */
        public static final Unit m173944n(AffirmRequest affirmRequest) {
            if (affirmRequest != null) {
                affirmRequest.cancel();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f220961f, continuation);
            aVar.f220960e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f220959d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC88761t interfaceC88761t = (InterfaceC88761t) this.f220960e;
                final AffirmRequest affirmRequestFetchHtmlPromotion = Affirm.fetchHtmlPromotion(this.f220961f, new C90009a(interfaceC88761t));
                if (affirmRequestFetchHtmlPromotion != null) {
                    affirmRequestFetchHtmlPromotion.create();
                }
                Function0 function0 = new Function0() { // from class: no1.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55752n.a.m173944n(affirmRequestFetchHtmlPromotion);
                    }
                };
                this.f220959d = 1;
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

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC88761t<? super AffirmPromotionalMessagingData> interfaceC88761t, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC88761t, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: no1.n$b */
    public static final class b implements InterfaceC5604i<AffirmPromotionalMessagingProcessedData> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f220963d;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: no1.n$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f220964d;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.fop.affirm.AffirmWrapper$fetchPromotionalMsg$$inlined$map$1$2", m123675f = "AffirmWrapper.kt", m123676l = {50}, m123677m = "emit")
            /* renamed from: no1.n$b$a$a, reason: collision with other inner class name */
            public static final class C90010a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f220965d;

                /* renamed from: e */
                public int f220966e;

                public C90010a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f220965d = obj;
                    this.f220966e |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC5606j interfaceC5606j) {
                this.f220964d = interfaceC5606j;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /* JADX WARN: Type inference failed for: r4v2, types: [no1.k] */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
                /*
                    r10 = this;
                    boolean r0 = r12 instanceof no1.C55752n.b.a.C90010a
                    if (r0 == 0) goto L13
                    r0 = r12
                    no1.n$b$a$a r0 = (no1.C55752n.b.a.C90010a) r0
                    int r1 = r0.f220966e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f220966e = r1
                    goto L18
                L13:
                    no1.n$b$a$a r0 = new no1.n$b$a$a
                    r0.<init>(r12)
                L18:
                    java.lang.Object r12 = r0.f220965d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f220966e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r12)
                    goto L70
                L29:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                L31:
                    kotlin.ResultKt.m122984b(r12)
                    aw3.j r10 = r10.f220964d
                    no1.j r11 = (no1.AffirmPromotionalMessagingData) r11
                    r12 = 0
                    if (r11 == 0) goto L67
                    java.lang.String r2 = r11.getText()
                    if (r2 == 0) goto L47
                    x1.d r2 = to1.C73799a.m232768d(r2)
                    if (r2 != 0) goto L53
                L47:
                    x1.d r4 = new x1.d
                    r8 = 6
                    r9 = 0
                    java.lang.String r5 = ""
                    r6 = 0
                    r7 = 0
                    r4.<init>(r5, r6, r7, r8, r9)
                    r2 = r4
                L53:
                    java.lang.String r4 = r11.getText()
                    if (r4 == 0) goto L5d
                    java.lang.String r12 = to1.C73799a.m232769e(r4)
                L5d:
                    boolean r11 = r11.getShowPrequal()
                    no1.k r4 = new no1.k
                    r4.<init>(r2, r12, r11)
                    r12 = r4
                L67:
                    r0.f220966e = r3
                    java.lang.Object r10 = r10.emit(r12, r0)
                    if (r10 != r1) goto L70
                    return r1
                L70:
                    kotlin.Unit r10 = kotlin.Unit.f159932a
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: no1.C55752n.b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public b(InterfaceC5604i interfaceC5604i) {
            this.f220963d = interfaceC5604i;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j<? super AffirmPromotionalMessagingProcessedData> interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f220963d.collect(new a(interfaceC5606j), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Checkout m173938a(@NotNull AffirmCheckoutDetails checkoutDetails, Object smartformDetails) {
        Intrinsics.checkNotNullParameter(checkoutDetails, "checkoutDetails");
        m173941d(checkoutDetails);
        Billing billingBuild = null;
        Map map = smartformDetails instanceof Map ? (Map) smartformDetails : null;
        if (map != null) {
            Name.Builder builder = Name.builder();
            List list = (List) map.get("contact.name.first_name");
            String str = list != null ? (String) CollectionsKt.m123361v0(list) : null;
            List list2 = (List) map.get("contact.name.last_name");
            Billing.Builder name = Billing.builder().setName(builder.setFull(str + " " + (list2 != null ? (String) CollectionsKt.m123361v0(list2) : null)).build());
            List list3 = (List) map.get("contact.email");
            billingBuild = name.setEmail(list3 != null ? (String) CollectionsKt.m123361v0(list3) : null).build();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = checkoutDetails.m187627b().iterator();
        while (it.hasNext()) {
            ItemDetails itemDetails = ((AffirmCheckoutDetails.Item) it.next()).getItemDetails();
            Item.Builder imageUrl = Item.builder().setDisplayName(itemDetails.getDisplay_name()).setQty(Integer.valueOf(itemDetails.getQty())).setSku(itemDetails.getSku()).setUrl(itemDetails.getItem_url()).setImageUrl(itemDetails.getItem_image_url());
            BigDecimal bigDecimalValueOf = BigDecimal.valueOf(checkoutDetails.getTotal());
            Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(...)");
            linkedHashMap.put(itemDetails.getDisplay_name(), imageUrl.setUnitPrice(bigDecimalValueOf.movePointLeft(2)).build());
        }
        Checkout.Builder taxAmount = Checkout.builder().setItems(linkedHashMap).setSendShippingAddresses(false).setShippingAmount(BigDecimal.valueOf(0L)).setTaxAmount(BigDecimal.valueOf(0L));
        BigDecimal bigDecimalValueOf2 = BigDecimal.valueOf(checkoutDetails.getTotal());
        Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf2, "valueOf(...)");
        Checkout.Builder total = taxAmount.setTotal(bigDecimalValueOf2.movePointLeft(2));
        if (billingBuild != null) {
            total.setBilling(billingBuild);
        }
        Checkout checkoutBuild = total.build();
        Intrinsics.checkNotNullExpressionValue(checkoutBuild, "with(...)");
        return checkoutBuild;
    }

    /* renamed from: b */
    public final InterfaceC5604i<AffirmPromotionalMessagingData> m173939b(Affirm.PromoRequestData requestData) {
        return C5608k.m25684e(new a(requestData, null));
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC5604i<AffirmPromotionalMessagingProcessedData> m173940c(@NotNull AffirmCheckoutDetails checkoutDetails) {
        Intrinsics.checkNotNullParameter(checkoutDetails, "checkoutDetails");
        m173941d(checkoutDetails);
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(checkoutDetails.getTotal());
        Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(...)");
        Affirm.PromoRequestData promoRequestDataBuild = new Affirm.PromoRequestData.Builder(bigDecimalValueOf.movePointLeft(2), true).setPageType(null).build();
        Intrinsics.m123812g(promoRequestDataBuild);
        return new b(C5608k.m25686f(m173939b(promoRequestDataBuild)));
    }

    /* renamed from: d */
    public final void m173941d(@NotNull AffirmCheckoutDetails checkoutDetails) {
        Intrinsics.checkNotNullParameter(checkoutDetails, "checkoutDetails");
        if (isInitialized) {
            return;
        }
        isInitialized = true;
        Affirm.initialize(new Affirm.Configuration.Builder(checkoutDetails.getMerchant().getMerchantDetails().getPublic_api_key()).setEnvironment(environment).setMerchantName(checkoutDetails.getMerchant().getMerchantDetails().getName()).setReceiveReasonCodes(InterfaceC20301b.a.f69438p).build());
    }

    /* renamed from: e */
    public final void m173942e(boolean isProduction) {
        if (isProduction) {
            return;
        }
        environment = Affirm.Environment.SANDBOX;
    }
}
