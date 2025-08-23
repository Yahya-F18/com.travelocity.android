package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;

/* compiled from: PickerFragment.java */
/* renamed from: com.google.android.material.datepicker.p */
/* loaded from: classes10.dex */
public abstract class AbstractC18939p<S> extends Fragment {

    /* renamed from: d */
    public final LinkedHashSet<AbstractC18938o<S>> f62109d = new LinkedHashSet<>();

    /* renamed from: c */
    public boolean mo50735c(AbstractC18938o<S> abstractC18938o) {
        return this.f62109d.add(abstractC18938o);
    }

    public void clearOnSelectionChangedListeners() {
        this.f62109d.clear();
    }
}
