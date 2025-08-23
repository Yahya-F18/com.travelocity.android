package ph3;

import android.content.Context;
import androidx.compose.foundation.layout.C1995c2;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import com.expedia.bookings.androidcommon.pos.IPointOfSale;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.experiences.searchentry.C18541R;
import ih3.CarsDeepLinkParam;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.CarSearchCriteriaInput;
import mh3.C52263a;
import mh3.CarsSearchFormParser;
import nz2.C56437c;
import oo2.AbstractC58143i;
import oo2.C58144i0;
import oo2.CarSearchParams;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import ph3.C60075d;
import sh3.InterfaceC68756a;
import th3.C72585a;

/* compiled from: CarsSearchFormScreen.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lsh3/a;", "router", "Lih3/a;", "deepLinkParam", "Lkotlin/Function1;", "", "onParamUpdate", "Lmh3/b;", "parser", "b", "(Lsh3/a;Lih3/a;Lkotlin/jvm/functions/Function1;Lmh3/b;Landroidx/compose/runtime/a;I)V", "search-entry_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ph3.d */
/* loaded from: classes7.dex */
public final class C60075d {

    /* compiled from: CarsSearchFormScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ph3.d$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CarsDeepLinkParam f238862d;

        /* renamed from: e */
        public final /* synthetic */ IPointOfSale f238863e;

        /* renamed from: f */
        public final /* synthetic */ Context f238864f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC68756a f238865g;

        /* renamed from: h */
        public final /* synthetic */ Function1<CarsDeepLinkParam, Unit> f238866h;

        /* renamed from: i */
        public final /* synthetic */ CarsSearchFormParser f238867i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(CarsDeepLinkParam carsDeepLinkParam, IPointOfSale iPointOfSale, Context context, InterfaceC68756a interfaceC68756a, Function1<? super CarsDeepLinkParam, Unit> function1, CarsSearchFormParser carsSearchFormParser) {
            this.f238862d = carsDeepLinkParam;
            this.f238863e = iPointOfSale;
            this.f238864f = context;
            this.f238865g = interfaceC68756a;
            this.f238866h = function1;
            this.f238867i = carsSearchFormParser;
        }

        /* renamed from: i */
        public static final Unit m187609i(InterfaceC68756a interfaceC68756a, Context context) {
            interfaceC68756a.mo171635b(context);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m187610k(IPointOfSale iPointOfSale, Function1 function1, InterfaceC68756a interfaceC68756a, Context context, CarsSearchFormParser carsSearchFormParser, AbstractC58143i carsAction) {
            Intrinsics.checkNotNullParameter(carsAction, "carsAction");
            if (carsAction instanceof AbstractC58143i.a) {
                CarSearchParams carsSearchParams = ((AbstractC58143i.a) carsAction).getCarsSearchParams();
                String dateFormat = iPointOfSale.getDateFormat();
                Intrinsics.checkNotNullExpressionValue(dateFormat, "getDateFormat(...)");
                CarsDeepLinkParam carsDeepLinkParamM164372g = C52263a.m164372g(carsSearchParams, dateFormat);
                function1.invoke(carsDeepLinkParamM164372g);
                interfaceC68756a.mo171634a(context, String.valueOf(carsSearchFormParser.m164375b(carsDeepLinkParamM164372g)));
            } else if (!Intrinsics.m123810e(carsAction, AbstractC58143i.b.f231260a) && !Intrinsics.m123810e(carsAction, AbstractC58143i.c.f231261a)) {
                throw new NoWhenBranchMatchedException();
            }
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m187611h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-143489048, i14, -1, "com.experiences.searchentry.containers.searchform.ui.CarsSearchFormScreen.<anonymous> (CarsSearchFormScreen.kt:30)");
            }
            CarsDeepLinkParam carsDeepLinkParam = this.f238862d;
            CarSearchCriteriaInput carSearchCriteriaInputM164373h = carsDeepLinkParam != null ? C52263a.m164373h(carsDeepLinkParam, this.f238863e) : null;
            String string = this.f238864f.getString(C18541R.string.toolbar_label_car);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Modifier modifierM7308f = C1995c2.m7308f(Modifier.INSTANCE);
            interfaceC3048a.mo12271u(917434000);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f238865g) | interfaceC3048a.mo12203Q(this.f238864f);
            final InterfaceC68756a interfaceC68756a = this.f238865g;
            final Context context = this.f238864f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ph3.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C60075d.a.m187609i(interfaceC68756a, context);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(917411303);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f238863e) | interfaceC3048a.mo12268t(this.f238866h) | interfaceC3048a.mo12203Q(this.f238865g) | interfaceC3048a.mo12203Q(this.f238864f) | interfaceC3048a.mo12203Q(this.f238867i);
            final IPointOfSale iPointOfSale = this.f238863e;
            final Function1<CarsDeepLinkParam, Unit> function1 = this.f238866h;
            final InterfaceC68756a interfaceC68756a2 = this.f238865g;
            final Context context2 = this.f238864f;
            final CarsSearchFormParser carsSearchFormParser = this.f238867i;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                Function1 function12 = new Function1() { // from class: ph3.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C60075d.a.m187610k(iPointOfSale, function1, interfaceC68756a2, context2, carsSearchFormParser, (AbstractC58143i) obj);
                    }
                };
                interfaceC3048a.mo12187I(function12);
                objMo12199O2 = function12;
            }
            interfaceC3048a.mo12262r();
            C58144i0.m181940z(modifierM7308f, carSearchCriteriaInputM164373h, null, string, false, false, null, null, null, function0, (Function1) objMo12199O2, interfaceC3048a, 0, 0, TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m187611h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m187605b(@NotNull final InterfaceC68756a router, final CarsDeepLinkParam carsDeepLinkParam, @NotNull final Function1<? super CarsDeepLinkParam, Unit> onParamUpdate, @NotNull final CarsSearchFormParser parser, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(router, "router");
        Intrinsics.checkNotNullParameter(onParamUpdate, "onParamUpdate");
        Intrinsics.checkNotNullParameter(parser, "parser");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1580196010);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(router) : interfaceC3048aMo12172C.mo12203Q(router) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(carsDeepLinkParam) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onParamUpdate) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(parser) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1580196010, i15, -1, "com.experiences.searchentry.containers.searchform.ui.CarsSearchFormScreen (CarsSearchFormScreen.kt:23)");
            }
            C56437c.m175771c(C72585a.m228698a("car_search_form", "car_search_form_screen", interfaceC3048aMo12172C, 54), C76975c.m241308e(-143489048, true, new a(carsDeepLinkParam, parser.getPointOfSaleSource().getPointOfSale(), (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), router, onParamUpdate, parser), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ViewMetadata.f35027d | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ph3.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60075d.m187606c(router, carsDeepLinkParam, onParamUpdate, parser, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m187606c(InterfaceC68756a interfaceC68756a, CarsDeepLinkParam carsDeepLinkParam, Function1 function1, CarsSearchFormParser carsSearchFormParser, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m187605b(interfaceC68756a, carsDeepLinkParam, function1, carsSearchFormParser, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
