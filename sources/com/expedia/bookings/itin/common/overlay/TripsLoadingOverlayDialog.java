package com.expedia.bookings.itin.common.overlay;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.dialog.DimDialogFragment;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsLoadingOverlayDialog.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u001a\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001e\u001a\u00020\u001cH\u0016J\u0010\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001aH\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/overlay/TripsLoadingOverlayDialog;", "Lcom/expedia/bookings/androidcommon/dialog/DimDialogFragment;", "<init>", "()V", "loadingText", "", "getLoadingText", "()Ljava/lang/String;", "setLoadingText", "(Ljava/lang/String;)V", "dismissOnRecreateKey", "dismissOnRecreate", "", "loadingTextView", "Lcom/eg/android/ui/components/TextView;", "getLoadingTextView", "()Lcom/eg/android/ui/components/TextView;", "loadingTextView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onResume", "onSaveInstanceState", "outState", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripsLoadingOverlayDialog extends DimDialogFragment {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(TripsLoadingOverlayDialog.class, "loadingTextView", "getLoadingTextView()Lcom/eg/android/ui/components/TextView;", 0))};
    public static final int $stable = 8;
    private boolean dismissOnRecreate;
    private String loadingText;

    @NotNull
    private final String dismissOnRecreateKey = "dismissOnRecreateKey";

    /* renamed from: loadingTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty loadingTextView = KotterKnifeKt.bindView((DialogInterfaceOnCancelListenerC4017l) this, C9867R.id.trips_loading_overlay_text);

    private final TextView getLoadingTextView() {
        return (TextView) this.loadingTextView.getValue(this, $$delegatedProperties[0]);
    }

    public final String getLoadingText() {
        return this.loadingText;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(C9867R.layout.trips_loading_overlay, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.dismissOnRecreate) {
            this.dismissOnRecreate = false;
            dismissAllowingStateLoss();
        } else {
            getLoadingTextView().sendAccessibilityEvent(8);
            getLoadingTextView().requestFocus();
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean(this.dismissOnRecreateKey, true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.dismissOnRecreate = savedInstanceState != null ? savedInstanceState.getBoolean(this.dismissOnRecreateKey) : false;
        String str = this.loadingText;
        if (str != null) {
            TextViewExtensionsKt.setTextAndVisibility(getLoadingTextView(), str);
        }
    }

    public final void setLoadingText(String str) {
        this.loadingText = str;
    }
}
