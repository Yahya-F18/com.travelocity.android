package kotlin;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.C1962k;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3073a;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18525j;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import db3.C21585p;
import db3.EGDSColorTheme;
import dd3.EnumC21639b;
import dd3.EnumC21643f;
import df3.C21735a;
import df3.C21736b;
import io.ably.lib.transport.Defaults;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42759h;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import vb3.EnumC77615i;

/* compiled from: EGDSTeamButtonToggleCustomContent.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0099\u0001\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00002\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00022\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00100\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a%\u0010\u0016\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a!\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001aa\u0010\u001c\u001a\u00020\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a!\u0010\u001e\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00002\u0006\u0010\f\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u000f\u0010 \u001a\u00020\u0010H\u0003¢\u0006\u0004\b \u0010!\u001a\u001f\u0010\"\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\"\u0010#\u001a1\u0010$\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b$\u0010%\u001a3\u0010&\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b&\u0010'\u001a\u001f\u0010(\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b(\u0010#\u001a5\u0010+\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00022\b\b\u0001\u0010*\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b+\u0010,\u001a\u0017\u0010.\u001a\u00020-2\u0006\u0010\u0004\u001a\u00020\u0002H\u0001¢\u0006\u0004\b.\u0010/\u001a;\u00101\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b1\u00102\u001a\u001f\u00103\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b3\u0010#\u001a!\u00104\u001a\u00020-2\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u0002H\u0001¢\u0006\u0004\b4\u00105\u001a\u0017\u00106\u001a\u00020-2\u0006\u0010\u0004\u001a\u00020\u0002H\u0001¢\u0006\u0004\b6\u0010/\u001a\u001f\u00108\u001a\u0002072\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0002H\u0003¢\u0006\u0004\b8\u00109\u001a!\u0010;\u001a\u00020-2\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010:\u001a\u00020\u0002H\u0001¢\u0006\u0004\b;\u00105¨\u0006<"}, m122960d2 = {"", PillElement.JSON_PROPERTY_LABEL, "", "stacked", "selected", "Landroidx/compose/ui/Modifier;", "modifier", "subtext", "", IconElement.JSON_PROPERTY_ICON, "iconContentDescription", "enabled", AppsFlyerConstants.PRICE, "theme", "isPriceLoading", "Lkotlin/Function2;", "", "onClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;ZZLandroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "", "disabledOpacity", "B", "(Landroidx/compose/ui/Modifier;ZFLandroidx/compose/runtime/a;II)Landroidx/compose/ui/Modifier;", "focused", "Landroidx/compose/foundation/j;", "y", "(ZZLandroidx/compose/runtime/a;II)Landroidx/compose/foundation/j;", "b", "(Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/String;Landroidx/compose/runtime/a;I)V", "g", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "h", "(Landroidx/compose/runtime/a;I)V", PhoneLaunchActivity.TAG, "(ZLjava/lang/String;Landroidx/compose/runtime/a;I)V", "e", "(ZLjava/lang/String;ILjava/lang/String;Landroidx/compose/runtime/a;I)V", "i", "(ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "j", "isStacked", "resource", "d", "(ZZILjava/lang/String;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/graphics/Color;", "z", "(ZLandroidx/compose/runtime/a;I)J", "subText", "k", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "x", "(ZZLandroidx/compose/runtime/a;II)J", "A", "Ll2/h;", Defaults.ABLY_VERSION_PARAM, "(ZZLandroidx/compose/runtime/a;I)F", "pressed", "w", "search-experience_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bf3.d */
/* loaded from: classes9.dex */
public final class C6472d {

    /* compiled from: EGDSTeamButtonToggleCustomContent.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.d$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f33717d;

        /* renamed from: e */
        public final /* synthetic */ String f33718e;

        /* renamed from: f */
        public final /* synthetic */ int f33719f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z14, String str, int i14) {
            super(2);
            this.f33717d = z14;
            this.f33718e = str;
            this.f33719f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6472d.m28101a(this.f33717d, this.f33718e, interfaceC3048a, C53512x1.m167679a(this.f33719f | 1));
        }
    }

    /* compiled from: EGDSTeamButtonToggleCustomContent.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.d$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f33720d;

        /* renamed from: e */
        public final /* synthetic */ boolean f33721e;

        /* renamed from: f */
        public final /* synthetic */ String f33722f;

        /* renamed from: g */
        public final /* synthetic */ boolean f33723g;

        /* renamed from: h */
        public final /* synthetic */ String f33724h;

        /* renamed from: i */
        public final /* synthetic */ Integer f33725i;

        /* renamed from: j */
        public final /* synthetic */ String f33726j;

        /* renamed from: k */
        public final /* synthetic */ boolean f33727k;

        /* renamed from: l */
        public final /* synthetic */ String f33728l;

        /* renamed from: m */
        public final /* synthetic */ int f33729m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, boolean z14, String str2, boolean z15, String str3, Integer num, String str4, boolean z16, String str5, int i14) {
            super(2);
            this.f33720d = str;
            this.f33721e = z14;
            this.f33722f = str2;
            this.f33723g = z15;
            this.f33724h = str3;
            this.f33725i = num;
            this.f33726j = str4;
            this.f33727k = z16;
            this.f33728l = str5;
            this.f33729m = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6472d.m28102b(this.f33720d, this.f33721e, this.f33722f, this.f33723g, this.f33724h, this.f33725i, this.f33726j, this.f33727k, this.f33728l, interfaceC3048a, C53512x1.m167679a(this.f33729m | 1));
        }
    }

    /* compiled from: EGDSTeamButtonToggleCustomContent.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bf3.d$c */
    public static final class c extends Lambda implements Function1<Boolean, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<Boolean, String, Unit> f33730d;

        /* renamed from: e */
        public final /* synthetic */ boolean f33731e;

        /* renamed from: f */
        public final /* synthetic */ String f33732f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function2<? super Boolean, ? super String, Unit> function2, boolean z14, String str) {
            super(1);
            this.f33730d = function2;
            this.f33731e = z14;
            this.f33732f = str;
        }

        /* renamed from: a */
        public final void m28127a(boolean z14) {
            this.f33730d.invoke(Boolean.valueOf(!this.f33731e), this.f33732f);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m28127a(bool.booleanValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamButtonToggleCustomContent.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.d$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f33733d;

        /* renamed from: e */
        public final /* synthetic */ boolean f33734e;

        /* renamed from: f */
        public final /* synthetic */ boolean f33735f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f33736g;

        /* renamed from: h */
        public final /* synthetic */ String f33737h;

        /* renamed from: i */
        public final /* synthetic */ Integer f33738i;

        /* renamed from: j */
        public final /* synthetic */ String f33739j;

        /* renamed from: k */
        public final /* synthetic */ boolean f33740k;

        /* renamed from: l */
        public final /* synthetic */ String f33741l;

        /* renamed from: m */
        public final /* synthetic */ String f33742m;

        /* renamed from: n */
        public final /* synthetic */ boolean f33743n;

        /* renamed from: o */
        public final /* synthetic */ Function2<Boolean, String, Unit> f33744o;

        /* renamed from: p */
        public final /* synthetic */ int f33745p;

        /* renamed from: q */
        public final /* synthetic */ int f33746q;

        /* renamed from: r */
        public final /* synthetic */ int f33747r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(String str, boolean z14, boolean z15, Modifier modifier, String str2, Integer num, String str3, boolean z16, String str4, String str5, boolean z17, Function2<? super Boolean, ? super String, Unit> function2, int i14, int i15, int i16) {
            super(2);
            this.f33733d = str;
            this.f33734e = z14;
            this.f33735f = z15;
            this.f33736g = modifier;
            this.f33737h = str2;
            this.f33738i = num;
            this.f33739j = str3;
            this.f33740k = z16;
            this.f33741l = str4;
            this.f33742m = str5;
            this.f33743n = z17;
            this.f33744o = function2;
            this.f33745p = i14;
            this.f33746q = i15;
            this.f33747r = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6472d.m28103c(this.f33733d, this.f33734e, this.f33735f, this.f33736g, this.f33737h, this.f33738i, this.f33739j, this.f33740k, this.f33741l, this.f33742m, this.f33743n, this.f33744o, interfaceC3048a, C53512x1.m167679a(this.f33745p | 1), C53512x1.m167679a(this.f33746q), this.f33747r);
        }
    }

    /* compiled from: EGDSTeamButtonToggleCustomContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: bf3.d$e */
    public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f33748d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(1);
            this.f33748d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String str = this.f33748d;
            if (str != null) {
                C77035t.m241632d0(semantics, str);
            }
        }
    }

    /* compiled from: EGDSTeamButtonToggleCustomContent.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.d$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f33749d;

        /* renamed from: e */
        public final /* synthetic */ boolean f33750e;

        /* renamed from: f */
        public final /* synthetic */ int f33751f;

        /* renamed from: g */
        public final /* synthetic */ String f33752g;

        /* renamed from: h */
        public final /* synthetic */ int f33753h;

        /* renamed from: i */
        public final /* synthetic */ int f33754i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z14, boolean z15, int i14, String str, int i15, int i16) {
            super(2);
            this.f33749d = z14;
            this.f33750e = z15;
            this.f33751f = i14;
            this.f33752g = str;
            this.f33753h = i15;
            this.f33754i = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6472d.m28104d(this.f33749d, this.f33750e, this.f33751f, this.f33752g, interfaceC3048a, C53512x1.m167679a(this.f33753h | 1), this.f33754i);
        }
    }

    /* compiled from: EGDSTeamButtonToggleCustomContent.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.d$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f33755d;

        /* renamed from: e */
        public final /* synthetic */ String f33756e;

        /* renamed from: f */
        public final /* synthetic */ int f33757f;

        /* renamed from: g */
        public final /* synthetic */ String f33758g;

        /* renamed from: h */
        public final /* synthetic */ int f33759h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z14, String str, int i14, String str2, int i15) {
            super(2);
            this.f33755d = z14;
            this.f33756e = str;
            this.f33757f = i14;
            this.f33758g = str2;
            this.f33759h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6472d.m28105e(this.f33755d, this.f33756e, this.f33757f, this.f33758g, interfaceC3048a, C53512x1.m167679a(this.f33759h | 1));
        }
    }

    /* compiled from: EGDSTeamButtonToggleCustomContent.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.d$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f33760d;

        /* renamed from: e */
        public final /* synthetic */ String f33761e;

        /* renamed from: f */
        public final /* synthetic */ int f33762f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(boolean z14, String str, int i14) {
            super(2);
            this.f33760d = z14;
            this.f33761e = str;
            this.f33762f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6472d.m28106f(this.f33760d, this.f33761e, interfaceC3048a, C53512x1.m167679a(this.f33762f | 1));
        }
    }

    /* compiled from: EGDSTeamButtonToggleCustomContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: bf3.d$i */
    public static final class i extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f33763d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str) {
            super(1);
            this.f33763d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241632d0(clearAndSetSemantics, this.f33763d);
        }
    }

    /* compiled from: EGDSTeamButtonToggleCustomContent.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.d$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f33764d;

        /* renamed from: e */
        public final /* synthetic */ String f33765e;

        /* renamed from: f */
        public final /* synthetic */ int f33766f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, String str2, int i14) {
            super(2);
            this.f33764d = str;
            this.f33765e = str2;
            this.f33766f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6472d.m28107g(this.f33764d, this.f33765e, interfaceC3048a, C53512x1.m167679a(this.f33766f | 1));
        }
    }

    /* compiled from: EGDSTeamButtonToggleCustomContent.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.d$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f33767d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(int i14) {
            super(2);
            this.f33767d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6472d.m28108h(interfaceC3048a, C53512x1.m167679a(this.f33767d | 1));
        }
    }

    /* compiled from: EGDSTeamButtonToggleCustomContent.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.d$l */
    public static final class l extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f33768d;

        /* renamed from: e */
        public final /* synthetic */ String f33769e;

        /* renamed from: f */
        public final /* synthetic */ Integer f33770f;

        /* renamed from: g */
        public final /* synthetic */ String f33771g;

        /* renamed from: h */
        public final /* synthetic */ int f33772h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(boolean z14, String str, Integer num, String str2, int i14) {
            super(2);
            this.f33768d = z14;
            this.f33769e = str;
            this.f33770f = num;
            this.f33771g = str2;
            this.f33772h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6472d.m28109i(this.f33768d, this.f33769e, this.f33770f, this.f33771g, interfaceC3048a, C53512x1.m167679a(this.f33772h | 1));
        }
    }

    /* compiled from: EGDSTeamButtonToggleCustomContent.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.d$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f33773d;

        /* renamed from: e */
        public final /* synthetic */ String f33774e;

        /* renamed from: f */
        public final /* synthetic */ int f33775f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(boolean z14, String str, int i14) {
            super(2);
            this.f33773d = z14;
            this.f33774e = str;
            this.f33775f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6472d.m28110j(this.f33773d, this.f33774e, interfaceC3048a, C53512x1.m167679a(this.f33775f | 1));
        }
    }

    /* compiled from: EGDSTeamButtonToggleCustomContent.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: bf3.d$n */
    public static final class n extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f33776d;

        /* renamed from: e */
        public final /* synthetic */ String f33777e;

        /* renamed from: f */
        public final /* synthetic */ String f33778f;

        /* renamed from: g */
        public final /* synthetic */ Integer f33779g;

        /* renamed from: h */
        public final /* synthetic */ String f33780h;

        /* renamed from: i */
        public final /* synthetic */ int f33781i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(boolean z14, String str, String str2, Integer num, String str3, int i14) {
            super(2);
            this.f33776d = z14;
            this.f33777e = str;
            this.f33778f = str2;
            this.f33779g = num;
            this.f33780h = str3;
            this.f33781i = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C6472d.m28111k(this.f33776d, this.f33777e, this.f33778f, this.f33779g, this.f33780h, interfaceC3048a, C53512x1.m167679a(this.f33781i | 1));
        }
    }

    /* renamed from: A */
    public static final long m28099A(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM46842E3;
        interfaceC3048a.mo12271u(1860720865);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1860720865, i14, -1, "com.expediagroup.egds.components.search_experience.composables.buttonToggleTextColor (EGDSTeamButtonToggleCustomContent.kt:397)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (z14) {
            interfaceC3048a.mo12271u(507997420);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM46842E3 = colorM13116j == null ? C18516a.f60310a.m46764B3(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(508078826);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM46842E3 = colorM13116j == null ? C18516a.f60310a.m46842E3(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM46842E3;
    }

    @NotNull
    /* renamed from: B */
    public static final Modifier m28100B(@NotNull Modifier modifier, boolean z14, float f14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        interfaceC3048a.mo12271u(-2097893176);
        if ((i15 & 2) != 0) {
            f14 = C18525j.f60330a.m48601i(interfaceC3048a, C18525j.f60331b);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2097893176, i14, -1, "com.expediagroup.egds.components.search_experience.composables.resolveAlpha (EGDSTeamButtonToggleCustomContent.kt:165)");
        }
        if (!z14) {
            modifier = C3073a.m12816a(modifier, f14);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifier;
    }

    /* renamed from: a */
    public static final void m28101a(boolean z14, String str, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-122376180);
        if ((i14 & 14) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-122376180, i15, -1, "com.expediagroup.egds.components.search_experience.composables.BoldLabel (EGDSTeamButtonToggleCustomContent.kt:366)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48424o0(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "buttonToggleBoldLabel"), m28126z(z14, interfaceC3048aMo12172C, i15 & 14), 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99525a()), 0L, 0, false, 0, 0, null, C21736b.f75223a.m63837b(interfaceC3048aMo12172C, 6), interfaceC3048a2, (i15 >> 3) & 14, 0, 65016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(z14, str, i14));
        }
    }

    /* renamed from: b */
    public static final void m28102b(String str, boolean z14, String str2, boolean z15, String str3, Integer num, String str4, boolean z16, String str5, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        String str6;
        InterfaceC3048a interfaceC3048a2;
        boolean z17 = z15;
        String str7 = str3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-763227541);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z17) ? 2048 : 1024;
        }
        if ((i14 & 57344) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str7) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((458752 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(num) ? 131072 : 65536;
        }
        if ((3670016 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str4) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((29360128 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z16) ? 8388608 : 4194304;
        }
        if ((234881024 & i14) == 0) {
            str6 = str5;
            i15 |= interfaceC3048aMo12172C.mo12268t(str6) ? 67108864 : 33554432;
        } else {
            str6 = str5;
        }
        int i16 = i15;
        if ((191739611 & i16) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-763227541, i16, -1, "com.expediagroup.egds.components.search_experience.composables.ButtonToggleContent (EGDSTeamButtonToggleCustomContent.kt:185)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(1634446319);
                if (str2 != null) {
                    interfaceC3048aMo12172C.mo12271u(1634455030);
                    m28111k(z17, str7, str2, num, str6, interfaceC3048aMo12172C, ((i16 >> 12) & 57344) | ((i16 >> 9) & WebSocketProtocol.PAYLOAD_SHORT) | (i16 & 896) | ((i16 >> 6) & 7168));
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    interfaceC3048a2.mo12262r();
                } else {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    interfaceC3048a2.mo12271u(1634712640);
                    m28109i(z15, str3, num, str5, interfaceC3048a2, ((i16 >> 9) & 1022) | ((i16 >> 15) & 7168));
                    interfaceC3048a2.mo12262r();
                }
                if (z16) {
                    interfaceC3048a2.mo12271u(1634947527);
                    m28108h(interfaceC3048a2, 0);
                    interfaceC3048a2.mo12262r();
                } else {
                    interfaceC3048a2.mo12271u(1635009279);
                    if (str == null) {
                        interfaceC3048a2.mo12271u(1635051315);
                        interfaceC3048a2.mo12262r();
                    } else if (str.length() > 0) {
                        interfaceC3048a2.mo12271u(329839589);
                        m28107g(str4, str, interfaceC3048a2, ((i16 >> 18) & 14) | ((i16 << 3) & 112));
                        interfaceC3048a2.mo12262r();
                    } else if (str.length() == 0) {
                        interfaceC3048a2.mo12271u(329841680);
                        Modifier.Companion companion = Modifier.INSTANCE;
                        C18518c c18518c = C18518c.f60317a;
                        int i17 = C18518c.f60318b;
                        C2049t1.m7612a(C2043r1.m7574i(companion, C42759h.m134762p(c18518c.m48495x(interfaceC3048a2, i17) + c18518c.m48400l0(interfaceC3048a2, i17))), interfaceC3048a2, 0);
                        interfaceC3048a2.mo12262r();
                    } else {
                        interfaceC3048a2.mo12271u(1635358773);
                        interfaceC3048a2.mo12262r();
                    }
                    interfaceC3048a2.mo12262r();
                }
                interfaceC3048a2.mo12262r();
                z17 = z15;
                str7 = str3;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12271u(1635390951);
                if (num != null) {
                    interfaceC3048a2.mo12271u(1635415069);
                    z17 = z15;
                    str7 = str3;
                    m28105e(z17, str7, num.intValue(), str5, interfaceC3048a2, ((i16 >> 9) & 1022) | ((i16 >> 15) & 7168));
                    interfaceC3048a2.mo12262r();
                } else {
                    z17 = z15;
                    str7 = str3;
                    interfaceC3048a2.mo12271u(1635631015);
                    m28106f(z17, str7, interfaceC3048a2, (i16 >> 9) & WebSocketProtocol.PAYLOAD_SHORT);
                    interfaceC3048a2.mo12262r();
                }
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(str, z14, str2, z17, str7, num, str4, z16, str5, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:200:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012f  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m28103c(@org.jetbrains.annotations.NotNull java.lang.String r36, boolean r37, boolean r38, androidx.compose.p019ui.Modifier r39, java.lang.String r40, java.lang.Integer r41, java.lang.String r42, boolean r43, java.lang.String r44, java.lang.String r45, boolean r46, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.lang.String, kotlin.Unit> r47, androidx.compose.runtime.InterfaceC3048a r48, int r49, int r50, int r51) {
        /*
            Method dump skipped, instructions count: 1002
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C6472d.m28103c(java.lang.String, boolean, boolean, androidx.compose.ui.Modifier, java.lang.String, java.lang.Integer, java.lang.String, boolean, java.lang.String, java.lang.String, boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m28104d(boolean r14, boolean r15, int r16, java.lang.String r17, androidx.compose.runtime.InterfaceC3048a r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C6472d.m28104d(boolean, boolean, int, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final void m28105e(boolean z14, String str, int i14, String str2, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        boolean z15;
        int i17;
        String str3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1991581023);
        if ((i15 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i15 & 7168) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str2) ? 2048 : 1024;
        }
        if ((i16 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z15 = z14;
            str3 = str2;
            i17 = i14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1991581023, i16, -1, "com.expediagroup.egds.components.search_experience.composables.InlineIconButton (EGDSTeamButtonToggleCustomContent.kt:282)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7421b, cVarM12806i, interfaceC3048aMo12172C, 54);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            m28106f(z14, str, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT);
            z15 = z14;
            m28104d(z15, false, i14, str2, interfaceC3048aMo12172C, (i16 & 14) | 48 | (i16 & 896) | (i16 & 7168), 0);
            i17 = i14;
            str3 = str2;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new g(z15, str, i17, str3, i15));
        }
    }

    /* renamed from: f */
    public static final void m28106f(boolean z14, String str, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-943653074);
        if ((i14 & 14) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-943653074, i15, -1, "com.expediagroup.egds.components.search_experience.composables.InlineRegularLabel (EGDSTeamButtonToggleCustomContent.kt:264)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "buttonToggleInlineRegularLabel"), 0.0f, 0.0f, C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null), m28099A(z14, interfaceC3048aMo12172C, i15 & 14), 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99525a()), 0L, 0, false, 0, 0, null, C21736b.f75223a.m63838c(interfaceC3048aMo12172C, 6), interfaceC3048a2, (i15 >> 3) & 14, 0, 65016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new h(z14, str, i14));
        }
    }

    /* renamed from: g */
    public static final void m28107g(String str, String str2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1933131804);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1933131804, i15, -1, "com.expediagroup.egds.components.search_experience.composables.PriceBadge (EGDSTeamButtonToggleCustomContent.kt:231)");
            }
            AbstractC77610d.Standard standard = new AbstractC77610d.Standard(Intrinsics.m123810e(str, "positive") ? EnumC77615i.f316550k : EnumC77615i.f316544e, EnumC77608b.f316456j);
            Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "PriceBadge"), 0.0f, C18518c.f60317a.m48400l0(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            interfaceC3048aMo12172C.mo12271u(-1788024070);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new i(str2);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C7810a.m32195a(standard, C77028m.m241495c(modifierM7352o, (Function1) objMo12199O), str2, null, null, interfaceC3048aMo12172C, AbstractC77610d.Standard.f316509e | ((i15 << 3) & 896), 24);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new j(str, str2, i14));
        }
    }

    /* renamed from: h */
    public static final void m28108h(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1623536586);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1623536586, i14, -1, "com.expediagroup.egds.components.search_experience.composables.PriceLoadingSkeleton (EGDSTeamButtonToggleCustomContent.kt:247)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48400l0(interfaceC3048aMo12172C, i15), 0.0f, c18518c.m48424o0(interfaceC3048aMo12172C, i15), 5, null), "PriceSkeleton");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C18449p0.m46231a(EnumC21643f.f74847e, EnumC21639b.f74831e, null, interfaceC3048aMo12172C, 54, 4);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new k(i14));
        }
    }

    /* renamed from: i */
    public static final void m28109i(boolean z14, String str, Integer num, String str2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-52540424);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(num) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-52540424, i16, -1, "com.expediagroup.egds.components.search_experience.composables.StackedButton (EGDSTeamButtonToggleCustomContent.kt:299)");
            }
            interfaceC3048aMo12172C.mo12271u(-410253185);
            if (num != null) {
                m28104d(z14, true, num.intValue(), str2, interfaceC3048aMo12172C, (i16 & 7168) | (i16 & 14) | 48, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            m28110j(z14, str, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new l(z14, str, num, str2, i14));
        }
    }

    /* renamed from: j */
    public static final void m28110j(boolean z14, String str, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1454948476);
        if ((i14 & 14) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1454948476, i15, -1, "com.expediagroup.egds.components.search_experience.composables.StackedRegularLabel (EGDSTeamButtonToggleCustomContent.kt:305)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, C3519q2.m15206a(Modifier.INSTANCE, "buttonToggleStackedRegularLabel"), m28099A(z14, interfaceC3048aMo12172C, i15 & 14), 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99525a()), 0L, 0, false, 0, 0, null, C21736b.f75223a.m63838c(interfaceC3048aMo12172C, 6), interfaceC3048a2, ((i15 >> 3) & 14) | 48, 0, 65016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new m(z14, str, i14));
        }
    }

    /* renamed from: k */
    public static final void m28111k(boolean z14, String str, String str2, Integer num, String str3, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        String str4;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-694516828);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(num) ? 2048 : 1024;
        }
        if ((57344 & i14) == 0) {
            str4 = str3;
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            str4 = str3;
        }
        int i16 = i15;
        if ((46811 & i16) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-694516828, i16, -1, "com.expediagroup.egds.components.search_experience.composables.StackedSubTextButton (EGDSTeamButtonToggleCustomContent.kt:359)");
            }
            interfaceC3048aMo12172C.mo12271u(-1402716054);
            if (num != null) {
                m28104d(z14, true, num.intValue(), str4, interfaceC3048aMo12172C, ((i16 >> 3) & 7168) | (i16 & 14) | 48, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            m28101a(z14, str, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT);
            m28110j(z14, str2, interfaceC3048aMo12172C, (i16 & 14) | ((i16 >> 3) & 112));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new n(z14, str, str2, num, str3, i14));
        }
    }

    /* renamed from: v */
    public static final float m28122v(boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48432p0;
        interfaceC3048a.mo12271u(-1399427120);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1399427120, i14, -1, "com.expediagroup.egds.components.search_experience.composables.borderWidth (EGDSTeamButtonToggleCustomContent.kt:408)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(-1880608788);
            fM48432p0 = C18518c.f60317a.m48384j0(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else if (z15) {
            interfaceC3048a.mo12271u(1740453616);
            fM48432p0 = C18518c.f60317a.m48368h0(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1880466870);
            fM48432p0 = C18518c.f60317a.m48432p0(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48432p0;
    }

    /* renamed from: w */
    public static final long m28123w(boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        long jM63831b;
        interfaceC3048a.mo12271u(1230199558);
        if ((i15 & 2) != 0) {
            z15 = false;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1230199558, i14, -1, "com.expediagroup.egds.components.search_experience.composables.buttonToggleBackgroundColor (EGDSTeamButtonToggleCustomContent.kt:423)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(-1728417297);
            jM63831b = C21735a.f75222a.m63834e(interfaceC3048a, 6);
            interfaceC3048a.mo12262r();
        } else if (z15) {
            interfaceC3048a.mo12271u(-1728291592);
            jM63831b = C21735a.f75222a.m63830a(interfaceC3048a, 6);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1728177481);
            jM63831b = C21735a.f75222a.m63831b(interfaceC3048a, 6);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM63831b;
    }

    /* renamed from: x */
    public static final long m28124x(boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        long jM63835f;
        interfaceC3048a.mo12271u(425575940);
        if ((i15 & 2) != 0) {
            z15 = false;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(425575940, i14, -1, "com.expediagroup.egds.components.search_experience.composables.buttonToggleBorderColor (EGDSTeamButtonToggleCustomContent.kt:379)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(-75553480);
            jM63835f = C21735a.f75222a.m63833d(interfaceC3048a, 6);
            interfaceC3048a.mo12262r();
        } else if (z15) {
            interfaceC3048a.mo12271u(-75438501);
            jM63835f = C21735a.f75222a.m63832c(interfaceC3048a, 6);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-75329226);
            jM63835f = C21735a.f75222a.m63835f(interfaceC3048a, 6);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM63835f;
    }

    /* renamed from: y */
    public static final BorderStroke m28125y(boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-523854652);
        if ((i15 & 2) != 0) {
            z15 = false;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-523854652, i14, -1, "com.expediagroup.egds.components.search_experience.composables.buttonToggleBorderStroke (EGDSTeamButtonToggleCustomContent.kt:171)");
        }
        int i16 = i14 & WebSocketProtocol.PAYLOAD_SHORT;
        BorderStroke borderStrokeM7183a = C1962k.m7183a(m28122v(z14, z15, interfaceC3048a, i16), m28124x(z14, z15, interfaceC3048a, i16, 0));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return borderStrokeM7183a;
    }

    /* renamed from: z */
    public static final long m28126z(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM46816D3;
        interfaceC3048a.mo12271u(-1524461523);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1524461523, i14, -1, "com.expediagroup.egds.components.search_experience.composables.buttonToggleIconColor (EGDSTeamButtonToggleCustomContent.kt:343)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (z14) {
            interfaceC3048a.mo12271u(-1886173260);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM46816D3 = colorM13116j == null ? C18516a.f60310a.m46738A3(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1886087886);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM46816D3 = colorM13116j == null ? C18516a.f60310a.m46816D3(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM46816D3;
    }
}
