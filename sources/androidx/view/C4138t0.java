package androidx.view;

import androidx.view.AbstractC4126q;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SavedStateHandleSupport.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Landroidx/lifecycle/t0;", "Landroidx/lifecycle/u;", "Landroidx/lifecycle/w0;", "provider", "<init>", "(Landroidx/lifecycle/w0;)V", "Landroidx/lifecycle/x;", "source", "Landroidx/lifecycle/q$a;", "event", "", "onStateChanged", "(Landroidx/lifecycle/x;Landroidx/lifecycle/q$a;)V", "d", "Landroidx/lifecycle/w0;", "lifecycle-viewmodel-savedstate_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.lifecycle.t0 */
/* loaded from: classes.dex */
public final class C4138t0 implements InterfaceC4139u {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C4148w0 provider;

    public C4138t0(@NotNull C4148w0 provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.provider = provider;
    }

    @Override // androidx.view.InterfaceC4139u
    public void onStateChanged(@NotNull InterfaceC4149x source, @NotNull AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == AbstractC4126q.a.ON_CREATE) {
            source.getLifecycle().mo18746d(this);
            this.provider.m18794c();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + event).toString());
        }
    }
}
