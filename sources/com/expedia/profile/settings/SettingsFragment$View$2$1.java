package com.expedia.profile.settings;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: SettingsFragment.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public /* synthetic */ class SettingsFragment$View$2$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public SettingsFragment$View$2$1(Object obj) {
        super(1, obj, SettingsFragmentViewModel.class, "themeSelection", "themeSelection(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(int i14) {
        ((SettingsFragmentViewModel) this.receiver).themeSelection(i14);
    }
}
