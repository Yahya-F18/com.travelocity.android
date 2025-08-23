package p338j7;

import androidx.view.AbstractC4086d1;
import androidx.view.C4135s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.lang.ref.WeakReference;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p723x0.InterfaceC81227e;

/* compiled from: NavBackStackEntryProvider.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R(\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lj7/a;", "Landroidx/lifecycle/d1;", "Landroidx/lifecycle/s0;", "handle", "<init>", "(Landroidx/lifecycle/s0;)V", "", "onCleared", "()V", "", "d", "Ljava/lang/String;", "IdKey", "Ljava/util/UUID;", "e", "Ljava/util/UUID;", "o3", "()Ljava/util/UUID;", "id", "Ljava/lang/ref/WeakReference;", "Lx0/e;", PhoneLaunchActivity.TAG, "Ljava/lang/ref/WeakReference;", "p3", "()Ljava/lang/ref/WeakReference;", "q3", "(Ljava/lang/ref/WeakReference;)V", "saveableStateHolderRef", "navigation-compose_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: j7.a */
/* loaded from: classes12.dex */
public final class C36199a extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String IdKey;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final UUID id;

    /* renamed from: f, reason: from kotlin metadata */
    public WeakReference<InterfaceC81227e> saveableStateHolderRef;

    public C36199a(@NotNull C4135s0 handle) {
        Intrinsics.checkNotNullParameter(handle, "handle");
        this.IdKey = "SaveableStateHolder_BackStackEntryKey";
        UUID uuidRandomUUID = (UUID) handle.m18773g("SaveableStateHolder_BackStackEntryKey");
        if (uuidRandomUUID == null) {
            uuidRandomUUID = UUID.randomUUID();
            handle.m18777l("SaveableStateHolder_BackStackEntryKey", uuidRandomUUID);
            Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID().also { handle.set(IdKey, it) }");
        }
        this.id = uuidRandomUUID;
    }

    @NotNull
    /* renamed from: o3, reason: from getter */
    public final UUID getId() {
        return this.id;
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        InterfaceC81227e interfaceC81227e = m108263p3().get();
        if (interfaceC81227e != null) {
            interfaceC81227e.mo8097d(this.id);
        }
        m108263p3().clear();
    }

    @NotNull
    /* renamed from: p3 */
    public final WeakReference<InterfaceC81227e> m108263p3() {
        WeakReference<InterfaceC81227e> weakReference = this.saveableStateHolderRef;
        if (weakReference != null) {
            return weakReference;
        }
        Intrinsics.m123828w("saveableStateHolderRef");
        return null;
    }

    /* renamed from: q3 */
    public final void m108264q3(@NotNull WeakReference<InterfaceC81227e> weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "<set-?>");
        this.saveableStateHolderRef = weakReference;
    }
}
