package com.p063eg.clickstream;

import android.content.Context;
import androidx.work.AbstractC4905h0;
import androidx.work.C4894c;
import com.expedia.bookings.utils.GuestsPickerUtils;
import com.p063eg.clickstream.RouterWorker;
import com.p063eg.clickstream.storage.Persistence;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vx3.C78546a;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: Clickstream.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB1\b\u0007\u0012\u0014\b\u0001\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\fJ\u0006\u0010\u0013\u001a\u00020\u0011J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0007H\u0002J\r\u0010\u0016\u001a\u00020\fH\u0000¢\u0006\u0002\b\u0017J\u0006\u0010\u0018\u001a\u00020\u0011J\u0006\u0010\u0019\u001a\u00020\fR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m122960d2 = {"Lcom/eg/clickstream/Clickstream;", "", "persistentCache", "Lcom/eg/clickstream/storage/Persistence;", "", "", "appContext", "Landroid/content/Context;", "cachedWorkerDelegate", "Lcom/eg/clickstream/CachedWorkerDelegate;", "(Lcom/eg/clickstream/storage/Persistence;Landroid/content/Context;Lcom/eg/clickstream/CachedWorkerDelegate;)V", "_isDebuggerEnabled", "", "initialized", "getPersistentCache", "()Lcom/eg/clickstream/storage/Persistence;", "enableDebugging", "", "enable", "initialize", "initializeWorkManager", "context", "isDebuggerEnabled", "isDebuggerEnabled$clickstream_sdk_android_release", "terminate", "validate", "Companion", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class Clickstream {

    @NotNull
    public static final String CACHED_EVENT_WORKER = "CachedEventWorker";

    @NotNull
    public static final String PROD_SUBDOMAIN = "https://www.expedia.com/";

    @NotNull
    public static final String STAGE_SUBDOMAIN = "https://wwwexpediacom.trunk.sb.karmalab.net/";
    private boolean _isDebuggerEnabled;
    private final Context appContext;
    private final CachedWorkerDelegate cachedWorkerDelegate;
    private boolean initialized;

    @NotNull
    private final Persistence<Long, String> persistentCache;

    /* compiled from: Clickstream.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.clickstream.Clickstream$terminate$1", m123675f = "Clickstream.kt", m123676l = {GuestsPickerUtils.MAX_RAIL_SENIORS_AGE}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.clickstream.Clickstream$terminate$1 */
    public static final class C89611 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C89611(Continuation<? super C89611> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return Clickstream.this.new C89611(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                Persistence<Long, String> persistentCache = Clickstream.this.getPersistentCache();
                this.label = 1;
                if (persistentCache.clear(this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C89611) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public Clickstream(@NotNull Persistence<Long, String> persistentCache, Context context, CachedWorkerDelegate cachedWorkerDelegate) {
        Intrinsics.checkNotNullParameter(persistentCache, "persistentCache");
        this.persistentCache = persistentCache;
        this.appContext = context;
        this.cachedWorkerDelegate = cachedWorkerDelegate;
    }

    private final void initializeWorkManager(Context context) {
        try {
            AbstractC4905h0.m23406m(context, new C4894c.a().m23346a());
            C78546a.m246632b("Work-manager initialised", new Object[0]);
        } catch (IllegalStateException unused) {
            C78546a.m246632b("Workmanager already initialized", new Object[0]);
        }
    }

    public final void enableDebugging(boolean enable) {
        this._isDebuggerEnabled = enable;
    }

    @NotNull
    public final Persistence<Long, String> getPersistentCache() {
        return this.persistentCache;
    }

    public final void initialize() {
        if (this.initialized) {
            return;
        }
        this.initialized = true;
        Context context = this.appContext;
        if (context == null || this.cachedWorkerDelegate == null) {
            return;
        }
        RouterWorker.Companion companion = RouterWorker.INSTANCE;
        companion.getWorkerFactories().put(companion.getOFFLINE_CACHE_EVENT_WORKER_NAME(), new ClickstreamWorkerFactory(this.cachedWorkerDelegate));
        try {
            AbstractC4905h0.m23405j(context);
            C78546a.m246632b("Workmanager already Initialized", new Object[0]);
        } catch (IllegalStateException e14) {
            C78546a.m246632b("Initialising workmanager: " + e14.getMessage(), new Object[0]);
            initializeWorkManager(context);
        }
    }

    /* renamed from: isDebuggerEnabled$clickstream_sdk_android_release, reason: from getter */
    public final boolean get_isDebuggerEnabled() {
        return this._isDebuggerEnabled;
    }

    public final void terminate() {
        if (this.initialized) {
            this.initialized = false;
            C84086k.m264625d(C84107p0.m264714a(C84060e1.m264495b()), null, null, new C89611(null), 3, null);
        }
    }

    public final boolean validate() {
        if (!this.initialized) {
            C78546a.m246633c("Did you initialize Clickstream?", new Object[0]);
        }
        return this.initialized;
    }
}
