package zx1;

import by1.DealsTrackingToggleData;
import by1.EnumC7207d;
import by1.ToggleOverlay;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsToast;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClickStreamEventFragment;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.xc0;
import p415lq.UIGraphicFragment;
import wx1.DealsClickStreamEvent;
import x30.DealsClickstreamAnalytics;
import x30.DealsTrackingView;
import x30.InsightsStandardToggle;

/* compiled from: DealsTrackingToggleResponseExt.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lx30/g;", "Lby1/c;", "b", "(Lx30/g;)Lby1/c;", "Lby1/d;", "toggleActionId", "Lby1/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx30/g;Lby1/d;)Lby1/e;", "deal-discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zx1.c */
/* loaded from: classes18.dex */
public final class C88892c {
    /* JADX WARN: Removed duplicated region for block: B:31:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d8  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final by1.ToggleOverlay m279384a(x30.DealsTrackingView r20, by1.EnumC7207d r21) {
        /*
            Method dump skipped, instructions count: 570
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zx1.C88892c.m279384a(x30.g, by1.d):by1.e");
    }

    /* renamed from: b */
    public static final DealsTrackingToggleData m279385b(DealsTrackingView dealsTrackingView) {
        DealsTrackingView.Toast toast;
        EgdsToast egdsToast;
        InsightsStandardToggle.OnDealsToggleActionData onDealsToggleActionData;
        DealsTrackingView.InsightsToggle insightsToggle;
        DealsTrackingView.Graphic graphic;
        List listM123527n = null;
        UIGraphicFragment uIGraphicFragment = (dealsTrackingView == null || (graphic = dealsTrackingView.getGraphic()) == null) ? null : graphic.getUIGraphicFragment();
        InsightsStandardToggle insightsStandardToggle = (dealsTrackingView == null || (insightsToggle = dealsTrackingView.getInsightsToggle()) == null) ? null : insightsToggle.getInsightsStandardToggle();
        if (insightsStandardToggle == null) {
            return null;
        }
        InsightsStandardToggle.Toggle toggle = insightsStandardToggle.getToggle();
        xc0 errorStateId = insightsStandardToggle.getErrorStateId();
        EnumC7207d enumC7207dValueOf = EnumC7207d.valueOf(insightsStandardToggle.getActionTrigger().getActionId());
        InsightsStandardToggle.ActionData actionData = insightsStandardToggle.getActionData();
        String subscriptionId = (actionData == null || (onDealsToggleActionData = actionData.getOnDealsToggleActionData()) == null) ? null : onDealsToggleActionData.getSubscriptionId();
        ToggleOverlay toggleOverlayM279384a = m279384a(dealsTrackingView, enumC7207dValueOf);
        String toggleErrorId = dealsTrackingView.getToggleErrorId();
        ToggleOverlay toggleOverlayM279384a2 = toggleErrorId != null ? m279384a(dealsTrackingView, EnumC7207d.valueOf(toggleErrorId)) : null;
        ToggleOverlay toggleOverlayM279384a3 = m279384a(dealsTrackingView, EnumC7207d.f37509k);
        DealsTrackingView.InsightsToast insightsToast = dealsTrackingView.getInsightsToast();
        String text = (insightsToast == null || (toast = insightsToast.getToast()) == null || (egdsToast = toast.getEgdsToast()) == null) ? null : egdsToast.getText();
        List<InsightsStandardToggle.DisplayAnalytic> listM258148d = dealsTrackingView.getInsightsToggle().getInsightsStandardToggle().m258148d();
        if (listM258148d != null) {
            listM123527n = new ArrayList();
            Iterator<T> it = listM258148d.iterator();
            while (it.hasNext()) {
                ClickStreamEventFragment clickStreamEventFragment = ((InsightsStandardToggle.DisplayAnalytic) it.next()).getClickStreamEventFragment();
                if (clickStreamEventFragment != null) {
                    listM123527n.add(clickStreamEventFragment);
                }
            }
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        DealsClickstreamAnalytics dealsClickstreamAnalytics = dealsTrackingView.getInsightsToggle().getInsightsStandardToggle().getActionAnalytics().getDealsClickstreamAnalytics();
        boolean enabled = toggle.getEnabled();
        boolean checked = toggle.getChecked();
        String checkedLabel = toggle.getCheckedLabel();
        String uncheckedLabel = toggle.getUncheckedLabel();
        String checkedDescription = toggle.getCheckedDescription();
        if (checkedDescription == null) {
            checkedDescription = "";
        }
        String uncheckedDescription = toggle.getUncheckedDescription();
        if (uncheckedDescription == null) {
            uncheckedDescription = "";
        }
        String uncheckedAccessibilityLabel = toggle.getUncheckedAccessibilityLabel();
        String str = uncheckedAccessibilityLabel == null ? "" : uncheckedAccessibilityLabel;
        String checkedAccessibilityLabel = toggle.getCheckedAccessibilityLabel();
        String str2 = checkedAccessibilityLabel == null ? "" : checkedAccessibilityLabel;
        List<ClickStreamEventFragment> list = listM123527n;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (ClickStreamEventFragment clickStreamEventFragment2 : list) {
            arrayList.add(new DealsClickStreamEvent(clickStreamEventFragment2.getEventName(), clickStreamEventFragment2.getEventCategory(), clickStreamEventFragment2.getEventType(), clickStreamEventFragment2.getActionLocation(), null, 16, null));
        }
        return new DealsTrackingToggleData(uIGraphicFragment, enabled, checked, checkedLabel, uncheckedLabel, checkedDescription, uncheckedDescription, enumC7207dValueOf, subscriptionId, text, str2, str, toggleOverlayM279384a, toggleOverlayM279384a2, arrayList, new DealsClickStreamEvent(dealsClickstreamAnalytics.getEvent().getClickStreamEventFragment().getEventName(), dealsClickstreamAnalytics.getEvent().getClickStreamEventFragment().getEventCategory(), dealsClickstreamAnalytics.getEvent().getClickStreamEventFragment().getEventType(), dealsClickstreamAnalytics.getEvent().getClickStreamEventFragment().getActionLocation(), dealsClickstreamAnalytics.getPayload()), toggleOverlayM279384a3, errorStateId);
    }
}
