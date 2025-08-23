package bd2;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bb3.C6305f;
import bd2.C6419d;
import cd2.AbstractC7918j1;
import cd2.AbstractC7937n1;
import cd2.C7888d1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import db3.C21575f;
import db3.C21585p;
import db3.EGDSColorTheme;
import du3.C23268a;
import fd2.AbstractC27003b0;
import fd2.C27001a0;
import java.util.List;
import kd3.AbstractC40124b;
import kd3.EGDSTab;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53482q;
import kotlin.C53498u;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import ob2.C57252b;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;
import p654uv.ShoppingListingContainer;
import p658v0.C76975c;
import p723x0.C81225c;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import ue2.C75571p;
import ue2.ContainerHeadingData;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: NestedListingContainer.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aT\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\bH\u0001¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcd2/n1$j;", "item", "Lkd3/b;", "tabsStyle", "Lfd2/b0;", "carouselStyle", "Lkotlin/Function1;", "Lcd2/j1;", "Lkotlin/ParameterName;", "name", "interaction", "", "onCardInteraction", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lcd2/n1$j;Lkd3/b;Lfd2/b0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bd2.d */
/* loaded from: classes19.dex */
public final class C6419d {

    /* compiled from: NestedListingContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bd2.d$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7937n1.j f33407d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53434f1 f33408e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC40124b f33409f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f33410g;

        /* renamed from: h */
        public final /* synthetic */ LazyListState f33411h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74590v f33412i;

        /* compiled from: NestedListingContainer.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.nestedlisting.NestedListingContainerKt$NestedListingContainer$1$2$1$1$1", m123675f = "NestedListingContainer.kt", m123676l = {93}, m123677m = "invokeSuspend")
        /* renamed from: bd2.d$a$a, reason: collision with other inner class name */
        public static final class C89322a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f33413d;

            /* renamed from: e */
            public final /* synthetic */ LazyListState f33414e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89322a(LazyListState lazyListState, Continuation<? super C89322a> continuation) {
                super(2, continuation);
                this.f33414e = lazyListState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C89322a(this.f33414e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f33413d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    LazyListState lazyListState = this.f33414e;
                    this.f33413d = 1;
                    if (LazyListState.m7687H(lazyListState, 0, 0, this, 2, null) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89322a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public a(AbstractC7937n1.j jVar, InterfaceC53434f1 interfaceC53434f1, AbstractC40124b abstractC40124b, InterfaceC84103o0 interfaceC84103o0, LazyListState lazyListState, InterfaceC74590v interfaceC74590v) {
            this.f33407d = jVar;
            this.f33408e = interfaceC53434f1;
            this.f33409f = abstractC40124b;
            this.f33410g = interfaceC84103o0;
            this.f33411h = lazyListState;
            this.f33412i = interfaceC74590v;
        }

        /* renamed from: h */
        public static final Unit m27891h(InterfaceC53434f1 interfaceC53434f1, InterfaceC84103o0 interfaceC84103o0, AbstractC7937n1.j jVar, LazyListState lazyListState, InterfaceC74590v interfaceC74590v, int i14) {
            interfaceC53434f1.setIntValue(i14);
            C84086k.m264625d(interfaceC84103o0, null, null, new C89322a(lazyListState, null), 3, null);
            ShoppingListingContainer.ClickstreamAnalytics clickstreamAnalytics = jVar.getData().m214542a().get(i14).getClickstreamAnalytics();
            if (clickstreamAnalytics != null) {
                InterfaceC74590v.a.m234668b(interfaceC74590v, C57252b.f227242a.m178504a(clickstreamAnalytics), null, 2, null);
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m27892g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(7184748, i14, -1, "com.eg.shareduicomponents.lodging.nestedlisting.NestedListingContainer.<anonymous>.<anonymous> (NestedListingContainer.kt:84)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "RegionSearchTabsRow");
            List<EGDSTab> listM214543b = this.f33407d.getData().m214543b();
            int intValue = this.f33408e.getIntValue();
            AbstractC40124b abstractC40124b = this.f33409f;
            interfaceC3048a.mo12271u(-406350766);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f33408e) | interfaceC3048a.mo12203Q(this.f33410g) | interfaceC3048a.mo12268t(this.f33411h) | interfaceC3048a.mo12203Q(this.f33407d) | interfaceC3048a.mo12203Q(this.f33412i);
            final InterfaceC53434f1 interfaceC53434f1 = this.f33408e;
            final InterfaceC84103o0 interfaceC84103o0 = this.f33410g;
            final AbstractC7937n1.j jVar = this.f33407d;
            final LazyListState lazyListState = this.f33411h;
            final InterfaceC74590v interfaceC74590v = this.f33412i;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function1 function1 = new Function1() { // from class: bd2.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C6419d.a.m27891h(interfaceC53434f1, interfaceC84103o0, jVar, lazyListState, interfaceC74590v, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048a.mo12187I(function1);
                objMo12199O = function1;
            }
            interfaceC3048a.mo12262r();
            C6305f.m27639c(abstractC40124b, listM214543b, intValue, modifierM15206a, 0.0f, (Function1) objMo12199O, interfaceC3048a, AbstractC40124b.f156101e | 3072, 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m27892g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m27887c(Modifier modifier, @NotNull final AbstractC7937n1.j item, @NotNull final AbstractC40124b tabsStyle, @NotNull final AbstractC27003b0 carouselStyle, @NotNull final Function1<? super AbstractC7918j1, Unit> onCardInteraction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(tabsStyle, "tabsStyle");
        Intrinsics.checkNotNullParameter(carouselStyle, "carouselStyle");
        Intrinsics.checkNotNullParameter(onCardInteraction, "onCardInteraction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1868687818);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(item) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(tabsStyle) : interfaceC3048aMo12172C.mo12203Q(tabsStyle) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(carouselStyle) : interfaceC3048aMo12172C.mo12203Q(carouselStyle) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onCardInteraction) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i18 = i16;
        if ((i18 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1868687818, i18, -1, "com.eg.shareduicomponents.lodging.nestedlisting.NestedListingContainer (NestedListingContainer.kt:54)");
            }
            InterfaceC2006f1 interfaceC2006f1M32377m = C7888d1.m32377m(interfaceC3048aMo12172C, 0);
            float fM7346i = C1998d1.m7346i(interfaceC2006f1M32377m, EnumC42771t.Ltr);
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Object[] objArr = new Object[0];
            interfaceC3048aMo12172C.mo12271u(-250206689);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function0() { // from class: bd2.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C6419d.m27888d();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Object objM256795d = C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 3072, 6);
            InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
            InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objM256795d;
            LazyListState lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048a3, 0, 3);
            Object objMo12199O2 = interfaceC3048a3.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a3));
                interfaceC3048a3.mo12187I(c53498u);
                objMo12199O2 = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
            Modifier modifierM7347j = C1998d1.m7347j(C1882e.m6778d(C7888d1.m32388x(modifier4, fM7346i, interfaceC3048a3, i18 & 14), C18516a.f60310a.m46891G0(interfaceC3048a3, C18516a.f60311b), null, 2, null), interfaceC2006f1M32377m);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a3, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a3, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a3.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a3, modifierM7347j);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a3.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a3.mo12250n();
            if (interfaceC3048a3.getInserting()) {
                interfaceC3048a3.mo12213V(function0M14357a);
            } else {
                interfaceC3048a3.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a3);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            ContainerHeadingData headerData = item.getData().getHeaderData();
            interfaceC3048a3.mo12271u(-1545739603);
            if (headerData != null) {
                C75571p.m236822v(C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "RegionSearchHeader"), headerData, carouselStyle.getTitleTextStyle(), null, interfaceC3048a3, (AbstractC52073a.f208120e << 6) | 6, 8);
                interfaceC3048a3 = interfaceC3048a3;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a3.mo12262r();
            Modifier modifier5 = modifier4;
            C53482q.m167585a(C21585p.m63423d().m167645d(EGDSColorTheme.m63345b(C21575f.m63406e(interfaceC3048a3, 0), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, Color.INSTANCE.m13137g(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, -65537, 67108863, null)), C76975c.m241308e(7184748, true, new a(item, interfaceC53434f1, tabsStyle, coroutineScope, lazyListStateM7737c, tracking), interfaceC3048a3, 54), interfaceC3048a3, C53504v1.f214261i | 48);
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C7888d1.m32374j(interfaceC3048a3, 0)), interfaceC3048a3, 0);
            InterfaceC3048a interfaceC3048a4 = interfaceC3048a3;
            C27001a0.m80130I(null, item.getData().m214542a().get(interfaceC53434f1.getIntValue()), carouselStyle, 0, lazyListStateM7737c, false, C1998d1.m7340c(fM7346i, 0.0f, 2, null), onCardInteraction, interfaceC3048a4, (AbstractC52073a.f208120e << 6) | 3072 | ((i18 >> 3) & 896) | ((i18 << 9) & 29360128), 33);
            interfaceC3048a2 = interfaceC3048a4;
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bd2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C6419d.m27889e(modifier3, item, tabsStyle, carouselStyle, onCardInteraction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final InterfaceC53434f1 m27888d() {
        return C53473n2.m167575a(0);
    }

    /* renamed from: e */
    public static final Unit m27889e(Modifier modifier, AbstractC7937n1.j jVar, AbstractC40124b abstractC40124b, AbstractC27003b0 abstractC27003b0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m27887c(modifier, jVar, abstractC40124b, abstractC27003b0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
