package zg0;

import android.content.Intent;
import android.os.Bundle;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import nh0.InterfaceC55128b;
import org.jetbrains.annotations.NotNull;

/* compiled from: _RumInternalProxy.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\nB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012¨\u0006\u0015"}, m122960d2 = {"Lzg0/l;", "", "Lnh0/b;", "rumMonitor", "<init>", "(Lnh0/b;)V", "", "testId", "resultId", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Intent;", CancelUrlParams.intent, "b", "(Landroid/content/Intent;)V", "Lnh0/b;", "", "Z", "handledSyntheticsAttribute", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: zg0.l */
/* loaded from: classes17.dex */
public final class C87233l {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC55128b rumMonitor;

    /* renamed from: b, reason: from kotlin metadata */
    public volatile boolean handledSyntheticsAttribute;

    public C87233l(@NotNull InterfaceC55128b rumMonitor) {
        Intrinsics.checkNotNullParameter(rumMonitor, "rumMonitor");
        this.rumMonitor = rumMonitor;
    }

    /* renamed from: a */
    public final void m274041a(String testId, String resultId) {
        if (this.handledSyntheticsAttribute) {
            return;
        }
        this.handledSyntheticsAttribute = true;
        if (testId == null || StringsKt.m130339n0(testId) || resultId == null || StringsKt.m130339n0(resultId)) {
            return;
        }
        this.rumMonitor.mo171537i(testId, resultId);
    }

    /* renamed from: b */
    public final void m274042b(@NotNull Intent intent) {
        Bundle extras;
        Intrinsics.checkNotNullParameter(intent, "intent");
        try {
            extras = intent.getExtras();
        } catch (Exception unused) {
            extras = null;
        }
        m274041a(extras != null ? extras.getString("_dd.synthetics.test_id") : null, extras != null ? extras.getString("_dd.synthetics.result_id") : null);
    }
}
