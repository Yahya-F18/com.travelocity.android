package ih0;

import android.content.Context;
import android.view.Window;
import bf0.InterfaceC6448a;
import bf0.InterfaceC6449b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xh0.InterfaceC82974d;
import xh0.InterfaceC82981k;
import xh0.InterfaceC82988r;

/* compiled from: DatadogGesturesTracker.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0014\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J'\u0010\"\u001a\u00020!2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\"\u0010#R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, m122960d2 = {"Lih0/b;", "Lih0/f;", "", "Lxh0/r;", "targetAttributesProviders", "Lxh0/k;", "interactionPredicate", "Lxh0/d;", "composeActionsTrackingStrategy", "Lbf0/a;", "internalLogger", "<init>", "([Lxh0/r;Lxh0/k;Lxh0/d;Lbf0/a;)V", "Landroid/view/Window;", "window", "Landroid/content/Context;", "context", "Lbf0/b;", "sdkCore", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/Window;Landroid/content/Context;Lbf0/b;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lih0/d;", "b", "(Landroid/content/Context;Landroid/view/Window;Lbf0/b;)Lih0/d;", "[Lxh0/r;", "getTargetAttributesProviders$dd_sdk_android_rum_release", "()[Lxh0/r;", "Lxh0/k;", "getInteractionPredicate$dd_sdk_android_rum_release", "()Lxh0/k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lxh0/d;", "d", "Lbf0/a;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: ih0.b, reason: from toString */
/* loaded from: classes17.dex */
public final class DatadogGesturesTracker implements InterfaceC34612f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC82988r[] targetAttributesProviders;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC82981k interactionPredicate;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC82974d composeActionsTrackingStrategy;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    public DatadogGesturesTracker(@NotNull InterfaceC82988r[] targetAttributesProviders, @NotNull InterfaceC82981k interactionPredicate, @NotNull InterfaceC82974d composeActionsTrackingStrategy, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(targetAttributesProviders, "targetAttributesProviders");
        Intrinsics.checkNotNullParameter(interactionPredicate, "interactionPredicate");
        Intrinsics.checkNotNullParameter(composeActionsTrackingStrategy, "composeActionsTrackingStrategy");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.targetAttributesProviders = targetAttributesProviders;
        this.interactionPredicate = interactionPredicate;
        this.composeActionsTrackingStrategy = composeActionsTrackingStrategy;
        this.internalLogger = internalLogger;
    }

    @Override // ih0.InterfaceC34612f
    /* renamed from: a */
    public void mo103106a(Window window, @NotNull Context context, @NotNull InterfaceC6449b sdkCore) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        if (window == null) {
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback == null) {
            callback = new WindowCallbackC34615i();
        }
        window.setCallback(new WindowCallbackC34616j(window, sdkCore, callback, m103107b(context, window, sdkCore), this.interactionPredicate, null, this.targetAttributesProviders, this.internalLogger, 32, null));
    }

    @NotNull
    /* renamed from: b */
    public final C34610d m103107b(@NotNull Context context, @NotNull Window window, @NotNull InterfaceC6449b sdkCore) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        return new C34610d(context, new C34611e(sdkCore, new WeakReference(window), this.targetAttributesProviders, this.interactionPredicate, new WeakReference(context), this.internalLogger, this.composeActionsTrackingStrategy, null, 128, null));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.m123810e(DatadogGesturesTracker.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.m123813h(other, "null cannot be cast to non-null type com.datadog.android.rum.internal.instrumentation.gestures.DatadogGesturesTracker");
        DatadogGesturesTracker datadogGesturesTracker = (DatadogGesturesTracker) other;
        return Arrays.equals(this.targetAttributesProviders, datadogGesturesTracker.targetAttributesProviders) && Intrinsics.m123810e(this.interactionPredicate.getClass(), datadogGesturesTracker.interactionPredicate.getClass());
    }

    public int hashCode() {
        int iHashCode = Arrays.hashCode(this.targetAttributesProviders) + 544;
        return iHashCode + (iHashCode * 31) + this.interactionPredicate.getClass().hashCode();
    }

    @NotNull
    public String toString() {
        return "DatadogGesturesTracker(" + ArraysKt___ArraysKt.m123285w0(this.targetAttributesProviders, null, null, null, 0, null, null, 63, null) + ")";
    }
}
