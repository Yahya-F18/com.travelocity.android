package com.expedia.profile.transformer;

import com.expedia.bookings.apollographql.fragment.BasicSelect;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.bookings.data.sdui.transformer.GQLFragmentTransformer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SelectInputFieldTransformer.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/profile/transformer/SelectInputFieldTransformer;", "Lcom/expedia/bookings/data/sdui/transformer/GQLFragmentTransformer;", "<init>", "()V", "Lma/m0;", "fragment", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "transform", "(Lma/m0;)Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class SelectInputFieldTransformer implements GQLFragmentTransformer {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.data.sdui.transformer.GQLFragmentTransformer
    public SDUIElement transform(@NotNull InterfaceC46486m0 fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        BasicSelect basicSelect = fragment instanceof BasicSelect ? (BasicSelect) fragment : null;
        if (basicSelect == null) {
            return null;
        }
        String label = basicSelect.getLabel();
        List<BasicSelect.Option> options = basicSelect.getOptions();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(options, 10));
        Iterator<T> it = options.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            BasicSelect.Option option = (BasicSelect.Option) it.next();
            String label2 = option.getLabel();
            String value = option.getValue();
            Boolean selected = option.getSelected();
            if (selected != null) {
                zBooleanValue = selected.booleanValue();
            }
            arrayList.add(new SDUIProfileElement.SDUIProfileSelectInputOption(label2, value, zBooleanValue));
        }
        String egdsElementId = basicSelect.getEgdsElementId();
        String errorMessage = basicSelect.getErrorMessage();
        boolean z14 = !basicSelect.getDisabled();
        Boolean required = basicSelect.getRequired();
        return new SDUIProfileElement.SDUIProfileTextSelectInput(label, z14, errorMessage, egdsElementId, arrayList, required != null ? required.booleanValue() : false, basicSelect.getReadOnly());
    }
}
