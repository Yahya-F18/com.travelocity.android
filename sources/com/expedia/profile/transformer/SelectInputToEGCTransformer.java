package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.profile.p138vm.ProfileSelectInputViewModel;
import com.expedia.profile.utils.InputHolder;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import com.p063eg.android.p064ui.components.input.UDSSelect;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SelectInputToEGCTransformer.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0016\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00150\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/profile/transformer/SelectInputToEGCTransformer;", "Lcom/expedia/profile/transformer/SDUIElementTransformer;", "Lcom/expedia/profile/utils/InputHolder;", "inputHolder", "<init>", "(Lcom/expedia/profile/utils/InputHolder;)V", "Lcom/expedia/bookings/data/sdui/profile/SDUIProfileElement$SDUIProfileSelectInputOption;", "option", "", "Lcom/eg/android/ui/components/input/UDSSelect$b;", "optionList", "", "addOption", "(Lcom/expedia/bookings/data/sdui/profile/SDUIProfileElement$SDUIProfileSelectInputOption;Ljava/util/List;)V", "", "egdsElementId", "storeInitialValueIfSelected", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/profile/SDUIProfileElement$SDUIProfileSelectInputOption;)V", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "Lj23/d;", "transform", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;)Ljava/util/List;", "Lcom/expedia/profile/utils/InputHolder;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class SelectInputToEGCTransformer implements SDUIElementTransformer {
    public static final int $stable = 8;

    @NotNull
    private final InputHolder inputHolder;

    public SelectInputToEGCTransformer(@NotNull InputHolder inputHolder) {
        Intrinsics.checkNotNullParameter(inputHolder, "inputHolder");
        this.inputHolder = inputHolder;
    }

    private final void addOption(SDUIProfileElement.SDUIProfileSelectInputOption option, List<UDSSelect.Option> optionList) {
        optionList.add(new UDSSelect.Option(option.getLabel(), option.getValue()));
    }

    private final void storeInitialValueIfSelected(String egdsElementId, SDUIProfileElement.SDUIProfileSelectInputOption option) {
        this.inputHolder.addInput(egdsElementId, option.getValue());
    }

    @Override // com.expedia.profile.transformer.SDUIElementTransformer
    @NotNull
    public List<AbstractC36062d<?>> transform(@NotNull SDUIElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        SDUIProfileElement.SDUIProfileSelectInput sDUIProfileSelectInput = element instanceof SDUIProfileElement.SDUIProfileSelectInput ? (SDUIProfileElement.SDUIProfileSelectInput) element : null;
        if (sDUIProfileSelectInput != null) {
            ArrayList arrayList = new ArrayList();
            UDSSelect.Option option = null;
            for (SDUIProfileElement.SDUIProfileSelectInputOption sDUIProfileSelectInputOption : sDUIProfileSelectInput.getInputOptions()) {
                addOption(sDUIProfileSelectInputOption, arrayList);
                if (sDUIProfileSelectInputOption.getSelected() && sDUIProfileSelectInput.getEgdsElementId() != null) {
                    String egdsElementId = sDUIProfileSelectInput.getEgdsElementId();
                    Intrinsics.m123812g(egdsElementId);
                    storeInitialValueIfSelected(egdsElementId, sDUIProfileSelectInputOption);
                    option = new UDSSelect.Option(sDUIProfileSelectInputOption.getLabel(), sDUIProfileSelectInputOption.getValue());
                }
            }
            List<AbstractC36062d<?>> listM123518e = C41062e.m123518e(new AbstractC36062d.EGSelect(new ProfileSelectInputViewModel(sDUIProfileSelectInput.getEgdsElementId(), sDUIProfileSelectInput.getLabel(), sDUIProfileSelectInput.getHasError(), arrayList, option, this.inputHolder)));
            if (listM123518e != null) {
                return listM123518e;
            }
        }
        return C41063f.m123527n();
    }
}
