package b53;

import android.annotation.SuppressLint;
import android.text.SpannableStringBuilder;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import com.expedia.android.design.component.typography.UDSTypographyListItemView;
import com.expedia.android.design.component.typography.UDSTypographyListItemViewModel;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.UDSTypographyAttrs;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import j23.AbstractC36073o;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGTypographyInlineLinkViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lb53/f;", "Lj23/o;", "Lb53/h;", "Lcom/expedia/android/design/component/typography/UDSTypographyListItemView;", "view", "<init>", "(Lcom/expedia/android/design/component/typography/UDSTypographyListItemView;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lb53/h;)V", "d", "Lcom/expedia/android/design/component/typography/UDSTypographyListItemView;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SuppressLint({"UseCompatLoadingForDrawables"})
@SourceDebugExtension
/* renamed from: b53.f */
/* loaded from: classes3.dex */
public final class C6049f extends AbstractC36073o<InterfaceC6051h> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final UDSTypographyListItemView view;

    /* compiled from: EGTypographyInlineLinkViewHolder.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"b53/f$a", "Landroid/text/style/ClickableSpan;", "Landroid/view/View;", "widget", "", "onClick", "(Landroid/view/View;)V", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: b53.f$a */
    public static final class a extends ClickableSpan {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC6048e f31697d;

        public a(InterfaceC6048e interfaceC6048e) {
            this.f31697d = interfaceC6048e;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            View.OnClickListener clickListener = this.f31697d.getClickListener();
            Intrinsics.m123812g(clickListener);
            clickListener.onClick(widget);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6049f(@NotNull UDSTypographyListItemView view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceC6051h viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        boolean textSelectable = viewModel.getBaseStyle().getAttrs().getTextSelectable();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String string = "";
        boolean z14 = textSelectable;
        int iIntValue = 0;
        boolean z15 = false;
        int i14 = 0;
        for (InterfaceC6048e interfaceC6048e : viewModel.getTextItems()) {
            boolean z16 = interfaceC6048e.getIcon() != null;
            boolean z17 = interfaceC6048e.getClickListener() != null;
            CharSequence contentDescription = interfaceC6048e.getContentDescription();
            StringBuilder sb4 = new StringBuilder();
            sb4.append((Object) string);
            sb4.append((Object) contentDescription);
            string = sb4.toString();
            if (z16) {
                DrawableResource.ResIdHolder icon = interfaceC6048e.getIcon();
                Integer numValueOf = icon != null ? Integer.valueOf(icon.getId()) : null;
                Intrinsics.m123812g(numValueOf);
                iIntValue = numValueOf.intValue();
            }
            int length = interfaceC6048e.getText().length() + i14;
            spannableStringBuilder.append(interfaceC6048e.getText());
            if (z17) {
                a aVar = new a(interfaceC6048e);
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(this.view.getResources().getColor(C18515R.color.link__default__text_color, null));
                spannableStringBuilder.setSpan(aVar, i14, length, 17);
                spannableStringBuilder.setSpan(foregroundColorSpan, i14, length, 33);
                z14 = false;
            }
            z15 = z16;
            i14 = length;
        }
        UDSTypographyAttrs attrs = viewModel.getBaseStyle().getAttrs();
        this.view.setViewModel(new UDSTypographyListItemViewModel(attrs.copy((49103 & 1) != 0 ? attrs.text : spannableStringBuilder, (49103 & 2) != 0 ? attrs.contentDescription : string, (49103 & 4) != 0 ? attrs.style : 0, (49103 & 8) != 0 ? attrs.color : 0, (49103 & 16) != 0 ? attrs.paddingTop : null, (49103 & 32) != 0 ? attrs.maxLines : null, (49103 & 64) != 0 ? attrs.icon : z15 ? Integer.valueOf(iIntValue) : null, (49103 & 128) != 0 ? attrs.iconSize : Integer.valueOf(C18515R.dimen.icon__size__m), (49103 & 256) != 0 ? attrs.listContentType : null, (49103 & 512) != 0 ? attrs.iconRightPadding : null, (49103 & 1024) != 0 ? attrs.lineHeight : null, (49103 & 2048) != 0 ? attrs.listPosition : viewModel.getListPosition(), (49103 & 4096) != 0 ? attrs.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? attrs.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? attrs.accessibilityHeading : false, (49103 & 32768) != 0 ? attrs.textSelectable : z14), null, 2, null));
    }
}
