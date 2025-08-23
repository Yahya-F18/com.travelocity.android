package com.expedia.p125lx.infosite.map.egmaps;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.PopupFactory;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.common.Constants;
import com.p063eg.android.p064ui.components.TextView;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXPopupFactory.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\r¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/lx/infosite/map/egmaps/LXPopupFactory;", "Lcom/expedia/android/maps/api/PopupFactory;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "activityLocationAddress", "", "getActivityLocationAddress", "()Ljava/lang/String;", "setActivityLocationAddress", "(Ljava/lang/String;)V", "meetingLocationAddress", "", "Lcom/expedia/android/maps/api/EGLatLng;", "getMeetingLocationAddress", "()Ljava/util/Map;", "generatePopup", "Landroid/view/View;", "mapFeature", "Lcom/expedia/android/maps/api/MapFeature;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LXPopupFactory implements PopupFactory {
    public static final int $stable = 8;

    @NotNull
    private String activityLocationAddress;

    @NotNull
    private final Context context;

    @NotNull
    private final Map<EGLatLng, String> meetingLocationAddress;

    public LXPopupFactory(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.activityLocationAddress = "";
        this.meetingLocationAddress = new HashMap();
    }

    @Override // com.expedia.android.maps.api.PopupFactory
    @NotNull
    public View generatePopup(@NotNull MapFeature mapFeature) {
        Intrinsics.checkNotNullParameter(mapFeature, "mapFeature");
        View viewInflate = View.inflate(this.context, C16007R.layout.lx_map_info_window, null);
        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewInflate;
        TextView textView = (TextView) linearLayout.findViewById(C16007R.id.lx_info_window_title);
        TextView textView2 = (TextView) linearLayout.findViewById(C16007R.id.lx_info_window_subtitle);
        if (mapFeature.getQualifiers().contains(Constants.ACTIVITY_LOCATION)) {
            textView.setText(Constants.ACTIVITY_LOCATION);
            textView2.setText(this.activityLocationAddress);
            return linearLayout;
        }
        textView.setText(Constants.MEETING_LOCATION);
        String str = this.meetingLocationAddress.get(mapFeature.getLatLng());
        if (str == null) {
            str = "";
        }
        textView2.setText(str);
        return linearLayout;
    }

    @NotNull
    public final String getActivityLocationAddress() {
        return this.activityLocationAddress;
    }

    @NotNull
    public final Map<EGLatLng, String> getMeetingLocationAddress() {
        return this.meetingLocationAddress;
    }

    public final void setActivityLocationAddress(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.activityLocationAddress = str;
    }
}
