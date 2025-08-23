package kotlin;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.data.UDSTypographyAttrs;
import com.expedia.bookings.enums.ListContentType;
import com.expedia.bookings.enums.UDSTypographyListItemStyle;
import com.expedia.bookings.factory.UDSTypographyFactory;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.AbstractC18527l;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import com.p063eg.android.p064ui.components.TextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyEnrichedMessageSetter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\u000f\u001a\u00020\u000e2\u001a\u0010\f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t0\b2\b\b\u0001\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lc53/v;", "", "Landroid/widget/LinearLayout;", "linearLayout", "Lcom/expedia/bookings/factory/UDSTypographyFactory;", "udsTypographyFactory", "<init>", "(Landroid/widget/LinearLayout;Lcom/expedia/bookings/factory/UDSTypographyFactory;)V", "", "Lkotlin/Pair;", "", "", "featuredMessages", "color", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;I)V", "Landroid/widget/LinearLayout;", "b", "Lcom/expedia/bookings/factory/UDSTypographyFactory;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", ListElement.JSON_PROPERTY_BULLET, "d", LayoutFlexElement.JSON_PROPERTY_SPACE, "Landroid/content/Context;", "e", "Landroid/content/Context;", "context", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c53.v */
/* loaded from: classes3.dex */
public final class C7557v {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LinearLayout linearLayout;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final UDSTypographyFactory udsTypographyFactory;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String bullet;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String space;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    public C7557v(@NotNull LinearLayout linearLayout, @NotNull UDSTypographyFactory udsTypographyFactory) {
        Intrinsics.checkNotNullParameter(linearLayout, "linearLayout");
        Intrinsics.checkNotNullParameter(udsTypographyFactory, "udsTypographyFactory");
        this.linearLayout = linearLayout;
        this.udsTypographyFactory = udsTypographyFactory;
        Context context = linearLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.context = context;
        this.bullet = context.getString(C9671R.string.unicode_bullet);
        this.space = context.getString(C9671R.string.unicode_space);
    }

    /* renamed from: a */
    public final void m31537a(@NotNull List<Pair<String, Integer>> featuredMessages, int color) {
        View stylizedView;
        Intrinsics.checkNotNullParameter(featuredMessages, "featuredMessages");
        this.linearLayout.removeAllViews();
        int i14 = 0;
        for (Object obj : featuredMessages) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            Pair pair = (Pair) obj;
            String str = (String) pair.m122967a();
            Integer num = (Integer) pair.m122968b();
            if (num != null) {
                UDSTypographyFactory uDSTypographyFactory = this.udsTypographyFactory;
                UDSTypographyAttrs list200IconXS = UDSTypographyListItemStyle.INSTANCE.getList200IconXS();
                stylizedView = uDSTypographyFactory.getStylizedView(list200IconXS.copy((49103 & 1) != 0 ? list200IconXS.text : str + this.space, (49103 & 2) != 0 ? list200IconXS.contentDescription : null, (49103 & 4) != 0 ? list200IconXS.style : 0, (49103 & 8) != 0 ? list200IconXS.color : color, (49103 & 16) != 0 ? list200IconXS.paddingTop : null, (49103 & 32) != 0 ? list200IconXS.maxLines : null, (49103 & 64) != 0 ? list200IconXS.icon : num, (49103 & 128) != 0 ? list200IconXS.iconSize : null, (49103 & 256) != 0 ? list200IconXS.listContentType : ListContentType.ICON, (49103 & 512) != 0 ? list200IconXS.iconRightPadding : Integer.valueOf((int) this.context.getResources().getDimension(C18515R.dimen.spacing__1x)), (49103 & 1024) != 0 ? list200IconXS.lineHeight : null, (49103 & 2048) != 0 ? list200IconXS.listPosition : null, (49103 & 4096) != 0 ? list200IconXS.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? list200IconXS.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? list200IconXS.accessibilityHeading : false, (49103 & 32768) != 0 ? list200IconXS.textSelectable : false));
            } else if (i14 == 0) {
                UDSTypographyFactory uDSTypographyFactory2 = this.udsTypographyFactory;
                UDSTypographyAttrs list200 = UDSTypographyListItemStyle.INSTANCE.getList200();
                stylizedView = uDSTypographyFactory2.getStylizedView(list200.copy((49103 & 1) != 0 ? list200.text : str + this.space, (49103 & 2) != 0 ? list200.contentDescription : null, (49103 & 4) != 0 ? list200.style : 0, (49103 & 8) != 0 ? list200.color : color, (49103 & 16) != 0 ? list200.paddingTop : null, (49103 & 32) != 0 ? list200.maxLines : null, (49103 & 64) != 0 ? list200.icon : null, (49103 & 128) != 0 ? list200.iconSize : null, (49103 & 256) != 0 ? list200.listContentType : null, (49103 & 512) != 0 ? list200.iconRightPadding : null, (49103 & 1024) != 0 ? list200.lineHeight : null, (49103 & 2048) != 0 ? list200.listPosition : null, (49103 & 4096) != 0 ? list200.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? list200.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? list200.accessibilityHeading : false, (49103 & 32768) != 0 ? list200.textSelectable : false));
            } else {
                UDSTypographyFactory uDSTypographyFactory3 = this.udsTypographyFactory;
                UDSTypographyAttrs list2002 = UDSTypographyListItemStyle.INSTANCE.getList200();
                String str2 = this.bullet;
                String str3 = this.space;
                stylizedView = uDSTypographyFactory3.getStylizedView(list2002.copy((49103 & 1) != 0 ? list2002.text : str2 + str3 + str + str3, (49103 & 2) != 0 ? list2002.contentDescription : null, (49103 & 4) != 0 ? list2002.style : 0, (49103 & 8) != 0 ? list2002.color : color, (49103 & 16) != 0 ? list2002.paddingTop : null, (49103 & 32) != 0 ? list2002.maxLines : null, (49103 & 64) != 0 ? list2002.icon : null, (49103 & 128) != 0 ? list2002.iconSize : null, (49103 & 256) != 0 ? list2002.listContentType : null, (49103 & 512) != 0 ? list2002.iconRightPadding : null, (49103 & 1024) != 0 ? list2002.lineHeight : null, (49103 & 2048) != 0 ? list2002.listPosition : null, (49103 & 4096) != 0 ? list2002.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? list2002.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? list2002.accessibilityHeading : false, (49103 & 32768) != 0 ? list2002.textSelectable : false));
            }
            if (stylizedView instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) stylizedView;
                int childCount = viewGroup.getChildCount();
                for (int i16 = 0; i16 < childCount; i16++) {
                    View childAt = viewGroup.getChildAt(i16);
                    if (childAt instanceof TextView) {
                        ((TextView) childAt).setTypeface(new AbstractC18527l.c(this.context).getTypeface());
                    }
                }
            }
            this.linearLayout.addView(stylizedView);
            i14 = i15;
        }
    }
}
