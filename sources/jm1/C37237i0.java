package jm1;

import android.content.res.Resources;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.style.BulletSpan;
import android.util.TypedValue;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: HtmlParser.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"", TextNodeElement.JSON_PROPERTY_TEXT, "Landroid/content/res/Resources;", "resources", "Landroid/text/SpannableStringBuilder;", "b", "(Ljava/lang/String;Landroid/content/res/Resources;)Landroid/text/SpannableStringBuilder;", "", "dp", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FLandroid/content/res/Resources;)I", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jm1.i0 */
/* loaded from: classes18.dex */
public final class C37237i0 {
    /* renamed from: a */
    public static final int m111389a(float f14, Resources resources) {
        return (int) TypedValue.applyDimension(1, f14, resources.getDisplayMetrics());
    }

    @NotNull
    /* renamed from: b */
    public static final SpannableStringBuilder m111390b(@NotNull String text, @NotNull Resources resources) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(resources, "resources");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Html.fromHtml(text, 63, null, new C37241j0()));
        BulletSpan[] bulletSpanArr = (BulletSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), BulletSpan.class);
        Intrinsics.m123812g(bulletSpanArr);
        for (BulletSpan bulletSpan : bulletSpanArr) {
            int spanStart = spannableStringBuilder.getSpanStart(bulletSpan);
            int spanEnd = spannableStringBuilder.getSpanEnd(bulletSpan);
            spannableStringBuilder.removeSpan(bulletSpan);
            spannableStringBuilder.setSpan(new C37217d0(m111389a(1.2f, resources), m111389a(12.0f, resources), 0, 4, null), spanStart, spanEnd, 17);
        }
        return spannableStringBuilder;
    }
}
