package kotlin;

import android.content.Context;
import androidx.view.C1525t;
import androidx.view.C4098h1;
import androidx.view.InterfaceC4149x;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavHostController.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Li7/b0;", "Li7/p;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroidx/lifecycle/x;", "owner", "", "y0", "(Landroidx/lifecycle/x;)V", "Landroidx/activity/t;", "dispatcher", "z0", "(Landroidx/activity/t;)V", "", "enabled", "s", "(Z)V", "Landroidx/lifecycle/h1;", "viewModelStore", "A0", "(Landroidx/lifecycle/h1;)V", "navigation-runtime_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: i7.b0 */
/* loaded from: classes12.dex */
public class C33721b0 extends C33747p {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C33721b0(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // kotlin.C33747p
    /* renamed from: A0 */
    public final void mo100020A0(@NotNull C4098h1 viewModelStore) {
        Intrinsics.checkNotNullParameter(viewModelStore, "viewModelStore");
        super.mo100020A0(viewModelStore);
    }

    @Override // kotlin.C33747p
    /* renamed from: s */
    public final void mo100021s(boolean enabled) {
        super.mo100021s(enabled);
    }

    @Override // kotlin.C33747p
    /* renamed from: y0 */
    public final void mo100022y0(@NotNull InterfaceC4149x owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.mo100022y0(owner);
    }

    @Override // kotlin.C33747p
    /* renamed from: z0 */
    public final void mo100023z0(@NotNull C1525t dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        super.mo100023z0(dispatcher);
    }
}
