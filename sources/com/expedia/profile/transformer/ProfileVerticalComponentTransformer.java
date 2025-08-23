package com.expedia.profile.transformer;

import com.expedia.bookings.apollographql.fragment.ProfileButton;
import com.expedia.bookings.apollographql.fragment.ProfileFormVerticalComponent;
import com.expedia.bookings.data.sdui.SDUIImpressionEventTracking;
import com.expedia.bookings.data.sdui.element.ButtonSize;
import com.expedia.bookings.data.sdui.element.ButtonWidth;
import com.expedia.bookings.data.sdui.element.SDUIButtonAttributes;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.bookings.data.sdui.transformer.FragmentsToElementsResolver;
import com.expedia.bookings.data.sdui.transformer.GQLFragmentTransformer;
import com.expedia.profile.personalinfo.Event;
import com.expedia.profile.personalinfo.EventFlowProvider;
import com.expedia.profile.personalinfo.ToastAction;
import com.expedia.util.KotlinStandardKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileVerticalComponentTransformer.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/profile/transformer/ProfileVerticalComponentTransformer;", "Lcom/expedia/bookings/data/sdui/transformer/GQLFragmentTransformer;", "Lcom/expedia/bookings/data/sdui/transformer/FragmentsToElementsResolver;", "fragmentsToElementsResolver", "Lcom/expedia/profile/personalinfo/EventFlowProvider;", "eventFlowProvider", "Lcom/expedia/profile/transformer/ProfileButtonTransformer;", "buttonTransformer", "<init>", "(Lcom/expedia/bookings/data/sdui/transformer/FragmentsToElementsResolver;Lcom/expedia/profile/personalinfo/EventFlowProvider;Lcom/expedia/profile/transformer/ProfileButtonTransformer;)V", "Lma/m0;", "fragment", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "transform", "(Lma/m0;)Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "Lcom/expedia/bookings/data/sdui/transformer/FragmentsToElementsResolver;", "Lcom/expedia/profile/personalinfo/EventFlowProvider;", "Lcom/expedia/profile/transformer/ProfileButtonTransformer;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProfileVerticalComponentTransformer implements GQLFragmentTransformer {
    public static final int $stable = 8;

    @NotNull
    private final ProfileButtonTransformer buttonTransformer;

    @NotNull
    private final EventFlowProvider eventFlowProvider;

    @NotNull
    private final FragmentsToElementsResolver fragmentsToElementsResolver;

    public ProfileVerticalComponentTransformer(@NotNull FragmentsToElementsResolver fragmentsToElementsResolver, @NotNull EventFlowProvider eventFlowProvider, @NotNull ProfileButtonTransformer buttonTransformer) {
        Intrinsics.checkNotNullParameter(fragmentsToElementsResolver, "fragmentsToElementsResolver");
        Intrinsics.checkNotNullParameter(eventFlowProvider, "eventFlowProvider");
        Intrinsics.checkNotNullParameter(buttonTransformer, "buttonTransformer");
        this.fragmentsToElementsResolver = fragmentsToElementsResolver;
        this.eventFlowProvider = eventFlowProvider;
        this.buttonTransformer = buttonTransformer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.expedia.bookings.data.sdui.transformer.GQLFragmentTransformer
    public SDUIElement transform(@NotNull InterfaceC46486m0 fragment) {
        int i14;
        List listM123527n;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ProfileFormVerticalComponent profileFormVerticalComponent = fragment instanceof ProfileFormVerticalComponent ? (ProfileFormVerticalComponent) fragment : null;
        if (profileFormVerticalComponent == null) {
            return null;
        }
        ProfileFormVerticalComponent.ImpressionAnalytics impressionAnalytics = profileFormVerticalComponent.getImpressionAnalytics();
        SDUIImpressionEventTracking sDUIImpressionEventTracking = impressionAnalytics != null ? new SDUIImpressionEventTracking(impressionAnalytics.getEvent(), impressionAnalytics.getReferrerId(), (String) null, 4, (DefaultConstructorMarker) null) : null;
        ProfileFormVerticalComponent.Toast toast = profileFormVerticalComponent.getToast();
        if (toast != null) {
            this.eventFlowProvider.getGetFlow().mo25601h(new Event.Native(new ToastAction(toast.getEgdsToast().getText())));
        }
        List<ProfileFormVerticalComponent.Element> elements = profileFormVerticalComponent.getElements();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = elements.iterator();
        while (true) {
            i14 = 1;
            if (!it.hasNext()) {
                break;
            }
            ProfileFormVerticalComponent.Element element = (ProfileFormVerticalComponent.Element) it.next();
            InterfaceC46486m0 interfaceC46486m0 = (InterfaceC46486m0) KotlinStandardKt.find(element.getEgdsSectionContainer(), element.getParagraph(), element.getEmptyState(), element.getBasicSelect(), element.getPrimaryButton(), element.getTypeaheadInputField(), element.getErrorSummary(), element.getSlimCard(), element.getFormSection(), element.getMessagingCard(), element.getHeading(), element.getEgdsCheckBoxGroupAPI());
            if (interfaceC46486m0 != null) {
                arrayList.add(interfaceC46486m0);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            SDUIElement sDUIElementTransform = this.fragmentsToElementsResolver.transform((InterfaceC46486m0) it4.next());
            if (sDUIElementTransform != null) {
                arrayList2.add(sDUIElementTransform);
            }
        }
        ProfileFormVerticalComponent profileFormVerticalComponent2 = (ProfileFormVerticalComponent) fragment;
        List<ProfileFormVerticalComponent.AnchoredButton> anchoredButtons = profileFormVerticalComponent2.getAnchoredButtons();
        if (anchoredButtons != null) {
            List<ProfileFormVerticalComponent.AnchoredButton> list = anchoredButtons;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it5 = list.iterator();
            while (it5.hasNext()) {
                listM123527n.add(((ProfileFormVerticalComponent.AnchoredButton) it5.next()).getProfileButton());
            }
        } else {
            listM123527n = null;
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        List list2 = listM123527n;
        ProfileFormVerticalComponent.AnchoredButton1 anchoredButton = profileFormVerticalComponent2.getAnchoredButton();
        List listS0 = CollectionsKt.m123355s0(CollectionsKt.m123320W0(list2, anchoredButton != null ? anchoredButton.getProfileButton() : null));
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listS0, 10));
        Iterator it6 = listS0.iterator();
        while (it6.hasNext()) {
            arrayList3.add(this.buttonTransformer.transformWithAttributes((ProfileButton) it6.next(), new SDUIButtonAttributes((ButtonSize) null, ButtonWidth.FULL, i14, (DefaultConstructorMarker) (0 == true ? 1 : 0))));
        }
        return new SDUIProfileElement.VerticalComponent(arrayList2, sDUIImpressionEventTracking, arrayList3);
    }
}
