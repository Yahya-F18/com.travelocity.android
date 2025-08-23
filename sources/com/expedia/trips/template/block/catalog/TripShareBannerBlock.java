package com.expedia.trips.template.block.catalog;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.Window;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.AbstractC4126q;
import androidx.view.C4095g1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.android.design.extensions.ContextExtensionsKt;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotDetector;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerComponentKt;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerProvider;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerViewModel;
import com.expedia.bookings.androidcommon.socialshare.StateShareParams;
import com.expedia.bookings.androidcommon.socialshare.utils.IShareUtils;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.trips.common.navigation.TripsViewArgsExtensionsKt;
import com.expedia.trips.provider.TripInviteProvider;
import com.expedia.trips.provider.TripsTemplateBlockInputProvider;
import com.expedia.trips.provider.TripsTemplateBlockInputProviderKt;
import com.expedia.trips.template.block.TripsTemplateBlock;
import com.expedia.trips.template.block.TripsTemplateBlockType;
import com.expedia.trips.template.block.TripsTemplateContainerScope;
import com.expedia.trips.template.block.catalog.TripShareBannerBlock;
import com.expediagroup.egds.tokens.C18518c;
import com.google.android.material.snackbar.Snackbar;
import du3.C23268a;
import java.util.Iterator;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;
import p595s4.C67895a;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;

/* compiled from: TripShareBannerBlock.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\t\u0010\nJ'\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0011\u0010\u0010J'\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u000e\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u0014H\u0017¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001c²\u0006\f\u0010\u001b\u001a\u00020\u001a8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/TripShareBannerBlock;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "<init>", "()V", "Lcom/expedia/trips/template/block/catalog/TripShareBannerBlock$TripShareBannerBlockVM;", "viewModel", "Landroid/content/Context;", "context", "", "TripShareBannerView", "(Lcom/expedia/trips/template/block/catalog/TripShareBannerBlock$TripShareBannerBlockVM;Landroid/content/Context;Landroidx/compose/runtime/a;II)V", "", "tripId", "StartScreenshotDetector", "(Ljava/lang/String;Lcom/expedia/trips/template/block/catalog/TripShareBannerBlock$TripShareBannerBlockVM;Landroid/content/Context;Landroidx/compose/runtime/a;I)V", "CollectIntentResponse", "(Lcom/expedia/trips/template/block/catalog/TripShareBannerBlock$TripShareBannerBlockVM;Landroid/content/Context;Landroidx/compose/runtime/a;I)V", "ScreenshotShareBanner", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "compose", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;I)V", "TripShareBannerBlockVM", "Landroidx/lifecycle/x;", "lifecycleOwner", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripShareBannerBlock extends TripsTemplateBlock {
    public static final int $stable = 0;

    @NotNull
    public static final TripShareBannerBlock INSTANCE = new TripShareBannerBlock();

    /* compiled from: TripShareBannerBlock.kt */
    @Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ(\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u00172\u0006\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0012¢\u0006\u0004\b&\u0010'J\u001d\u0010)\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00101\u001a\u0004\b2\u00103R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00104R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00105R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00106R$\u00107\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0017\u0010>\u001a\u00020=8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001b\u0010E\u001a\u00020=8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010AR\u001b\u0010H\u001a\u00020=8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bF\u0010C\u001a\u0004\bG\u0010A¨\u0006I"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/TripShareBannerBlock$TripShareBannerBlockVM;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotDetector;", "screenshotDetector", "Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;", "shareBannerProvider", "Lcom/expedia/trips/provider/TripInviteProvider;", "tripInviteProvider", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", "shareUtil", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotDetector;Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;Lcom/expedia/trips/provider/TripInviteProvider;Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "", "error", "", "logError", "(Ljava/lang/String;)V", "Landroid/content/ContentResolver;", "contentResolver", "Law3/i;", "Landroid/net/Uri;", "detectScreenshot", "(Landroid/content/ContentResolver;)Law3/i;", "tripId", "pageName", "customerPlacementId", "callCreateTripInviteService", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "context", "lob", "Landroid/content/Intent;", "collectIntentResponse", "(Landroid/content/Context;Ljava/lang/String;)Law3/i;", "clearObservers", "()V", GrowthMobileProviderImpl.MESSAGE, "showInfoSnackBar", "(Ljava/lang/String;Landroid/content/Context;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotDetector;", "getScreenshotDetector", "()Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotDetector;", "Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;", "getShareBannerProvider", "()Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;", "Lcom/expedia/trips/provider/TripInviteProvider;", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", CancelUrlParams.intent, "Landroid/content/Intent;", "getIntent", "()Landroid/content/Intent;", "setIntent", "(Landroid/content/Intent;)V", "", "shouldDetectScreenshot", "Z", "getShouldDetectScreenshot", "()Z", "shouldShowJustIntent$delegate", "Lkotlin/Lazy;", "getShouldShowJustIntent", "shouldShowJustIntent", "shouldShowShareBanner$delegate", "getShouldShowShareBanner", "shouldShowShareBanner", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class TripShareBannerBlockVM extends AbstractC4086d1 {
        public static final int $stable = 8;
        private Intent intent;

        @NotNull
        private final ScreenshotDetector screenshotDetector;

        @NotNull
        private final ShareBannerProvider shareBannerProvider;

        @NotNull
        private final IShareUtils shareUtil;
        private final boolean shouldDetectScreenshot;

        /* renamed from: shouldShowJustIntent$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy shouldShowJustIntent;

        /* renamed from: shouldShowShareBanner$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy shouldShowShareBanner;

        @NotNull
        private final SystemEventLogger systemEventLogger;

        @NotNull
        private final TnLEvaluator tnLEvaluator;

        @NotNull
        private final TripInviteProvider tripInviteProvider;

        public TripShareBannerBlockVM(@NotNull TnLEvaluator tnLEvaluator, @NotNull ScreenshotDetector screenshotDetector, @NotNull ShareBannerProvider shareBannerProvider, @NotNull TripInviteProvider tripInviteProvider, @NotNull IShareUtils shareUtil, @NotNull SystemEventLogger systemEventLogger) {
            Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
            Intrinsics.checkNotNullParameter(screenshotDetector, "screenshotDetector");
            Intrinsics.checkNotNullParameter(shareBannerProvider, "shareBannerProvider");
            Intrinsics.checkNotNullParameter(tripInviteProvider, "tripInviteProvider");
            Intrinsics.checkNotNullParameter(shareUtil, "shareUtil");
            Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
            this.tnLEvaluator = tnLEvaluator;
            this.screenshotDetector = screenshotDetector;
            this.shareBannerProvider = shareBannerProvider;
            this.tripInviteProvider = tripInviteProvider;
            this.shareUtil = shareUtil;
            this.systemEventLogger = systemEventLogger;
            this.shouldDetectScreenshot = tnLEvaluator.isVariant(TnLMVTValue.SCREENSHOT_SHARING_TO, true);
            this.shouldShowJustIntent = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.trips.template.block.catalog.b2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(TripShareBannerBlock.TripShareBannerBlockVM.shouldShowJustIntent_delegate$lambda$0(this.f55209d));
                }
            });
            this.shouldShowShareBanner = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.trips.template.block.catalog.c2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(TripShareBannerBlock.TripShareBannerBlockVM.shouldShowShareBanner_delegate$lambda$1(this.f55222d));
                }
            });
        }

        private final void logError(String error) {
            SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new TripShareBannerBlockVMEvent(), C41076s.m123584f(new Pair(Constants.SCREEN_SHOT_DETECTION_ERROR, error)), null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean shouldShowJustIntent_delegate$lambda$0(TripShareBannerBlockVM tripShareBannerBlockVM) {
            return TnLEvaluator.DefaultImpls.isVariantOne$default(tripShareBannerBlockVM.tnLEvaluator, TnLMVTValue.SCREENSHOT_SHARING_TO, false, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean shouldShowShareBanner_delegate$lambda$1(TripShareBannerBlockVM tripShareBannerBlockVM) {
            return TnLEvaluator.DefaultImpls.isVariantTwo$default(tripShareBannerBlockVM.tnLEvaluator, TnLMVTValue.SCREENSHOT_SHARING_TO, false, 2, null);
        }

        public final Object callCreateTripInviteService(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Continuation<? super Unit> continuation) {
            Object objCreateTripInvite = this.tripInviteProvider.createTripInvite(str, null, AbstractC46506w0.INSTANCE.m146518b(null), str2, str3, continuation);
            return objCreateTripInvite == C23268a.m68194g() ? objCreateTripInvite : Unit.f159932a;
        }

        public final void clearObservers() {
            this.screenshotDetector.stopDetecting();
            this.tripInviteProvider.onClear();
        }

        @NotNull
        public final InterfaceC5604i<Intent> collectIntentResponse(@NotNull final Context context, final String lob) {
            Intrinsics.checkNotNullParameter(context, "context");
            final InterfaceC5605i0<StateShareParams> tripsShareData = this.tripInviteProvider.getTripsShareData();
            return new InterfaceC5604i<Intent>() { // from class: com.expedia.trips.template.block.catalog.TripShareBannerBlock$TripShareBannerBlockVM$collectIntentResponse$$inlined$map$1

                /* compiled from: Emitters.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.trips.template.block.catalog.TripShareBannerBlock$TripShareBannerBlockVM$collectIntentResponse$$inlined$map$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements InterfaceC5606j {
                    final /* synthetic */ Context $context$inlined;
                    final /* synthetic */ String $lob$inlined;
                    final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                    final /* synthetic */ TripShareBannerBlock.TripShareBannerBlockVM this$0;

                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @DebugMetadata(m123674c = "com.expedia.trips.template.block.catalog.TripShareBannerBlock$TripShareBannerBlockVM$collectIntentResponse$$inlined$map$1$2", m123675f = "TripShareBannerBlock.kt", m123676l = {50}, m123677m = "emit")
                    /* renamed from: com.expedia.trips.template.block.catalog.TripShareBannerBlock$TripShareBannerBlockVM$collectIntentResponse$$inlined$map$1$2$1, reason: invalid class name */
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
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(InterfaceC5606j interfaceC5606j, TripShareBannerBlock.TripShareBannerBlockVM tripShareBannerBlockVM, Context context, String str) {
                        this.$this_unsafeFlow = interfaceC5606j;
                        this.this$0 = tripShareBannerBlockVM;
                        this.$context$inlined = context;
                        this.$lob$inlined = str;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                    @Override // aw3.InterfaceC5606j
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                        /*
                            r5 = this;
                            boolean r0 = r7 instanceof com.expedia.trips.template.block.catalog.C18142x53af0892.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r7
                            com.expedia.trips.template.block.catalog.TripShareBannerBlock$TripShareBannerBlockVM$collectIntentResponse$$inlined$map$1$2$1 r0 = (com.expedia.trips.template.block.catalog.C18142x53af0892.AnonymousClass2.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L18
                        L13:
                            com.expedia.trips.template.block.catalog.TripShareBannerBlock$TripShareBannerBlockVM$collectIntentResponse$$inlined$map$1$2$1 r0 = new com.expedia.trips.template.block.catalog.TripShareBannerBlock$TripShareBannerBlockVM$collectIntentResponse$$inlined$map$1$2$1
                            r0.<init>(r7)
                        L18:
                            java.lang.Object r7 = r0.result
                            java.lang.Object r1 = du3.C23268a.m68194g()
                            int r2 = r0.label
                            r3 = 1
                            if (r2 == 0) goto L31
                            if (r2 != r3) goto L29
                            kotlin.ResultKt.m122984b(r7)
                            goto L57
                        L29:
                            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                            r5.<init>(r6)
                            throw r5
                        L31:
                            kotlin.ResultKt.m122984b(r7)
                            aw3.j r7 = r5.$this_unsafeFlow
                            com.expedia.bookings.androidcommon.socialshare.StateShareParams r6 = (com.expedia.bookings.androidcommon.socialshare.StateShareParams) r6
                            com.expedia.bookings.androidcommon.socialshare.ShareParams r6 = r6.getShareParams()
                            if (r6 == 0) goto L4d
                            com.expedia.trips.template.block.catalog.TripShareBannerBlock$TripShareBannerBlockVM r2 = r5.this$0
                            com.expedia.bookings.androidcommon.socialshare.utils.IShareUtils r2 = com.expedia.trips.template.block.catalog.TripShareBannerBlock.TripShareBannerBlockVM.access$getShareUtil$p(r2)
                            android.content.Context r4 = r5.$context$inlined
                            java.lang.String r5 = r5.$lob$inlined
                            android.content.Intent r5 = r2.getGrowthShareIntent(r4, r6, r5)
                            goto L4e
                        L4d:
                            r5 = 0
                        L4e:
                            r0.label = r3
                            java.lang.Object r5 = r7.emit(r5, r0)
                            if (r5 != r1) goto L57
                            return r1
                        L57:
                            kotlin.Unit r5 = kotlin.Unit.f159932a
                            return r5
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.expedia.trips.template.block.catalog.C18142x53af0892.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                @Override // aw3.InterfaceC5604i
                public Object collect(InterfaceC5606j<? super Intent> interfaceC5606j, Continuation continuation) {
                    Object objCollect = tripsShareData.collect(new AnonymousClass2(interfaceC5606j, this, context, lob), continuation);
                    return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                }
            };
        }

        @NotNull
        public final InterfaceC5604i<Uri> detectScreenshot(@NotNull ContentResolver contentResolver) {
            Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
            this.screenshotDetector.startDetecting(contentResolver);
            return this.screenshotDetector.getUriScreenshot();
        }

        public final Intent getIntent() {
            return this.intent;
        }

        @NotNull
        public final ScreenshotDetector getScreenshotDetector() {
            return this.screenshotDetector;
        }

        @NotNull
        public final ShareBannerProvider getShareBannerProvider() {
            return this.shareBannerProvider;
        }

        public final boolean getShouldDetectScreenshot() {
            return this.shouldDetectScreenshot;
        }

        public final boolean getShouldShowJustIntent() {
            return ((Boolean) this.shouldShowJustIntent.getValue()).booleanValue();
        }

        public final boolean getShouldShowShareBanner() {
            return ((Boolean) this.shouldShowShareBanner.getValue()).booleanValue();
        }

        @NotNull
        public final TnLEvaluator getTnLEvaluator() {
            return this.tnLEvaluator;
        }

        public final void setIntent(Intent intent) {
            this.intent = intent;
        }

        public final void showInfoSnackBar(@NotNull String message, @NotNull Context context) {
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
    }

    private TripShareBannerBlock() {
        super(TripsTemplateBlockType.TRIP_SHARE_BANNER_BLOCK.getType());
    }

    private final void CollectIntentResponse(final TripShareBannerBlockVM tripShareBannerBlockVM, final Context context, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1127029695);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripShareBannerBlockVM) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(context) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1127029695, i15, -1, "com.expedia.trips.template.block.catalog.TripShareBannerBlock.CollectIntentResponse (TripShareBannerBlock.kt:131)");
            }
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-276004346);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripShareBannerBlockVM) | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new TripShareBannerBlock$CollectIntentResponse$1$1(tripShareBannerBlockVM, context, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.template.block.catalog.u1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripShareBannerBlock.CollectIntentResponse$lambda$9(this.f55430d, tripShareBannerBlockVM, context, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CollectIntentResponse$lambda$9(TripShareBannerBlock tripShareBannerBlock, TripShareBannerBlockVM tripShareBannerBlockVM, Context context, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        tripShareBannerBlock.CollectIntentResponse(tripShareBannerBlockVM, context, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final void ScreenshotShareBanner(final TripShareBannerBlockVM tripShareBannerBlockVM, final Context context, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-874058205);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripShareBannerBlockVM) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(context) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-874058205, i15, -1, "com.expedia.trips.template.block.catalog.TripShareBannerBlock.ScreenshotShareBanner (TripShareBannerBlock.kt:162)");
            }
            final ShareBannerViewModel shareBannerViewModel = tripShareBannerBlockVM.getShareBannerProvider().getShareBannerViewModel();
            if (((Boolean) C53493s2.m167614a(shareBannerViewModel.getShowBanner(), Boolean.FALSE, null, interfaceC3048aMo12172C, 48, 2).getValue()).booleanValue()) {
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i16), c18518c.m48185J6(interfaceC3048aMo12172C, i16), c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 8, null);
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
                InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.mo12169B()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, aVar.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
                if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
                C2024l c2024l = C2024l.f10204a;
                Modifier modifierM15206a = C3519q2.m15206a(companion, "ShareBannerComponent");
                ShareBannerProvider shareBannerProvider = tripShareBannerBlockVM.getShareBannerProvider();
                interfaceC3048aMo12172C.mo12271u(-1001882775);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(shareBannerViewModel);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.trips.template.block.catalog.v1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TripShareBannerBlock.ScreenshotShareBanner$lambda$14$lambda$11$lambda$10(shareBannerViewModel);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1001895132);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tripShareBannerBlockVM) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(shareBannerViewModel);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.trips.template.block.catalog.w1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TripShareBannerBlock.ScreenshotShareBanner$lambda$14$lambda$13$lambda$12(tripShareBannerBlockVM, context, shareBannerViewModel);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                ShareBannerComponentKt.ShareBannerComponent(modifierM15206a, shareBannerProvider, function0, (Function0) objMo12199O2, interfaceC3048aMo12172C, 6, 0);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.template.block.catalog.x1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripShareBannerBlock.ScreenshotShareBanner$lambda$15(this.f55453d, tripShareBannerBlockVM, context, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScreenshotShareBanner$lambda$14$lambda$11$lambda$10(ShareBannerViewModel shareBannerViewModel) {
        shareBannerViewModel.setShowValue(false);
        shareBannerViewModel.trackCloseEvent("TO", null, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScreenshotShareBanner$lambda$14$lambda$13$lambda$12(TripShareBannerBlockVM tripShareBannerBlockVM, Context context, ShareBannerViewModel shareBannerViewModel) {
        Intent intent = tripShareBannerBlockVM.getIntent();
        if (intent != null) {
            context.startActivity(intent);
        }
        shareBannerViewModel.trackShareEvent("TO", null, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScreenshotShareBanner$lambda$15(TripShareBannerBlock tripShareBannerBlock, TripShareBannerBlockVM tripShareBannerBlockVM, Context context, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        tripShareBannerBlock.ScreenshotShareBanner(tripShareBannerBlockVM, context, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final void StartScreenshotDetector(final String str, final TripShareBannerBlockVM tripShareBannerBlockVM, final Context context, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(783368101);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripShareBannerBlockVM) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(context) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(783368101, i15, -1, "com.expedia.trips.template.block.catalog.TripShareBannerBlock.StartScreenshotDetector (TripShareBannerBlock.kt:111)");
            }
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(939806958);
            boolean zMo12203Q = ((i15 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(tripShareBannerBlockVM) | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new TripShareBannerBlock$StartScreenshotDetector$1$1(tripShareBannerBlockVM, context, str, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.template.block.catalog.t1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripShareBannerBlock.StartScreenshotDetector$lambda$7(this.f55417d, str, tripShareBannerBlockVM, context, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StartScreenshotDetector$lambda$7(TripShareBannerBlock tripShareBannerBlock, String str, TripShareBannerBlockVM tripShareBannerBlockVM, Context context, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        tripShareBannerBlock.StartScreenshotDetector(str, tripShareBannerBlockVM, context, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final void TripShareBannerView(TripShareBannerBlockVM tripShareBannerBlockVM, Context context, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        TripShareBannerBlockVM tripShareBannerBlockVM2;
        Context context2;
        final TripShareBannerBlockVM tripShareBannerBlockVM3;
        Object next;
        final TripShareBannerBlockVM tripShareBannerBlockVM4;
        final Context context3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1285393597);
        if ((i14 & 6) == 0) {
            i16 = (((i15 & 1) == 0 && interfaceC3048aMo12172C.mo12203Q(tripShareBannerBlockVM)) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            i16 |= ((i15 & 2) == 0 && interfaceC3048aMo12172C.mo12203Q(context)) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(this) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            tripShareBannerBlockVM4 = tripShareBannerBlockVM;
            context3 = context;
        } else {
            interfaceC3048aMo12172C.mo12207S();
            if ((i14 & 1) == 0 || interfaceC3048aMo12172C.mo12259q()) {
                if ((i15 & 1) != 0) {
                    interfaceC3048aMo12172C.mo12197N(1890788296);
                    InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, C81550a.f337112c);
                    if (interfaceC4101i1M258235a == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    C4095g1.c cVarM213168a = C67895a.m213168a(interfaceC4101i1M258235a, interfaceC3048aMo12172C, 8);
                    interfaceC3048aMo12172C.mo12197N(1729797275);
                    AbstractC4086d1 abstractC4086d1M258241d = C81552c.m258241d(TripShareBannerBlockVM.class, interfaceC4101i1M258235a, null, cVarM213168a, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 36936, 0);
                    interfaceC3048aMo12172C.mo12221Z();
                    interfaceC3048aMo12172C.mo12221Z();
                    tripShareBannerBlockVM2 = (TripShareBannerBlockVM) abstractC4086d1M258241d;
                    i16 &= -15;
                } else {
                    tripShareBannerBlockVM2 = tripShareBannerBlockVM;
                }
                if ((i15 & 2) != 0) {
                    i16 &= -113;
                    tripShareBannerBlockVM3 = tripShareBannerBlockVM2;
                    context2 = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
                } else {
                    context2 = context;
                    tripShareBannerBlockVM3 = tripShareBannerBlockVM2;
                }
            } else {
                interfaceC3048aMo12172C.mo12256p();
                if ((i15 & 1) != 0) {
                    i16 &= -15;
                }
                if ((i15 & 2) != 0) {
                    i16 &= -113;
                }
                tripShareBannerBlockVM3 = tripShareBannerBlockVM;
                context2 = context;
            }
            interfaceC3048aMo12172C.mo12189J();
            if (C3049b.m12463J()) {
                C3049b.m12472S(1285393597, i16, -1, "com.expedia.trips.template.block.catalog.TripShareBannerBlock.TripShareBannerView (TripShareBannerBlock.kt:67)");
            }
            final ShareBannerProvider shareBannerProvider = tripShareBannerBlockVM3.getShareBannerProvider();
            interfaceC3048aMo12172C.mo12271u(1725836851);
            Iterator<T> it = ((TripsTemplateBlockInputProvider) interfaceC3048aMo12172C.mo12231e(TripsTemplateBlockInputProviderKt.getLocalTripsTemplateBlockInputProvider())).getInputs().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (next instanceof TripsViewArgs.Overview) {
                        break;
                    }
                }
            }
            TripsViewArgs.Overview overview = (TripsViewArgs.Overview) (next instanceof TripsViewArgs.Overview ? next : null);
            if (overview == null) {
                throw new IllegalArgumentException(("No input of type " + Reflection.m123839c(TripsViewArgs.Overview.class) + " found.").toString());
            }
            interfaceC3048aMo12172C.mo12262r();
            String tripId = TripsViewArgsExtensionsKt.getTripId(overview);
            if (tripId == null) {
                tripId = "";
            }
            String str = tripId;
            final InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner()), interfaceC3048aMo12172C, 0);
            if (tripShareBannerBlockVM3.getShouldDetectScreenshot()) {
                StartScreenshotDetector(str, tripShareBannerBlockVM3, context2, interfaceC3048aMo12172C, (i16 << 3) & 8176);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                int i17 = i16 & 1022;
                CollectIntentResponse(tripShareBannerBlockVM3, context2, interfaceC3048aMo12172C, i17);
                interfaceC3048aMo12172C.mo12271u(1244001925);
                if (tripShareBannerBlockVM3.getShouldShowShareBanner()) {
                    ScreenshotShareBanner(tripShareBannerBlockVM3, context2, interfaceC3048aMo12172C, i17);
                }
                interfaceC3048aMo12172C.mo12262r();
                InterfaceC4149x interfaceC4149xTripShareBannerView$lambda$0 = TripShareBannerView$lambda$0(interfaceC53426d3M167631r);
                interfaceC3048aMo12172C.mo12271u(1244010106);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M167631r) | interfaceC3048aMo12172C.mo12203Q(tripShareBannerBlockVM3) | interfaceC3048aMo12172C.mo12203Q(shareBannerProvider);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.trips.template.block.catalog.y1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TripShareBannerBlock.TripShareBannerView$lambda$4$lambda$3(interfaceC53426d3M167631r, tripShareBannerBlockVM3, shareBannerProvider, (C53423d0) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167423c(interfaceC4149xTripShareBannerView$lambda$0, (Function1) objMo12199O, interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            tripShareBannerBlockVM4 = tripShareBannerBlockVM3;
            context3 = context2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.template.block.catalog.z1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripShareBannerBlock.TripShareBannerView$lambda$5(this.f55468d, tripShareBannerBlockVM4, context3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final InterfaceC4149x TripShareBannerView$lambda$0(InterfaceC53426d3<? extends InterfaceC4149x> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC53418c0 TripShareBannerView$lambda$4$lambda$3(InterfaceC53426d3 interfaceC53426d3, final TripShareBannerBlockVM tripShareBannerBlockVM, final ShareBannerProvider shareBannerProvider, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final AbstractC4126q lifecycle = TripShareBannerView$lambda$0(interfaceC53426d3).getLifecycle();
        final InterfaceC4139u interfaceC4139u = new InterfaceC4139u() { // from class: com.expedia.trips.template.block.catalog.a2
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
                TripShareBannerBlock.TripShareBannerView$lambda$4$lambda$3$lambda$1(tripShareBannerBlockVM, shareBannerProvider, interfaceC4149x, aVar);
            }
        };
        lifecycle.mo18743a(interfaceC4139u);
        return new InterfaceC53418c0() { // from class: com.expedia.trips.template.block.catalog.TripShareBannerBlock$TripShareBannerView$lambda$4$lambda$3$$inlined$onDispose$1
            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                lifecycle.mo18746d(interfaceC4139u);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TripShareBannerView$lambda$4$lambda$3$lambda$1(TripShareBannerBlockVM tripShareBannerBlockVM, ShareBannerProvider shareBannerProvider, InterfaceC4149x interfaceC4149x, AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(interfaceC4149x, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == AbstractC4126q.a.ON_DESTROY) {
            tripShareBannerBlockVM.clearObservers();
            shareBannerProvider.getShareBannerViewModel().setShowValue(false);
            tripShareBannerBlockVM.setIntent(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripShareBannerView$lambda$5(TripShareBannerBlock tripShareBannerBlock, TripShareBannerBlockVM tripShareBannerBlockVM, Context context, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        tripShareBannerBlock.TripShareBannerView(tripShareBannerBlockVM, context, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void compose(@NotNull TemplateComponent component, @NotNull TripsTemplateContainerScope<? extends Object> scope, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(scope, "scope");
        interfaceC3048a.mo12271u(628432959);
        if (C3049b.m12463J()) {
            C3049b.m12472S(628432959, i14, -1, "com.expedia.trips.template.block.catalog.TripShareBannerBlock.compose (TripShareBannerBlock.kt:59)");
        }
        TripShareBannerView(null, null, interfaceC3048a, i14 & 896, 3);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
