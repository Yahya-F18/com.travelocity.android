package com.expedia.profile.transformer;

import ad3.EGDSRadioButtonAttributes;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.profile.utils.AnalyticsHolder;
import com.expedia.profile.utils.InputHolder;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import h43.EGDSRadioGroupComposeViewModel;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import rb3.InterfaceC64034b;
import sb3.EGDSRadioButtonViewAttributes;
import sb3.EGDSRadioGroupViewModel;

/* compiled from: RadioButtonToEGCTransformer.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ-\u0010\u0018\u001a\u00020\u00172\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001f\u0010 J!\u0010$\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030#0\f2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010(¨\u0006*"}, m122960d2 = {"Lcom/expedia/profile/transformer/RadioButtonToEGCTransformer;", "Lcom/expedia/profile/transformer/SDUIElementTransformer;", "Lcom/expedia/profile/utils/InputHolder;", "inputHolder", "Lcom/expedia/profile/utils/AnalyticsHolder;", "analyticsHolder", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/profile/utils/InputHolder;Lcom/expedia/profile/utils/AnalyticsHolder;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/expedia/bookings/data/sdui/profile/SDUIProfileElement$SDUIProfileRadioGroup;", "radioGroup", "", "Lj23/d$t;", "getEGDSRadioButtonComposeView", "(Lcom/expedia/bookings/data/sdui/profile/SDUIProfileElement$SDUIProfileRadioGroup;)Ljava/util/List;", "Lj23/d$s;", "getEGDSRadioButtonView", "", "selected", "egdsElementId", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "selectedAnalytics", "", "storeInitialSelectedValueIfAvailable", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;)V", "value", "analytics", "Lrb3/b;", "createListener", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;)Lrb3/b;", "addAnalyticsToHolder", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;)V", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", ModuleResponse.JSON_PROPERTY_ELEMENT, "Lj23/d;", "transform", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;)Ljava/util/List;", "Lcom/expedia/profile/utils/InputHolder;", "Lcom/expedia/profile/utils/AnalyticsHolder;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Companion", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class RadioButtonToEGCTransformer implements SDUIElementTransformer {

    @Deprecated
    @NotNull
    public static final String RADIO_VALUE = "RADIO_VALUE";

    @NotNull
    private final AnalyticsHolder analyticsHolder;

    @NotNull
    private final InputHolder inputHolder;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: RadioButtonToEGCTransformer.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/profile/transformer/RadioButtonToEGCTransformer$Companion;", "", "<init>", "()V", RadioButtonToEGCTransformer.RADIO_VALUE, "", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public RadioButtonToEGCTransformer(@NotNull InputHolder inputHolder, @NotNull AnalyticsHolder analyticsHolder, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(inputHolder, "inputHolder");
        Intrinsics.checkNotNullParameter(analyticsHolder, "analyticsHolder");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.inputHolder = inputHolder;
        this.analyticsHolder = analyticsHolder;
        this.tnLEvaluator = tnLEvaluator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addAnalyticsToHolder(SDUIAnalytics analytics) {
        if (analytics != null) {
            this.analyticsHolder.addAnalytics(RADIO_VALUE, analytics);
        }
    }

    private final InterfaceC64034b createListener(final String egdsElementId, final String value, final SDUIAnalytics analytics) {
        return new InterfaceC64034b() { // from class: com.expedia.profile.transformer.RadioButtonToEGCTransformer.createListener.1
            @Override // rb3.InterfaceC64034b
            public void onSelect() {
                RadioButtonToEGCTransformer.this.inputHolder.addInput(egdsElementId, value);
                RadioButtonToEGCTransformer.this.addAnalyticsToHolder(analytics);
            }
        };
    }

    private final List<AbstractC36062d.EGRadioGroupComposeView> getEGDSRadioButtonComposeView(final SDUIProfileElement.SDUIProfileRadioGroup radioGroup) {
        Object next;
        if (radioGroup != null) {
            final String egdsElementId = radioGroup.getEgdsElementId();
            String selected = radioGroup.getSelected();
            Iterator<SDUIProfileElement.SDUIProfileRadioButton> it = radioGroup.getOptions().iterator();
            int i14 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i14 = -1;
                    break;
                }
                if (Intrinsics.m123810e(it.next().getValue(), selected)) {
                    break;
                }
                i14++;
            }
            Iterator<T> it4 = radioGroup.getOptions().iterator();
            while (true) {
                if (!it4.hasNext()) {
                    next = null;
                    break;
                }
                next = it4.next();
                if (Intrinsics.m123810e(((SDUIProfileElement.SDUIProfileRadioButton) next).getValue(), selected)) {
                    break;
                }
            }
            SDUIProfileElement.SDUIProfileRadioButton sDUIProfileRadioButton = (SDUIProfileElement.SDUIProfileRadioButton) next;
            storeInitialSelectedValueIfAvailable(selected, egdsElementId, sDUIProfileRadioButton != null ? sDUIProfileRadioButton.getAnalytics() : null);
            List<SDUIProfileElement.SDUIProfileRadioButton> options = radioGroup.getOptions();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(options, 10));
            Iterator<T> it5 = options.iterator();
            while (it5.hasNext()) {
                arrayList.add(new EGDSRadioButtonAttributes(((SDUIProfileElement.SDUIProfileRadioButton) it5.next()).getLabel(), (String) null, (String) null, false, 14, (DefaultConstructorMarker) null));
            }
            List<AbstractC36062d.EGRadioGroupComposeView> listM123518e = C41062e.m123518e(new AbstractC36062d.EGRadioGroupComposeView(new EGDSRadioGroupComposeViewModel(arrayList, i14, new Function1() { // from class: com.expedia.profile.transformer.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RadioButtonToEGCTransformer.getEGDSRadioButtonComposeView$lambda$5$lambda$4(radioGroup, egdsElementId, this, ((Integer) obj).intValue());
                }
            })));
            if (listM123518e != null) {
                return listM123518e;
            }
        }
        return C41063f.m123527n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getEGDSRadioButtonComposeView$lambda$5$lambda$4(SDUIProfileElement.SDUIProfileRadioGroup sDUIProfileRadioGroup, String str, RadioButtonToEGCTransformer radioButtonToEGCTransformer, int i14) {
        SDUIProfileElement.SDUIProfileRadioButton sDUIProfileRadioButton = (SDUIProfileElement.SDUIProfileRadioButton) CollectionsKt.m123365x0(sDUIProfileRadioGroup.getOptions(), i14);
        if (sDUIProfileRadioButton != null && str != null) {
            radioButtonToEGCTransformer.inputHolder.addInput(str, sDUIProfileRadioButton.getValue());
            radioButtonToEGCTransformer.addAnalyticsToHolder(sDUIProfileRadioButton.getAnalytics());
        }
        return Unit.f159932a;
    }

    private final List<AbstractC36062d.EGRadioGroup> getEGDSRadioButtonView(SDUIProfileElement.SDUIProfileRadioGroup radioGroup) {
        Object next;
        if (radioGroup != null) {
            String egdsElementId = radioGroup.getEgdsElementId();
            String selected = radioGroup.getSelected();
            Iterator<T> it = radioGroup.getOptions().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((SDUIProfileElement.SDUIProfileRadioButton) next).getValue(), selected)) {
                    break;
                }
            }
            SDUIProfileElement.SDUIProfileRadioButton sDUIProfileRadioButton = (SDUIProfileElement.SDUIProfileRadioButton) next;
            storeInitialSelectedValueIfAvailable(selected, egdsElementId, sDUIProfileRadioButton != null ? sDUIProfileRadioButton.getAnalytics() : null);
            List<SDUIProfileElement.SDUIProfileRadioButton> options = radioGroup.getOptions();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(options, 10));
            for (SDUIProfileElement.SDUIProfileRadioButton sDUIProfileRadioButton2 : options) {
                arrayList.add(new EGDSRadioButtonViewAttributes(sDUIProfileRadioButton2.getLabel(), null, null, egdsElementId != null ? createListener(egdsElementId, sDUIProfileRadioButton2.getValue(), sDUIProfileRadioButton2.getAnalytics()) : null, false, Intrinsics.m123810e(sDUIProfileRadioButton2.getValue(), selected), 22, null));
            }
            List<AbstractC36062d.EGRadioGroup> listM123518e = C41062e.m123518e(new AbstractC36062d.EGRadioGroup(new EGDSRadioGroupViewModel(arrayList)));
            if (listM123518e != null) {
                return listM123518e;
            }
        }
        return C41063f.m123527n();
    }

    private final void storeInitialSelectedValueIfAvailable(String selected, String egdsElementId, SDUIAnalytics selectedAnalytics) {
        if (selected == null || egdsElementId == null) {
            return;
        }
        this.inputHolder.addInput(egdsElementId, selected);
        addAnalyticsToHolder(selectedAnalytics);
    }

    @Override // com.expedia.profile.transformer.SDUIElementTransformer
    @NotNull
    public List<AbstractC36062d<?>> transform(@NotNull SDUIElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        SDUIProfileElement.SDUIProfileRadioGroup sDUIProfileRadioGroup = element instanceof SDUIProfileElement.SDUIProfileRadioGroup ? (SDUIProfileElement.SDUIProfileRadioGroup) element : null;
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.ANDROID_MIGRATE_TO_EGDS_COMPOSE_RADIO_BUTTON_GROUP, false, 2, null) ? getEGDSRadioButtonComposeView(sDUIProfileRadioGroup) : getEGDSRadioButtonView(sDUIProfileRadioGroup);
    }
}
