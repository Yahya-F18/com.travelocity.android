package com.expediagroup.egds.components.core.composables;

import android.content.res.Resources;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import fd3.EnumC27031b;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import qd3.AbstractC62272a;
import qd3.AbstractC62273b;
import va3.EnumC77521d;

/* compiled from: EGDSViewHeading.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001ar\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001an\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00122\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001ab\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a!\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a8\u0010\u001c\u001a\u00020\u000e2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000bH\u0003ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a3\u0010!\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000b2\u0017\u0010 \u001a\u0013\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u001fH\u0003ø\u0001\u0000¢\u0006\u0004\b!\u0010\"\u001a%\u0010#\u001a\u00020\u000e*\u00020\u001e2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b#\u0010$\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006%"}, m122960d2 = {"", "heading", "Landroidx/compose/ui/Modifier;", "modifier", "subheading", "Lqd3/a;", "actionContent", "Lqd3/b;", "toolBarPadding", "Lfd3/b;", "pageMargin", "Ll2/h;", "additionalContentSpacing", "Lkotlin/Function1;", "", "additionalContent", "b", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lqd3/a;Lqd3/b;Lfd3/b;FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Lva3/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Lva3/d;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lqd3/a;Lqd3/b;FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "margins", "g", "(FLjava/lang/String;Ljava/lang/String;Lqd3/a;Lqd3/b;Lkotlin/jvm/functions/Function3;FLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "d", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", PhoneLaunchActivity.TAG, "(Lqd3/b;Landroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function3;FFLandroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/layout/o1;", "Lkotlin/ExtensionFunctionType;", "content", "h", "(FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "e", "(Landroidx/compose/foundation/layout/o1;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.d1 */
/* loaded from: classes7.dex */
public final class C18420d1 {

    /* compiled from: EGDSViewHeading.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.d1$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<C42759h, InterfaceC3048a, Integer, Unit> f56584d;

        /* renamed from: e */
        public final /* synthetic */ float f56585e;

        /* renamed from: f */
        public final /* synthetic */ float f56586f;

        /* renamed from: g */
        public final /* synthetic */ int f56587g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function3<? super C42759h, ? super InterfaceC3048a, ? super Integer, Unit> function3, float f14, float f15, int i14) {
            super(2);
            this.f56584d = function3;
            this.f56585e = f14;
            this.f56586f = f15;
            this.f56587g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18420d1.m45845a(this.f56584d, this.f56585e, this.f56586f, interfaceC3048a, C53512x1.m167679a(this.f56587g | 1));
        }
    }

    /* compiled from: EGDSViewHeading.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.d1$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56588d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f56589e;

        /* renamed from: f */
        public final /* synthetic */ String f56590f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC62272a f56591g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC62273b f56592h;

        /* renamed from: i */
        public final /* synthetic */ EnumC27031b f56593i;

        /* renamed from: j */
        public final /* synthetic */ float f56594j;

        /* renamed from: k */
        public final /* synthetic */ Function3<C42759h, InterfaceC3048a, Integer, Unit> f56595k;

        /* renamed from: l */
        public final /* synthetic */ int f56596l;

        /* renamed from: m */
        public final /* synthetic */ int f56597m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(String str, Modifier modifier, String str2, AbstractC62272a abstractC62272a, AbstractC62273b abstractC62273b, EnumC27031b enumC27031b, float f14, Function3<? super C42759h, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15) {
            super(2);
            this.f56588d = str;
            this.f56589e = modifier;
            this.f56590f = str2;
            this.f56591g = abstractC62272a;
            this.f56592h = abstractC62273b;
            this.f56593i = enumC27031b;
            this.f56594j = f14;
            this.f56595k = function3;
            this.f56596l = i14;
            this.f56597m = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18420d1.m45846b(this.f56588d, this.f56589e, this.f56590f, this.f56591g, this.f56592h, this.f56593i, this.f56594j, this.f56595k, interfaceC3048a, C53512x1.m167679a(this.f56596l | 1), this.f56597m);
        }
    }

    /* compiled from: EGDSViewHeading.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.d1$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56598d;

        /* renamed from: e */
        public final /* synthetic */ EnumC77521d f56599e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f56600f;

        /* renamed from: g */
        public final /* synthetic */ String f56601g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC62272a f56602h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC62273b f56603i;

        /* renamed from: j */
        public final /* synthetic */ float f56604j;

        /* renamed from: k */
        public final /* synthetic */ Function3<C42759h, InterfaceC3048a, Integer, Unit> f56605k;

        /* renamed from: l */
        public final /* synthetic */ int f56606l;

        /* renamed from: m */
        public final /* synthetic */ int f56607m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(String str, EnumC77521d enumC77521d, Modifier modifier, String str2, AbstractC62272a abstractC62272a, AbstractC62273b abstractC62273b, float f14, Function3<? super C42759h, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15) {
            super(2);
            this.f56598d = str;
            this.f56599e = enumC77521d;
            this.f56600f = modifier;
            this.f56601g = str2;
            this.f56602h = abstractC62272a;
            this.f56603i = abstractC62273b;
            this.f56604j = f14;
            this.f56605k = function3;
            this.f56606l = i14;
            this.f56607m = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18420d1.m45847c(this.f56598d, this.f56599e, this.f56600f, this.f56601g, this.f56602h, this.f56603i, this.f56604j, this.f56605k, interfaceC3048a, C53512x1.m167679a(this.f56606l | 1), this.f56607m);
        }
    }

    /* compiled from: EGDSViewHeading.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.d1$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56608d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f56609e;

        /* renamed from: f */
        public final /* synthetic */ int f56610f;

        /* renamed from: g */
        public final /* synthetic */ int f56611g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, Modifier modifier, int i14, int i15) {
            super(2);
            this.f56608d = str;
            this.f56609e = modifier;
            this.f56610f = i14;
            this.f56611g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18420d1.m45848d(this.f56608d, this.f56609e, interfaceC3048a, C53512x1.m167679a(this.f56610f | 1), this.f56611g);
        }
    }

    /* compiled from: EGDSViewHeading.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.d1$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2035o1 f56612d;

        /* renamed from: e */
        public final /* synthetic */ String f56613e;

        /* renamed from: f */
        public final /* synthetic */ String f56614f;

        /* renamed from: g */
        public final /* synthetic */ int f56615g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC2035o1 interfaceC2035o1, String str, String str2, int i14) {
            super(2);
            this.f56612d = interfaceC2035o1;
            this.f56613e = str;
            this.f56614f = str2;
            this.f56615g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C18420d1.m45849e(this.f56612d, this.f56613e, this.f56614f, interfaceC3048a, C53512x1.m167679a(this.f56615g | 1));
        }
    }

    /* compiled from: EGDSViewHeading.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.d1$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC62273b f56616d;

        /* renamed from: e */
        public final /* synthetic */ int f56617e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(AbstractC62273b abstractC62273b, int i14) {
            super(2);
            this.f56616d = abstractC62273b;
            this.f56617e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18420d1.m45850f(this.f56616d, interfaceC3048a, C53512x1.m167679a(this.f56617e | 1));
        }
    }

    /* compiled from: EGDSViewHeading.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/o1;", "", "invoke", "(Landroidx/compose/foundation/layout/o1;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.d1$g */
    public static final class g extends Lambda implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56618d;

        /* renamed from: e */
        public final /* synthetic */ String f56619e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC62272a f56620f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, String str2, AbstractC62272a abstractC62272a) {
            super(3);
            this.f56618d = str;
            this.f56619e = str2;
            this.f56620f = abstractC62272a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2035o1 ViewHeadingContentContainer, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(ViewHeadingContentContainer, "$this$ViewHeadingContentContainer");
            if ((i14 & 14) == 0) {
                i14 |= interfaceC3048a.mo12268t(ViewHeadingContentContainer) ? 4 : 2;
            }
            if ((i14 & 91) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1524739762, i14, -1, "com.expediagroup.egds.components.core.composables.ViewHeadingContainer.<anonymous>.<anonymous> (EGDSViewHeading.kt:144)");
            }
            C18420d1.m45849e(ViewHeadingContentContainer, this.f56618d, this.f56619e, interfaceC3048a, i14 & 14);
            this.f56620f.mo194013a(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSViewHeading.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.d1$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f56621d;

        /* renamed from: e */
        public final /* synthetic */ String f56622e;

        /* renamed from: f */
        public final /* synthetic */ String f56623f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC62272a f56624g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC62273b f56625h;

        /* renamed from: i */
        public final /* synthetic */ Function3<C42759h, InterfaceC3048a, Integer, Unit> f56626i;

        /* renamed from: j */
        public final /* synthetic */ float f56627j;

        /* renamed from: k */
        public final /* synthetic */ Modifier f56628k;

        /* renamed from: l */
        public final /* synthetic */ int f56629l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(float f14, String str, String str2, AbstractC62272a abstractC62272a, AbstractC62273b abstractC62273b, Function3<? super C42759h, ? super InterfaceC3048a, ? super Integer, Unit> function3, float f15, Modifier modifier, int i14) {
            super(2);
            this.f56621d = f14;
            this.f56622e = str;
            this.f56623f = str2;
            this.f56624g = abstractC62272a;
            this.f56625h = abstractC62273b;
            this.f56626i = function3;
            this.f56627j = f15;
            this.f56628k = modifier;
            this.f56629l = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18420d1.m45851g(this.f56621d, this.f56622e, this.f56623f, this.f56624g, this.f56625h, this.f56626i, this.f56627j, this.f56628k, interfaceC3048a, C53512x1.m167679a(this.f56629l | 1));
        }
    }

    /* compiled from: EGDSViewHeading.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.d1$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f56630d;

        /* renamed from: e */
        public final /* synthetic */ Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f56631e;

        /* renamed from: f */
        public final /* synthetic */ int f56632f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(float f14, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14) {
            super(2);
            this.f56630d = f14;
            this.f56631e = function3;
            this.f56632f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18420d1.m45852h(this.f56630d, this.f56631e, interfaceC3048a, C53512x1.m167679a(this.f56632f | 1));
        }
    }

    /* renamed from: a */
    public static final void m45845a(Function3<? super C42759h, ? super InterfaceC3048a, ? super Integer, Unit> function3, float f14, float f15, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1535849277);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function3) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f15) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1535849277, i15, -1, "com.expediagroup.egds.components.core.composables.AdditionalContent (EGDSViewHeading.kt:180)");
            }
            if (function3 != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                C2049t1.m7612a(C2043r1.m7574i(companion, f14), interfaceC3048aMo12172C, 0);
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "EGDSViewHeadingAdditionalContent");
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
                function3.invoke(C42759h.m134760k(f15), interfaceC3048aMo12172C, Integer.valueOf(((i15 << 3) & 112) | ((i15 >> 6) & 14)));
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(function3, f14, f15, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011e  */
    @kotlin.Deprecated
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45846b(@org.jetbrains.annotations.NotNull java.lang.String r22, androidx.compose.p019ui.Modifier r23, java.lang.String r24, qd3.AbstractC62272a r25, qd3.AbstractC62273b r26, fd3.EnumC27031b r27, float r28, kotlin.jvm.functions.Function3<? super p396l2.C42759h, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18420d1.m45846b(java.lang.String, androidx.compose.ui.Modifier, java.lang.String, qd3.a, qd3.b, fd3.b, float, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0127  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45847c(@org.jetbrains.annotations.NotNull java.lang.String r22, @org.jetbrains.annotations.NotNull va3.EnumC77521d r23, androidx.compose.p019ui.Modifier r24, java.lang.String r25, qd3.AbstractC62272a r26, qd3.AbstractC62273b r27, float r28, kotlin.jvm.functions.Function3<? super p396l2.C42759h, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18420d1.m45847c(java.lang.String, va3.d, androidx.compose.ui.Modifier, java.lang.String, qd3.a, qd3.b, float, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45848d(java.lang.String r19, androidx.compose.p019ui.Modifier r20, androidx.compose.runtime.InterfaceC3048a r21, int r22, int r23) {
        /*
            r0 = r19
            r9 = r22
            r10 = r23
            r1 = 1708496825(0x65d597b9, float:1.2608286E23)
            r2 = r21
            androidx.compose.runtime.a r6 = r2.mo12172C(r1)
            r2 = r10 & 1
            if (r2 == 0) goto L16
            r2 = r9 | 6
            goto L26
        L16:
            r2 = r9 & 14
            if (r2 != 0) goto L25
            boolean r2 = r6.mo12268t(r0)
            if (r2 == 0) goto L22
            r2 = 4
            goto L23
        L22:
            r2 = 2
        L23:
            r2 = r2 | r9
            goto L26
        L25:
            r2 = r9
        L26:
            r3 = r10 & 2
            if (r3 == 0) goto L2f
            r2 = r2 | 48
        L2c:
            r4 = r20
            goto L41
        L2f:
            r4 = r9 & 112(0x70, float:1.57E-43)
            if (r4 != 0) goto L2c
            r4 = r20
            boolean r5 = r6.mo12268t(r4)
            if (r5 == 0) goto L3e
            r5 = 32
            goto L40
        L3e:
            r5 = 16
        L40:
            r2 = r2 | r5
        L41:
            r5 = r2 & 91
            r7 = 18
            if (r5 != r7) goto L53
            boolean r5 = r6.mo12229d()
            if (r5 != 0) goto L4e
            goto L53
        L4e:
            r6.mo12256p()
            r11 = r4
            goto L8f
        L53:
            if (r3 == 0) goto L59
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.p019ui.Modifier.INSTANCE
            r11 = r3
            goto L5a
        L59:
            r11 = r4
        L5a:
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto L66
            r3 = -1
            java.lang.String r4 = "com.expediagroup.egds.components.core.composables.EGDSViewHeadingSubText (EGDSViewHeading.kt:155)"
            androidx.compose.runtime.C3049b.m12472S(r1, r2, r3, r4)
        L66:
            java.lang.String r1 = "EGDSViewHeadingSubheading"
            androidx.compose.ui.Modifier r1 = androidx.compose.p019ui.platform.C3519q2.m15206a(r11, r1)
            md3.a$c r12 = new md3.a$c
            r17 = 15
            r18 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r12.<init>(r13, r14, r15, r16, r17, r18)
            r7 = r2 & 14
            r8 = 56
            r3 = 0
            r4 = 0
            r5 = 0
            r2 = r1
            r1 = r12
            com.expediagroup.egds.components.core.composables.C18465v0.m46468a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto L8f
            androidx.compose.runtime.C3049b.m12471R()
        L8f:
            n0.i2 r1 = r6.mo12181F()
            if (r1 == 0) goto L9d
            com.expediagroup.egds.components.core.composables.d1$d r2 = new com.expediagroup.egds.components.core.composables.d1$d
            r2.<init>(r0, r11, r9, r10)
            r1.mo12535a(r2)
        L9d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18420d1.m45848d(java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final void m45849e(InterfaceC2035o1 interfaceC2035o1, String str, String str2, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC2035o1 interfaceC2035o12;
        String str3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1468670897);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2035o1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC2035o12 = interfaceC2035o1;
            str3 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1468670897, i16, -1, "com.expediagroup.egds.components.core.composables.HeadingContent (EGDSViewHeading.kt:207)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(interfaceC2035o1, companion, 1.0f, false, 2, null);
            interfaceC2035o12 = interfaceC2035o1;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            str3 = str;
            C18400a1.m45686b(str3, AbstractC52077e.f.f208203b, C3519q2.m15206a(companion, "EGDSViewHeadingHeading"), null, true, null, null, 0, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 25008, 232);
            interfaceC3048aMo12172C.mo12271u(-1001274924);
            if (str2 != null) {
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48176I5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                m45848d(str2, null, interfaceC3048aMo12172C, 0, 2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(interfaceC2035o12, str3, str2, i14));
        }
    }

    /* renamed from: f */
    public static final void m45850f(AbstractC62273b abstractC62273b, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1175763224);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(abstractC62273b) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1175763224, i15, -1, "com.expediagroup.egds.components.core.composables.ToolbarPadding (EGDSViewHeading.kt:164)");
            }
            if (!Intrinsics.m123810e(abstractC62273b, AbstractC62273b.b.f247952b)) {
                C2049t1.m7612a(C3519q2.m15206a(C2043r1.m7573h(C2043r1.m7574i(Modifier.INSTANCE, abstractC62273b.mo194024a(interfaceC3048aMo12172C, i15 & 14)), 0.0f, 1, null), "EGDSViewHeadingTopPadding"), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(abstractC62273b, i14));
        }
    }

    /* renamed from: g */
    public static final void m45851g(float f14, String str, String str2, AbstractC62272a abstractC62272a, AbstractC62273b abstractC62273b, Function3<? super C42759h, ? super InterfaceC3048a, ? super Integer, Unit> function3, float f15, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1169317913);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12277w(f14) ? 4 : 2) | i14;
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
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC62272a) ? 2048 : 1024;
        }
        if ((57344 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC62273b) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((458752 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 131072 : 65536;
        }
        if ((3670016 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f15) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((29360128 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 8388608 : 4194304;
        }
        if ((23967451 & i15) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1169317913, i15, -1, "com.expediagroup.egds.components.core.composables.ViewHeadingContainer (EGDSViewHeading.kt:137)");
            }
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            m45850f(abstractC62273b, interfaceC3048aMo12172C, (i15 >> 12) & 14);
            m45852h(f14, C76975c.m241308e(1524739762, true, new g(str, str2, abstractC62272a), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 & 14) | 48);
            m45845a(function3, f15, f14, interfaceC3048aMo12172C, ((i15 >> 15) & WebSocketProtocol.PAYLOAD_SHORT) | ((i15 << 6) & 896));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new h(f14, str, str2, abstractC62272a, abstractC62273b, function3, f15, modifier, i14));
        }
    }

    /* renamed from: h */
    public static final void m45852h(float f14, Function3<? super InterfaceC2035o1, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(289130856);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12277w(f14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(289130856, i15, -1, "com.expediagroup.egds.components.core.composables.ViewHeadingContentContainer (EGDSViewHeading.kt:194)");
            }
            InterfaceC3070c.c cVarM12809l = InterfaceC3070c.INSTANCE.m12809l();
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48240Q5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, f14, 0.0f, 2, null);
            int i16 = ((i15 << 6) & 7168) | 384;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, cVarM12809l, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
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
            function3.invoke(C2038p1.f10238a, interfaceC3048aMo12172C, Integer.valueOf(((i16 >> 6) & 112) | 6));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new i(f14, function3, i14));
        }
    }
}
