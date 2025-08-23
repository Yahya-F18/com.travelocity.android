package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.SDUIAction;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.ProfileLinkSize;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.profile.p138vm.LinkViewModel;
import com.expedia.profile.personalinfo.Event;
import com.expedia.profile.personalinfo.EventHandler;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;

/* compiled from: LinkToEGCTransformer.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/profile/transformer/LinkToEGCTransformer;", "Lcom/expedia/profile/transformer/SDUIElementTransformer;", "Lcom/expedia/profile/personalinfo/EventHandler;", "eventHandler", "<init>", "(Lcom/expedia/profile/personalinfo/EventHandler;)V", "Lcom/expedia/bookings/data/sdui/profile/ProfileLinkSize;", "profileSize", "Ltc3/i;", "egSize", "(Lcom/expedia/bookings/data/sdui/profile/ProfileLinkSize;)Ltc3/i;", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "Lj23/d;", "transform", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;)Ljava/util/List;", "Lcom/expedia/profile/personalinfo/EventHandler;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class LinkToEGCTransformer implements SDUIElementTransformer {
    public static final int $stable = 8;

    @NotNull
    private final EventHandler eventHandler;

    /* compiled from: LinkToEGCTransformer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProfileLinkSize.values().length];
            try {
                iArr[ProfileLinkSize.LARGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProfileLinkSize.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProfileLinkSize.SMALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public LinkToEGCTransformer(@NotNull EventHandler eventHandler) {
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        this.eventHandler = eventHandler;
    }

    private final EnumC72105i egSize(ProfileLinkSize profileSize) {
        int i14 = WhenMappings.$EnumSwitchMapping$0[profileSize.ordinal()];
        if (i14 == 1) {
            return EnumC72105i.f289077h;
        }
        if (i14 == 2) {
            return EnumC72105i.f289076g;
        }
        if (i14 == 3) {
            return EnumC72105i.f289075f;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit transform$lambda$1$lambda$0(SDUIAction sDUIAction, LinkToEGCTransformer linkToEGCTransformer) {
        if (sDUIAction != null) {
            linkToEGCTransformer.eventHandler.takeEvent(new Event.SDUIEvent(sDUIAction));
        }
        return Unit.f159932a;
    }

    @Override // com.expedia.profile.transformer.SDUIElementTransformer
    @NotNull
    public List<AbstractC36062d<?>> transform(@NotNull SDUIElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        SDUIProfileElement.ProfileLink profileLink = element instanceof SDUIProfileElement.ProfileLink ? (SDUIProfileElement.ProfileLink) element : null;
        if (profileLink != null) {
            final SDUIAction linkAction = profileLink.getLinkAction();
            List<AbstractC36062d<?>> listM123518e = C41062e.m123518e(new AbstractC36062d.EGLink(new LinkViewModel(new AbstractC72106j.c(profileLink.getText(), egSize(profileLink.getSize()), false, false, 0.0f, 0, null, 124, null), new Function0() { // from class: com.expedia.profile.transformer.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LinkToEGCTransformer.transform$lambda$1$lambda$0(linkAction, this);
                }
            })));
            if (listM123518e != null) {
                return listM123518e;
            }
        }
        return C41063f.m123527n();
    }
}
