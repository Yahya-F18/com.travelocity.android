package mg0;

import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.measurement.AppMeasurement;
import df0.InterfaceC21721a;
import df0.InterfaceC21725e;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CrashReportsFeature.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R*\u0010\u001d\u001a\n \u0017*\u0004\u0018\u00010\u00160\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010#\u001a\u00020\u001e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"Lmg0/a;", "Ldf0/a;", "Ldf0/e;", "sdkCore", "<init>", "(Ldf0/e;)V", "Landroid/content/Context;", "appContext", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;)V", "onStop", "()V", "e", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldf0/e;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getInitialized$dd_sdk_android_core_release", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "initialized", "Ljava/lang/Thread$UncaughtExceptionHandler;", "kotlin.jvm.PlatformType", "Ljava/lang/Thread$UncaughtExceptionHandler;", "getOriginalUncaughtExceptionHandler$dd_sdk_android_core_release", "()Ljava/lang/Thread$UncaughtExceptionHandler;", "setOriginalUncaughtExceptionHandler$dd_sdk_android_core_release", "(Ljava/lang/Thread$UncaughtExceptionHandler;)V", "originalUncaughtExceptionHandler", "", "d", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "name", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: mg0.a */
/* loaded from: classes17.dex */
public final class C52197a implements InterfaceC21721a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21725e sdkCore;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean initialized;

    /* renamed from: c, reason: from kotlin metadata */
    public Thread.UncaughtExceptionHandler originalUncaughtExceptionHandler;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String name;

    public C52197a(@NotNull InterfaceC21725e sdkCore) {
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        this.sdkCore = sdkCore;
        this.initialized = new AtomicBoolean(false);
        this.originalUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        this.name = AppMeasurement.CRASH_ORIGIN;
    }

    /* renamed from: b */
    public final void m164228b() {
        Thread.setDefaultUncaughtExceptionHandler(this.originalUncaughtExceptionHandler);
    }

    @Override // df0.InterfaceC21721a
    /* renamed from: c */
    public void mo28489c(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        m164229e(appContext);
        this.initialized.set(true);
    }

    /* renamed from: e */
    public final void m164229e(Context appContext) {
        this.originalUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        new C52198b(this.sdkCore, appContext).m164232c();
    }

    @Override // df0.InterfaceC21721a
    @NotNull
    public String getName() {
        return this.name;
    }

    @Override // df0.InterfaceC21721a
    public void onStop() {
        m164228b();
        this.initialized.set(false);
    }
}
