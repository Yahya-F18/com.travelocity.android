package to1;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.text.C2574m;
import androidx.compose.foundation.text.C2578n;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.affirm.android.C8555R;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import p307i2.C33520k;
import p607t1.C71326e;
import p658v0.C76975c;
import p724x1.C81400d;
import p724x1.C81442y;
import p724x1.Placeholder;
import p724x1.SpanStyle;

/* compiled from: AffirmUtils.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0015\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u001b\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a;\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\u0015\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0017\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u001a\u0010\u0002\u001a\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0017\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u001b\u0010\u0002¨\u0006\u001c"}, m122960d2 = {"", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Ljava/lang/String;", "g", "tagName", "h", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Ll2/v;", "logoWidth", "logoHeight", "", "isDarkMode", "contentDescription", "", "Landroidx/compose/foundation/text/m;", "b", "(JJZLjava/lang/String;)Ljava/util/Map;", "Lx1/d;", "triggerText", "Landroidx/compose/ui/graphics/Color;", OTUXParamsKeys.OT_UX_TEXT_COLOR, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/d;Ljava/lang/String;J)Lx1/d;", "affirm", "d", "(Ljava/lang/String;)Lx1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: to1.a */
/* loaded from: classes18.dex */
public final class C73799a {

    /* compiled from: AffirmUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: to1.a$a */
    public static final class a implements Function3<String, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f298179d;

        /* renamed from: e */
        public final /* synthetic */ String f298180e;

        /* renamed from: f */
        public final /* synthetic */ long f298181f;

        public a(int i14, String str, long j14) {
            this.f298179d = i14;
            this.f298180e = str;
            this.f298181f = j14;
        }

        /* renamed from: a */
        public final void m232773a(String it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1714304307, i14, -1, "com.eg.shareduicomponents.checkout.payment.utils.affirmMessagingLogo.<anonymous> (AffirmUtils.kt:80)");
            }
            C2801r1.m11139a(C71326e.m223049c(this.f298179d, interfaceC3048a, 0), this.f298180e, FocusableKt.m6657c(C3519q2.m15206a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48239Q4(interfaceC3048a, C18518c.f60318b)), "affirm messaging icon"), false, null, 2, null), this.f298181f, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(String str, InterfaceC3048a interfaceC3048a, Integer num) {
            m232773a(str, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final C81400d m232765a(@NotNull C81400d addAffirmHyperLink, @NotNull String triggerText, long j14) {
        Intrinsics.checkNotNullParameter(addAffirmHyperLink, "$this$addAffirmHyperLink");
        Intrinsics.checkNotNullParameter(triggerText, "triggerText");
        C81400d.a aVar = new C81400d.a(0, 1, null);
        aVar.m257448g(" ");
        int iM257456o = aVar.m257456o(new SpanStyle(j14, 0L, null, null, null, null, null, 0L, null, null, null, 0L, C33520k.INSTANCE.m99541d(), null, null, null, 61438, null));
        try {
            aVar.m257448g(triggerText);
            Unit unit = Unit.f159932a;
            aVar.m257453l(iM257456o);
            aVar.m257442a("CLICKABLE", triggerText, 1, triggerText.length() + 1);
            return addAffirmHyperLink.m257439q(aVar.m257458q());
        } catch (Throwable th4) {
            aVar.m257453l(iM257456o);
            throw th4;
        }
    }

    @NotNull
    /* renamed from: b */
    public static final Map<String, C2574m> m232766b(long j14, long j15, boolean z14, @NotNull String contentDescription) {
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        int i14 = z14 ? C8555R.drawable.affirm_black_logo_transparent_bg : C8555R.drawable.affirm_blue_black_logo_transparent_bg;
        Color.Companion companion = Color.INSTANCE;
        return C41076s.m123584f(new Pair("affirmLogo", new C2574m(new Placeholder(j14, j15, C81442y.INSTANCE.m257860a(), null), C76975c.m241306c(-1714304307, true, new a(i14, contentDescription, z14 ? companion.m13139i() : companion.m13138h())))));
    }

    /* renamed from: c */
    public static final String m232767c(@NotNull String affirm) {
        Intrinsics.checkNotNullParameter(affirm, "affirm");
        Matcher matcher = Pattern.compile("(.*?)<span class='([^']*?)affirm-logo(.*?)'>(.*?)</span>[.]").matcher(affirm);
        if (matcher.find()) {
            return matcher.group();
        }
        return null;
    }

    @NotNull
    /* renamed from: d */
    public static final C81400d m232768d(@NotNull String affirm) {
        String strM232770f;
        Intrinsics.checkNotNullParameter(affirm, "affirm");
        String strM232767c = m232767c(affirm);
        if (strM232767c == null || (strM232770f = m232770f(strM232767c)) == null) {
            return new C81400d("", null, null, 6, null);
        }
        String strM232772h = m232772h(strM232770f, "span");
        C81400d.a aVar = new C81400d.a(0, 1, null);
        aVar.m257448g(strM232772h);
        C2578n.m9869a(aVar, "affirmLogo", "Affirm");
        return aVar.m257458q();
    }

    /* renamed from: e */
    public static final String m232769e(@NotNull String affirm) {
        Intrinsics.checkNotNullParameter(affirm, "affirm");
        Matcher matcher = Pattern.compile("<a class='([^']*?)modal-trigger(.*?)'>(.*?)</a>").matcher(affirm);
        if (!matcher.find()) {
            return null;
        }
        String strGroup = matcher.group();
        Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
        return m232771g(strGroup);
    }

    /* renamed from: f */
    public static final String m232770f(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Matcher matcher = Pattern.compile("<span class='([^']*?)affirm-logo(.*?)'>(.*?)</span>[.]").matcher(str);
        if (!matcher.find()) {
            return null;
        }
        String strGroup = matcher.group();
        Intrinsics.m123812g(strGroup);
        return C41405k.m130407J(str, strGroup, "", false, 4, null);
    }

    @NotNull
    /* renamed from: g */
    public static final String m232771g(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new Regex("<(.*?)>").replace(str, "");
    }

    @NotNull
    /* renamed from: h */
    public static final String m232772h(@NotNull String str, @NotNull String tagName) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        return new Regex("<(/?)" + tagName + "(.*?)>").replace(str, "");
    }
}
