package com.facebook;

import android.os.Handler;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18590a0;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProgressOutputStream.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0019\u0018\u00002\u00020\u00012\u00020\u0002B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u0018\u0010\u001dJ\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u0018\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0010H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\"\u0010!R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\"\u0010'\u001a\u0004\b%\u0010(R\u0014\u0010*\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010'R$\u0010-\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b#\u0010(R\u0016\u0010/\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010'R\u0018\u00102\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, m122960d2 = {"Lcom/facebook/j0;", "Ljava/io/FilterOutputStream;", "Lcom/facebook/k0;", "Ljava/io/OutputStream;", "out", "Lcom/facebook/a0;", "requests", "", "Lcom/facebook/GraphRequest;", "Lcom/facebook/m0;", "progressMap", "", "maxProgress", "<init>", "(Ljava/io/OutputStream;Lcom/facebook/a0;Ljava/util/Map;J)V", "size", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(J)V", ReqResponseLog.KEY_REQUEST, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/facebook/GraphRequest;)V", "", "buffer", "write", "([B)V", "", "offset", "length", "([BII)V", "oneByte", "(I)V", "close", "()V", PhoneLaunchActivity.TAG, "d", "Lcom/facebook/a0;", "e", "Ljava/util/Map;", "J", "()J", "g", "threshold", "<set-?>", "h", "batchProgress", "i", "lastReportedProgress", "j", "Lcom/facebook/m0;", "currentRequestProgress", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: com.facebook.j0 */
/* loaded from: classes7.dex */
public final class C18629j0 extends FilterOutputStream implements InterfaceC18631k0 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C18590a0 requests;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Map<GraphRequest, C18696m0> progressMap;

    /* renamed from: f, reason: from kotlin metadata */
    public final long maxProgress;

    /* renamed from: g, reason: from kotlin metadata */
    public final long threshold;

    /* renamed from: h, reason: from kotlin metadata */
    public long batchProgress;

    /* renamed from: i, reason: from kotlin metadata */
    public long lastReportedProgress;

    /* renamed from: j, reason: from kotlin metadata */
    public C18696m0 currentRequestProgress;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18629j0(@NotNull OutputStream out, @NotNull C18590a0 requests, @NotNull Map<GraphRequest, C18696m0> progressMap, long j14) {
        super(out);
        Intrinsics.checkNotNullParameter(out, "out");
        Intrinsics.checkNotNullParameter(requests, "requests");
        Intrinsics.checkNotNullParameter(progressMap, "progressMap");
        this.requests = requests;
        this.progressMap = progressMap;
        this.maxProgress = j14;
        this.threshold = C18749v.m49409A();
    }

    /* renamed from: c */
    private final void m48997c(long size) {
        C18696m0 c18696m0 = this.currentRequestProgress;
        if (c18696m0 != null) {
            c18696m0.m49301b(size);
        }
        long j14 = this.batchProgress + size;
        this.batchProgress = j14;
        if (j14 >= this.lastReportedProgress + this.threshold || j14 >= this.maxProgress) {
            m49001f();
        }
    }

    /* renamed from: g */
    public static final void m48998g(C18590a0.a callback, C18629j0 this$0) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ((C18590a0.c) callback).m48843b(this$0.requests, this$0.getBatchProgress(), this$0.getMaxProgress());
    }

    @Override // com.facebook.InterfaceC18631k0
    /* renamed from: a */
    public void mo48938a(GraphRequest request) {
        this.currentRequestProgress = request != null ? this.progressMap.get(request) : null;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        Iterator<C18696m0> it = this.progressMap.values().iterator();
        while (it.hasNext()) {
            it.next().m49303d();
        }
        m49001f();
    }

    /* renamed from: d, reason: from getter */
    public final long getBatchProgress() {
        return this.batchProgress;
    }

    /* renamed from: e, reason: from getter */
    public final long getMaxProgress() {
        return this.maxProgress;
    }

    /* renamed from: f */
    public final void m49001f() {
        if (this.batchProgress > this.lastReportedProgress) {
            for (final C18590a0.a aVar : this.requests.m48837t()) {
                if (aVar instanceof C18590a0.c) {
                    Handler callbackHandler = this.requests.getCallbackHandler();
                    if ((callbackHandler == null ? null : Boolean.valueOf(callbackHandler.post(new Runnable() { // from class: com.facebook.i0
                        @Override // java.lang.Runnable
                        public final void run() {
                            C18629j0.m48998g(aVar, this);
                        }
                    }))) == null) {
                        ((C18590a0.c) aVar).m48843b(this.requests, this.batchProgress, this.maxProgress);
                    }
                }
            }
            this.lastReportedProgress = this.batchProgress;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(@NotNull byte[] buffer) throws IOException {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        ((FilterOutputStream) this).out.write(buffer);
        m48997c(buffer.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(@NotNull byte[] buffer, int offset, int length) throws IOException {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        ((FilterOutputStream) this).out.write(buffer, offset, length);
        m48997c(length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int oneByte) throws IOException {
        ((FilterOutputStream) this).out.write(oneByte);
        m48997c(1L);
    }
}
