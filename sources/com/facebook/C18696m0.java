package com.facebook;

import android.os.Handler;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.GraphRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RequestProgress.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013R$\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R$\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u0017¨\u0006\u001e"}, m122960d2 = {"Lcom/facebook/m0;", "", "Landroid/os/Handler;", "callbackHandler", "Lcom/facebook/GraphRequest;", ReqResponseLog.KEY_REQUEST, "<init>", "(Landroid/os/Handler;Lcom/facebook/GraphRequest;)V", "", "size", "", "b", "(J)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/os/Handler;", "Lcom/facebook/GraphRequest;", "J", "threshold", "<set-?>", "getProgress", "()J", "progress", "e", "lastReportedProgress", PhoneLaunchActivity.TAG, "getMaxProgress", "maxProgress", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: com.facebook.m0 */
/* loaded from: classes7.dex */
public final class C18696m0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final Handler callbackHandler;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final GraphRequest request;

    /* renamed from: c, reason: from kotlin metadata */
    public final long threshold;

    /* renamed from: d, reason: from kotlin metadata */
    public long progress;

    /* renamed from: e, reason: from kotlin metadata */
    public long lastReportedProgress;

    /* renamed from: f, reason: from kotlin metadata */
    public long maxProgress;

    public C18696m0(Handler handler, @NotNull GraphRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.callbackHandler = handler;
        this.request = request;
        this.threshold = C18749v.m49409A();
    }

    /* renamed from: e */
    public static final void m49300e(GraphRequest.InterfaceC18579b interfaceC18579b, long j14, long j15) {
        ((GraphRequest.InterfaceC18583f) interfaceC18579b).m48789b(j14, j15);
    }

    /* renamed from: b */
    public final void m49301b(long size) {
        long j14 = this.progress + size;
        this.progress = j14;
        if (j14 >= this.lastReportedProgress + this.threshold || j14 >= this.maxProgress) {
            m49303d();
        }
    }

    /* renamed from: c */
    public final void m49302c(long size) {
        this.maxProgress += size;
    }

    /* renamed from: d */
    public final void m49303d() {
        if (this.progress > this.lastReportedProgress) {
            final GraphRequest.InterfaceC18579b callback = this.request.getCallback();
            final long j14 = this.maxProgress;
            if (j14 <= 0 || !(callback instanceof GraphRequest.InterfaceC18583f)) {
                return;
            }
            final long j15 = this.progress;
            Handler handler = this.callbackHandler;
            if ((handler == null ? null : Boolean.valueOf(handler.post(new Runnable() { // from class: com.facebook.l0
                @Override // java.lang.Runnable
                public final void run() {
                    C18696m0.m49300e(callback, j15, j14);
                }
            }))) == null) {
                ((GraphRequest.InterfaceC18583f) callback).m48789b(j15, j14);
            }
            this.lastReportedProgress = this.progress;
        }
    }
}
