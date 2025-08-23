package com.expedia.profile.transformer;

import com.expedia.bookings.apollographql.fragment.ProfileRadioButton;
import com.expedia.bookings.apollographql.fragment.RadioButtonGroup;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import com.expedia.bookings.data.sdui.SDUIEventType;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.bookings.data.sdui.transformer.GQLFragmentTransformer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: RadioButtonGroupTransformer.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/profile/transformer/RadioButtonGroupTransformer;", "Lcom/expedia/bookings/data/sdui/transformer/GQLFragmentTransformer;", "<init>", "()V", "Lma/m0;", "fragment", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "transform", "(Lma/m0;)Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class RadioButtonGroupTransformer implements GQLFragmentTransformer {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.data.sdui.transformer.GQLFragmentTransformer
    public SDUIElement transform(@NotNull InterfaceC46486m0 fragment) {
        SDUIProfileElement.SDUIProfileRadioButton sDUIProfileRadioButton;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        RadioButtonGroup radioButtonGroup = fragment instanceof RadioButtonGroup ? (RadioButtonGroup) fragment : null;
        if (radioButtonGroup == null) {
            return null;
        }
        String egdsElementId = radioButtonGroup.getEgdsElementId();
        String selected = radioButtonGroup.getSelected();
        List<RadioButtonGroup.Option> options = radioButtonGroup.getOptions();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = options.iterator();
        while (it.hasNext()) {
            ProfileRadioButton profileRadioButton = ((RadioButtonGroup.Option) it.next()).getProfileRadioButton();
            if (profileRadioButton != null) {
                String label = profileRadioButton.getLabel();
                String value = profileRadioButton.getValue();
                ProfileRadioButton.SubmitAnalytics submitAnalytics = profileRadioButton.getSubmitAnalytics();
                sDUIProfileRadioButton = new SDUIProfileElement.SDUIProfileRadioButton(label, value, submitAnalytics != null ? new SDUIAnalytics(submitAnalytics.getLinkName(), submitAnalytics.getReferrerId(), (SDUIEventType) null, (String) null, (List) null, (SDUIClickstreamAnalytics) null, 60, (DefaultConstructorMarker) null) : null);
            } else {
                sDUIProfileRadioButton = null;
            }
            if (sDUIProfileRadioButton != null) {
                arrayList.add(sDUIProfileRadioButton);
            }
        }
        return new SDUIProfileElement.SDUIProfileRadioGroup(egdsElementId, selected, arrayList);
    }
}
