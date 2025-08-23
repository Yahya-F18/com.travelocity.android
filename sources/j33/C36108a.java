package j33;

import a53.C0274c;
import a53.InterfaceC0275d;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.C90393j1;
import androidx.view.InterfaceC4149x;
import com.egcomponents.C9494R;
import com.egcomponents.badge.egds.EGDSBadge;
import com.expedia.android.design.component.UDSAspectRatio;
import com.expedia.android.design.component.UDSFullBleedImageCard;
import com.expedia.android.design.component.UDSScrim;
import com.expedia.android.design.extensions.ImageViewExtensionsKt;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.EGImageLoader;
import com.expediagroup.egds.components.core.views.EGDSButton;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.google.android.flexbox.FlexboxLayout;
import e53.EnumC24123c;
import j23.AbstractC36073o;
import j23.C36077s;
import java.util.List;
import kotlin.C7538e;
import kotlin.C7540f;
import kotlin.Function0;
import kotlin.InterfaceC7536d;
import kotlin.InterfaceC7546k;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n33.C53659a;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p423m3.C46013a;
import p423m3.C46023c1;
import p438n3.C53645j;
import p658v0.C76975c;
import q23.InterfaceViewOnClickListenerC61881c;
import v43.C77262a;
import vb3.AbstractC77610d;
import x23.EGDSBadgeInfo;
import x23.IconInfo;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: EGFullBleedImageCardViewHolder.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B_\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b$\u0010 J\u0017\u0010%\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b%\u0010 J\u001f\u0010)\u001a\u00020\u001b2\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&H\u0002¢\u0006\u0004\b)\u0010*J\u0019\u0010-\u001a\u00020\u001b2\b\u0010,\u001a\u0004\u0018\u00010+H\u0003¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010/R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00100R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00100R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00103R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u000e\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00100R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00109R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010:R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R(\u0010C\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b)\u0010>\u0012\u0004\bA\u0010B\u001a\u0004\b1\u0010?\"\u0004\b;\u0010@¨\u0006D"}, m122960d2 = {"Lj33/a;", "Lj23/o;", "Lj33/c;", "Landroid/view/View;", "view", "Landroid/widget/TextView;", "primaryTextView", "secondaryTextView", "Lcom/expedia/android/design/component/UDSFullBleedImageCard;", "udsFullBleedCard", "Lcom/expedia/android/design/component/UDSScrim;", "scrim", "Lcom/google/android/flexbox/FlexboxLayout;", "badgeContainer", "tripsViewContentItemPrimary", "Landroid/widget/ImageView;", "timerIconView", "Lcom/expediagroup/egds/components/core/views/EGDSButton;", "inviteButton", "Landroidx/compose/ui/platform/ComposeView;", "enrichedSecondariesComposeView", "Landroidx/recyclerview/widget/RecyclerView;", "lobBadgeRecyclerView", "<init>", "(Landroid/view/View;Landroid/widget/TextView;Landroid/widget/TextView;Lcom/expedia/android/design/component/UDSFullBleedImageCard;Lcom/expedia/android/design/component/UDSScrim;Lcom/google/android/flexbox/FlexboxLayout;Landroid/widget/TextView;Landroid/widget/ImageView;Lcom/expediagroup/egds/components/core/views/EGDSButton;Landroidx/compose/ui/platform/ComposeView;Landroidx/recyclerview/widget/RecyclerView;)V", "Lcom/expedia/android/design/component/UDSAspectRatio;", ImageElement.JSON_PROPERTY_ASPECT_RATIO, "", "m", "(Lcom/expedia/android/design/component/UDSAspectRatio;)V", "viewModel", "e", "(Lj33/c;)V", "Lm3/a;", PhoneLaunchActivity.TAG, "()Lm3/a;", "h", "l", "", "La53/d;", "enrichedSecondaries", "o", "(Ljava/util/List;)V", "Le53/c;", "layoutTheme", "d", "(Le53/c;)V", "Landroid/view/View;", "Landroid/widget/TextView;", "g", "Lcom/expedia/android/design/component/UDSFullBleedImageCard;", "Lcom/expedia/android/design/component/UDSScrim;", "i", "Lcom/google/android/flexbox/FlexboxLayout;", "j", "k", "Landroid/widget/ImageView;", "Lcom/expediagroup/egds/components/core/views/EGDSButton;", "Landroidx/compose/ui/platform/ComposeView;", "n", "Landroidx/recyclerview/widget/RecyclerView;", "Lj23/s;", "Lj23/s;", "()Lj23/s;", "(Lj23/s;)V", "getBadgeAdapter$annotations", "()V", "badgeAdapter", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: j33.a */
/* loaded from: classes3.dex */
public final class C36108a extends AbstractC36073o<InterfaceViewOnClickListenerC36110c> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final View view;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final TextView primaryTextView;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final TextView secondaryTextView;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final UDSFullBleedImageCard udsFullBleedCard;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final UDSScrim scrim;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final FlexboxLayout badgeContainer;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final TextView tripsViewContentItemPrimary;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final ImageView timerIconView;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final EGDSButton inviteButton;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final ComposeView enrichedSecondariesComposeView;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final RecyclerView lobBadgeRecyclerView;

    /* renamed from: o, reason: from kotlin metadata */
    public C36077s badgeAdapter;

    /* compiled from: EGFullBleedImageCardViewHolder.kt */
    @Metadata(m122959d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"j33/a$a", "Lm3/a;", "Landroid/view/View;", "host", "Ln3/j;", "info", "", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Ln3/j;)V", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j33.a$a */
    public static final class a extends C46013a {
        public a() {
        }

        @Override // p423m3.C46013a
        public void onInitializeAccessibilityNodeInfo(View host, C53645j info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            info.m168159P0(C36108a.this.enrichedSecondariesComposeView);
            super.onInitializeAccessibilityNodeInfo(host, info);
        }
    }

    /* compiled from: EGFullBleedImageCardViewHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j33.a$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<InterfaceC0275d> f138525d;

        /* compiled from: EGFullBleedImageCardViewHolder.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: j33.a$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List<InterfaceC0275d> f138526d;

            /* JADX WARN: Multi-variable type inference failed */
            public a(List<? extends InterfaceC0275d> list) {
                this.f138526d = list;
            }

            /* renamed from: a */
            public final void m108077a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1108241066, i14, -1, "com.egcomponents.fullbleedimage.EGFullBleedImageCardViewHolder.setupEnrichedSecondaries.<anonymous>.<anonymous> (EGFullBleedImageCardViewHolder.kt:173)");
                }
                C0274c.m779c(this.f138526d, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m108077a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends InterfaceC0275d> list) {
            this.f138525d = list;
        }

        /* renamed from: a */
        public final void m108076a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1919573380, i14, -1, "com.egcomponents.fullbleedimage.EGFullBleedImageCardViewHolder.setupEnrichedSecondaries.<anonymous> (EGFullBleedImageCardViewHolder.kt:172)");
            }
            Function0.m31516e(C76975c.m241308e(1108241066, true, new a(this.f138525d), interfaceC3048a, 54), interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m108076a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36108a(@NotNull View view, @NotNull TextView primaryTextView, @NotNull TextView secondaryTextView, @NotNull UDSFullBleedImageCard udsFullBleedCard, @NotNull UDSScrim scrim, @NotNull FlexboxLayout badgeContainer, @NotNull TextView tripsViewContentItemPrimary, @NotNull ImageView timerIconView, @NotNull EGDSButton inviteButton, @NotNull ComposeView enrichedSecondariesComposeView, @NotNull RecyclerView lobBadgeRecyclerView) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(primaryTextView, "primaryTextView");
        Intrinsics.checkNotNullParameter(secondaryTextView, "secondaryTextView");
        Intrinsics.checkNotNullParameter(udsFullBleedCard, "udsFullBleedCard");
        Intrinsics.checkNotNullParameter(scrim, "scrim");
        Intrinsics.checkNotNullParameter(badgeContainer, "badgeContainer");
        Intrinsics.checkNotNullParameter(tripsViewContentItemPrimary, "tripsViewContentItemPrimary");
        Intrinsics.checkNotNullParameter(timerIconView, "timerIconView");
        Intrinsics.checkNotNullParameter(inviteButton, "inviteButton");
        Intrinsics.checkNotNullParameter(enrichedSecondariesComposeView, "enrichedSecondariesComposeView");
        Intrinsics.checkNotNullParameter(lobBadgeRecyclerView, "lobBadgeRecyclerView");
        this.view = view;
        this.primaryTextView = primaryTextView;
        this.secondaryTextView = secondaryTextView;
        this.udsFullBleedCard = udsFullBleedCard;
        this.scrim = scrim;
        this.badgeContainer = badgeContainer;
        this.tripsViewContentItemPrimary = tripsViewContentItemPrimary;
        this.timerIconView = timerIconView;
        this.inviteButton = inviteButton;
        this.enrichedSecondariesComposeView = enrichedSecondariesComposeView;
        this.lobBadgeRecyclerView = lobBadgeRecyclerView;
        enrichedSecondariesComposeView.setViewCompositionStrategy(InterfaceC3552y2.b.f19884b);
        InterfaceC4149x interfaceC4149xM18707a = C90393j1.m18707a(view);
        if (interfaceC4149xM18707a != null) {
            C90393j1.m18708b(enrichedSecondariesComposeView, interfaceC4149xM18707a);
        }
    }

    @SuppressLint({"ResourceType"})
    /* renamed from: d */
    public final void m108067d(EnumC24123c layoutTheme) {
        int iM242521a;
        int iM242521a2;
        Resources resources = this.view.getContext().getResources();
        EnumC24123c enumC24123c = EnumC24123c.f85172e;
        if (layoutTheme == enumC24123c) {
            Intrinsics.m123812g(resources);
            iM242521a = C77262a.m242521a(resources, C18515R.dimen.spacing__2x);
        } else {
            iM242521a = 0;
        }
        if (layoutTheme == enumC24123c) {
            Intrinsics.m123812g(resources);
            iM242521a2 = C77262a.m242521a(resources, C18515R.dimen.spacing__1x);
        } else {
            iM242521a2 = 0;
        }
        this.badgeContainer.setPadding(iM242521a2, iM242521a, 0, 0);
        this.inviteButton.setPadding(0, iM242521a, iM242521a, 0);
        this.primaryTextView.setPadding(iM242521a2, 0, iM242521a2, 0);
        this.enrichedSecondariesComposeView.setPadding(iM242521a2, 0, iM242521a2, 0);
        this.timerIconView.setPadding(iM242521a2, 0, 0, 0);
        this.tripsViewContentItemPrimary.setPadding(0, 0, iM242521a2, 0);
        this.lobBadgeRecyclerView.setPadding(iM242521a2, 0, iM242521a2, 0);
    }

    @Override // j23.AbstractC36073o
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceViewOnClickListenerC36110c viewModel) throws Resources.NotFoundException {
        Integer iconId;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        TextViewExtensionsKt.setTextAndVisibility(this.primaryTextView, viewModel.getPrimaryText());
        m108071h(viewModel);
        TextViewExtensionsKt.setTextAndVisibility(this.tripsViewContentItemPrimary, viewModel.getTripsViewContentItemPrimaryText());
        ImageView imageView = this.timerIconView;
        DrawableResource.ResIdHolder timerIcon = viewModel.getTimerIcon();
        ImageViewExtensionsKt.setImageResourceAndVisibility(imageView, timerIcon != null ? Integer.valueOf(timerIcon.getId()) : null);
        ImageView imageView2 = this.timerIconView;
        DrawableResource.ResIdHolder timerIcon2 = viewModel.getTimerIcon();
        imageView2.setContentDescription(timerIcon2 != null ? timerIcon2.getContentDescription() : null);
        C53659a c53659a = C53659a.f214981a;
        ImageView imageView3 = this.udsFullBleedCard.getImageView();
        DrawableResource image = viewModel.getImage();
        C7540f c7540f = C7540f.f38857a;
        Context context = this.view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        EGImageLoader.DefaultImpls.load$default(c53659a, imageView3, image, c7540f.create(context), null, 8, null);
        m108074n((this.badgeAdapter == null || m108070g().getLayoutTheme() != viewModel.getLayoutTheme()) ? new C36077s(viewModel.getLayoutTheme()) : m108070g());
        this.lobBadgeRecyclerView.setAdapter(m108070g());
        m108070g().submitList(viewModel.getBadges());
        ViewExtensionsKt.setVisibility(this.scrim, viewModel.getShowScrim());
        this.view.setEnabled(viewModel.isEnabled());
        this.view.setOnClickListener(viewModel);
        this.view.setTag(viewModel.getTag());
        boolean z14 = true;
        this.view.setImportantForAccessibility(viewModel.getImportantForAccessibility() ? 1 : 4);
        if (viewModel instanceof InterfaceC7536d) {
            this.view.setContentDescription(((InterfaceC7536d) viewModel).getContentDescription());
        }
        this.badgeContainer.removeAllViews();
        List<EGDSBadgeInfo> topBadges = viewModel.getTopBadges();
        if (topBadges != null) {
            for (EGDSBadgeInfo eGDSBadgeInfo : topBadges) {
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
                        View viewInflate = C7538e.f38854a.inflate(C9494R.layout.icon_title_badge, this.badgeContainer, false);
                        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
                        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                        ImageView imageView4 = (ImageView) constraintLayout.findViewById(C9494R.id.badge_primary_icon);
                        imageView4.setImageResource(iIntValue);
                        Integer iconTint = eGDSBadgeInfo.getIconInfo().getIconTint();
                        if (iconTint != null && iconTint.intValue() == 0) {
                            iconTint = null;
                        }
                        if (iconTint != null) {
                            imageView4.setImageTintList(C0149a.getColorStateList(imageView4.getContext(), iconTint.intValue()));
                        }
                        ((TextView) constraintLayout.findViewById(C9494R.id.badge_primary_text)).setText(eGDSBadgeInfo.getText());
                        constraintLayout.setContentDescription(eGDSBadgeInfo.getContentDescription());
                        this.badgeContainer.addView(constraintLayout);
                    }
                }
            }
        }
        FlexboxLayout flexboxLayout = this.badgeContainer;
        List<EGDSBadgeInfo> topBadges2 = viewModel.getTopBadges();
        if (topBadges2 != null && !topBadges2.isEmpty()) {
            z14 = false;
        }
        flexboxLayout.setVisibility(z14 ? 8 : 0);
        m108072l(viewModel);
    }

    @NotNull
    /* renamed from: f */
    public final C46013a m108069f() {
        return new a();
    }

    @NotNull
    /* renamed from: g */
    public final C36077s m108070g() {
        C36077s c36077s = this.badgeAdapter;
        if (c36077s != null) {
            return c36077s;
        }
        Intrinsics.m123828w("badgeAdapter");
        return null;
    }

    /* renamed from: h */
    public final void m108071h(InterfaceViewOnClickListenerC36110c viewModel) {
        m108067d(viewModel.getLayoutTheme());
        if (viewModel.getLayoutTheme() != EnumC24123c.f85172e) {
            this.primaryTextView.setTextAppearance(C18515R.style.TextScrimBottomDisplayTitle);
            ViewExtensionsKt.setVisibility(this.enrichedSecondariesComposeView, false);
            TextViewExtensionsKt.setTextAndVisibility(this.secondaryTextView, viewModel.getSecondaryText());
        } else {
            this.primaryTextView.setTextAppearance(C18515R.style.TextTypographyHeading600);
            ViewExtensionsKt.setVisibility(this.secondaryTextView, false);
            m108075o(viewModel.getEnrichedSecondaries());
            C46023c1.m145021n0(this.inviteButton, m108069f());
        }
    }

    /* renamed from: l */
    public final void m108072l(InterfaceViewOnClickListenerC36110c viewModel) throws Resources.NotFoundException {
        String contentDescription;
        CharSequence accessibility;
        DrawableResource.ResIdHolder image;
        DrawableResource.ResIdHolder image2;
        if (viewModel.getInviteButton() == null) {
            this.inviteButton.setVisibility(8);
            return;
        }
        boolean z14 = false;
        this.inviteButton.setVisibility(0);
        EGDSButton eGDSButton = this.inviteButton;
        InterfaceViewOnClickListenerC61881c inviteButton = viewModel.getInviteButton();
        if (inviteButton != null && inviteButton.getEnabled()) {
            z14 = true;
        }
        eGDSButton.setEnabled(z14);
        AbstractC82441k.Overlay overlay = viewModel.getLayoutTheme() == EnumC24123c.f85172e ? new AbstractC82441k.Overlay(EnumC82438h.f340252f) : new AbstractC82441k.Overlay(EnumC82438h.f340253g);
        EGDSButton eGDSButton2 = this.inviteButton;
        InterfaceViewOnClickListenerC61881c inviteButton2 = viewModel.getInviteButton();
        int id4 = (inviteButton2 == null || (image2 = inviteButton2.getImage()) == null) ? C18515R.drawable.icon__person_add : image2.getId();
        InterfaceViewOnClickListenerC61881c inviteButton3 = viewModel.getInviteButton();
        CharSequence charSequence = "";
        if (inviteButton3 == null || (image = inviteButton3.getImage()) == null || (contentDescription = image.getContentDescription()) == null) {
            contentDescription = "";
        }
        AbstractC82436f.Leading leading = new AbstractC82436f.Leading(id4, contentDescription);
        InterfaceViewOnClickListenerC61881c inviteButton4 = viewModel.getInviteButton();
        eGDSButton2.m46576d(new EGDSButtonAttributes(overlay, leading, String.valueOf(inviteButton4 != null ? inviteButton4.getText() : null), false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null));
        EGDSButton eGDSButton3 = this.inviteButton;
        InterfaceViewOnClickListenerC61881c inviteButton5 = viewModel.getInviteButton();
        if (inviteButton5 != null && (accessibility = inviteButton5.getAccessibility()) != null) {
            charSequence = accessibility;
        }
        eGDSButton3.setContentDescription(charSequence);
        this.inviteButton.setOnClickListener(viewModel.getInviteButton());
    }

    /* renamed from: m */
    public final void m108073m(@NotNull UDSAspectRatio aspectRatio) {
        Intrinsics.checkNotNullParameter(aspectRatio, "aspectRatio");
        this.udsFullBleedCard.setAspectRatio(aspectRatio);
    }

    /* renamed from: n */
    public final void m108074n(@NotNull C36077s c36077s) {
        Intrinsics.checkNotNullParameter(c36077s, "<set-?>");
        this.badgeAdapter = c36077s;
    }

    /* renamed from: o */
    public final void m108075o(List<? extends InterfaceC0275d> enrichedSecondaries) {
        ViewExtensionsKt.setVisibility(this.enrichedSecondariesComposeView, true);
        this.enrichedSecondariesComposeView.setContent(C76975c.m241306c(1919573380, true, new b(enrichedSecondaries)));
    }
}
