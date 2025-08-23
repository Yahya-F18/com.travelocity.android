package p443n8;

import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p397l3.InterfaceC42819b;
import p402l8.C43237k;
import p428m8.InterfaceC46403a;

/* compiled from: ExtensionWindowBackendApi0.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Ln8/c;", "Lm8/a;", "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/util/concurrent/Executor;", "executor", "Ll3/b;", "Ll8/k;", "callback", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Ljava/util/concurrent/Executor;Ll3/b;)V", "b", "(Ll3/b;)V", "window_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: n8.c */
/* loaded from: classes12.dex */
public final class C53843c implements InterfaceC46403a {
    /* renamed from: d */
    public static final void m168743d(InterfaceC42819b callback) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        callback.accept(new C43237k(C41063f.m123527n()));
    }

    @Override // p428m8.InterfaceC46403a
    /* renamed from: a */
    public void mo23294a(@NotNull Context context, @NotNull Executor executor, @NotNull final InterfaceC42819b<C43237k> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        executor.execute(new Runnable() { // from class: n8.b
            @Override // java.lang.Runnable
            public final void run() {
                C53843c.m168743d(callback);
            }
        });
    }

    @Override // p428m8.InterfaceC46403a
    /* renamed from: b */
    public void mo23295b(@NotNull InterfaceC42819b<C43237k> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }
}
