package ob3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.C3774e;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.views.EGDSMapPinText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p273h.C31123a;
import vc3.AbstractC77646c;
import vc3.C77648e;
import vc3.C77653j;
import vc3.EGDSMapPinData;
import vc3.EnumC77645b;

/* compiled from: EGDSMapPinBitmapGenerator.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\nJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010$J'\u0010&\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b&\u0010\u001dJ\u001f\u0010*\u001a\u00020)2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\u000fH\u0002¢\u0006\u0004\b-\u0010.J\u001f\u00101\u001a\u00020\u00112\u0006\u00100\u001a\u00020/2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b1\u00102¨\u00063"}, m122960d2 = {"Lob3/c;", "", "<init>", "()V", "Lvc3/a;", "mapPinData", "Landroid/content/Context;", "context", "Landroid/graphics/Bitmap;", "b", "(Lvc3/a;Landroid/content/Context;)Landroid/graphics/Bitmap;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "d", PhoneLaunchActivity.TAG, "Landroid/view/View;", "layout", "", "j", "(Lvc3/a;Landroid/view/View;)V", "Landroid/view/ViewGroup;", "containerLayout", "h", "(Landroid/view/ViewGroup;Lvc3/a;Landroid/content/Context;)V", "Landroid/widget/ImageView;", "imgPinIcon", "", "mColor", "k", "(Landroid/widget/ImageView;Landroid/content/Context;I)V", "Landroid/widget/TextView;", "labelText", "i", "(Landroid/widget/TextView;Lvc3/a;)V", "Lcom/expediagroup/egds/components/core/views/EGDSMapPinText;", "l", "(Lcom/expediagroup/egds/components/core/views/EGDSMapPinText;Lvc3/a;)V", "mImageView", "m", "", "saved", "", "g", "(Landroid/content/Context;Z)Ljava/lang/String;", "targetDrawLayout", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/ViewGroup;Landroid/view/View;)Landroid/graphics/Bitmap;", "Landroid/widget/FrameLayout;", "savedLayout", "n", "(Landroid/widget/FrameLayout;Z)V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ob3.c */
/* loaded from: classes7.dex */
public final class C57261c {

    /* renamed from: a */
    @NotNull
    public static final C57261c f227248a = new C57261c();

    /* compiled from: EGDSMapPinBitmapGenerator.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ob3.c$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f227249a;

        static {
            int[] iArr = new int[EnumC77645b.values().length];
            try {
                iArr[EnumC77645b.f316707d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC77645b.f316708e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f227249a = iArr;
        }
    }

    /* renamed from: a */
    public final Bitmap m178536a(ViewGroup containerLayout, View targetDrawLayout) {
        containerLayout.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        containerLayout.layout(0, 0, containerLayout.getMeasuredWidth(), containerLayout.getMeasuredHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(containerLayout.getMeasuredWidth(), containerLayout.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        targetDrawLayout.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    @SuppressLint({"InflateParams"})
    @NotNull
    /* renamed from: b */
    public final Bitmap m178537b(@NotNull EGDSMapPinData mapPinData, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(mapPinData, "mapPinData");
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(C18376R.layout.egds_map_cluster_marker, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        View viewFindViewById = viewInflate.findViewById(C18376R.id.layout_container);
        Intrinsics.m123813h(viewFindViewById, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(C18376R.id.txv_map_pin);
        Intrinsics.m123813h(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewFindViewById2).setText(mapPinData.getPinText());
        constraintLayout.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        constraintLayout.layout(0, 0, constraintLayout.getMeasuredWidth(), constraintLayout.getMeasuredHeight());
        return m178536a(constraintLayout, viewInflate);
    }

    @SuppressLint({"InflateParams"})
    @NotNull
    /* renamed from: c */
    public final Bitmap m178538c(@NotNull EGDSMapPinData mapPinData, @NotNull Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(mapPinData, "mapPinData");
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(C18376R.layout.egds_map_place_icon_marker, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        AbstractC77646c pinType = mapPinData.getPinType();
        Intrinsics.m123813h(pinType, "null cannot be cast to non-null type com.expediagroup.egds.components.core.model.mappin.PlaceIcon");
        View viewFindViewById = viewInflate.findViewById(C18376R.id.layout_container);
        Intrinsics.m123813h(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById;
        m178543h(frameLayout, mapPinData, context);
        View viewFindViewById2 = viewInflate.findViewById(C18376R.id.layout_icon);
        Intrinsics.m123813h(viewFindViewById2, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(C18376R.id.img_pin_icon);
        Intrinsics.m123813h(viewFindViewById3, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView = (ImageView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(C18376R.id.saved_icon_layout);
        Intrinsics.m123813h(viewFindViewById4, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout2 = (FrameLayout) viewFindViewById4;
        m178545j(mapPinData, viewInflate);
        imageView.setImageDrawable(C31123a.m92802b(context, ((C77648e) pinType).getIcon()));
        if (mapPinData.getSelected()) {
            m178546k(imageView, context, C18376R.color.map__pin__place__selected__default__icon__fill_color);
            linearLayout.setBackgroundResource(C18376R.drawable.egds_map_pin_place_icon_select_background);
        }
        m178549n(frameLayout2, mapPinData.getSaved());
        return m178536a(frameLayout, viewInflate);
    }

    @SuppressLint({"InflateParams"})
    @NotNull
    /* renamed from: d */
    public final Bitmap m178539d(@NotNull EGDSMapPinData mapPinData, @NotNull Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(mapPinData, "mapPinData");
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(C18376R.layout.egds_map_place_text_marker, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        View viewFindViewById = viewInflate.findViewById(C18376R.id.layout_container);
        Intrinsics.m123813h(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById;
        m178543h(frameLayout, mapPinData, context);
        View viewFindViewById2 = viewInflate.findViewById(C18376R.id.saved_icon_layout);
        Intrinsics.m123813h(viewFindViewById2, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout2 = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(C18376R.id.view_tail_shadow);
        Intrinsics.m123813h(viewFindViewById3, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView = (ImageView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(C18376R.id.view_tail);
        Intrinsics.m123813h(viewFindViewById4, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView2 = (ImageView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(C18376R.id.txv_label);
        Intrinsics.m123813h(viewFindViewById5, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewFindViewById5;
        m178544i(textView, mapPinData);
        if (mapPinData.getSelected()) {
            textView.setTextColor(context.getColor(C18376R.color.map__pin__place__selected__default__text_color));
            m178548m(imageView2, context, C18376R.color.map__pin__place__selected__default__border_color);
            m178548m(imageView, context, C18376R.color.map__pin__place__selected__default__border_color);
            textView.setBackgroundResource(C18376R.drawable.egds_product_text_marker_selected_background);
        }
        m178549n(frameLayout2, mapPinData.getSaved());
        return m178536a(frameLayout, viewInflate);
    }

    @SuppressLint({"InflateParams"})
    @NotNull
    /* renamed from: e */
    public final Bitmap m178540e(@NotNull EGDSMapPinData mapPinData, @NotNull Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(mapPinData, "mapPinData");
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(C18376R.layout.egds_map_product_text_marker, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        View viewFindViewById = viewInflate.findViewById(C18376R.id.layout_container);
        Intrinsics.m123813h(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById;
        m178543h(frameLayout, mapPinData, context);
        View viewFindViewById2 = viewInflate.findViewById(C18376R.id.saved_icon_layout);
        Intrinsics.m123813h(viewFindViewById2, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout2 = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(C18376R.id.view_tail_shadow);
        Intrinsics.m123813h(viewFindViewById3, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView = (ImageView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(C18376R.id.view_tail);
        Intrinsics.m123813h(viewFindViewById4, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView2 = (ImageView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(C18376R.id.txv_label);
        Intrinsics.m123813h(viewFindViewById5, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewFindViewById5;
        m178544i(textView, mapPinData);
        if (mapPinData.getSelected()) {
            textView.setTextColor(context.getColor(C18376R.color.map__pin__product__selected__default__text_color));
            textView.setBackgroundResource(C18376R.drawable.egds_product_text_marker_selected_background);
            m178548m(imageView2, context, C18376R.color.map__pin__product__selected__default__border_color);
            m178548m(imageView, context, C18376R.color.map__pin__product__selected__default__border_color);
        }
        m178549n(frameLayout2, mapPinData.getSaved());
        return m178536a(frameLayout, viewInflate);
    }

    @SuppressLint({"InflateParams"})
    @NotNull
    /* renamed from: f */
    public final Bitmap m178541f(@NotNull EGDSMapPinData mapPinData, @NotNull Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(mapPinData, "mapPinData");
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(C18376R.layout.egds_map_product_icon_marker, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        AbstractC77646c pinType = mapPinData.getPinType();
        Intrinsics.m123813h(pinType, "null cannot be cast to non-null type com.expediagroup.egds.components.core.model.mappin.ProductIcon");
        View viewFindViewById = viewInflate.findViewById(C18376R.id.layout_container);
        Intrinsics.m123813h(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById;
        m178543h(frameLayout, mapPinData, context);
        View viewFindViewById2 = viewInflate.findViewById(C18376R.id.layout_icon);
        Intrinsics.m123813h(viewFindViewById2, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(C18376R.id.img_pin_icon);
        Intrinsics.m123813h(viewFindViewById3, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView = (ImageView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(C18376R.id.saved_icon_layout);
        Intrinsics.m123813h(viewFindViewById4, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout2 = (FrameLayout) viewFindViewById4;
        m178545j(mapPinData, viewInflate);
        imageView.setImageDrawable(C31123a.m92802b(context, ((C77653j) pinType).getIcon()));
        if (mapPinData.getSelected()) {
            m178546k(imageView, context, C18376R.color.map__pin__product__selected__default__icon__fill_color);
            linearLayout.setBackgroundResource(C18376R.drawable.egds_map_pin_product_selected_icon);
        }
        m178549n(frameLayout2, mapPinData.getSaved());
        return m178536a(frameLayout, viewInflate);
    }

    /* renamed from: g */
    public final String m178542g(Context context, boolean saved) throws Resources.NotFoundException {
        String string = context.getResources().getString(saved ? C18376R.string.accessibility_cont_desc_role_map_pin_saved_description : C18376R.string.accessibility_cont_desc_role_map_pin_description);
        Intrinsics.checkNotNullExpressionValue(string, "with(...)");
        return string;
    }

    /* renamed from: h */
    public final void m178543h(ViewGroup containerLayout, EGDSMapPinData mapPinData, Context context) throws Resources.NotFoundException {
        String contentDescription = mapPinData.getContentDescription();
        if (contentDescription == null) {
            contentDescription = m178542g(context, mapPinData.getSaved());
        }
        containerLayout.setContentDescription(contentDescription);
    }

    /* renamed from: i */
    public final void m178544i(TextView labelText, EGDSMapPinData mapPinData) {
        labelText.setText(mapPinData.getPinText());
        labelText.setTag("mapPinLabel");
    }

    /* renamed from: j */
    public final void m178545j(EGDSMapPinData mapPinData, View layout) {
        View viewFindViewById = layout.findViewById(C18376R.id.map_pin_text_leading);
        Intrinsics.m123813h(viewFindViewById, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewFindViewById;
        View viewFindViewById2 = layout.findViewById(C18376R.id.map_pin_text_trailing);
        Intrinsics.m123813h(viewFindViewById2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout2 = (ConstraintLayout) viewFindViewById2;
        View viewFindViewById3 = layout.findViewById(C18376R.id.map_pin_text_top);
        Intrinsics.m123813h(viewFindViewById3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout3 = (ConstraintLayout) viewFindViewById3;
        View viewFindViewById4 = constraintLayout.findViewById(C18376R.id.txv_label);
        Intrinsics.m123813h(viewFindViewById4, "null cannot be cast to non-null type com.expediagroup.egds.components.core.views.EGDSMapPinText");
        EGDSMapPinText eGDSMapPinText = (EGDSMapPinText) viewFindViewById4;
        View viewFindViewById5 = constraintLayout2.findViewById(C18376R.id.txv_label);
        Intrinsics.m123813h(viewFindViewById5, "null cannot be cast to non-null type com.expediagroup.egds.components.core.views.EGDSMapPinText");
        EGDSMapPinText eGDSMapPinText2 = (EGDSMapPinText) viewFindViewById5;
        View viewFindViewById6 = constraintLayout3.findViewById(C18376R.id.txv_label);
        Intrinsics.m123813h(viewFindViewById6, "null cannot be cast to non-null type com.expediagroup.egds.components.core.views.EGDSMapPinText");
        EGDSMapPinText eGDSMapPinText3 = (EGDSMapPinText) viewFindViewById6;
        int i14 = a.f227249a[mapPinData.getTextPosition().ordinal()];
        if (i14 == 1) {
            constraintLayout.setVisibility(0);
            m178547l(eGDSMapPinText, mapPinData);
        } else if (i14 != 2) {
            constraintLayout3.setVisibility(0);
            m178547l(eGDSMapPinText3, mapPinData);
        } else {
            constraintLayout2.setVisibility(0);
            m178547l(eGDSMapPinText2, mapPinData);
        }
    }

    /* renamed from: k */
    public final void m178546k(ImageView imgPinIcon, Context context, int mColor) {
        C3774e.m16611c(imgPinIcon, ColorStateList.valueOf(context.getResources().getColor(mColor, context.getTheme())));
    }

    /* renamed from: l */
    public final void m178547l(EGDSMapPinText labelText, EGDSMapPinData mapPinData) {
        labelText.setText(mapPinData.getPinText());
        labelText.setTag("mapFocalLabel");
    }

    /* renamed from: m */
    public final void m178548m(ImageView mImageView, Context context, int mColor) {
        C3774e.m16611c(mImageView, ColorStateList.valueOf(context.getResources().getColor(mColor, context.getTheme())));
    }

    /* renamed from: n */
    public final void m178549n(FrameLayout savedLayout, boolean saved) {
        if (saved) {
            savedLayout.setVisibility(0);
        } else {
            savedLayout.setVisibility(8);
        }
    }
}
