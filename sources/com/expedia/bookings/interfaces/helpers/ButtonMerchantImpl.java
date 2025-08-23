package com.expedia.bookings.interfaces.helpers;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.expedia.analytics.platformentry.PlatformEntryDataCollector;
import com.expedia.bookings.featureconfig.ProductFlavorFeatureConfiguration;
import com.expedia.bookings.interfaces.ButtonMerchantProvider;
import com.expedia.bookings.interfaces.helpers.ButtonMerchantImpl;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kr3.C41597g;
import kr3.InterfaceC41586a0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ButtonMerchantImpl.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J&\u0010\u0010\u001a\u00020\r2\u001c\u0010\u0011\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012H\u0016J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/interfaces/helpers/ButtonMerchantImpl;", "Lcom/expedia/bookings/interfaces/ButtonMerchantProvider;", "context", "Landroid/content/Context;", "platformEntryDataCollector", "Lcom/expedia/analytics/platformentry/PlatformEntryDataCollector;", "<init>", "(Landroid/content/Context;Lcom/expedia/analytics/platformentry/PlatformEntryDataCollector;)V", "bttnDomain", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "Ljava/util/regex/Pattern;", "trackIncomingIntent", "", CancelUrlParams.intent, "Landroid/content/Intent;", "handlePostIntent", "handleIntent", "Lkotlin/Function2;", "Ljava/lang/Void;", "setAdTrackingEnabled", "enabled", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ButtonMerchantImpl implements ButtonMerchantProvider {
    public static final int $stable = 8;
    private final Pattern bttnDomain;

    @NotNull
    private final Context context;

    @NotNull
    private final PlatformEntryDataCollector platformEntryDataCollector;

    public ButtonMerchantImpl(@NotNull Context context, @NotNull PlatformEntryDataCollector platformEntryDataCollector) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(platformEntryDataCollector, "platformEntryDataCollector");
        this.context = context;
        this.platformEntryDataCollector = platformEntryDataCollector;
        this.bttnDomain = Pattern.compile(Constants.buttonRegex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handlePostIntent$lambda$0(Function2 function2, ButtonMerchantImpl buttonMerchantImpl, Intent intent, Throwable th4) {
        function2.invoke(intent, buttonMerchantImpl.context);
    }

    @Override // com.expedia.bookings.interfaces.ButtonMerchantProvider
    public void handlePostIntent(@NotNull final Function2<? super Intent, ? super Context, Void> handleIntent) {
        Intrinsics.checkNotNullParameter(handleIntent, "handleIntent");
        if (ProductFlavorFeatureConfiguration.getInstance().isButtonSdkEnabled()) {
            C41597g.m131113f(this.context, new InterfaceC41586a0() { // from class: n63.a
                @Override // kr3.InterfaceC41586a0
                /* renamed from: a */
                public final void mo131063a(Intent intent, Throwable th4) {
                    ButtonMerchantImpl.handlePostIntent$lambda$0(handleIntent, this, intent, th4);
                }
            });
        }
    }

    @Override // com.expedia.bookings.interfaces.ButtonMerchantProvider
    public void setAdTrackingEnabled(boolean enabled) {
        if (ProductFlavorFeatureConfiguration.getInstance().isButtonSdkEnabled()) {
            C41597g.m131110c().mo131178b(enabled);
        }
    }

    @Override // com.expedia.bookings.interfaces.ButtonMerchantProvider
    public void trackIncomingIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (ProductFlavorFeatureConfiguration.getInstance().isButtonSdkEnabled()) {
            Pattern pattern = this.bttnDomain;
            Uri data = intent.getData();
            if (pattern.matcher(String.valueOf(data != null ? data.getHost() : null)).matches()) {
                C41597g.m131114g(this.context, intent);
                this.platformEntryDataCollector.updateButtonData();
            }
        }
    }
}
