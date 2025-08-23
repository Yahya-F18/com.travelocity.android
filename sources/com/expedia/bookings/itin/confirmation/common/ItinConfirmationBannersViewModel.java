package com.expedia.bookings.itin.confirmation.common;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.error.CoroutineNetworkErrorHandler;
import com.expedia.bookings.androidcommon.uilistitem.OneIdentityPreAnnouncementBannerItem;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.data.oneidentity.InlineNotificationQueryParams;
import com.expedia.bookings.itin.tripstore.data.BookingStatus;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinCar;
import com.expedia.bookings.itin.tripstore.data.ItinCruise;
import com.expedia.bookings.itin.tripstore.data.ItinFlight;
import com.expedia.bookings.itin.tripstore.data.ItinHotel;
import com.expedia.bookings.itin.tripstore.data.ItinLx;
import com.expedia.bookings.itin.tripstore.data.ItinRail;
import com.expedia.bookings.itin.tripstore.data.extensions.TripExtensionsKt;
import com.expedia.bookings.oneidentity.OneIdentityItemFactory;
import com.expedia.bookings.services.onekey.OneKeyLoyaltyBannerRemoteDataSource;
import com.expedia.bookings.services.repo.RefreshableEGResultRepo;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.raf.ReferFriendHelper;
import com.expedia.bookings.utils.raf.ReferFriendItem;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ak2;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;
import p809zf.InlineNotificationQuery;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ItinConfirmationBannersViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001BJ\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u0017J\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b \u0010\u0017J\u0019\u0010!\u001a\u00020\u001b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b!\u0010\"J\u001b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010)R%\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010*R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010+R\u001c\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001c\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/R\u001c\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010/R#\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020605048\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:¨\u0006;"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationBannersViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/utils/raf/ReferFriendHelper;", "referFriendHelper", "Lcom/expedia/bookings/services/onekey/OneKeyLoyaltyBannerRemoteDataSource;", "oneKeyLoyaltyBannerRemoteDataSource", "Lcom/expedia/bookings/androidcommon/error/CoroutineNetworkErrorHandler;", "coroutineErrorHandler", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/data/oneidentity/InlineNotificationQueryParams;", "Lzf/a$b;", "Lkotlin/jvm/JvmSuppressWildcards;", "oneIdentityBannerRepo", "Lcom/expedia/bookings/oneidentity/OneIdentityItemFactory;", "oneIdentityItemFactory", "<init>", "(Lcom/expedia/bookings/utils/raf/ReferFriendHelper;Lcom/expedia/bookings/services/onekey/OneKeyLoyaltyBannerRemoteDataSource;Lcom/expedia/bookings/androidcommon/error/CoroutineNetworkErrorHandler;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;Lcom/expedia/bookings/oneidentity/OneIdentityItemFactory;)V", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "itinObject", "", "fetchOneKeyBannerData", "(Lcom/expedia/bookings/itin/tripstore/data/Itin;)V", "fetchReferralFriendData", "()V", "fetchOneKeyPrenotificationBanner", "Lmd0/xx1;", "lob", "", "getPageId", "(Lmd0/xx1;)Ljava/lang/String;", "fetchBanners", "getLineOfBusiness", "(Lcom/expedia/bookings/itin/tripstore/data/Itin;)Lmd0/xx1;", "Lmd0/ak2;", "getPackageType", "(Lcom/expedia/bookings/itin/tripstore/data/Itin;)Lmd0/ak2;", "Lcom/expedia/bookings/utils/raf/ReferFriendHelper;", "Lcom/expedia/bookings/services/onekey/OneKeyLoyaltyBannerRemoteDataSource;", "Lcom/expedia/bookings/androidcommon/error/CoroutineNetworkErrorHandler;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/services/repo/RefreshableEGResultRepo;", "Lcom/expedia/bookings/oneidentity/OneIdentityItemFactory;", "Law3/e0;", "Lcom/expedia/bookings/utils/raf/ReferFriendItem;", "referFriendResponse", "Law3/e0;", "Lsw/a$b;", "oneKeyBannerResponse", "Lcom/expedia/bookings/androidcommon/uilistitem/OneIdentityPreAnnouncementBannerItem;", "oneKeyPrenotificationBannerResponse", "Law3/i;", "", "", "combinedSharedUiDataItemsFlow", "Law3/i;", "getCombinedSharedUiDataItemsFlow", "()Law3/i;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ItinConfirmationBannersViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5604i<List<Object>> combinedSharedUiDataItemsFlow;

    @NotNull
    private final CoroutineNetworkErrorHandler coroutineErrorHandler;

    @NotNull
    private final RefreshableEGResultRepo<InlineNotificationQueryParams, InlineNotificationQuery.Data> oneIdentityBannerRepo;

    @NotNull
    private final OneIdentityItemFactory oneIdentityItemFactory;

    @NotNull
    private final InterfaceC5597e0<AndroidOneKeyLoyaltyBannerQuery.Data> oneKeyBannerResponse;

    @NotNull
    private final OneKeyLoyaltyBannerRemoteDataSource oneKeyLoyaltyBannerRemoteDataSource;

    @NotNull
    private final InterfaceC5597e0<OneIdentityPreAnnouncementBannerItem> oneKeyPrenotificationBannerResponse;

    @NotNull
    private final ReferFriendHelper referFriendHelper;

    @NotNull
    private final InterfaceC5597e0<ReferFriendItem> referFriendResponse;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    /* compiled from: ItinConfirmationBannersViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[xx1.values().length];
            try {
                iArr[xx1.f206408l.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[xx1.f206406j.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[xx1.f206404h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[xx1.f206403g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[xx1.f206409m.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: ItinConfirmationBannersViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel$fetchOneKeyBannerData$1", m123675f = "ItinConfirmationBannersViewModel.kt", m123676l = {71, 89, 88}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel$fetchOneKeyBannerData$1 */
    public static final class C114081 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Itin $itinObject;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C114081(Itin itin, Continuation<? super C114081> continuation) {
            super(2, continuation);
            this.$itinObject = itin;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ItinConfirmationBannersViewModel.this.new C114081(this.$itinObject, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:40:0x00b5, code lost:
        
            if (r1.emit(r13, r12) != r0) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00c7, code lost:
        
            if (r13.emit(null, r12) == r0) goto L46;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r12.label
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L2d
                if (r1 == r4) goto L28
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                kotlin.ResultKt.m122984b(r13)
                goto Lb8
            L17:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1f:
                java.lang.Object r1 = r12.L$0
                aw3.e0 r1 = (aw3.InterfaceC5597e0) r1
                kotlin.ResultKt.m122984b(r13)
                goto La9
            L28:
                kotlin.ResultKt.m122984b(r13)
                goto Lca
            L2d:
                kotlin.ResultKt.m122984b(r13)
                com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel r13 = com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel.this
                com.expedia.bookings.itin.tripstore.data.Itin r1 = r12.$itinObject
                md0.xx1 r8 = r13.getLineOfBusiness(r1)
                com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel r13 = com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel.this
                com.expedia.bookings.itin.tripstore.data.Itin r1 = r12.$itinObject
                md0.ak2 r10 = r13.getPackageType(r1)
                md0.xx1 r13 = md0.xx1.f206411o
                r1 = 0
                if (r8 == r13) goto L4e
                md0.xx1 r13 = md0.xx1.f206409m
                if (r8 != r13) goto L4c
                if (r10 != 0) goto L4c
                goto L4e
            L4c:
                r13 = r1
                goto L4f
            L4e:
                r13 = r4
            L4f:
                com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel r6 = com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel.this
                com.expedia.bookings.tnl.TnLEvaluator r6 = com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel.access$getTnLEvaluator$p(r6)
                com.expedia.bookings.data.tnl.TnLMVTValue r7 = com.expedia.bookings.data.tnl.TnLMVTValue.OneKeyLoyaltyFeatureToggle
                boolean r1 = com.expedia.bookings.tnl.TnLEvaluator.DefaultImpls.isVariantOne$default(r6, r7, r1, r3, r5)
                if (r1 == 0) goto Lbb
                if (r13 == 0) goto L60
                goto Lbb
            L60:
                com.expedia.bookings.itin.tripstore.data.Itin r13 = r12.$itinObject
                if (r13 == 0) goto L71
                java.util.List r13 = r13.getRewardList()
                if (r13 == 0) goto L71
                java.lang.Object r13 = kotlin.collections.CollectionsKt.firstOrNull(r13)
                com.expedia.bookings.itin.tripstore.data.Reward r13 = (com.expedia.bookings.itin.tripstore.data.Reward) r13
                goto L72
            L71:
                r13 = r5
            L72:
                md0.zl2 r7 = md0.zl2.f207714j
                if (r13 == 0) goto L8b
                java.lang.Float r13 = r13.getTotalOneKeyCash()
                if (r13 == 0) goto L8b
                float r13 = r13.floatValue()
                md0.uh2 r1 = new md0.uh2
                java.lang.String r13 = java.lang.String.valueOf(r13)
                r1.<init>(r13)
                r11 = r1
                goto L8c
            L8b:
                r11 = r5
            L8c:
                com.expedia.bookings.services.onekey.OneKeyLoyaltyBannerQueryParams r6 = new com.expedia.bookings.services.onekey.OneKeyLoyaltyBannerQueryParams
                r9 = 0
                r6.<init>(r7, r8, r9, r10, r11)
                com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel r13 = com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel.this
                aw3.e0 r1 = com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel.access$getOneKeyBannerResponse$p(r13)
                com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel r13 = com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel.this
                com.expedia.bookings.services.onekey.OneKeyLoyaltyBannerRemoteDataSource r13 = com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel.access$getOneKeyLoyaltyBannerRemoteDataSource$p(r13)
                r12.L$0 = r1
                r12.label = r3
                java.lang.Object r13 = r13.fetch(r6, r12)
                if (r13 != r0) goto La9
                goto Lc9
            La9:
                ma.e r13 = (ma.C46469e) r13
                D extends ma.u0$a r13 = r13.data
                r12.L$0 = r5
                r12.label = r2
                java.lang.Object r12 = r1.emit(r13, r12)
                if (r12 != r0) goto Lb8
                goto Lc9
            Lb8:
                kotlin.Unit r12 = kotlin.Unit.f159932a
                return r12
            Lbb:
                com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel r13 = com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel.this
                aw3.e0 r13 = com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel.access$getOneKeyBannerResponse$p(r13)
                r12.label = r4
                java.lang.Object r12 = r13.emit(r5, r12)
                if (r12 != r0) goto Lca
            Lc9:
                return r0
            Lca:
                kotlin.Unit r12 = kotlin.Unit.f159932a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel.C114081.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C114081) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ItinConfirmationBannersViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel$fetchOneKeyPrenotificationBanner$1", m123675f = "ItinConfirmationBannersViewModel.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED, 124}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel$fetchOneKeyPrenotificationBanner$1 */
    public static final class C114091 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Itin $itinObject;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C114091(Itin itin, Continuation<? super C114091> continuation) {
            super(2, continuation);
            this.$itinObject = itin;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ItinConfirmationBannersViewModel.this.new C114091(this.$itinObject, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x004e, code lost:
        
            if (r2.emit(null, r25) == r1) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x00a4, code lost:
        
            if (r3.collect(r2, r25) == r1) goto L21;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r26) {
            /*
                r25 = this;
                r0 = r25
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.label
                r3 = 1
                r4 = 2
                if (r2 == 0) goto L21
                if (r2 == r3) goto L1d
                if (r2 != r4) goto L15
                kotlin.ResultKt.m122984b(r26)
                goto La7
            L15:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L1d:
                kotlin.ResultKt.m122984b(r26)
                goto L51
            L21:
                kotlin.ResultKt.m122984b(r26)
                com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel r2 = com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel.this
                com.expedia.bookings.tnl.TnLEvaluator r2 = com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel.access$getTnLEvaluator$p(r2)
                com.expedia.bookings.data.tnl.TnLMVTValue r5 = com.expedia.bookings.data.tnl.TnLMVTValue.ONEKEY_PRE_ANNOUNCEMENT_BANNER
                r6 = 0
                r7 = 0
                boolean r2 = com.expedia.bookings.tnl.TnLEvaluator.DefaultImpls.isControl$default(r2, r5, r6, r4, r7)
                if (r2 == 0) goto L54
                com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel r2 = com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel.this
                com.expedia.bookings.tnl.TnLEvaluator r2 = com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel.access$getTnLEvaluator$p(r2)
                com.expedia.bookings.data.tnl.TnLMVTValue r5 = com.expedia.bookings.data.tnl.TnLMVTValue.ONEKEY_PRE_ANNOUNCEMENT_BANNER_WITH_DATES
                boolean r2 = com.expedia.bookings.tnl.TnLEvaluator.DefaultImpls.isControl$default(r2, r5, r6, r4, r7)
                if (r2 == 0) goto L54
                com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel r2 = com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel.this
                aw3.e0 r2 = com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel.access$getOneKeyPrenotificationBannerResponse$p(r2)
                r0.label = r3
                java.lang.Object r0 = r2.emit(r7, r0)
                if (r0 != r1) goto L51
                goto La6
            L51:
                kotlin.Unit r0 = kotlin.Unit.f159932a
                return r0
            L54:
                com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel r2 = com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel.this
                com.expedia.bookings.itin.tripstore.data.Itin r3 = r0.$itinObject
                md0.xx1 r7 = r2.getLineOfBusiness(r3)
                com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel r2 = com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel.this
                com.expedia.bookings.services.repo.RefreshableEGResultRepo r2 = com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel.access$getOneIdentityBannerRepo$p(r2)
                com.expedia.bookings.data.oneidentity.InlineNotificationQueryParams r5 = new com.expedia.bookings.data.oneidentity.InlineNotificationQueryParams
                md0.zl2 r6 = md0.zl2.f207714j
                md0.af2 r8 = md0.af2.f187801n
                md0.ef2 r9 = new md0.ef2
                r23 = 8191(0x1fff, float:1.1478E-41)
                r24 = 0
                r10 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r14 = 0
                r15 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r20 = 0
                r21 = 0
                r22 = 0
                r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
                com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel r3 = com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel.this
                java.lang.String r10 = com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel.access$getPageId(r3, r7)
                r5.<init>(r6, r7, r8, r9, r10)
                aw3.i r2 = r2.load(r5)
                com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel$fetchOneKeyPrenotificationBanner$1$invokeSuspend$$inlined$filter$1 r3 = new com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel$fetchOneKeyPrenotificationBanner$1$invokeSuspend$$inlined$filter$1
                r3.<init>()
                com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel$fetchOneKeyPrenotificationBanner$1$2 r2 = new com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel$fetchOneKeyPrenotificationBanner$1$2
                com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel r5 = com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel.this
                r2.<init>()
                r0.label = r4
                java.lang.Object r0 = r3.collect(r2, r0)
                if (r0 != r1) goto La7
            La6:
                return r1
            La7:
                kotlin.Unit r0 = kotlin.Unit.f159932a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel.C114091.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C114091) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ItinConfirmationBannersViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel$fetchReferralFriendData$1", m123675f = "ItinConfirmationBannersViewModel.kt", m123676l = {SuggestionResultType.FLIGHT}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel$fetchReferralFriendData$1 */
    public static final class C114101 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C114101(Continuation<? super C114101> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ItinConfirmationBannersViewModel.this.new C114101(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<ReferFriendItem> interfaceC5604iFetchReferralFriendData = ItinConfirmationBannersViewModel.this.referFriendHelper.fetchReferralFriendData();
                final ItinConfirmationBannersViewModel itinConfirmationBannersViewModel = ItinConfirmationBannersViewModel.this;
                InterfaceC5606j<? super ReferFriendItem> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.itin.confirmation.common.ItinConfirmationBannersViewModel.fetchReferralFriendData.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((ReferFriendItem) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(ReferFriendItem referFriendItem, Continuation<? super Unit> continuation) {
                        InterfaceC5597e0 interfaceC5597e0 = itinConfirmationBannersViewModel.referFriendResponse;
                        if (referFriendItem.getTitle() == null) {
                            referFriendItem = null;
                        }
                        Object objEmit = interfaceC5597e0.emit(referFriendItem, continuation);
                        return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5604iFetchReferralFriendData.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C114101) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ItinConfirmationBannersViewModel(@NotNull ReferFriendHelper referFriendHelper, @NotNull OneKeyLoyaltyBannerRemoteDataSource oneKeyLoyaltyBannerRemoteDataSource, @NotNull CoroutineNetworkErrorHandler coroutineErrorHandler, @NotNull TnLEvaluator tnLEvaluator, @NotNull RefreshableEGResultRepo<InlineNotificationQueryParams, InlineNotificationQuery.Data> oneIdentityBannerRepo, @NotNull OneIdentityItemFactory oneIdentityItemFactory) {
        Intrinsics.checkNotNullParameter(referFriendHelper, "referFriendHelper");
        Intrinsics.checkNotNullParameter(oneKeyLoyaltyBannerRemoteDataSource, "oneKeyLoyaltyBannerRemoteDataSource");
        Intrinsics.checkNotNullParameter(coroutineErrorHandler, "coroutineErrorHandler");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(oneIdentityBannerRepo, "oneIdentityBannerRepo");
        Intrinsics.checkNotNullParameter(oneIdentityItemFactory, "oneIdentityItemFactory");
        this.referFriendHelper = referFriendHelper;
        this.oneKeyLoyaltyBannerRemoteDataSource = oneKeyLoyaltyBannerRemoteDataSource;
        this.coroutineErrorHandler = coroutineErrorHandler;
        this.tnLEvaluator = tnLEvaluator;
        this.oneIdentityBannerRepo = oneIdentityBannerRepo;
        this.oneIdentityItemFactory = oneIdentityItemFactory;
        InterfaceC5597e0<ReferFriendItem> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this.referFriendResponse = interfaceC5597e0M25784a;
        InterfaceC5597e0<AndroidOneKeyLoyaltyBannerQuery.Data> interfaceC5597e0M25784a2 = C5629u0.m25784a(null);
        this.oneKeyBannerResponse = interfaceC5597e0M25784a2;
        InterfaceC5597e0<OneIdentityPreAnnouncementBannerItem> interfaceC5597e0M25784a3 = C5629u0.m25784a(null);
        this.oneKeyPrenotificationBannerResponse = interfaceC5597e0M25784a3;
        this.combinedSharedUiDataItemsFlow = C5608k.m25701n(interfaceC5597e0M25784a, interfaceC5597e0M25784a2, interfaceC5597e0M25784a3, new ItinConfirmationBannersViewModel$combinedSharedUiDataItemsFlow$1(null));
    }

    private final void fetchOneKeyBannerData(Itin itinObject) {
        C84086k.m264625d(C4089e1.m18680a(this), this.coroutineErrorHandler, null, new C114081(itinObject, null), 2, null);
    }

    private final void fetchOneKeyPrenotificationBanner(Itin itinObject) {
        C84086k.m264625d(C4089e1.m18680a(this), this.coroutineErrorHandler, null, new C114091(itinObject, null), 2, null);
    }

    private final void fetchReferralFriendData() {
        C84086k.m264625d(C4089e1.m18680a(this), this.coroutineErrorHandler, null, new C114101(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getPageId(xx1 lob) {
        int i14 = WhenMappings.$EnumSwitchMapping$0[lob.ordinal()];
        if (i14 == 1) {
            return "page.Hotels.Checkout.Confirmation";
        }
        if (i14 == 2) {
            return "page.Flights.Checkout.Confirmation";
        }
        if (i14 == 3) {
            return "page.Cars.Checkout.Confirmation";
        }
        if (i14 == 4) {
            return "page.LX.Checkout.Confirmation";
        }
        if (i14 != 5) {
            return null;
        }
        return "page.Packages.Checkout.Confirmation";
    }

    public final void fetchBanners(Itin itinObject) {
        fetchOneKeyBannerData(itinObject);
        fetchReferralFriendData();
        fetchOneKeyPrenotificationBanner(itinObject);
    }

    @NotNull
    public final InterfaceC5604i<List<Object>> getCombinedSharedUiDataItemsFlow() {
        return this.combinedSharedUiDataItemsFlow;
    }

    @NotNull
    public final xx1 getLineOfBusiness(Itin itinObject) {
        if (itinObject == null) {
            return xx1.f206411o;
        }
        if (TripExtensionsKt.isBundle(itinObject)) {
            return xx1.f206409m;
        }
        List<ItinHotel> hotels = itinObject.getHotels();
        if ((hotels != null ? (ItinHotel) CollectionsKt.firstOrNull(hotels) : null) != null) {
            return xx1.f206408l;
        }
        List<ItinFlight> flights = itinObject.getFlights();
        if (flights != null) {
            List<ItinFlight> list = flights;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((ItinFlight) it.next()).getBookingStatus() == BookingStatus.BOOKED) {
                        return xx1.f206406j;
                    }
                }
            }
        }
        List<ItinLx> activities = itinObject.getActivities();
        if ((activities != null ? (ItinLx) CollectionsKt.firstOrNull(activities) : null) != null) {
            return xx1.f206403g;
        }
        List<ItinCar> cars = itinObject.getCars();
        if ((cars != null ? (ItinCar) CollectionsKt.firstOrNull(cars) : null) != null) {
            return xx1.f206404h;
        }
        List<ItinCruise> cruises = itinObject.getCruises();
        if ((cruises != null ? (ItinCruise) CollectionsKt.firstOrNull(cruises) : null) != null) {
            return xx1.f206405i;
        }
        List<ItinRail> rails = itinObject.getRails();
        return (rails != null ? (ItinRail) CollectionsKt.firstOrNull(rails) : null) != null ? xx1.f206410n : xx1.f206411o;
    }

    public final ak2 getPackageType(Itin itinObject) {
        Object next;
        if (itinObject == null || !TripExtensionsKt.isBundle(itinObject)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Boolean.valueOf(!itinObject.getAllHotels().isEmpty()));
        arrayList.add(Boolean.valueOf(!itinObject.getAllFlights().isEmpty()));
        arrayList.add(Boolean.valueOf(itinObject.getAllActivities().isEmpty()));
        arrayList.add(Boolean.valueOf(itinObject.getAllCars().isEmpty()));
        arrayList.add(Boolean.valueOf(itinObject.getAllCruise().isEmpty()));
        arrayList.add(Boolean.valueOf(itinObject.getAllRails().isEmpty()));
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!((Boolean) next).booleanValue()) {
                break;
            }
        }
        if (((Boolean) next) == null) {
            return ak2.f187879h;
        }
        return null;
    }
}
