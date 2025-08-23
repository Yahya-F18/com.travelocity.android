package e43;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.egcomponents.badge.BadgeWidget;
import com.expedia.android.design.component.dialog.UDSDialog;
import com.expedia.android.design.component.dialog.UDSGridDialog;
import com.expedia.android.design.component.dialog.helper.UDSDialogDefaultHelper;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import io.ably.lib.transport.Defaults;
import j23.C36079u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C7550o;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import x23.BadgeInfo;

/* compiled from: PriceTableRowViewHolder.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00182\u0006\u0010\u001a\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ9\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0018\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u001d0\u00182\u0006\u0010\u001a\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\"R\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010$R\u0014\u0010\f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010&R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006,"}, m122960d2 = {"Le43/h0;", "Le43/q0;", "Landroid/view/View;", Defaults.ABLY_VERSION_PARAM, "Landroid/widget/ImageView;", "leadingGraphicView", "Landroid/widget/TextView;", "nameTextView", "Lj23/u;", "nameSecondaryTextAdapter", "additionalInfoIcon", "enrichedValueTextView", "enrichedValueSecondaryTextAdapter", "Lcom/egcomponents/badge/BadgeWidget;", "badge", "<init>", "(Landroid/view/View;Landroid/widget/ImageView;Landroid/widget/TextView;Lj23/u;Landroid/widget/ImageView;Landroid/widget/TextView;Lj23/u;Lcom/egcomponents/badge/BadgeWidget;)V", "Le43/x;", "item", "", "m", "(Le43/x;)V", "", "primary", "", "enrichedSecondaries", "closeLabel", "w", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "Lkotlin/Pair;", "y", "d", "Landroid/view/View;", "e", "Landroid/widget/ImageView;", PhoneLaunchActivity.TAG, "Landroid/widget/TextView;", "g", "Lj23/u;", "h", "i", "j", "k", "Lcom/egcomponents/badge/BadgeWidget;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e43.h0 */
/* loaded from: classes3.dex */
public final class C23959h0 extends AbstractC23977q0 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final View v;

    /* renamed from: e, reason: from kotlin metadata */
    public final ImageView leadingGraphicView;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final TextView nameTextView;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C36079u nameSecondaryTextAdapter;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final ImageView additionalInfoIcon;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final TextView enrichedValueTextView;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C36079u enrichedValueSecondaryTextAdapter;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final BadgeWidget badge;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23959h0(@NotNull View v14, ImageView imageView, @NotNull TextView nameTextView, @NotNull C36079u nameSecondaryTextAdapter, @NotNull ImageView additionalInfoIcon, @NotNull TextView enrichedValueTextView, @NotNull C36079u enrichedValueSecondaryTextAdapter, @NotNull BadgeWidget badge) {
        super(v14, null);
        Intrinsics.checkNotNullParameter(v14, "v");
        Intrinsics.checkNotNullParameter(nameTextView, "nameTextView");
        Intrinsics.checkNotNullParameter(nameSecondaryTextAdapter, "nameSecondaryTextAdapter");
        Intrinsics.checkNotNullParameter(additionalInfoIcon, "additionalInfoIcon");
        Intrinsics.checkNotNullParameter(enrichedValueTextView, "enrichedValueTextView");
        Intrinsics.checkNotNullParameter(enrichedValueSecondaryTextAdapter, "enrichedValueSecondaryTextAdapter");
        Intrinsics.checkNotNullParameter(badge, "badge");
        this.v = v14;
        this.leadingGraphicView = imageView;
        this.nameTextView = nameTextView;
        this.nameSecondaryTextAdapter = nameSecondaryTextAdapter;
        this.additionalInfoIcon = additionalInfoIcon;
        this.enrichedValueTextView = enrichedValueTextView;
        this.enrichedValueSecondaryTextAdapter = enrichedValueSecondaryTextAdapter;
        this.badge = badge;
    }

    /* renamed from: n */
    public static final void m70439n(C23959h0 c23959h0, PriceAdditionInformation priceAdditionInformation, View view) {
        String primary = priceAdditionInformation.getPrimary();
        List<Pair<String, String>> listM70425b = priceAdditionInformation.m70425b();
        if (listM70425b == null) {
            listM70425b = C41063f.m123527n();
        }
        c23959h0.m70450y(primary, listM70425b, priceAdditionInformation.getCloseLabel());
        InterfaceC23962j infoIconListener = priceAdditionInformation.getInfoIconListener();
        if (infoIconListener != null) {
            infoIconListener.infoIconClicked();
        }
    }

    /* renamed from: o */
    public static final void m70440o(C23959h0 c23959h0, PriceAdditionInformation priceAdditionInformation, View view) {
        String primary = priceAdditionInformation.getPrimary();
        List<Pair<String, String>> listM70425b = priceAdditionInformation.m70425b();
        if (listM70425b == null) {
            listM70425b = C41063f.m123527n();
        }
        c23959h0.m70450y(primary, listM70425b, priceAdditionInformation.getCloseLabel());
    }

    /* renamed from: p */
    public static final void m70441p(C23959h0 c23959h0, PriceAdditionInformation priceAdditionInformation, View view) {
        String primary = priceAdditionInformation.getPrimary();
        List<Pair<String, String>> listM70425b = priceAdditionInformation.m70425b();
        if (listM70425b == null) {
            listM70425b = C41063f.m123527n();
        }
        c23959h0.m70450y(primary, listM70425b, priceAdditionInformation.getCloseLabel());
    }

    /* renamed from: q */
    public static final void m70442q(C23959h0 c23959h0, PriceTableAdditionInformation priceTableAdditionInformation, View view) {
        c23959h0.m70450y(priceTableAdditionInformation.getPrimary(), priceTableAdditionInformation.m70463c(), priceTableAdditionInformation.getCloseLabel());
        InterfaceC23962j infoIconListener = priceTableAdditionInformation.getInfoIconListener();
        if (infoIconListener != null) {
            infoIconListener.infoIconClicked();
        }
    }

    /* renamed from: r */
    public static final void m70443r(C23959h0 c23959h0, PriceTableAdditionInformation priceTableAdditionInformation, View view) {
        c23959h0.m70450y(priceTableAdditionInformation.getPrimary(), priceTableAdditionInformation.m70463c(), priceTableAdditionInformation.getCloseLabel());
    }

    /* renamed from: s */
    public static final void m70444s(C23959h0 c23959h0, PriceTableAdditionInformation priceTableAdditionInformation, View view) {
        c23959h0.m70450y(priceTableAdditionInformation.getPrimary(), priceTableAdditionInformation.m70463c(), priceTableAdditionInformation.getCloseLabel());
    }

    /* renamed from: t */
    public static final void m70445t(C23959h0 c23959h0, PriceTableAdditionInformation priceTableAdditionInformation, View view) {
        c23959h0.m70449w(priceTableAdditionInformation.getPrimary(), priceTableAdditionInformation.m70462b(), priceTableAdditionInformation.getCloseLabel());
        InterfaceC23962j infoIconListener = priceTableAdditionInformation.getInfoIconListener();
        if (infoIconListener != null) {
            infoIconListener.infoIconClicked();
        }
    }

    /* renamed from: u */
    public static final void m70446u(C23959h0 c23959h0, PriceTableAdditionInformation priceTableAdditionInformation, View view) {
        c23959h0.m70449w(priceTableAdditionInformation.getPrimary(), priceTableAdditionInformation.m70462b(), priceTableAdditionInformation.getCloseLabel());
    }

    /* renamed from: v */
    public static final void m70447v(C23959h0 c23959h0, PriceTableAdditionInformation priceTableAdditionInformation, View view) {
        c23959h0.m70449w(priceTableAdditionInformation.getPrimary(), priceTableAdditionInformation.m70462b(), priceTableAdditionInformation.getCloseLabel());
    }

    /* renamed from: m */
    public final void m70448m(@NotNull InterfaceC23990x item) throws Resources.NotFoundException {
        CharSequence text;
        PriceTableLineText priceTableLineText;
        DrawableResource.ResIdHolder leadingGraphic;
        List<CharSequence> listM70490b;
        PriceTablePrimaryMessages primary;
        PriceTableLineText priceTableLineText2;
        CharSequence primary2;
        final PriceAdditionInformation priceAdditionalInfo;
        final PriceTableAdditionInformation additionalInfo;
        List<Pair<String, String>> listM70463c;
        CharSequence primary3;
        String text2;
        Intrinsics.checkNotNullParameter(item, "item");
        PriceTableLineBadge priceLineBadge = item.getName().getPrimary().getPriceLineBadge();
        if (priceLineBadge != null && (text2 = priceLineBadge.getText()) != null) {
            this.badge.setVisibility(0);
            this.badge.m37127i(new BadgeInfo(C7550o.m31535d(priceLineBadge.getTheme()), null, priceLineBadge.getIcon(), text2, priceLineBadge.getAccessibility(), 2, null));
        }
        PriceTableLineText priceTableLineText3 = item.getName().getPrimary().getPriceTableLineText();
        if (priceTableLineText3 != null && (primary3 = priceTableLineText3.getPrimary()) != null) {
            this.nameTextView.setText(primary3);
            this.nameTextView.setVisibility(0);
        }
        this.additionalInfoIcon.setVisibility(8);
        this.nameSecondaryTextAdapter.submitList(item.getName().m70490b());
        PriceTableLineText priceTableLineText4 = item.getName().getPrimary().getPriceTableLineText();
        if (priceTableLineText4 != null && (additionalInfo = priceTableLineText4.getAdditionalInfo()) != null) {
            List<Pair<String, String>> listM70463c2 = additionalInfo.m70463c();
            if (listM70463c2 != null && !listM70463c2.isEmpty()) {
                if (additionalInfo.getIconId() != null) {
                    this.additionalInfoIcon.setImageDrawable(additionalInfo.getIconId());
                    this.additionalInfoIcon.setContentDescription(additionalInfo.getIconDescription());
                    this.additionalInfoIcon.setVisibility(0);
                    this.additionalInfoIcon.setOnClickListener(new View.OnClickListener() { // from class: e43.y
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            C23959h0.m70442q(this.f84243d, additionalInfo, view);
                        }
                    });
                    this.nameTextView.setOnClickListener(new View.OnClickListener() { // from class: e43.z
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            C23959h0.m70443r(this.f84246d, additionalInfo, view);
                        }
                    });
                } else {
                    this.additionalInfoIcon.setImageDrawable(null);
                    this.nameTextView.setOnClickListener(new View.OnClickListener() { // from class: e43.a0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            C23959h0.m70444s(this.f84139d, additionalInfo, view);
                        }
                    });
                }
            }
            if (!additionalInfo.m70462b().isEmpty()) {
                if (additionalInfo.getIconId() != null) {
                    this.additionalInfoIcon.setImageDrawable(additionalInfo.getIconId());
                    this.additionalInfoIcon.setContentDescription(additionalInfo.getIconDescription());
                    this.additionalInfoIcon.setVisibility(0);
                    this.additionalInfoIcon.setOnClickListener(new View.OnClickListener() { // from class: e43.b0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            C23959h0.m70445t(this.f84144d, additionalInfo, view);
                        }
                    });
                    this.nameTextView.setOnClickListener(new View.OnClickListener() { // from class: e43.c0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            C23959h0.m70446u(this.f84146d, additionalInfo, view);
                        }
                    });
                } else {
                    this.additionalInfoIcon.setImageDrawable(null);
                    this.nameTextView.setOnClickListener(new View.OnClickListener() { // from class: e43.d0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            C23959h0.m70447v(this.f84150d, additionalInfo, view);
                        }
                    });
                }
            }
            if (additionalInfo.m70462b().isEmpty() && (listM70463c = additionalInfo.m70463c()) != null && !listM70463c.isEmpty() && additionalInfo.getIconId() == null) {
                this.additionalInfoIcon.setImageDrawable(null);
                this.nameTextView.setVisibility(8);
                this.nameSecondaryTextAdapter.submitList(C41063f.m123527n());
            }
        }
        PriceTableLineText priceTableLineText5 = item.getName().getPrimary().getPriceTableLineText();
        if (priceTableLineText5 != null && (priceAdditionalInfo = priceTableLineText5.getPriceAdditionalInfo()) != null) {
            if (priceAdditionalInfo.getIconId() != null) {
                this.additionalInfoIcon.setImageDrawable(priceAdditionalInfo.getIconId());
                this.additionalInfoIcon.setContentDescription(priceAdditionalInfo.getIconDescription());
                this.additionalInfoIcon.setVisibility(0);
                this.additionalInfoIcon.setOnClickListener(new View.OnClickListener() { // from class: e43.e0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C23959h0.m70439n(this.f84153d, priceAdditionalInfo, view);
                    }
                });
                this.nameTextView.setOnClickListener(new View.OnClickListener() { // from class: e43.f0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C23959h0.m70440o(this.f84155d, priceAdditionalInfo, view);
                    }
                });
            } else {
                this.additionalInfoIcon.setImageDrawable(null);
                this.nameTextView.setOnClickListener(new View.OnClickListener() { // from class: e43.g0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C23959h0.m70441p(this.f84164d, priceAdditionalInfo, view);
                    }
                });
            }
        }
        PriceTableLineItemEntry enrichedValue = item.getEnrichedValue();
        if (enrichedValue != null && (primary = enrichedValue.getPrimary()) != null && (priceTableLineText2 = primary.getPriceTableLineText()) != null && (primary2 = priceTableLineText2.getPrimary()) != null) {
            this.enrichedValueTextView.setText(primary2);
        }
        PriceTableLineItemEntry enrichedValue2 = item.getEnrichedValue();
        if (enrichedValue2 != null && (listM70490b = enrichedValue2.m70490b()) != null) {
            this.enrichedValueSecondaryTextAdapter.submitList(listM70490b);
        }
        ImageView imageView = this.leadingGraphicView;
        if (imageView != null && (priceTableLineText = item.getName().getPrimary().getPriceTableLineText()) != null && (leadingGraphic = priceTableLineText.getLeadingGraphic()) != null) {
            imageView.setImageResource(leadingGraphic.getId());
            imageView.setContentDescription(leadingGraphic.getContentDescription());
        }
        ImageView imageView2 = this.leadingGraphicView;
        boolean z14 = true;
        if (imageView2 != null) {
            PriceTableLineText priceTableLineText6 = item.getName().getPrimary().getPriceTableLineText();
            imageView2.setVisibility((priceTableLineText6 != null ? priceTableLineText6.getLeadingGraphic() : null) != null ? 0 : 8);
        }
        TextView textView = this.enrichedValueTextView;
        ImageView imageView3 = this.leadingGraphicView;
        if (imageView3 != null && imageView3.getVisibility() == 0 && ((text = this.enrichedValueTextView.getText()) == null || StringsKt.m130339n0(text))) {
            z14 = false;
        }
        textView.setVisibility(z14 ? 0 : 8);
    }

    /* renamed from: w */
    public final void m70449w(String primary, List<String> enrichedSecondaries, String closeLabel) {
        UDSDialog uDSDialog = new UDSDialog(null, 1, null);
        if (StringsKt.m130339n0(primary)) {
            primary = null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : enrichedSecondaries) {
            if (!StringsKt.m130339n0((String) obj)) {
                arrayList.add(obj);
            }
        }
        uDSDialog.setViewModel(new C23970n(primary, arrayList, closeLabel));
        uDSDialog.setDialogHelper(new UDSDialogDefaultHelper());
        Context context = this.v.getContext();
        Intrinsics.m123813h(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        uDSDialog.show(((FragmentActivity) context).getSupportFragmentManager(), "dialog_id");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: y */
    public final void m70450y(String primary, List<Pair<String, String>> enrichedSecondaries, String closeLabel) {
        UDSGridDialog uDSGridDialog = new UDSGridDialog(null, 1, 0 == true ? 1 : 0);
        if (StringsKt.m130339n0(primary)) {
            primary = null;
        }
        List<Pair<String, String>> list = enrichedSecondaries;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            arrayList.add(TuplesKt.m122991a(pair.m122970e(), pair.m122971f()));
        }
        uDSGridDialog.setViewModel(new C23960i(primary, arrayList, closeLabel));
        uDSGridDialog.setDialogHelper(new UDSDialogDefaultHelper());
        Context context = this.v.getContext();
        Intrinsics.m123813h(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        uDSGridDialog.show(((FragmentActivity) context).getSupportFragmentManager(), "grid_dialog_id");
    }
}
