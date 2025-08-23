package r43;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.egcomponents.C9494R;
import com.expedia.android.design.component.UDSLink;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p43.InterfaceViewOnClickListenerC59475d;
import s43.C67912b;
import s43.C67913c;

/* compiled from: StepIndicatorItemViewHolder.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ/\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u0014\u0010 \u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001aR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010#¨\u0006+"}, m122960d2 = {"Lr43/b;", "Lr43/c;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Ls43/c;", "stepIndicatorItemVM", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls43/c;)V", "Ls43/b;", "d", "(Ls43/b;)V", "e", "itemView", "", "stepCount", "firstItemStartPadding", "lastItemEndPadding", PhoneLaunchActivity.TAG, "(Landroid/view/View;III)V", "Landroid/widget/LinearLayout;", "Landroid/widget/LinearLayout;", "stepHeading", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "stepHeadingTitle", "stepHeadingDivider", "g", "stepHeadingOrigin", "h", "stepHeadingDestination", "Landroid/widget/ImageView;", "i", "Landroid/widget/ImageView;", "stepHeadingOriginDestinationDivider", "Lcom/expedia/android/design/component/UDSLink;", "j", "Lcom/expedia/android/design/component/UDSLink;", "changeFlight", "k", "stepIndicatorChevronRight", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: r43.b */
/* loaded from: classes3.dex */
public final class C63662b extends AbstractC63663c {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final LinearLayout stepHeading;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final TextView stepHeadingTitle;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final TextView stepHeadingDivider;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final TextView stepHeadingOrigin;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final TextView stepHeadingDestination;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final ImageView stepHeadingOriginDestinationDivider;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final UDSLink changeFlight;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final ImageView stepIndicatorChevronRight;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C63662b(@NotNull View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(C9494R.id.stepHeading);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.stepHeading = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = view.findViewById(C9494R.id.stepHeadingTitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.stepHeadingTitle = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(C9494R.id.stepHeadingDivider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.stepHeadingDivider = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(C9494R.id.stepHeadingOrigin);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.stepHeadingOrigin = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(C9494R.id.stepHeadingDestination);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.stepHeadingDestination = (TextView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(C9494R.id.stepHeadingOriginDestinationDivider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.stepHeadingOriginDestinationDivider = (ImageView) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(C9494R.id.changeFlight);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.changeFlight = (UDSLink) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(C9494R.id.stepIndicatorChevronRight);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.stepIndicatorChevronRight = (ImageView) viewFindViewById8;
    }

    /* renamed from: c */
    public static final void m198210c(C67913c c67913c, C63662b c63662b, View view) {
        c67913c.getData().onClick(view);
        ((C67912b) c67913c).m213189f().onNext(Integer.valueOf(c63662b.getBindingAdapterPosition()));
    }

    @Override // r43.AbstractC63663c
    /* renamed from: a */
    public void mo198211a(@NotNull final C67913c stepIndicatorItemVM) {
        Intrinsics.checkNotNullParameter(stepIndicatorItemVM, "stepIndicatorItemVM");
        InterfaceViewOnClickListenerC59475d data = stepIndicatorItemVM.getData();
        this.stepHeadingTitle.setText(data.getTitle());
        if (stepIndicatorItemVM.getData().getOrigin().length() > 0) {
            this.stepHeadingOrigin.setVisibility(0);
            this.stepHeadingDestination.setVisibility(0);
            this.stepHeadingOriginDestinationDivider.setVisibility(0);
            this.stepHeadingDivider.setVisibility(0);
            this.stepHeadingOrigin.setText(data.getOrigin());
            this.stepHeadingDestination.setText(data.getDestination());
            DrawableResource.ResIdHolder dividerIcon = data.getDividerIcon();
            Integer numValueOf = dividerIcon != null ? Integer.valueOf(dividerIcon.getId()) : null;
            if (numValueOf != null) {
                Drawable drawable = C0149a.getDrawable(this.itemView.getContext(), numValueOf.intValue());
                Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
                if (drawableMutate != null) {
                    drawableMutate.setTint(this.itemView.getContext().getColor(C18515R.color.typography__heading_300__text_color));
                }
                this.stepHeadingOriginDestinationDivider.setImageDrawable(drawableMutate);
            }
        }
        C67912b c67912b = (C67912b) stepIndicatorItemVM;
        m198212d(c67912b);
        this.stepHeading.setContentDescription(data.getA11yTitle());
        if (data.getSubTitle().length() > 0) {
            this.changeFlight.setText(data.getSubTitle());
            this.changeFlight.setContentDescription(data.getA11ySubTitle());
            this.changeFlight.setVisibility(0);
            this.changeFlight.setOnClickListener(new View.OnClickListener() { // from class: r43.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C63662b.m198210c(stepIndicatorItemVM, this, view);
                }
            });
        } else {
            this.changeFlight.setVisibility(8);
        }
        if (getBindingAdapterPosition() == stepIndicatorItemVM.getStepCount() - 1) {
            this.stepIndicatorChevronRight.setVisibility(8);
        } else {
            this.stepIndicatorChevronRight.setVisibility(0);
        }
        m198213e(c67912b);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        m198214f(itemView, stepIndicatorItemVM.getStepCount(), stepIndicatorItemVM.getFirstItemStartPadding(), stepIndicatorItemVM.getLastItemEndPadding());
    }

    /* renamed from: d */
    public final void m198212d(C67912b stepIndicatorItemVM) {
        if (stepIndicatorItemVM.getData().isSelected()) {
            this.stepHeadingTitle.setTextAppearance(C18515R.style.TextTypographyHeading04);
            this.stepHeadingDivider.setTextAppearance(C18515R.style.TextTypographyHeading04);
            this.stepHeadingOrigin.setTextAppearance(C18515R.style.TextTypographyHeading04);
            this.stepHeadingDestination.setTextAppearance(C18515R.style.TextTypographyHeading04);
        } else {
            this.stepHeadingTitle.setTextAppearance(C18515R.style.TextTypographyBody01);
            this.stepHeadingDivider.setTextAppearance(C18515R.style.TextTypographyBody01);
            this.stepHeadingOrigin.setTextAppearance(C18515R.style.TextTypographyBody01);
            this.stepHeadingDestination.setTextAppearance(C18515R.style.TextTypographyBody01);
        }
        this.stepHeadingTitle.setTextColor(this.itemView.getContext().getColor(C18515R.color.typography__heading_300__text_color));
        this.stepHeadingDivider.setTextColor(this.itemView.getContext().getColor(C18515R.color.typography__heading_300__text_color));
        this.stepHeadingOrigin.setTextColor(this.itemView.getContext().getColor(C18515R.color.typography__heading_300__text_color));
        this.stepHeadingDestination.setTextColor(this.itemView.getContext().getColor(C18515R.color.typography__heading_300__text_color));
    }

    /* renamed from: e */
    public final void m198213e(C67912b stepIndicatorItemVM) {
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        Intrinsics.m123813h(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        RecyclerView.C4679q c4679q = (RecyclerView.C4679q) layoutParams;
        ((ViewGroup.MarginLayoutParams) c4679q).topMargin = stepIndicatorItemVM.getItemMargin();
        this.itemView.setLayoutParams(c4679q);
    }

    /* renamed from: f */
    public final void m198214f(View itemView, int stepCount, int firstItemStartPadding, int lastItemEndPadding) {
        int bindingAdapterPosition = getBindingAdapterPosition();
        if (bindingAdapterPosition == 0) {
            itemView.setPadding(firstItemStartPadding, 0, 0, 0);
        } else if (bindingAdapterPosition == stepCount - 1) {
            itemView.setPadding(0, 0, lastItemEndPadding, 0);
        } else {
            itemView.setPadding(0, 0, 0, 0);
        }
    }
}
