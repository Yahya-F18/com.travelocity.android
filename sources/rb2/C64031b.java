package rb2;

import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.style.BulletSpan;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: HTMLParser.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"", TextNodeElement.JSON_PROPERTY_TEXT, "Landroid/text/SpannableStringBuilder;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Landroidx/compose/runtime/a;I)Landroid/text/SpannableStringBuilder;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rb2.b */
/* loaded from: classes19.dex */
public final class C64031b {
    @NotNull
    /* renamed from: a */
    public static final SpannableStringBuilder m199163a(@NotNull String text, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(text, "text");
        interfaceC3048a.mo12271u(-2060928637);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2060928637, i14, -1, "com.eg.shareduicomponents.lodging.common.parseHtmlContent (HTMLParser.kt:20)");
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Html.fromHtml(text, 63, null, new C64032c()));
        BulletSpan[] bulletSpanArr = (BulletSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), BulletSpan.class);
        Intrinsics.m123812g(bulletSpanArr);
        for (BulletSpan bulletSpan : bulletSpanArr) {
            int spanStart = spannableStringBuilder.getSpanStart(bulletSpan);
            int spanEnd = spannableStringBuilder.getSpanEnd(bulletSpan);
            spannableStringBuilder.removeSpan(bulletSpan);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            spannableStringBuilder.setSpan(new C64030a((int) c18518c.m48393k1(interfaceC3048a, i15), (int) c18518c.m48144E5(interfaceC3048a, i15), 0, 4, null), spanStart, spanEnd, 17);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return spannableStringBuilder;
    }
}
