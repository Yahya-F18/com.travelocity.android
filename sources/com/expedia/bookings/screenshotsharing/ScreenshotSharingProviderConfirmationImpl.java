package com.expedia.bookings.screenshotsharing;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.Window;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.android.design.extensions.ContextExtensionsKt;
import com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotDetector;
import com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotSharingProviderConfirmation;
import com.expedia.bookings.androidcommon.socialshare.ShareParams;
import com.expedia.bookings.androidcommon.socialshare.StateShareParams;
import com.expedia.bookings.androidcommon.socialshare.utils.IShareUtils;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.growth.utils.DecryptIdRepo;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.sdui.triplist.ScreenShotDetectionEvent;
import com.expedia.bookings.tnl.EvaluationDataExtensionsKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.mobile.egtnl.bucket.EvaluationData;
import com.expedia.trips.provider.TripInviteProvider;
import com.google.android.material.snackbar.Snackbar;
import du3.C23268a;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;
import uk0.C75877n;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: ScreenshotSharingProviderConfirmationImpl.kt */
@Metadata(m122959d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001BS\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u001fH\u0016¢\u0006\u0004\b#\u0010!J\u0017\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0$H\u0016¢\u0006\u0004\b&\u0010'J0\u0010-\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u00162\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u00162\u0006\u0010,\u001a\u00020\u001fH\u0096@¢\u0006\u0004\b-\u0010.J'\u00100\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u00162\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u0016H\u0016¢\u0006\u0004\b0\u00101J\u001f\u00103\u001a\u00020\u00182\u0006\u00102\u001a\u00020\u00162\u0006\u0010+\u001a\u00020\u0016H\u0016¢\u0006\u0004\b3\u00104J \u00105\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u00162\u0006\u0010+\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b5\u00106J\u0015\u00109\u001a\b\u0012\u0004\u0012\u00020807H\u0016¢\u0006\u0004\b9\u0010:J)\u0010>\u001a\u00020\u00182\u0006\u0010*\u001a\u00020)2\u0006\u0010<\u001a\u00020;2\b\u0010=\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b>\u0010?J\u001f\u0010A\u001a\u00020\u00182\u0006\u0010@\u001a\u00020\u00162\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u0018H\u0016¢\u0006\u0004\bC\u0010DR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010ER\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010FR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010GR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010HR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010IR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010JR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010KR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010LR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010M\u001a\u0004\bN\u0010OR\u0018\u0010Q\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010T\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u001b\u0010[\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u001b\u0010^\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010X\u001a\u0004\b]\u0010ZR\u0014\u0010_\u001a\u00020\u00168\u0002X\u0082D¢\u0006\u0006\n\u0004\b_\u0010`¨\u0006a"}, m122960d2 = {"Lcom/expedia/bookings/screenshotsharing/ScreenshotSharingProviderConfirmationImpl;", "Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotSharingProviderConfirmation;", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", "shareUtil", "Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotDetector;", "screenshotDetector", "Lcom/expedia/bookings/growth/utils/DecryptIdRepo;", "decryptIdRepo", "Lcom/expedia/trips/provider/TripInviteProvider;", "tripInviteProvider", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lxv3/k0;", "mainCoroutineDispatcher", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameSource", "Luk0/n;", "confirmationSummaryRepo", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotDetector;Lcom/expedia/bookings/growth/utils/DecryptIdRepo;Lcom/expedia/trips/provider/TripInviteProvider;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lxv3/k0;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Luk0/n;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", "error", "", "logError", "(Ljava/lang/String;)V", "Landroid/content/ContentResolver;", "contentResolver", "startScreenshotDetector", "(Landroid/content/ContentResolver;)V", "", "isEnableScreenshotSharing", "()Z", "isVariant1", "isVariant2", "Law3/s0;", "Landroid/net/Uri;", "getflowUriDetected", "()Law3/s0;", "tripId", "Landroid/content/Context;", "context", "pageName", "isHybridCKO", "callServiceToGetShareParams", "(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "encryptedTripId", "getDecryptedTripIdAndCallTripInviteService", "(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)V", "orderId", "getItinNumberAndCallTripInviteService", "(Ljava/lang/String;Ljava/lang/String;)V", "callCreateTripInviteService", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Law3/i0;", "Lcom/expedia/bookings/androidcommon/socialshare/StateShareParams;", "getStateShareParams", "()Law3/i0;", "Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;", "shareParams", "lob", "showIntentWithText", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;Ljava/lang/String;)V", GrowthMobileProviderImpl.MESSAGE, "showInfoSnackBar", "(Ljava/lang/String;Landroid/content/Context;)V", "clearObservers", "()V", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", "Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotDetector;", "Lcom/expedia/bookings/growth/utils/DecryptIdRepo;", "Lcom/expedia/trips/provider/TripInviteProvider;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Lxv3/k0;", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "Luk0/n;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lxv3/b2;", "job", "Lxv3/b2;", "Lxv3/o0;", "mainScope", "Lxv3/o0;", "Lcom/expedia/mobile/egtnl/bucket/EvaluationData;", "bexEvaluationData$delegate", "Lkotlin/Lazy;", "getBexEvaluationData", "()Lcom/expedia/mobile/egtnl/bucket/EvaluationData;", "bexEvaluationData", "hcomVrboEvaluationData$delegate", "getHcomVrboEvaluationData", "hcomVrboEvaluationData", "customerPlacementIdHotel", "Ljava/lang/String;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class ScreenshotSharingProviderConfirmationImpl implements ScreenshotSharingProviderConfirmation {
    public static final int $stable = 8;

    /* renamed from: bexEvaluationData$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy bexEvaluationData;

    @NotNull
    private final BrandNameSource brandNameSource;

    @NotNull
    private final C75877n confirmationSummaryRepo;

    @NotNull
    private final String customerPlacementIdHotel;

    @NotNull
    private final DecryptIdRepo decryptIdRepo;

    /* renamed from: hcomVrboEvaluationData$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy hcomVrboEvaluationData;
    private InterfaceC84046b2 job;

    @NotNull
    private final AbstractC84087k0 mainCoroutineDispatcher;

    @NotNull
    private final InterfaceC84103o0 mainScope;

    @NotNull
    private final ScreenshotDetector screenshotDetector;

    @NotNull
    private final IShareUtils shareUtil;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final TripInviteProvider tripInviteProvider;

    /* compiled from: ScreenshotSharingProviderConfirmationImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.screenshotsharing.ScreenshotSharingProviderConfirmationImpl$getDecryptedTripIdAndCallTripInviteService$1", m123675f = "ScreenshotSharingProviderConfirmationImpl.kt", m123676l = {109, 109}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.screenshotsharing.ScreenshotSharingProviderConfirmationImpl$getDecryptedTripIdAndCallTripInviteService$1 */
    public static final class C121811 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $encryptedTripId;
        final /* synthetic */ String $pageName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C121811(String str, String str2, Context context, Continuation<? super C121811> continuation) {
            super(2, continuation);
            this.$encryptedTripId = str;
            this.$pageName = str2;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScreenshotSharingProviderConfirmationImpl.this.new C121811(this.$encryptedTripId, this.$pageName, this.$context, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
        
            if (((aw3.InterfaceC5604i) r7).collect(r1, r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r7)
                goto L48
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                kotlin.ResultKt.m122984b(r7)
                goto L32
            L1e:
                kotlin.ResultKt.m122984b(r7)
                com.expedia.bookings.screenshotsharing.ScreenshotSharingProviderConfirmationImpl r7 = com.expedia.bookings.screenshotsharing.ScreenshotSharingProviderConfirmationImpl.this
                com.expedia.bookings.growth.utils.DecryptIdRepo r7 = com.expedia.bookings.screenshotsharing.ScreenshotSharingProviderConfirmationImpl.access$getDecryptIdRepo$p(r7)
                java.lang.String r1 = r6.$encryptedTripId
                r6.label = r3
                java.lang.Object r7 = r7.fetch(r1, r6)
                if (r7 != r0) goto L32
                goto L47
            L32:
                aw3.i r7 = (aw3.InterfaceC5604i) r7
                com.expedia.bookings.screenshotsharing.ScreenshotSharingProviderConfirmationImpl$getDecryptedTripIdAndCallTripInviteService$1$1 r1 = new com.expedia.bookings.screenshotsharing.ScreenshotSharingProviderConfirmationImpl$getDecryptedTripIdAndCallTripInviteService$1$1
                com.expedia.bookings.screenshotsharing.ScreenshotSharingProviderConfirmationImpl r3 = com.expedia.bookings.screenshotsharing.ScreenshotSharingProviderConfirmationImpl.this
                java.lang.String r4 = r6.$pageName
                android.content.Context r5 = r6.$context
                r1.<init>()
                r6.label = r2
                java.lang.Object r6 = r7.collect(r1, r6)
                if (r6 != r0) goto L48
            L47:
                return r0
            L48:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.screenshotsharing.ScreenshotSharingProviderConfirmationImpl.C121811.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C121811) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ScreenshotSharingProviderConfirmationImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.screenshotsharing.ScreenshotSharingProviderConfirmationImpl$getItinNumberAndCallTripInviteService$1", m123675f = "ScreenshotSharingProviderConfirmationImpl.kt", m123676l = {129}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.screenshotsharing.ScreenshotSharingProviderConfirmationImpl$getItinNumberAndCallTripInviteService$1 */
    public static final class C121821 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $orderId;
        final /* synthetic */ String $pageName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C121821(String str, String str2, Continuation<? super C121821> continuation) {
            super(2, continuation);
            this.$orderId = str;
            this.$pageName = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScreenshotSharingProviderConfirmationImpl.this.new C121821(this.$orderId, this.$pageName, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<String> interfaceC5604iM237690b = ScreenshotSharingProviderConfirmationImpl.this.confirmationSummaryRepo.m237690b(this.$orderId);
                final ScreenshotSharingProviderConfirmationImpl screenshotSharingProviderConfirmationImpl = ScreenshotSharingProviderConfirmationImpl.this;
                final String str = this.$pageName;
                InterfaceC5606j<? super String> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.screenshotsharing.ScreenshotSharingProviderConfirmationImpl.getItinNumberAndCallTripInviteService.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((String) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(String str2, Continuation<? super Unit> continuation) {
                        Object objCallCreateTripInviteService;
                        return (str2 == null || (objCallCreateTripInviteService = screenshotSharingProviderConfirmationImpl.callCreateTripInviteService(str2, str, continuation)) != C23268a.m68194g()) ? Unit.f159932a : objCallCreateTripInviteService;
                    }
                };
                this.label = 1;
                if (interfaceC5604iM237690b.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C121821) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ScreenshotSharingProviderConfirmationImpl(@NotNull IShareUtils shareUtil, @NotNull ScreenshotDetector screenshotDetector, @NotNull DecryptIdRepo decryptIdRepo, @NotNull TripInviteProvider tripInviteProvider, @NotNull SystemEventLogger systemEventLogger, @NotNull AbstractC84087k0 mainCoroutineDispatcher, @NotNull BrandNameSource brandNameSource, @NotNull C75877n confirmationSummaryRepo, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(shareUtil, "shareUtil");
        Intrinsics.checkNotNullParameter(screenshotDetector, "screenshotDetector");
        Intrinsics.checkNotNullParameter(decryptIdRepo, "decryptIdRepo");
        Intrinsics.checkNotNullParameter(tripInviteProvider, "tripInviteProvider");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(confirmationSummaryRepo, "confirmationSummaryRepo");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.shareUtil = shareUtil;
        this.screenshotDetector = screenshotDetector;
        this.decryptIdRepo = decryptIdRepo;
        this.tripInviteProvider = tripInviteProvider;
        this.systemEventLogger = systemEventLogger;
        this.mainCoroutineDispatcher = mainCoroutineDispatcher;
        this.brandNameSource = brandNameSource;
        this.confirmationSummaryRepo = confirmationSummaryRepo;
        this.tnLEvaluator = tnLEvaluator;
        this.mainScope = C84107p0.m264714a(mainCoroutineDispatcher);
        this.bexEvaluationData = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.screenshotsharing.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ScreenshotSharingProviderConfirmationImpl.bexEvaluationData_delegate$lambda$0(this.f48985d);
            }
        });
        this.hcomVrboEvaluationData = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.screenshotsharing.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ScreenshotSharingProviderConfirmationImpl.hcomVrboEvaluationData_delegate$lambda$1(this.f48986d);
            }
        });
        this.customerPlacementIdHotel = "APPHOTCKOCONFSCREENSHOTSHARELINK-AND";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EvaluationData bexEvaluationData_delegate$lambda$0(ScreenshotSharingProviderConfirmationImpl screenshotSharingProviderConfirmationImpl) {
        return screenshotSharingProviderConfirmationImpl.tnLEvaluator.evaluateAndLog(TnLMVTValue.SCREENSHOT_SHARING_ITIN_CONFIRMATION_BEX.getExperimentId());
    }

    private final EvaluationData getBexEvaluationData() {
        return (EvaluationData) this.bexEvaluationData.getValue();
    }

    private final EvaluationData getHcomVrboEvaluationData() {
        return (EvaluationData) this.hcomVrboEvaluationData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EvaluationData hcomVrboEvaluationData_delegate$lambda$1(ScreenshotSharingProviderConfirmationImpl screenshotSharingProviderConfirmationImpl) {
        return screenshotSharingProviderConfirmationImpl.tnLEvaluator.evaluateAndLog(TnLMVTValue.SCREENSHOT_SHARING_ITIN_CONFIRMATION_HCOM_VRBO.getExperimentId());
    }

    private final void logError(String error) {
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new ScreenShotDetectionEvent(), C41076s.m123584f(new Pair(Constants.SCREEN_SHOT_DETECTION_ERROR, error)), null, 4, null);
    }

    @Override // com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotSharingProviderConfirmation
    public Object callCreateTripInviteService(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Unit> continuation) {
        Object objCreateTripInvite = this.tripInviteProvider.createTripInvite(str, null, AbstractC46506w0.INSTANCE.m146518b(null), str2, this.customerPlacementIdHotel, continuation);
        return objCreateTripInvite == C23268a.m68194g() ? objCreateTripInvite : Unit.f159932a;
    }

    @Override // com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotSharingProviderConfirmation
    public Object callServiceToGetShareParams(@NotNull String str, @NotNull Context context, @NotNull String str2, boolean z14, @NotNull Continuation<? super Unit> continuation) {
        if (z14) {
            getItinNumberAndCallTripInviteService(str, str2);
        } else {
            if (!Intrinsics.m123810e(this.brandNameSource.getBrandNameInEnglish(), "Hotels.com")) {
                Object objCallCreateTripInviteService = callCreateTripInviteService(str, str2, continuation);
                return objCallCreateTripInviteService == C23268a.m68194g() ? objCallCreateTripInviteService : Unit.f159932a;
            }
            getDecryptedTripIdAndCallTripInviteService(str, context, str2);
        }
        return Unit.f159932a;
    }

    @Override // com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotSharingProviderConfirmation
    public void clearObservers() {
        this.screenshotDetector.stopDetecting();
        this.tripInviteProvider.onClear();
    }

    @Override // com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotSharingProviderConfirmation
    public void getDecryptedTripIdAndCallTripInviteService(@NotNull String encryptedTripId, @NotNull Context context, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(encryptedTripId, "encryptedTripId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        InterfaceC84046b2 interfaceC84046b2 = this.job;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.job = C84086k.m264625d(this.mainScope, null, null, new C121811(encryptedTripId, pageName, context, null), 3, null);
    }

    @Override // com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotSharingProviderConfirmation
    public void getItinNumberAndCallTripInviteService(@NotNull String orderId, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        InterfaceC84046b2 interfaceC84046b2 = this.job;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.job = C84086k.m264625d(this.mainScope, null, null, new C121821(orderId, pageName, null), 3, null);
    }

    @Override // com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotSharingProviderConfirmation
    @NotNull
    public InterfaceC5605i0<StateShareParams> getStateShareParams() {
        return this.tripInviteProvider.getTripsShareData();
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        return this.tnLEvaluator;
    }

    @Override // com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotSharingProviderConfirmation
    @NotNull
    public InterfaceC5625s0<Uri> getflowUriDetected() {
        return this.screenshotDetector.getUriScreenshot();
    }

    @Override // com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotSharingProviderConfirmation
    public boolean isEnableScreenshotSharing() {
        return isVariant1() || isVariant2();
    }

    @Override // com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotSharingProviderConfirmation
    public boolean isVariant1() {
        return EvaluationDataExtensionsKt.isVariantOne(getBexEvaluationData()) || EvaluationDataExtensionsKt.isVariantOne(getHcomVrboEvaluationData());
    }

    @Override // com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotSharingProviderConfirmation
    public boolean isVariant2() {
        return EvaluationDataExtensionsKt.isVariantTwo(getBexEvaluationData()) || EvaluationDataExtensionsKt.isVariantTwo(getHcomVrboEvaluationData());
    }

    @Override // com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotSharingProviderConfirmation
    public void showInfoSnackBar(@NotNull String message, @NotNull Context context) {
        Window window;
        View decorView;
        View rootView;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activity = ContextExtensionsKt.activity(context);
        if (activity != null && (window = activity.getWindow()) != null && (decorView = window.getDecorView()) != null && (rootView = decorView.getRootView()) != null) {
            Snackbar.m51575o0(rootView, message, -1).mo51544a0();
        }
        logError(message);
    }

    @Override // com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotSharingProviderConfirmation
    public void showIntentWithText(@NotNull Context context, @NotNull ShareParams shareParams, String lob) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareParams, "shareParams");
        Intent growthShareIntent = this.shareUtil.getGrowthShareIntent(context, shareParams, lob);
        if (growthShareIntent != null) {
            context.startActivity(growthShareIntent);
        }
    }

    @Override // com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotSharingProviderConfirmation
    public void startScreenshotDetector(@NotNull ContentResolver contentResolver) {
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        this.screenshotDetector.startDetecting(contentResolver);
    }
}
