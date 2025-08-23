package ca3;

import androidx.compose.foundation.C1965l;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3082j;
import androidx.compose.p019ui.graphics.C3189k;
import androidx.compose.p019ui.graphics.C3237w;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ob3.C57260b;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p165d1.C21056b;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21064j;
import p165d1.C21067m;
import p165d1.C21068n;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26244f;
import p226f1.Stroke;
import p275h1.AbstractC31158c;
import p396l2.C42759h;
import p607t1.C71326e;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import vb3.AbstractC77607a;
import vb3.AbstractC77610d;
import vb3.AbstractC77612f;
import vb3.EnumC77609c;
import vb3.EnumC77613g;
import wc3.AbstractC79166b;

/* compiled from: NotificationBadge.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a5\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a1\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a9\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a9\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00152\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a1\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a+\u0010\u001a\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a3\u0010\u001d\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a2\u0010#\u001a\u00020\b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\"\u001a\u0013\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\b0\u001f¢\u0006\u0002\b!H\u0003¢\u0006\u0004\b#\u0010$\u001a\u0017\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020\u0000H\u0002¢\u0006\u0004\b'\u0010(\u001a)\u0010+\u001a\u00020\b2\u0006\u0010*\u001a\u00020)2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b+\u0010,\u001a\u0019\u0010-\u001a\u00020\b2\b\b\u0001\u0010*\u001a\u00020\u0011H\u0003¢\u0006\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Lvb3/d$b;", "type", "Landroidx/compose/ui/Modifier;", "modifier", "Lwc3/b;", "graphicResource", "", "contentDesc", "", "j", "(Lvb3/d$b;Landroidx/compose/ui/Modifier;Lwc3/b;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Lvb3/c;", "theme", "Lvb3/a;", "notificationBadgeType", "b", "(Landroidx/compose/ui/Modifier;Lvb3/c;Lvb3/a;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "", IconElement.JSON_PROPERTY_ICON, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;ILvb3/d$b;Lvb3/a;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lvb3/a$a;", "e", "(Landroidx/compose/ui/Modifier;ILvb3/c;Lvb3/a$a;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lvb3/d$b;Lvb3/a;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "g", "(Lvb3/c;Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "countText", PhoneLaunchActivity.TAG, "(Lvb3/c;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/o1;", "Lkotlin/ExtensionFunctionType;", "content", "d", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "badgeType", "Lvb3/g;", "t", "(Lvb3/d$b;)Lvb3/g;", "Lh1/c;", "iconResource", "i", "(Lh1/c;Lvb3/c;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "h", "(ILandroidx/compose/runtime/a;I)V", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ca3.b */
/* loaded from: classes7.dex */
public final class C7811b {

    /* compiled from: NotificationBadge.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ca3.b$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f40039d;

        /* renamed from: e */
        public final /* synthetic */ int f40040e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC77610d.Notification f40041f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC77607a f40042g;

        /* renamed from: h */
        public final /* synthetic */ String f40043h;

        /* renamed from: i */
        public final /* synthetic */ int f40044i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Modifier modifier, int i14, AbstractC77610d.Notification notification, AbstractC77607a abstractC77607a, String str, int i15) {
            super(2);
            this.f40039d = modifier;
            this.f40040e = i14;
            this.f40041f = notification;
            this.f40042g = abstractC77607a;
            this.f40043h = str;
            this.f40044i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C7811b.m32204a(this.f40039d, this.f40040e, this.f40041f, this.f40042g, this.f40043h, interfaceC3048a, C53512x1.m167679a(this.f40044i | 1));
        }
    }

    /* compiled from: NotificationBadge.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ca3.b$b */
    public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f40045d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(1);
            this.f40045d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String str = this.f40045d;
            if (str != null) {
                C77035t.m241632d0(semantics, str);
            }
        }
    }

    /* compiled from: NotificationBadge.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/o1;", "", "invoke", "(Landroidx/compose/foundation/layout/o1;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: ca3.b$c */
    public static final class c extends Lambda implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC77607a f40046d;

        /* renamed from: e */
        public final /* synthetic */ EnumC77609c f40047e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC77607a abstractC77607a, EnumC77609c enumC77609c) {
            super(3);
            this.f40046d = abstractC77607a;
            this.f40047e = enumC77609c;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2035o1 BadgeNotificationRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(BadgeNotificationRow, "$this$BadgeNotificationRow");
            if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1603125925, i14, -1, "com.expediagroup.egds.components.core.composables.badge.BadgeFloatOverText.<anonymous> (NotificationBadge.kt:105)");
            }
            C7811b.m32209f(this.f40047e, C2066z0.m7644e(C1998d1.m7352o(Modifier.INSTANCE, C42759h.m134762p(1), 0.0f, 0.0f, 0.0f, 14, null), 0.0f, C42759h.m134762p(-11), 1, null), ((AbstractC77607a.a) this.f40046d).getText(), null, interfaceC3048a, 3120, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: NotificationBadge.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ca3.b$d */
    public static final class d extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f40048d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(1);
            this.f40048d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String str = this.f40048d;
            if (str != null) {
                C77035t.m241632d0(semantics, str);
            }
        }
    }

    /* compiled from: NotificationBadge.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/o1;", "", "invoke", "(Landroidx/compose/foundation/layout/o1;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: ca3.b$e */
    public static final class e extends Lambda implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC77609c f40049d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(EnumC77609c enumC77609c) {
            super(3);
            this.f40049d = enumC77609c;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2035o1 BadgeNotificationRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(BadgeNotificationRow, "$this$BadgeNotificationRow");
            if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-738639214, i14, -1, "com.expediagroup.egds.components.core.composables.badge.BadgeFloatOverText.<anonymous> (NotificationBadge.kt:126)");
            }
            C7811b.m32210g(this.f40049d, C2066z0.m7644e(Modifier.INSTANCE, 0.0f, C42759h.m134762p(-C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b)), 1, null), null, interfaceC3048a, 384, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: NotificationBadge.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ca3.b$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f40050d;

        /* renamed from: e */
        public final /* synthetic */ EnumC77609c f40051e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC77607a f40052f;

        /* renamed from: g */
        public final /* synthetic */ String f40053g;

        /* renamed from: h */
        public final /* synthetic */ int f40054h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Modifier modifier, EnumC77609c enumC77609c, AbstractC77607a abstractC77607a, String str, int i14) {
            super(2);
            this.f40050d = modifier;
            this.f40051e = enumC77609c;
            this.f40052f = abstractC77607a;
            this.f40053g = str;
            this.f40054h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C7811b.m32205b(this.f40050d, this.f40051e, this.f40052f, this.f40053g, interfaceC3048a, C53512x1.m167679a(this.f40054h | 1));
        }
    }

    /* compiled from: NotificationBadge.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ca3.b$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f40055d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC77610d.Notification f40056e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC77607a f40057f;

        /* renamed from: g */
        public final /* synthetic */ String f40058g;

        /* renamed from: h */
        public final /* synthetic */ int f40059h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Modifier modifier, AbstractC77610d.Notification notification, AbstractC77607a abstractC77607a, String str, int i14) {
            super(2);
            this.f40055d = modifier;
            this.f40056e = notification;
            this.f40057f = abstractC77607a;
            this.f40058g = str;
            this.f40059h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C7811b.m32206c(this.f40055d, this.f40056e, this.f40057f, this.f40058g, interfaceC3048a, C53512x1.m167679a(this.f40059h | 1));
        }
    }

    /* compiled from: NotificationBadge.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ca3.b$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f40060d;

        /* renamed from: e */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f40061e;

        /* renamed from: f */
        public final /* synthetic */ int f40062f;

        /* renamed from: g */
        public final /* synthetic */ int f40063g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(Modifier modifier, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15) {
            super(2);
            this.f40060d = modifier;
            this.f40061e = function3;
            this.f40062f = i14;
            this.f40063g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C7811b.m32207d(this.f40060d, this.f40061e, interfaceC3048a, C53512x1.m167679a(this.f40062f | 1), this.f40063g);
        }
    }

    /* compiled from: NotificationBadge.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ca3.b$i */
    public static final class i extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f40064d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str) {
            super(1);
            this.f40064d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String str = this.f40064d;
            if (str != null) {
                C77035t.m241632d0(semantics, str);
            }
        }
    }

    /* compiled from: NotificationBadge.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/o1;", "", "invoke", "(Landroidx/compose/foundation/layout/o1;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: ca3.b$j */
    public static final class j extends Lambda implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC77607a.a f40065d;

        /* renamed from: e */
        public final /* synthetic */ EnumC77609c f40066e;

        /* renamed from: f */
        public final /* synthetic */ int f40067f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(AbstractC77607a.a aVar, EnumC77609c enumC77609c, int i14) {
            super(3);
            this.f40065d = aVar;
            this.f40066e = enumC77609c;
            this.f40067f = i14;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2035o1 BadgeNotificationRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(BadgeNotificationRow, "$this$BadgeNotificationRow");
            if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-442188139, i14, -1, "com.expediagroup.egds.components.core.composables.badge.CountOverIconBadge.<anonymous> (NotificationBadge.kt:184)");
            }
            InterfaceC3070c interfaceC3070cM12811n = InterfaceC3070c.INSTANCE.m12811n();
            int i15 = this.f40067f;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12811n, false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C7811b.m32211h(i15, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            String text = this.f40065d.getText();
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C7811b.m32209f(this.f40066e, C2066z0.m7643d(companion, C42759h.m134762p(-c18518c.m48112A5(interfaceC3048a, i16)), C42759h.m134762p(-c18518c.m48112A5(interfaceC3048a, i16))), text, null, interfaceC3048a, 3072, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: NotificationBadge.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ca3.b$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f40068d;

        /* renamed from: e */
        public final /* synthetic */ int f40069e;

        /* renamed from: f */
        public final /* synthetic */ EnumC77609c f40070f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC77607a.a f40071g;

        /* renamed from: h */
        public final /* synthetic */ String f40072h;

        /* renamed from: i */
        public final /* synthetic */ int f40073i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Modifier modifier, int i14, EnumC77609c enumC77609c, AbstractC77607a.a aVar, String str, int i15) {
            super(2);
            this.f40068d = modifier;
            this.f40069e = i14;
            this.f40070f = enumC77609c;
            this.f40071g = aVar;
            this.f40072h = str;
            this.f40073i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C7811b.m32208e(this.f40068d, this.f40069e, this.f40070f, this.f40071g, this.f40072h, interfaceC3048a, C53512x1.m167679a(this.f40073i | 1));
        }
    }

    /* compiled from: NotificationBadge.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ca3.b$l */
    public static final class l extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f40074d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str) {
            super(1);
            this.f40074d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String str = this.f40074d;
            if (str != null) {
                C77035t.m241632d0(semantics, str);
            }
        }
    }

    /* compiled from: NotificationBadge.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ca3.b$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC77609c f40075d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f40076e;

        /* renamed from: f */
        public final /* synthetic */ String f40077f;

        /* renamed from: g */
        public final /* synthetic */ String f40078g;

        /* renamed from: h */
        public final /* synthetic */ int f40079h;

        /* renamed from: i */
        public final /* synthetic */ int f40080i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(EnumC77609c enumC77609c, Modifier modifier, String str, String str2, int i14, int i15) {
            super(2);
            this.f40075d = enumC77609c;
            this.f40076e = modifier;
            this.f40077f = str;
            this.f40078g = str2;
            this.f40079h = i14;
            this.f40080i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C7811b.m32209f(this.f40075d, this.f40076e, this.f40077f, this.f40078g, interfaceC3048a, C53512x1.m167679a(this.f40079h | 1), this.f40080i);
        }
    }

    /* compiled from: NotificationBadge.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ca3.b$n */
    public static final class n extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f40081d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(String str) {
            super(1);
            this.f40081d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String str = this.f40081d;
            if (str != null) {
                C77035t.m241632d0(semantics, str);
            }
        }
    }

    /* compiled from: NotificationBadge.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ca3.b$o */
    public static final class o extends Lambda implements Function1<InterfaceC26244f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f40082d;

        /* renamed from: e */
        public final /* synthetic */ long f40083e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(float f14, long j14) {
            super(1);
            this.f40082d = f14;
            this.f40083e = j14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f Canvas) {
            Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
            float f14 = 2;
            InterfaceC26244f.m77887a1(Canvas, this.f40083e, (C21067m.m61967h(Canvas.mo77893d()) * this.f40082d) / f14, C21062h.m61909a((C21067m.m61968i(Canvas.mo77893d()) * this.f40082d) / f14, (C21067m.m61966g(Canvas.mo77893d()) * this.f40082d) / f14), 0.0f, null, null, 0, Constants.SWIPE_MIN_DISTANCE, null);
        }
    }

    /* compiled from: NotificationBadge.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ca3.b$p */
    public static final class p extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC77609c f40084d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f40085e;

        /* renamed from: f */
        public final /* synthetic */ String f40086f;

        /* renamed from: g */
        public final /* synthetic */ int f40087g;

        /* renamed from: h */
        public final /* synthetic */ int f40088h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(EnumC77609c enumC77609c, Modifier modifier, String str, int i14, int i15) {
            super(2);
            this.f40084d = enumC77609c;
            this.f40085e = modifier;
            this.f40086f = str;
            this.f40087g = i14;
            this.f40088h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C7811b.m32210g(this.f40084d, this.f40085e, this.f40086f, interfaceC3048a, C53512x1.m167679a(this.f40087g | 1), this.f40088h);
        }
    }

    /* compiled from: NotificationBadge.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/c;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: ca3.b$q */
    public static final class q extends Lambda implements Function1<InterfaceC26241c, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f40089d;

        /* renamed from: e */
        public final /* synthetic */ float f40090e;

        /* renamed from: f */
        public final /* synthetic */ float f40091f;

        /* renamed from: g */
        public final /* synthetic */ float f40092g;

        /* renamed from: h */
        public final /* synthetic */ float f40093h;

        /* renamed from: i */
        public final /* synthetic */ long f40094i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(float f14, float f15, float f16, float f17, float f18, long j14) {
            super(1);
            this.f40089d = f14;
            this.f40090e = f15;
            this.f40091f = f16;
            this.f40092g = f17;
            this.f40093h = f18;
            this.f40094i = j14;
        }

        /* renamed from: a */
        public final void m32224a(@NotNull InterfaceC26241c drawWithContent) {
            Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
            drawWithContent.getDrawContext().mo77857b().mo13202h(C21064j.m61944b(C21061g.INSTANCE.m61908c(), C21067m.m61971l(drawWithContent.mo77893d(), this.f40090e)), C3189k.m13418a());
            drawWithContent.mo77875z0();
            int iM13749x = C3237w.INSTANCE.m13749x();
            long jM61976a = C21068n.m61976a(drawWithContent.mo6765w1(this.f40089d) * this.f40090e, drawWithContent.mo6765w1(this.f40091f) * this.f40090e);
            InterfaceC26244f.m77881P(drawWithContent, this.f40094i, C21062h.m61909a(drawWithContent.mo6765w1(C42759h.m134762p(17)) * this.f40090e, (-drawWithContent.mo6765w1(C42759h.m134762p(9))) * this.f40090e), jM61976a, C21056b.m61868a(drawWithContent.mo6765w1(this.f40093h) * this.f40090e, drawWithContent.mo6765w1(this.f40093h) * this.f40090e), new Stroke(drawWithContent.mo6765w1(this.f40092g), 0.0f, 0, 0, null, 30, null), 0.0f, null, iM13749x, 96, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26241c interfaceC26241c) {
            m32224a(interfaceC26241c);
            return Unit.f159932a;
        }
    }

    /* compiled from: NotificationBadge.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ca3.b$r */
    public static final class r extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f40095d;

        /* renamed from: e */
        public final /* synthetic */ int f40096e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(int i14, int i15) {
            super(2);
            this.f40095d = i14;
            this.f40096e = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C7811b.m32211h(this.f40095d, interfaceC3048a, C53512x1.m167679a(this.f40096e | 1));
        }
    }

    /* compiled from: NotificationBadge.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/c;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: ca3.b$s */
    public static final class s extends Lambda implements Function1<InterfaceC26241c, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f40097d;

        /* renamed from: e */
        public final /* synthetic */ float f40098e;

        /* renamed from: f */
        public final /* synthetic */ float f40099f;

        /* renamed from: g */
        public final /* synthetic */ long f40100g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(float f14, float f15, float f16, long j14) {
            super(1);
            this.f40097d = f14;
            this.f40098e = f15;
            this.f40099f = f16;
            this.f40100g = j14;
        }

        /* renamed from: a */
        public final void m32225a(@NotNull InterfaceC26241c drawWithContent) {
            Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
            drawWithContent.getDrawContext().mo77857b().mo13202h(C21064j.m61944b(C21061g.INSTANCE.m61908c(), C21067m.m61971l(drawWithContent.mo77893d(), this.f40098e)), C3189k.m13418a());
            drawWithContent.mo77875z0();
            long jM13137g = Color.INSTANCE.m13137g();
            float f14 = this.f40098e * this.f40097d;
            C3237w.Companion companion = C3237w.INSTANCE;
            float f15 = 2;
            InterfaceC26244f.m77887a1(drawWithContent, jM13137g, f14, C21062h.m61909a(C21067m.m61968i(drawWithContent.mo77893d()) - this.f40097d, (C21061g.m61897n(drawWithContent.mo77895v0()) / f15) - (this.f40097d / f15)), 0.0f, null, null, companion.m13749x(), 56, null);
            InterfaceC26244f.m77887a1(drawWithContent, this.f40100g, this.f40099f * this.f40098e, C21062h.m61909a(C21067m.m61968i(drawWithContent.mo77893d()) - this.f40097d, (C21061g.m61897n(drawWithContent.mo77895v0()) / f15) - (this.f40097d / f15)), 0.0f, null, null, companion.m13749x(), 56, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26241c interfaceC26241c) {
            m32225a(interfaceC26241c);
            return Unit.f159932a;
        }
    }

    /* compiled from: NotificationBadge.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ca3.b$t */
    public static final class t extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC31158c f40101d;

        /* renamed from: e */
        public final /* synthetic */ EnumC77609c f40102e;

        /* renamed from: f */
        public final /* synthetic */ String f40103f;

        /* renamed from: g */
        public final /* synthetic */ int f40104g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(AbstractC31158c abstractC31158c, EnumC77609c enumC77609c, String str, int i14) {
            super(2);
            this.f40101d = abstractC31158c;
            this.f40102e = enumC77609c;
            this.f40103f = str;
            this.f40104g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C7811b.m32212i(this.f40101d, this.f40102e, this.f40103f, interfaceC3048a, C53512x1.m167679a(this.f40104g | 1));
        }
    }

    /* compiled from: NotificationBadge.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ca3.b$u */
    public static final class u extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC77610d.Notification f40105d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f40106e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC79166b f40107f;

        /* renamed from: g */
        public final /* synthetic */ String f40108g;

        /* renamed from: h */
        public final /* synthetic */ int f40109h;

        /* renamed from: i */
        public final /* synthetic */ int f40110i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(AbstractC77610d.Notification notification, Modifier modifier, AbstractC79166b abstractC79166b, String str, int i14, int i15) {
            super(2);
            this.f40105d = notification;
            this.f40106e = modifier;
            this.f40107f = abstractC79166b;
            this.f40108g = str;
            this.f40109h = i14;
            this.f40110i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C7811b.m32213j(this.f40105d, this.f40106e, this.f40107f, this.f40108g, interfaceC3048a, C53512x1.m167679a(this.f40109h | 1), this.f40110i);
        }
    }

    /* compiled from: NotificationBadge.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ca3.b$v */
    public static final class v extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC77610d.Notification f40111d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f40112e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC79166b f40113f;

        /* renamed from: g */
        public final /* synthetic */ String f40114g;

        /* renamed from: h */
        public final /* synthetic */ int f40115h;

        /* renamed from: i */
        public final /* synthetic */ int f40116i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(AbstractC77610d.Notification notification, Modifier modifier, AbstractC79166b abstractC79166b, String str, int i14, int i15) {
            super(2);
            this.f40111d = notification;
            this.f40112e = modifier;
            this.f40113f = abstractC79166b;
            this.f40114g = str;
            this.f40115h = i14;
            this.f40116i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C7811b.m32213j(this.f40111d, this.f40112e, this.f40113f, this.f40114g, interfaceC3048a, C53512x1.m167679a(this.f40115h | 1), this.f40116i);
        }
    }

    /* compiled from: NotificationBadge.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ca3.b$w */
    public /* synthetic */ class w {

        /* renamed from: a */
        public static final /* synthetic */ int[] f40117a;

        static {
            int[] iArr = new int[EnumC77613g.values().length];
            try {
                iArr[EnumC77613g.f316531d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC77613g.f316533f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC77613g.f316532e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f40117a = iArr;
        }
    }

    /* renamed from: a */
    public static final void m32204a(Modifier modifier, int i14, AbstractC77610d.Notification notification, AbstractC77607a abstractC77607a, String str, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        int i17;
        String str2;
        Modifier modifier2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(631499954);
        if ((i15 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(notification) ? 256 : 128;
        }
        if ((i15 & 7168) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(abstractC77607a) ? 2048 : 1024;
        }
        if ((57344 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((46811 & i16) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            i17 = i14;
            str2 = str;
            modifier2 = modifier;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(631499954, i16, -1, "com.expediagroup.egds.components.core.composables.badge.BadgeFloatOverIcon (NotificationBadge.kt:146)");
            }
            if (abstractC77607a instanceof AbstractC77607a.a) {
                interfaceC3048aMo12172C.mo12271u(-2131036605);
                i17 = i14;
                str2 = str;
                m32208e(modifier, i17, notification.getTheme(), (AbstractC77607a.a) abstractC77607a, str2, interfaceC3048aMo12172C, i16 & 57470);
                modifier2 = modifier;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                i17 = i14;
                str2 = str;
                modifier2 = modifier;
                if (Intrinsics.m123810e(abstractC77607a, AbstractC77607a.b.f316455a)) {
                    interfaceC3048aMo12172C.mo12271u(-2130734355);
                    m32212i(C71326e.m223049c(i17, interfaceC3048aMo12172C, (i16 >> 3) & 14), notification.getTheme(), str2, interfaceC3048aMo12172C, ((i16 >> 6) & 896) | 8);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-2130545813);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(modifier2, i17, notification, abstractC77607a, str2, i15));
        }
    }

    /* renamed from: b */
    public static final void m32205b(Modifier modifier, EnumC77609c enumC77609c, AbstractC77607a abstractC77607a, String str, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1345020203);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC77609c) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC77607a) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 2048 : 1024;
        }
        if ((i15 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1345020203, i15, -1, "com.expediagroup.egds.components.core.composables.badge.BadgeFloatOverText (NotificationBadge.kt:95)");
            }
            if (abstractC77607a instanceof AbstractC77607a.a) {
                interfaceC3048aMo12172C.mo12271u(-894180137);
                interfaceC3048aMo12172C.mo12271u(-444484208);
                boolean z14 = (i15 & 7168) == 2048;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new b(str);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                m32207d(C77028m.m241497e(modifier, true, (Function1) objMo12199O), C76975c.m241308e(-1603125925, true, new c(abstractC77607a, enumC77609c), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (Intrinsics.m123810e(abstractC77607a, AbstractC77607a.b.f316455a)) {
                interfaceC3048aMo12172C.mo12271u(-893505577);
                interfaceC3048aMo12172C.mo12271u(-444462352);
                boolean z15 = (i15 & 7168) == 2048;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new d(str);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                m32207d(C77028m.m241497e(modifier, true, (Function1) objMo12199O2), C76975c.m241308e(-738639214, true, new e(enumC77609c), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-892976841);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(modifier, enumC77609c, abstractC77607a, str, i14));
        }
    }

    /* renamed from: c */
    public static final void m32206c(Modifier modifier, AbstractC77610d.Notification notification, AbstractC77607a abstractC77607a, String str, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Modifier modifier2;
        String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1868941295);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(notification) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC77607a) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 2048 : 1024;
        }
        if ((i15 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            str2 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1868941295, i15, -1, "com.expediagroup.egds.components.core.composables.badge.BadgeInline (NotificationBadge.kt:209)");
            }
            if (abstractC77607a instanceof AbstractC77607a.a) {
                interfaceC3048aMo12172C.mo12271u(-126941556);
                modifier2 = modifier;
                m32209f(notification.getTheme(), modifier2, ((AbstractC77607a.a) abstractC77607a).getText(), str, interfaceC3048aMo12172C, ((i15 << 3) & 112) | (i15 & 7168), 0);
                str2 = str;
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                modifier2 = modifier;
                str2 = str;
                interfaceC3048aMo12172C.mo12271u(-126735902);
                m32210g(notification.getTheme(), modifier2, str2, interfaceC3048aMo12172C, ((i15 << 3) & 112) | ((i15 >> 3) & 896), 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new g(modifier2, notification, abstractC77607a, str2, i14));
        }
    }

    /* renamed from: d */
    public static final void m32207d(Modifier modifier, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1048298647);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 32 : 16;
        }
        if ((i16 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1048298647, i16, -1, "com.expediagroup.egds.components.core.composables.badge.BadgeNotificationRow (NotificationBadge.kt:297)");
            }
            int i18 = (i16 & 14) | 384 | ((i16 << 6) & 7168);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            function3.invoke(C2038p1.f10238a, interfaceC3048aMo12172C, Integer.valueOf(((i18 >> 6) & 112) | 6));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new h(modifier, function3, i14, i15));
        }
    }

    /* renamed from: e */
    public static final void m32208e(Modifier modifier, int i14, EnumC77609c enumC77609c, AbstractC77607a.a aVar, String str, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1302080873);
        if ((i15 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(enumC77609c) ? 256 : 128;
        }
        if ((i15 & 7168) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(aVar) ? 2048 : 1024;
        }
        if ((i15 & 57344) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 16384 : Segment.SIZE;
        }
        if ((46811 & i16) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1302080873, i16, -1, "com.expediagroup.egds.components.core.composables.badge.CountOverIconBadge (NotificationBadge.kt:175)");
            }
            interfaceC3048aMo12172C.mo12271u(-1968071731);
            boolean z14 = (i16 & 57344) == 16384;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new i(str);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            m32207d(C77028m.m241497e(modifier, true, (Function1) objMo12199O), C76975c.m241308e(-442188139, true, new j(aVar, enumC77609c, i14), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new k(modifier, i14, enumC77609c, aVar, str, i15));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m32209f(vb3.EnumC77609c r32, androidx.compose.p019ui.Modifier r33, java.lang.String r34, java.lang.String r35, androidx.compose.runtime.InterfaceC3048a r36, int r37, int r38) {
        /*
            Method dump skipped, instructions count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ca3.C7811b.m32209f(vb3.c, androidx.compose.ui.Modifier, java.lang.String, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final void m32210g(EnumC77609c enumC77609c, Modifier modifier, String str, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2092508639);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(enumC77609c) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i16 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2092508639, i16, -1, "com.expediagroup.egds.components.core.composables.badge.EGDSNotificationDot (NotificationBadge.kt:231)");
            }
            long jM243474b = enumC77609c.m243474b(interfaceC3048aMo12172C, i16 & 14);
            float fM178530c = C57260b.m178530c(interfaceC3048aMo12172C, 0);
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7587v(modifier, C42759h.m134762p(C18518c.f60317a.m48487w(interfaceC3048aMo12172C, C18518c.f60318b) * fM178530c)), "badgeDotInline");
            interfaceC3048aMo12172C.mo12271u(1401537617);
            boolean z14 = (i16 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new n(str);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
            interfaceC3048aMo12172C.mo12271u(1401541765);
            boolean zMo12277w = interfaceC3048aMo12172C.mo12277w(fM178530c) | interfaceC3048aMo12172C.mo12286z(jM243474b);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12277w || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new o(fM178530c, jM243474b);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C1965l.m7193a(modifierM241498f, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new p(enumC77609c, modifier2, str, i14, i15));
        }
    }

    /* renamed from: h */
    public static final void m32211h(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(844263820);
        if ((i15 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i16 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(844263820, i16, -1, "com.expediagroup.egds.components.core.composables.badge.FloatingCountOverIcon (NotificationBadge.kt:359)");
            }
            float fM178530c = C57260b.m178530c(interfaceC3048aMo12172C, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            float fM48407m = c18518c.m48407m(interfaceC3048aMo12172C, i17);
            float fM48471u = c18518c.m48471u(interfaceC3048aMo12172C, i17);
            float fM48247R4 = c18518c.m48247R4(interfaceC3048aMo12172C, i17);
            long jM13137g = Color.INSTANCE.m13137g();
            float fM48143E4 = c18518c.m48143E4(interfaceC3048aMo12172C, i17);
            AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(i14, interfaceC3048aMo12172C, i16 & 14);
            EnumC59867a enumC59867a = EnumC59867a.f237977h;
            Modifier modifierM7587v = C2043r1.m7587v(companion, C42759h.m134762p(c18518c.m48439q(interfaceC3048aMo12172C, i17) * fM178530c));
            interfaceC3048aMo12172C.mo12271u(1807449223);
            boolean zMo12277w = interfaceC3048aMo12172C.mo12277w(fM178530c) | interfaceC3048aMo12172C.mo12277w(fM48247R4) | interfaceC3048aMo12172C.mo12277w(fM48471u) | interfaceC3048aMo12172C.mo12277w(fM48143E4) | interfaceC3048aMo12172C.mo12277w(fM48407m);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12277w || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                q qVar = new q(fM48247R4, fM178530c, fM48471u, fM48143E4, fM48407m, jM13137g);
                interfaceC3048aMo12172C.mo12187I(qVar);
                objMo12199O = qVar;
            }
            interfaceC3048aMo12172C.mo12262r();
            C18470y.m46501b(abstractC31158cM223049c, enumC59867a, C3082j.m12849d(modifierM7587v, (Function1) objMo12199O), "", null, interfaceC3048aMo12172C, 3128, 16);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new r(i14, i15));
        }
    }

    /* renamed from: i */
    public static final void m32212i(AbstractC31158c abstractC31158c, EnumC77609c enumC77609c, String str, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-701315812);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-701315812, i14, -1, "com.expediagroup.egds.components.core.composables.badge.FloatingDotOverIcon (NotificationBadge.kt:318)");
        }
        float fM178530c = C57260b.m178530c(interfaceC3048aMo12172C, 0);
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        float fM48487w = c18518c.m48487w(interfaceC3048aMo12172C, i15);
        float fM134762p = C42759h.m134762p(c18518c.m48388j4(interfaceC3048aMo12172C, i15) + fM48487w);
        long jM243474b = enumC77609c.m243474b(interfaceC3048aMo12172C, (i14 >> 3) & 14);
        EnumC59867a enumC59867a = EnumC59867a.f237977h;
        String str2 = str == null ? "" : str;
        Modifier modifierM7587v = C2043r1.m7587v(Modifier.INSTANCE, C42759h.m134762p(c18518c.m48439q(interfaceC3048aMo12172C, i15) * fM178530c));
        interfaceC3048aMo12172C.mo12271u(404610598);
        boolean zMo12277w = interfaceC3048aMo12172C.mo12277w(fM178530c) | interfaceC3048aMo12172C.mo12277w(fM134762p) | interfaceC3048aMo12172C.mo12277w(fM48487w) | interfaceC3048aMo12172C.mo12286z(jM243474b);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (zMo12277w || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            s sVar = new s(fM134762p, fM178530c, fM48487w, jM243474b);
            interfaceC3048aMo12172C.mo12187I(sVar);
            objMo12199O = sVar;
        }
        interfaceC3048aMo12172C.mo12262r();
        C18470y.m46501b(abstractC31158c, enumC59867a, C3082j.m12849d(modifierM7587v, (Function1) objMo12199O), str2, null, interfaceC3048aMo12172C, 56, 16);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new t(abstractC31158c, enumC77609c, str, i14));
        }
    }

    /* renamed from: j */
    public static final void m32213j(@NotNull AbstractC77610d.Notification type, @NotNull Modifier modifier, AbstractC79166b abstractC79166b, String str, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        String str2;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-818992300);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(type) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(abstractC79166b) ? 256 : 128;
        }
        int i17 = i15 & 8;
        if (i17 != 0) {
            i16 |= 3072;
        } else if ((i14 & 7168) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 2048 : 1024;
        }
        if ((i16 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
        } else {
            String str3 = i17 != 0 ? null : str;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-818992300, i16, -1, "com.expediagroup.egds.components.core.composables.badge.NotificationBadge (NotificationBadge.kt:54)");
            }
            AbstractC77607a notificationType = type.getNotificationType();
            Integer numValueOf = abstractC79166b instanceof AbstractC79166b.a ? Integer.valueOf(((AbstractC79166b.a) abstractC79166b).getResource()) : null;
            int i18 = w.f40117a[m32223t(type).ordinal()];
            if (i18 == 1) {
                interfaceC3048aMo12172C.mo12271u(-1856905090);
                m32206c(modifier, type, notificationType, str3, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | ((i16 << 3) & 112) | (i16 & 7168));
                interfaceC3048aMo12172C.mo12262r();
            } else if (i18 == 2) {
                interfaceC3048aMo12172C.mo12271u(-1856633003);
                if (numValueOf == null) {
                    interfaceC3048aMo12172C.mo12262r();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                    InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                    if (interfaceC53450i2Mo12181F != null) {
                        interfaceC53450i2Mo12181F.mo12535a(new u(type, modifier, abstractC79166b, str3, i14, i15));
                        return;
                    }
                    return;
                }
                m32204a(modifier, numValueOf.intValue(), type, notificationType, str3, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | ((i16 << 6) & 896) | ((i16 << 3) & 57344));
                interfaceC3048aMo12172C.mo12262r();
            } else if (i18 != 3) {
                interfaceC3048aMo12172C.mo12271u(-1856060805);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1856292592);
                m32205b(modifier, type.getTheme(), notificationType, str3, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | (i16 & 7168));
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            str2 = str3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new v(type, modifier, abstractC79166b, str2, i14, i15));
        }
    }

    /* renamed from: t */
    public static final EnumC77613g m32223t(AbstractC77610d.Notification notification) {
        AbstractC77612f notificationTheme = notification.getNotificationTheme();
        return notificationTheme instanceof AbstractC77612f.c ? ((AbstractC77612f.c) notification.getNotificationTheme()).getStyle() : notificationTheme instanceof AbstractC77612f.b ? ((AbstractC77612f.b) notification.getNotificationTheme()).getStyle() : EnumC77613g.f316531d;
    }
}
