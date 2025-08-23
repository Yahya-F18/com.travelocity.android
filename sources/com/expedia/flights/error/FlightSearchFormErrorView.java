package com.expedia.flights.error;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AnimationUtils;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSErrorSummary;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.flights.C14424R;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightSearchFormErrorView.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0011R\u001b\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\t¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000e\u001a\n \n*\u0004\u0018\u00010\t0\t¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000f\u0010\f¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/flights/error/FlightSearchFormErrorView;", "Lcom/expedia/android/design/component/UDSErrorSummary;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "errorHeading", "Lcom/eg/android/ui/components/TextView;", "kotlin.jvm.PlatformType", "getErrorHeading", "()Lcom/eg/android/ui/components/TextView;", "Lcom/eg/android/ui/components/TextView;", "errorBody", "getErrorBody", "showErrorView", "", "isMultipleValidationErrors", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/view/View$OnClickListener;", "hideErrorView", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightSearchFormErrorView extends UDSErrorSummary {
    public static final int $stable = 8;
    private final TextView errorBody;
    private final TextView errorHeading;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightSearchFormErrorView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.errorHeading = (TextView) findViewById(C9671R.id.error_summary_heading);
        TextView textView = (TextView) findViewById(C9671R.id.error_summary_body);
        this.errorBody = textView;
        textView.setPaintFlags(textView.getPaintFlags() | 8);
    }

    public final TextView getErrorBody() {
        return this.errorBody;
    }

    public final TextView getErrorHeading() {
        return this.errorHeading;
    }

    public final void hideErrorView() {
        setVisibility(8);
    }

    public final void showErrorView(boolean isMultipleValidationErrors, @NotNull View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (isMultipleValidationErrors) {
            this.errorHeading.setText(getContext().getResources().getString(C14424R.string.fix_error_to_continue_plural));
            this.errorBody.setText(getContext().getResources().getString(C14424R.string.go_to_errors));
        } else {
            this.errorHeading.setText(getContext().getResources().getString(C14424R.string.fix_error_to_continue_singular));
            this.errorBody.setText(getContext().getResources().getString(C14424R.string.go_to_error));
        }
        if (getVisibility() == 8) {
            startAnimation(AnimationUtils.loadAnimation(getContext(), C10001R.anim.shake));
            setVisibility(0);
        }
        this.errorBody.setOnClickListener(listener);
    }
}
