package com.expedia.bookings.androidcommon.cleanlinessPractices.dagger;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.expedia.bookings.androidcommon.cleanlinessPractices.CleanlinessAndSafetyActivityVM;
import com.expedia.bookings.androidcommon.cleanlinessPractices.CleanlinessAndSafetyActivityVMImpl;
import com.expedia.bookings.androidcommon.cleanlinessPractices.recyclerview.CleanlinessAndSafetyAdapter;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.utils.inflater.EGLayoutInflater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xt3.InterfaceC83974a;

/* compiled from: CleanlinessAndSafetyModule.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0013\u001a\u00020\u00122\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/cleanlinessPractices/dagger/CleanlinessAndSafetyModule;", "", "<init>", "()V", "Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;", "layoutInflater", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "namedDrawableFinder", "Lcom/expedia/bookings/androidcommon/cleanlinessPractices/recyclerview/CleanlinessAndSafetyAdapter;", "provideCleanlinessAndSafetyAdapter", "(Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;)Lcom/expedia/bookings/androidcommon/cleanlinessPractices/recyclerview/CleanlinessAndSafetyAdapter;", "Lxt3/a;", "Lcom/expedia/bookings/androidcommon/cleanlinessPractices/CleanlinessAndSafetyActivityVMImpl;", "viewModelProvider", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "factory", "Landroidx/appcompat/app/AppCompatActivity;", "appCompatActivity", "Lcom/expedia/bookings/androidcommon/cleanlinessPractices/CleanlinessAndSafetyActivityVM;", "provideCleanlinessAndSafetyViewModel", "(Lxt3/a;Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;Landroidx/appcompat/app/AppCompatActivity;)Lcom/expedia/bookings/androidcommon/cleanlinessPractices/CleanlinessAndSafetyActivityVM;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CleanlinessAndSafetyModule {
    public static final int $stable = 0;

    @CleanlinessAndSafetyScope
    @NotNull
    public final CleanlinessAndSafetyAdapter provideCleanlinessAndSafetyAdapter(@NotNull EGLayoutInflater layoutInflater, @NotNull NamedDrawableFinder namedDrawableFinder) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "namedDrawableFinder");
        return new CleanlinessAndSafetyAdapter(layoutInflater, namedDrawableFinder);
    }

    @CleanlinessAndSafetyScope
    @NotNull
    public final CleanlinessAndSafetyActivityVM provideCleanlinessAndSafetyViewModel(@NotNull InterfaceC83974a<CleanlinessAndSafetyActivityVMImpl> viewModelProvider, @NotNull ViewModelFactory factory, @NotNull AppCompatActivity appCompatActivity) {
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(appCompatActivity, "appCompatActivity");
        return (CleanlinessAndSafetyActivityVM) factory.newViewModel((FragmentActivity) appCompatActivity, (InterfaceC83974a) viewModelProvider);
    }
}
