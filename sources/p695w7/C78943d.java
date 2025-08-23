package p695w7;

import android.os.Bundle;
import androidx.view.AbstractC4126q;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SavedStateRegistryController.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000e\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lw7/d;", "", "Lw7/e;", "owner", "<init>", "(Lw7/e;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "Landroid/os/Bundle;", "savedState", "d", "(Landroid/os/Bundle;)V", "outBundle", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lw7/e;", "Lw7/c;", "b", "Lw7/c;", "()Lw7/c;", "savedStateRegistry", "", "Z", "attached", "savedstate_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: w7.d */
/* loaded from: classes12.dex */
public final class C78943d {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC78944e owner;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C78942c savedStateRegistry;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean attached;

    /* compiled from: SavedStateRegistryController.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lw7/d$a;", "", "<init>", "()V", "Lw7/e;", "owner", "Lw7/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lw7/e;)Lw7/d;", "savedstate_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: w7.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final C78943d m247845a(@NotNull InterfaceC78944e owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            return new C78943d(owner, null);
        }

        public Companion() {
        }
    }

    public /* synthetic */ C78943d(InterfaceC78944e interfaceC78944e, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC78944e);
    }

    @JvmStatic
    @NotNull
    /* renamed from: a */
    public static final C78943d m247840a(@NotNull InterfaceC78944e interfaceC78944e) {
        return INSTANCE.m247845a(interfaceC78944e);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final C78942c getSavedStateRegistry() {
        return this.savedStateRegistry;
    }

    /* renamed from: c */
    public final void m247842c() {
        AbstractC4126q lifecycle = this.owner.getLifecycle();
        if (lifecycle.getState() != AbstractC4126q.b.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        lifecycle.mo18743a(new C78940a(this.owner));
        this.savedStateRegistry.m247834e(lifecycle);
        this.attached = true;
    }

    /* renamed from: d */
    public final void m247843d(Bundle savedState) {
        if (!this.attached) {
            m247842c();
        }
        AbstractC4126q lifecycle = this.owner.getLifecycle();
        if (!lifecycle.getState().m18755b(AbstractC4126q.b.STARTED)) {
            this.savedStateRegistry.m247835f(savedState);
            return;
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + lifecycle.getState()).toString());
    }

    /* renamed from: e */
    public final void m247844e(@NotNull Bundle outBundle) {
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        this.savedStateRegistry.m247836g(outBundle);
    }

    public C78943d(InterfaceC78944e interfaceC78944e) {
        this.owner = interfaceC78944e;
        this.savedStateRegistry = new C78942c();
    }
}
