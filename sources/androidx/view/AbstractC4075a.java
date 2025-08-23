package androidx.view;

import android.os.Bundle;
import androidx.view.C4095g1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import p695w7.C78942c;
import p695w7.InterfaceC78944e;

/* compiled from: AbstractSavedStateViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u000f\u001a\u00028\u0000\"\b\b\u0000\u0010\n*\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0013\u001a\u00028\u0000\"\b\b\u0000\u0010\n*\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0013\u001a\u00028\u0000\"\b\b\u0000\u0010\n*\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0015J7\u0010\u0018\u001a\u00028\u0000\"\b\b\u0000\u0010\n*\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u0017\u001a\u00020\u0016H$¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\tH\u0017¢\u0006\u0004\b\u001c\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\"R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Landroidx/lifecycle/a;", "Landroidx/lifecycle/g1$e;", "Landroidx/lifecycle/g1$c;", "Lw7/e;", "owner", "Landroid/os/Bundle;", "defaultArgs", "<init>", "(Lw7/e;Landroid/os/Bundle;)V", "Landroidx/lifecycle/d1;", "T", "", Element.JSON_PROPERTY_KEY, "Ljava/lang/Class;", "modelClass", "b", "(Ljava/lang/String;Ljava/lang/Class;)Landroidx/lifecycle/d1;", "Lw4/a;", "extras", "create", "(Ljava/lang/Class;Lw4/a;)Landroidx/lifecycle/d1;", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "Landroidx/lifecycle/s0;", "handle", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/s0;)Landroidx/lifecycle/d1;", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/lifecycle/d1;)V", "Lw7/c;", "Lw7/c;", "savedStateRegistry", "Landroidx/lifecycle/q;", "Landroidx/lifecycle/q;", "lifecycle", "d", "Landroid/os/Bundle;", "lifecycle-viewmodel-savedstate_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.lifecycle.a */
/* loaded from: classes.dex */
public abstract class AbstractC4075a extends C4095g1.e implements C4095g1.c {

    /* renamed from: b, reason: from kotlin metadata */
    public C78942c savedStateRegistry;

    /* renamed from: c, reason: from kotlin metadata */
    public AbstractC4126q lifecycle;

    /* renamed from: d, reason: from kotlin metadata */
    public Bundle defaultArgs;

    public AbstractC4075a(@NotNull InterfaceC78944e owner, Bundle bundle) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.savedStateRegistry = owner.getSavedStateRegistry();
        this.lifecycle = owner.getLifecycle();
        this.defaultArgs = bundle;
    }

    /* renamed from: b */
    private final <T extends AbstractC4086d1> T m18621b(String key, Class<T> modelClass) {
        C78942c c78942c = this.savedStateRegistry;
        Intrinsics.m123812g(c78942c);
        AbstractC4126q abstractC4126q = this.lifecycle;
        Intrinsics.m123812g(abstractC4126q);
        C4140u0 c4140u0M18738b = C4123p.m18738b(c78942c, abstractC4126q, key, this.defaultArgs);
        T t14 = (T) mo18623c(key, modelClass, c4140u0M18738b.getHandle());
        t14.addCloseable("androidx.lifecycle.savedstate.vm.tag", c4140u0M18738b);
        return t14;
    }

    @Override // androidx.view.C4095g1.e
    /* renamed from: a */
    public void mo18622a(@NotNull AbstractC4086d1 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        C78942c c78942c = this.savedStateRegistry;
        if (c78942c != null) {
            Intrinsics.m123812g(c78942c);
            AbstractC4126q abstractC4126q = this.lifecycle;
            Intrinsics.m123812g(abstractC4126q);
            C4123p.m18737a(viewModel, c78942c, abstractC4126q);
        }
    }

    @NotNull
    /* renamed from: c */
    public abstract <T extends AbstractC4086d1> T mo18623c(@NotNull String key, @NotNull Class<T> modelClass, @NotNull C4135s0 handle);

    @Override // androidx.view.C4095g1.c
    @NotNull
    public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass, @NotNull AbstractC78835a extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        String str = (String) extras.mo247557a(C4095g1.d.VIEW_MODEL_KEY);
        if (str != null) {
            return this.savedStateRegistry != null ? (T) m18621b(str, modelClass) : (T) mo18623c(str, modelClass, C4142v0.m18787a(extras));
        }
        throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
    }

    @Override // androidx.view.C4095g1.c
    @NotNull
    public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName != null) {
            if (this.lifecycle != null) {
                return (T) m18621b(canonicalName, modelClass);
            }
            throw new UnsupportedOperationException("AbstractSavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
