package com.expediagroup.egds.components.core.composables;

import android.content.Context;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.FocusableKt;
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
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb3.C7835a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.google.accompanist.flowlayout.FlowKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import jb3.C36377f;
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
import lb3.C43392a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p307i2.C33519j;
import p307i2.C33520k;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import tc3.EnumC72099c;
import wb3.AbstractC79138a;
import wb3.AbstractC79142e;
import wb3.EGDSBannerLink;
import wb3.EnumC79139b;
import wb3.EnumC79141d;

/* compiled from: EGDSBanner.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a]\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a@\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u0014H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001aC\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\tH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a5\u0010\u001d\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a9\u0010\u001f\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a5\u0010!\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b!\u0010\u001e\u001a?\u0010#\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\"\u001a\u00020\u0012H\u0003¢\u0006\u0004\b#\u0010$\u001a5\u0010&\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010%\u001a\u00020\u0012H\u0003¢\u0006\u0004\b&\u0010'\u001a)\u0010(\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\"\u001a\u00020\u0012H\u0003¢\u0006\u0004\b(\u0010)\u001a*\u0010.\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u00102\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+H\u0003ø\u0001\u0000¢\u0006\u0004\b.\u0010/\u001a*\u00100\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u00102\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+H\u0003ø\u0001\u0000¢\u0006\u0004\b0\u0010/\u001a\"\u00102\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u0010H\u0003ø\u0001\u0000¢\u0006\u0004\b2\u00103\u001a\"\u00105\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u0010H\u0003ø\u0001\u0000¢\u0006\u0004\b5\u00106\u001a\"\u00108\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u00107\u001a\u00020\u0010H\u0003ø\u0001\u0000¢\u0006\u0004\b8\u00106\u001a8\u0010=\u001a\u00020\r2\u0006\u00109\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00102\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\r0\u00142\u0006\u0010<\u001a\u00020;H\u0003ø\u0001\u0000¢\u0006\u0004\b=\u0010>\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006?"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lwb3/e;", "type", "", "heading", "description", "", IconElement.JSON_PROPERTY_ICON, "Lwb3/a;", "action", "Lwb3/d;", "theme", "", "j", "(Landroidx/compose/ui/Modifier;Lwb3/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lwb3/a;Lwb3/d;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/graphics/Color;", "backgroundColor", "", "hasNoHeading", "Lkotlin/Function0;", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;JLwb3/e;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Lwb3/b;", "layout", "bannerAction", "o", "(Lwb3/b;Lwb3/d;Ljava/lang/String;Ljava/lang/String;Lwb3/a;Landroidx/compose/runtime/a;II)V", "k", "(Ljava/lang/String;Ljava/lang/String;Lwb3/a;Lwb3/d;Landroidx/compose/runtime/a;I)V", "n", "(Lwb3/a;Lwb3/d;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "m", "isFullWidth", "l", "(Ljava/lang/String;Ljava/lang/String;Lwb3/a;Lwb3/d;ZLandroidx/compose/runtime/a;II)V", "stackedMessaging", "i", "(Ljava/lang/String;Ljava/lang/String;Lwb3/d;ZLandroidx/compose/runtime/a;II)V", PhoneLaunchActivity.TAG, "(Lwb3/a;Lwb3/d;ZLandroidx/compose/runtime/a;II)V", OTUXParamsKeys.OT_UX_LINK_COLOR, "Lwb3/c;", "firstLink", "secondLink", "g", "(JLwb3/c;Lwb3/c;Landroidx/compose/runtime/a;I)V", "e", OTUXParamsKeys.OT_UX_ICON_COLOR, "d", "(IJLandroidx/compose/runtime/a;I)V", "headingColor", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;JLandroidx/compose/runtime/a;I)V", "descriptionColor", "b", "linkText", "onClick", "Ltc3/c;", "role", "h", "(Ljava/lang/String;JLkotlin/jvm/functions/Function0;Ltc3/c;Landroidx/compose/runtime/a;I)V", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.h */
/* loaded from: classes7.dex */
public final class C18432h {

    /* compiled from: EGDSBanner.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.h$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f56859d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z14) {
            super(1);
            this.f56859d = z14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            if (this.f56859d) {
                return;
            }
            C77035t.m241667v(semantics);
        }
    }

    /* compiled from: EGDSBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.h$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f56860d;

        /* renamed from: e */
        public final /* synthetic */ long f56861e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC79142e f56862f;

        /* renamed from: g */
        public final /* synthetic */ boolean f56863g;

        /* renamed from: h */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f56864h;

        /* renamed from: i */
        public final /* synthetic */ int f56865i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, long j14, AbstractC79142e abstractC79142e, boolean z14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14) {
            super(2);
            this.f56860d = modifier;
            this.f56861e = j14;
            this.f56862f = abstractC79142e;
            this.f56863g = z14;
            this.f56864h = function2;
            this.f56865i = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18432h.m45938a(this.f56860d, this.f56861e, this.f56862f, this.f56863g, this.f56864h, interfaceC3048a, C53512x1.m167679a(this.f56865i | 1));
        }
    }

    /* compiled from: EGDSBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.h$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56866d;

        /* renamed from: e */
        public final /* synthetic */ long f56867e;

        /* renamed from: f */
        public final /* synthetic */ int f56868f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, long j14, int i14) {
            super(2);
            this.f56866d = str;
            this.f56867e = j14;
            this.f56868f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18432h.m45939b(this.f56866d, this.f56867e, interfaceC3048a, C53512x1.m167679a(this.f56868f | 1));
        }
    }

    /* compiled from: EGDSBanner.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.h$d */
    public static final class d extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final d f56869d = new d();

        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241667v(semantics);
        }
    }

    /* compiled from: EGDSBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.h$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56870d;

        /* renamed from: e */
        public final /* synthetic */ long f56871e;

        /* renamed from: f */
        public final /* synthetic */ int f56872f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, long j14, int i14) {
            super(2);
            this.f56870d = str;
            this.f56871e = j14;
            this.f56872f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18432h.m45940c(this.f56870d, this.f56871e, interfaceC3048a, C53512x1.m167679a(this.f56872f | 1));
        }
    }

    /* compiled from: EGDSBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.h$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f56873d;

        /* renamed from: e */
        public final /* synthetic */ long f56874e;

        /* renamed from: f */
        public final /* synthetic */ int f56875f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i14, long j14, int i15) {
            super(2);
            this.f56873d = i14;
            this.f56874e = j14;
            this.f56875f = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18432h.m45941d(this.f56873d, this.f56874e, interfaceC3048a, C53512x1.m167679a(this.f56875f | 1));
        }
    }

    /* compiled from: EGDSBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.h$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f56876d;

        /* renamed from: e */
        public final /* synthetic */ EGDSBannerLink f56877e;

        /* renamed from: f */
        public final /* synthetic */ EGDSBannerLink f56878f;

        /* renamed from: g */
        public final /* synthetic */ int f56879g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(long j14, EGDSBannerLink eGDSBannerLink, EGDSBannerLink eGDSBannerLink2, int i14) {
            super(2);
            this.f56876d = j14;
            this.f56877e = eGDSBannerLink;
            this.f56878f = eGDSBannerLink2;
            this.f56879g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18432h.m45942e(this.f56876d, this.f56877e, this.f56878f, interfaceC3048a, C53512x1.m167679a(this.f56879g | 1));
        }
    }

    /* compiled from: EGDSBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.h$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC79138a f56880d;

        /* renamed from: e */
        public final /* synthetic */ EnumC79141d f56881e;

        /* renamed from: f */
        public final /* synthetic */ boolean f56882f;

        /* renamed from: g */
        public final /* synthetic */ int f56883g;

        /* renamed from: h */
        public final /* synthetic */ int f56884h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(AbstractC79138a abstractC79138a, EnumC79141d enumC79141d, boolean z14, int i14, int i15) {
            super(2);
            this.f56880d = abstractC79138a;
            this.f56881e = enumC79141d;
            this.f56882f = z14;
            this.f56883g = i14;
            this.f56884h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18432h.m45943f(this.f56880d, this.f56881e, this.f56882f, interfaceC3048a, C53512x1.m167679a(this.f56883g | 1), this.f56884h);
        }
    }

    /* compiled from: EGDSBanner.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.h$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSBannerLink f56885d;

        /* renamed from: e */
        public final /* synthetic */ long f56886e;

        /* renamed from: f */
        public final /* synthetic */ EGDSBannerLink f56887f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(EGDSBannerLink eGDSBannerLink, long j14, EGDSBannerLink eGDSBannerLink2) {
            super(2);
            this.f56885d = eGDSBannerLink;
            this.f56886e = j14;
            this.f56887f = eGDSBannerLink2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2049195566, i14, -1, "com.expediagroup.egds.components.core.composables.BannerLinkRow.<anonymous> (EGDSBanner.kt:294)");
            }
            C18432h.m45945h(this.f56885d.getLinkText(), this.f56886e, this.f56885d.m249510b(), this.f56885d.getRole(), interfaceC3048a, 0);
            C2049t1.m7612a(C2043r1.m7557A(Modifier.INSTANCE, C18518c.f60317a.m48138E(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            C18432h.m45945h(this.f56887f.getLinkText(), this.f56886e, this.f56887f.m249510b(), this.f56887f.getRole(), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.h$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f56888d;

        /* renamed from: e */
        public final /* synthetic */ EGDSBannerLink f56889e;

        /* renamed from: f */
        public final /* synthetic */ EGDSBannerLink f56890f;

        /* renamed from: g */
        public final /* synthetic */ int f56891g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(long j14, EGDSBannerLink eGDSBannerLink, EGDSBannerLink eGDSBannerLink2, int i14) {
            super(2);
            this.f56888d = j14;
            this.f56889e = eGDSBannerLink;
            this.f56890f = eGDSBannerLink2;
            this.f56891g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18432h.m45944g(this.f56888d, this.f56889e, this.f56890f, interfaceC3048a, C53512x1.m167679a(this.f56891g | 1));
        }
    }

    /* compiled from: EGDSBanner.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.h$k */
    public static final class k extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC72099c f56892d;

        /* renamed from: e */
        public final /* synthetic */ String f56893e;

        /* renamed from: f */
        public final /* synthetic */ Context f56894f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(EnumC72099c enumC72099c, String str, Context context) {
            super(1);
            this.f56892d = enumC72099c;
            this.f56893e = str;
            this.f56894f = context;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            EnumC72099c enumC72099c = this.f56892d;
            if (enumC72099c == EnumC72099c.f289050d) {
                C77035t.m241632d0(semantics, C43392a.m136797a(enumC72099c, this.f56893e, this.f56894f, null));
            }
        }
    }

    /* compiled from: EGDSBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.h$l */
    public static final class l extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56895d;

        /* renamed from: e */
        public final /* synthetic */ long f56896e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f56897f;

        /* renamed from: g */
        public final /* synthetic */ EnumC72099c f56898g;

        /* renamed from: h */
        public final /* synthetic */ int f56899h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, long j14, Function0<Unit> function0, EnumC72099c enumC72099c, int i14) {
            super(2);
            this.f56895d = str;
            this.f56896e = j14;
            this.f56897f = function0;
            this.f56898g = enumC72099c;
            this.f56899h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18432h.m45945h(this.f56895d, this.f56896e, this.f56897f, this.f56898g, interfaceC3048a, C53512x1.m167679a(this.f56899h | 1));
        }
    }

    /* compiled from: EGDSBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.h$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56900d;

        /* renamed from: e */
        public final /* synthetic */ String f56901e;

        /* renamed from: f */
        public final /* synthetic */ EnumC79141d f56902f;

        /* renamed from: g */
        public final /* synthetic */ boolean f56903g;

        /* renamed from: h */
        public final /* synthetic */ int f56904h;

        /* renamed from: i */
        public final /* synthetic */ int f56905i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str, String str2, EnumC79141d enumC79141d, boolean z14, int i14, int i15) {
            super(2);
            this.f56900d = str;
            this.f56901e = str2;
            this.f56902f = enumC79141d;
            this.f56903g = z14;
            this.f56904h = i14;
            this.f56905i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18432h.m45946i(this.f56900d, this.f56901e, this.f56902f, this.f56903g, interfaceC3048a, C53512x1.m167679a(this.f56904h | 1), this.f56905i);
        }
    }

    /* compiled from: EGDSBanner.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.h$n */
    public static final class n extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Integer f56906d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC79142e f56907e;

        /* renamed from: f */
        public final /* synthetic */ EnumC79141d f56908f;

        /* renamed from: g */
        public final /* synthetic */ String f56909g;

        /* renamed from: h */
        public final /* synthetic */ String f56910h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC79138a f56911i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(Integer num, AbstractC79142e abstractC79142e, EnumC79141d enumC79141d, String str, String str2, AbstractC79138a abstractC79138a) {
            super(2);
            this.f56906d = num;
            this.f56907e = abstractC79142e;
            this.f56908f = enumC79141d;
            this.f56909g = str;
            this.f56910h = str2;
            this.f56911i = abstractC79138a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(717227462, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSBanner.<anonymous> (EGDSBanner.kt:60)");
            }
            Integer num = this.f56906d;
            interfaceC3048a.mo12271u(431982322);
            if (num != null) {
                C18432h.m45941d(this.f56906d.intValue(), this.f56908f.m249517p(interfaceC3048a, 0), interfaceC3048a, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            AbstractC79142e abstractC79142e = this.f56907e;
            if (abstractC79142e instanceof AbstractC79142e.b) {
                interfaceC3048a.mo12271u(506669322);
                C18432h.m45952o(((AbstractC79142e.b) this.f56907e).getLayout(), this.f56908f, this.f56909g, this.f56910h, this.f56911i, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            } else if (abstractC79142e instanceof AbstractC79142e.a) {
                interfaceC3048a.mo12271u(506983755);
                C18432h.m45948k(this.f56909g, this.f56910h, this.f56911i, this.f56908f, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(507075360);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.h$o */
    public static final class o extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f56912d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC79142e f56913e;

        /* renamed from: f */
        public final /* synthetic */ String f56914f;

        /* renamed from: g */
        public final /* synthetic */ String f56915g;

        /* renamed from: h */
        public final /* synthetic */ Integer f56916h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC79138a f56917i;

        /* renamed from: j */
        public final /* synthetic */ EnumC79141d f56918j;

        /* renamed from: k */
        public final /* synthetic */ int f56919k;

        /* renamed from: l */
        public final /* synthetic */ int f56920l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Modifier modifier, AbstractC79142e abstractC79142e, String str, String str2, Integer num, AbstractC79138a abstractC79138a, EnumC79141d enumC79141d, int i14, int i15) {
            super(2);
            this.f56912d = modifier;
            this.f56913e = abstractC79142e;
            this.f56914f = str;
            this.f56915g = str2;
            this.f56916h = num;
            this.f56917i = abstractC79138a;
            this.f56918j = enumC79141d;
            this.f56919k = i14;
            this.f56920l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18432h.m45947j(this.f56912d, this.f56913e, this.f56914f, this.f56915g, this.f56916h, this.f56917i, this.f56918j, interfaceC3048a, C53512x1.m167679a(this.f56919k | 1), this.f56920l);
        }
    }

    /* compiled from: EGDSBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.h$p */
    public static final class p extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56921d;

        /* renamed from: e */
        public final /* synthetic */ String f56922e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC79138a f56923f;

        /* renamed from: g */
        public final /* synthetic */ EnumC79141d f56924g;

        /* renamed from: h */
        public final /* synthetic */ int f56925h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(String str, String str2, AbstractC79138a abstractC79138a, EnumC79141d enumC79141d, int i14) {
            super(2);
            this.f56921d = str;
            this.f56922e = str2;
            this.f56923f = abstractC79138a;
            this.f56924g = enumC79141d;
            this.f56925h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18432h.m45948k(this.f56921d, this.f56922e, this.f56923f, this.f56924g, interfaceC3048a, C53512x1.m167679a(this.f56925h | 1));
        }
    }

    /* compiled from: EGDSBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.h$q */
    public static final class q extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56926d;

        /* renamed from: e */
        public final /* synthetic */ String f56927e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC79138a f56928f;

        /* renamed from: g */
        public final /* synthetic */ EnumC79141d f56929g;

        /* renamed from: h */
        public final /* synthetic */ boolean f56930h;

        /* renamed from: i */
        public final /* synthetic */ int f56931i;

        /* renamed from: j */
        public final /* synthetic */ int f56932j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(String str, String str2, AbstractC79138a abstractC79138a, EnumC79141d enumC79141d, boolean z14, int i14, int i15) {
            super(2);
            this.f56926d = str;
            this.f56927e = str2;
            this.f56928f = abstractC79138a;
            this.f56929g = enumC79141d;
            this.f56930h = z14;
            this.f56931i = i14;
            this.f56932j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18432h.m45949l(this.f56926d, this.f56927e, this.f56928f, this.f56929g, this.f56930h, interfaceC3048a, C53512x1.m167679a(this.f56931i | 1), this.f56932j);
        }
    }

    /* compiled from: EGDSBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.h$r */
    public static final class r extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f56933d;

        /* renamed from: e */
        public final /* synthetic */ String f56934e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC79138a f56935f;

        /* renamed from: g */
        public final /* synthetic */ EnumC79141d f56936g;

        /* renamed from: h */
        public final /* synthetic */ int f56937h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(String str, String str2, AbstractC79138a abstractC79138a, EnumC79141d enumC79141d, int i14) {
            super(2);
            this.f56933d = str;
            this.f56934e = str2;
            this.f56935f = abstractC79138a;
            this.f56936g = enumC79141d;
            this.f56937h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18432h.m45950m(this.f56933d, this.f56934e, this.f56935f, this.f56936g, interfaceC3048a, C53512x1.m167679a(this.f56937h | 1));
        }
    }

    /* compiled from: EGDSBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.h$s */
    public static final class s extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC79138a f56938d;

        /* renamed from: e */
        public final /* synthetic */ EnumC79141d f56939e;

        /* renamed from: f */
        public final /* synthetic */ String f56940f;

        /* renamed from: g */
        public final /* synthetic */ String f56941g;

        /* renamed from: h */
        public final /* synthetic */ int f56942h;

        /* renamed from: i */
        public final /* synthetic */ int f56943i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(AbstractC79138a abstractC79138a, EnumC79141d enumC79141d, String str, String str2, int i14, int i15) {
            super(2);
            this.f56938d = abstractC79138a;
            this.f56939e = enumC79141d;
            this.f56940f = str;
            this.f56941g = str2;
            this.f56942h = i14;
            this.f56943i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18432h.m45951n(this.f56938d, this.f56939e, this.f56940f, this.f56941g, interfaceC3048a, C53512x1.m167679a(this.f56942h | 1), this.f56943i);
        }
    }

    /* compiled from: EGDSBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.h$t */
    public static final class t extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC79139b f56944d;

        /* renamed from: e */
        public final /* synthetic */ EnumC79141d f56945e;

        /* renamed from: f */
        public final /* synthetic */ String f56946f;

        /* renamed from: g */
        public final /* synthetic */ String f56947g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC79138a f56948h;

        /* renamed from: i */
        public final /* synthetic */ int f56949i;

        /* renamed from: j */
        public final /* synthetic */ int f56950j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(EnumC79139b enumC79139b, EnumC79141d enumC79141d, String str, String str2, AbstractC79138a abstractC79138a, int i14, int i15) {
            super(2);
            this.f56944d = enumC79139b;
            this.f56945e = enumC79141d;
            this.f56946f = str;
            this.f56947g = str2;
            this.f56948h = abstractC79138a;
            this.f56949i = i14;
            this.f56950j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18432h.m45952o(this.f56944d, this.f56945e, this.f56946f, this.f56947g, this.f56948h, interfaceC3048a, C53512x1.m167679a(this.f56949i | 1), this.f56950j);
        }
    }

    /* renamed from: a */
    public static final void m45938a(Modifier modifier, long j14, AbstractC79142e abstractC79142e, boolean z14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1744497327);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC79142e) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((57344 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((46811 & i15) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1744497327, i15, -1, "com.expediagroup.egds.components.core.composables.BannerContainer (EGDSBanner.kt:86)");
            }
            boolean z15 = abstractC79142e instanceof AbstractC79142e.a;
            interfaceC3048aMo12172C.mo12271u(1191377319);
            float fM134762p = z15 ? C42759h.m134762p(0) : C18518c.f60317a.m48511z(interfaceC3048aMo12172C, C18518c.f60318b);
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier modifierM6777c = C1882e.m6777c(C3519q2.m15206a(modifier, "EGDSBanner"), j14, C2329e.m8720d(fM134762p));
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7573h = C2043r1.m7573h(C2043r1.m7559C(C1998d1.m7348k(modifierM6777c, c18518c.m48170I(interfaceC3048aMo12172C, i16)), 0.0f, c18518c.m48106A(interfaceC3048aMo12172C, i16), 1, null), 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(1191393776);
            boolean z16 = (i15 & 7168) == 2048;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(z14);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM6657c = FocusableKt.m6657c(C77028m.m241497e(modifierM7573h, true, (Function1) objMo12199O), true, null, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6657c);
            InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            function2.invoke(interfaceC3048aMo12172C, Integer.valueOf((i15 >> 12) & 14));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(modifier, j14, abstractC79142e, z14, function2, i14));
        }
    }

    /* renamed from: b */
    public static final void m45939b(String str, long j14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1505695476);
        if ((i14 & 14) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1505695476, i15, -1, "com.expediagroup.egds.components.core.composables.BannerDescriptionText (EGDSBanner.kt:366)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, C3519q2.m15206a(C2043r1.m7559C(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48178J(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), "bannerDescription"), j14, 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99530f()), 0L, 0, false, 0, 0, null, C7835a.m32277c(C72522f.f292892a.m228502j(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0), interfaceC3048a2, (i15 & 14) | ((i15 << 3) & 896), 0, 65016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(str, j14, i14));
        }
    }

    /* renamed from: c */
    public static final void m45940c(String str, long j14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1892214482);
        if ((i14 & 14) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1892214482, i15, -1, "com.expediagroup.egds.components.core.composables.BannerHeadingText (EGDSBanner.kt:352)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, C77028m.m241498f(C3519q2.m15206a(C2043r1.m7559C(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48178J(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), "bannerHeading"), false, d.f56869d, 1, null), j14, 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99530f()), 0L, 0, false, 0, 0, null, C7835a.m32277c(C72522f.f292892a.m228504k(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0), interfaceC3048a2, (i15 & 14) | ((i15 << 3) & 896), 0, 65016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(str, j14, i14));
        }
    }

    /* renamed from: d */
    public static final void m45941d(int i14, long j14, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1908979676);
        if ((i15 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12286z(j14) ? 32 : 16;
        }
        if ((i16 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1908979676, i16, -1, "com.expediagroup.egds.components.core.composables.BannerIcon (EGDSBanner.kt:334)");
            }
            InterfaceC3070c interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7557A = C2043r1.m7557A(C2043r1.m7574i(C1998d1.m7352o(companion, 0.0f, 0.0f, c18518c.m48130D(interfaceC3048aMo12172C, i17), 0.0f, 11, null), c18518c.m48114B(interfaceC3048aMo12172C, i17)), c18518c.m48122C(interfaceC3048aMo12172C, i17));
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7557A);
            InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C2801r1.m11139a(C36377f.m108772c(i14, interfaceC3048aMo12172C, i16 & 14), null, C3519q2.m15206a(companion, "bannerIcon"), j14, interfaceC3048aMo12172C, ((i16 << 6) & 7168) | 440, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(i14, j14, i15));
        }
    }

    /* renamed from: e */
    public static final void m45942e(long j14, EGDSBannerLink eGDSBannerLink, EGDSBannerLink eGDSBannerLink2, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1591087192);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1591087192, i14, -1, "com.expediagroup.egds.components.core.composables.BannerLinkColumn (EGDSBanner.kt:315)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
        InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, aVar.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
        C2044s c2044s = C2044s.f10280a;
        int i15 = (i14 << 3) & 112;
        m45945h(eGDSBannerLink.getLinkText(), j14, eGDSBannerLink.m249510b(), eGDSBannerLink.getRole(), interfaceC3048aMo12172C, i15);
        C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48146F(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
        m45945h(eGDSBannerLink2.getLinkText(), j14, eGDSBannerLink2.m249510b(), eGDSBannerLink2.getRole(), interfaceC3048aMo12172C, i15);
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new g(j14, eGDSBannerLink, eGDSBannerLink2, i14));
        }
    }

    /* renamed from: f */
    public static final void m45943f(AbstractC79138a abstractC79138a, EnumC79141d enumC79141d, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(338061213);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(abstractC79138a) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(enumC79141d) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i16 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                z14 = false;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(338061213, i16, -1, "com.expediagroup.egds.components.core.composables.BannerLinkContainer (EGDSBanner.kt:249)");
            }
            long jM249518q = enumC79141d.m249518q(interfaceC3048aMo12172C, (i16 >> 3) & 14);
            if (abstractC79138a instanceof AbstractC79138a.Link) {
                interfaceC3048aMo12172C.mo12271u(-55277225);
                AbstractC79138a.Link link = (AbstractC79138a.Link) abstractC79138a;
                m45945h(link.getLink().getLinkText(), jM249518q, link.getLink().m249510b(), link.getLink().getRole(), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC79138a instanceof AbstractC79138a.HorizontalLinks) {
                interfaceC3048aMo12172C.mo12271u(-54986259);
                AbstractC79138a.HorizontalLinks horizontalLinks = (AbstractC79138a.HorizontalLinks) abstractC79138a;
                m45944g(jM249518q, horizontalLinks.getLeading(), horizontalLinks.getTrailing(), interfaceC3048aMo12172C, 576);
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC79138a instanceof AbstractC79138a.StackedLinks) {
                interfaceC3048aMo12172C.mo12271u(-54741545);
                if (z14) {
                    interfaceC3048aMo12172C.mo12271u(-54718853);
                    AbstractC79138a.StackedLinks stackedLinks = (AbstractC79138a.StackedLinks) abstractC79138a;
                    m45944g(jM249518q, stackedLinks.getTop(), stackedLinks.getBottom(), interfaceC3048aMo12172C, 576);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-54504488);
                    AbstractC79138a.StackedLinks stackedLinks2 = (AbstractC79138a.StackedLinks) abstractC79138a;
                    m45942e(jM249518q, stackedLinks2.getTop(), stackedLinks2.getBottom(), interfaceC3048aMo12172C, 576);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-54283923);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        boolean z15 = z14;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new h(abstractC79138a, enumC79141d, z15, i14, i15));
        }
    }

    /* renamed from: g */
    public static final void m45944g(long j14, EGDSBannerLink eGDSBannerLink, EGDSBannerLink eGDSBannerLink2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1346698956);
        if (C3049b.m12463J()) {
            i15 = i14;
            C3049b.m12472S(-1346698956, i15, -1, "com.expediagroup.egds.components.core.composables.BannerLinkRow (EGDSBanner.kt:292)");
        } else {
            i15 = i14;
        }
        FlowKt.m49506c(null, null, null, 0.0f, null, 0.0f, null, C76975c.m241308e(2049195566, true, new i(eGDSBannerLink, j14, eGDSBannerLink2), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 12582912, 127);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new j(j14, eGDSBannerLink, eGDSBannerLink2, i15));
        }
    }

    /* renamed from: h */
    public static final void m45945h(String str, long j14, Function0<Unit> function0, EnumC72099c enumC72099c, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1331276795);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC72099c) ? 2048 : 1024;
        }
        if ((i15 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1331276795, i15, -1, "com.expediagroup.egds.components.core.composables.BannerLinkText (EGDSBanner.kt:379)");
            }
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            Modifier.Companion companion = Modifier.INSTANCE;
            C77024i c77024iM241438h = enumC72099c == EnumC72099c.f289050d ? null : C77024i.m241438h(C77024i.INSTANCE.m241445a());
            interfaceC3048aMo12172C.mo12271u(1167480384);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C0015k.m16a();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C2258n.m8469b(companion, (InterfaceC0016l) objMo12199O, null, false, null, c77024iM241438h, function0, 12, null), "bannerLink");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, C77028m.m241498f(companion, false, new k(enumC72099c, str, context), 1, null), j14, 0L, null, null, null, 0L, C33520k.INSTANCE.m99541d(), C33519j.m99518h(C33519j.INSTANCE.m99530f()), 0L, 0, false, 0, 0, null, C7835a.m32277c(C72522f.f292892a.m228506l(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0), interfaceC3048a2, 100663296 | (i15 & 14) | ((i15 << 3) & 896), 0, 64760);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new l(str, j14, function0, enumC72099c, i14));
        }
    }

    /* renamed from: i */
    public static final void m45946i(String str, String str2, EnumC79141d enumC79141d, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        Modifier modifierM7557A;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-825172323);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(enumC79141d) ? 256 : 128;
        }
        int i17 = i15 & 8;
        if (i17 != 0) {
            i16 |= 3072;
        } else if ((i14 & 7168) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i16 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                z14 = true;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-825172323, i16, -1, "com.expediagroup.egds.components.core.composables.BannerMessaging (EGDSBanner.kt:224)");
            }
            interfaceC3048aMo12172C.mo12271u(115225421);
            if (str != null) {
                m45940c(str, enumC79141d.m249516m(interfaceC3048aMo12172C, (i16 >> 6) & 14), interfaceC3048aMo12172C, i16 & 14);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (str2 != null) {
                interfaceC3048aMo12172C.mo12271u(115229596);
                if (str != null) {
                    if (z14) {
                        interfaceC3048aMo12172C.mo12271u(-1831929167);
                        modifierM7557A = C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48162H(interfaceC3048aMo12172C, C18518c.f60318b));
                        interfaceC3048aMo12172C.mo12262r();
                    } else {
                        interfaceC3048aMo12172C.mo12271u(-1831828045);
                        modifierM7557A = C2043r1.m7557A(Modifier.INSTANCE, C18518c.f60317a.m48154G(interfaceC3048aMo12172C, C18518c.f60318b));
                        interfaceC3048aMo12172C.mo12262r();
                    }
                    C2049t1.m7612a(modifierM7557A, interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                m45939b(str2, enumC79141d.m249515l(interfaceC3048aMo12172C, (i16 >> 6) & 14), interfaceC3048aMo12172C, (i16 >> 3) & 14);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        boolean z15 = z14;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new m(str, str2, enumC79141d, z15, i14, i15));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0116  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45947j(androidx.compose.p019ui.Modifier r18, wb3.AbstractC79142e r19, java.lang.String r20, java.lang.String r21, java.lang.Integer r22, wb3.AbstractC79138a r23, wb3.EnumC79141d r24, androidx.compose.runtime.InterfaceC3048a r25, int r26, int r27) {
        /*
            Method dump skipped, instructions count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18432h.m45947j(androidx.compose.ui.Modifier, wb3.e, java.lang.String, java.lang.String, java.lang.Integer, wb3.a, wb3.d, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final void m45948k(String str, String str2, AbstractC79138a abstractC79138a, EnumC79141d enumC79141d, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        String str3;
        String str4;
        AbstractC79138a abstractC79138a2;
        EnumC79141d enumC79141d2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-561448642);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC79138a) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC79141d) ? 2048 : 1024;
        }
        if ((i15 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str3 = str;
            str4 = str2;
            abstractC79138a2 = abstractC79138a;
            enumC79141d2 = enumC79141d;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-561448642, i15, -1, "com.expediagroup.egds.components.core.composables.FullWidthContent (EGDSBanner.kt:141)");
            }
            if (abstractC79138a instanceof AbstractC79138a.StackedLinks) {
                interfaceC3048aMo12172C.mo12271u(-456217180);
                str3 = str;
                str4 = str2;
                abstractC79138a2 = abstractC79138a;
                enumC79141d2 = enumC79141d;
                m45950m(str3, str4, abstractC79138a2, enumC79141d2, interfaceC3048aMo12172C, i15 & 8190);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                str3 = str;
                str4 = str2;
                abstractC79138a2 = abstractC79138a;
                enumC79141d2 = enumC79141d;
                interfaceC3048aMo12172C.mo12271u(-456122072);
                m45949l(str3, str4, abstractC79138a2, enumC79141d2, true, interfaceC3048aMo12172C, (i15 & 14) | 24576 | (i15 & 112) | (i15 & 896) | (i15 & 7168), 0);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new p(str3, str4, abstractC79138a2, enumC79141d2, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45949l(java.lang.String r17, java.lang.String r18, wb3.AbstractC79138a r19, wb3.EnumC79141d r20, boolean r21, androidx.compose.runtime.InterfaceC3048a r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18432h.m45949l(java.lang.String, java.lang.String, wb3.a, wb3.d, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final void m45950m(String str, String str2, AbstractC79138a abstractC79138a, EnumC79141d enumC79141d, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(262939871);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC79138a) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC79141d) ? 2048 : 1024;
        }
        if ((i15 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(262939871, i15, -1, "com.expediagroup.egds.components.core.composables.InlineMessagingStackedLinks (EGDSBanner.kt:181)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
            C2044s c2044s = C2044s.f10280a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            Function0<InterfaceC3377c> function0M14357a2 = aVar.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = aVar.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, aVar.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            m45946i(str, str2, enumC79141d, false, interfaceC3048aMo12172C, (i15 & 14) | 3072 | (i15 & 112) | ((i15 >> 3) & 896), 0);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12271u(222538305);
            if (abstractC79138a != null) {
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48503y(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                int i16 = i15 >> 6;
                m45943f(abstractC79138a, enumC79141d, true, interfaceC3048aMo12172C, (i16 & 14) | 384 | (i16 & 112), 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new r(str, str2, abstractC79138a, enumC79141d, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45951n(wb3.AbstractC79138a r16, wb3.EnumC79141d r17, java.lang.String r18, java.lang.String r19, androidx.compose.runtime.InterfaceC3048a r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18432h.m45951n(wb3.a, wb3.d, java.lang.String, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m45952o(wb3.EnumC79139b r15, wb3.EnumC79141d r16, java.lang.String r17, java.lang.String r18, wb3.AbstractC79138a r19, androidx.compose.runtime.InterfaceC3048a r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18432h.m45952o(wb3.b, wb3.d, java.lang.String, java.lang.String, wb3.a, androidx.compose.runtime.a, int, int):void");
    }
}
