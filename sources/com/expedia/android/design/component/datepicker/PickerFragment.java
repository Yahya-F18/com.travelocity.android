package com.expedia.android.design.component.datepicker;

import androidx.fragment.app.Fragment;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PickerFragment.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0016\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016J\u0016\u0010\u0010\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0016J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012R \u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u0006X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR \u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b0\u0006X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/android/design/component/datepicker/PickerFragment;", "S", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "onSelectionChangedListeners", "Ljava/util/LinkedHashSet;", "Lcom/expedia/android/design/component/datepicker/OnSelectionChangedListener;", "getOnSelectionChangedListeners", "()Ljava/util/LinkedHashSet;", "onInvalidSelectionListeners", "Lcom/expedia/android/design/component/datepicker/OnInvalidSelectionListener;", "getOnInvalidSelectionListeners", "addOnSelectionChangedListener", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "addOnInvalidSelectionListener", "clearOnSelectionChangedListeners", "", "clearOnInvalidSelectionListeners", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class PickerFragment<S> extends Fragment {

    @NotNull
    private final LinkedHashSet<OnSelectionChangedListener<S>> onSelectionChangedListeners = new LinkedHashSet<>();

    @NotNull
    private final LinkedHashSet<OnInvalidSelectionListener<S>> onInvalidSelectionListeners = new LinkedHashSet<>();

    public boolean addOnInvalidSelectionListener(@NotNull OnInvalidSelectionListener<S> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return this.onInvalidSelectionListeners.add(listener);
    }

    public boolean addOnSelectionChangedListener(@NotNull OnSelectionChangedListener<S> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return this.onSelectionChangedListeners.add(listener);
    }

    public final void clearOnInvalidSelectionListeners() {
        this.onInvalidSelectionListeners.clear();
    }

    public final void clearOnSelectionChangedListeners() {
        this.onSelectionChangedListeners.clear();
    }

    @NotNull
    public final LinkedHashSet<OnInvalidSelectionListener<S>> getOnInvalidSelectionListeners() {
        return this.onInvalidSelectionListeners;
    }

    @NotNull
    public final LinkedHashSet<OnSelectionChangedListener<S>> getOnSelectionChangedListeners() {
        return this.onSelectionChangedListeners;
    }
}
