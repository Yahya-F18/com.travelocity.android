package com.expedia.profile.transformer;

import com.expedia.bookings.apollographql.fragment.EgdsInlineLinkAPI;
import com.expedia.bookings.apollographql.fragment.LinkAction;
import com.expedia.bookings.apollographql.type.EGDSLinkSize;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.ProfileLinkSize;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.bookings.data.sdui.transformer.FragmentsToActionsResolver;
import com.expedia.bookings.data.sdui.transformer.GQLFragmentTransformer;
import com.expedia.util.KotlinStandardKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSInlineLinkTransformer.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/profile/transformer/EGDSInlineLinkTransformer;", "Lcom/expedia/bookings/data/sdui/transformer/GQLFragmentTransformer;", "Lcom/expedia/bookings/data/sdui/transformer/FragmentsToActionsResolver;", "resolver", "<init>", "(Lcom/expedia/bookings/data/sdui/transformer/FragmentsToActionsResolver;)V", "Lcom/expedia/bookings/apollographql/type/EGDSLinkSize;", "egLink", "Lcom/expedia/bookings/data/sdui/profile/ProfileLinkSize;", "toSDUISize", "(Lcom/expedia/bookings/apollographql/type/EGDSLinkSize;)Lcom/expedia/bookings/data/sdui/profile/ProfileLinkSize;", "Lma/m0;", "fragment", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "transform", "(Lma/m0;)Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "Lcom/expedia/bookings/data/sdui/transformer/FragmentsToActionsResolver;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class EGDSInlineLinkTransformer implements GQLFragmentTransformer {
    public static final int $stable = 8;

    @NotNull
    private final FragmentsToActionsResolver resolver;

    /* compiled from: EGDSInlineLinkTransformer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EGDSLinkSize.values().length];
            try {
                iArr[EGDSLinkSize.LARGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EGDSLinkSize.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EGDSLinkSize.UNKNOWN__.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EGDSLinkSize.SMALL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public EGDSInlineLinkTransformer(@NotNull FragmentsToActionsResolver resolver) {
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        this.resolver = resolver;
    }

    private final ProfileLinkSize toSDUISize(EGDSLinkSize egLink) {
        int i14 = WhenMappings.$EnumSwitchMapping$0[egLink.ordinal()];
        if (i14 == 1) {
            return ProfileLinkSize.LARGE;
        }
        if (i14 == 2 || i14 == 3) {
            return ProfileLinkSize.MEDIUM;
        }
        if (i14 == 4) {
            return ProfileLinkSize.SMALL;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.expedia.bookings.data.sdui.transformer.GQLFragmentTransformer
    public SDUIElement transform(@NotNull InterfaceC46486m0 fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        EgdsInlineLinkAPI egdsInlineLinkAPI = fragment instanceof EgdsInlineLinkAPI ? (EgdsInlineLinkAPI) fragment : null;
        if (egdsInlineLinkAPI == null) {
            return null;
        }
        LinkAction linkAction = (LinkAction) KotlinStandardKt.find(egdsInlineLinkAPI.getAction().getLinkAction());
        return new SDUIProfileElement.ProfileLink(linkAction != null ? this.resolver.resolve(linkAction) : null, egdsInlineLinkAPI.getText(), toSDUISize(egdsInlineLinkAPI.getSize()));
    }
}
