package com.expedia.p125lx.infosite.map.view;

import android.content.Context;
import android.util.AttributeSet;
import com.expedia.bookings.androidcommon.map.BaseMapLiteWidget;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXMapLiteWidget.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, m122960d2 = {"Lcom/expedia/lx/infosite/map/view/LXMapLiteWidget;", "Lcom/expedia/bookings/androidcommon/map/BaseMapLiteWidget;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "showMiniMapToolBar", "", "getZoomLevel", "", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LXMapLiteWidget extends BaseMapLiteWidget {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LXMapLiteWidget(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        inflateAndInitialize();
    }

    @Override // com.expedia.bookings.androidcommon.map.BaseMapLiteWidget
    public float getZoomLevel() {
        return 15.0f;
    }

    @Override // com.expedia.bookings.androidcommon.map.BaseMapLiteWidget
    public boolean showMiniMapToolBar() {
        return false;
    }
}
