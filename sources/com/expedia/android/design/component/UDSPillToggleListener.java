package com.expedia.android.design.component;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSPillToggleListener.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u0016\u0010\u0006\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bH&J\b\u0010\t\u001a\u00020\u0003H&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSPillToggleListener;", "", "onSelect", "", "onUnselect", "performClick", "setManualToggleCallback", "callback", "Lkotlin/Function0;", "toggleManually", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface UDSPillToggleListener {
    void onSelect();

    void onUnselect();

    void performClick();

    void setManualToggleCallback(@NotNull Function0<Unit> callback);

    void toggleManually();
}
