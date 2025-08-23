package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.profile.utils.DrawableResIdHolderFactory;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import f43.EGProfileMessagingCardAttributes;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MessagingCardToEGC.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/profile/transformer/MessagingCardToEGC;", "Lcom/expedia/profile/transformer/SDUIElementTransformer;", "Lcom/expedia/profile/utils/DrawableResIdHolderFactory;", "resFactory", "<init>", "(Lcom/expedia/profile/utils/DrawableResIdHolderFactory;)V", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "Lj23/d;", "transform", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;)Ljava/util/List;", "Lcom/expedia/profile/utils/DrawableResIdHolderFactory;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class MessagingCardToEGC implements SDUIElementTransformer {
    public static final int $stable = 8;

    @NotNull
    private final DrawableResIdHolderFactory resFactory;

    public MessagingCardToEGC(@NotNull DrawableResIdHolderFactory resFactory) {
        Intrinsics.checkNotNullParameter(resFactory, "resFactory");
        this.resFactory = resFactory;
    }

    @Override // com.expedia.profile.transformer.SDUIElementTransformer
    @NotNull
    public List<AbstractC36062d<?>> transform(@NotNull SDUIElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        SDUIProfileElement.MessagingCard messagingCard = element instanceof SDUIProfileElement.MessagingCard ? (SDUIProfileElement.MessagingCard) element : null;
        if (messagingCard != null) {
            SDUIIcon icon = messagingCard.getIcon();
            List<AbstractC36062d<?>> listM123518e = C41062e.m123518e(new AbstractC36062d.EGProfileMessagingCard(new EGProfileMessagingCardAttributes(messagingCard.getHeading(), messagingCard.getSecondaries(), icon != null ? this.resFactory.create(icon) : null)));
            if (listM123518e != null) {
                return listM123518e;
            }
        }
        return C41063f.m123527n();
    }
}
