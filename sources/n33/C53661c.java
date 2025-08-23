package n33;

import android.view.View;
import com.bumptech.glide.ComponentCallbacks2C8789j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GlideRequestManagerFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Ln33/c;", "Ln33/g;", "<init>", "()V", "Landroid/view/View;", "view", "Lcom/bumptech/glide/j;", "create", "(Landroid/view/View;)Lcom/bumptech/glide/j;", "b", "Ln33/g;", "delegate", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n33.c */
/* loaded from: classes3.dex */
public final class C53661c implements InterfaceC53665g {

    /* renamed from: a */
    @NotNull
    public static final C53661c f214985a = new C53661c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static InterfaceC53665g delegate = C53666h.f214993a;

    /* renamed from: c */
    public static final int f214987c = 8;

    @Override // n33.InterfaceC53665g
    @NotNull
    public ComponentCallbacks2C8789j create(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return delegate.create(view);
    }
}
