package ly2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import fz2.C28636p;
import fz2.LinkInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.FontWeight;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p166d2.TextFieldValue;
import p307i2.C33520k;
import p724x1.C81400d;
import p724x1.C81433t0;
import p724x1.C81435u0;
import p724x1.SpanStyle;

/* compiled from: utils.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a#\u0010\u000e\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u00112\u0006\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0015\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a%\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0017*\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0000¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"", TextNodeElement.JSON_PROPERTY_TEXT, "", "wordsToHighlight", "Landroidx/compose/ui/graphics/Color;", OTUXParamsKeys.OT_UX_LINK_COLOR, "annotationKey", "Lx1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/util/List;JLjava/lang/String;)Lx1/d;", "Ln0/i1;", "Ld2/q0;", "input", ModuleResponse.JSON_PROPERTY_ELEMENT, "b", "(Ln0/i1;Ljava/lang/String;)Ld2/q0;", "textFieldValue", "Lkotlin/Triple;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ld2/q0;)Lkotlin/Triple;", "d", "(Lx1/d;)Lx1/d;", "delimiter", "Lkotlin/Pair;", "e", "(Ljava/lang/String;Ljava/lang/String;)Lkotlin/Pair;", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ly2.n */
/* loaded from: classes2.dex */
public final class C45684n {
    @NotNull
    /* renamed from: a */
    public static final C81400d m143944a(@NotNull String text, @NotNull List<String> wordsToHighlight, long j14, @NotNull String annotationKey) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(wordsToHighlight, "wordsToHighlight");
        Intrinsics.checkNotNullParameter(annotationKey, "annotationKey");
        List<LinkInfo> listM85295b = C28636p.INSTANCE.m85295b(text);
        if (wordsToHighlight.isEmpty() && listM85295b.isEmpty()) {
            return new C81400d(text, null, null, 6, null);
        }
        List<String> list = wordsToHighlight;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add("@" + ((String) it.next()));
        }
        Matcher matcher = Pattern.compile("(^|\\s|\\n)(" + CollectionsKt.m123302E0(arrayList, "|", null, null, 0, null, null, 62, null) + ")\\b").matcher(text);
        int i14 = 0;
        C81400d.a aVar = new C81400d.a(0, 1, null);
        while (matcher.find()) {
            int iStart = matcher.start();
            int iEnd = matcher.end();
            String strSubstring = text.substring(i14, iStart);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            aVar.m257448g(strSubstring);
            int iM257456o = aVar.m257456o(new SpanStyle(0L, 0L, FontWeight.INSTANCE.m31075a(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null));
            try {
                String strSubstring2 = text.substring(iStart, iEnd);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                aVar.m257448g(strSubstring2);
                Unit unit = Unit.f159932a;
                aVar.m257453l(iM257456o);
                i14 = iEnd;
            } catch (Throwable th4) {
                aVar.m257453l(iM257456o);
                throw th4;
            }
        }
        if (i14 < text.length()) {
            String strSubstring3 = text.substring(i14);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            aVar.m257448g(strSubstring3);
        }
        for (LinkInfo linkInfo : listM85295b) {
            aVar.m257444c(new SpanStyle(j14, 0L, null, null, null, null, null, 0L, null, null, null, 0L, C33520k.INSTANCE.m99541d(), null, null, null, 61438, null), linkInfo.getStart(), linkInfo.getEnd());
            aVar.m257442a(annotationKey, linkInfo.getUrl(), linkInfo.getStart(), linkInfo.getEnd());
        }
        return aVar.m257458q();
    }

    @NotNull
    /* renamed from: b */
    public static final TextFieldValue m143945b(@NotNull InterfaceC53449i1<TextFieldValue> input, @NotNull String element) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(element, "element");
        String str = "@" + element + " ";
        Triple<String, String, String> tripleM143946c = m143946c(input.getValue());
        String strM122985a = tripleM143946c.m122985a();
        String strM122986b = tripleM143946c.m122986b();
        return new TextFieldValue(strM122985a + str + tripleM143946c.m122987c(), C81435u0.m257777a(C81433t0.m257762i(input.getValue().getSelection()) + (str.length() - strM122986b.length())), (C81433t0) null, 4, (DefaultConstructorMarker) null);
    }

    @NotNull
    /* renamed from: c */
    public static final Triple<String, String, String> m143946c(@NotNull TextFieldValue textFieldValue) {
        Intrinsics.checkNotNullParameter(textFieldValue, "textFieldValue");
        String strM62133h = textFieldValue.m62133h();
        int iM257762i = C81433t0.m257762i(textFieldValue.getSelection());
        String strSubstring = strM62133h.substring(0, iM257762i);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = strM62133h.substring(iM257762i);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        Pair<String, String> pairM143948e = m143948e(strSubstring, "@");
        return new Triple<>(pairM143948e.m122967a(), pairM143948e.m122968b(), strSubstring2);
    }

    @NotNull
    /* renamed from: d */
    public static final C81400d m143947d(@NotNull C81400d text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Matcher matcher = Pattern.compile("\\*\\*(.*?)\\*\\*").matcher(text);
        int i14 = 0;
        C81400d.a aVar = new C81400d.a(0, 1, null);
        while (matcher.find()) {
            int iStart = matcher.start();
            int iEnd = matcher.end();
            aVar.m257449h(text.subSequence(i14, iStart));
            int iM257456o = aVar.m257456o(new SpanStyle(0L, 0L, FontWeight.INSTANCE.m31075a(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null));
            try {
                String strGroup = matcher.group(1);
                Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
                aVar.m257448g(strGroup);
                Unit unit = Unit.f159932a;
                aVar.m257453l(iM257456o);
                i14 = iEnd;
            } catch (Throwable th4) {
                aVar.m257453l(iM257456o);
                throw th4;
            }
        }
        aVar.m257449h(text.subSequence(i14, text.length()));
        return aVar.m257458q();
    }

    @NotNull
    /* renamed from: e */
    public static final Pair<String, String> m143948e(@NotNull String str, @NotNull String delimiter) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        int iS0 = StringsKt.m130349s0(str, delimiter, 0, false, 6, null);
        if (iS0 == -1) {
            return new Pair<>(str, "");
        }
        if (iS0 != 0 && str.charAt(iS0 - 1) != ' ') {
            return new Pair<>(str, "");
        }
        String strSubstring = str.substring(0, iS0);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = str.substring(iS0);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return new Pair<>(strSubstring, strSubstring2);
    }
}
