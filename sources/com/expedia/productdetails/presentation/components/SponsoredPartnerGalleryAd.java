package com.expedia.productdetails.presentation.components;

import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expedia.productdetails.template.ProductDetailsComponent;
import com.expedia.productdetails.template.ProductDetailsComponentId;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import java.util.Iterator;
import js2.AbstractC37958f;
import js2.AbstractC37959g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SponsoredPartnerGalleryAd.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0001¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00182\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001e\u001a\u00020\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010#\u001a\u00020\"8\u0016X\u0096D¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%¨\u0006&"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/components/SponsoredPartnerGalleryAd;", "Lcom/expedia/productdetails/template/ProductDetailsComponent;", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Lcom/expedia/productdetails/data/UniversalDetailsState;", "detailsState", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailsParamState", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", "ComponentView", "(Landroidx/compose/ui/Modifier;Ln0/d3;Ln0/d3;Lah1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ljs2/g;", "interaction", "onSponsoredContentInteraction$product_details_release", "(Ljs2/g;Lkotlin/jvm/functions/Function1;)V", "onSponsoredContentInteraction", "Ljs2/f;", "action", "onSponsoredContentAction$product_details_release", "(Ljs2/f;Lkotlin/jvm/functions/Function1;)V", "onSponsoredContentAction", "Lcom/expedia/productdetails/template/ProductDetailsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lcom/expedia/productdetails/template/ProductDetailsComponentId;", "getIdentifier", "()Lcom/expedia/productdetails/template/ProductDetailsComponentId;", "", "isEnabled", "Z", "()Z", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class SponsoredPartnerGalleryAd extends ProductDetailsComponent {
    public static final int $stable = 0;

    @NotNull
    private final ProductDetailsComponentId identifier = ProductDetailsComponentId.SPONSORED_AD_GALLERY;
    private final boolean isEnabled = true;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComponentView$lambda$4$lambda$1$lambda$0(SponsoredPartnerGalleryAd sponsoredPartnerGalleryAd, Function1 function1, AbstractC37959g sponsoredContentInteraction) {
        Intrinsics.checkNotNullParameter(sponsoredContentInteraction, "sponsoredContentInteraction");
        sponsoredPartnerGalleryAd.onSponsoredContentInteraction$product_details_release(sponsoredContentInteraction, function1);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComponentView$lambda$4$lambda$3$lambda$2(SponsoredPartnerGalleryAd sponsoredPartnerGalleryAd, Function1 function1, AbstractC37958f sponsoredContentAction) {
        Intrinsics.checkNotNullParameter(sponsoredContentAction, "sponsoredContentAction");
        sponsoredPartnerGalleryAd.onSponsoredContentAction$product_details_release(sponsoredContentAction, function1);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01a5  */
    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void ComponentView(@org.jetbrains.annotations.NotNull androidx.compose.p019ui.Modifier r21, @org.jetbrains.annotations.NotNull kotlin.InterfaceC53426d3<com.expedia.productdetails.data.UniversalDetailsState> r22, @org.jetbrains.annotations.NotNull kotlin.InterfaceC53426d3<com.expedia.productdetails.data.UniversalDetailsInputState> r23, @org.jetbrains.annotations.NotNull ah1.ChoreographyConfig r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.productdetails.presentation.ProductDetailsAction, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, int r27) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.productdetails.presentation.components.SponsoredPartnerGalleryAd.ComponentView(androidx.compose.ui.Modifier, n0.d3, n0.d3, ah1.d, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int):void");
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    @NotNull
    public ProductDetailsComponentId getIdentifier() {
        return this.identifier;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    /* renamed from: isEnabled, reason: from getter */
    public boolean getIsEnabled() {
        return this.isEnabled;
    }

    public final void onSponsoredContentAction$product_details_release(@NotNull AbstractC37958f action, @NotNull Function1<? super ProductDetailsAction, Unit> onAction) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        if (action instanceof AbstractC37958f.BeaconCallback) {
            onAction.invoke(new ProductDetailsAction.FireMesoBeacon(((AbstractC37958f.BeaconCallback) action).getUrl()));
        } else if (action instanceof AbstractC37958f.GamBeaconCallback) {
            Iterator<T> it = ((AbstractC37958f.GamBeaconCallback) action).m113779a().iterator();
            while (it.hasNext()) {
                onAction.invoke(new ProductDetailsAction.FireMesoBeacon((String) it.next()));
            }
        }
    }

    public final void onSponsoredContentInteraction$product_details_release(@NotNull AbstractC37959g interaction, @NotNull Function1<? super ProductDetailsAction, Unit> onAction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        if (interaction instanceof AbstractC37959g.LinkActionInteraction) {
            onAction.invoke(new ProductDetailsAction.NavigateToLink(((AbstractC37959g.LinkActionInteraction) interaction).getAction().getResource().getValue()));
        }
    }
}
