package p469o9;

import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4096h;
import androidx.view.InterfaceC4147w;
import androidx.view.InterfaceC4149x;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: GlobalLifecycle.kt */
@Metadata(m122959d1 = {"\u00001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\r\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lo9/h;", "Landroidx/lifecycle/q;", "<init>", "()V", "Landroidx/lifecycle/w;", "observer", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/lifecycle/w;)V", "d", "", "toString", "()Ljava/lang/String;", "o9/h$a", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lo9/h$a;", "owner", "Landroidx/lifecycle/q$b;", "b", "()Landroidx/lifecycle/q$b;", "currentState", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: o9.h */
/* loaded from: classes12.dex */
public final class C57177h extends AbstractC4126q {

    /* renamed from: b */
    @NotNull
    public static final C57177h f226661b = new C57177h();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final a owner = new a();

    /* compiled from: GlobalLifecycle.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m122960d2 = {"o9/h$a", "Landroidx/lifecycle/x;", "Lo9/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lo9/h;", "lifecycle", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: o9.h$a */
    public static final class a implements InterfaceC4149x {
        @Override // androidx.view.InterfaceC4149x
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C57177h getLifecycle() {
            return C57177h.f226661b;
        }
    }

    @Override // androidx.view.AbstractC4126q
    /* renamed from: a */
    public void mo18743a(@NotNull InterfaceC4147w observer) {
        if (!(observer instanceof InterfaceC4096h)) {
            throw new IllegalArgumentException((observer + " must implement androidx.lifecycle.DefaultLifecycleObserver.").toString());
        }
        InterfaceC4096h interfaceC4096h = (InterfaceC4096h) observer;
        a aVar = owner;
        interfaceC4096h.onCreate(aVar);
        interfaceC4096h.onStart(aVar);
        interfaceC4096h.onResume(aVar);
    }

    @Override // androidx.view.AbstractC4126q
    @NotNull
    /* renamed from: b */
    public AbstractC4126q.b mo18744b() {
        return AbstractC4126q.b.RESUMED;
    }

    @NotNull
    public String toString() {
        return "coil.request.GlobalLifecycle";
    }

    @Override // androidx.view.AbstractC4126q
    /* renamed from: d */
    public void mo18746d(@NotNull InterfaceC4147w observer) {
    }
}
