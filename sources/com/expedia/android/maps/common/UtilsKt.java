package com.expedia.android.maps.common;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.C9764R;
import com.expedia.android.maps.api.MapIdentifiable;
import com.expedia.android.maps.databinding.PopupHolderBinding;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Utils.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a(\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0000¨\u0006\n"}, m122960d2 = {"generatePopupBitmap", "Landroid/graphics/Bitmap;", "context", "Landroid/content/Context;", "popup", "Landroid/view/View;", "position", "Lcom/expedia/android/maps/api/MapIdentifiable$PopupPosition;", "offset", "", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UtilsKt {

    /* compiled from: Utils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MapIdentifiable.PopupPosition.values().length];
            try {
                iArr[MapIdentifiable.PopupPosition.ABOVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MapIdentifiable.PopupPosition.BELOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final Bitmap generatePopupBitmap(@NotNull Context context, @NotNull View popup, @NotNull MapIdentifiable.PopupPosition position, int i14) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(popup, "popup");
        Intrinsics.checkNotNullParameter(position, "position");
        View viewInflate = LayoutInflater.from(context).inflate(C9764R.layout.popup_holder, (ViewGroup) null, false);
        PopupHolderBinding popupHolderBindingBind = PopupHolderBinding.bind(viewInflate);
        popupHolderBindingBind.popupHost.addView(popup);
        int i15 = WhenMappings.$EnumSwitchMapping$0[position.ordinal()];
        if (i15 == 1) {
            popupHolderBindingBind.popupWrapper.setPadding(0, 0, 0, i14);
        } else {
            if (i15 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            popupHolderBindingBind.popupWrapper.setPadding(0, i14, 0, 0);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        viewInflate.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(viewInflate.getMeasuredWidth(), viewInflate.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        viewInflate.layout(0, 0, viewInflate.getMeasuredWidth(), viewInflate.getMeasuredHeight());
        viewInflate.draw(canvas);
        return bitmapCreateBitmap;
    }
}
