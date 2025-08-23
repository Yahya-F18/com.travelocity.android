package com.expedia.bookings.captcha;

import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4096h;
import androidx.view.InterfaceC4149x;
import com.expedia.bookings.interceptors.CaptchaDismissedEvent;
import com.expedia.bookings.interceptors.CaptchaEvent;
import com.expedia.bookings.interceptors.CaptchaShownEvent;
import com.expedia.bookings.interceptors.CaptchaSuccessEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import mr3.InterfaceC53109a;
import org.jetbrains.annotations.NotNull;

/* compiled from: CaptchaWebViewViewModel.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/captcha/CaptchaWebViewViewModel;", "Landroidx/lifecycle/d1;", "Landroidx/lifecycle/h;", "Lmr3/a;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "<init>", "(Lmr3/a;)V", "Lcom/expedia/bookings/interceptors/CaptchaEvent;", "event", "", "log", "(Lcom/expedia/bookings/interceptors/CaptchaEvent;)V", "Landroidx/lifecycle/x;", "owner", "onStart", "(Landroidx/lifecycle/x;)V", "", "url", "saveOriginalUrl", "(Ljava/lang/String;)V", "onDismiss", "()V", "captchaCheckComplete", "Lmr3/a;", "triggerUrl", "Ljava/lang/String;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CaptchaWebViewViewModel extends AbstractC4086d1 implements InterfaceC4096h {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC53109a<SystemEventLogger> systemEventLogger;
    private String triggerUrl;

    public CaptchaWebViewViewModel(@NotNull InterfaceC53109a<SystemEventLogger> systemEventLogger) {
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        this.systemEventLogger = systemEventLogger;
    }

    private final void log(CaptchaEvent event) {
        String str = this.triggerUrl;
        if (str != null) {
            SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger.get(), event, C41076s.m123584f(TuplesKt.m122991a("url", str)), null, 4, null);
        }
    }

    public final void captchaCheckComplete() {
        log(new CaptchaSuccessEvent());
    }

    @Override // androidx.view.InterfaceC4096h
    public /* bridge */ /* synthetic */ void onCreate(@NotNull InterfaceC4149x interfaceC4149x) {
        super.onCreate(interfaceC4149x);
    }

    @Override // androidx.view.InterfaceC4096h
    public /* bridge */ /* synthetic */ void onDestroy(@NotNull InterfaceC4149x interfaceC4149x) {
        super.onDestroy(interfaceC4149x);
    }

    public final void onDismiss() {
        log(new CaptchaDismissedEvent());
    }

    @Override // androidx.view.InterfaceC4096h
    public /* bridge */ /* synthetic */ void onPause(@NotNull InterfaceC4149x interfaceC4149x) {
        super.onPause(interfaceC4149x);
    }

    @Override // androidx.view.InterfaceC4096h
    public /* bridge */ /* synthetic */ void onResume(@NotNull InterfaceC4149x interfaceC4149x) {
        super.onResume(interfaceC4149x);
    }

    @Override // androidx.view.InterfaceC4096h
    public void onStart(@NotNull InterfaceC4149x owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        log(new CaptchaShownEvent());
        super.onCreate(owner);
    }

    @Override // androidx.view.InterfaceC4096h
    public /* bridge */ /* synthetic */ void onStop(@NotNull InterfaceC4149x interfaceC4149x) {
        super.onStop(interfaceC4149x);
    }

    public final void saveOriginalUrl(String url) {
        this.triggerUrl = url;
    }
}
