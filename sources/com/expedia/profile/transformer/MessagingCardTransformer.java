package com.expedia.profile.transformer;

import com.expedia.bookings.apollographql.fragment.Icon;
import com.expedia.bookings.apollographql.fragment.MessagingCard;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.bookings.data.sdui.transformer.GQLFragmentTransformer;
import com.expedia.profile.utils.IconCreator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: MessagingCardTransformer.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/profile/transformer/MessagingCardTransformer;", "Lcom/expedia/bookings/data/sdui/transformer/GQLFragmentTransformer;", "Lcom/expedia/profile/utils/IconCreator;", "iconCreator", "<init>", "(Lcom/expedia/profile/utils/IconCreator;)V", "Lma/m0;", "fragment", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "transform", "(Lma/m0;)Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "Lcom/expedia/profile/utils/IconCreator;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class MessagingCardTransformer implements GQLFragmentTransformer {
    public static final int $stable = 0;

    @NotNull
    private final IconCreator iconCreator;

    public MessagingCardTransformer(@NotNull IconCreator iconCreator) {
        Intrinsics.checkNotNullParameter(iconCreator, "iconCreator");
        this.iconCreator = iconCreator;
    }

    @Override // com.expedia.bookings.data.sdui.transformer.GQLFragmentTransformer
    public SDUIElement transform(@NotNull InterfaceC46486m0 fragment) {
        Icon icon;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        SDUIIcon sDUIIconCreate = null;
        MessagingCard messagingCard = fragment instanceof MessagingCard ? (MessagingCard) fragment : null;
        if (messagingCard == null) {
            return null;
        }
        MessagingCard.Graphic graphic = messagingCard.getGraphic();
        if (graphic != null && (icon = graphic.getIcon()) != null) {
            sDUIIconCreate = this.iconCreator.create(icon);
        }
        return new SDUIProfileElement.MessagingCard(messagingCard.getPrimary(), messagingCard.getSecondaries(), sDUIIconCreate);
    }
}
