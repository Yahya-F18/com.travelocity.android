package pi0;

import android.content.Context;
import bf0.InterfaceC6448a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.C19435m;
import df0.InterfaceC21722b;
import df0.InterfaceC21725e;
import df0.InterfaceC21726f;
import ef0.InterfaceC24677c;
import ff0.C27080e;
import ff0.FeatureStorageConfiguration;
import ff0.InterfaceC27076a;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qi0.C62436d;
import qi0.InterfaceC62433a;
import ri0.C65473a;
import ri0.C65474b;

/* compiled from: WebViewRumFeature.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 :2\u00020\u00012\u00020\u0002:\u0001\u001fB!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010$\u001a\u0004\b%\u0010&R(\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001a\u00101\u001a\u00020-8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010.\u001a\u0004\b/\u00100R\u001a\u00105\u001a\u00020\u00168\u0016X\u0096D¢\u0006\f\n\u0004\b(\u00102\u001a\u0004\b3\u00104R\u001a\u00109\u001a\u0002068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u00107\u001a\u0004\b\u001f\u00108¨\u0006;"}, m122960d2 = {"Lpi0/e;", "Ldf0/f;", "Ldf0/b;", "Ldf0/e;", "sdkCore", "Lef0/c;", "requestFactory", "Lqi0/a;", "nativeRumViewsCache", "<init>", "(Ldf0/e;Lef0/c;Lqi0/a;)V", "Lbf0/a;", "internalLogger", "Lff0/a;", "Lcom/google/gson/m;", "e", "(Lbf0/a;)Lff0/a;", "Landroid/content/Context;", "appContext", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;)V", "", "featureName", "", "", "event", "b", "(Ljava/lang/String;Ljava/util/Map;)V", "onStop", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldf0/e;", "Lef0/c;", "d", "()Lef0/c;", "Lqi0/a;", "g", "()Lqi0/a;", "Lff0/a;", PhoneLaunchActivity.TAG, "()Lff0/a;", "setDataWriter$dd_sdk_android_webview_release", "(Lff0/a;)V", "dataWriter", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getInitialized$dd_sdk_android_webview_release", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "initialized", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "name", "Lff0/d;", "Lff0/d;", "()Lff0/d;", "storageConfiguration", "h", "dd-sdk-android-webview_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: pi0.e */
/* loaded from: classes17.dex */
public final class C60263e implements InterfaceC21726f, InterfaceC21722b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21725e sdkCore;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC24677c requestFactory;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC62433a nativeRumViewsCache;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public InterfaceC27076a<C19435m> dataWriter;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean initialized;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String name;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final FeatureStorageConfiguration storageConfiguration;

    public C60263e(@NotNull InterfaceC21725e sdkCore, @NotNull InterfaceC24677c requestFactory, @NotNull InterfaceC62433a nativeRumViewsCache) {
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(requestFactory, "requestFactory");
        Intrinsics.checkNotNullParameter(nativeRumViewsCache, "nativeRumViewsCache");
        this.sdkCore = sdkCore;
        this.requestFactory = requestFactory;
        this.nativeRumViewsCache = nativeRumViewsCache;
        this.dataWriter = new C27080e();
        this.initialized = new AtomicBoolean(false);
        this.name = "web-rum";
        this.storageConfiguration = FeatureStorageConfiguration.INSTANCE.m80399a();
    }

    /* renamed from: e */
    private final InterfaceC27076a<C19435m> m188162e(InterfaceC6448a internalLogger) {
        return new C65473a(new C65474b(), internalLogger);
    }

    @Override // df0.InterfaceC21726f
    @NotNull
    /* renamed from: a, reason: from getter */
    public FeatureStorageConfiguration getStorageConfiguration() {
        return this.storageConfiguration;
    }

    @Override // df0.InterfaceC21722b
    /* renamed from: b */
    public void mo63804b(@NotNull String featureName, @NotNull Map<String, ? extends Object> event) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.m123810e(featureName, "rum")) {
            this.nativeRumViewsCache.mo194490a(event);
        }
    }

    @Override // df0.InterfaceC21721a
    /* renamed from: c */
    public void mo28489c(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.sdkCore.mo63811d("web-rum", this);
        this.dataWriter = m188162e(this.sdkCore.mo63813g());
        this.initialized.set(true);
        this.nativeRumViewsCache.mo194490a(this.sdkCore.mo63810a("rum"));
    }

    @Override // df0.InterfaceC21726f
    @NotNull
    /* renamed from: d, reason: from getter */
    public InterfaceC24677c getRequestFactory() {
        return this.requestFactory;
    }

    @NotNull
    /* renamed from: f */
    public final InterfaceC27076a<C19435m> m188163f() {
        return this.dataWriter;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final InterfaceC62433a getNativeRumViewsCache() {
        return this.nativeRumViewsCache;
    }

    @Override // df0.InterfaceC21721a
    @NotNull
    public String getName() {
        return this.name;
    }

    @Override // df0.InterfaceC21721a
    public void onStop() {
        this.sdkCore.mo63820s("web-rum", this);
        this.dataWriter = new C27080e();
        this.initialized.set(false);
    }

    public /* synthetic */ C60263e(InterfaceC21725e interfaceC21725e, InterfaceC24677c interfaceC24677c, InterfaceC62433a interfaceC62433a, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC21725e, interfaceC24677c, (i14 & 4) != 0 ? new C62436d(0L, 1, null) : interfaceC62433a);
    }
}
