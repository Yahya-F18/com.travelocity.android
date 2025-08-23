package com.expedia.bookings.androidcommon.screenshotdetector;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.socialshare.ShareParams;
import com.expedia.bookings.androidcommon.socialshare.StateShareParams;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: ScreenshotSharingProviderConfirmation.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0010H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010H&¢\u0006\u0004\b\u001c\u0010\u001dJ \u0010\u001e\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010H¦@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 H&¢\u0006\u0004\b\"\u0010#J)\u0010'\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010%\u001a\u00020$2\b\u0010&\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020\t2\u0006\u0010)\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\tH&¢\u0006\u0004\b,\u0010-¨\u0006."}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotSharingProviderConfirmation;", "", "", "isEnableScreenshotSharing", "()Z", "isVariant1", "isVariant2", "Landroid/content/ContentResolver;", "contentResolver", "", "startScreenshotDetector", "(Landroid/content/ContentResolver;)V", "Law3/s0;", "Landroid/net/Uri;", "getflowUriDetected", "()Law3/s0;", "", "tripId", "Landroid/content/Context;", "context", "pageName", "isHybridCKO", "callServiceToGetShareParams", "(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "encryptedTripId", "getDecryptedTripIdAndCallTripInviteService", "(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)V", "orderId", "getItinNumberAndCallTripInviteService", "(Ljava/lang/String;Ljava/lang/String;)V", "callCreateTripInviteService", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Law3/i0;", "Lcom/expedia/bookings/androidcommon/socialshare/StateShareParams;", "getStateShareParams", "()Law3/i0;", "Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;", "shareParams", "lob", "showIntentWithText", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;Ljava/lang/String;)V", GrowthMobileProviderImpl.MESSAGE, "showInfoSnackBar", "(Ljava/lang/String;Landroid/content/Context;)V", "clearObservers", "()V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface ScreenshotSharingProviderConfirmation {
    Object callCreateTripInviteService(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Unit> continuation);

    Object callServiceToGetShareParams(@NotNull String str, @NotNull Context context, @NotNull String str2, boolean z14, @NotNull Continuation<? super Unit> continuation);

    void clearObservers();

    void getDecryptedTripIdAndCallTripInviteService(@NotNull String encryptedTripId, @NotNull Context context, @NotNull String pageName);

    void getItinNumberAndCallTripInviteService(@NotNull String orderId, @NotNull String pageName);

    @NotNull
    InterfaceC5605i0<StateShareParams> getStateShareParams();

    @NotNull
    InterfaceC5625s0<Uri> getflowUriDetected();

    boolean isEnableScreenshotSharing();

    boolean isVariant1();

    boolean isVariant2();

    void showInfoSnackBar(@NotNull String message, @NotNull Context context);

    void showIntentWithText(@NotNull Context context, @NotNull ShareParams shareParams, String lob);

    void startScreenshotDetector(@NotNull ContentResolver contentResolver);
}
