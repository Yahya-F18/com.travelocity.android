package com.expediagroup.egds.components.core.composables;

import android.content.Context;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.foundation.text.C2376e;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb3.C7835a;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18525j;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import db3.C21573d;
import db3.C21585p;
import db3.EGDSColorTheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jb3.C36377f;
import jb3.C36378g;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.StringsKt;
import ob3.C57260b;
import org.jetbrains.annotations.NotNull;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p307i2.C33519j;
import p307i2.C33520k;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p607t1.C71326e;
import p607t1.C71327f;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.CustomAccessibilityAction;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import p724x1.SpanStyle;
import p724x1.TextLayoutResult;
import p724x1.TextStyle;
import tc3.AbstractC72106j;
import tc3.EGDSInlineLinkModel;
import tc3.EGDSLinkDimensions;
import tc3.EnumC72099c;

/* compiled from: EGDSLink.kt */
@Metadata(m122959d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a;\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a.\u0010\u0011\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a&\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001af\u0010'\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010!\u001a\u00020\u00142\b\b\u0002\u0010#\u001a\u00020\"2\u0014\b\u0002\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00050$H\u0003ø\u0001\u0000¢\u0006\u0004\b'\u0010(\u001a\u001f\u0010*\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020)2\u0006\u0010 \u001a\u00020\u001fH\u0003¢\u0006\u0004\b*\u0010+\u001a<\u0010/\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0001\u0010,\u001a\u00020\"2\u0006\u0010!\u001a\u00020\u00142\u0006\u0010.\u001a\u00020-H\u0003ø\u0001\u0000¢\u0006\u0004\b/\u00100\u001a'\u00103\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u0007H\u0001¢\u0006\u0004\b3\u00104\u001a'\u00105\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u0007H\u0001¢\u0006\u0004\b5\u00104\u001a7\u00107\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u0007062\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b7\u00108\u001a\u0017\u00109\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b9\u0010:\u001a\u0013\u0010;\u001a\u00020\r*\u00020-H\u0003¢\u0006\u0004\b;\u0010<\u001a\u0013\u0010=\u001a\u00020\r*\u00020-H\u0003¢\u0006\u0004\b=\u0010<\u001a-\u0010D\u001a\u00020C2\u0006\u0010\u001a\u001a\u00020>2\u0006\u0010?\u001a\u00020>2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020A0@H\u0003¢\u0006\u0004\bD\u0010E\u001a\u0019\u0010G\u001a\b\u0012\u0004\u0012\u00020F0@*\u00020)H\u0000¢\u0006\u0004\bG\u0010H\u001a!\u0010J\u001a\u00020C2\u0006\u0010I\u001a\u00020>2\b\b\u0002\u0010\u0013\u001a\u00020\u0007H\u0003¢\u0006\u0004\bJ\u0010K\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006L"}, m122960d2 = {"Ltc3/j;", "style", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onClick", "", "previouslyClicked", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltc3/j;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/a;II)V", "Ll2/v;", "labelLineHeight", "Ll2/h;", "iconSizing", "Ll2/d;", "density", "j", "(Landroidx/compose/ui/Modifier;JFLl2/d;)Landroidx/compose/ui/Modifier;", "enabled", "Landroidx/compose/ui/graphics/Color;", OTUXParamsKeys.OT_UX_LINK_COLOR, "Lx1/e0;", "m", "(ZJLandroidx/compose/runtime/a;II)Lx1/e0;", "", TextNodeElement.JSON_PROPERTY_TEXT, "Li2/j;", OTUXParamsKeys.OT_UX_TEXT_ALIGNMENT, "Lx1/v0;", HeadingElement.JSON_PROPERTY_TEXT_STYLE, "Li2/k;", TextElement.JSON_PROPERTY_DECORATION, "color", "", "maxLines", "Lkotlin/Function1;", "Lx1/o0;", "onTextLayout", "d", "(Ljava/lang/CharSequence;ILx1/v0;Li2/k;Landroidx/compose/ui/Modifier;JILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ltc3/j$a;", "b", "(Ltc3/j$a;Li2/k;Landroidx/compose/runtime/a;I)V", "iconDrawable", "Ltc3/g;", "dimensions", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Ltc3/j;IJLtc3/g;Landroidx/compose/runtime/a;I)V", "inverse", "wasClicked", "r", "(ZZZLandroidx/compose/runtime/a;I)J", "s", "Ln0/i1;", "k", "(Landroidx/compose/ui/Modifier;Ltc3/j;Ln0/i1;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "p", "(Ltc3/j;)Z", "q", "(Ltc3/g;Landroidx/compose/runtime/a;I)F", "o", "", "linkKey", "", "Ltc3/a;", OTUXParamsKeys.OT_UX_LINKS, "Lx1/d;", "n", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Landroidx/compose/runtime/a;I)Lx1/d;", "Lv1/e;", "i", "(Ltc3/j$a;)Ljava/util/List;", "textLink", "l", "(Ljava/lang/String;ZLandroidx/compose/runtime/a;II)Lx1/d;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.b0 */
/* loaded from: classes7.dex */
public final class C18409b0 {

    /* compiled from: EGDSLink.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.b0$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final a f56301d = new a();

        public a() {
            super(0);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSLink.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.b0$b */
    public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC72106j f56302d;

        /* renamed from: e */
        public final /* synthetic */ Context f56303e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC72106j abstractC72106j, Context context) {
            super(1);
            this.f56302d = abstractC72106j;
            this.f56303e = context;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, this.f56302d.m225002d(this.f56303e));
            C77035t.m241666u0(semantics, "EGDSLinkText");
        }
    }

    /* compiled from: EGDSLink.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.b0$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC72106j f56304d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f56305e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f56306f;

        /* renamed from: g */
        public final /* synthetic */ boolean f56307g;

        /* renamed from: h */
        public final /* synthetic */ int f56308h;

        /* renamed from: i */
        public final /* synthetic */ int f56309i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC72106j abstractC72106j, Modifier modifier, Function0<Unit> function0, boolean z14, int i14, int i15) {
            super(2);
            this.f56304d = abstractC72106j;
            this.f56305e = modifier;
            this.f56306f = function0;
            this.f56307g = z14;
            this.f56308h = i14;
            this.f56309i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18409b0.m45711a(this.f56304d, this.f56305e, this.f56306f, this.f56307g, interfaceC3048a, C53512x1.m167679a(this.f56308h | 1), this.f56309i);
        }
    }

    /* compiled from: EGDSLink.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.b0$d */
    public static final class d extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC72106j.a f56310d;

        /* renamed from: e */
        public final /* synthetic */ C81400d f56311e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractC72106j.a aVar, C81400d c81400d) {
            super(1);
            this.f56310d = aVar;
            this.f56311e = c81400d;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            String string;
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "EGDSLinkInlinedText");
            CharSequence contentDescription = this.f56310d.getContentDescription();
            if (contentDescription == null || (string = contentDescription.toString()) == null) {
                string = this.f56311e.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String();
            }
            C77035t.m241632d0(semantics, string);
            C77035t.m241634e0(semantics, C18409b0.m45719i(this.f56310d));
            C77035t.m241640h0(semantics, true);
        }
    }

    /* compiled from: EGDSLink.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "position", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.b0$e */
    public static final class e extends Lambda implements Function1<Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C81400d f56312d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC72106j.a f56313e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C81400d c81400d, AbstractC72106j.a aVar) {
            super(1);
            this.f56312d = c81400d;
            this.f56313e = aVar;
        }

        /* renamed from: a */
        public final void m45730a(int i14) {
            Object next;
            Function0<Unit> function0M224969a;
            C81400d.Range range = (C81400d.Range) CollectionsKt.firstOrNull(this.f56312d.m257432j("LINK_TEXT", i14, i14));
            if (range != null) {
                Iterator<T> it = this.f56313e.getInlineLinks().m224974c().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    EGDSInlineLinkModel eGDSInlineLinkModel = (EGDSInlineLinkModel) next;
                    if (Intrinsics.m123810e(eGDSInlineLinkModel.getLinkText(), range.m257467g()) && eGDSInlineLinkModel.getEnabled()) {
                        break;
                    }
                }
                EGDSInlineLinkModel eGDSInlineLinkModel2 = (EGDSInlineLinkModel) next;
                if (eGDSInlineLinkModel2 == null || (function0M224969a = eGDSInlineLinkModel2.m224969a()) == null) {
                    return;
                }
                function0M224969a.invoke();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m45730a(num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSLink.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.b0$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC72106j.a f56314d;

        /* renamed from: e */
        public final /* synthetic */ C33520k f56315e;

        /* renamed from: f */
        public final /* synthetic */ int f56316f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(AbstractC72106j.a aVar, C33520k c33520k, int i14) {
            super(2);
            this.f56314d = aVar;
            this.f56315e = c33520k;
            this.f56316f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18409b0.m45712b(this.f56314d, this.f56315e, interfaceC3048a, C53512x1.m167679a(this.f56316f | 1));
        }
    }

    /* compiled from: EGDSLink.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.b0$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f56317d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC72106j f56318e;

        /* renamed from: f */
        public final /* synthetic */ int f56319f;

        /* renamed from: g */
        public final /* synthetic */ long f56320g;

        /* renamed from: h */
        public final /* synthetic */ EGDSLinkDimensions f56321h;

        /* renamed from: i */
        public final /* synthetic */ int f56322i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Modifier modifier, AbstractC72106j abstractC72106j, int i14, long j14, EGDSLinkDimensions eGDSLinkDimensions, int i15) {
            super(2);
            this.f56317d = modifier;
            this.f56318e = abstractC72106j;
            this.f56319f = i14;
            this.f56320g = j14;
            this.f56321h = eGDSLinkDimensions;
            this.f56322i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18409b0.m45713c(this.f56317d, this.f56318e, this.f56319f, this.f56320g, this.f56321h, interfaceC3048a, C53512x1.m167679a(this.f56322i | 1));
        }
    }

    /* compiled from: EGDSLink.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.b0$h */
    public static final class h extends Lambda implements Function1<TextLayoutResult, Unit> {

        /* renamed from: d */
        public static final h f56323d = new h();

        public h() {
            super(1);
        }

        /* renamed from: a */
        public final void m45731a(@NotNull TextLayoutResult it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
            m45731a(textLayoutResult);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSLink.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.b0$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CharSequence f56324d;

        /* renamed from: e */
        public final /* synthetic */ int f56325e;

        /* renamed from: f */
        public final /* synthetic */ TextStyle f56326f;

        /* renamed from: g */
        public final /* synthetic */ C33520k f56327g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f56328h;

        /* renamed from: i */
        public final /* synthetic */ long f56329i;

        /* renamed from: j */
        public final /* synthetic */ int f56330j;

        /* renamed from: k */
        public final /* synthetic */ Function1<TextLayoutResult, Unit> f56331k;

        /* renamed from: l */
        public final /* synthetic */ int f56332l;

        /* renamed from: m */
        public final /* synthetic */ int f56333m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(CharSequence charSequence, int i14, TextStyle textStyle, C33520k c33520k, Modifier modifier, long j14, int i15, Function1<? super TextLayoutResult, Unit> function1, int i16, int i17) {
            super(2);
            this.f56324d = charSequence;
            this.f56325e = i14;
            this.f56326f = textStyle;
            this.f56327g = c33520k;
            this.f56328h = modifier;
            this.f56329i = j14;
            this.f56330j = i15;
            this.f56331k = function1;
            this.f56332l = i16;
            this.f56333m = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18409b0.m45714d(this.f56324d, this.f56325e, this.f56326f, this.f56327g, this.f56328h, this.f56329i, this.f56330j, this.f56331k, interfaceC3048a, C53512x1.m167679a(this.f56332l | 1), this.f56333m);
        }
    }

    /* compiled from: EGDSLink.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.b0$j */
    public static final class j extends Lambda implements Function0<Boolean> {

        /* renamed from: d */
        public final /* synthetic */ EGDSInlineLinkModel f56334d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(EGDSInlineLinkModel eGDSInlineLinkModel) {
            super(0);
            this.f56334d = eGDSInlineLinkModel;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            this.f56334d.m224969a().invoke();
            return Boolean.TRUE;
        }
    }

    /* compiled from: EGDSLink.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.b0$k */
    public static final class k extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC72106j f56335d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f56336e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f56337f;

        /* compiled from: EGDSLink.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: com.expediagroup.egds.components.core.composables.b0$k$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f56338d;

            /* renamed from: e */
            public final /* synthetic */ Function0<Unit> f56339e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC53449i1<Boolean> interfaceC53449i1, Function0<Unit> function0) {
                super(0);
                this.f56338d = interfaceC53449i1;
                this.f56339e = function0;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f56338d.setValue(Boolean.TRUE);
                this.f56339e.invoke();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(AbstractC72106j abstractC72106j, InterfaceC53449i1<Boolean> interfaceC53449i1, Function0<Unit> function0) {
            super(3);
            this.f56335d = abstractC72106j;
            this.f56336e = interfaceC53449i1;
            this.f56337f = function0;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m45732a(@NotNull Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(-1061377120);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1061377120, i14, -1, "com.expediagroup.egds.components.core.composables.containerModifier.<anonymous> (EGDSLink.kt:332)");
            }
            Modifier modifierM7565I = C2043r1.m7565I(composed, null, false, 3, null);
            boolean zM45726p = C18409b0.m45726p(this.f56335d);
            C77024i c77024iM241438h = this.f56335d.getAccessibilityRole() == EnumC72099c.f289051e ? C77024i.m241438h(C77024i.INSTANCE.m241445a()) : null;
            interfaceC3048a.mo12271u(957795352);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C0015k.m16a();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(957790505);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f56336e) | interfaceC3048a.mo12268t(this.f56337f);
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f56336e;
            Function0<Unit> function0 = this.f56337f;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new a(interfaceC53449i1, function0);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C2258n.m8469b(modifierM7565I, interfaceC0016l, null, zM45726p, null, c77024iM241438h, (Function0) objMo12199O2, 8, null), "EGDSLink");
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM15206a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m45732a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* renamed from: a */
    public static final void m45711a(@NotNull AbstractC72106j style, Modifier modifier, Function0<Unit> function0, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        long j14;
        C33520k c33520k;
        Modifier modifier2;
        long j15;
        Function0<Unit> function02;
        Modifier modifier3;
        boolean z15;
        Intrinsics.checkNotNullParameter(style, "style");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(137053689);
        Modifier modifier4 = (i15 & 2) != 0 ? Modifier.INSTANCE : modifier;
        Function0<Unit> function03 = (i15 & 4) != 0 ? a.f56301d : function0;
        boolean z16 = (i15 & 8) != 0 ? false : z14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(137053689, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSLink (EGDSLink.kt:73)");
        }
        Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        interfaceC3048aMo12172C.mo12271u(-178522126);
        boolean z17 = (((i14 & 7168) ^ 3072) > 2048 && interfaceC3048aMo12172C.mo12274v(z16)) || (i14 & 3072) == 2048;
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (z17 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C53513x2.m167685f(Boolean.valueOf(z16), null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048aMo12172C.mo12262r();
        long jM45729s = m45729s(style.getIsEnabled(), style.getIsInverse(), ((Boolean) interfaceC53449i1.getValue()).booleanValue(), interfaceC3048aMo12172C, 0);
        long jM45728r = m45728r(style.getIsEnabled(), style.getIsInverse(), ((Boolean) interfaceC53449i1.getValue()).booleanValue(), interfaceC3048aMo12172C, 0);
        InterfaceC3070c.c cVarM12809l = InterfaceC3070c.INSTANCE.m12809l();
        Modifier modifierM45721k = m45721k(modifier4, style, interfaceC53449i1, function03);
        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12809l, interfaceC3048aMo12172C, 48);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM45721k);
        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.getInserting()) {
            interfaceC3048aMo12172C.mo12213V(function0M14357a);
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2038p1 c2038p1 = C2038p1.f10238a;
        EGDSLinkDimensions dimensions = style.getSize().getDimensions();
        Modifier.Companion companion2 = Modifier.INSTANCE;
        Modifier modifierM45720j = m45720j(companion2, C36377f.m108773d(dimensions.getLineHeight(), interfaceC3048aMo12172C, 0), m45725o(dimensions, interfaceC3048aMo12172C, 0), (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g()));
        C33520k c33520kM99541d = style.getIsInverse() ? C33520k.INSTANCE.m99541d() : C33520k.INSTANCE.m99540c();
        interfaceC3048aMo12172C.mo12271u(1442773077);
        if (style instanceof AbstractC72106j.b) {
            c33520k = c33520kM99541d;
            j14 = jM45728r;
            m45713c(modifierM45720j, style, ((AbstractC72106j.b) style).getDrawableRes(), j14, dimensions, interfaceC3048aMo12172C, 64);
        } else {
            j14 = jM45728r;
            c33520k = c33520kM99541d;
        }
        interfaceC3048aMo12172C.mo12262r();
        if (style instanceof AbstractC72106j.a) {
            interfaceC3048aMo12172C.mo12271u(1776620843);
            m45712b((AbstractC72106j.a) style, c33520k, interfaceC3048aMo12172C, 8);
            interfaceC3048aMo12172C.mo12262r();
            modifier2 = modifierM45720j;
            j15 = j14;
            modifier3 = modifier4;
            function02 = function03;
            z15 = z16;
        } else {
            interfaceC3048aMo12172C.mo12271u(1776744843);
            modifier2 = modifierM45720j;
            j15 = j14;
            function02 = function03;
            modifier3 = modifier4;
            z15 = z16;
            m45714d(style.getText().toString(), style.getAlignment(), style.getSize().m224997m(false, interfaceC3048aMo12172C, 6, 0), c33520k, C77028m.m241498f(c2038p1.mo7511a(companion2, style.getRowWeight(), false), false, new b(style, context), 1, null), jM45729s, style.getMaxLines(), null, interfaceC3048aMo12172C, 0, 128);
            interfaceC3048aMo12172C.mo12262r();
        }
        interfaceC3048aMo12172C.mo12271u(1442807318);
        if (style instanceof AbstractC72106j.d) {
            m45713c(modifier2, style, ((AbstractC72106j.d) style).getDrawableRes(), j15, dimensions, interfaceC3048aMo12172C, 64);
        }
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(style, modifier3, function02, z15, i14, i15));
        }
    }

    /* renamed from: b */
    public static final void m45712b(AbstractC72106j.a aVar, C33520k c33520k, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2033763365);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2033763365, i14, -1, "com.expediagroup.egds.components.core.composables.InlineLinkText (EGDSLink.kt:217)");
        }
        EGDSLinkDimensions dimensions = aVar.getSize().getDimensions();
        C81400d c81400dM45724n = m45724n(aVar.getInlineLinks().getCompleteText(), aVar.getInlineLinks().getLinkKey(), aVar.getInlineLinks().m224974c(), interfaceC3048aMo12172C, 512);
        C2376e.m8965a(c81400dM45724n, C77028m.m241498f(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C57260b.m178534g(m45727q(dimensions, interfaceC3048aMo12172C, 0), m45725o(dimensions, interfaceC3048aMo12172C, 0)), 0.0f, 0.0f, 13, null), false, new d(aVar, c81400dM45724n), 1, null), TextStyle.m257796c(aVar.getSize().m224997m(true, interfaceC3048aMo12172C, 6, 0), C36377f.m108770a(aVar.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_TEXT_COLOR java.lang.String(), interfaceC3048aMo12172C, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, c33520k, null, null, aVar.getAlignment(), 0, 0L, null, C7835a.m32276b(), null, 0, 0, null, 16216062, null), false, 0, 0, null, new e(c81400dM45724n, aVar), interfaceC3048aMo12172C, 0, Constants.SWIPE_MIN_DISTANCE);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(aVar, c33520k, i14));
        }
    }

    /* renamed from: c */
    public static final void m45713c(Modifier modifier, AbstractC72106j abstractC72106j, int i14, long j14, EGDSLinkDimensions eGDSLinkDimensions, InterfaceC3048a interfaceC3048a, int i15) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1938284311);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1938284311, i15, -1, "com.expediagroup.egds.components.core.composables.LinkIcon (EGDSLink.kt:267)");
        }
        float fM223050a = C71327f.m223050a(eGDSLinkDimensions.getIconSpacing(), interfaceC3048aMo12172C, 0);
        float fM134762p = abstractC72106j instanceof AbstractC72106j.d ? fM223050a : C42759h.m134762p(0);
        if (!(abstractC72106j instanceof AbstractC72106j.b)) {
            fM223050a = C42759h.m134762p(0);
        }
        float f14 = fM223050a;
        int i16 = (i15 >> 12) & 14;
        C2801r1.m11139a(C71326e.m223049c(i14, interfaceC3048aMo12172C, (i15 >> 6) & 14), null, C3519q2.m15206a(C2043r1.m7587v(C1998d1.m7352o(modifier, fM134762p, C57260b.m178532e(m45727q(eGDSLinkDimensions, interfaceC3048aMo12172C, i16), m45725o(eGDSLinkDimensions, interfaceC3048aMo12172C, i16)), f14, 0.0f, 8, null), m45725o(eGDSLinkDimensions, interfaceC3048aMo12172C, i16)), "EGDSLinkIcon"), j14, interfaceC3048aMo12172C, (i15 & 7168) | 56, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new g(modifier, abstractC72106j, i14, j14, eGDSLinkDimensions, i15));
        }
    }

    /* renamed from: d */
    public static final void m45714d(CharSequence charSequence, int i14, TextStyle textStyle, C33520k c33520k, Modifier modifier, long j14, int i15, Function1<? super TextLayoutResult, Unit> function1, InterfaceC3048a interfaceC3048a, int i16, int i17) {
        long jM46778Bh;
        int i18;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1205604244);
        Modifier modifier2 = (i17 & 16) != 0 ? Modifier.INSTANCE : modifier;
        if ((i17 & 32) != 0) {
            i18 = i16 & (-458753);
            jM46778Bh = C18516a.f60310a.m46778Bh(interfaceC3048aMo12172C, C18516a.f60311b);
        } else {
            jM46778Bh = j14;
            i18 = i16;
        }
        int i19 = (i17 & 64) != 0 ? Integer.MAX_VALUE : i15;
        Function1<? super TextLayoutResult, Unit> function12 = (i17 & 128) != 0 ? h.f56323d : function1;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1205604244, i18, -1, "com.expediagroup.egds.components.core.composables.LinkText (EGDSLink.kt:199)");
        }
        int i24 = i18 >> 9;
        C2711a4.m10603b(charSequence.toString(), modifier2, jM46778Bh, 0L, null, null, C21573d.m63398a(), 0L, c33520k, C33519j.m99518h(i14), 0L, 0, false, i19, 0, function12, textStyle, interfaceC3048aMo12172C, (i24 & 112) | 1572864 | (i24 & 896) | ((i18 << 15) & 234881024) | ((i18 << 24) & 1879048192), (i24 & 7168) | ((i18 >> 6) & 458752) | ((i18 << 12) & 3670016), 23736);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new i(charSequence, i14, textStyle, c33520k, modifier2, jM46778Bh, i19, function12, i16, i17));
        }
    }

    @NotNull
    /* renamed from: i */
    public static final List<CustomAccessibilityAction> m45719i(@NotNull AbstractC72106j.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        List<EGDSInlineLinkModel> listM224974c = aVar.getInlineLinks().m224974c();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM224974c, 10));
        for (EGDSInlineLinkModel eGDSInlineLinkModel : listM224974c) {
            arrayList.add(new CustomAccessibilityAction(eGDSInlineLinkModel.getLinkText(), new j(eGDSInlineLinkModel)));
        }
        return arrayList;
    }

    /* renamed from: j */
    public static final Modifier m45720j(Modifier modifier, long j14, float f14, InterfaceC42755d interfaceC42755d) {
        return C2066z0.m7644e(modifier, 0.0f, ((C42759h) C41123b.m123971i(C42759h.m134760k(C42759h.m134762p(C36378g.m108774a(j14, interfaceC42755d) - C42759h.m134762p(f14 / 2.0f))), C42759h.m134760k(C42759h.m134762p(0)))).m134769v(), 1, null);
    }

    /* renamed from: k */
    public static final Modifier m45721k(Modifier modifier, AbstractC72106j abstractC72106j, InterfaceC53449i1<Boolean> interfaceC53449i1, Function0<Unit> function0) {
        return C3093f.m12880c(modifier, null, new k(abstractC72106j, interfaceC53449i1, function0), 1, null);
    }

    /* renamed from: l */
    public static final C81400d m45722l(String str, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-1366148740);
        boolean z15 = (i15 & 2) != 0 ? true : z14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1366148740, i14, -1, "com.expediagroup.egds.components.core.composables.createAnnotatedString (EGDSLink.kt:405)");
        }
        C81400d.a aVar = new C81400d.a(0, 1, null);
        aVar.m257448g(str);
        aVar.m257444c(m45723m(z15, 0L, interfaceC3048a, (i14 >> 3) & 14, 2), 0, str.length());
        aVar.m257442a("LINK_TEXT", str, 0, str.length());
        C81400d c81400dM257458q = aVar.m257458q();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c81400dM257458q;
    }

    @NotNull
    /* renamed from: m */
    public static final SpanStyle m45723m(boolean z14, long j14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-1917640984);
        long jM45729s = (i15 & 2) != 0 ? m45729s((i15 & 1) != 0 ? true : z14, false, false, interfaceC3048a, (i14 & 14) | 432) : j14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1917640984, i14, -1, "com.expediagroup.egds.components.core.composables.egdsInlineLinkSpanStyle (EGDSLink.kt:182)");
        }
        SpanStyle spanStyle = new SpanStyle(jM45729s, 0L, null, null, null, null, null, 0L, null, null, null, 0L, C33520k.INSTANCE.m99541d(), null, null, null, 61438, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return spanStyle;
    }

    /* renamed from: n */
    public static final C81400d m45724n(String str, String str2, List<EGDSInlineLinkModel> list, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-253871388);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-253871388, i14, -1, "com.expediagroup.egds.components.core.composables.getInlineContent (EGDSLink.kt:367)");
        }
        List<String> listSplit$default = StringsKt.split$default(str, new String[]{str2}, false, 0, 6, null);
        C81400d.a aVar = new C81400d.a(0, 1, null);
        interfaceC3048a.mo12271u(1143830094);
        int i15 = 0;
        for (String str3 : listSplit$default) {
            if (i15 >= list.size() && str3.length() > 0) {
                interfaceC3048a.mo12271u(303546151);
                interfaceC3048a.mo12262r();
                aVar.m257448g(str3);
            } else if (i15 < list.size() && str3.length() == 0) {
                interfaceC3048a.mo12271u(-267299554);
                aVar.m257449h(m45722l(list.get(i15).getLinkText(), list.get(i15).getEnabled(), interfaceC3048a, 0, 0));
                i15++;
                interfaceC3048a.mo12262r();
            } else if (i15 < list.size()) {
                interfaceC3048a.mo12271u(-267289765);
                aVar.m257448g(str3);
                aVar.m257449h(m45722l(list.get(i15).getLinkText(), list.get(i15).getEnabled(), interfaceC3048a, 0, 0));
                i15++;
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(304240179);
                interfaceC3048a.mo12262r();
            }
        }
        interfaceC3048a.mo12262r();
        C81400d c81400dM257458q = aVar.m257458q();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c81400dM257458q;
    }

    /* renamed from: o */
    public static final float m45725o(EGDSLinkDimensions eGDSLinkDimensions, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1755144125);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1755144125, i14, -1, "com.expediagroup.egds.components.core.composables.iconSize (EGDSLink.kt:360)");
        }
        float fM134762p = C42759h.m134762p(C71327f.m223050a(eGDSLinkDimensions.getIconSize(), interfaceC3048a, 0) * C57260b.m178530c(interfaceC3048a, 0));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134762p;
    }

    /* renamed from: p */
    public static final boolean m45726p(AbstractC72106j abstractC72106j) {
        if (abstractC72106j instanceof AbstractC72106j.a) {
            return true;
        }
        return abstractC72106j.getIsEnabled();
    }

    /* renamed from: q */
    public static final float m45727q(EGDSLinkDimensions eGDSLinkDimensions, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(289143170);
        if (C3049b.m12463J()) {
            C3049b.m12472S(289143170, i14, -1, "com.expediagroup.egds.components.core.composables.lineHeight (EGDSLink.kt:356)");
        }
        float fM223050a = C71327f.m223050a(eGDSLinkDimensions.getLineHeight(), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM223050a;
    }

    /* renamed from: r */
    public static final long m45728r(boolean z14, boolean z15, boolean z16, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM46752Ah;
        interfaceC3048a.mo12271u(-258613762);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-258613762, i14, -1, "com.expediagroup.egds.components.core.composables.linkIconColor (EGDSLink.kt:294)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (!z14) {
            interfaceC3048a.mo12271u(-1874640869);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondary()) : null;
            interfaceC3048a.mo12271u(1186454433);
            long jM46752Ah2 = colorM13116j == null ? C18516a.f60310a.m46752Ah(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
            jM46752Ah = Color.m13120n(jM46752Ah2, C18525j.f60330a.m48598f(interfaceC3048a, C18525j.f60331b), 0.0f, 0.0f, 0.0f, 14, null);
            interfaceC3048a.mo12262r();
        } else if (z15) {
            interfaceC3048a.mo12271u(-1874467238);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getInverseOnSurface()) : null;
            jM46752Ah = colorM13116j == null ? C18516a.f60310a.m46804Ch(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (z16) {
            interfaceC3048a.mo12271u(-1874383135);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondary()) : null;
            jM46752Ah = colorM13116j == null ? C18516a.f60310a.m46856Eh(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1874311711);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondary()) : null;
            jM46752Ah = colorM13116j == null ? C18516a.f60310a.m46752Ah(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM46752Ah;
    }

    /* renamed from: s */
    public static final long m45729s(boolean z14, boolean z15, boolean z16, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM46778Bh;
        interfaceC3048a.mo12271u(-407165518);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-407165518, i14, -1, "com.expediagroup.egds.components.core.composables.linkTextColor (EGDSLink.kt:313)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (!z14) {
            interfaceC3048a.mo12271u(518491435);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondary()) : null;
            interfaceC3048a.mo12271u(986557705);
            long jM46778Bh2 = colorM13116j == null ? C18516a.f60310a.m46778Bh(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
            jM46778Bh = Color.m13120n(jM46778Bh2, C18525j.f60330a.m48598f(interfaceC3048a, C18525j.f60331b), 0.0f, 0.0f, 0.0f, 14, null);
            interfaceC3048a.mo12262r();
        } else if (z15) {
            interfaceC3048a.mo12271u(518668786);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getInverseOnSurface()) : null;
            jM46778Bh = colorM13116j == null ? C18516a.f60310a.m46830Dh(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (z16) {
            interfaceC3048a.mo12271u(518748921);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondary()) : null;
            jM46778Bh = colorM13116j == null ? C18516a.f60310a.m46882Fh(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(518816377);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondary()) : null;
            jM46778Bh = colorM13116j == null ? C18516a.f60310a.m46778Bh(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM46778Bh;
    }
}
