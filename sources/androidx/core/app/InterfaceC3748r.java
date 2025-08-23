package androidx.core.app;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p397l3.InterfaceC42819b;

/* compiled from: OnMultiWindowModeChangedProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\b\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\b\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, m122960d2 = {"Landroidx/core/app/r;", "", "Ll3/b;", "Landroidx/core/app/j;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "addOnMultiWindowModeChangedListener", "(Ll3/b;)V", "removeOnMultiWindowModeChangedListener", "core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.core.app.r */
/* loaded from: classes.dex */
public interface InterfaceC3748r {
    void addOnMultiWindowModeChangedListener(@NotNull InterfaceC42819b<C3740j> listener);

    void removeOnMultiWindowModeChangedListener(@NotNull InterfaceC42819b<C3740j> listener);
}
