package com.expedia.bookings.androidcommon.viewmodel;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.view.ComponentActivity;
import androidx.view.InterfaceC4101i1;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import xt3.InterfaceC83974a;

/* compiled from: ViewModelFactoryImpl.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J+\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H&¢\u0006\u0004\b\u0007\u0010\u000bJ+\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\n\u001a\u00020\f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H&¢\u0006\u0004\b\u0007\u0010\rJ+\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H&¢\u0006\u0004\b\u0007\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "", "T", "Landroidx/fragment/app/Fragment;", "fragment", "Lxt3/a;", "provider", "newViewModel", "(Landroidx/fragment/app/Fragment;Lxt3/a;)Ljava/lang/Object;", "Landroidx/fragment/app/FragmentActivity;", "activity", "(Landroidx/fragment/app/FragmentActivity;Lxt3/a;)Ljava/lang/Object;", "Landroidx/activity/ComponentActivity;", "(Landroidx/activity/ComponentActivity;Lxt3/a;)Ljava/lang/Object;", "Landroidx/lifecycle/i1;", "activityStoreOwner", "(Landroidx/lifecycle/i1;Lxt3/a;)Ljava/lang/Object;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface ViewModelFactory {
    <T> T newViewModel(@NotNull ComponentActivity activity, @NotNull InterfaceC83974a<T> provider);

    <T> T newViewModel(@NotNull Fragment fragment, @NotNull InterfaceC83974a<T> provider);

    <T> T newViewModel(@NotNull FragmentActivity activity, @NotNull InterfaceC83974a<T> provider);

    <T> T newViewModel(@NotNull InterfaceC4101i1 activityStoreOwner, @NotNull InterfaceC83974a<T> provider);
}
