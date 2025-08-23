package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import i33.EGDSPlainTextViewModel;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSPlainTextToEGCTransformer.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/profile/transformer/EGDSPlainTextToEGCTransformer;", "Lcom/expedia/profile/transformer/SDUIElementTransformer;", "<init>", "()V", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "Lj23/d;", "transform", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;)Ljava/util/List;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class EGDSPlainTextToEGCTransformer implements SDUIElementTransformer {
    public static final int $stable = 0;

    @Override // com.expedia.profile.transformer.SDUIElementTransformer
    @NotNull
    public List<AbstractC36062d<?>> transform(@NotNull SDUIElement element) {
        String text;
        Intrinsics.checkNotNullParameter(element, "element");
        List<AbstractC36062d<?>> listM123518e = null;
        SDUIProfileElement.SDUIEGDSPlainText sDUIEGDSPlainText = element instanceof SDUIProfileElement.SDUIEGDSPlainText ? (SDUIProfileElement.SDUIEGDSPlainText) element : null;
        if (sDUIEGDSPlainText != null && (text = sDUIEGDSPlainText.getText()) != null) {
            listM123518e = C41062e.m123518e(new AbstractC36062d.EGPlainText(new EGDSPlainTextViewModel(text)));
        }
        return listM123518e == null ? C41063f.m123527n() : listM123518e;
    }
}
