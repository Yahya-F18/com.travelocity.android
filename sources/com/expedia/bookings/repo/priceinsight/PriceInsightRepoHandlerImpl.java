package com.expedia.bookings.repo.priceinsight;

import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.uilistitem.DisplayAnalytics;
import com.expedia.bookings.androidcommon.uilistitem.InsightCardContentItem;
import com.expedia.bookings.androidcommon.uilistitem.PriceInsightItem;
import com.expedia.bookings.androidcommon.uilistitem.PriceInsightLivePriceItem;
import com.expedia.bookings.extensions.ObservableExtensionsKt;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.flights.results.priceInsights.tracking.PriceInsightHSTracking;
import du3.C23268a;
import java.util.ArrayList;
import java.util.List;
import jl2.AbstractC37071a;
import jl2.LivePriceLabel;
import jl2.PriceInsightLivePriceContent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: PriceInsightRepoHandler.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\u000e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00110\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010'R\u001c\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010$R\"\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0+8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\"\u00101\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000200\u0018\u00010\u00190\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010$R(\u00102\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000200\u0018\u00010\u00190+8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u0010-\u001a\u0004\b3\u0010/¨\u00064"}, m122960d2 = {"Lcom/expedia/bookings/repo/priceinsight/PriceInsightRepoHandlerImpl;", "Lcom/expedia/bookings/repo/priceinsight/PriceInsightRepoHandler;", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/flights/results/priceInsights/tracking/PriceInsightHSTracking;", "priceInsightHSTracking", "Lcom/expedia/bookings/repo/priceinsight/PriceInsightRepo;", "priceInsightRepo", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "<init>", "(Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/flights/results/priceInsights/tracking/PriceInsightHSTracking;Lcom/expedia/bookings/repo/priceinsight/PriceInsightRepo;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;)V", "Lxv3/o0;", "viewModelScope", "", "providePISubscriptions", "(Lxv3/o0;)V", "", "forceRefresh", "providePILivePrices", "(Lxv3/o0;Z)V", "Ljl2/q;", "priceInsightLivePriceItem", "updateLastSeenPrice", "(Lxv3/o0;Ljl2/q;)V", "", "Lcom/expedia/bookings/androidcommon/uilistitem/DisplayAnalytics;", "displayAnalytics", "trackDisplayAnalytics", "(Ljava/util/List;)V", "Lcom/expedia/account/user/IUserStateManager;", "Lcom/expedia/flights/results/priceInsights/tracking/PriceInsightHSTracking;", "Lcom/expedia/bookings/repo/priceinsight/PriceInsightRepo;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "Law3/e0;", "isSignedIn", "Law3/e0;", "Lxv3/b2;", "subscriptionJob", "Lxv3/b2;", "livePriceJob", "Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightItem;", "_priceInsight", "Law3/s0;", "priceInsight", "Law3/s0;", "getPriceInsight", "()Law3/s0;", "Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightLivePriceItem;", "_priceInsightLivePrices", "priceInsightLivePrices", "getPriceInsightLivePrices", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PriceInsightRepoHandlerImpl extends PriceInsightRepoHandler {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<PriceInsightItem> _priceInsight;

    @NotNull
    private final InterfaceC5597e0<List<PriceInsightLivePriceItem>> _priceInsightLivePrices;

    @NotNull
    private final InterfaceC5597e0<Boolean> isSignedIn;
    private InterfaceC84046b2 livePriceJob;

    @NotNull
    private final InterfaceC5625s0<PriceInsightItem> priceInsight;

    @NotNull
    private final PriceInsightHSTracking priceInsightHSTracking;

    @NotNull
    private final InterfaceC5625s0<List<PriceInsightLivePriceItem>> priceInsightLivePrices;

    @NotNull
    private final PriceInsightRepo priceInsightRepo;
    private InterfaceC84046b2 subscriptionJob;

    @NotNull
    private final UserLoginStateChangeListener userLoginStateChangeListener;

    @NotNull
    private final IUserStateManager userStateManager;

    /* compiled from: PriceInsightRepoHandler.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandlerImpl$providePILivePrices$1", m123675f = "PriceInsightRepoHandler.kt", m123676l = {124}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandlerImpl$providePILivePrices$1 */
    public static final class C121601 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $forceRefresh;
        int label;

        /* compiled from: PriceInsightRepoHandler.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "", "", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandlerImpl$providePILivePrices$1$2", m123675f = "PriceInsightRepoHandler.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandlerImpl$providePILivePrices$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<InterfaceC5606j<? super List<? extends String>>, Continuation<? super Unit>, Object> {
            final /* synthetic */ boolean $forceRefresh;
            int label;
            final /* synthetic */ PriceInsightRepoHandlerImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(boolean z14, PriceInsightRepoHandlerImpl priceInsightRepoHandlerImpl, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$forceRefresh = z14;
                this.this$0 = priceInsightRepoHandlerImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$forceRefresh, this.this$0, continuation);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(InterfaceC5606j<? super List<String>> interfaceC5606j, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                if (this.$forceRefresh) {
                    this.this$0.priceInsightRepo.clearCache();
                }
                this.this$0._priceInsightLivePrices.mo25601h(null);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super List<? extends String>> interfaceC5606j, Continuation<? super Unit> continuation) {
                return invoke2((InterfaceC5606j<? super List<String>>) interfaceC5606j, continuation);
            }
        }

        /* compiled from: PriceInsightRepoHandler.kt */
        @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u0019\u0012\u0015\u0012\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¢\u0006\u0002\b\u00040\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m122960d2 = {"Law3/j;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightLivePriceItem;", "Lkotlin/jvm/internal/EnhancedNullability;", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandlerImpl$providePILivePrices$1$4", m123675f = "PriceInsightRepoHandler.kt", m123676l = {}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandlerImpl$providePILivePrices$1$4, reason: invalid class name */
        public static final class AnonymousClass4 extends SuspendLambda implements Function3<InterfaceC5606j<? super EGResult<? extends List<? extends PriceInsightLivePriceItem>>>, Throwable, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ PriceInsightRepoHandlerImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(PriceInsightRepoHandlerImpl priceInsightRepoHandlerImpl, Continuation<? super AnonymousClass4> continuation) {
                super(3, continuation);
                this.this$0 = priceInsightRepoHandlerImpl;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(InterfaceC5606j<? super EGResult<? extends List<PriceInsightLivePriceItem>>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
                return new AnonymousClass4(this.this$0, continuation).invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ArrayList arrayList;
                List<InsightCardContentItem> cardData;
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                PriceInsightItem priceInsightItem = (PriceInsightItem) this.this$0._priceInsight.getValue();
                if (priceInsightItem == null || (cardData = priceInsightItem.getCardData()) == null) {
                    arrayList = null;
                } else {
                    List<InsightCardContentItem> list = cardData;
                    ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
                    for (InsightCardContentItem insightCardContentItemCopy$default : list) {
                        AbstractC37071a content = insightCardContentItemCopy$default.getContent();
                        if (content instanceof AbstractC37071a.PriceInsightsCardContent) {
                            insightCardContentItemCopy$default = InsightCardContentItem.copy$default(insightCardContentItemCopy$default, AbstractC37071a.PriceInsightsCardContent.m110914b((AbstractC37071a.PriceInsightsCardContent) content, null, null, null, null, null, null, true, null, 191, null), null, null, null, null, 30, null);
                        }
                        arrayList2.add(insightCardContentItemCopy$default);
                    }
                    arrayList = arrayList2;
                }
                if (arrayList != null && (!arrayList.isEmpty())) {
                    InterfaceC5597e0 interfaceC5597e0 = this.this$0._priceInsight;
                    PriceInsightItem priceInsightItem2 = (PriceInsightItem) this.this$0._priceInsight.getValue();
                    interfaceC5597e0.mo25601h(new PriceInsightItem(String.valueOf(priceInsightItem2 != null ? priceInsightItem2.getHeading() : null), arrayList, null, null, null, 28, null));
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super EGResult<? extends List<? extends PriceInsightLivePriceItem>>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
                return invoke2((InterfaceC5606j<? super EGResult<? extends List<PriceInsightLivePriceItem>>>) interfaceC5606j, th4, continuation);
            }
        }

        /* compiled from: PriceInsightRepoHandler.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\u0002\b\u0006H\n"}, m122960d2 = {"<anonymous>", "", "value", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightLivePriceItem;", "Lkotlin/jvm/internal/EnhancedNullability;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandlerImpl$providePILivePrices$1$5", m123675f = "PriceInsightRepoHandler.kt", m123676l = {}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandlerImpl$providePILivePrices$1$5, reason: invalid class name */
        public static final class AnonymousClass5 extends SuspendLambda implements Function2<EGResult<? extends List<? extends PriceInsightLivePriceItem>>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PriceInsightRepoHandlerImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(PriceInsightRepoHandlerImpl priceInsightRepoHandlerImpl, Continuation<? super AnonymousClass5> continuation) {
                super(2, continuation);
                this.this$0 = priceInsightRepoHandlerImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.this$0, continuation);
                anonymousClass5.L$0 = obj;
                return anonymousClass5;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(EGResult<? extends List<PriceInsightLivePriceItem>> eGResult, Continuation<? super Unit> continuation) {
                return ((AnonymousClass5) create(eGResult, continuation)).invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                List list = (List) ((EGResult) this.L$0).getData();
                if (list != null) {
                    this.this$0._priceInsightLivePrices.mo25601h(list);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(EGResult<? extends List<? extends PriceInsightLivePriceItem>> eGResult, Continuation<? super Unit> continuation) {
                return invoke2((EGResult<? extends List<PriceInsightLivePriceItem>>) eGResult, continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C121601(boolean z14, Continuation<? super C121601> continuation) {
            super(2, continuation);
            this.$forceRefresh = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PriceInsightRepoHandlerImpl.this.new C121601(this.$forceRefresh, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25685e0 = C5608k.m25685e0(C5608k.m25688g(C5608k.m25697k0(C5608k.m25671V(C5608k.m25697k0(PriceInsightRepoHandlerImpl.this.isSignedIn, new C12157xb0c891c(null, PriceInsightRepoHandlerImpl.this)), new AnonymousClass2(this.$forceRefresh, PriceInsightRepoHandlerImpl.this, null)), new C12158xb0c891d(null, PriceInsightRepoHandlerImpl.this)), new AnonymousClass4(PriceInsightRepoHandlerImpl.this, null)), 1);
                AnonymousClass5 anonymousClass5 = new AnonymousClass5(PriceInsightRepoHandlerImpl.this, null);
                this.label = 1;
                if (C5608k.m25696k(interfaceC5604iM25685e0, anonymousClass5, this) == objM68194g) {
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
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C121601) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PriceInsightRepoHandler.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandlerImpl$providePISubscriptions$1", m123675f = "PriceInsightRepoHandler.kt", m123676l = {79}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandlerImpl$providePISubscriptions$1 */
    public static final class C121611 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC84103o0 $viewModelScope;
        int label;

        /* compiled from: PriceInsightRepoHandler.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Law3/j;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightItem;", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandlerImpl$providePISubscriptions$1$2", m123675f = "PriceInsightRepoHandler.kt", m123676l = {78}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandlerImpl$providePISubscriptions$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function3<InterfaceC5606j<? super EGResult<? extends PriceInsightItem>>, Throwable, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;

            public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                super(3, continuation);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(InterfaceC5606j<? super EGResult<PriceInsightItem>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
                anonymousClass2.L$0 = interfaceC5606j;
                return anonymousClass2.invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
                    this.label = 1;
                    if (interfaceC5606j.emit(null, this) == objM68194g) {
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

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super EGResult<? extends PriceInsightItem>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
                return invoke2((InterfaceC5606j<? super EGResult<PriceInsightItem>>) interfaceC5606j, th4, continuation);
            }
        }

        /* compiled from: PriceInsightRepoHandler.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H\n"}, m122960d2 = {"<anonymous>", "", "result", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightItem;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandlerImpl$providePISubscriptions$1$3", m123675f = "PriceInsightRepoHandler.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandlerImpl$providePISubscriptions$1$3, reason: invalid class name */
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<EGResult<? extends PriceInsightItem>, Continuation<? super Unit>, Object> {
            final /* synthetic */ InterfaceC84103o0 $viewModelScope;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PriceInsightRepoHandlerImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(PriceInsightRepoHandlerImpl priceInsightRepoHandlerImpl, InterfaceC84103o0 interfaceC84103o0, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = priceInsightRepoHandlerImpl;
                this.$viewModelScope = interfaceC84103o0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, this.$viewModelScope, continuation);
                anonymousClass3.L$0 = obj;
                return anonymousClass3;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(EGResult<PriceInsightItem> eGResult, Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(eGResult, continuation)).invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                EGResult eGResult = (EGResult) this.L$0;
                PriceInsightItem priceInsightItem = eGResult != null ? (PriceInsightItem) eGResult.getData() : null;
                PriceInsightRepoHandlerImpl priceInsightRepoHandlerImpl = this.this$0;
                InterfaceC84103o0 interfaceC84103o0 = this.$viewModelScope;
                priceInsightRepoHandlerImpl._priceInsight.mo25601h(priceInsightItem);
                priceInsightRepoHandlerImpl.providePILivePrices(interfaceC84103o0, true);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(EGResult<? extends PriceInsightItem> eGResult, Continuation<? super Unit> continuation) {
                return invoke2((EGResult<PriceInsightItem>) eGResult, continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C121611(InterfaceC84103o0 interfaceC84103o0, Continuation<? super C121611> continuation) {
            super(2, continuation);
            this.$viewModelScope = interfaceC84103o0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PriceInsightRepoHandlerImpl.this.new C121611(this.$viewModelScope, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25688g = C5608k.m25688g(C5608k.m25685e0(C5608k.m25697k0(PriceInsightRepoHandlerImpl.this.isSignedIn, new C12159x3edbb1da(null, PriceInsightRepoHandlerImpl.this)), 1), new AnonymousClass2(null));
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(PriceInsightRepoHandlerImpl.this, this.$viewModelScope, null);
                this.label = 1;
                if (C5608k.m25696k(interfaceC5604iM25688g, anonymousClass3, this) == objM68194g) {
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
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C121611) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public PriceInsightRepoHandlerImpl(@NotNull IUserStateManager userStateManager, @NotNull PriceInsightHSTracking priceInsightHSTracking, @NotNull PriceInsightRepo priceInsightRepo, @NotNull UserLoginStateChangeListener userLoginStateChangeListener) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(priceInsightHSTracking, "priceInsightHSTracking");
        Intrinsics.checkNotNullParameter(priceInsightRepo, "priceInsightRepo");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        this.userStateManager = userStateManager;
        this.priceInsightHSTracking = priceInsightHSTracking;
        this.priceInsightRepo = priceInsightRepo;
        this.userLoginStateChangeListener = userLoginStateChangeListener;
        this.isSignedIn = C5629u0.m25784a(Boolean.valueOf(userStateManager.isUserAuthenticated()));
        InterfaceC5597e0<PriceInsightItem> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this._priceInsight = interfaceC5597e0M25784a;
        this.priceInsight = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<List<PriceInsightLivePriceItem>> interfaceC5597e0M25784a2 = C5629u0.m25784a(null);
        this._priceInsightLivePrices = interfaceC5597e0M25784a2;
        this.priceInsightLivePrices = C5608k.m25678b(interfaceC5597e0M25784a2);
        AbstractC80849q<Boolean> abstractC80849qDistinctUntilChanged = userLoginStateChangeListener.getUserLoginStateChanged().distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(abstractC80849qDistinctUntilChanged, "distinctUntilChanged(...)");
        ObservableExtensionsKt.safeSubscribe(abstractC80849qDistinctUntilChanged, new Function1() { // from class: com.expedia.bookings.repo.priceinsight.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PriceInsightRepoHandlerImpl._init_$lambda$0(this.f48967d, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(PriceInsightRepoHandlerImpl priceInsightRepoHandlerImpl, Boolean userLoggedIn) {
        Intrinsics.checkNotNullParameter(userLoggedIn, "userLoggedIn");
        priceInsightRepoHandlerImpl.isSignedIn.setValue(userLoggedIn);
        return Unit.f159932a;
    }

    @Override // com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandler
    @NotNull
    public InterfaceC5625s0<PriceInsightItem> getPriceInsight() {
        return this.priceInsight;
    }

    @Override // com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandler
    @NotNull
    public InterfaceC5625s0<List<PriceInsightLivePriceItem>> getPriceInsightLivePrices() {
        return this.priceInsightLivePrices;
    }

    @Override // com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandler
    public void providePILivePrices(@NotNull InterfaceC84103o0 viewModelScope, boolean forceRefresh) {
        Intrinsics.checkNotNullParameter(viewModelScope, "viewModelScope");
        this.livePriceJob = C84086k.m264625d(viewModelScope, C84060e1.m264495b(), null, new C121601(forceRefresh, null), 2, null);
    }

    @Override // com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandler
    public void providePISubscriptions(@NotNull InterfaceC84103o0 viewModelScope) {
        Intrinsics.checkNotNullParameter(viewModelScope, "viewModelScope");
        this.subscriptionJob = C84086k.m264625d(viewModelScope, C84060e1.m264495b(), null, new C121611(viewModelScope, null), 2, null);
    }

    @Override // com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandler
    public void trackDisplayAnalytics(@NotNull List<DisplayAnalytics> displayAnalytics) {
        Intrinsics.checkNotNullParameter(displayAnalytics, "displayAnalytics");
        DisplayAnalytics displayAnalytics2 = (DisplayAnalytics) CollectionsKt.firstOrNull(displayAnalytics);
        if (displayAnalytics2 != null) {
            this.priceInsightHSTracking.trackImpression(displayAnalytics2);
        }
    }

    @Override // com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandler
    public void updateLastSeenPrice(@NotNull InterfaceC84103o0 viewModelScope, @NotNull PriceInsightLivePriceContent priceInsightLivePriceItem) {
        String text;
        Intrinsics.checkNotNullParameter(viewModelScope, "viewModelScope");
        Intrinsics.checkNotNullParameter(priceInsightLivePriceItem, "priceInsightLivePriceItem");
        LivePriceLabel livePriceLabel = priceInsightLivePriceItem.getLivePriceLabel();
        if (livePriceLabel == null || (text = livePriceLabel.getText()) == null) {
            return;
        }
        C84086k.m264625d(viewModelScope, null, null, new PriceInsightRepoHandlerImpl$updateLastSeenPrice$1$1(this, priceInsightLivePriceItem, text, null), 3, null);
    }
}
