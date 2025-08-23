package androidx.view;

import androidx.view.C4095g1;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;

/* compiled from: HasDefaultViewModelProviderFactory.android.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, m122960d2 = {"Landroidx/lifecycle/o;", "", "Landroidx/lifecycle/g1$c;", "getDefaultViewModelProviderFactory", "()Landroidx/lifecycle/g1$c;", "defaultViewModelProviderFactory", "Lw4/a;", "getDefaultViewModelCreationExtras", "()Lw4/a;", "defaultViewModelCreationExtras", "lifecycle-viewmodel_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.lifecycle.o */
/* loaded from: classes.dex */
public interface InterfaceC4121o {
    @NotNull
    default AbstractC78835a getDefaultViewModelCreationExtras() {
        return AbstractC78835a.a.f323498b;
    }

    @NotNull
    C4095g1.c getDefaultViewModelProviderFactory();
}
