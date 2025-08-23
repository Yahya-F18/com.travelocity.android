package com.expedia.bookings.androidcommon.mojo.adapters.text;

import androidx.compose.material.C2711a4;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.mojo.adapters.text.MJTextViewKt;
import com.expedia.bookings.androidcommon.mojo.utils.MojoUtilsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ThemeElement;
import db3.C21573d;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C7423y;
import kotlin.FontWeight;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p307i2.C33520k;
import p307i2.C33529t;
import p396l2.C42773v;
import p724x1.C81400d;
import p724x1.SpanStyle;
import p724x1.TextStyle;

/* compiled from: MJTextView.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u001c\u0010\b\u001a\u0015\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0015\u0010!\u001a\u00020 2\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lcom/expediagroup/ui/platform/mojo/protocol/model/TextElement;", "model", "", "MJTextView", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/TextElement;Landroidx/compose/runtime/a;I)V", "textElement", "Lc2/y;", "getFontStyle", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/TextElement;)I", "Lc2/d0;", "getFontWeight", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/TextElement;)Lc2/d0;", "Lmd3/d;", "getEGDSTextWeight", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/TextElement;)Lmd3/d;", "Li2/k;", "getTextDecoration", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/TextElement;)Li2/k;", "Ll2/v;", "size", "Lx1/e0;", "getNestedStyle-r9BaKPg", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/TextElement;JLandroidx/compose/runtime/a;I)Lx1/e0;", "getNestedStyle", "", "getNestedText", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/TextElement;)Ljava/lang/String;", "Li2/j;", "getTextAlignment", "Lmd3/c;", "getEGDSTextTheme", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/TextElement;)Lmd3/c;", "Lmd3/a;", "getEGDSTextStyle", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/TextElement;)Lmd3/a;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class MJTextViewKt {
    public static final void MJTextView(@NotNull final TextElement model, InterfaceC3048a interfaceC3048a, final int i14) {
        int iIntValue;
        InterfaceC3048a interfaceC3048a2;
        Integer maxLines;
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(687080348);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(model) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(687080348, i15, -1, "com.expedia.bookings.androidcommon.mojo.adapters.text.MJTextView (MJTextView.kt:25)");
            }
            int textAlignment = getTextAlignment(model);
            if (model.getMaxLines() == null || ((maxLines = model.getMaxLines()) != null && maxLines.intValue() == 0)) {
                iIntValue = Integer.MAX_VALUE;
            } else {
                Integer maxLines2 = model.getMaxLines();
                Intrinsics.m123812g(maxLines2);
                iIntValue = maxLines2.intValue();
            }
            int i16 = iIntValue;
            long fontSizeFromToken = MojoUtilsKt.getFontSizeFromToken(model.getSize(), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-1932409472);
            C81400d.a aVar = new C81400d.a(0, 1, null);
            interfaceC3048aMo12172C.mo12271u(-1932408052);
            List<Element> children = model.getChildren();
            Intrinsics.checkNotNullExpressionValue(children, "getChildren(...)");
            for (Element element : children) {
                interfaceC3048aMo12172C.mo12271u(-1932407101);
                if (element instanceof TextNodeElement) {
                    aVar.append(((TextNodeElement) element).getText());
                } else if (element instanceof TextElement) {
                    int iM257456o = aVar.m257456o(m279863getNestedStyler9BaKPg((TextElement) element, fontSizeFromToken, interfaceC3048aMo12172C, 0));
                    try {
                        aVar.m257448g(getNestedText((TextElement) element));
                        Unit unit = Unit.f159932a;
                    } finally {
                        aVar.m257453l(iM257456o);
                    }
                } else {
                    continue;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            C81400d c81400dM257458q = aVar.m257458q();
            interfaceC3048aMo12172C.mo12262r();
            if (model.getColor() != null) {
                interfaceC3048aMo12172C.mo12271u(225283134);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C2711a4.m10604c(c81400dM257458q, null, MojoUtilsKt.resolveColorToken(model.getColor(), interfaceC3048aMo12172C, 0), fontSizeFromToken, C7423y.m31186c(getFontStyle(model)), getFontWeight(model), C21573d.m63398a(), 0L, getTextDecoration(model), C33519j.m99518h(textAlignment), 0L, C33529t.INSTANCE.m99604b(), false, i16, 0, null, null, TextStyle.m257796c((TextStyle) interfaceC3048aMo12172C.mo12231e(C2711a4.m10606e()), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, C42773v.INSTANCE.m134870a(), null, null, null, 0, 0, null, 16646143, null), interfaceC3048a2, 0, 48, 119938);
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(225810103);
                C18465v0.m46469b(c81400dM257458q, getEGDSTextStyle(model), null, C33529t.INSTANCE.m99604b(), i16, null, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | 3072, 36);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: h63.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MJTextViewKt.MJTextView$lambda$3(model, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJTextView$lambda$3(TextElement textElement, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MJTextView(textElement, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @NotNull
    public static final AbstractC52073a getEGDSTextStyle(@NotNull TextElement model) {
        Intrinsics.checkNotNullParameter(model, "model");
        EnumC52076d eGDSTextWeight = getEGDSTextWeight(model);
        EnumC52075c eGDSTextTheme = getEGDSTextTheme(model);
        int textAlignment = getTextAlignment(model);
        C33520k textDecoration = getTextDecoration(model);
        String textSize = model.getTextSize();
        if (textSize != null) {
            switch (textSize.hashCode()) {
                case 48625:
                    if (textSize.equals("100")) {
                        return new AbstractC52073a.a(eGDSTextWeight, eGDSTextTheme, textAlignment, textDecoration, null);
                    }
                    break;
                case 49586:
                    if (textSize.equals("200")) {
                        return new AbstractC52073a.b(eGDSTextWeight, eGDSTextTheme, textAlignment, textDecoration, null);
                    }
                    break;
                case 51508:
                    if (textSize.equals("400")) {
                        return new AbstractC52073a.d(eGDSTextWeight, eGDSTextTheme, textAlignment, textDecoration, null);
                    }
                    break;
                case 52469:
                    if (textSize.equals("500")) {
                        return new AbstractC52073a.e(eGDSTextWeight, eGDSTextTheme, textAlignment, textDecoration, null);
                    }
                    break;
                case 53430:
                    if (textSize.equals("600")) {
                        return new AbstractC52073a.f(eGDSTextWeight, eGDSTextTheme, textAlignment, textDecoration, null);
                    }
                    break;
                case 54391:
                    if (textSize.equals("700")) {
                        return new AbstractC52073a.g(eGDSTextWeight, eGDSTextTheme, textAlignment, textDecoration, null);
                    }
                    break;
                case 55352:
                    if (textSize.equals("800")) {
                        return new AbstractC52073a.h(eGDSTextWeight, eGDSTextTheme, textAlignment, textDecoration, null);
                    }
                    break;
                case 56313:
                    if (textSize.equals("900")) {
                        return new AbstractC52073a.i(eGDSTextWeight, eGDSTextTheme, textAlignment, textDecoration, null);
                    }
                    break;
            }
        }
        return new AbstractC52073a.c(eGDSTextWeight, eGDSTextTheme, textAlignment, textDecoration, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @NotNull
    public static final EnumC52075c getEGDSTextTheme(@NotNull TextElement model) {
        Intrinsics.checkNotNullParameter(model, "model");
        String theme = model.getTheme();
        if (theme != null) {
            switch (theme.hashCode()) {
                case -817598092:
                    if (theme.equals("secondary")) {
                        return EnumC52075c.f208143n;
                    }
                    break;
                case 102970646:
                    if (theme.equals(ThemeElement.JSON_PROPERTY_LIGHT)) {
                        return EnumC52075c.f208141l;
                    }
                    break;
                case 358728774:
                    if (theme.equals("loyalty")) {
                        return EnumC52075c.f208138i;
                    }
                    break;
                case 747805177:
                    if (theme.equals("positive")) {
                        return EnumC52075c.f208136g;
                    }
                    break;
                case 921111605:
                    if (theme.equals("negative")) {
                        return EnumC52075c.f208137h;
                    }
                    break;
                case 1189352828:
                    if (theme.equals("emphasis")) {
                        return EnumC52075c.f208135f;
                    }
                    break;
                case 1237276700:
                    if (theme.equals("global-loyalty")) {
                        return EnumC52075c.f208139j;
                    }
                    break;
                case 1312628413:
                    if (theme.equals("standard")) {
                        return EnumC52075c.f208142m;
                    }
                    break;
                case 1959910192:
                    if (theme.equals("inverse")) {
                        return EnumC52075c.f208140k;
                    }
                    break;
            }
        }
        return EnumC52075c.f208134e;
    }

    @NotNull
    public static final EnumC52076d getEGDSTextWeight(@NotNull TextElement textElement) {
        Intrinsics.checkNotNullParameter(textElement, "textElement");
        String weight = textElement.getWeight();
        if (weight != null) {
            int iHashCode = weight.hashCode();
            if (iHashCode != -1078030475) {
                if (iHashCode == 3029637 && weight.equals("bold")) {
                    return EnumC52076d.f208150g;
                }
            } else if (weight.equals("medium")) {
                return EnumC52076d.f208149f;
            }
        }
        return EnumC52076d.f208148e;
    }

    public static final int getFontStyle(@NotNull TextElement textElement) {
        Intrinsics.checkNotNullParameter(textElement, "textElement");
        return Intrinsics.m123810e(textElement.getDecoration(), "italic") ? C7423y.INSTANCE.m31193a() : C7423y.INSTANCE.m31194b();
    }

    @NotNull
    public static final FontWeight getFontWeight(@NotNull TextElement textElement) {
        Intrinsics.checkNotNullParameter(textElement, "textElement");
        String weight = textElement.getWeight();
        if (weight != null) {
            int iHashCode = weight.hashCode();
            if (iHashCode != -1078030475) {
                if (iHashCode == 3029637 && weight.equals("bold")) {
                    return FontWeight.INSTANCE.m31075a();
                }
            } else if (weight.equals("medium")) {
                return FontWeight.INSTANCE.m31077c();
            }
        }
        return FontWeight.INSTANCE.m31078d();
    }

    @NotNull
    /* renamed from: getNestedStyle-r9BaKPg, reason: not valid java name */
    public static final SpanStyle m279863getNestedStyler9BaKPg(@NotNull TextElement textElement, long j14, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(textElement, "textElement");
        interfaceC3048a.mo12271u(-376854781);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-376854781, i14, -1, "com.expedia.bookings.androidcommon.mojo.adapters.text.getNestedStyle (MJTextView.kt:112)");
        }
        long jResolveColorToken = MojoUtilsKt.resolveColorToken(textElement.getColor(), interfaceC3048a, 0);
        int fontStyle = getFontStyle(textElement);
        FontWeight fontWeight = getFontWeight(textElement);
        Intrinsics.m123813h(fontWeight, "null cannot be cast to non-null type androidx.compose.ui.text.font.FontWeight");
        SpanStyle spanStyle = new SpanStyle(jResolveColorToken, j14, fontWeight, C7423y.m31186c(fontStyle), null, null, null, 0L, null, null, null, 0L, getTextDecoration(textElement), null, null, null, 61424, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return spanStyle;
    }

    @NotNull
    public static final String getNestedText(@NotNull TextElement textElement) {
        Object next;
        Intrinsics.checkNotNullParameter(textElement, "textElement");
        List<Element> children = textElement.getChildren();
        Intrinsics.checkNotNullExpressionValue(children, "getChildren(...)");
        Iterator<T> it = children.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Element) next) instanceof TextNodeElement) {
                break;
            }
        }
        Intrinsics.m123813h(next, "null cannot be cast to non-null type com.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement");
        String text = ((TextNodeElement) next).getText();
        return text == null ? "" : text;
    }

    public static final int getTextAlignment(@NotNull TextElement model) {
        Intrinsics.checkNotNullParameter(model, "model");
        String align = model.getAlign();
        if (align != null) {
            int iHashCode = align.hashCode();
            if (iHashCode != -1364013995) {
                if (iHashCode != 3317767) {
                    if (iHashCode == 108511772 && align.equals("right")) {
                        return C33519j.INSTANCE.m99526b();
                    }
                } else if (align.equals("left")) {
                    return C33519j.INSTANCE.m99530f();
                }
            } else if (align.equals("center")) {
                return C33519j.INSTANCE.m99525a();
            }
        }
        return C33519j.INSTANCE.m99530f();
    }

    @NotNull
    public static final C33520k getTextDecoration(@NotNull TextElement textElement) {
        Intrinsics.checkNotNullParameter(textElement, "textElement");
        String decoration = textElement.getDecoration();
        if (decoration != null) {
            int iHashCode = decoration.hashCode();
            if (iHashCode != -1026963764) {
                if (iHashCode == -950577103 && decoration.equals("lineThrough")) {
                    return C33520k.INSTANCE.m99539b();
                }
            } else if (decoration.equals("underline")) {
                return C33520k.INSTANCE.m99541d();
            }
        }
        return C33520k.INSTANCE.m99540c();
    }
}
