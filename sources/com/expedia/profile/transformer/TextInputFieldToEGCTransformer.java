package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.profile.utils.EGDSInputTypeUtil;
import com.expedia.profile.utils.InputHolder;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import i33.TextInputComposeAttributes;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TextInputFieldToEGCTransformer.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/profile/transformer/TextInputFieldToEGCTransformer;", "Lcom/expedia/profile/transformer/SDUIElementTransformer;", "Lcom/expedia/profile/utils/EGDSInputTypeUtil;", "inputTypeUtil", "Lcom/expedia/profile/utils/InputHolder;", "inputHolder", "<init>", "(Lcom/expedia/profile/utils/EGDSInputTypeUtil;Lcom/expedia/profile/utils/InputHolder;)V", "Lcom/expedia/bookings/data/sdui/profile/SDUIProfileElement$SDUIProfileTextInputField;", "textInput", "Li33/r0;", "getTextInputComposeAttributes", "(Lcom/expedia/bookings/data/sdui/profile/SDUIProfileElement$SDUIProfileTextInputField;)Li33/r0;", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "Lj23/d;", "transform", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;)Ljava/util/List;", "Lcom/expedia/profile/utils/EGDSInputTypeUtil;", "Lcom/expedia/profile/utils/InputHolder;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TextInputFieldToEGCTransformer implements SDUIElementTransformer {
    public static final int $stable = 8;

    @NotNull
    private final InputHolder inputHolder;

    @NotNull
    private final EGDSInputTypeUtil inputTypeUtil;

    public TextInputFieldToEGCTransformer(@NotNull EGDSInputTypeUtil inputTypeUtil, @NotNull InputHolder inputHolder) {
        Intrinsics.checkNotNullParameter(inputTypeUtil, "inputTypeUtil");
        Intrinsics.checkNotNullParameter(inputHolder, "inputHolder");
        this.inputTypeUtil = inputTypeUtil;
        this.inputHolder = inputHolder;
    }

    private final TextInputComposeAttributes getTextInputComposeAttributes(SDUIProfileElement.SDUIProfileTextInputField textInput) {
        final String egdsElementId = textInput.getEgdsElementId();
        if (egdsElementId != null) {
            InputHolder inputHolder = this.inputHolder;
            String value = textInput.getValue();
            if (value == null) {
                value = "";
            }
            inputHolder.addInput(egdsElementId, value);
        }
        String label = textInput.getLabel();
        String str = label == null ? "" : label;
        String value2 = textInput.getValue();
        String placeHolder = textInput.getPlaceHolder();
        String errorMessage = textInput.getErrorMessage();
        String str2 = errorMessage == null ? "" : errorMessage;
        return new TextInputComposeAttributes(str, value2, this.inputTypeUtil.provide(textInput.getTextInputType()), placeHolder, str2, textInput.getEnabled(), textInput.getRequired(), textInput.getReadOnly(), new Function1() { // from class: com.expedia.profile.transformer.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TextInputFieldToEGCTransformer.getTextInputComposeAttributes$lambda$2(egdsElementId, this, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getTextInputComposeAttributes$lambda$2(String str, TextInputFieldToEGCTransformer textInputFieldToEGCTransformer, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (str != null) {
            textInputFieldToEGCTransformer.inputHolder.addInput(str, text);
        }
        return Unit.f159932a;
    }

    @Override // com.expedia.profile.transformer.SDUIElementTransformer
    @NotNull
    public List<AbstractC36062d<?>> transform(@NotNull SDUIElement element) {
        List<AbstractC36062d<?>> listM123518e;
        Intrinsics.checkNotNullParameter(element, "element");
        SDUIProfileElement.SDUIProfileTextInputField sDUIProfileTextInputField = element instanceof SDUIProfileElement.SDUIProfileTextInputField ? (SDUIProfileElement.SDUIProfileTextInputField) element : null;
        return (sDUIProfileTextInputField == null || (listM123518e = C41062e.m123518e(new AbstractC36062d.EGDSTextInputCompose(getTextInputComposeAttributes(sDUIProfileTextInputField)))) == null) ? C41063f.m123527n() : listM123518e;
    }
}
