package com.expediagroup.egds.components.core.composables;

import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18517b;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import db3.C21573d;
import db3.C21585p;
import db3.EGDSColorTheme;
import jb3.C36377f;
import kb3.EnumC39133a;
import kotlin.AbstractC7402n;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: EGDSTypography.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001ad\u0010\u0013\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/expediagroup/egds/components/core/composables/z0;", C20314k.a.f69536h, "Lmd3/e;", "style", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lcom/expediagroup/egds/components/core/composables/z0;Lmd3/e;Landroidx/compose/runtime/a;II)V", "", TextNodeElement.JSON_PROPERTY_TEXT, "contentDescription", "", "isFirstParagraph", "Lkb3/a;", "maxLines", "Li2/j;", "headingAlignment", "textAlign", "b", "(Ljava/lang/String;Lmd3/e;Landroidx/compose/ui/Modifier;Ljava/lang/String;ZLkb3/a;Li2/j;ILandroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/graphics/Color;", "d", "(Lmd3/e;Landroidx/compose/runtime/a;I)J", "fontNameToken", "Lc2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Lc2/n;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.a1 */
/* loaded from: classes7.dex */
public final class C18400a1 {

    /* compiled from: EGDSTypography.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.a1$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f56227d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTypographyAttributes f56228e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC52077e f56229f;

        /* renamed from: g */
        public final /* synthetic */ int f56230g;

        /* renamed from: h */
        public final /* synthetic */ int f56231h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Modifier modifier, EGDSTypographyAttributes eGDSTypographyAttributes, AbstractC52077e abstractC52077e, int i14, int i15) {
            super(2);
            this.f56227d = modifier;
            this.f56228e = eGDSTypographyAttributes;
            this.f56229f = abstractC52077e;
            this.f56230g = i14;
            this.f56231h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18400a1.m45685a(this.f56227d, this.f56228e, this.f56229f, interfaceC3048a, C53512x1.m167679a(this.f56230g | 1), this.f56231h);
        }
    }

    /* compiled from: EGDSTypography.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.a1$b */
    public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56232d;

        /* renamed from: e */
        public final /* synthetic */ String f56233e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC52077e f56234f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2, AbstractC52077e abstractC52077e) {
            super(1);
            this.f56232d = str;
            this.f56233e = str2;
            this.f56234f = abstractC52077e;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String str = this.f56232d;
            if (str == null) {
                str = this.f56233e;
            }
            C77035t.m241632d0(semantics, str);
            if (this.f56234f.mo163796h()) {
                C77035t.m241667v(semantics);
            }
        }
    }

    /* compiled from: EGDSTypography.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.a1$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56235d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC52077e f56236e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f56237f;

        /* renamed from: g */
        public final /* synthetic */ String f56238g;

        /* renamed from: h */
        public final /* synthetic */ boolean f56239h;

        /* renamed from: i */
        public final /* synthetic */ EnumC39133a f56240i;

        /* renamed from: j */
        public final /* synthetic */ C33519j f56241j;

        /* renamed from: k */
        public final /* synthetic */ int f56242k;

        /* renamed from: l */
        public final /* synthetic */ int f56243l;

        /* renamed from: m */
        public final /* synthetic */ int f56244m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, AbstractC52077e abstractC52077e, Modifier modifier, String str2, boolean z14, EnumC39133a enumC39133a, C33519j c33519j, int i14, int i15, int i16) {
            super(2);
            this.f56235d = str;
            this.f56236e = abstractC52077e;
            this.f56237f = modifier;
            this.f56238g = str2;
            this.f56239h = z14;
            this.f56240i = enumC39133a;
            this.f56241j = c33519j;
            this.f56242k = i14;
            this.f56243l = i15;
            this.f56244m = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C18400a1.m45686b(this.f56235d, this.f56236e, this.f56237f, this.f56238g, this.f56239h, this.f56240i, this.f56241j, this.f56242k, interfaceC3048a, C53512x1.m167679a(this.f56243l | 1), this.f56244m);
        }
    }

    /* renamed from: a */
    public static final void m45685a(Modifier modifier, @NotNull EGDSTypographyAttributes attributes, @NotNull AbstractC52077e style, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(style, "style");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1090796967);
        Modifier modifier2 = (i15 & 1) != 0 ? Modifier.INSTANCE : modifier;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1090796967, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSTypography (EGDSTypography.kt:43)");
        }
        m45686b(attributes.getText(), style, modifier2, attributes.getContentDescription(), attributes.getIsFirstParagraph(), attributes.getMaxLines(), attributes.getHeadingAlignment(), attributes.getTextAlign(), interfaceC3048aMo12172C, ((i14 >> 3) & 112) | ((i14 << 6) & 896), 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(modifier2, attributes, style, i14, i15));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x011b  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45686b(@org.jetbrains.annotations.NotNull java.lang.String r69, @org.jetbrains.annotations.NotNull md3.AbstractC52077e r70, androidx.compose.p019ui.Modifier r71, java.lang.String r72, boolean r73, kb3.EnumC39133a r74, p307i2.C33519j r75, int r76, androidx.compose.runtime.InterfaceC3048a r77, int r78, int r79) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 762
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18400a1.m45686b(java.lang.String, md3.e, androidx.compose.ui.Modifier, java.lang.String, boolean, kb3.a, i2.j, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final AbstractC7402n m45687c(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1350131839) {
            if (iHashCode != 72286701) {
                if (iHashCode == 1172396731 && str.equals("standard__body_font_name")) {
                    return C18517b.m48103a();
                }
            } else if (str.equals("standard__headline_font_name")) {
                return C18517b.m48105c();
            }
        } else if (str.equals("standard__display_font_name")) {
            return C18517b.m48104b();
        }
        return C21573d.m63398a();
    }

    /* renamed from: d */
    public static final long m45688d(@NotNull AbstractC52077e style, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(style, "style");
        interfaceC3048a.mo12271u(-1045151071);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1045151071, i14, -1, "com.expediagroup.egds.components.core.composables.typographyTextColor (EGDSTypography.kt:104)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
        long jM108770a = colorM13116j == null ? C36377f.m108770a(style.mo163789a(), interfaceC3048a, 0) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM108770a;
    }
}
