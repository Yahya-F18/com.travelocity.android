package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.profile.analytics.ProfileAnalyticsLogger;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import com.salesforce.marketingcloud.analytics.C20075b;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import rb3.InterfaceC64033a;
import sb3.EGDSCheckBoxGroupViewModel;
import sb3.EGDSCheckboxAttributes;

/* compiled from: CheckBoxToEGCTransformer.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/profile/transformer/CheckBoxToEGCTransformer;", "Lcom/expedia/profile/transformer/SDUIElementTransformer;", "Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;", "analyticsLogger", "<init>", "(Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;)V", "Lcom/expedia/bookings/data/sdui/profile/SDUIProfileElement$SDUIProfileCheckBoxButtonAttributes;", "egdsElement", "Lrb3/a;", "createListener", "(Lcom/expedia/bookings/data/sdui/profile/SDUIProfileElement$SDUIProfileCheckBoxButtonAttributes;)Lrb3/a;", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "Lj23/d;", "transform", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;)Ljava/util/List;", "Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class CheckBoxToEGCTransformer implements SDUIElementTransformer {
    public static final int $stable = 8;

    @NotNull
    private final ProfileAnalyticsLogger analyticsLogger;

    public CheckBoxToEGCTransformer(@NotNull ProfileAnalyticsLogger analyticsLogger) {
        Intrinsics.checkNotNullParameter(analyticsLogger, "analyticsLogger");
        this.analyticsLogger = analyticsLogger;
    }

    private final InterfaceC64033a createListener(final SDUIProfileElement.SDUIProfileCheckBoxButtonAttributes egdsElement) {
        return new InterfaceC64033a() { // from class: com.expedia.profile.transformer.CheckBoxToEGCTransformer.createListener.1
            @Override // rb3.InterfaceC64033a
            public void onSelect() {
                ProfileAnalyticsLogger profileAnalyticsLogger = CheckBoxToEGCTransformer.this.analyticsLogger;
                SDUIProfileElement.SDUIProfileCheckBoxAnalytics checkedAnalytics = egdsElement.getCheckedAnalytics();
                profileAnalyticsLogger.logEvent(checkedAnalytics != null ? checkedAnalytics.getAnalytics() : null);
            }

            @Override // rb3.InterfaceC64033a
            public void onUnselect() {
                ProfileAnalyticsLogger profileAnalyticsLogger = CheckBoxToEGCTransformer.this.analyticsLogger;
                SDUIProfileElement.SDUIProfileUnCheckBoxAnalytics unCheckedAnalytics = egdsElement.getUnCheckedAnalytics();
                profileAnalyticsLogger.logEvent(unCheckedAnalytics != null ? unCheckedAnalytics.getAnalytics() : null);
            }
        };
    }

    @Override // com.expedia.profile.transformer.SDUIElementTransformer
    @NotNull
    public List<AbstractC36062d<?>> transform(@NotNull SDUIElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        SDUIProfileElement.SDUIProfileCheckBoxGroupOption sDUIProfileCheckBoxGroupOption = element instanceof SDUIProfileElement.SDUIProfileCheckBoxGroupOption ? (SDUIProfileElement.SDUIProfileCheckBoxGroupOption) element : null;
        if (sDUIProfileCheckBoxGroupOption != null) {
            List<SDUIProfileElement.SDUIProfileCheckBoxButtonAttributes> options = sDUIProfileCheckBoxGroupOption.getOptions();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(options, 10));
            for (SDUIProfileElement.SDUIProfileCheckBoxButtonAttributes sDUIProfileCheckBoxButtonAttributes : options) {
                arrayList.add(new EGDSCheckboxAttributes(sDUIProfileCheckBoxButtonAttributes.getLabel().getText(), sDUIProfileCheckBoxButtonAttributes.isRequired(), sDUIProfileCheckBoxButtonAttributes.getEnabled(), false, null, null, null, createListener(sDUIProfileCheckBoxButtonAttributes), false, null, C20075b.f68250r, null));
            }
            List<AbstractC36062d<?>> listM123518e = C41062e.m123518e(new AbstractC36062d.EGCheckBoxGroup(new EGDSCheckBoxGroupViewModel(arrayList, null, 2, null)));
            if (listM123518e != null) {
                return listM123518e;
            }
        }
        return C41063f.m123527n();
    }
}
