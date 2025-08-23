package androidx.view;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import androidx.view.C4095g1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import p695w7.C78942c;
import p695w7.InterfaceC78944e;

/* compiled from: SavedStateViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B%\b\u0017\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0003\u0010\u000bJ/\u0010\u0012\u001a\u00028\u0000\"\b\b\u0000\u0010\r*\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0016\u001a\u00028\u0000\"\b\b\u0000\u0010\r*\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0012\u001a\u00028\u0000\"\b\b\u0000\u0010\r*\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\fH\u0017¢\u0006\u0004\b\u001b\u0010\u001cR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001dR\u0014\u0010 \u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, m122960d2 = {"Landroidx/lifecycle/y0;", "Landroidx/lifecycle/g1$e;", "Landroidx/lifecycle/g1$c;", "<init>", "()V", "Landroid/app/Application;", "application", "Lw7/e;", "owner", "Landroid/os/Bundle;", "defaultArgs", "(Landroid/app/Application;Lw7/e;Landroid/os/Bundle;)V", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "Lw4/a;", "extras", "create", "(Ljava/lang/Class;Lw4/a;)Landroidx/lifecycle/d1;", "", Element.JSON_PROPERTY_KEY, "b", "(Ljava/lang/String;Ljava/lang/Class;)Landroidx/lifecycle/d1;", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/lifecycle/d1;)V", "Landroid/app/Application;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/lifecycle/g1$c;", "factory", "d", "Landroid/os/Bundle;", "Landroidx/lifecycle/q;", "e", "Landroidx/lifecycle/q;", "lifecycle", "Lw7/c;", PhoneLaunchActivity.TAG, "Lw7/c;", "savedStateRegistry", "lifecycle-viewmodel-savedstate_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.lifecycle.y0 */
/* loaded from: classes.dex */
public final class C4152y0 extends C4095g1.e implements C4095g1.c {

    /* renamed from: b, reason: from kotlin metadata */
    public Application application;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C4095g1.c factory;

    /* renamed from: d, reason: from kotlin metadata */
    public Bundle defaultArgs;

    /* renamed from: e, reason: from kotlin metadata */
    public AbstractC4126q lifecycle;

    /* renamed from: f, reason: from kotlin metadata */
    public C78942c savedStateRegistry;

    public C4152y0() {
        this.factory = new C4095g1.a();
    }

    @Override // androidx.view.C4095g1.e
    /* renamed from: a */
    public void mo18622a(@NotNull AbstractC4086d1 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (this.lifecycle != null) {
            C78942c c78942c = this.savedStateRegistry;
            Intrinsics.m123812g(c78942c);
            AbstractC4126q abstractC4126q = this.lifecycle;
            Intrinsics.m123812g(abstractC4126q);
            C4123p.m18737a(viewModel, c78942c, abstractC4126q);
        }
    }

    @NotNull
    /* renamed from: b */
    public final <T extends AbstractC4086d1> T m18798b(@NotNull String key, @NotNull Class<T> modelClass) {
        T t14;
        Application application;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        AbstractC4126q abstractC4126q = this.lifecycle;
        if (abstractC4126q == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = C4078b.class.isAssignableFrom(modelClass);
        Constructor constructorM18815c = (!zIsAssignableFrom || this.application == null) ? C4154z0.m18815c(modelClass, C4154z0.f22673b) : C4154z0.m18815c(modelClass, C4154z0.f22672a);
        if (constructorM18815c == null) {
            return this.application != null ? (T) this.factory.create(modelClass) : (T) C4095g1.d.INSTANCE.m18698a().create(modelClass);
        }
        C78942c c78942c = this.savedStateRegistry;
        Intrinsics.m123812g(c78942c);
        C4140u0 c4140u0M18738b = C4123p.m18738b(c78942c, abstractC4126q, key, this.defaultArgs);
        if (!zIsAssignableFrom || (application = this.application) == null) {
            t14 = (T) C4154z0.m18816d(modelClass, constructorM18815c, c4140u0M18738b.getHandle());
        } else {
            Intrinsics.m123812g(application);
            t14 = (T) C4154z0.m18816d(modelClass, constructorM18815c, application, c4140u0M18738b.getHandle());
        }
        t14.addCloseable("androidx.lifecycle.savedstate.vm.tag", c4140u0M18738b);
        return t14;
    }

    @Override // androidx.view.C4095g1.c
    @NotNull
    public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass, @NotNull AbstractC78835a extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        String str = (String) extras.mo247557a(C4095g1.d.VIEW_MODEL_KEY);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (extras.mo247557a(C4142v0.f22646a) == null || extras.mo247557a(C4142v0.f22647b) == null) {
            if (this.lifecycle != null) {
                return (T) m18798b(str, modelClass);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) extras.mo247557a(C4095g1.a.f22514e);
        boolean zIsAssignableFrom = C4078b.class.isAssignableFrom(modelClass);
        Constructor constructorM18815c = (!zIsAssignableFrom || application == null) ? C4154z0.m18815c(modelClass, C4154z0.f22673b) : C4154z0.m18815c(modelClass, C4154z0.f22672a);
        return constructorM18815c == null ? (T) this.factory.create(modelClass, extras) : (!zIsAssignableFrom || application == null) ? (T) C4154z0.m18816d(modelClass, constructorM18815c, C4142v0.m18787a(extras)) : (T) C4154z0.m18816d(modelClass, constructorM18815c, application, C4142v0.m18787a(extras));
    }

    @SuppressLint({"LambdaLast"})
    public C4152y0(Application application, @NotNull InterfaceC78944e owner, Bundle bundle) {
        C4095g1.a aVar;
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.savedStateRegistry = owner.getSavedStateRegistry();
        this.lifecycle = owner.getLifecycle();
        this.defaultArgs = bundle;
        this.application = application;
        if (application != null) {
            aVar = C4095g1.a.INSTANCE.m18694a(application);
        } else {
            aVar = new C4095g1.a();
        }
        this.factory = aVar;
    }

    @Override // androidx.view.C4095g1.c
    @NotNull
    public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName != null) {
            return (T) m18798b(canonicalName, modelClass);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
