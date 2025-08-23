package com.expediagroup.egds.components.core.composables;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.C1962k;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb3.C7835a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import db3.C21585p;
import db3.EGDSColorTheme;
import io.ably.lib.transport.Defaults;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C72522f;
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
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: EGDSButtonToggle.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001ay\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00002\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00022\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aE\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a;\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a3\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a1\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a5\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\b\b\u0001\u0010\u001b\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001f\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001f\u0010 \u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b \u0010\u001f\u001a\u001f\u0010!\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b!\u0010\u001f\u001a\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\u0002H\u0001¢\u0006\u0004\b#\u0010$\u001a\u0017\u0010%\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\u0002H\u0001¢\u0006\u0004\b%\u0010$\u001a!\u0010'\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010&\u001a\u00020\u0002H\u0001¢\u0006\u0004\b'\u0010(\u001a!\u0010*\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010)\u001a\u00020\u0002H\u0001¢\u0006\u0004\b*\u0010(\u001a!\u0010,\u001a\u00020+2\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010)\u001a\u00020\u0002H\u0003¢\u0006\u0004\b,\u0010-\u001a\u001f\u0010/\u001a\u00020.2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u0002H\u0003¢\u0006\u0004\b/\u00100¨\u00064²\u0006\u000e\u00102\u001a\u0002018\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00103\u001a\u0002018\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", PillElement.JSON_PROPERTY_LABEL, "", "stacked", "selected", "Landroidx/compose/ui/Modifier;", "modifier", "subtext", "", IconElement.JSON_PROPERTY_ICON, "iconContentDescription", "enabled", "Lkotlin/Function2;", "", "onClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;ZZLandroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "b", "(ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "subText", "i", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "g", "(ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "e", "(ZLjava/lang/String;ILjava/lang/String;Landroidx/compose/runtime/a;I)V", "isStacked", "resource", "d", "(ZZILjava/lang/String;Landroidx/compose/runtime/a;II)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLjava/lang/String;Landroidx/compose/runtime/a;I)V", "h", PhoneLaunchActivity.TAG, "Landroidx/compose/ui/graphics/Color;", "w", "(ZLandroidx/compose/runtime/a;I)J", Defaults.ABLY_VERSION_PARAM, "pressed", "s", "(ZZLandroidx/compose/runtime/a;II)J", "focused", "t", "Landroidx/compose/foundation/j;", "u", "(ZZLandroidx/compose/runtime/a;II)Landroidx/compose/foundation/j;", "Ll2/h;", "r", "(ZZLandroidx/compose/runtime/a;I)F", "", "maxItemHeight", "maxItemWidth", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.i */
/* loaded from: classes7.dex */
public final class C18434i {

    /* compiled from: EGDSButtonToggle.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.i$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f57017d;

        /* renamed from: e */
        public final /* synthetic */ String f57018e;

        /* renamed from: f */
        public final /* synthetic */ int f57019f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z14, String str, int i14) {
            super(2);
            this.f57017d = z14;
            this.f57018e = str;
            this.f57019f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18434i.m45980a(this.f57017d, this.f57018e, interfaceC3048a, C53512x1.m167679a(this.f57019f | 1));
        }
    }

    /* compiled from: EGDSButtonToggle.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.i$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f57020d;

        /* renamed from: e */
        public final /* synthetic */ String f57021e;

        /* renamed from: f */
        public final /* synthetic */ boolean f57022f;

        /* renamed from: g */
        public final /* synthetic */ String f57023g;

        /* renamed from: h */
        public final /* synthetic */ Integer f57024h;

        /* renamed from: i */
        public final /* synthetic */ String f57025i;

        /* renamed from: j */
        public final /* synthetic */ int f57026j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z14, String str, boolean z15, String str2, Integer num, String str3, int i14) {
            super(2);
            this.f57020d = z14;
            this.f57021e = str;
            this.f57022f = z15;
            this.f57023g = str2;
            this.f57024h = num;
            this.f57025i = str3;
            this.f57026j = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18434i.m45981b(this.f57020d, this.f57021e, this.f57022f, this.f57023g, this.f57024h, this.f57025i, interfaceC3048a, C53512x1.m167679a(this.f57026j | 1));
        }
    }

    /* compiled from: EGDSButtonToggle.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.i$c */
    public static final class c extends Lambda implements Function1<Boolean, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<Boolean, String, Unit> f57027d;

        /* renamed from: e */
        public final /* synthetic */ boolean f57028e;

        /* renamed from: f */
        public final /* synthetic */ String f57029f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function2<? super Boolean, ? super String, Unit> function2, boolean z14, String str) {
            super(1);
            this.f57027d = function2;
            this.f57028e = z14;
            this.f57029f = str;
        }

        /* renamed from: a */
        public final void m46003a(boolean z14) {
            this.f57027d.invoke(Boolean.valueOf(!this.f57028e), this.f57029f);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m46003a(bool.booleanValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSButtonToggle.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.i$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57030d;

        /* renamed from: e */
        public final /* synthetic */ boolean f57031e;

        /* renamed from: f */
        public final /* synthetic */ boolean f57032f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f57033g;

        /* renamed from: h */
        public final /* synthetic */ String f57034h;

        /* renamed from: i */
        public final /* synthetic */ Integer f57035i;

        /* renamed from: j */
        public final /* synthetic */ String f57036j;

        /* renamed from: k */
        public final /* synthetic */ boolean f57037k;

        /* renamed from: l */
        public final /* synthetic */ Function2<Boolean, String, Unit> f57038l;

        /* renamed from: m */
        public final /* synthetic */ int f57039m;

        /* renamed from: n */
        public final /* synthetic */ int f57040n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(String str, boolean z14, boolean z15, Modifier modifier, String str2, Integer num, String str3, boolean z16, Function2<? super Boolean, ? super String, Unit> function2, int i14, int i15) {
            super(2);
            this.f57030d = str;
            this.f57031e = z14;
            this.f57032f = z15;
            this.f57033g = modifier;
            this.f57034h = str2;
            this.f57035i = num;
            this.f57036j = str3;
            this.f57037k = z16;
            this.f57038l = function2;
            this.f57039m = i14;
            this.f57040n = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18434i.m45982c(this.f57030d, this.f57031e, this.f57032f, this.f57033g, this.f57034h, this.f57035i, this.f57036j, this.f57037k, this.f57038l, interfaceC3048a, C53512x1.m167679a(this.f57039m | 1), this.f57040n);
        }
    }

    /* compiled from: EGDSButtonToggle.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.i$e */
    public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57041d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(1);
            this.f57041d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String str = this.f57041d;
            if (str != null) {
                C77035t.m241632d0(semantics, str);
            }
        }
    }

    /* compiled from: EGDSButtonToggle.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.i$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f57042d;

        /* renamed from: e */
        public final /* synthetic */ boolean f57043e;

        /* renamed from: f */
        public final /* synthetic */ int f57044f;

        /* renamed from: g */
        public final /* synthetic */ String f57045g;

        /* renamed from: h */
        public final /* synthetic */ int f57046h;

        /* renamed from: i */
        public final /* synthetic */ int f57047i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z14, boolean z15, int i14, String str, int i15, int i16) {
            super(2);
            this.f57042d = z14;
            this.f57043e = z15;
            this.f57044f = i14;
            this.f57045g = str;
            this.f57046h = i15;
            this.f57047i = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18434i.m45983d(this.f57042d, this.f57043e, this.f57044f, this.f57045g, interfaceC3048a, C53512x1.m167679a(this.f57046h | 1), this.f57047i);
        }
    }

    /* compiled from: EGDSButtonToggle.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.i$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f57048d;

        /* renamed from: e */
        public final /* synthetic */ String f57049e;

        /* renamed from: f */
        public final /* synthetic */ int f57050f;

        /* renamed from: g */
        public final /* synthetic */ String f57051g;

        /* renamed from: h */
        public final /* synthetic */ int f57052h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z14, String str, int i14, String str2, int i15) {
            super(2);
            this.f57048d = z14;
            this.f57049e = str;
            this.f57050f = i14;
            this.f57051g = str2;
            this.f57052h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18434i.m45984e(this.f57048d, this.f57049e, this.f57050f, this.f57051g, interfaceC3048a, C53512x1.m167679a(this.f57052h | 1));
        }
    }

    /* compiled from: EGDSButtonToggle.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.i$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f57053d;

        /* renamed from: e */
        public final /* synthetic */ String f57054e;

        /* renamed from: f */
        public final /* synthetic */ int f57055f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(boolean z14, String str, int i14) {
            super(2);
            this.f57053d = z14;
            this.f57054e = str;
            this.f57055f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18434i.m45985f(this.f57053d, this.f57054e, interfaceC3048a, C53512x1.m167679a(this.f57055f | 1));
        }
    }

    /* compiled from: EGDSButtonToggle.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.i$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f57056d;

        /* renamed from: e */
        public final /* synthetic */ String f57057e;

        /* renamed from: f */
        public final /* synthetic */ Integer f57058f;

        /* renamed from: g */
        public final /* synthetic */ String f57059g;

        /* renamed from: h */
        public final /* synthetic */ int f57060h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(boolean z14, String str, Integer num, String str2, int i14) {
            super(2);
            this.f57056d = z14;
            this.f57057e = str;
            this.f57058f = num;
            this.f57059g = str2;
            this.f57060h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18434i.m45986g(this.f57056d, this.f57057e, this.f57058f, this.f57059g, interfaceC3048a, C53512x1.m167679a(this.f57060h | 1));
        }
    }

    /* compiled from: EGDSButtonToggle.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.i$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f57061d;

        /* renamed from: e */
        public final /* synthetic */ String f57062e;

        /* renamed from: f */
        public final /* synthetic */ int f57063f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(boolean z14, String str, int i14) {
            super(2);
            this.f57061d = z14;
            this.f57062e = str;
            this.f57063f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18434i.m45987h(this.f57061d, this.f57062e, interfaceC3048a, C53512x1.m167679a(this.f57063f | 1));
        }
    }

    /* compiled from: EGDSButtonToggle.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.i$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f57064d;

        /* renamed from: e */
        public final /* synthetic */ String f57065e;

        /* renamed from: f */
        public final /* synthetic */ String f57066f;

        /* renamed from: g */
        public final /* synthetic */ Integer f57067g;

        /* renamed from: h */
        public final /* synthetic */ String f57068h;

        /* renamed from: i */
        public final /* synthetic */ int f57069i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(boolean z14, String str, String str2, Integer num, String str3, int i14) {
            super(2);
            this.f57064d = z14;
            this.f57065e = str;
            this.f57066f = str2;
            this.f57067g = num;
            this.f57068h = str3;
            this.f57069i = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18434i.m45988i(this.f57064d, this.f57065e, this.f57066f, this.f57067g, this.f57068h, interfaceC3048a, C53512x1.m167679a(this.f57069i | 1));
        }
    }

    /* renamed from: a */
    public static final void m45980a(boolean z14, String str, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-67022763);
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
                C3049b.m12472S(-67022763, i15, -1, "com.expediagroup.egds.components.core.composables.BoldLabel (EGDSButtonToggle.kt:295)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, C3519q2.m15206a(Modifier.INSTANCE, "buttonToggleBoldLabel"), m46002w(z14, interfaceC3048aMo12172C, i15 & 14), 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99525a()), 0L, 0, false, 0, 0, null, C7835a.m32277c(C72522f.f292892a.m228510n(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0), interfaceC3048a2, ((i15 >> 3) & 14) | 48, 0, 65016);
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
    public static final void m45981b(boolean z14, String str, boolean z15, String str2, Integer num, String str3, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        String str4;
        boolean z16;
        String str5;
        Integer num2;
        String str6;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(923545738);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 2048 : 1024;
        }
        if ((i14 & 57344) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(num) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((458752 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? 131072 : 65536;
        }
        if ((374491 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str4 = str;
            z16 = z15;
            str5 = str2;
            num2 = num;
            str6 = str3;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(923545738, i15, -1, "com.expediagroup.egds.components.core.composables.ButtonToggleContent (EGDSButtonToggle.kt:196)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-564817962);
                if (str != null) {
                    interfaceC3048aMo12172C.mo12271u(-564795146);
                    int i16 = ((i15 >> 6) & WebSocketProtocol.PAYLOAD_SHORT) | ((i15 << 3) & 896);
                    int i17 = i15 >> 3;
                    str4 = str;
                    num2 = num;
                    m45988i(z15, str2, str4, num2, str3, interfaceC3048aMo12172C, i16 | (i17 & 7168) | (i17 & 57344));
                    z16 = z15;
                    str5 = str2;
                    str6 = str3;
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    interfaceC3048a2.mo12262r();
                } else {
                    str4 = str;
                    z16 = z15;
                    str5 = str2;
                    str6 = str3;
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    interfaceC3048a2.mo12271u(-564537536);
                    m45986g(z16, str5, num, str6, interfaceC3048a2, (i15 >> 6) & 8190);
                    num2 = num;
                    interfaceC3048a2.mo12262r();
                }
                interfaceC3048a2.mo12262r();
            } else {
                str4 = str;
                z16 = z15;
                str5 = str2;
                num2 = num;
                str6 = str3;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12271u(-564310585);
                if (num2 != null) {
                    interfaceC3048a2.mo12271u(-564286467);
                    m45984e(z16, str5, num2.intValue(), str6, interfaceC3048a2, (i15 >> 6) & 8190);
                    interfaceC3048a2.mo12262r();
                } else {
                    interfaceC3048a2.mo12271u(-564070521);
                    m45985f(z16, str5, interfaceC3048a2, (i15 >> 6) & WebSocketProtocol.PAYLOAD_SHORT);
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
            String str7 = str6;
            interfaceC53450i2Mo12181F.mo12535a(new b(z14, str4, z16, str5, num2, str7, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012b  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45982c(@org.jetbrains.annotations.NotNull java.lang.String r30, boolean r31, boolean r32, androidx.compose.p019ui.Modifier r33, java.lang.String r34, java.lang.Integer r35, java.lang.String r36, boolean r37, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.lang.String, kotlin.Unit> r38, androidx.compose.runtime.InterfaceC3048a r39, int r40, int r41) {
        /*
            Method dump skipped, instructions count: 825
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18434i.m45982c(java.lang.String, boolean, boolean, androidx.compose.ui.Modifier, java.lang.String, java.lang.Integer, java.lang.String, boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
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
    public static final void m45983d(boolean r14, boolean r15, int r16, java.lang.String r17, androidx.compose.runtime.InterfaceC3048a r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18434i.m45983d(boolean, boolean, int, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final void m45984e(boolean z14, String str, int i14, String str2, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        boolean z15;
        int i17;
        String str3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2054865128);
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
                C3049b.m12472S(2054865128, i16, -1, "com.expediagroup.egds.components.core.composables.InlineIconButton (EGDSButtonToggle.kt:258)");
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
            m45985f(z14, str, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT);
            z15 = z14;
            m45983d(z15, false, i14, str2, interfaceC3048aMo12172C, (i16 & 14) | 48 | (i16 & 896) | (i16 & 7168), 0);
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
    public static final void m45985f(boolean z14, String str, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(747202295);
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
                C3049b.m12472S(747202295, i15, -1, "com.expediagroup.egds.components.core.composables.InlineRegularLabel (EGDSButtonToggle.kt:319)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "buttonToggleInlineRegularLabel"), 0.0f, 0.0f, C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 11, null), m46002w(z14, interfaceC3048aMo12172C, i15 & 14), 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99525a()), 0L, 0, false, 0, 0, null, C7835a.m32277c(C72522f.f292892a.m228508m(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0), interfaceC3048a2, (i15 >> 3) & 14, 0, 65016);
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
    public static final void m45986g(boolean z14, String str, Integer num, String str2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(491934017);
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
                C3049b.m12472S(491934017, i16, -1, "com.expediagroup.egds.components.core.composables.StackedButton (EGDSButtonToggle.kt:247)");
            }
            interfaceC3048aMo12172C.mo12271u(-1378133157);
            if (num != null) {
                m45983d(z14, true, num.intValue(), str2, interfaceC3048aMo12172C, (i16 & 7168) | (i16 & 14) | 48, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            m45987h(z14, str, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new i(z14, str, num, str2, i14));
        }
    }

    /* renamed from: h */
    public static final void m45987h(boolean z14, String str, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1783577403);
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
                C3049b.m12472S(-1783577403, i15, -1, "com.expediagroup.egds.components.core.composables.StackedRegularLabel (EGDSButtonToggle.kt:307)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, C3519q2.m15206a(Modifier.INSTANCE, "buttonToggleStackedRegularLabel"), m46002w(z14, interfaceC3048aMo12172C, i15 & 14), 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99525a()), 0L, 0, false, 0, 0, null, C72522f.f292892a.m228512o(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048a2, ((i15 >> 3) & 14) | 48, 0, 65016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new j(z14, str, i14));
        }
    }

    /* renamed from: i */
    public static final void m45988i(boolean z14, String str, String str2, Integer num, String str3, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        String str4;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1583546899);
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
                C3049b.m12472S(-1583546899, i16, -1, "com.expediagroup.egds.components.core.composables.StackedSubTextButton (EGDSButtonToggle.kt:235)");
            }
            interfaceC3048aMo12172C.mo12271u(692978950);
            if (num != null) {
                m45983d(z14, true, num.intValue(), str4, interfaceC3048aMo12172C, ((i16 >> 3) & 7168) | (i16 & 14) | 48, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            m45980a(z14, str, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT);
            m45987h(z14, str2, interfaceC3048aMo12172C, (i16 & 14) | ((i16 >> 3) & 112));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new k(z14, str, str2, num, str3, i14));
        }
    }

    /* renamed from: r */
    public static final float m45997r(boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48432p0;
        interfaceC3048a.mo12271u(1149124377);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1149124377, i14, -1, "com.expediagroup.egds.components.core.composables.borderWidth (EGDSButtonToggle.kt:397)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(-804571764);
            fM48432p0 = C18518c.f60317a.m48384j0(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else if (z15) {
            interfaceC3048a.mo12271u(2052259152);
            fM48432p0 = C18518c.f60317a.m48368h0(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-804429846);
            fM48432p0 = C18518c.f60317a.m48432p0(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48432p0;
    }

    /* renamed from: s */
    public static final long m45998s(boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Color colorM13116j;
        long jM47996w3;
        interfaceC3048a.mo12271u(381783247);
        if ((i15 & 2) != 0) {
            z15 = false;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(381783247, i14, -1, "com.expediagroup.egds.components.core.composables.buttonToggleBackgroundColor (EGDSButtonToggle.kt:355)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (z14) {
            interfaceC3048a.mo12271u(-21653640);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondaryContainerVariant()) : null;
            jM47996w3 = colorM13116j == null ? C18516a.f60310a.m48074z3(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (z15) {
            interfaceC3048a.mo12271u(-21505832);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSecondaryContainer()) : null;
            jM47996w3 = colorM13116j == null ? C18516a.f60310a.m47970v3(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-21391690);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurfaceLowElevation()) : null;
            jM47996w3 = colorM13116j == null ? C18516a.f60310a.m47996w3(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47996w3;
    }

    /* renamed from: t */
    public static final long m45999t(boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Color colorM13116j;
        long jM46790C3;
        interfaceC3048a.mo12271u(14329933);
        if ((i15 & 2) != 0) {
            z15 = false;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(14329933, i14, -1, "com.expediagroup.egds.components.core.composables.buttonToggleBorderColor (EGDSButtonToggle.kt:374)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (z14) {
            interfaceC3048a.mo12271u(-1689215391);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM46790C3 = colorM13116j == null ? C18516a.f60310a.m48048y3(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else if (z15) {
            interfaceC3048a.mo12271u(-1689109247);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOutlineFocus()) : null;
            jM46790C3 = colorM13116j == null ? C18516a.f60310a.m48022x3(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1689006079);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOutline()) : null;
            jM46790C3 = colorM13116j == null ? C18516a.f60310a.m46790C3(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM46790C3;
    }

    /* renamed from: u */
    public static final BorderStroke m46000u(boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-843854067);
        if ((i15 & 2) != 0) {
            z15 = false;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-843854067, i14, -1, "com.expediagroup.egds.components.core.composables.buttonToggleBorderStroke (EGDSButtonToggle.kt:393)");
        }
        int i16 = i14 & WebSocketProtocol.PAYLOAD_SHORT;
        BorderStroke borderStrokeM7183a = C1962k.m7183a(m45997r(z14, z15, interfaceC3048a, i16), m45999t(z14, z15, interfaceC3048a, i16, 0));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return borderStrokeM7183a;
    }

    /* renamed from: v */
    public static final long m46001v(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM46816D3;
        interfaceC3048a.mo12271u(1645703222);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1645703222, i14, -1, "com.expediagroup.egds.components.core.composables.buttonToggleIconColor (EGDSButtonToggle.kt:342)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (z14) {
            interfaceC3048a.mo12271u(-2129940908);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM46816D3 = colorM13116j == null ? C18516a.f60310a.m46738A3(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-2129855534);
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

    /* renamed from: w */
    public static final long m46002w(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM46842E3;
        interfaceC3048a.mo12271u(-443962390);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-443962390, i14, -1, "com.expediagroup.egds.components.core.composables.buttonToggleTextColor (EGDSButtonToggle.kt:332)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (z14) {
            interfaceC3048a.mo12271u(262273548);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM46842E3 = colorM13116j == null ? C18516a.f60310a.m46764B3(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(262354954);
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
}
