package com.expedia.bookings.nextclick;

import android.content.Context;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.material.C2773l2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import db3.C21574e;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C90424k;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import w62.AbstractC78922j;
import w62.C78934v;
import w62.NextClickExpConfiguration;
import yt.PropertyTypesOffersQuery;

/* compiled from: NextClickExperienceActivity.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/nextclick/NextClickExperienceViewModel;", "viewModel", "Lw62/i;", "nextClickExpConfiguration", "", "propertyType", "", "PropertyTypesOffersQueryDataResponseHandler", "(Lcom/expedia/bookings/nextclick/NextClickExperienceViewModel;Lw62/i;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class NextClickExperienceActivityKt {
    public static final void PropertyTypesOffersQueryDataResponseHandler(@NotNull final NextClickExperienceViewModel viewModel, @NotNull final NextClickExpConfiguration nextClickExpConfiguration, @NotNull final String propertyType, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(nextClickExpConfiguration, "nextClickExpConfiguration");
        Intrinsics.checkNotNullParameter(propertyType, "propertyType");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1307534152);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(nextClickExpConfiguration) : interfaceC3048aMo12172C.mo12203Q(nextClickExpConfiguration) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(propertyType) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1307534152, i15, -1, "com.expedia.bookings.nextclick.PropertyTypesOffersQueryDataResponseHandler (NextClickExperienceActivity.kt:87)");
            }
            InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(viewModel.getState(), null, interfaceC3048aMo12172C, 0, 1);
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            AbstractC76863d abstractC76863d = (AbstractC76863d) interfaceC53426d3M167615b.getValue();
            if (abstractC76863d instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(949459182);
                PropertyTypesOffersQuery.PropertyTypesOffers eVarM270339a = ((PropertyTypesOffersQuery.Data) ((AbstractC76863d.Success) abstractC76863d).mo240752a()).getPropertyTypesOffers();
                if (eVarM270339a != null) {
                    interfaceC3048aMo12172C.mo12271u(406132159);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(viewModel) | interfaceC3048aMo12172C.mo12203Q(context);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: com.expedia.bookings.nextclick.a
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return NextClickExperienceActivityKt.m41434x3d797406(viewModel, context, (AbstractC78922j) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C78934v.m247795l(eVarM270339a, nextClickExpConfiguration, (Function1) objMo12199O, interfaceC3048aMo12172C, PropertyTypesOffersQuery.PropertyTypesOffers.f355139d | (NextClickExpConfiguration.f323871j << 3) | (i15 & 112), 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC76863d instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(949879108);
                InterfaceC3070c interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
                Modifier modifierM15206a = C3519q2.m15206a(C1882e.m6778d(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), C21574e.f74567a.m63399a(interfaceC3048aMo12172C, C21574e.f74568b).m11277c(), null, 2, null), "PROGRESS_INDICATOR");
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                C2773l2.m10966b(null, 0L, 0.0f, 0L, 0, interfaceC3048aMo12172C, 0, 31);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(abstractC76863d instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(584816048);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(950253619);
                InterfaceC3070c interfaceC3070cM12802e2 = InterfaceC3070c.INSTANCE.m12802e();
                Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), C21574e.f74567a.m63399a(interfaceC3048aMo12172C, C21574e.f74568b).m11277c(), null, 2, null);
                InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(interfaceC3070cM12802e2, false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                C2024l c2024l2 = C2024l.f10204a;
                interfaceC3048aMo12172C.mo12271u(406159341);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(viewModel) | ((i15 & 896) == 256);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.bookings.nextclick.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NextClickExperienceActivityKt.m41435xe09d830c(viewModel, propertyType);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                Function0 function0 = (Function0) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(406163924);
                boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(viewModel) | interfaceC3048aMo12172C.mo12203Q(context);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: com.expedia.bookings.nextclick.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NextClickExperienceActivityKt.m41436xc930654c(viewModel, context);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90424k.m168765e(function0, (Function0) objMo12199O3, interfaceC3048aMo12172C, 0, 0);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.nextclick.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NextClickExperienceActivityKt.PropertyTypesOffersQueryDataResponseHandler$lambda$9(viewModel, nextClickExpConfiguration, propertyType, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: PropertyTypesOffersQueryDataResponseHandler$lambda$2$lambda$1$lambda$0 */
    public static final Unit m41434x3d797406(NextClickExperienceViewModel nextClickExperienceViewModel, Context context, AbstractC78922j action) {
        Intrinsics.checkNotNullParameter(action, "action");
        nextClickExperienceViewModel.handleAction(context, action);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: PropertyTypesOffersQueryDataResponseHandler$lambda$8$lambda$5$lambda$4 */
    public static final Unit m41435xe09d830c(NextClickExperienceViewModel nextClickExperienceViewModel, String str) {
        nextClickExperienceViewModel.requestPropertyTypesOffers(str);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: PropertyTypesOffersQueryDataResponseHandler$lambda$8$lambda$7$lambda$6 */
    public static final Unit m41436xc930654c(NextClickExperienceViewModel nextClickExperienceViewModel, Context context) {
        nextClickExperienceViewModel.handleAction(context, new AbstractC78922j.Close(null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PropertyTypesOffersQueryDataResponseHandler$lambda$9(NextClickExperienceViewModel nextClickExperienceViewModel, NextClickExpConfiguration c78921i, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        PropertyTypesOffersQueryDataResponseHandler(nextClickExperienceViewModel, c78921i, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
