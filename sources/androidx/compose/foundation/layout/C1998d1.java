package androidx.compose.foundation.layout;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3523r1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.EnumC42771t;

/* compiled from: Padding.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a>\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a*\u0010\n\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001e\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\f\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0011\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a>\u0010\u0015\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0007\u001a\u001b\u0010\u0018\u001a\u00020\u0001*\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001b\u0010\u001a\u001a\u00020\u0001*\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u001a\u0010\u0019\u001a\u001a\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a&\u0010\u001d\u001a\u00020\u000f2\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a:\u0010\u001f\u001a\u00020\u000f2\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006!"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Ll2/h;", "start", "top", "end", "bottom", "n", "(Landroidx/compose/ui/Modifier;FFFF)Landroidx/compose/ui/Modifier;", "horizontal", "vertical", "l", "(Landroidx/compose/ui/Modifier;FF)Landroidx/compose/ui/Modifier;", OTCCPAGeolocationConstants.ALL, "k", "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/layout/f1;", "paddingValues", "j", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/f1;)Landroidx/compose/ui/Modifier;", "left", "right", PhoneLaunchActivity.TAG, "Ll2/t;", "layoutDirection", "i", "(Landroidx/compose/foundation/layout/f1;Ll2/t;)F", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Landroidx/compose/foundation/layout/f1;", "b", "(FF)Landroidx/compose/foundation/layout/f1;", "d", "(FFFF)Landroidx/compose/foundation/layout/f1;", "foundation-layout_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.layout.d1 */
/* loaded from: classes.dex */
public final class C1998d1 {

    /* compiled from: Padding.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.d1$a */
    public static final class a extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f10042d;

        /* renamed from: e */
        public final /* synthetic */ float f10043e;

        /* renamed from: f */
        public final /* synthetic */ float f10044f;

        /* renamed from: g */
        public final /* synthetic */ float f10045g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f14, float f15, float f16, float f17) {
            super(1);
            this.f10042d = f14;
            this.f10043e = f15;
            this.f10044f = f16;
            this.f10045g = f17;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("absolutePadding");
            c3523r1.getProperties().m15356c("left", C42759h.m134760k(this.f10042d));
            c3523r1.getProperties().m15356c("top", C42759h.m134760k(this.f10043e));
            c3523r1.getProperties().m15356c("right", C42759h.m134760k(this.f10044f));
            c3523r1.getProperties().m15356c("bottom", C42759h.m134760k(this.f10045g));
        }
    }

    /* compiled from: Padding.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.d1$b */
    public static final class b extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f10046d;

        /* renamed from: e */
        public final /* synthetic */ float f10047e;

        /* renamed from: f */
        public final /* synthetic */ float f10048f;

        /* renamed from: g */
        public final /* synthetic */ float f10049g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f14, float f15, float f16, float f17) {
            super(1);
            this.f10046d = f14;
            this.f10047e = f15;
            this.f10048f = f16;
            this.f10049g = f17;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d(SpacingElement.JSON_PROPERTY_PADDING);
            c3523r1.getProperties().m15356c("start", C42759h.m134760k(this.f10046d));
            c3523r1.getProperties().m15356c("top", C42759h.m134760k(this.f10047e));
            c3523r1.getProperties().m15356c("end", C42759h.m134760k(this.f10048f));
            c3523r1.getProperties().m15356c("bottom", C42759h.m134760k(this.f10049g));
        }
    }

    /* compiled from: Padding.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.d1$c */
    public static final class c extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f10050d;

        /* renamed from: e */
        public final /* synthetic */ float f10051e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(float f14, float f15) {
            super(1);
            this.f10050d = f14;
            this.f10051e = f15;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d(SpacingElement.JSON_PROPERTY_PADDING);
            c3523r1.getProperties().m15356c("horizontal", C42759h.m134760k(this.f10050d));
            c3523r1.getProperties().m15356c("vertical", C42759h.m134760k(this.f10051e));
        }
    }

    /* compiled from: Padding.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.d1$d */
    public static final class d extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f10052d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(float f14) {
            super(1);
            this.f10052d = f14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d(SpacingElement.JSON_PROPERTY_PADDING);
            c3523r1.m15215e(C42759h.m134760k(this.f10052d));
        }
    }

    /* compiled from: Padding.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.d1$e */
    public static final class e extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2006f1 f10053d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC2006f1 interfaceC2006f1) {
            super(1);
            this.f10053d = interfaceC2006f1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d(SpacingElement.JSON_PROPERTY_PADDING);
            c3523r1.getProperties().m15356c("paddingValues", this.f10053d);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC2006f1 m7338a(float f14) {
        return new PaddingValues(f14, f14, f14, f14, null);
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC2006f1 m7339b(float f14, float f15) {
        return new PaddingValues(f14, f15, f14, f15, null);
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC2006f1 m7340c(float f14, float f15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = C42759h.m134762p(0);
        }
        if ((i14 & 2) != 0) {
            f15 = C42759h.m134762p(0);
        }
        return m7339b(f14, f15);
    }

    @NotNull
    /* renamed from: d */
    public static final InterfaceC2006f1 m7341d(float f14, float f15, float f16, float f17) {
        return new PaddingValues(f14, f15, f16, f17, null);
    }

    /* renamed from: e */
    public static /* synthetic */ InterfaceC2006f1 m7342e(float f14, float f15, float f16, float f17, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = C42759h.m134762p(0);
        }
        if ((i14 & 2) != 0) {
            f15 = C42759h.m134762p(0);
        }
        if ((i14 & 4) != 0) {
            f16 = C42759h.m134762p(0);
        }
        if ((i14 & 8) != 0) {
            f17 = C42759h.m134762p(0);
        }
        return m7341d(f14, f15, f16, f17);
    }

    @NotNull
    /* renamed from: f */
    public static final Modifier m7343f(@NotNull Modifier modifier, float f14, float f15, float f16, float f17) {
        return modifier.then(new PaddingElement(f14, f15, f16, f17, false, new a(f14, f15, f16, f17), null));
    }

    /* renamed from: g */
    public static /* synthetic */ Modifier m7344g(Modifier modifier, float f14, float f15, float f16, float f17, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = C42759h.m134762p(0);
        }
        if ((i14 & 2) != 0) {
            f15 = C42759h.m134762p(0);
        }
        if ((i14 & 4) != 0) {
            f16 = C42759h.m134762p(0);
        }
        if ((i14 & 8) != 0) {
            f17 = C42759h.m134762p(0);
        }
        return m7343f(modifier, f14, f15, f16, f17);
    }

    /* renamed from: h */
    public static final float m7345h(@NotNull InterfaceC2006f1 interfaceC2006f1, @NotNull EnumC42771t enumC42771t) {
        return enumC42771t == EnumC42771t.Ltr ? interfaceC2006f1.mo7411c(enumC42771t) : interfaceC2006f1.mo7410b(enumC42771t);
    }

    /* renamed from: i */
    public static final float m7346i(@NotNull InterfaceC2006f1 interfaceC2006f1, @NotNull EnumC42771t enumC42771t) {
        return enumC42771t == EnumC42771t.Ltr ? interfaceC2006f1.mo7410b(enumC42771t) : interfaceC2006f1.mo7411c(enumC42771t);
    }

    @NotNull
    /* renamed from: j */
    public static final Modifier m7347j(@NotNull Modifier modifier, @NotNull InterfaceC2006f1 interfaceC2006f1) {
        return modifier.then(new PaddingValuesElement(interfaceC2006f1, new e(interfaceC2006f1)));
    }

    @NotNull
    /* renamed from: k */
    public static final Modifier m7348k(@NotNull Modifier modifier, float f14) {
        return modifier.then(new PaddingElement(f14, f14, f14, f14, true, new d(f14), null));
    }

    @NotNull
    /* renamed from: l */
    public static final Modifier m7349l(@NotNull Modifier modifier, float f14, float f15) {
        return modifier.then(new PaddingElement(f14, f15, f14, f15, true, new c(f14, f15), null));
    }

    /* renamed from: m */
    public static /* synthetic */ Modifier m7350m(Modifier modifier, float f14, float f15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = C42759h.m134762p(0);
        }
        if ((i14 & 2) != 0) {
            f15 = C42759h.m134762p(0);
        }
        return m7349l(modifier, f14, f15);
    }

    @NotNull
    /* renamed from: n */
    public static final Modifier m7351n(@NotNull Modifier modifier, float f14, float f15, float f16, float f17) {
        return modifier.then(new PaddingElement(f14, f15, f16, f17, true, new b(f14, f15, f16, f17), null));
    }

    /* renamed from: o */
    public static /* synthetic */ Modifier m7352o(Modifier modifier, float f14, float f15, float f16, float f17, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = C42759h.m134762p(0);
        }
        if ((i14 & 2) != 0) {
            f15 = C42759h.m134762p(0);
        }
        if ((i14 & 4) != 0) {
            f16 = C42759h.m134762p(0);
        }
        if ((i14 & 8) != 0) {
            f17 = C42759h.m134762p(0);
        }
        return m7351n(modifier, f14, f15, f16, f17);
    }
}
