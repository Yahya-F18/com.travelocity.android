package com.expedia.bookings.growth.p077vm;

import android.content.Context;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.analytics.tracking.GrowthTracking;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.growth.ShareLogHelper;
import com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel;
import com.expedia.bookings.androidcommon.socialshare.ShareParams;
import com.expedia.bookings.androidcommon.socialshare.data.ShareData;
import com.expedia.bookings.androidcommon.socialshare.data.ShareDataKt;
import com.expedia.bookings.androidcommon.socialshare.data.ShareState;
import com.expedia.bookings.androidcommon.socialshare.utils.IShareUtils;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.ShareResponse;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.growth.utils.ShareLinkResolver;
import com.expedia.bookings.growth.utils.ShareRepo;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.salesforce.marketingcloud.config.C20116a;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.ShareDestinationContextInput;
import md0.UserSelectedFiltersInput;
import md0.sk3;
import md0.xx1;
import md0.y93;
import oq2.SocialShareButtonBannerData;
import org.jetbrains.annotations.NotNull;
import sq2.SocialShareActionArgument;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: NewGrowthViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 r2\u00020\u0001:\u0001rBS\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c0\u001b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010#\u001a\u00020\"2\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001d0 H\u0002¢\u0006\u0004\b#\u0010$J'\u0010)\u001a\u00020\"2\u0006\u0010%\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020&2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J%\u0010-\u001a\u00020\"2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J3\u00102\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\"012\u0006\u0010(\u001a\u00020'2\u0006\u0010/\u001a\u00020&2\u0006\u00100\u001a\u00020+H\u0002¢\u0006\u0004\b2\u00103J\u001f\u00106\u001a\u00020+2\u0006\u00104\u001a\u00020+2\u0006\u00105\u001a\u00020+H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\"H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\"2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b:\u0010;J\u0011\u0010<\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b<\u0010=J\u0011\u0010?\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\b?\u0010@J\u0019\u0010C\u001a\u0004\u0018\u00010B2\u0006\u0010A\u001a\u00020+H\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\"H\u0016¢\u0006\u0004\bE\u00109J\u0017\u0010F\u001a\u00020\"2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\"H\u0016¢\u0006\u0004\bH\u00109R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010IR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010JR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010KR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010LR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010MR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010NR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010OR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010PR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010QR\u0014\u0010S\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010V\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020Y0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R \u0010^\u001a\b\u0012\u0004\u0012\u00020]0\\8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020]0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010[R\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020]0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010[R \u0010e\u001a\b\u0012\u0004\u0012\u00020]0d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR \u0010i\u001a\b\u0012\u0004\u0012\u00020]0d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bi\u0010f\u001a\u0004\bj\u0010hR\u0014\u0010k\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u001b\u0010q\u001a\u00020]8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p¨\u0006s"}, m122960d2 = {"Lcom/expedia/bookings/growth/vm/NewGrowthViewModelImpl;", "Lcom/expedia/bookings/androidcommon/socialshare/NewGrowthViewModel;", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", "shareUtil", "Lcom/expedia/analytics/tracking/GrowthTracking;", "growthTracking", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/growth/utils/ShareLinkResolver;", "shareLinkHelper", "Lxv3/k0;", "mainCoroutineDispatcher", "Lcom/expedia/bookings/growth/utils/ShareRepo;", "shareRepo", "Lcom/expedia/bookings/androidcommon/growth/ShareLogHelper;", "shareLogHelper", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "<init>", "(Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;Lcom/expedia/analytics/tracking/GrowthTracking;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/growth/utils/ShareLinkResolver;Lxv3/k0;Lcom/expedia/bookings/growth/utils/ShareRepo;Lcom/expedia/bookings/androidcommon/growth/ShareLogHelper;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/server/EndpointProviderInterface;)V", "Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData;", "data", "Lmd0/v93;", "getShareDestinationContextInput", "(Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData;)Lmd0/v93;", "Lma/w0;", "", "Lmd0/uz4;", "getFilters", "(Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData;)Lma/w0;", "", "filters", "", "veryIfShouldAddExpediaPropertyId", "(Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData;Ljava/util/List;)V", "screenData", "Lcom/expedia/bookings/data/ShareResponse;", "Landroid/content/Context;", "context", "onSuccess", "(Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData;Lcom/expedia/bookings/data/ShareResponse;Landroid/content/Context;)V", "", "errorMessage", "onError", "(Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData;Ljava/lang/String;)V", "shareResponse", "pageName", "Lkotlin/Function1;", "createLinkCompletion", "(Landroid/content/Context;Lcom/expedia/bookings/data/ShareResponse;Ljava/lang/String;)Lkotlin/jvm/functions/Function1;", GrowthMobileProviderImpl.MESSAGE, "deeplinkURL", "shareText", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "dismissError", "()V", "shareData", "(Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData;)V", "getShareData", "()Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData;", "Lsq2/d;", "getSocialShareActionArgument", "()Lsq2/d;", "optionalPageId", "Loq2/u;", "getSocialShareButtonForScreenshotBannerData", "(Ljava/lang/String;)Loq2/u;", "clearShare", "onClick", "(Landroid/content/Context;)V", "onClear", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", "Lcom/expedia/analytics/tracking/GrowthTracking;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/growth/utils/ShareLinkResolver;", "Lxv3/k0;", "Lcom/expedia/bookings/growth/utils/ShareRepo;", "Lcom/expedia/bookings/androidcommon/growth/ShareLogHelper;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "Lxv3/o0;", "mainScope", "Lxv3/o0;", "Lxv3/b2;", "job", "Lxv3/b2;", "Law3/e0;", "Lcom/expedia/bookings/androidcommon/socialshare/data/ShareState;", "_shareState", "Law3/e0;", "Law3/i;", "", "shouldShow", "Law3/i;", "getShouldShow", "()Law3/i;", "_showLoading", "_showError", "Law3/s0;", "showLoading", "Law3/s0;", "getShowLoading", "()Law3/s0;", "showError", "getShowError", C20116a.f68531i, "Ljava/lang/String;", "shouldUseSocialShareQueryOnShareBanner$delegate", "Lkotlin/Lazy;", "getShouldUseSocialShareQueryOnShareBanner", "()Z", "shouldUseSocialShareQueryOnShareBanner", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class NewGrowthViewModelImpl implements NewGrowthViewModel {

    @NotNull
    public static final String EXPEDIA_PROPERTY_ID = "expediaPropertyId";

    @NotNull
    private final InterfaceC5597e0<ShareState> _shareState;

    @NotNull
    private final InterfaceC5597e0<Boolean> _showError;

    @NotNull
    private final InterfaceC5597e0<Boolean> _showLoading;

    @NotNull
    private final String endpoint;

    @NotNull
    private final EndpointProviderInterface endpointProvider;

    @NotNull
    private final GrowthTracking growthTracking;
    private InterfaceC84046b2 job;

    @NotNull
    private final AbstractC84087k0 mainCoroutineDispatcher;

    @NotNull
    private final InterfaceC84103o0 mainScope;

    @NotNull
    private final ShareLinkResolver shareLinkHelper;

    @NotNull
    private final ShareLogHelper shareLogHelper;

    @NotNull
    private final ShareRepo shareRepo;

    @NotNull
    private final IShareUtils shareUtil;

    @NotNull
    private final InterfaceC5604i<Boolean> shouldShow;

    /* renamed from: shouldUseSocialShareQueryOnShareBanner$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy shouldUseSocialShareQueryOnShareBanner;

    @NotNull
    private final InterfaceC5625s0<Boolean> showError;

    @NotNull
    private final InterfaceC5625s0<Boolean> showLoading;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TnLEvaluator tnLEvaluator;
    public static final int $stable = 8;

    /* compiled from: NewGrowthViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.growth.vm.NewGrowthViewModelImpl$onClick$1", m123675f = "NewGrowthViewModelImpl.kt", m123676l = {192, 192}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.growth.vm.NewGrowthViewModelImpl$onClick$1 */
    public static final class C112961 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C112961(Context context, Continuation<? super C112961> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NewGrowthViewModelImpl.this.new C112961(this.$context, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0060, code lost:
        
            if (((aw3.InterfaceC5604i) r8).collect(r3, r7) != r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r7.label
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L23
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.m122984b(r8)
                goto L69
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1b:
                java.lang.Object r1 = r7.L$0
                com.expedia.bookings.androidcommon.socialshare.data.ShareData r1 = (com.expedia.bookings.androidcommon.socialshare.data.ShareData) r1
                kotlin.ResultKt.m122984b(r8)
                goto L4d
            L23:
                kotlin.ResultKt.m122984b(r8)
                com.expedia.bookings.growth.vm.NewGrowthViewModelImpl r8 = com.expedia.bookings.growth.p077vm.NewGrowthViewModelImpl.this
                aw3.e0 r8 = com.expedia.bookings.growth.p077vm.NewGrowthViewModelImpl.access$get_shareState$p(r8)
                java.lang.Object r8 = r8.getValue()
                com.expedia.bookings.androidcommon.socialshare.data.ShareState r8 = (com.expedia.bookings.androidcommon.socialshare.data.ShareState) r8
                boolean r1 = r8 instanceof com.expedia.bookings.androidcommon.socialshare.data.ShareState.Ready
                if (r1 == 0) goto L63
                com.expedia.bookings.androidcommon.socialshare.data.ShareState$Ready r8 = (com.expedia.bookings.androidcommon.socialshare.data.ShareState.Ready) r8
                com.expedia.bookings.androidcommon.socialshare.data.ShareData r1 = r8.getData()
                com.expedia.bookings.growth.vm.NewGrowthViewModelImpl r8 = com.expedia.bookings.growth.p077vm.NewGrowthViewModelImpl.this
                com.expedia.bookings.growth.utils.ShareRepo r8 = com.expedia.bookings.growth.p077vm.NewGrowthViewModelImpl.access$getShareRepo$p(r8)
                r7.L$0 = r1
                r7.label = r3
                java.lang.Object r8 = r8.fetch(r1, r7)
                if (r8 != r0) goto L4d
                goto L62
            L4d:
                aw3.i r8 = (aw3.InterfaceC5604i) r8
                com.expedia.bookings.growth.vm.NewGrowthViewModelImpl$onClick$1$1 r3 = new com.expedia.bookings.growth.vm.NewGrowthViewModelImpl$onClick$1$1
                com.expedia.bookings.growth.vm.NewGrowthViewModelImpl r5 = com.expedia.bookings.growth.p077vm.NewGrowthViewModelImpl.this
                android.content.Context r6 = r7.$context
                r3.<init>()
                r7.L$0 = r4
                r7.label = r2
                java.lang.Object r7 = r8.collect(r3, r7)
                if (r7 != r0) goto L69
            L62:
                return r0
            L63:
                com.expedia.bookings.growth.vm.NewGrowthViewModelImpl r7 = com.expedia.bookings.growth.p077vm.NewGrowthViewModelImpl.this
                r8 = 3
                com.expedia.bookings.growth.p077vm.NewGrowthViewModelImpl.onError$default(r7, r4, r4, r8, r4)
            L69:
                kotlin.Unit r7 = kotlin.Unit.f159932a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.growth.p077vm.NewGrowthViewModelImpl.C112961.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C112961) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public NewGrowthViewModelImpl(@NotNull IShareUtils shareUtil, @NotNull GrowthTracking growthTracking, @NotNull StringSource stringSource, @NotNull ShareLinkResolver shareLinkHelper, @NotNull AbstractC84087k0 mainCoroutineDispatcher, @NotNull ShareRepo shareRepo, @NotNull ShareLogHelper shareLogHelper, @NotNull TnLEvaluator tnLEvaluator, @NotNull EndpointProviderInterface endpointProvider) {
        Intrinsics.checkNotNullParameter(shareUtil, "shareUtil");
        Intrinsics.checkNotNullParameter(growthTracking, "growthTracking");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(shareLinkHelper, "shareLinkHelper");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(shareRepo, "shareRepo");
        Intrinsics.checkNotNullParameter(shareLogHelper, "shareLogHelper");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        this.shareUtil = shareUtil;
        this.growthTracking = growthTracking;
        this.stringSource = stringSource;
        this.shareLinkHelper = shareLinkHelper;
        this.mainCoroutineDispatcher = mainCoroutineDispatcher;
        this.shareRepo = shareRepo;
        this.shareLogHelper = shareLogHelper;
        this.tnLEvaluator = tnLEvaluator;
        this.endpointProvider = endpointProvider;
        this.mainScope = C84107p0.m264714a(mainCoroutineDispatcher);
        final InterfaceC5597e0<ShareState> interfaceC5597e0M25784a = C5629u0.m25784a(ShareState.NotReady.INSTANCE);
        this._shareState = interfaceC5597e0M25784a;
        this.shouldShow = new InterfaceC5604i<Boolean>() { // from class: com.expedia.bookings.growth.vm.NewGrowthViewModelImpl$special$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.growth.vm.NewGrowthViewModelImpl$special$$inlined$map$1$2 */
            public static final class C112952<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.growth.vm.NewGrowthViewModelImpl$special$$inlined$map$1$2", m123675f = "NewGrowthViewModelImpl.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.growth.vm.NewGrowthViewModelImpl$special$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C112952.this.emit(null, this);
                    }
                }

                public C112952(InterfaceC5606j interfaceC5606j) {
                    this.$this_unsafeFlow = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expedia.bookings.growth.p077vm.NewGrowthViewModelImpl$special$$inlined$map$1.C112952.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.bookings.growth.vm.NewGrowthViewModelImpl$special$$inlined$map$1$2$1 r0 = (com.expedia.bookings.growth.p077vm.NewGrowthViewModelImpl$special$$inlined$map$1.C112952.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.growth.vm.NewGrowthViewModelImpl$special$$inlined$map$1$2$1 r0 = new com.expedia.bookings.growth.vm.NewGrowthViewModelImpl$special$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L47
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        com.expedia.bookings.androidcommon.socialshare.data.ShareState r5 = (com.expedia.bookings.androidcommon.socialshare.data.ShareState) r5
                        boolean r5 = r5 instanceof com.expedia.bookings.androidcommon.socialshare.data.ShareState.Ready
                        java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r5)
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L47
                        return r1
                    L47:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.growth.p077vm.NewGrowthViewModelImpl$special$$inlined$map$1.C112952.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super Boolean> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5597e0M25784a.collect(new C112952(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        };
        Boolean bool = Boolean.FALSE;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a2 = C5629u0.m25784a(bool);
        this._showLoading = interfaceC5597e0M25784a2;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a3 = C5629u0.m25784a(bool);
        this._showError = interfaceC5597e0M25784a3;
        this.showLoading = interfaceC5597e0M25784a2;
        this.showError = interfaceC5597e0M25784a3;
        this.endpoint = endpointProvider.getE3EndpointUrl();
        this.shouldUseSocialShareQueryOnShareBanner = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.growth.vm.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(NewGrowthViewModelImpl.shouldUseSocialShareQueryOnShareBanner_delegate$lambda$1(this.f48420d));
            }
        });
    }

    private final Function1<String, Unit> createLinkCompletion(final Context context, final ShareResponse shareResponse, final String pageName) {
        return new Function1() { // from class: com.expedia.bookings.growth.vm.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NewGrowthViewModelImpl.createLinkCompletion$lambda$3(this.f48416d, shareResponse, pageName, context, (String) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createLinkCompletion$lambda$3(NewGrowthViewModelImpl newGrowthViewModelImpl, ShareResponse shareResponse, String str, Context context, String link) {
        Intrinsics.checkNotNullParameter(link, "link");
        ShareParams shareParams = new ShareParams(shareResponse.getDeeplinkURL(), shareResponse.getTitle(), str, newGrowthViewModelImpl.shareText(shareResponse.getMessage(), link), null);
        newGrowthViewModelImpl._showLoading.setValue(Boolean.FALSE);
        context.startActivity(IShareUtils.DefaultImpls.getGrowthShareIntent$default(newGrowthViewModelImpl.shareUtil, context, shareParams, null, 4, null));
        return Unit.f159932a;
    }

    private final AbstractC46506w0<List<UserSelectedFiltersInput>> getFilters(ShareData data) {
        Map<String, String> deeplinkParams = data.getDeeplinkParams();
        if (deeplinkParams.isEmpty()) {
            return AbstractC46506w0.a.f186573b;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : deeplinkParams.entrySet()) {
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            arrayList.add(new UserSelectedFiltersInput(companion.m146518b(entry.getKey()), companion.m146518b(entry.getValue())));
        }
        veryIfShouldAddExpediaPropertyId(data, arrayList);
        return AbstractC46506w0.INSTANCE.m146518b(arrayList);
    }

    private final ShareDestinationContextInput getShareDestinationContextInput(ShareData data) {
        if (data instanceof ShareData.HotelInfo) {
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            ShareData.HotelInfo hotelInfo = (ShareData.HotelInfo) data;
            AbstractC46506w0.Present presentM146518b = companion.m146518b(hotelInfo.getRegionId());
            return new ShareDestinationContextInput(null, null, getFilters(data), companion.m146518b(hotelInfo.getPropertyId()), presentM146518b, null, 35, null);
        }
        if (data instanceof ShareData.HotelInfoPackage) {
            AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
            ShareData.HotelInfoPackage hotelInfoPackage = (ShareData.HotelInfoPackage) data;
            AbstractC46506w0.Present presentM146518b2 = companion2.m146518b(hotelInfoPackage.getRegionId());
            return new ShareDestinationContextInput(null, null, getFilters(data), companion2.m146518b(hotelInfoPackage.getPropertyId()), presentM146518b2, null, 35, null);
        }
        if (data instanceof ShareData.PackageUDP) {
            return new ShareDestinationContextInput(null, null, getFilters(data), null, AbstractC46506w0.INSTANCE.m146518b(((ShareData.PackageUDP) data).getRegionId()), null, 43, null);
        }
        if (data instanceof ShareData.FlightSearch) {
            return new ShareDestinationContextInput(null, null, getFilters(data), null, null, null, 59, null);
        }
        return new ShareDestinationContextInput(null, null, null, null, null, null, 63, null);
    }

    private final boolean getShouldUseSocialShareQueryOnShareBanner() {
        return ((Boolean) this.shouldUseSocialShareQueryOnShareBanner.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onError(ShareData screenData, String errorMessage) {
        if (screenData != null) {
            this.shareLogHelper.logShareRequestNewGrowthVM(screenData, errorMessage);
        }
        this._showError.setValue(Boolean.TRUE);
        this._showLoading.setValue(Boolean.FALSE);
    }

    public static /* synthetic */ void onError$default(NewGrowthViewModelImpl newGrowthViewModelImpl, ShareData shareData, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            shareData = null;
        }
        if ((i14 & 2) != 0) {
            str = "";
        }
        newGrowthViewModelImpl.onError(shareData, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSuccess(ShareData screenData, ShareResponse data, Context context) {
        this.growthTracking.trackGrowthShareClicked(screenData.getPageName());
        this.shareLinkHelper.resolve(data, createLinkCompletion(context, data, screenData.getPageName()));
    }

    private final String shareText(String message, String deeplinkURL) {
        return this.stringSource.template(C9869R.string.growth_share_message_TEMPLATE).put(GrowthMobileProviderImpl.MESSAGE, message).put(GrowthMobileProviderImpl.DEEP_LINK_URL, deeplinkURL).format().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean shouldUseSocialShareQueryOnShareBanner_delegate$lambda$1(NewGrowthViewModelImpl newGrowthViewModelImpl) {
        return TnLEvaluator.DefaultImpls.isVariant$default(newGrowthViewModelImpl.tnLEvaluator, TnLMVTValue.USE_SOCIAL_SHARE_QUERY_ON_SCREENSHOT_SHARE_BANNER, false, 2, null);
    }

    private final void veryIfShouldAddExpediaPropertyId(ShareData data, List<UserSelectedFiltersInput> filters) {
        String propertyId;
        boolean z14 = data instanceof ShareData.HotelInfo;
        if (z14 || (data instanceof ShareData.HotelInfoPackage)) {
            Iterator it = C41063f.m123530q("vrbo", Constants.BOOKABACH_FLAVOR, Constants.ABRITEL_FLAVOR, Constants.FEWO_FLAVOR, Constants.STAYZ_FLAVOR).iterator();
            while (it.hasNext()) {
                if (StringsKt.m130301U(this.endpoint, (String) it.next(), false, 2, null)) {
                    AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                    AbstractC46506w0.Present presentM146518b = companion.m146518b("expediaPropertyId");
                    ShareData.HotelInfo hotelInfo = z14 ? (ShareData.HotelInfo) data : null;
                    if (hotelInfo == null || (propertyId = hotelInfo.getPropertyId()) == null) {
                        ShareData.HotelInfoPackage hotelInfoPackage = data instanceof ShareData.HotelInfoPackage ? (ShareData.HotelInfoPackage) data : null;
                        propertyId = hotelInfoPackage != null ? hotelInfoPackage.getPropertyId() : "";
                    }
                    filters.add(new UserSelectedFiltersInput(presentM146518b, companion.m146518b(propertyId)));
                }
            }
        }
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel
    public void clearShare() {
        this._shareState.setValue(ShareState.NotReady.INSTANCE);
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthButtonViewModel
    public void dismissError() {
        this._showError.setValue(Boolean.FALSE);
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel
    public ShareData getShareData() {
        if (!(this._shareState.getValue() instanceof ShareState.Ready)) {
            return null;
        }
        ShareState value = this._shareState.getValue();
        Intrinsics.m123813h(value, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.socialshare.data.ShareState.Ready");
        return ((ShareState.Ready) value).getData();
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthButtonViewModel
    @NotNull
    public InterfaceC5604i<Boolean> getShouldShow() {
        return this.shouldShow;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthButtonViewModel
    @NotNull
    public InterfaceC5625s0<Boolean> getShowError() {
        return this.showError;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthButtonViewModel
    @NotNull
    public InterfaceC5625s0<Boolean> getShowLoading() {
        return this.showLoading;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel
    public SocialShareActionArgument getSocialShareActionArgument() {
        if (!(this._shareState.getValue() instanceof ShareState.Ready)) {
            return null;
        }
        ShareState value = this._shareState.getValue();
        Intrinsics.m123813h(value, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.socialshare.data.ShareState.Ready");
        ShareData data = ((ShareState.Ready) value).getData();
        sk3 socialShareStrategy = data.getSocialShareStrategy();
        return new SocialShareActionArgument(getShareDestinationContextInput(data), ShareDataKt.toLineOfBusinessDomain(data.getLob()), socialShareStrategy, null, data.getPageId(), null, null, 104, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel
    public SocialShareButtonBannerData getSocialShareButtonForScreenshotBannerData(@NotNull String optionalPageId) {
        Intrinsics.checkNotNullParameter(optionalPageId, "optionalPageId");
        if (!(this._shareState.getValue() instanceof ShareState.Ready) || !getShouldUseSocialShareQueryOnShareBanner()) {
            return null;
        }
        ShareState value = this._shareState.getValue();
        Intrinsics.m123813h(value, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.socialshare.data.ShareState.Ready");
        ShareData data = ((ShareState.Ready) value).getData();
        AbstractC46506w0.Present presentM146518b = AbstractC46506w0.INSTANCE.m146518b(optionalPageId);
        sk3 sk3Var = sk3.f200869l;
        return new SocialShareButtonBannerData(presentM146518b, sk3Var, new SocialShareActionArgument(getShareDestinationContextInput(data), xx1.f206408l, sk3Var, null, optionalPageId, y93.f206634h, null, 72, null), false, 8, 0 == true ? 1 : 0);
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel
    public void onClear() {
        InterfaceC84046b2 interfaceC84046b2 = this.job;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this._showLoading.setValue(Boolean.FALSE);
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.GrowthButtonViewModel
    public void onClick(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC84046b2 interfaceC84046b2 = this.job;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.job = C84086k.m264625d(this.mainScope, null, null, new C112961(context, null), 3, null);
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.NewGrowthViewModel
    public void shareData(@NotNull ShareData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this._shareState.setValue(new ShareState.Ready(data));
    }
}
