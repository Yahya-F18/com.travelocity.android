package com.expedia.productdetails.presentation.shareBanner;

import android.content.ContentResolver;
import android.net.Uri;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotDetector;
import com.expedia.bookings.androidcommon.server.ServerConstants;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerProvider;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import du3.C23268a;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ShareBannerViewModel.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0015J\r\u0010\u0017\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\f0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Lcom/expedia/productdetails/presentation/shareBanner/ShareBannerViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotDetector;", "screenshotDetector", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;", "shareBannerProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "<init>", "(Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotDetector;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;Lcom/expedia/bookings/server/EndpointProviderInterface;)V", "", "shouldShowShareBanner", "()Z", "Landroid/content/ContentResolver;", "contentResolver", "", "startDetection", "(Landroid/content/ContentResolver;)V", "stopDetection", "()V", "hideShareBanner", "shouldAddExpediaProperty", "Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotDetector;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;", "getShareBannerProvider", "()Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "getEndpointProvider", "()Lcom/expedia/bookings/server/EndpointProviderInterface;", "Law3/e0;", "_showBanner", "Law3/e0;", "Law3/s0;", "showBanner", "Law3/s0;", "getShowBanner", "()Law3/s0;", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ShareBannerViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<Boolean> _showBanner;

    @NotNull
    private final EndpointProviderInterface endpointProvider;

    @NotNull
    private final ScreenshotDetector screenshotDetector;

    @NotNull
    private final ShareBannerProvider shareBannerProvider;

    @NotNull
    private final InterfaceC5625s0<Boolean> showBanner;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    /* compiled from: ShareBannerViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.productdetails.presentation.shareBanner.ShareBannerViewModel$1", m123675f = "ShareBannerViewModel.kt", m123676l = {40}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.productdetails.presentation.shareBanner.ShareBannerViewModel$1 */
    public static final class C173651 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C173651(Continuation<? super C173651> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ShareBannerViewModel.this.new C173651(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<Uri> uriScreenshot = ShareBannerViewModel.this.screenshotDetector.getUriScreenshot();
                final ShareBannerViewModel shareBannerViewModel = ShareBannerViewModel.this;
                InterfaceC5606j<? super Uri> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.productdetails.presentation.shareBanner.ShareBannerViewModel.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Uri) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Uri uri, Continuation<? super Unit> continuation) {
                        shareBannerViewModel._showBanner.setValue(Boxing.m123669a(uri != null && shareBannerViewModel.shouldShowShareBanner()));
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (uriScreenshot.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C173651) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ShareBannerViewModel(@NotNull ScreenshotDetector screenshotDetector, @NotNull TnLEvaluator tnLEvaluator, @NotNull ShareBannerProvider shareBannerProvider, @NotNull EndpointProviderInterface endpointProvider) {
        Intrinsics.checkNotNullParameter(screenshotDetector, "screenshotDetector");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(shareBannerProvider, "shareBannerProvider");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        this.screenshotDetector = screenshotDetector;
        this.tnLEvaluator = tnLEvaluator;
        this.shareBannerProvider = shareBannerProvider;
        this.endpointProvider = endpointProvider;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(Boolean.FALSE);
        this._showBanner = interfaceC5597e0M25784a;
        this.showBanner = C5608k.m25678b(interfaceC5597e0M25784a);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C173651(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldShowShareBanner() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.USE_SOCIAL_SHARE_QUERY_ON_SCREENSHOT_SHARE_BANNER, true);
    }

    @NotNull
    public final EndpointProviderInterface getEndpointProvider() {
        return this.endpointProvider;
    }

    @NotNull
    public final ShareBannerProvider getShareBannerProvider() {
        return this.shareBannerProvider;
    }

    @NotNull
    public final InterfaceC5625s0<Boolean> getShowBanner() {
        return this.showBanner;
    }

    public final void hideShareBanner() {
        this._showBanner.setValue(Boolean.FALSE);
    }

    public final boolean shouldAddExpediaProperty() {
        String e3EndpointUrl = this.endpointProvider.getE3EndpointUrl();
        List listM123530q = C41063f.m123530q("expedia", ServerConstants.HCOM_URL_REGEX, "vrbo", Constants.BOOKABACH_FLAVOR, Constants.ABRITEL_FLAVOR, Constants.FEWO_FLAVOR, Constants.STAYZ_FLAVOR);
        if ((listM123530q instanceof Collection) && listM123530q.isEmpty()) {
            return false;
        }
        Iterator it = listM123530q.iterator();
        while (it.hasNext()) {
            if (new Regex((String) it.next()).m130249b(e3EndpointUrl)) {
                return true;
            }
        }
        return false;
    }

    public final void startDetection(@NotNull ContentResolver contentResolver) {
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        this.screenshotDetector.startDetecting(contentResolver);
    }

    public final void stopDetection() {
        this.screenshotDetector.stopDetecting();
        this._showBanner.setValue(Boolean.FALSE);
    }
}
