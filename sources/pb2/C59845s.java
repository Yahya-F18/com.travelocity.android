package pb2;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.AbstractC7918j1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import db3.C21575f;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.kc3;
import md0.uq4;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCard;
import p497oy.LodgingCardShoppingButton;
import p497oy.ShoppingBasicFunctionParamsPair;
import p658v0.C76975c;
import p714wr.ShoppingLinkFragment;
import p825zx.ShoppingInvokeFunction;
import p825zx.ShoppingNavigateToURI;
import ql2.C62638s;
import rz2.C66903q;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sl2.C69244g;
import v20.ShoppingBannerActionFragment;
import v20.ShoppingBannerContentFragment;
import v20.ShoppingBannerFragment;
import v20.ShoppingBannerMessageFragment;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;

/* compiled from: ShoppingBanner.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\\\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062#\b\u0002\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a1\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0016\u001a\u00020\r*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a)\u0010\u001c\u001a\u00020\r2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0003¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lv20/s;", "data", "", "withContentPadding", "Lsb3/b;", "backgroundColor", "Lkotlin/Function1;", "Lcd2/j1;", "Lkotlin/ParameterName;", "name", "interaction", "", "k", "(Landroidx/compose/ui/Modifier;Lv20/s;ZLsb3/b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "p", "(Landroidx/compose/ui/Modifier;ZLsb3/b;Lv20/s;Landroidx/compose/runtime/a;I)V", "r", "(Lv20/s;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/layout/q;", "bannerData", "t", "(Landroidx/compose/foundation/layout/q;Lv20/s;Landroidx/compose/runtime/a;I)V", "", "Lv20/i$a;", "Landroidx/compose/foundation/layout/g$e;", "horizontalArrangement", "i", "(Ljava/util/List;Landroidx/compose/foundation/layout/g$e;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pb2.s */
/* loaded from: classes19.dex */
public final class C59845s {

    /* compiled from: ShoppingBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pb2.s$a */
    public static final class a implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ShoppingBannerContentFragment.Action> f237867d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC77835d f237868e;

        public a(List<ShoppingBannerContentFragment.Action> list, InterfaceC77835d interfaceC77835d) {
            this.f237867d = list;
            this.f237868e = interfaceC77835d;
        }

        /* renamed from: a */
        public final void m187087a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(FlowRow) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1173377531, i14, -1, "com.eg.shareduicomponents.lodging.banner.ActionRow.<anonymous> (ShoppingBanner.kt:251)");
            }
            List<ShoppingBannerContentFragment.Action> list = this.f237867d;
            if (list != null) {
                InterfaceC77835d interfaceC77835d = this.f237868e;
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ShoppingBannerActionFragment.Type type = ((ShoppingBannerContentFragment.Action) it.next()).getShoppingBannerActionFragment().getType();
                    ShoppingBannerActionFragment.OnShoppingLink onShoppingLink = type.getOnShoppingLink();
                    ShoppingLinkFragment shoppingLinkFragment = onShoppingLink != null ? onShoppingLink.getShoppingLinkFragment() : null;
                    ShoppingBannerActionFragment.OnShoppingButton onShoppingButton = type.getOnShoppingButton();
                    LodgingCardShoppingButton lodgingCardShoppingButton = onShoppingButton != null ? onShoppingButton.getLodgingCardShoppingButton() : null;
                    Modifier modifierM7569d = C2043r1.m7569d(Modifier.INSTANCE, 0.0f, 1, null);
                    InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
                    Modifier modifierM7350m = C1998d1.m7350m(FlowRow.mo7513c(modifierM7569d, companion.m12806i()), C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
                    InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12812o(), false);
                    int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7350m);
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
                    C59834h.m187049m(shoppingLinkFragment, lodgingCardShoppingButton, interfaceC77835d, interfaceC3048a, 0, 0);
                    interfaceC3048a.mo12244l();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m187087a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingActionHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pb2.s$b */
    public static final class b implements Function1<C59847u, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C62638s f237869d;

        public b(C62638s c62638s) {
            this.f237869d = c62638s;
        }

        /* renamed from: a */
        public final void m187088a(C59847u signal) {
            Intrinsics.checkNotNullParameter(signal, "signal");
            this.f237869d.m194942a(signal.getActionId());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C59847u c59847u) {
            m187088a(c59847u);
            return Unit.f159932a;
        }
    }

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: pb2.s$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f237870d;

        /* renamed from: e */
        public /* synthetic */ Object f237871e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f237872f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f237873g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f237874h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f237875i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f237872f = interfaceC77835d;
            this.f237873g = coroutineContext;
            this.f237874h = function1;
            this.f237875i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f237872f, this.f237873g, this.f237874h, this.f237875i, continuation);
            cVar.f237871e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f237870d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f237871e;
            this.f237872f.subscribe(Reflection.m123839c(C59847u.class), interfaceC84103o0, this.f237873g, this.f237874h, this.f237875i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShoppingBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pb2.s$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f237876d;

        /* renamed from: e */
        public final /* synthetic */ boolean f237877e;

        /* renamed from: f */
        public final /* synthetic */ EnumC68177b f237878f;

        /* renamed from: g */
        public final /* synthetic */ ShoppingBannerFragment f237879g;

        /* compiled from: ShoppingBanner.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: pb2.s$d$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ ShoppingBannerFragment f237880d;

            public a(ShoppingBannerFragment shoppingBannerFragment) {
                this.f237880d = shoppingBannerFragment;
            }

            /* renamed from: a */
            public final void m187090a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(187113191, i14, -1, "com.eg.shareduicomponents.lodging.banner.ShoppingBannerCard.<anonymous>.<anonymous> (ShoppingBanner.kt:116)");
                }
                C59845s.m187083r(this.f237880d, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m187090a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public d(Modifier modifier, boolean z14, EnumC68177b enumC68177b, ShoppingBannerFragment shoppingBannerFragment) {
            this.f237876d = modifier;
            this.f237877e = z14;
            this.f237878f = enumC68177b;
            this.f237879g = shoppingBannerFragment;
        }

        /* renamed from: a */
        public final void m187089a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1440509430, i14, -1, "com.eg.shareduicomponents.lodging.banner.ShoppingBannerCard.<anonymous> (ShoppingBanner.kt:109)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(this.f237877e, null, C76975c.m241308e(187113191, true, new a(this.f237879g), interfaceC3048a, 54), 2, null), this.f237878f, null, null, null, false, false, 124, null), C2043r1.m7573h(C3519q2.m15206a(this.f237876d, "SHOPPING_BANNER"), 0.0f, 1, null), null, interfaceC3048a, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m187089a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: i */
    public static final void m187074i(final List<ShoppingBannerContentFragment.Action> list, final C2008g.e eVar, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(978360256);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(eVar) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                eVar = C2008g.f10113a.m7426g();
            }
            C2008g.e eVar2 = eVar;
            if (C3049b.m12463J()) {
                C3049b.m12472S(978360256, i16, -1, "com.eg.shareduicomponents.lodging.banner.ActionRow (ShoppingBanner.kt:239)");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            Modifier.Companion companion = Modifier.INSTANCE;
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48143E4(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            C1997d0.m7318a(C2043r1.m7565I(C2043r1.m7569d(companion, 0.0f, 1, null), null, false, 3, null), eVar2, C2008g.f10113a.m7421b(), 0, 0, null, C76975c.m241308e(1173377531, true, new a(list, interfaceC77835d), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i16 & 112) | 1573254, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            eVar = eVar2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pb2.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C59845s.m187075j(list, eVar, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m187075j(List list, C2008g.e eVar, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m187074i(list, eVar, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x017d  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m187076k(androidx.compose.p019ui.Modifier r23, @org.jetbrains.annotations.NotNull final v20.ShoppingBannerFragment r24, boolean r25, sb3.EnumC68177b r26, kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 587
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pb2.C59845s.m187076k(androidx.compose.ui.Modifier, v20.s, boolean, sb3.b, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m187077l(AbstractC7918j1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m187078m(C59835i c59835i, Function1 function1, ShoppingNavigateToURI shoppingNavigateToURI) {
        uq4 target;
        ShoppingNavigateToURI.Resource resource;
        String rawValue = null;
        String value = (shoppingNavigateToURI == null || (resource = shoppingNavigateToURI.getResource()) == null) ? null : resource.getValue();
        if (shoppingNavigateToURI != null && (target = shoppingNavigateToURI.getTarget()) != null) {
            rawValue = target.getRawValue();
        }
        C59834h.m187055s(value, rawValue, c59835i, function1);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m187079n(Function1 function1, ShoppingInvokeFunction shoppingInvokeFunction) {
        Intrinsics.checkNotNullParameter(shoppingInvokeFunction, "shoppingInvokeFunction");
        if (Intrinsics.m123810e(shoppingInvokeFunction.getName(), OTUXParamsKeys.OT_UX_APPLY_FILTER_BUTTON)) {
            List<ShoppingInvokeFunction.FunctionParam> listM279310d = shoppingInvokeFunction.m279310d();
            ShoppingInvokeFunction.FunctionParam functionParam = listM279310d != null ? (ShoppingInvokeFunction.FunctionParam) CollectionsKt.m123365x0(listM279310d, 0) : null;
            if (functionParam != null) {
                function1.invoke(new AbstractC7918j1.q(shoppingInvokeFunction.getName(), C41062e.m123518e(new LodgingCard.KeyValueParam("", new ShoppingBasicFunctionParamsPair(functionParam.getFunctionParams().getKey(), functionParam.getFunctionParams().getValue())))));
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m187080o(Modifier modifier, ShoppingBannerFragment shoppingBannerFragment, boolean z14, EnumC68177b enumC68177b, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m187076k(modifier, shoppingBannerFragment, z14, enumC68177b, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m187081p(@NotNull final Modifier modifier, final boolean z14, final EnumC68177b enumC68177b, @NotNull final ShoppingBannerFragment data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(575468354);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC68177b) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(data) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(575468354, i15, -1, "com.eg.shareduicomponents.lodging.banner.ShoppingBannerCard (ShoppingBanner.kt:104)");
            }
            interfaceC3048aMo12172C.mo12271u(166847661);
            EnumC68177b enumC68177bM187054r = enumC68177b == null ? C59834h.m187054r(data.getTheme(), interfaceC3048aMo12172C, 0) : enumC68177b;
            interfaceC3048aMo12172C.mo12262r();
            C21575f.m63405d(C59834h.m187053q(data.getTheme(), interfaceC3048aMo12172C, 0), C76975c.m241308e(1440509430, true, new d(modifier, z14, enumC68177bM187054r, data), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pb2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C59845s.m187082q(modifier, z14, enumC68177b, data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m187082q(Modifier modifier, boolean z14, EnumC68177b enumC68177b, ShoppingBannerFragment shoppingBannerFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m187081p(modifier, z14, enumC68177b, shoppingBannerFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9, types: [boolean, int] */
    /* renamed from: r */
    public static final void m187083r(@NotNull final ShoppingBannerFragment data, InterfaceC3048a interfaceC3048a, final int i14) {
        ArrayList arrayList;
        ?? r132;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1870206853);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1870206853, i15, -1, "com.eg.shareduicomponents.lodging.banner.ShoppingBannerCardContent (ShoppingBanner.kt:129)");
            }
            List<ShoppingBannerContentFragment.Action> listM242244a = data.getShoppingBannerContent().getShoppingBannerContentFragment().m242244a();
            if (listM242244a != null) {
                arrayList = new ArrayList();
                for (Object obj : listM242244a) {
                    ShoppingBannerContentFragment.Action action = (ShoppingBannerContentFragment.Action) obj;
                    if (action.getShoppingBannerActionFragment().getPlacement() == kc3.f194264g || action.getShoppingBannerActionFragment().getPlacement() == kc3.f194265h) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
            boolean z14 = C69244g.m216362b(interfaceC3048aMo12172C, 0) && arrayList != null && (arrayList.isEmpty() ^ true);
            boolean z15 = (C69244g.m216362b(interfaceC3048aMo12172C, 0) || arrayList == null || !(arrayList.isEmpty() ^ true)) ? false : true;
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifierM7573h, c18518c.m48112A5(interfaceC3048aMo12172C, i16));
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12809l = companion2.m12809l();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7434o(c18518c.m48120B5(interfaceC3048aMo12172C, i16)), cVarM12809l, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C59834h.m187044h(null, data.getShoppingBannerContent().getShoppingBannerContentFragment().getGraphic(), interfaceC3048aMo12172C, 0, 1);
            int i17 = i15;
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            boolean z16 = z14;
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            m187085t(C2044s.f10280a, data, interfaceC3048aMo12172C, ((i17 << 3) & 112) | 6);
            interfaceC3048aMo12172C.mo12271u(-223920106);
            if (z15) {
                Modifier modifierM15206a = C3519q2.m15206a(companion, "SHOPPING_BANNER_ACTIONS_BOTTOM_PLACEMENT");
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
                int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
                Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a3);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7207h, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
                C2024l c2024l = C2024l.f10204a;
                C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i16));
                r132 = 0;
                m187074i(arrayList, fVarM7434o, interfaceC3048aMo12172C, 0, 0);
                interfaceC3048aMo12172C.mo12244l();
            } else {
                r132 = 0;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12271u(440199557);
            if (z16) {
                Modifier modifierM15206a2 = C3519q2.m15206a(c2038p1.mo7513c(C2043r1.m7565I(C2043r1.m7569d(companion, 0.0f, 1, null), null, r132, 3, null), companion2.m12806i()), "SHOPPING_BANNER_ACTIONS_RIGHT_PLACEMENT");
                InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12802e(), r132);
                int iM167445a4 = C53447i.m167445a(interfaceC3048aMo12172C, r132);
                InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a2);
                Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a4);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7207h2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
                if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                    interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                    interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
                }
                C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
                C2024l c2024l2 = C2024l.f10204a;
                m187074i(arrayList, c2008g.m7422c(), interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12244l();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pb2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C59845s.m187084s(data, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m187084s(ShoppingBannerFragment shoppingBannerFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m187083r(shoppingBannerFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m187085t(final InterfaceC2039q interfaceC2039q, final ShoppingBannerFragment shoppingBannerFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1978419599);
        if ((i14 & 48) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(shoppingBannerFragment) ? 32 : 16) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 17) == 16 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1978419599, i15, -1, "com.eg.shareduicomponents.lodging.banner.ShoppingBannerContentColumn (ShoppingBanner.kt:192)");
            }
            ShoppingBannerContentFragment shoppingBannerContentFragment = shoppingBannerFragment.getShoppingBannerContent().getShoppingBannerContentFragment();
            ShoppingBannerContentFragment.Title title = shoppingBannerContentFragment.getTitle();
            ShoppingBannerMessageFragment shoppingBannerMessageFragment = title != null ? title.getShoppingBannerMessageFragment() : null;
            interfaceC3048aMo12172C.mo12271u(-1087914354);
            if (shoppingBannerMessageFragment != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                C59834h.m187046j(C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "SHOPPING_BANNER_TITLE"), shoppingBannerMessageFragment, new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 6) | 6);
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            ShoppingBannerContentFragment.Subtitle subtitle = shoppingBannerContentFragment.getSubtitle();
            ShoppingBannerMessageFragment shoppingBannerMessageFragment2 = subtitle != null ? subtitle.getShoppingBannerMessageFragment() : null;
            interfaceC3048aMo12172C.mo12271u(-1087901251);
            if (shoppingBannerMessageFragment2 != null) {
                C59834h.m187046j(C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "SHOPPING_BANNER_SUBTITLE"), shoppingBannerMessageFragment2, new AbstractC52073a.c(null, EnumC52075c.f208142m, 0, null, 13, null), interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 6) | 6);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            ShoppingBannerContentFragment.SupportingText supportingText = shoppingBannerContentFragment.getSupportingText();
            ShoppingBannerMessageFragment shoppingBannerMessageFragment3 = supportingText != null ? supportingText.getShoppingBannerMessageFragment() : null;
            if (shoppingBannerMessageFragment3 != null) {
                C59834h.m187046j(C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "SHOPPING_BANNER_SUPPORTINGTEXT"), shoppingBannerMessageFragment3, new AbstractC52073a.b(null, EnumC52075c.f208142m, 0, null, 13, null), interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 6) | 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pb2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C59845s.m187086u(interfaceC2039q, shoppingBannerFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m187086u(InterfaceC2039q interfaceC2039q, ShoppingBannerFragment shoppingBannerFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m187085t(interfaceC2039q, shoppingBannerFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
