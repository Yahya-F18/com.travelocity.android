package ct2;

import a40.TravelContentTextQuery;
import c40.RichText;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsHeading;
import ge.EgdsInlineLink;
import ge.EgdsPlainText;
import ge.EgdsSpannableText;
import ge.EgdsStylizedText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import ke.ClientSideAnalytics;
import ke.HttpURI;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.hn0;
import md0.sn3;
import md0.tn3;
import md0.um0;
import md0.uq4;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import tp3.C73923a;

/* compiled from: TravelContentTextRichText.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a5\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a'\u0010\u0018\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a!\u0010\u001b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u0012¨\u0006\u001c"}, m122960d2 = {"Lc40/d;", "", "La40/a$f;", "g", "(Lc40/d;)Ljava/util/List;", "Lct2/a;", LocalState.JSON_PROPERTY_PARENT, "child", "", "Lge/n7$b;", "contents", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lct2/a;Lct2/a;Ljava/util/List;)V", "", TextNodeElement.JSON_PROPERTY_TEXT, "type", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Lge/n7$b;", "e", "(Ljava/lang/String;)Lge/n7$b;", "", "isEmphasized", "isBold", PhoneLaunchActivity.TAG, "(Ljava/lang/String;ZZ)Lge/n7$b;", "url", "d", "travel-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ct2.w */
/* loaded from: classes2.dex */
public final class C20653w {

    /* compiled from: TravelContentTextRichText.kt */
    @Metadata(m122959d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, m122960d2 = {"ct2/w$a", "Ltp3/a;", "", "Lct2/a;", "travel-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ct2.w$a */
    public static final class a extends C73923a<List<? extends Child>> {
    }

    /* renamed from: a */
    public static final void m60552a(Child child, Child child2, List<EgdsSpannableText.InlineContent> list) {
        Child child3;
        Child child4;
        Child child5;
        if (child2 == null) {
            return;
        }
        String type = child2.getType();
        if (type == null) {
            type = child != null ? child.getType() : null;
        }
        if (Intrinsics.m123810e(type, EnumC20634d.f71200e.getType()) || Intrinsics.m123810e(type, EnumC20634d.f71201f.getType()) || Intrinsics.m123810e(type, EnumC20634d.f71202g.getType()) || Intrinsics.m123810e(type, EnumC20634d.f71203h.getType()) || Intrinsics.m123810e(type, EnumC20634d.f71204i.getType()) || Intrinsics.m123810e(type, EnumC20634d.f71205j.getType())) {
            String text = child2.getText();
            if (text != null) {
                list.add(m60554c(text, type));
            }
        } else {
            boolean z14 = true;
            boolean zM123810e = false;
            if (Intrinsics.m123810e(type, "paragraph")) {
                String text2 = child2.getText();
                if (text2 != null) {
                    Boolean bold = child2.getBold();
                    Boolean bool = Boolean.TRUE;
                    if (Intrinsics.m123810e(bold, bool) || Intrinsics.m123810e(child2.getEmphasis(), bool) || Intrinsics.m123810e(child2.getItalic(), bool)) {
                        if (!Intrinsics.m123810e(child2.getEmphasis(), bool) && !Intrinsics.m123810e(child2.getItalic(), bool)) {
                            z14 = false;
                        }
                        list.add(m60557f(text2, z14, Intrinsics.m123810e(child2.getBold(), bool)));
                    } else {
                        list.add(m60556e(text2));
                    }
                }
            } else if (Intrinsics.m123810e(type, "link")) {
                String text3 = child2.getText();
                if (text3 != null) {
                    list.add(m60555d(text3, child != null ? child.getUrl() : null));
                }
            } else {
                if (!Intrinsics.m123810e(type, "placeholder")) {
                    return;
                }
                String value = child2.getValue();
                if (value != null) {
                    List<Child> listM60492b = child2.m60492b();
                    if (!((listM60492b == null || (child5 = (Child) CollectionsKt.m123365x0(listM60492b, 0)) == null) ? false : Intrinsics.m123810e(child5.getEmphasis(), Boolean.TRUE))) {
                        List<Child> listM60492b2 = child2.m60492b();
                        if (!((listM60492b2 == null || (child4 = (Child) CollectionsKt.m123365x0(listM60492b2, 0)) == null) ? false : Intrinsics.m123810e(child4.getItalic(), Boolean.TRUE))) {
                            z14 = false;
                        }
                    }
                    List<Child> listM60492b3 = child2.m60492b();
                    if (listM60492b3 != null && (child3 = (Child) CollectionsKt.m123365x0(listM60492b3, 0)) != null) {
                        zM123810e = Intrinsics.m123810e(child3.getBold(), Boolean.TRUE);
                    }
                    list.add(m60557f(value, z14, zM123810e));
                }
            }
        }
        List<Child> listM60492b4 = child2.m60492b();
        if (listM60492b4 != null) {
            Iterator<T> it = listM60492b4.iterator();
            while (it.hasNext()) {
                m60552a(child2, (Child) it.next(), list);
            }
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m60553b(Child child, Child child2, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            child = null;
        }
        if ((i14 & 2) != 0) {
            child2 = null;
        }
        m60552a(child, child2, list);
    }

    /* renamed from: c */
    public static final EgdsSpannableText.InlineContent m60554c(String str, String str2) {
        String upperCase = str2.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return new EgdsSpannableText.InlineContent("egdsHeading", null, null, new EgdsHeading(str, um0.valueOf(upperCase)), null, null, null);
    }

    /* renamed from: d */
    public static final EgdsSpannableText.InlineContent m60555d(String str, String str2) {
        return new EgdsSpannableText.InlineContent("egdsInlineLink", null, null, null, null, new EgdsInlineLink(str, false, hn0.f192392h, new EgdsInlineLink.LinkAction("uiLinkAction", new UiLinkAction(null, new UiLinkAction.Resource("uri", new Uri("httpURI", str2 == null ? "" : str2, new HttpURI(str2 == null ? "" : str2, ""), null, null, null)), uq4.f202406g, new UiLinkAction.Analytics("clientSideAnalytics", new ClientSideAnalytics("", "", vr0.f205000g))))), null);
    }

    /* renamed from: e */
    public static final EgdsSpannableText.InlineContent m60556e(String str) {
        return new EgdsSpannableText.InlineContent("egdsPlainText", null, new EgdsPlainText(str, str), null, null, null, null);
    }

    /* renamed from: f */
    public static final EgdsSpannableText.InlineContent m60557f(String str, boolean z14, boolean z15) {
        return new EgdsSpannableText.InlineContent("egdsStylizedText", null, null, null, null, null, new EgdsStylizedText(str, z14 ? sn3.f200930g : sn3.f200937n, z15 ? tn3.f201664g : tn3.f201667j, null));
    }

    @NotNull
    /* renamed from: g */
    public static final List<TravelContentTextQuery.Description> m60558g(@NotNull RichText richText) {
        String text;
        Intrinsics.checkNotNullParameter(richText, "<this>");
        ArrayList arrayList = new ArrayList();
        List<Child> list = (List) C20633c.f71197a.m60501b().m53907m(richText.getValue(), new a().getType());
        Intrinsics.m123812g(list);
        for (Child child : list) {
            ArrayList<EgdsSpannableText.InlineContent> arrayList2 = new ArrayList();
            m60553b(null, child, arrayList2, 1, null);
            if (!arrayList2.isEmpty()) {
                StringBuilder sb4 = new StringBuilder();
                for (EgdsSpannableText.InlineContent inlineContent : arrayList2) {
                    EgdsPlainText egdsPlainText = inlineContent.getEgdsPlainText();
                    if (egdsPlainText == null || (text = egdsPlainText.getText()) == null) {
                        EgdsStylizedText egdsStylizedText = inlineContent.getEgdsStylizedText();
                        if (egdsStylizedText != null) {
                            text = egdsStylizedText.getText();
                        } else {
                            EgdsInlineLink egdsInlineLink = inlineContent.getEgdsInlineLink();
                            text = egdsInlineLink != null ? egdsInlineLink.getText() : null;
                            if (text == null) {
                                text = "";
                            }
                        }
                    }
                    sb4.append(text);
                }
                List listM123527n = C41063f.m123527n();
                String string = sb4.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                arrayList.add(new TravelContentTextQuery.Description("egdsSpannableText", null, new EgdsSpannableText(listM123527n, arrayList2, string), null));
            }
        }
        return arrayList;
    }
}
