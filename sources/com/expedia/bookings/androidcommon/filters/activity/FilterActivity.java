package com.expedia.bookings.androidcommon.filters.activity;

import android.os.Bundle;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.SelectedOptionDetails;
import com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: FilterActivity.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000b\u0010\u0003R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/activity/FilterActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "", "setup", "setActivityResult", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterViewModel;", "viewModel", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterViewModel;", "getViewModel", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterViewModel;", "setViewModel", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterViewModel;)V", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterSharedUIViewModel;", "sharedUIViewModel", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterSharedUIViewModel;", "getSharedUIViewModel", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterSharedUIViewModel;", "setSharedUIViewModel", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterSharedUIViewModel;)V", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class FilterActivity extends AbstractAppCompatActivity {
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable = new C83961b();
    public SortAndFilterSharedUIViewModel sharedUIViewModel;
    public FilterViewModel viewModel;

    /* JADX INFO: Access modifiers changed from: private */
    public final void setActivityResult() {
        setResult(-1);
        finish();
    }

    private final void setup() {
        InterfaceC83962c interfaceC83962cSubscribe;
        InterfaceC83962c interfaceC83962cSubscribe2 = getViewModel().getFiltersApplied().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.activity.FilterActivity.setup.1
            @Override // zs3.InterfaceC88517g
            public final void accept(List<SelectedOptionDetails> list) {
                FilterActivity.this.setActivityResult();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.compositeDisposable);
        C78332b<Unit> doneClicked = getSharedUIViewModel().getDoneClicked();
        if (doneClicked == null || (interfaceC83962cSubscribe = doneClicked.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.activity.FilterActivity.setup.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                FilterActivity.this.setActivityResult();
            }
        })) == null) {
            return;
        }
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    @NotNull
    public final SortAndFilterSharedUIViewModel getSharedUIViewModel() {
        SortAndFilterSharedUIViewModel sortAndFilterSharedUIViewModel = this.sharedUIViewModel;
        if (sortAndFilterSharedUIViewModel != null) {
            return sortAndFilterSharedUIViewModel;
        }
        Intrinsics.m123828w("sharedUIViewModel");
        return null;
    }

    @NotNull
    public final FilterViewModel getViewModel() {
        FilterViewModel filterViewModel = this.viewModel;
        if (filterViewModel != null) {
            return filterViewModel;
        }
        Intrinsics.m123828w("viewModel");
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C10001R.layout.filter_fragment);
        setup();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.compositeDisposable.dispose();
        super.onDestroy();
    }

    public final void setSharedUIViewModel(@NotNull SortAndFilterSharedUIViewModel sortAndFilterSharedUIViewModel) {
        Intrinsics.checkNotNullParameter(sortAndFilterSharedUIViewModel, "<set-?>");
        this.sharedUIViewModel = sortAndFilterSharedUIViewModel;
    }

    public final void setViewModel(@NotNull FilterViewModel filterViewModel) {
        Intrinsics.checkNotNullParameter(filterViewModel, "<set-?>");
        this.viewModel = filterViewModel;
    }
}
