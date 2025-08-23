package gb3;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2790p;
import androidx.compose.material.C2797q1;
import androidx.compose.material.C2801r1;
import androidx.compose.material.C2808s;
import androidx.compose.material.InterfaceC2785o;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3073a;
import androidx.compose.p019ui.draw.C3091s;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb3.C7835a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18525j;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import jb3.C36377f;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C72522f;
import kotlin.Deprecated;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import nb3.C53929e;
import nd3.C54950b0;
import nd3.EGDSToolBarActionIcon;
import nd3.EGDSToolBarButtonAttributes;
import nd3.EGDSToolBarButtonDimens;
import nd3.EGDSToolBarButtonIconDimens;
import nd3.EGDSToolBarButtonLabelDimens;
import nd3.EnumC54975x;
import ob3.C57260b;
import org.jetbrains.annotations.NotNull;
import p002a0.C0015k;
import p002a0.C0019o;
import p002a0.InterfaceC0016l;
import p275h1.AbstractC31158c;
import p307i2.C33519j;
import p396l2.C42759h;
import p396l2.C42774w;
import p607t1.C71326e;
import p607t1.C71327f;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: EGDSToolBarActions.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aC\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001aC\u0010\r\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010*\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0014\u001a\u00020\u0011*\u00020\u000fH\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u0019\u001a\u00020\u00182\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001f\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a,\u0010$\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010#\u001a\u00020\"H\u0003ø\u0001\u0000¢\u0006\u0004\b$\u0010%\u001a!\u0010'\u001a\u00020\u00112\b\u0010&\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b'\u0010(\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006)²\u0006\f\u0010\u001c\u001a\u00020\u001b8\nX\u008a\u0084\u0002²\u0006\f\u0010\u001c\u001a\u00020\u001b8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lnd3/g;", C20314k.a.f69536h, "Lnd3/x;", "toolbarType", "Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", "", "onClickLabel", "e", "(Lnd3/g;Lnd3/x;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lnd3/g;Lnd3/x;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Lnd3/h;", "Lkotlin/Pair;", "Ll2/h;", "m", "(Lnd3/h;Landroidx/compose/runtime/a;I)Lkotlin/Pair;", "n", "(Lnd3/h;Landroidx/compose/runtime/a;I)F", "", "cornerRadius", "Landroidx/compose/foundation/shape/d;", "l", "(Ljava/lang/Integer;Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/shape/d;", "", "isPressed", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnd3/g;ZLandroidx/compose/runtime/a;I)V", PillElement.JSON_PROPERTY_LABEL, "Lnd3/l;", "labelDimens", "Landroidx/compose/ui/graphics/Color;", "labelColor", "b", "(Ljava/lang/String;Lnd3/l;JLandroidx/compose/runtime/a;I)V", "elevation", "k", "(Ljava/lang/Integer;Lnd3/x;Landroidx/compose/runtime/a;I)F", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gb3.c */
/* loaded from: classes7.dex */
public final class C29274c {

    /* compiled from: EGDSToolBarActions.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.c$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSToolBarButtonAttributes f108762d;

        /* renamed from: e */
        public final /* synthetic */ boolean f108763e;

        /* renamed from: f */
        public final /* synthetic */ int f108764f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(EGDSToolBarButtonAttributes eGDSToolBarButtonAttributes, boolean z14, int i14) {
            super(2);
            this.f108762d = eGDSToolBarButtonAttributes;
            this.f108763e = z14;
            this.f108764f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C29274c.m87096a(this.f108762d, this.f108763e, interfaceC3048a, C53512x1.m167679a(this.f108764f | 1));
        }
    }

    /* compiled from: EGDSToolBarActions.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.c$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f108765d;

        /* renamed from: e */
        public final /* synthetic */ EGDSToolBarButtonLabelDimens f108766e;

        /* renamed from: f */
        public final /* synthetic */ long f108767f;

        /* renamed from: g */
        public final /* synthetic */ int f108768g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, EGDSToolBarButtonLabelDimens eGDSToolBarButtonLabelDimens, long j14, int i14) {
            super(2);
            this.f108765d = str;
            this.f108766e = eGDSToolBarButtonLabelDimens;
            this.f108767f = j14;
            this.f108768g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C29274c.m87097b(this.f108765d, this.f108766e, this.f108767f, interfaceC3048a, C53512x1.m167679a(this.f108768g | 1));
        }
    }

    /* compiled from: EGDSToolBarActions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: gb3.c$c */
    public static final class c extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f108769d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f108770e;

        /* compiled from: EGDSToolBarActions.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: gb3.c$c$a */
        public static final class a extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f108771d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Function0<Unit> function0) {
                super(0);
                this.f108771d = function0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                this.f108771d.invoke();
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, Function0<Unit> function0) {
            super(1);
            this.f108769d = str;
            this.f108770e = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "toolbarIconOnlyActionButton");
            C77035t.m241591A(semantics, this.f108769d, new a(this.f108770e));
        }
    }

    /* compiled from: EGDSToolBarActions.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: gb3.c$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSToolBarActionIcon f108772d;

        /* renamed from: e */
        public final /* synthetic */ EGDSToolBarButtonAttributes f108773e;

        /* renamed from: f */
        public final /* synthetic */ EGDSToolBarButtonIconDimens f108774f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f108775g;

        /* compiled from: EGDSToolBarActions.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: gb3.c$d$a */
        public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f108776d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i14) {
                super(1);
                this.f108776d = i14;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77035t.m241666u0(semantics, "toolbarActionButtonIcon");
                C53929e.f216213a.m168949b(semantics, this.f108776d);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(EGDSToolBarActionIcon eGDSToolBarActionIcon, EGDSToolBarButtonAttributes eGDSToolBarButtonAttributes, EGDSToolBarButtonIconDimens eGDSToolBarButtonIconDimens, InterfaceC53426d3<Boolean> interfaceC53426d3) {
            super(2);
            this.f108772d = eGDSToolBarActionIcon;
            this.f108773e = eGDSToolBarButtonAttributes;
            this.f108774f = eGDSToolBarButtonIconDimens;
            this.f108775g = interfaceC53426d3;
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
                C3049b.m12472S(-761644979, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.IconOnlyToolbarActionButton.<anonymous> (EGDSToolBarActions.kt:197)");
            }
            String iconContentDescription = this.f108772d.getIconContentDescription();
            Integer iconRes = this.f108772d.getIconRes();
            if (iconRes != null) {
                EGDSToolBarButtonAttributes eGDSToolBarButtonAttributes = this.f108773e;
                EGDSToolBarButtonIconDimens eGDSToolBarButtonIconDimens = this.f108774f;
                InterfaceC53426d3<Boolean> interfaceC53426d3 = this.f108775g;
                int iIntValue = iconRes.intValue();
                AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(iIntValue, interfaceC3048a, 0);
                long jM171026e = C54950b0.m171026e(eGDSToolBarButtonAttributes, C29274c.m87099d(interfaceC53426d3), interfaceC3048a, 8);
                Modifier modifierM7580o = C2043r1.m7580o(Modifier.INSTANCE, C42759h.m134762p(C71327f.m223050a(eGDSToolBarButtonIconDimens.getIconSize(), interfaceC3048a, 0) * C57260b.m178530c(interfaceC3048a, 0)));
                interfaceC3048a.mo12271u(480174526);
                boolean zMo12283y = interfaceC3048a.mo12283y(iIntValue);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12283y || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(iIntValue);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C2801r1.m11139a(abstractC31158cM223049c, iconContentDescription, C77028m.m241498f(modifierM7580o, false, (Function1) objMo12199O, 1, null), jM171026e, interfaceC3048a, 8, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSToolBarActions.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.c$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSToolBarButtonAttributes f108777d;

        /* renamed from: e */
        public final /* synthetic */ EnumC54975x f108778e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f108779f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f108780g;

        /* renamed from: h */
        public final /* synthetic */ String f108781h;

        /* renamed from: i */
        public final /* synthetic */ int f108782i;

        /* renamed from: j */
        public final /* synthetic */ int f108783j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(EGDSToolBarButtonAttributes eGDSToolBarButtonAttributes, EnumC54975x enumC54975x, Modifier modifier, Function0<Unit> function0, String str, int i14, int i15) {
            super(2);
            this.f108777d = eGDSToolBarButtonAttributes;
            this.f108778e = enumC54975x;
            this.f108779f = modifier;
            this.f108780g = function0;
            this.f108781h = str;
            this.f108782i = i14;
            this.f108783j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C29274c.m87098c(this.f108777d, this.f108778e, this.f108779f, this.f108780g, this.f108781h, interfaceC3048a, C53512x1.m167679a(this.f108782i | 1), this.f108783j);
        }
    }

    /* compiled from: EGDSToolBarActions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: gb3.c$f */
    public static final class f extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSToolBarButtonAttributes f108784d;

        /* renamed from: e */
        public final /* synthetic */ String f108785e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f108786f;

        /* compiled from: EGDSToolBarActions.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: gb3.c$f$a */
        public static final class a extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f108787d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Function0<Unit> function0) {
                super(0);
                this.f108787d = function0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                this.f108787d.invoke();
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(EGDSToolBarButtonAttributes eGDSToolBarButtonAttributes, String str, Function0<Unit> function0) {
            super(1);
            this.f108784d = eGDSToolBarButtonAttributes;
            this.f108785e = str;
            this.f108786f = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Integer iconRes;
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "toolbarActionButton");
            EGDSToolBarActionIcon icon = this.f108784d.getIcon();
            if (icon != null && (iconRes = icon.getIconRes()) != null) {
                C53929e.f216213a.m168949b(semantics, iconRes.intValue());
            }
            C77035t.m241591A(semantics, this.f108785e, new a(this.f108786f));
        }
    }

    /* compiled from: EGDSToolBarActions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/o1;", "", "invoke", "(Landroidx/compose/foundation/layout/o1;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: gb3.c$g */
    public static final class g extends Lambda implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSToolBarButtonAttributes f108788d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f108789e;

        /* renamed from: f */
        public final /* synthetic */ EGDSToolBarButtonDimens f108790f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(EGDSToolBarButtonAttributes eGDSToolBarButtonAttributes, InterfaceC53426d3<Boolean> interfaceC53426d3, EGDSToolBarButtonDimens eGDSToolBarButtonDimens) {
            super(3);
            this.f108788d = eGDSToolBarButtonAttributes;
            this.f108789e = interfaceC53426d3;
            this.f108790f = eGDSToolBarButtonDimens;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2035o1 Button, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(525621470, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.ToolBarActionButton.<anonymous> (EGDSToolBarActions.kt:122)");
            }
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            EGDSToolBarButtonAttributes eGDSToolBarButtonAttributes = this.f108788d;
            InterfaceC53426d3<Boolean> interfaceC53426d3 = this.f108789e;
            EGDSToolBarButtonDimens eGDSToolBarButtonDimens = this.f108790f;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7421b, cVarM12806i, interfaceC3048a, 54);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C29274c.m87096a(eGDSToolBarButtonAttributes, C29274c.m87101f(interfaceC53426d3), interfaceC3048a, 8);
            CharSequence label = eGDSToolBarButtonAttributes.getLabel();
            interfaceC3048a.mo12271u(1093033386);
            if (label == null) {
                interfaceC3048a2 = interfaceC3048a;
            } else {
                interfaceC3048a2 = interfaceC3048a;
                C29274c.m87097b(eGDSToolBarButtonAttributes.getLabel().toString(), eGDSToolBarButtonDimens.getLabelDimens(), C54950b0.m171024c(eGDSToolBarButtonAttributes, C29274c.m87101f(interfaceC53426d3), interfaceC3048a, 8), interfaceC3048a2, 0);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSToolBarActions.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: gb3.c$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSToolBarButtonAttributes f108791d;

        /* renamed from: e */
        public final /* synthetic */ EnumC54975x f108792e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f108793f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f108794g;

        /* renamed from: h */
        public final /* synthetic */ String f108795h;

        /* renamed from: i */
        public final /* synthetic */ int f108796i;

        /* renamed from: j */
        public final /* synthetic */ int f108797j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(EGDSToolBarButtonAttributes eGDSToolBarButtonAttributes, EnumC54975x enumC54975x, Function0<Unit> function0, Modifier modifier, String str, int i14, int i15) {
            super(2);
            this.f108791d = eGDSToolBarButtonAttributes;
            this.f108792e = enumC54975x;
            this.f108793f = function0;
            this.f108794g = modifier;
            this.f108795h = str;
            this.f108796i = i14;
            this.f108797j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C29274c.m87100e(this.f108791d, this.f108792e, this.f108793f, this.f108794g, this.f108795h, interfaceC3048a, C53512x1.m167679a(this.f108796i | 1), this.f108797j);
        }
    }

    /* renamed from: a */
    public static final void m87096a(EGDSToolBarButtonAttributes eGDSToolBarButtonAttributes, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1504191408);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1504191408, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.ButtonIcon (EGDSToolBarActions.kt:262)");
        }
        EGDSToolBarButtonDimens dimens = eGDSToolBarButtonAttributes.getButtonType().getSize().getDimens();
        EGDSToolBarActionIcon icon = eGDSToolBarButtonAttributes.getIcon();
        if (icon != null) {
            EGDSToolBarButtonIconDimens iconDimens = dimens.getIconDimens();
            String iconContentDescription = icon.getIconContentDescription();
            Integer iconSpacing = iconDimens.getIconSpacing();
            interfaceC3048aMo12172C.mo12271u(-1895770362);
            C42759h c42759hM134760k = iconSpacing == null ? null : C42759h.m134760k(C71327f.m223050a(iconSpacing.intValue(), interfaceC3048aMo12172C, 0));
            interfaceC3048aMo12172C.mo12262r();
            float fM134769v = c42759hM134760k != null ? c42759hM134760k.m134769v() : C42759h.INSTANCE.m134772c();
            Integer iconRes = icon.getIconRes();
            interfaceC3048aMo12172C.mo12271u(-1895767536);
            if (iconRes != null) {
                C2801r1.m11139a(C71326e.m223049c(iconRes.intValue(), interfaceC3048aMo12172C, 0), iconContentDescription, C2043r1.m7587v(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, fM134769v, 0.0f, 11, null), C42759h.m134762p(C71327f.m223050a(iconDimens.getIconSize(), interfaceC3048aMo12172C, 0) * C57260b.m178530c(interfaceC3048aMo12172C, 0))), C54950b0.m171026e(eGDSToolBarButtonAttributes, z14, interfaceC3048aMo12172C, (i14 & 112) | 8), interfaceC3048aMo12172C, 8, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(eGDSToolBarButtonAttributes, z14, i14));
        }
    }

    /* renamed from: b */
    public static final void m87097b(String str, EGDSToolBarButtonLabelDimens eGDSToolBarButtonLabelDimens, long j14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1860569432);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(eGDSToolBarButtonLabelDimens) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1860569432, i15, -1, "com.expediagroup.egds.components.core.composables.toolbar.ButtonLabel (EGDSToolBarActions.kt:290)");
            }
            if (eGDSToolBarButtonLabelDimens == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C2711a4.m10603b(str, C3519q2.m15206a(Modifier.INSTANCE, "toolbarActionLabel"), j14, 0L, null, null, null, C42774w.m134876f(0), null, C33519j.m99518h(C33519j.INSTANCE.m99525a()), 0L, 0, false, 1, 0, null, C7835a.m32277c(C72522f.f292892a.m228463L0(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0), interfaceC3048a2, 12582960 | (i15 & 14) | (i15 & 896), 3072, 56696);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(str, eGDSToolBarButtonLabelDimens, j14, i14));
        }
    }

    @Deprecated
    /* renamed from: c */
    public static final void m87098c(@NotNull EGDSToolBarButtonAttributes attributes, @NotNull EnumC54975x toolbarType, Modifier modifier, @NotNull Function0<Unit> onClick, String str, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(toolbarType, "toolbarType");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1454032719);
        Modifier modifier2 = (i15 & 4) != 0 ? Modifier.INSTANCE : modifier;
        String str2 = (i15 & 16) != 0 ? null : str;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1454032719, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.IconOnlyToolbarActionButton (EGDSToolBarActions.kt:161)");
        }
        EGDSToolBarButtonDimens dimens = attributes.getButtonType().getSize().getDimens();
        EGDSToolBarButtonIconDimens iconDimens = dimens.getIconDimens();
        EGDSToolBarActionIcon icon = attributes.getIcon();
        if (icon == null) {
            icon = new EGDSToolBarActionIcon(Integer.valueOf(C18376R.drawable.icon__arrow_back), null, null, 6, null);
        }
        RoundedCornerShape roundedCornerShapeM87107l = m87107l(dimens.getCornerRadius(), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12271u(879028268);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C0015k.m16a();
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O;
        interfaceC3048aMo12172C.mo12262r();
        InterfaceC53426d3<Boolean> interfaceC53426d3M23a = C0019o.m23a(interfaceC0016l, interfaceC3048aMo12172C, 6);
        long jM171025d = C54950b0.m171025d(attributes, m87099d(interfaceC53426d3M23a), interfaceC3048aMo12172C, 8);
        Pair<C42759h, C42759h> pairM87108m = m87108m(dimens, interfaceC3048aMo12172C, 0);
        float fM134769v = pairM87108m.m122967a().m134769v();
        float fM134769v2 = pairM87108m.m122968b().m134769v();
        float fM134762p = C42759h.m134762p(C18518c.f60317a.m48161G6(interfaceC3048aMo12172C, C18518c.f60318b) / 2);
        boolean isEnabled = attributes.getIsEnabled();
        interfaceC3048aMo12172C.mo12271u(879054788);
        Modifier modifierM6777c = C1882e.m6777c(C3091s.m12877b(C1998d1.m7350m(modifier2, fM134762p, 0.0f, 2, null), m87106k(dimens.getElevation(), toolbarType, interfaceC3048aMo12172C, i14 & 112), roundedCornerShapeM87107l, false, 0L, 0L, 28, null), jM171025d, roundedCornerShapeM87107l);
        interfaceC3048aMo12172C.mo12271u(879055456);
        if (!attributes.getIsEnabled()) {
            modifierM6777c = C3073a.m12816a(modifierM6777c, C18525j.f60330a.m48607o(interfaceC3048aMo12172C, C18525j.f60331b));
        }
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12262r();
        Modifier modifierM7589x = C2043r1.m7589x(modifierM6777c, fM134769v2, fM134769v);
        interfaceC3048aMo12172C.mo12271u(879061296);
        boolean z14 = ((((57344 & i14) ^ 24576) > 16384 && interfaceC3048aMo12172C.mo12268t(str2)) || (i14 & 24576) == 16384) | ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048aMo12172C.mo12268t(onClick)) || (i14 & 3072) == 2048);
        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
        if (z14 || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new c(str2, onClick);
            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
        }
        interfaceC3048aMo12172C.mo12262r();
        C2797q1.m11118a(onClick, C77028m.m241498f(modifierM7589x, false, (Function1) objMo12199O2, 1, null), isEnabled, interfaceC0016l, C76975c.m241308e(-761644979, true, new d(icon, attributes, iconDimens, interfaceC53426d3M23a), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i14 >> 9) & 14) | 27648, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(attributes, toolbarType, modifier2, onClick, str2, i14, i15));
        }
    }

    /* renamed from: d */
    public static final boolean m87099d(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    @Deprecated
    /* renamed from: e */
    public static final void m87100e(@NotNull EGDSToolBarButtonAttributes attributes, @NotNull EnumC54975x toolbarType, @NotNull Function0<Unit> onClick, Modifier modifier, String str, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(toolbarType, "toolbarType");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1089647378);
        Modifier modifier2 = (i15 & 8) != 0 ? Modifier.INSTANCE : modifier;
        String str2 = (i15 & 16) != 0 ? null : str;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1089647378, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.ToolBarActionButton (EGDSToolBarActions.kt:83)");
        }
        EGDSToolBarButtonDimens dimens = attributes.getButtonType().getSize().getDimens();
        interfaceC3048aMo12172C.mo12271u(-1103506991);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C0015k.m16a();
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O;
        interfaceC3048aMo12172C.mo12262r();
        InterfaceC53426d3<Boolean> interfaceC53426d3M23a = C0019o.m23a(interfaceC0016l, interfaceC3048aMo12172C, 6);
        Pair<C42759h, C42759h> pairM87108m = m87108m(dimens, interfaceC3048aMo12172C, 0);
        float fM134769v = pairM87108m.m122967a().m134769v();
        float fM134769v2 = pairM87108m.m122968b().m134769v();
        RoundedCornerShape roundedCornerShapeM87107l = m87107l(dimens.getCornerRadius(), interfaceC3048aMo12172C, 0);
        float fM87106k = m87106k(dimens.getElevation(), toolbarType, interfaceC3048aMo12172C, i14 & 112);
        InterfaceC2006f1 interfaceC2006f1M7340c = C1998d1.m7340c(m87109n(dimens, interfaceC3048aMo12172C, 0), 0.0f, 2, null);
        String str3 = str2;
        C2790p c2790p = C2790p.f15262a;
        long jM171025d = C54950b0.m171025d(attributes, m87101f(interfaceC53426d3M23a), interfaceC3048aMo12172C, 8);
        long jM171026e = C54950b0.m171026e(attributes, m87101f(interfaceC53426d3M23a), interfaceC3048aMo12172C, 8);
        int i16 = C2790p.f15273l;
        Modifier modifier3 = modifier2;
        InterfaceC2785o interfaceC2785oM11101i = c2790p.m11101i(jM171025d, jM171026e, 0L, interfaceC3048aMo12172C, i16 << 9, 4);
        C2808s.m11167a(onClick, C77028m.m241498f(C2043r1.m7566a(C57260b.m178535h(modifier3, attributes.getIsEnabled(), 0.0f, interfaceC3048aMo12172C, (i14 >> 9) & 14, 2), fM134769v2, fM134769v), false, new f(attributes, str3, onClick), 1, null), attributes.getIsEnabled(), interfaceC0016l, c2790p.m11094b(fM87106k, fM87106k, 0.0f, 0.0f, 0.0f, interfaceC3048aMo12172C, i16 << 15, 28), roundedCornerShapeM87107l, null, interfaceC2785oM11101i, interfaceC2006f1M7340c, C76975c.m241308e(525621470, true, new g(attributes, interfaceC53426d3M23a, dimens), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i14 >> 6) & 14) | 805309440, 64);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new h(attributes, toolbarType, onClick, modifier3, str3, i14, i15));
        }
    }

    /* renamed from: f */
    public static final boolean m87101f(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: k */
    public static final float m87106k(Integer num, EnumC54975x enumC54975x, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1598890308);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1598890308, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.buttonElevation (EGDSToolBarActions.kt:305)");
        }
        int i15 = (i14 >> 3) & 14;
        if (C29277f.m87149e(enumC54975x, interfaceC3048a, i15) && C29277f.m87148d(enumC54975x, interfaceC3048a, i15) && num != null) {
            float fM223050a = C71327f.m223050a(num.intValue(), interfaceC3048a, i14 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return fM223050a;
        }
        float fM134762p = C42759h.m134762p(0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134762p;
    }

    /* renamed from: l */
    public static final RoundedCornerShape m87107l(Integer num, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1814519517);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1814519517, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.getButtonShape (EGDSToolBarActions.kt:256)");
        }
        interfaceC3048a.mo12271u(-1077330762);
        C42759h c42759hM134760k = num == null ? null : C42759h.m134760k(C36377f.m108771b(num.intValue(), interfaceC3048a, i14 & 14));
        interfaceC3048a.mo12262r();
        RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(c42759hM134760k == null ? C18518c.f60317a.m48242R(interfaceC3048a, C18518c.f60318b) : c42759hM134760k.m134769v());
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return roundedCornerShapeM8720d;
    }

    @Deprecated
    @NotNull
    /* renamed from: m */
    public static final Pair<C42759h, C42759h> m87108m(@NotNull EGDSToolBarButtonDimens eGDSToolBarButtonDimens, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(eGDSToolBarButtonDimens, "<this>");
        interfaceC3048a.mo12271u(-2118748326);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2118748326, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.getButtonSizes (EGDSToolBarActions.kt:229)");
        }
        float fM134762p = C42759h.m134762p(C71327f.m223050a(eGDSToolBarButtonDimens.getHeight(), interfaceC3048a, 0) * C57260b.m178530c(interfaceC3048a, 0));
        Integer width = eGDSToolBarButtonDimens.getWidth();
        C42759h c42759hM134760k = width == null ? null : C42759h.m134760k(C42759h.m134762p(C71327f.m223050a(width.intValue(), interfaceC3048a, 0) * C57260b.m178530c(interfaceC3048a, 0)));
        Pair<C42759h, C42759h> pair = new Pair<>(C42759h.m134760k(fM134762p), C42759h.m134760k(c42759hM134760k != null ? c42759hM134760k.m134769v() : C42759h.INSTANCE.m134772c()));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return pair;
    }

    @Deprecated
    /* renamed from: n */
    public static final float m87109n(@NotNull EGDSToolBarButtonDimens eGDSToolBarButtonDimens, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(eGDSToolBarButtonDimens, "<this>");
        interfaceC3048a.mo12271u(-1173739767);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1173739767, i14, -1, "com.expediagroup.egds.components.core.composables.toolbar.getHorizontalSpacing (EGDSToolBarActions.kt:248)");
        }
        Integer horizontalSpacing = eGDSToolBarButtonDimens.getHorizontalSpacing();
        C42759h c42759hM134760k = horizontalSpacing == null ? null : C42759h.m134760k(C71327f.m223050a(horizontalSpacing.intValue(), interfaceC3048a, 0));
        float fM134769v = c42759hM134760k != null ? c42759hM134760k.m134769v() : C42759h.INSTANCE.m134772c();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134769v;
    }
}
