package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.profile.utils.EGDSSelectOptionsUtil;
import com.expedia.profile.utils.InputHolder;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import i33.SelectViewModel;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sb3.Option;

/* compiled from: SelectToEGCTransformer.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/profile/transformer/SelectToEGCTransformer;", "Lcom/expedia/profile/transformer/SDUIElementTransformer;", "Lcom/expedia/profile/utils/InputHolder;", "inputHolder", "Lcom/expedia/profile/utils/EGDSSelectOptionsUtil;", "selectOptionsUtil", "<init>", "(Lcom/expedia/profile/utils/InputHolder;Lcom/expedia/profile/utils/EGDSSelectOptionsUtil;)V", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "Lj23/d;", "transform", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;)Ljava/util/List;", "Lcom/expedia/profile/utils/InputHolder;", "Lcom/expedia/profile/utils/EGDSSelectOptionsUtil;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SelectToEGCTransformer implements SDUIElementTransformer {
    public static final int $stable = 0;

    @NotNull
    private final InputHolder inputHolder;

    @NotNull
    private final EGDSSelectOptionsUtil selectOptionsUtil;

    public SelectToEGCTransformer(@NotNull InputHolder inputHolder, @NotNull EGDSSelectOptionsUtil selectOptionsUtil) {
        Intrinsics.checkNotNullParameter(inputHolder, "inputHolder");
        Intrinsics.checkNotNullParameter(selectOptionsUtil, "selectOptionsUtil");
        this.inputHolder = inputHolder;
        this.selectOptionsUtil = selectOptionsUtil;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit transform$lambda$2$lambda$1(SDUIProfileElement.SDUIProfileTextSelectInput sDUIProfileTextSelectInput, SelectToEGCTransformer selectToEGCTransformer, Option option) {
        Intrinsics.checkNotNullParameter(option, "option");
        String egdsElementId = sDUIProfileTextSelectInput.getEgdsElementId();
        if (egdsElementId != null) {
            selectToEGCTransformer.inputHolder.addInput(egdsElementId, option.getIdentifier());
        }
        return Unit.f159932a;
    }

    @Override // com.expedia.profile.transformer.SDUIElementTransformer
    @NotNull
    public List<AbstractC36062d<?>> transform(@NotNull SDUIElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        final SDUIProfileElement.SDUIProfileTextSelectInput sDUIProfileTextSelectInput = element instanceof SDUIProfileElement.SDUIProfileTextSelectInput ? (SDUIProfileElement.SDUIProfileTextSelectInput) element : null;
        if (sDUIProfileTextSelectInput != null) {
            Pair<List<Option>, Option> pairCreateOptionListAndValue = this.selectOptionsUtil.createOptionListAndValue(sDUIProfileTextSelectInput.getSelectOptions(), sDUIProfileTextSelectInput.getEgdsElementId());
            List<AbstractC36062d<?>> listM123518e = C41062e.m123518e(new AbstractC36062d.SelectCompose(new SelectViewModel(sDUIProfileTextSelectInput.getLabel(), sDUIProfileTextSelectInput.getErrorMessage(), sDUIProfileTextSelectInput.getEnabled(), sDUIProfileTextSelectInput.getRequired(), sDUIProfileTextSelectInput.getReadOnly(), pairCreateOptionListAndValue.m122967a(), pairCreateOptionListAndValue.m122968b(), new Function1() { // from class: com.expedia.profile.transformer.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SelectToEGCTransformer.transform$lambda$2$lambda$1(sDUIProfileTextSelectInput, this, (Option) obj);
                }
            })));
            if (listM123518e != null) {
                return listM123518e;
            }
        }
        return C41063f.m123527n();
    }
}
