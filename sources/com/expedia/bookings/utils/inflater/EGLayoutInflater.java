package com.expedia.bookings.utils.inflater;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGLayoutInflater.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH&J,\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH&J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;", "", "inflate", "Landroid/view/View;", "resId", "", LocalState.JSON_PROPERTY_PARENT, "Landroid/view/ViewGroup;", "attachToRoot", "", "context", "Landroid/content/Context;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface EGLayoutInflater {

    /* compiled from: EGLayoutInflater.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ View inflate$default(EGLayoutInflater eGLayoutInflater, int i14, ViewGroup viewGroup, boolean z14, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: inflate");
            }
            if ((i15 & 4) != 0) {
                z14 = false;
            }
            return eGLayoutInflater.inflate(i14, viewGroup, z14);
        }
    }

    @NotNull
    View inflate(int resId, @NotNull ViewGroup parent, boolean attachToRoot);

    @NotNull
    View inflate(@NotNull Context context, int resId, ViewGroup parent);

    @NotNull
    View inflate(@NotNull Context context, int resId, ViewGroup parent, boolean attachToRoot);
}
