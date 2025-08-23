package com.p063eg.shareduicomponents.share.sheet.p067ui;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.p063eg.shareduicomponents.share.sheet.model.SocialShareModel;
import java.util.List;
import java.util.Map;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import s72.C68042r;
import s72.UISPrimePageIdentity;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: TrackSelectionBroadcastReceiver.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010\r\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\r\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006("}, m122960d2 = {"Lcom/eg/shareduicomponents/share/sheet/ui/TrackSelectionBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Intent;", CancelUrlParams.intent, "Lcom/eg/shareduicomponents/share/sheet/model/SocialShareModel;", "getSocialShareModel", "(Landroid/content/Intent;)Lcom/eg/shareduicomponents/share/sheet/model/SocialShareModel;", "Landroid/content/ComponentName;", "getExtraChosenComponent", "(Landroid/content/Intent;)Landroid/content/ComponentName;", "Ltz2/v;", "tracking", "", "packageName", "Lke/l;", "analytics", "Ls72/s;", CarConstants.KEY_PAGE_IDENTITY, "", "trackEventWithPageIdentity", "(Ltz2/v;Ljava/lang/String;Lke/l;Ls72/s;)V", "getAnalyticsWithPackageName", "(Lke/l;Ljava/lang/String;)Lke/l;", "urlAnalytics", "addPackageName", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "context", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Ltz2/w;", "Ltz2/w;", "getTracking", "()Ltz2/w;", "setTracking", "(Ltz2/w;)V", "Companion", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final class TrackSelectionBroadcastReceiver extends Hilt_TrackSelectionBroadcastReceiver {

    @NotNull
    public static final String SOCIAL_SHARE_MODEL_EXTRA = "SocialShareModel";
    public InterfaceC74591w tracking;
    public static final int $stable = 8;

    private final String addPackageName(String urlAnalytics, String packageName) {
        List listT1 = CollectionsKt.m123358t1(StringsKt.split$default(urlAnalytics, new String[]{TypeaheadConstants.DOT_VALUE}, false, 0, 6, null));
        if (listT1.size() > 1) {
            listT1.add(listT1.size() - 1, packageName);
        }
        return CollectionsKt.m123302E0(listT1, TypeaheadConstants.DOT_VALUE, null, null, 0, null, null, 62, null);
    }

    private final ClientSideAnalytics getAnalyticsWithPackageName(ClientSideAnalytics analytics, String packageName) {
        return new ClientSideAnalytics(analytics.getLinkName(), addPackageName(analytics.getReferrerId(), packageName), analytics.getEventType());
    }

    private final ComponentName getExtraChosenComponent(Intent intent) {
        return Build.VERSION.SDK_INT >= 33 ? (ComponentName) intent.getParcelableExtra("android.intent.extra.CHOSEN_COMPONENT", ComponentName.class) : (ComponentName) intent.getParcelableExtra("android.intent.extra.CHOSEN_COMPONENT");
    }

    private final SocialShareModel getSocialShareModel(Intent intent) {
        return Build.VERSION.SDK_INT >= 33 ? (SocialShareModel) intent.getParcelableExtra(SOCIAL_SHARE_MODEL_EXTRA, SocialShareModel.class) : (SocialShareModel) intent.getParcelableExtra(SOCIAL_SHARE_MODEL_EXTRA);
    }

    private final void trackEventWithPageIdentity(InterfaceC74590v tracking, String packageName, ClientSideAnalytics analytics, UISPrimePageIdentity pageIdentity) {
        Map<String, String> mapM123590j;
        if (pageIdentity == null || (mapM123590j = C68042r.m213546i(pageIdentity, "analytics.social_share_action_bottom_sheet")) == null) {
            mapM123590j = C41077t.m123590j();
        }
        String strAddPackageName = addPackageName(analytics.getReferrerId(), packageName);
        String linkName = analytics.getLinkName();
        vr0 eventType = analytics.getEventType();
        tracking.trackEvent(strAddPackageName, linkName, eventType != null ? eventType.name() : null, mapM123590j);
    }

    @NotNull
    public final InterfaceC74591w getTracking() {
        InterfaceC74591w interfaceC74591w = this.tracking;
        if (interfaceC74591w != null) {
            return interfaceC74591w;
        }
        Intrinsics.m123828w("tracking");
        return null;
    }

    @Override // com.p063eg.shareduicomponents.share.sheet.p067ui.Hilt_TrackSelectionBroadcastReceiver, android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
        ClientSideAnalytics onSuccessAnalytics;
        ClientSideAnalytics onClickAnalytics;
        ClientSideAnalytics onSuccessAnalytics2;
        ClientSideAnalytics onClickAnalytics2;
        UISPrimePageIdentity pageIdentity;
        super.onReceive(context, intent);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        SocialShareModel socialShareModel = getSocialShareModel(intent);
        ComponentName extraChosenComponent = getExtraChosenComponent(intent);
        if (extraChosenComponent != null) {
            String pageIdentifier = (socialShareModel == null || (pageIdentity = socialShareModel.getPageIdentity()) == null) ? null : pageIdentity.getPageIdentifier();
            if (pageIdentifier != null && !StringsKt.m130339n0(pageIdentifier)) {
                if (socialShareModel != null && (onClickAnalytics2 = socialShareModel.getOnClickAnalytics()) != null) {
                    InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a(getTracking());
                    String packageName = extraChosenComponent.getPackageName();
                    Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                    trackEventWithPageIdentity(interfaceC74590vM234673a, packageName, onClickAnalytics2, socialShareModel.getPageIdentity());
                }
                if (socialShareModel == null || (onSuccessAnalytics2 = socialShareModel.getOnSuccessAnalytics()) == null) {
                    return;
                }
                InterfaceC74590v interfaceC74590vM234673a2 = C74592x.m234673a(getTracking());
                String packageName2 = extraChosenComponent.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName2, "getPackageName(...)");
                trackEventWithPageIdentity(interfaceC74590vM234673a2, packageName2, onSuccessAnalytics2, socialShareModel.getPageIdentity());
                return;
            }
        }
        if (extraChosenComponent != null) {
            if (socialShareModel != null && (onClickAnalytics = socialShareModel.getOnClickAnalytics()) != null) {
                InterfaceC74590v interfaceC74590vM234673a3 = C74592x.m234673a(getTracking());
                String packageName3 = extraChosenComponent.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName3, "getPackageName(...)");
                C68042r.m213549l(interfaceC74590vM234673a3, getAnalyticsWithPackageName(onClickAnalytics, packageName3));
            }
            if (socialShareModel == null || (onSuccessAnalytics = socialShareModel.getOnSuccessAnalytics()) == null) {
                return;
            }
            InterfaceC74590v interfaceC74590vM234673a4 = C74592x.m234673a(getTracking());
            String packageName4 = extraChosenComponent.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName4, "getPackageName(...)");
            C68042r.m213549l(interfaceC74590vM234673a4, getAnalyticsWithPackageName(onSuccessAnalytics, packageName4));
        }
    }

    public final void setTracking(@NotNull InterfaceC74591w interfaceC74591w) {
        Intrinsics.checkNotNullParameter(interfaceC74591w, "<set-?>");
        this.tracking = interfaceC74591w;
    }
}
