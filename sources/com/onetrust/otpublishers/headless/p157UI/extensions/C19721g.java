package com.onetrust.otpublishers.headless.p157UI.extensions;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.widget.TextView;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.p157UI.DataModels.BannerData;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19655m;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19657o;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19664v;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p423m3.C46023c1;

@Metadata(m122959d1 = {"\u0000V\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u001a0\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u001a\u0014\u0010\f\u001a\u00020\u0001*\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u001a\u001e\u0010\u000e\u001a\u00020\u0001*\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u001a\u0014\u0010\u0012\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007\u001a\u001a\u0010\u0014\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011\u001a.\u0010\u0017\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u001a\u001c\u0010\u001d\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u001a4\u0010 \u001a\u00020\u0001*\u00020\u00022\u0006\u0010!\u001a\u00020\"2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010#\u001a\u00020$\u001a.\u0010 \u001a\u00020\u0001*\u00020\u00022\u0006\u0010!\u001a\u00020\"2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010%\u001a\u00020$2\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u001a\n\u0010&\u001a\u00020\u0001*\u00020\u0002\u001a\u0014\u0010'\u001a\u00020\u0001*\u00020\u00022\b\u0010(\u001a\u0004\u0018\u00010\u0007\u001a\u0014\u0010)\u001a\u00020\u0001*\u00020\u00022\b\u0010*\u001a\u0004\u0018\u00010\u0007¨\u0006+"}, m122960d2 = {"applyLinkUnderline", "", "Landroid/widget/TextView;", "globalUIProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTGlobalUIProperty;", "applyTextPropertyFromButtonRules", OTUXParamsKeys.OT_UX_TEXT_COLOR, "", "buttonProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/ButtonProperty;", "otConfiguration", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "renderHtmlText", "html", "setAdditionalDescText", TextNodeElement.JSON_PROPERTY_TEXT, "visibility", "", "setCustomActionDescriptionForLink", "actionDescription", "setGravity", "layoutDirection", OTUXParamsKeys.OT_UX_TEXT_ALIGNMENT, "setLinkViewProperty", "linkProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/LinkProperty;", "otGlobalUIProperty", "bannerData", "Lcom/onetrust/otpublishers/headless/UI/DataModels/BannerData;", "setOTTypeFace", "titleFontProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/FontProperty;", "setProperty", "titleProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/TextProperty;", "applyingText", "", "isTitle", "setSearchViewRTLAlignment", "setTextAlignmentIfNotNullOrEmpty", "alignment", "setTextSizeIfNotNullOrEmpty", "size", "OTPublishersHeadlessSDK_release"}, m122961k = 2, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: com.onetrust.otpublishers.headless.UI.extensions.g */
/* loaded from: classes11.dex */
public final class C19721g {
    /* renamed from: a */
    public static final void m55793a(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (C19573z.m55314G(textView.getContext())) {
            textView.setTextAlignment(6);
        }
    }

    /* renamed from: b */
    public static void m55794b(TextView textView, C19643c titleProperty, String str, OTConfiguration oTConfiguration, boolean z14, int i14) {
        if ((i14 & 2) != 0) {
            str = null;
        }
        if ((i14 & 4) != 0) {
            oTConfiguration = null;
        }
        boolean z15 = true;
        if ((i14 & 8) != 0) {
            z14 = true;
        }
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(titleProperty, "titleProperty");
        C19655m c19655m = titleProperty.f65260a;
        Intrinsics.checkNotNullExpressionValue(c19655m, "titleProperty.fontProperty");
        m55796d(textView, c19655m, oTConfiguration);
        m55801i(textView, c19655m.f65321b);
        if (z14) {
            textView.setText(titleProperty.f65264e);
        }
        String str2 = titleProperty.f65262c;
        if (str2 != null && str2.length() != 0) {
            z15 = false;
        }
        String str3 = z15 ? null : str2;
        if (str3 != null) {
            str = str3;
        }
        textView.setTextColor(Color.parseColor(str));
        m55800h(textView, titleProperty.f65261b);
    }

    /* renamed from: c */
    public static final void m55795c(@NotNull TextView textView, @NotNull C19643c titleProperty, String str, boolean z14, OTConfiguration oTConfiguration) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(titleProperty, "titleProperty");
        C19655m c19655m = titleProperty.f65260a;
        Intrinsics.checkNotNullExpressionValue(c19655m, "titleProperty.fontProperty");
        m55796d(textView, c19655m, oTConfiguration);
        m55801i(textView, c19655m.f65321b);
        m55800h(textView, titleProperty.f65261b);
        if (str != null && str.length() != 0) {
            textView.setTextColor(Color.parseColor(str));
        }
        C46023c1.m145023o0(textView, z14);
    }

    /* renamed from: d */
    public static final void m55796d(@NotNull TextView textView, @NotNull C19655m titleFontProperty, OTConfiguration oTConfiguration) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(titleFontProperty, "titleFontProperty");
        String str = titleFontProperty.f65323d;
        if (str != null && str.length() != 0 && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int style = titleFontProperty.f65322c;
        if (style == -1 && (typeface = textView.getTypeface()) != null) {
            style = typeface.getStyle();
        }
        String str2 = titleFontProperty.f65320a;
        textView.setTypeface((str2 == null || str2.length() == 0) ? Typeface.create(textView.getTypeface(), style) : Typeface.create(titleFontProperty.f65320a, style));
    }

    /* renamed from: e */
    public static final void m55797e(@NotNull TextView textView, @NotNull C19657o linkProperty, C19664v c19664v, @NotNull BannerData bannerData, OTConfiguration oTConfiguration) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(linkProperty, "linkProperty");
        Intrinsics.checkNotNullParameter(bannerData, "bannerData");
        C19643c textProperty = linkProperty.f65325a;
        Intrinsics.checkNotNullExpressionValue(textProperty, "linkProperty.linkTextProperty");
        String linkColor = bannerData.bannerLinksTextColor;
        if (linkColor == null) {
            linkColor = "";
        }
        Intrinsics.checkNotNullParameter(textProperty, "textProperty");
        Intrinsics.checkNotNullParameter(linkColor, "linkColor");
        String str = textProperty.f65262c;
        boolean z14 = true;
        if (str == null || str.length() == 0) {
            str = null;
        }
        if (str == null) {
            String str2 = c19664v != null ? c19664v.f65371b : null;
            if (str2 != null && str2.length() != 0) {
                z14 = false;
            }
            String str3 = z14 ? null : str2;
            if (str3 != null) {
                linkColor = str3;
            }
        } else {
            linkColor = str;
        }
        m55795c(textView, textProperty, linkColor, false, oTConfiguration);
        m55798f(textView, c19664v);
    }

    /* renamed from: f */
    public static final void m55798f(@NotNull TextView textView, C19664v c19664v) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (c19664v == null || c19664v.f65370a) {
            textView.setPaintFlags(textView.getPaintFlags() | 8);
        }
    }

    /* renamed from: g */
    public static final void m55799g(@NotNull TextView textView, String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (str == null || str.length() == 0) {
            OTLogger.m55341a(3, "UIUtils", "renderHtmlText called with 'null' text content.");
            return;
        }
        if (!Pattern.compile(".*\\<[^>]+>.*", 32).matcher(str == null ? "" : str).matches()) {
            textView.setText(str);
            return;
        }
        OTLogger.m55341a(3, "UIUtils", "Rendering html content");
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Spanned spannedFromHtml = Html.fromHtml(str, 0);
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "{\n        Html.fromHtml(…M_HTML_MODE_LEGACY)\n    }");
        SpannableStringBuilder strBuilder = new SpannableStringBuilder(spannedFromHtml);
        URLSpan[] urls = (URLSpan[]) strBuilder.getSpans(0, spannedFromHtml.length(), URLSpan.class);
        Intrinsics.checkNotNullExpressionValue(urls, "urls");
        for (URLSpan span : urls) {
            Intrinsics.checkNotNullExpressionValue(span, "span");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(strBuilder, "strBuilder");
            Intrinsics.checkNotNullParameter(span, "span");
            strBuilder.setSpan(new C19719e(context, span), strBuilder.getSpanStart(span), strBuilder.getSpanEnd(span), strBuilder.getSpanFlags(span));
            strBuilder.removeSpan(span);
        }
        textView.setText(strBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* renamed from: h */
    public static final void m55800h(@NotNull TextView textView, String str) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (C19573z.m55314G(textView.getContext())) {
            textView.setTextAlignment(5);
            return;
        }
        if (str == null || str.length() == 0) {
            return;
        }
        int layoutDirection = textView.getContext().getResources().getConfiguration().getLayoutDirection();
        int i14 = Integer.parseInt(str);
        Intrinsics.checkNotNullParameter(textView, "<this>");
        int i15 = 8388613;
        int i16 = 8388611;
        if (layoutDirection != 1) {
            i16 = 8388613;
            i15 = 8388611;
        }
        if (i14 == 2) {
            textView.setGravity(3);
            return;
        }
        if (i14 == 3) {
            textView.setGravity(5);
            return;
        }
        if (i14 == 4) {
            textView.setGravity(1);
        } else if (i14 == 5) {
            textView.setGravity(i15);
        } else {
            if (i14 != 6) {
                return;
            }
            textView.setGravity(i16);
        }
    }

    /* renamed from: i */
    public static final void m55801i(@NotNull TextView textView, String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (str == null || str.length() == 0) {
            return;
        }
        textView.setTextSize(Float.parseFloat(str));
    }
}
