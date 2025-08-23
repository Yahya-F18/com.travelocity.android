package o33;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.view.C90393j1;
import androidx.view.InterfaceC4149x;
import com.egcomponents.C9494R;
import com.egcomponents.badge.egds.EGDSBadge;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.EGImageLoader;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import com.google.android.flexbox.FlexboxLayout;
import j23.AbstractC36073o;
import java.util.List;
import kotlin.C7538e;
import kotlin.C7540f;
import kotlin.InterfaceC7536d;
import kotlin.InterfaceC7546k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l33.EnumC42950a;
import n33.C53659a;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import vb3.AbstractC77610d;
import x23.EGDSBadgeInfo;
import x23.IconInfo;

/* compiled from: EGImageSlimCardViewHolder.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B_\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010$R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010$R\u0014\u0010\r\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010 R\u0014\u0010\u000e\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\"R\u0014\u0010\u000f\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\"R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, m122960d2 = {"Lo33/d;", "Lj23/o;", "Lo33/f;", "Landroid/view/View;", "view", "Landroid/widget/TextView;", "primaryTextView", "Landroid/view/ViewGroup;", "secondariesContainer", "Landroid/widget/ImageView;", "thumbnailView", "actionIconView", "notificationsIconView", "actionTextView", "actionContainer", "toggleActionContainer", "Lcom/google/android/flexbox/FlexboxLayout;", "badgeContainer", "Landroidx/compose/ui/platform/ComposeView;", "priceComponent", "<init>", "(Landroid/view/View;Landroid/widget/TextView;Landroid/view/ViewGroup;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/TextView;Landroid/view/ViewGroup;Landroid/view/ViewGroup;Lcom/google/android/flexbox/FlexboxLayout;Landroidx/compose/ui/platform/ComposeView;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lo33/f;)V", "", GrowthMobileProviderImpl.MESSAGE, "d", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/view/View;", "e", "Landroid/widget/TextView;", PhoneLaunchActivity.TAG, "Landroid/view/ViewGroup;", "g", "Landroid/widget/ImageView;", "h", "i", "j", "k", "l", "m", "Lcom/google/android/flexbox/FlexboxLayout;", "n", "Landroidx/compose/ui/platform/ComposeView;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o33.d */
/* loaded from: classes3.dex */
public final class C56957d extends AbstractC36073o<InterfaceViewOnClickListenerC56959f> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final View view;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final TextView primaryTextView;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final ViewGroup secondariesContainer;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final ImageView thumbnailView;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final ImageView actionIconView;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final ImageView notificationsIconView;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final TextView actionTextView;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final ViewGroup actionContainer;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final ViewGroup toggleActionContainer;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final FlexboxLayout badgeContainer;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final ComposeView priceComponent;

    /* compiled from: EGImageSlimCardViewHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: o33.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f225631a;

        static {
            int[] iArr = new int[EnumC56955b.values().length];
            try {
                iArr[EnumC56955b.f225612e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC56955b.f225613f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f225631a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C56957d(@NotNull View view, @NotNull TextView primaryTextView, @NotNull ViewGroup secondariesContainer, @NotNull ImageView thumbnailView, @NotNull ImageView actionIconView, @NotNull ImageView notificationsIconView, @NotNull TextView actionTextView, @NotNull ViewGroup actionContainer, @NotNull ViewGroup toggleActionContainer, @NotNull FlexboxLayout badgeContainer, @NotNull ComposeView priceComponent) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(primaryTextView, "primaryTextView");
        Intrinsics.checkNotNullParameter(secondariesContainer, "secondariesContainer");
        Intrinsics.checkNotNullParameter(thumbnailView, "thumbnailView");
        Intrinsics.checkNotNullParameter(actionIconView, "actionIconView");
        Intrinsics.checkNotNullParameter(notificationsIconView, "notificationsIconView");
        Intrinsics.checkNotNullParameter(actionTextView, "actionTextView");
        Intrinsics.checkNotNullParameter(actionContainer, "actionContainer");
        Intrinsics.checkNotNullParameter(toggleActionContainer, "toggleActionContainer");
        Intrinsics.checkNotNullParameter(badgeContainer, "badgeContainer");
        Intrinsics.checkNotNullParameter(priceComponent, "priceComponent");
        this.view = view;
        this.primaryTextView = primaryTextView;
        this.secondariesContainer = secondariesContainer;
        this.thumbnailView = thumbnailView;
        this.actionIconView = actionIconView;
        this.notificationsIconView = notificationsIconView;
        this.actionTextView = actionTextView;
        this.actionContainer = actionContainer;
        this.toggleActionContainer = toggleActionContainer;
        this.badgeContainer = badgeContainer;
        this.priceComponent = priceComponent;
        priceComponent.setViewCompositionStrategy(InterfaceC3552y2.b.f19884b);
        InterfaceC4149x interfaceC4149xM18707a = C90393j1.m18707a(view);
        if (interfaceC4149xM18707a != null) {
            C90393j1.m18708b(priceComponent, interfaceC4149xM18707a);
            C90393j1.m18708b(badgeContainer, interfaceC4149xM18707a);
        }
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceViewOnClickListenerC56959f viewModel) {
        DrawableResource.ResIdHolder resIdHolderM177583c;
        String contentDescription;
        Integer iconId;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.view.setTag(viewModel.getTag());
        this.primaryTextView.setText(viewModel.getPrimary());
        boolean z14 = true;
        this.thumbnailView.setVisibility(viewModel.getThumbnail() != null ? 0 : 8);
        C53659a c53659a = C53659a.f214981a;
        ImageView imageView = this.thumbnailView;
        DrawableResource thumbnail = viewModel.getThumbnail();
        C7540f c7540f = C7540f.f38857a;
        Context context = this.view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        EGImageLoader.DefaultImpls.load$default(c53659a, imageView, thumbnail, c7540f.create(context), null, 8, null);
        ImageView imageView2 = this.notificationsIconView;
        EGIconToggle priceAlertToggle = viewModel.getPriceAlertToggle();
        imageView2.setVisibility((priceAlertToggle != null ? priceAlertToggle.m177583c() : null) != null ? 0 : 8);
        ImageView imageView3 = this.notificationsIconView;
        EGIconToggle priceAlertToggle2 = viewModel.getPriceAlertToggle();
        EnumC56955b status = priceAlertToggle2 != null ? priceAlertToggle2.getStatus() : null;
        int i14 = status == null ? -1 : a.f225631a[status.ordinal()];
        imageView3.setImageTintList(i14 != 1 ? i14 != 2 ? C0149a.getColorStateList(this.view.getContext(), C18515R.color.fill_default) : C0149a.getColorStateList(this.view.getContext(), C18515R.color.neutral__1__300) : C0149a.getColorStateList(this.view.getContext(), C18515R.color.neutral__1__700));
        ImageView imageView4 = this.notificationsIconView;
        EGIconToggle priceAlertToggle3 = viewModel.getPriceAlertToggle();
        EGImageLoader.DefaultImpls.load$default(c53659a, imageView4, priceAlertToggle3 != null ? priceAlertToggle3.m177583c() : null, null, null, 12, null);
        viewModel.trackPriceAlertImpression();
        this.actionIconView.setVisibility(viewModel.getIcon() != null ? 0 : 8);
        this.actionIconView.setImageTintList(viewModel.getIconTheme() == EnumC42950a.f171223f ? C0149a.getColorStateList(this.view.getContext(), C18515R.color.favorite__selected__icon__fill_color) : C0149a.getColorStateList(this.view.getContext(), C18515R.color.fill_default));
        ImageView imageView5 = this.actionIconView;
        DrawableResource.ResIdHolder icon = viewModel.getIcon();
        Context context2 = this.view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        EGImageLoader.DefaultImpls.load$default(c53659a, imageView5, icon, c7540f.create(context2), null, 8, null);
        TextViewExtensionsKt.setTextAndVisibility(this.actionTextView, viewModel.getActionLabel());
        this.secondariesContainer.removeAllViews();
        List<String> secondaries = viewModel.getSecondaries();
        if (secondaries != null) {
            for (String str : secondaries) {
                View viewInflate = C7538e.f38854a.inflate(C9494R.layout.image_slim_card_secondary_text, this.secondariesContainer, false);
                Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView = (TextView) viewInflate;
                textView.setText(str);
                this.secondariesContainer.addView(textView);
            }
        }
        ViewGroup viewGroup = this.secondariesContainer;
        List<String> secondaries2 = viewModel.getSecondaries();
        viewGroup.setVisibility(!(secondaries2 == null || secondaries2.isEmpty()) ? 0 : 8);
        this.badgeContainer.removeAllViews();
        List<EGDSBadgeInfo> badgeList = viewModel.getBadgeList();
        if (badgeList != null) {
            for (EGDSBadgeInfo eGDSBadgeInfo : badgeList) {
                AbstractC77610d type = eGDSBadgeInfo.getType();
                if (type == null) {
                    type = null;
                }
                if (type != null) {
                    View viewM31531a = InterfaceC7546k.a.m31531a(C7538e.f38854a, C9494R.layout.egds_badge, this.badgeContainer, false, 4, null);
                    Intrinsics.m123813h(viewM31531a, "null cannot be cast to non-null type com.egcomponents.badge.egds.EGDSBadge");
                    EGDSBadge eGDSBadge = (EGDSBadge) viewM31531a;
                    eGDSBadge.setEgdsBadgeInfo(eGDSBadgeInfo);
                    this.badgeContainer.addView(eGDSBadge);
                } else {
                    IconInfo iconInfo = eGDSBadgeInfo.getIconInfo();
                    if (iconInfo != null && (iconId = iconInfo.getIconId()) != null) {
                        int iIntValue = iconId.intValue();
                        View viewInflate2 = C7538e.f38854a.inflate(C9494R.layout.icon_title_badge, this.badgeContainer, false);
                        Intrinsics.m123813h(viewInflate2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
                        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate2;
                        ImageView imageView6 = (ImageView) constraintLayout.findViewById(C9494R.id.badge_primary_icon);
                        imageView6.setImageResource(iIntValue);
                        Integer iconTint = eGDSBadgeInfo.getIconInfo().getIconTint();
                        if (iconTint != null && iconTint.intValue() == 0) {
                            iconTint = null;
                        }
                        if (iconTint != null) {
                            imageView6.setImageTintList(C0149a.getColorStateList(imageView6.getContext(), iconTint.intValue()));
                        }
                        ((TextView) constraintLayout.findViewById(C9494R.id.badge_primary_text)).setText(eGDSBadgeInfo.getText());
                        constraintLayout.setContentDescription(eGDSBadgeInfo.getContentDescription());
                        this.badgeContainer.addView(constraintLayout);
                    }
                }
            }
        }
        FlexboxLayout flexboxLayout = this.badgeContainer;
        List<EGDSBadgeInfo> badgeList2 = viewModel.getBadgeList();
        if (badgeList2 != null && !badgeList2.isEmpty()) {
            z14 = false;
        }
        flexboxLayout.setVisibility(z14 ? 8 : 0);
        this.view.setOnClickListener(viewModel);
        ViewGroup viewGroup2 = this.actionContainer;
        viewGroup2.setOnClickListener(viewModel);
        DrawableResource.ResIdHolder icon2 = viewModel.getIcon();
        String contentDescription2 = icon2 != null ? icon2.getContentDescription() : null;
        if (contentDescription2 == null) {
            contentDescription2 = "";
        }
        CharSequence actionLabel = viewModel.getActionLabel();
        String string = actionLabel != null ? actionLabel.toString() : null;
        viewGroup2.setContentDescription(m177590d(contentDescription2 + " " + (string != null ? string : "")));
        ViewGroup viewGroup3 = this.toggleActionContainer;
        viewGroup3.setOnClickListener(viewModel);
        EGIconToggle priceAlertToggle4 = viewModel.getPriceAlertToggle();
        if (priceAlertToggle4 != null && (resIdHolderM177583c = priceAlertToggle4.m177583c()) != null && (contentDescription = resIdHolderM177583c.getContentDescription()) != null) {
            viewGroup3.setContentDescription(m177590d(contentDescription));
        }
        if (viewModel instanceof InterfaceC7536d) {
            this.view.setContentDescription(((InterfaceC7536d) viewModel).getContentDescription());
        } else {
            this.view.setContentDescription(null);
        }
    }

    /* renamed from: d */
    public final String m177590d(String message) {
        String string = this.view.getContext().getString(C9671R.string.accessibility_cont_desc_role_button);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return message + " " + string;
    }
}
