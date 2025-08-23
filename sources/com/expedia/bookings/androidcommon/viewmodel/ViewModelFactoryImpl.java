package com.expedia.bookings.androidcommon.viewmodel;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import androidx.view.ComponentActivity;
import androidx.view.InterfaceC4101i1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import xt3.InterfaceC83974a;

/* compiled from: ViewModelFactoryImpl.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ+\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\t\u0010\rJ+\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\f\u001a\u00020\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\t\u0010\u000fJ+\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\t\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactoryImpl;", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "<init>", "()V", "T", "Landroidx/fragment/app/Fragment;", "fragment", "Lxt3/a;", "provider", "newViewModel", "(Landroidx/fragment/app/Fragment;Lxt3/a;)Ljava/lang/Object;", "Landroidx/fragment/app/FragmentActivity;", "activity", "(Landroidx/fragment/app/FragmentActivity;Lxt3/a;)Ljava/lang/Object;", "Landroidx/activity/ComponentActivity;", "(Landroidx/activity/ComponentActivity;Lxt3/a;)Ljava/lang/Object;", "Landroidx/lifecycle/i1;", "activityStoreOwner", "(Landroidx/lifecycle/i1;Lxt3/a;)Ljava/lang/Object;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ViewModelFactoryImpl implements ViewModelFactory {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory
    public <T> T newViewModel(@NotNull Fragment fragment, @NotNull final InterfaceC83974a<T> provider) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(provider, "provider");
        return (T) new C4095g1(fragment, new C4095g1.c() { // from class: com.expedia.bookings.androidcommon.viewmodel.ViewModelFactoryImpl.newViewModel.1
            @Override // androidx.view.C4095g1.c
            @NotNull
            public /* bridge */ /* synthetic */ AbstractC4086d1 create(@NotNull Class cls, @NotNull AbstractC78835a abstractC78835a) {
                return super.create(cls, abstractC78835a);
            }

            @Override // androidx.view.C4095g1.c
            @NotNull
            public /* bridge */ /* synthetic */ AbstractC4086d1 create(@NotNull KClass kClass, @NotNull AbstractC78835a abstractC78835a) {
                return super.create(kClass, abstractC78835a);
            }

            @Override // androidx.view.C4095g1.c
            public <V extends AbstractC4086d1> V create(Class<V> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                Object obj = provider.get();
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type V of com.expedia.bookings.androidcommon.viewmodel.ViewModelFactoryImpl.newViewModel.<no name provided>.create");
                return (V) obj;
            }
        }).m18687a(AbstractC4086d1.class);
    }

    @Override // com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory
    public <T> T newViewModel(@NotNull FragmentActivity activity, @NotNull final InterfaceC83974a<T> provider) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(provider, "provider");
        return (T) new C4095g1(activity, new C4095g1.c() { // from class: com.expedia.bookings.androidcommon.viewmodel.ViewModelFactoryImpl.newViewModel.2
            @Override // androidx.view.C4095g1.c
            @NotNull
            public /* bridge */ /* synthetic */ AbstractC4086d1 create(@NotNull Class cls, @NotNull AbstractC78835a abstractC78835a) {
                return super.create(cls, abstractC78835a);
            }

            @Override // androidx.view.C4095g1.c
            @NotNull
            public /* bridge */ /* synthetic */ AbstractC4086d1 create(@NotNull KClass kClass, @NotNull AbstractC78835a abstractC78835a) {
                return super.create(kClass, abstractC78835a);
            }

            @Override // androidx.view.C4095g1.c
            public <V extends AbstractC4086d1> V create(Class<V> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                Object obj = provider.get();
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type V of com.expedia.bookings.androidcommon.viewmodel.ViewModelFactoryImpl.newViewModel.<no name provided>.create");
                return (V) obj;
            }
        }).m18687a(AbstractC4086d1.class);
    }

    @Override // com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory
    public <T> T newViewModel(@NotNull ComponentActivity activity, @NotNull final InterfaceC83974a<T> provider) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(provider, "provider");
        return (T) new C4095g1(activity, new C4095g1.c() { // from class: com.expedia.bookings.androidcommon.viewmodel.ViewModelFactoryImpl.newViewModel.3
            @Override // androidx.view.C4095g1.c
            @NotNull
            public /* bridge */ /* synthetic */ AbstractC4086d1 create(@NotNull Class cls, @NotNull AbstractC78835a abstractC78835a) {
                return super.create(cls, abstractC78835a);
            }

            @Override // androidx.view.C4095g1.c
            @NotNull
            public /* bridge */ /* synthetic */ AbstractC4086d1 create(@NotNull KClass kClass, @NotNull AbstractC78835a abstractC78835a) {
                return super.create(kClass, abstractC78835a);
            }

            @Override // androidx.view.C4095g1.c
            public <V extends AbstractC4086d1> V create(Class<V> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                Object obj = provider.get();
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type V of com.expedia.bookings.androidcommon.viewmodel.ViewModelFactoryImpl.newViewModel.<no name provided>.create");
                return (V) obj;
            }
        }).m18687a(AbstractC4086d1.class);
    }

    @Override // com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory
    public <T> T newViewModel(@NotNull InterfaceC4101i1 activityStoreOwner, @NotNull final InterfaceC83974a<T> provider) {
        Intrinsics.checkNotNullParameter(activityStoreOwner, "activityStoreOwner");
        Intrinsics.checkNotNullParameter(provider, "provider");
        return (T) new C4095g1(activityStoreOwner, new C4095g1.c() { // from class: com.expedia.bookings.androidcommon.viewmodel.ViewModelFactoryImpl.newViewModel.4
            @Override // androidx.view.C4095g1.c
            @NotNull
            public /* bridge */ /* synthetic */ AbstractC4086d1 create(@NotNull Class cls, @NotNull AbstractC78835a abstractC78835a) {
                return super.create(cls, abstractC78835a);
            }

            @Override // androidx.view.C4095g1.c
            @NotNull
            public /* bridge */ /* synthetic */ AbstractC4086d1 create(@NotNull KClass kClass, @NotNull AbstractC78835a abstractC78835a) {
                return super.create(kClass, abstractC78835a);
            }

            @Override // androidx.view.C4095g1.c
            public <V extends AbstractC4086d1> V create(Class<V> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                Object obj = provider.get();
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type V of com.expedia.bookings.androidcommon.viewmodel.ViewModelFactoryImpl.newViewModel.<no name provided>.create");
                return (V) obj;
            }
        }).m18687a(AbstractC4086d1.class);
    }
}
