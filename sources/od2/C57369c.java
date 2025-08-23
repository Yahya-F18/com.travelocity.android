package od2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.AbstractC7918j1;
import cd2.AbstractC7937n1;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.google.android.gms.auth.api.phone.IncomingCallRetriever;
import du3.C23268a;
import ke.ImpressionTrackingFragment;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p519pv.PropertyListingFlexibleDateSearchCardFragment;
import qr1.C62959d;
import qr1.C62963h;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: LodgingFlexibleDateSearchCard.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a5\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcd2/n1$b;", "item", "Lkotlin/Function1;", "Lcd2/j1$m;", "", "interaction", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lcd2/n1$b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: od2.c */
/* loaded from: classes19.dex */
public final class C57369c {

    /* compiled from: LodgingFlexibleDateSearchCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.flexiblesearch.LodgingFlexibleDateSearchCardKt$LodgingFlexibleDateSearchCard$2$1", m123675f = "LodgingFlexibleDateSearchCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: od2.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f227980d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC7937n1.b f227981e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f227982f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC7937n1.b bVar, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f227981e = bVar;
            this.f227982f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f227981e, this.f227982f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f227980d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ImpressionTrackingFragment impressionTracking = this.f227981e.getData().getImpressionTracking();
            if (impressionTracking != null) {
                InterfaceC74590v.a.m234672f(this.f227982f, impressionTracking.getReferrerId(), impressionTracking.getLinkName(), null, null, 12, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: c */
    public static final void m179146c(Modifier modifier, @NotNull final AbstractC7937n1.b item, @NotNull final Function1<? super AbstractC7918j1.m, Unit> interaction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        C18518c c18518c;
        int i17;
        boolean z14;
        Modifier modifier3;
        int i18;
        int i19;
        final Modifier modifier4;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1772946145);
        int i24 = i15 & 1;
        if (i24 != 0) {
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 256 : 128;
        }
        int i25 = i16;
        if ((i25 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier4 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            Modifier modifier5 = i24 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1772946145, i25, -1, "com.eg.shareduicomponents.lodging.propertyListing.flexiblesearch.LodgingFlexibleDateSearchCard (LodgingFlexibleDateSearchCard.kt:42)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier modifierM7573h = C2043r1.m7573h(modifier5, 0.0f, 1, null);
            C18518c c18518c2 = C18518c.f60317a;
            int i26 = C18518c.f60318b;
            Modifier modifierM7349l = C1998d1.m7349l(modifierM7573h, c18518c2.m48120B5(interfaceC3048aMo12172C, i26), c18518c2.m48152F5(interfaceC3048aMo12172C, i26));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7421b(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7349l);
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
            Icon icon = item.getData().getIcon();
            interfaceC3048aMo12172C.mo12271u(351833749);
            if (icon == null) {
                c18518c = c18518c2;
                i17 = i26;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                z14 = true;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                c18518c = c18518c2;
                i17 = i26;
                z14 = true;
                C62963h.m195963d(C3519q2.m15206a(Modifier.INSTANCE, "ICON"), C62963h.m195969j(icon, null, null, 3, null), null, null, null, null, interfaceC3048a2, (C62959d.f251130g << 3) | 6, 60);
            }
            interfaceC3048a2.mo12262r();
            String heading = item.getData().getHeading();
            interfaceC3048a2.mo12271u(351840470);
            if (heading == null) {
                modifier3 = modifier5;
                i18 = i25;
                i19 = 256;
            } else {
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                modifier3 = modifier5;
                i18 = i25;
                i19 = 256;
                C18400a1.m45686b(heading, AbstractC52077e.g.f208213b, C3519q2.m15206a(Modifier.INSTANCE, "HEADING"), null, false, null, C33519j.m99518h(C33519j.INSTANCE.m99525a()), 0, interfaceC3048a3, (AbstractC52077e.g.f208222k << 3) | 384, 184);
                interfaceC3048a2 = interfaceC3048a3;
            }
            interfaceC3048a2.mo12262r();
            String message = item.getData().getMessage();
            interfaceC3048a2.mo12271u(351850199);
            if (message != null) {
                InterfaceC3048a interfaceC3048a4 = interfaceC3048a2;
                C18400a1.m45686b(message, AbstractC52077e.p.f208300b, C3519q2.m15206a(Modifier.INSTANCE, IncomingCallRetriever.ACTIVITY_RESULT_INTENT_EXTRA_MESSAGE), null, false, null, null, C33519j.INSTANCE.m99525a(), interfaceC3048a4, (AbstractC52077e.p.f208309k << 3) | 384, Constants.SWIPE_MIN_DISTANCE);
                interfaceC3048a2 = interfaceC3048a4;
            }
            interfaceC3048a2.mo12262r();
            String changeDatesButtonTitle = item.getData().getChangeDatesButtonTitle();
            interfaceC3048a2.mo12271u(351861056);
            if (changeDatesButtonTitle != null) {
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48128C5(interfaceC3048a2, i17)), interfaceC3048a2, 0);
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Secondary(EnumC82438h.f340252f), null, changeDatesButtonTitle, false, false, false, null, 122, null);
                interfaceC3048a2.mo12271u(1828126180);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(item) | ((i18 & 896) == i19 ? z14 : false) | interfaceC3048a2.mo12203Q(tracking);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: od2.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C57369c.m179147d(interaction, item, tracking);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                InterfaceC3048a interfaceC3048a5 = interfaceC3048a2;
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, C3519q2.m15206a(companion2, "CHANGE_DATES_BUTTON"), null, interfaceC3048a5, 384, 8);
                interfaceC3048a2 = interfaceC3048a5;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            Boolean bool = Boolean.TRUE;
            interfaceC3048a2.mo12271u(-1804844757);
            boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(item) | interfaceC3048a2.mo12203Q(tracking);
            Object objMo12199O2 = interfaceC3048a2.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new a(item, tracking, null);
                interfaceC3048a2.mo12187I(objMo12199O2);
            }
            interfaceC3048a2.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O2, interfaceC3048a2, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier4 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: od2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57369c.m179148e(modifier4, item, interaction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m179147d(Function1 function1, AbstractC7937n1.b bVar, InterfaceC74590v interfaceC74590v) {
        function1.invoke(AbstractC7918j1.m.f40620c);
        PropertyListingFlexibleDateSearchCardFragment.Analytics changeDatesButtonClickTracking = bVar.getData().getChangeDatesButtonClickTracking();
        if (changeDatesButtonClickTracking != null) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, changeDatesButtonClickTracking.getReferrerId(), changeDatesButtonClickTracking.getLinkName(), null, null, 12, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m179148e(Modifier modifier, AbstractC7937n1.b bVar, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m179146c(modifier, bVar, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
