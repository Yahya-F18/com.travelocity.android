package oi0;

import android.content.Context;
import bf0.InterfaceC6448a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.C19435m;
import df0.InterfaceC21725e;
import df0.InterfaceC21726f;
import ef0.InterfaceC24677c;
import ff0.C27080e;
import ff0.FeatureStorageConfiguration;
import ff0.InterfaceC27076a;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ri0.C65473a;
import ri0.C65474b;

/* compiled from: WebViewReplayFeature.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 /2\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010$\u001a\u00020 8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010)\u001a\u00020%8\u0016X\u0096D¢\u0006\f\n\u0004\b\u001b\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010.\u001a\u00020*8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b\u0015\u0010-¨\u00060"}, m122960d2 = {"Loi0/c;", "Ldf0/f;", "Ldf0/e;", "sdkCore", "Lef0/c;", "requestFactory", "<init>", "(Ldf0/e;Lef0/c;)V", "Lbf0/a;", "internalLogger", "Lff0/a;", "Lcom/google/gson/m;", "b", "(Lbf0/a;)Lff0/a;", "Landroid/content/Context;", "appContext", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;)V", "onStop", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldf0/e;", "Lef0/c;", "d", "()Lef0/c;", "Lff0/a;", "e", "()Lff0/a;", "setDataWriter$dd_sdk_android_webview_release", "(Lff0/a;)V", "dataWriter", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getInitialized$dd_sdk_android_webview_release", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "initialized", "", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "name", "Lff0/d;", PhoneLaunchActivity.TAG, "Lff0/d;", "()Lff0/d;", "storageConfiguration", "g", "dd-sdk-android-webview_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: oi0.c */
/* loaded from: classes17.dex */
public final class C57526c implements InterfaceC21726f {

    /* renamed from: h */
    @NotNull
    public static final FeatureStorageConfiguration f228626h = FeatureStorageConfiguration.m80393c(FeatureStorageConfiguration.INSTANCE.m80399a(), 10485760, 0, 10485760, 0, 10, null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21725e sdkCore;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC24677c requestFactory;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public InterfaceC27076a<C19435m> dataWriter;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean initialized;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String name;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final FeatureStorageConfiguration storageConfiguration;

    public C57526c(@NotNull InterfaceC21725e sdkCore, @NotNull InterfaceC24677c requestFactory) {
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(requestFactory, "requestFactory");
        this.sdkCore = sdkCore;
        this.requestFactory = requestFactory;
        this.dataWriter = new C27080e();
        this.initialized = new AtomicBoolean(false);
        this.name = "web-replay";
        this.storageConfiguration = f228626h;
    }

    /* renamed from: b */
    private final InterfaceC27076a<C19435m> m179705b(InterfaceC6448a internalLogger) {
        return new C65473a(new C65474b(), internalLogger);
    }

    @Override // df0.InterfaceC21726f
    @NotNull
    /* renamed from: a, reason: from getter */
    public FeatureStorageConfiguration getStorageConfiguration() {
        return this.storageConfiguration;
    }

    @Override // df0.InterfaceC21721a
    /* renamed from: c */
    public void mo28489c(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.dataWriter = m179705b(this.sdkCore.mo63813g());
        this.initialized.set(true);
    }

    @Override // df0.InterfaceC21726f
    @NotNull
    /* renamed from: d, reason: from getter */
    public InterfaceC24677c getRequestFactory() {
        return this.requestFactory;
    }

    @NotNull
    /* renamed from: e */
    public final InterfaceC27076a<C19435m> m179706e() {
        return this.dataWriter;
    }

    @Override // df0.InterfaceC21721a
    @NotNull
    public String getName() {
        return this.name;
    }

    @Override // df0.InterfaceC21721a
    public void onStop() {
        this.dataWriter = new C27080e();
        this.initialized.set(false);
    }
}
