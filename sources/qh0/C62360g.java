package qh0;

import android.content.Context;
import bf0.InterfaceC6449b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ih0.C34614h;
import ih0.InterfaceC34612f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NoOpUserActionTrackingStrategy.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lqh0/g;", "Lqh0/j;", "<init>", "()V", "Lih0/f;", "d", "()Lih0/f;", "Lbf0/b;", "sdkCore", "Landroid/content/Context;", "context", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lbf0/b;Landroid/content/Context;)V", "unregister", "(Landroid/content/Context;)V", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: qh0.g */
/* loaded from: classes17.dex */
public final class C62360g implements InterfaceC62363j {
    @Override // xh0.InterfaceC82987q
    /* renamed from: c */
    public void mo95029c(@NotNull InterfaceC6449b sdkCore, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // qh0.InterfaceC62363j
    @NotNull
    /* renamed from: d */
    public InterfaceC34612f mo95031d() {
        return new C34614h();
    }

    @Override // xh0.InterfaceC82987q
    public void unregister(Context context) {
    }
}
