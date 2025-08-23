package ly2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p166d2.TextFieldValue;
import p724x1.C81433t0;

/* compiled from: rememberSuggestions.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aQ\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00010\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"T", "", "aIPhrases", "Ln0/i1;", "Ld2/q0;", "input", "Lkotlin/Function1;", "", "selector", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Ln0/i1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Ln0/i1;", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ly2.m */
/* loaded from: classes2.dex */
public final class C45683m {
    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC53449i1<List<T>> m143943a(@NotNull List<? extends T> aIPhrases, @NotNull InterfaceC53449i1<TextFieldValue> input, @NotNull Function1<? super T, String> selector, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(aIPhrases, "aIPhrases");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(selector, "selector");
        interfaceC3048a.mo12271u(-146018433);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-146018433, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.bexai.rememberSuggestions (rememberSuggestions.kt:13)");
        }
        String strM62133h = input.getValue().m62133h();
        int iM257762i = C81433t0.m257762i(input.getValue().getSelection());
        interfaceC3048a.mo12271u(-112959211);
        boolean zMo12268t = interfaceC3048a.mo12268t(strM62133h) | interfaceC3048a.mo12283y(iM257762i);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            ArrayList arrayList = new ArrayList();
            for (T t14 : aIPhrases) {
                String strM122986b = C45684n.m143946c(input.getValue()).m122986b();
                if (strM122986b.length() > 0) {
                    String strInvoke = selector.invoke(t14);
                    Locale locale = Locale.ROOT;
                    String lowerCase = strInvoke.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String strSubstring = strM122986b.substring(1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    String lowerCase2 = strSubstring.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (StringsKt.m130301U(lowerCase, lowerCase2, false, 2, null)) {
                        arrayList.add(t14);
                    }
                }
            }
            objMo12199O = C53513x2.m167685f(arrayList, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC53449i1<List<T>> interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53449i1;
    }
}
