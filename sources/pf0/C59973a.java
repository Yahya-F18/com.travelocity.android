package pf0;

import android.content.Context;
import androidx.work.AbstractC4905h0;
import bf0.InterfaceC6448a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gg0.C29932j;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pf0.C59974b;

/* compiled from: ProcessLifecycleCallback.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00148\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lpf0/a;", "Lpf0/b$a;", "Landroid/content/Context;", "appContext", "", "instanceName", "Lbf0/a;", "internalLogger", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lbf0/a;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "d", "b", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "getInstanceName$dd_sdk_android_core_release", "()Ljava/lang/String;", "Lbf0/a;", "Ljava/lang/ref/Reference;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/ref/Reference;", "getContextWeakRef$dd_sdk_android_core_release", "()Ljava/lang/ref/Reference;", "contextWeakRef", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: pf0.a */
/* loaded from: classes17.dex */
public final class C59973a implements C59974b.a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String instanceName;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Reference<Context> contextWeakRef;

    public C59973a(@NotNull Context appContext, @NotNull String instanceName, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(instanceName, "instanceName");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.instanceName = instanceName;
        this.internalLogger = internalLogger;
        this.contextWeakRef = new WeakReference(appContext);
    }

    @Override // pf0.C59974b.a
    /* renamed from: a */
    public void mo187354a() {
        Context context = this.contextWeakRef.get();
        if (context == null || !AbstractC4905h0.m23407n()) {
            return;
        }
        C29932j.m89307a(context, this.instanceName, this.internalLogger);
    }

    @Override // pf0.C59974b.a
    /* renamed from: b */
    public void mo187355b() throws Throwable {
        Context context = this.contextWeakRef.get();
        if (context == null || !AbstractC4905h0.m23407n()) {
            return;
        }
        C29932j.m89308b(context, this.instanceName, this.internalLogger);
    }

    @Override // pf0.C59974b.a
    /* renamed from: d */
    public void mo187356d() {
    }

    @Override // pf0.C59974b.a
    /* renamed from: f */
    public void mo187357f() {
    }
}
