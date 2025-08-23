package androidx.view;

import android.os.Bundle;
import androidx.view.AbstractC4126q;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p695w7.C78942c;
import p695w7.InterfaceC78944e;

/* compiled from: LegacySavedStateHandleController.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Landroidx/lifecycle/p;", "", "<init>", "()V", "Lw7/c;", "registry", "Landroidx/lifecycle/q;", "lifecycle", "", Element.JSON_PROPERTY_KEY, "Landroid/os/Bundle;", "defaultArgs", "Landroidx/lifecycle/u0;", "b", "(Lw7/c;Landroidx/lifecycle/q;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/lifecycle/u0;", "Landroidx/lifecycle/d1;", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/lifecycle/d1;Lw7/c;Landroidx/lifecycle/q;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lw7/c;Landroidx/lifecycle/q;)V", "lifecycle-viewmodel-savedstate_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.lifecycle.p */
/* loaded from: classes.dex */
public final class C4123p {

    /* renamed from: a */
    @NotNull
    public static final C4123p f22580a = new C4123p();

    /* compiled from: LegacySavedStateHandleController.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/lifecycle/p$a;", "Lw7/c$a;", "<init>", "()V", "Lw7/e;", "owner", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lw7/e;)V", "lifecycle-viewmodel-savedstate_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.lifecycle.p$a */
    public static final class a implements C78942c.a {
        @Override // p695w7.C78942c.a
        /* renamed from: a */
        public void mo18740a(@NotNull InterfaceC78944e owner) throws NoSuchMethodException, SecurityException {
            Intrinsics.checkNotNullParameter(owner, "owner");
            if (!(owner instanceof InterfaceC4101i1)) {
                throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
            }
            C4098h1 viewModelStore = ((InterfaceC4101i1) owner).getViewModelStore();
            C78942c savedStateRegistry = owner.getSavedStateRegistry();
            Iterator<String> it = viewModelStore.m18705c().iterator();
            while (it.hasNext()) {
                AbstractC4086d1 abstractC4086d1M18704b = viewModelStore.m18704b(it.next());
                Intrinsics.m123812g(abstractC4086d1M18704b);
                C4123p.m18737a(abstractC4086d1M18704b, savedStateRegistry, owner.getLifecycle());
            }
            if (viewModelStore.m18705c().isEmpty()) {
                return;
            }
            savedStateRegistry.m247838i(a.class);
        }
    }

    /* compiled from: LegacySavedStateHandleController.kt */
    @Metadata(m122959d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"androidx/lifecycle/p$b", "Landroidx/lifecycle/u;", "Landroidx/lifecycle/x;", "source", "Landroidx/lifecycle/q$a;", "event", "", "onStateChanged", "(Landroidx/lifecycle/x;Landroidx/lifecycle/q$a;)V", "lifecycle-viewmodel-savedstate_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.lifecycle.p$b */
    public static final class b implements InterfaceC4139u {

        /* renamed from: d */
        public final /* synthetic */ AbstractC4126q f22581d;

        /* renamed from: e */
        public final /* synthetic */ C78942c f22582e;

        public b(AbstractC4126q abstractC4126q, C78942c c78942c) {
            this.f22581d = abstractC4126q;
            this.f22582e = c78942c;
        }

        @Override // androidx.view.InterfaceC4139u
        public void onStateChanged(@NotNull InterfaceC4149x source, @NotNull AbstractC4126q.a event) throws NoSuchMethodException, SecurityException {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(event, "event");
            if (event == AbstractC4126q.a.ON_START) {
                this.f22581d.mo18746d(this);
                this.f22582e.m247838i(a.class);
            }
        }
    }

    @JvmStatic
    /* renamed from: a */
    public static final void m18737a(@NotNull AbstractC4086d1 viewModel, @NotNull C78942c registry, @NotNull AbstractC4126q lifecycle) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        C4140u0 c4140u0 = (C4140u0) viewModel.getCloseable("androidx.lifecycle.savedstate.vm.tag");
        if (c4140u0 == null || c4140u0.getIsAttached()) {
            return;
        }
        c4140u0.m18783a(registry, lifecycle);
        f22580a.m18739c(registry, lifecycle);
    }

    @JvmStatic
    @NotNull
    /* renamed from: b */
    public static final C4140u0 m18738b(@NotNull C78942c registry, @NotNull AbstractC4126q lifecycle, String key, Bundle defaultArgs) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.m123812g(key);
        C4140u0 c4140u0 = new C4140u0(key, C4135s0.INSTANCE.m18779a(registry.m247832b(key), defaultArgs));
        c4140u0.m18783a(registry, lifecycle);
        f22580a.m18739c(registry, lifecycle);
        return c4140u0;
    }

    /* renamed from: c */
    public final void m18739c(C78942c registry, AbstractC4126q lifecycle) throws NoSuchMethodException, SecurityException {
        AbstractC4126q.b state = lifecycle.getState();
        if (state == AbstractC4126q.b.INITIALIZED || state.m18755b(AbstractC4126q.b.STARTED)) {
            registry.m247838i(a.class);
        } else {
            lifecycle.mo18743a(new b(lifecycle, registry));
        }
    }
}
