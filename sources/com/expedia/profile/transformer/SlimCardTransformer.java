package com.expedia.profile.transformer;

import com.expedia.bookings.apollographql.fragment.SlimCard;
import com.expedia.bookings.data.sdui.SDUIAction;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUIIconTheme;
import com.expedia.bookings.data.sdui.SDUIImpressionEventTracking;
import com.expedia.bookings.data.sdui.SDUISpotlight;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.bookings.data.sdui.transformer.FragmentsToActionsResolver;
import com.expedia.bookings.data.sdui.transformer.GQLFragmentTransformer;
import com.expedia.util.KotlinStandardKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SlimCardTransformer.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/profile/transformer/SlimCardTransformer;", "Lcom/expedia/bookings/data/sdui/transformer/GQLFragmentTransformer;", "Lcom/expedia/bookings/data/sdui/transformer/FragmentsToActionsResolver;", "resolver", "<init>", "(Lcom/expedia/bookings/data/sdui/transformer/FragmentsToActionsResolver;)V", "Lma/m0;", "fragment", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "transform", "(Lma/m0;)Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "Lcom/expedia/bookings/data/sdui/transformer/FragmentsToActionsResolver;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class SlimCardTransformer implements GQLFragmentTransformer {
    public static final int $stable = 8;

    @NotNull
    private final FragmentsToActionsResolver resolver;

    public SlimCardTransformer(@NotNull FragmentsToActionsResolver resolver) {
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        this.resolver = resolver;
    }

    @Override // com.expedia.bookings.data.sdui.transformer.GQLFragmentTransformer
    public SDUIElement transform(@NotNull InterfaceC46486m0 fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        SlimCard slimCard = fragment instanceof SlimCard ? (SlimCard) fragment : null;
        if (slimCard == null) {
            return null;
        }
        SlimCard.Action action = slimCard.getAction();
        SlimCard.ProfileAction profileAction = slimCard.getProfileAction();
        InterfaceC46486m0 interfaceC46486m0 = (InterfaceC46486m0) KotlinStandardKt.find(profileAction != null ? profileAction.getPassportFormAction() : null, action != null ? action.getRewardProgramAction() : null);
        String slimCardPrimary = slimCard.getSlimCardPrimary();
        List<String> secondaries = slimCard.getSecondaries();
        List<String> tertiaries = slimCard.getTertiaries();
        List<String> alertMessages = slimCard.getAlertMessages();
        SlimCard.Icon icon = slimCard.getIcon();
        SDUIIcon sDUIIcon = icon != null ? new SDUIIcon(icon.getId(), icon.getDescription(), (SDUIIconTheme) null, (String) null, (SDUISpotlight) null, 28, (DefaultConstructorMarker) null) : null;
        SDUIAction sDUIActionResolve = interfaceC46486m0 != null ? this.resolver.resolve(interfaceC46486m0) : null;
        SlimCard.ImpressionTracking impressionTracking = slimCard.getImpressionTracking();
        return new SDUIProfileElement.SDUIProfileSlimCard(slimCardPrimary, secondaries, tertiaries, alertMessages, sDUIIcon, sDUIActionResolve, impressionTracking != null ? new SDUIImpressionEventTracking(impressionTracking.getEvent(), impressionTracking.getReferrerId(), (String) null, 4, (DefaultConstructorMarker) null) : null);
    }
}
