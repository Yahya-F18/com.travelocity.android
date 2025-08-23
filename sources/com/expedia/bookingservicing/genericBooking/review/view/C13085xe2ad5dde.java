package com.expedia.bookingservicing.genericBooking.review.view;

import am1.BookingServicingReviewQueryViewInputs;
import am1.C1361i;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import c32.EnumC7468c;
import c52.FlightDetailsSheetData;
import com.expedia.bookingservicing.common.action.BookingServicingAction;
import com.expedia.bookingservicing.common.action.BookingServicingSearchInputs;
import com.expedia.bookingservicing.genericBooking.review.p102vm.ReviewVm;
import com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreenKt;
import com.expedia.bookingservicing.genericBooking.review.view.C13085xe2ad5dde;
import com.expediagroup.egds.tokens.C18518c;
import e52.C24064h;
import em1.AbstractC25168b;
import em1.C25169c;
import java.util.UUID;
import kl1.BookingServicingCardProperties;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import l62.C43117k1;
import l62.C43136t;
import l62.OneClickFareUpgradeDataHelper;
import ma.AbstractC46506w0;
import md0.BookingServicingAdditionalInformationFlightsInput;
import md0.BookingServicingAdditionalInformationInput;
import md0.BookingServicingDetailsFlightInput;
import md0.BookingServicingDetailsInput;
import md0.BookingServicingFlightInput;
import md0.BookingServicingReviewInput;
import md0.BookingServicingStrategyInput;
import md0.ContextInput;
import md0.EnumC47236cr;
import md0.EnumC47638eq;
import md0.EnumC49088lq;
import md0.FlightsDetailCriteriaInput;
import md3.AbstractC52077e;
import ml1.BookingServicingExtComponents;
import nl1.C55407h;
import ol1.C57911j;
import p211ej.InformationSectionFragment;
import p452nq.FlightsJourneySummaryLoadingQuery;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p662v4.C77246a;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import ql1.C62619m;
import re.BookingServicingCardFragment;
import re.BookingServicingClientActionFragment;
import re.BookingServicingFlightsTripSummaryCardFragment;
import re.BookingServicingStrategyType;
import rz2.C66892f0;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vj0.InterfaceC77835d;
import wz2.EnumC81214a;
import zl1.AbstractC87982b;

/* compiled from: BookingServicingReviewScreen.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreenKt$BookingServicingReviewScreen$1$1$1$2$2 */
/* loaded from: classes5.dex */
public final class C13085xe2ad5dde implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ C24064h $actionHandler;
    final /* synthetic */ InterfaceC53449i1<Boolean> $displayFlightsPriceSummary$delegate;
    final /* synthetic */ InterfaceC53426d3<AbstractC87982b> $externalComponentState$delegate;
    final /* synthetic */ BookingServicingSearchInputs $input;
    final /* synthetic */ Function1<BookingServicingAction, Unit> $onAction;
    final /* synthetic */ InterfaceC53449i1<UUID> $refreshKey$delegate;
    final /* synthetic */ InterfaceC77835d $signalProvider;
    final /* synthetic */ ReviewVm $vm;

    /* compiled from: BookingServicingReviewScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreenKt$BookingServicingReviewScreen$1$1$1$2$2$2, reason: invalid class name */
    public static final class AnonymousClass2 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ C24064h $actionHandler;
        final /* synthetic */ BookingServicingSearchInputs $input;
        final /* synthetic */ InterfaceC53449i1<UUID> $refreshKey$delegate;
        final /* synthetic */ ReviewVm $vm;

        public AnonymousClass2(ReviewVm reviewVm, InterfaceC53449i1<UUID> interfaceC53449i1, BookingServicingSearchInputs bookingServicingSearchInputs, C24064h c24064h) {
            this.$vm = reviewVm;
            this.$refreshKey$delegate = interfaceC53449i1;
            this.$input = bookingServicingSearchInputs;
            this.$actionHandler = c24064h;
        }

        private static final UUID invoke$lambda$1(InterfaceC53449i1<UUID> interfaceC53449i1) {
            return interfaceC53449i1.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$14$lambda$11$lambda$10(InterfaceC53426d3 interfaceC53426d3, ReviewVm reviewVm, EnumC7468c it) {
            FlightsJourneySummaryLoadingQuery.FlightsDetail flightsDetail;
            Intrinsics.checkNotNullParameter(it, "it");
            FlightsJourneySummaryLoadingQuery.Data data = (FlightsJourneySummaryLoadingQuery.Data) ((AbstractC76863d) interfaceC53426d3.getValue()).mo240752a();
            if (((data == null || (flightsDetail = data.getFlightsDetail()) == null) ? null : flightsDetail.getFlightsSelectedJourneyInformation()) == null) {
                reviewVm.onExtComponentStateChange(EnumC49088lq.f195162j, AbstractC87982b.a.f364118b);
            } else {
                reviewVm.onExtComponentStateChange(EnumC49088lq.f195162j, AbstractC87982b.c.f364120b);
            }
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$14$lambda$13$lambda$12(FlightDetailsSheetData it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invoke$lambda$14$lambda$5$lambda$4(ReviewVm reviewVm, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
            if (Intrinsics.m123810e(invoke$lambda$1(interfaceC53449i1), BookingServicingReviewScreenKt.C130831.AnonymousClass1.C894311.invoke$lambda$3(interfaceC53449i12))) {
                return false;
            }
            reviewVm.onExtComponentStateChange(EnumC49088lq.f195162j, AbstractC87982b.d.f364121b);
            interfaceC53449i1.setValue(BookingServicingReviewScreenKt.C130831.AnonymousClass1.C894311.invoke$lambda$3(interfaceC53449i12));
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invoke$lambda$14$lambda$7$lambda$6() {
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$14$lambda$9$lambda$8(ReviewVm reviewVm) {
            reviewVm.onExtComponentStateChange(EnumC49088lq.f195162j, AbstractC87982b.a.f364118b);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-216067738, i14, -1, "com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BookingServicingReviewScreen.kt:276)");
            }
            interfaceC3048a.mo12271u(1778933167);
            InterfaceC53449i1<UUID> interfaceC53449i1 = this.$refreshKey$delegate;
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(BookingServicingReviewScreenKt.C130831.AnonymousClass1.C894311.invoke$lambda$3(interfaceC53449i1), null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            Boolean bool = Boolean.TRUE;
            interfaceC3048a.mo12271u(1778936711);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$vm);
            ReviewVm reviewVm = this.$vm;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new C13086x305b26c6(reviewVm, null);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O2, interfaceC3048a, 6);
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
            BookingServicingSearchInputs bookingServicingSearchInputs = this.$input;
            C24064h c24064h = this.$actionHandler;
            final ReviewVm reviewVm2 = this.$vm;
            final InterfaceC53449i1<UUID> interfaceC53449i13 = this.$refreshKey$delegate;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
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
            interfaceC3048a.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C43117k1.class), interfaceC4101i1M258235a, null, null, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12221Z();
            C43117k1 c43117k1 = (C43117k1) abstractC4086d1M258242e;
            final InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(c43117k1.m135896K3(), null, null, null, interfaceC3048a, 0, 7);
            ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048a, 0);
            AbstractC46506w0.Companion companion3 = AbstractC46506w0.INSTANCE;
            AbstractC46506w0 abstractC46506w0M146519c = companion3.m146519c(bookingServicingSearchInputs != null ? bookingServicingSearchInputs.getObid() : null);
            String jcid = bookingServicingSearchInputs != null ? bookingServicingSearchInputs.getJcid() : null;
            if (jcid == null) {
                jcid = "";
            }
            AbstractC46506w0 abstractC46506w0M146519c2 = companion3.m146519c(new FlightsDetailCriteriaInput(null, null, null, null, null, jcid, null, null, abstractC46506w0M146519c, null, 735, null));
            interfaceC3048a.mo12271u(-566057618);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(reviewVm2);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: com.expedia.bookingservicing.genericBooking.review.view.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(C13085xe2ad5dde.AnonymousClass2.invoke$lambda$14$lambda$5$lambda$4(reviewVm2, interfaceC53449i12, interfaceC53449i13));
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            Function0 function0 = (Function0) objMo12199O3;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-566029008);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: com.expedia.bookingservicing.genericBooking.review.view.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(C13085xe2ad5dde.AnonymousClass2.invoke$lambda$14$lambda$7$lambda$6());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            Function0 function02 = (Function0) objMo12199O4;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-566026080);
            boolean zMo12203Q3 = interfaceC3048a.mo12203Q(reviewVm2);
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (zMo12203Q3 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function0() { // from class: com.expedia.bookingservicing.genericBooking.review.view.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C13085xe2ad5dde.AnonymousClass2.invoke$lambda$14$lambda$9$lambda$8(reviewVm2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            Function0 function03 = (Function0) objMo12199O5;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-566010072);
            boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC53426d3M242495c) | interfaceC3048a.mo12203Q(reviewVm2);
            Object objMo12199O6 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function1() { // from class: com.expedia.bookingservicing.genericBooking.review.view.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C13085xe2ad5dde.AnonymousClass2.invoke$lambda$14$lambda$11$lambda$10(interfaceC53426d3M242495c, reviewVm2, (EnumC7468c) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O6);
            }
            Function1 function1 = (Function1) objMo12199O6;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-565972119);
            Object objMo12199O7 = interfaceC3048a.mo12199O();
            if (objMo12199O7 == companion.m12453a()) {
                objMo12199O7 = new Function1() { // from class: com.expedia.bookingservicing.genericBooking.review.view.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C13085xe2ad5dde.AnonymousClass2.invoke$lambda$14$lambda$13$lambda$12((FlightDetailsSheetData) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O7);
            }
            interfaceC3048a.mo12262r();
            C43136t.m135948b(null, new OneClickFareUpgradeDataHelper(c24064h, null, abstractC46506w0M146519c2, null, null, null, function0, function02, function03, function1, contextInputM209675E, false, false, (Function1) objMo12199O7, null, null, 55354, null), null, c43117k1, interfaceC3048a, (OneClickFareUpgradeDataHelper.f172096q << 3) | (C43117k1.f171934y << 9), 5);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: BookingServicingReviewScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreenKt$BookingServicingReviewScreen$1$1$1$2$2$3, reason: invalid class name */
    public static final class AnonymousClass3 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ InterfaceC53426d3<AbstractC87982b> $externalComponentState$delegate;
        final /* synthetic */ BookingServicingSearchInputs $input;
        final /* synthetic */ Function1<BookingServicingAction, Unit> $onAction;
        final /* synthetic */ ReviewVm $vm;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(BookingServicingSearchInputs bookingServicingSearchInputs, Function1<? super BookingServicingAction, Unit> function1, ReviewVm reviewVm, InterfaceC53426d3<? extends AbstractC87982b> interfaceC53426d3) {
            this.$input = bookingServicingSearchInputs;
            this.$onAction = function1;
            this.$vm = reviewVm;
            this.$externalComponentState$delegate = interfaceC53426d3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, ReviewVm reviewVm, BookingServicingClientActionFragment action) {
            Intrinsics.checkNotNullParameter(action, "action");
            function1.invoke(reviewVm.handleAction(action));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(ReviewVm reviewVm, BookingServicingFlightsTripSummaryCardFragment bookingServicingFlightsTripSummaryCardFragment) {
            reviewVm.onExtComponentStateChange(EnumC49088lq.f195160h, AbstractC87982b.c.f364120b);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1265955687, i14, -1, "com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BookingServicingReviewScreen.kt:184)");
            }
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            BookingServicingSearchInputs bookingServicingSearchInputs = this.$input;
            AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(bookingServicingSearchInputs != null ? bookingServicingSearchInputs.getObid() : null);
            BookingServicingSearchInputs bookingServicingSearchInputs2 = this.$input;
            String tripId = bookingServicingSearchInputs2 != null ? bookingServicingSearchInputs2.getTripId() : null;
            if (tripId == null) {
                tripId = "";
            }
            BookingServicingDetailsInput bookingServicingDetailsInput = new BookingServicingDetailsInput(companion.m146519c(new BookingServicingDetailsFlightInput(null, abstractC46506w0M146519c, tripId, null, null, 25, null)));
            EnumC47638eq enumC47638eq = EnumC47638eq.f190583g;
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
            boolean zM123810e = Intrinsics.m123810e(BookingServicingReviewScreenKt.C130831.AnonymousClass1.C894311.invoke$lambda$14$lambda$10(this.$externalComponentState$delegate), AbstractC87982b.d.f364121b);
            final ReviewVm reviewVm = this.$vm;
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-1210312918, true, new Function3<Throwable, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreenKt.BookingServicingReviewScreen.1.1.1.2.2.3.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(th4, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(Throwable it, InterfaceC3048a interfaceC3048a2, int i15) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1210312918, i15, -1, "com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BookingServicingReviewScreen.kt:205)");
                    }
                    reviewVm.onExtComponentStateChange(EnumC49088lq.f195160h, AbstractC87982b.c.f364120b);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54);
            interfaceC3048a.mo12271u(1778747127);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$onAction) | interfaceC3048a.mo12203Q(this.$vm);
            final Function1<BookingServicingAction, Unit> function1 = this.$onAction;
            final ReviewVm reviewVm2 = this.$vm;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.bookingservicing.genericBooking.review.view.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C13085xe2ad5dde.AnonymousClass3.invoke$lambda$1$lambda$0(function1, reviewVm2, (BookingServicingClientActionFragment) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function12 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1778750814);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$vm);
            final ReviewVm reviewVm3 = this.$vm;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.bookingservicing.genericBooking.review.view.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C13085xe2ad5dde.AnonymousClass3.invoke$lambda$3$lambda$2(reviewVm3, (BookingServicingFlightsTripSummaryCardFragment) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C55407h.m172530b(null, bookingServicingDetailsInput, enumC47638eq, null, null, null, false, interfaceC76973aM241308e, null, null, modifierM7350m, zM123810e, function12, (Function1) objMo12199O2, interfaceC3048a, 12583296, 0, 889);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: BookingServicingReviewScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreenKt$BookingServicingReviewScreen$1$1$1$2$2$4, reason: invalid class name */
    public static final class AnonymousClass4 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ InterfaceC53426d3<AbstractC87982b> $externalComponentState$delegate;
        final /* synthetic */ BookingServicingSearchInputs $input;
        final /* synthetic */ ReviewVm $vm;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass4(BookingServicingSearchInputs bookingServicingSearchInputs, ReviewVm reviewVm, InterfaceC53426d3<? extends AbstractC87982b> interfaceC53426d3) {
            this.$input = bookingServicingSearchInputs;
            this.$vm = reviewVm;
            this.$externalComponentState$delegate = interfaceC53426d3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ReviewVm reviewVm, BookingServicingCardFragment bookingServicingCardFragment) {
            reviewVm.onExtComponentStateChange(EnumC49088lq.f195163k, AbstractC87982b.c.f364120b);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1546988184, i14, -1, "com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BookingServicingReviewScreen.kt:213)");
            }
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            BookingServicingSearchInputs bookingServicingSearchInputs = this.$input;
            AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(bookingServicingSearchInputs != null ? bookingServicingSearchInputs.getObid() : null);
            BookingServicingSearchInputs bookingServicingSearchInputs2 = this.$input;
            String tripId = bookingServicingSearchInputs2 != null ? bookingServicingSearchInputs2.getTripId() : null;
            if (tripId == null) {
                tripId = "";
            }
            BookingServicingDetailsInput bookingServicingDetailsInput = new BookingServicingDetailsInput(companion.m146519c(new BookingServicingDetailsFlightInput(null, abstractC46506w0M146519c, tripId, null, null, 25, null)));
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
            BookingServicingCardProperties bookingServicingCardProperties = new BookingServicingCardProperties(null, AbstractC52077e.g.f208213b);
            boolean zM123810e = Intrinsics.m123810e(BookingServicingReviewScreenKt.C130831.AnonymousClass1.C894311.invoke$lambda$14$lambda$10(this.$externalComponentState$delegate), AbstractC87982b.d.f364121b);
            final ReviewVm reviewVm = this.$vm;
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(789918955, true, new Function3<Throwable, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreenKt.BookingServicingReviewScreen.1.1.1.2.2.4.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(th4, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(Throwable it, InterfaceC3048a interfaceC3048a2, int i15) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(789918955, i15, -1, "com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BookingServicingReviewScreen.kt:236)");
                    }
                    reviewVm.onExtComponentStateChange(EnumC49088lq.f195163k, AbstractC87982b.c.f364120b);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54);
            interfaceC3048a.mo12271u(1778824250);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$vm);
            final ReviewVm reviewVm2 = this.$vm;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.bookingservicing.genericBooking.review.view.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C13085xe2ad5dde.AnonymousClass4.invoke$lambda$1$lambda$0(reviewVm2, (BookingServicingCardFragment) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C57911j.m181130b(null, bookingServicingDetailsInput, null, null, null, false, interfaceC76973aM241308e, null, null, modifierM7350m, bookingServicingCardProperties, zM123810e, (Function1) objMo12199O, interfaceC3048a, 1572864, BookingServicingCardProperties.f158614c, 445);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: BookingServicingReviewScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreenKt$BookingServicingReviewScreen$1$1$1$2$2$5, reason: invalid class name */
    public static final class AnonymousClass5 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ InterfaceC53426d3<AbstractC87982b> $externalComponentState$delegate;
        final /* synthetic */ BookingServicingSearchInputs $input;
        final /* synthetic */ ReviewVm $vm;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass5(BookingServicingSearchInputs bookingServicingSearchInputs, ReviewVm reviewVm, InterfaceC53426d3<? extends AbstractC87982b> interfaceC53426d3) {
            this.$input = bookingServicingSearchInputs;
            this.$vm = reviewVm;
            this.$externalComponentState$delegate = interfaceC53426d3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ReviewVm reviewVm, InformationSectionFragment informationSectionFragment) {
            reviewVm.onExtComponentStateChange(EnumC49088lq.f195159g, AbstractC87982b.c.f364120b);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            EnumC47236cr flow;
            BookingServicingStrategyType strategyType;
            BookingServicingStrategyType strategyType2;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-64964759, i14, -1, "com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BookingServicingReviewScreen.kt:244)");
            }
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            BookingServicingSearchInputs bookingServicingSearchInputs = this.$input;
            BookingServicingAdditionalInformationInput bookingServicingAdditionalInformationInput = new BookingServicingAdditionalInformationInput(companion.m146519c(new BookingServicingAdditionalInformationFlightsInput(null, companion.m146519c(bookingServicingSearchInputs != null ? bookingServicingSearchInputs.getObid() : null), null, null, null, 29, null)));
            BookingServicingSearchInputs bookingServicingSearchInputs2 = this.$input;
            if (bookingServicingSearchInputs2 == null || (strategyType2 = bookingServicingSearchInputs2.getStrategyType()) == null || (flow = strategyType2.getFlow()) == null) {
                flow = EnumC47236cr.f189343h;
            }
            EnumC47236cr enumC47236cr = flow;
            BookingServicingSearchInputs bookingServicingSearchInputs3 = this.$input;
            BookingServicingStrategyInput bookingServicingStrategyInput = new BookingServicingStrategyInput(enumC47236cr, companion.m146519c((bookingServicingSearchInputs3 == null || (strategyType = bookingServicingSearchInputs3.getStrategyType()) == null) ? null : strategyType.getIntent()), null, 4, null);
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
            AbstractC52077e.g gVar = AbstractC52077e.g.f208213b;
            boolean zM123810e = Intrinsics.m123810e(BookingServicingReviewScreenKt.C130831.AnonymousClass1.C894311.invoke$lambda$14$lambda$10(this.$externalComponentState$delegate), AbstractC87982b.d.f364121b);
            final ReviewVm reviewVm = this.$vm;
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-1686421763, true, new Function3<Throwable, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreenKt.BookingServicingReviewScreen.1.1.1.2.2.5.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(th4, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(Throwable it, InterfaceC3048a interfaceC3048a2, int i15) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1686421763, i15, -1, "com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BookingServicingReviewScreen.kt:268)");
                    }
                    reviewVm.onExtComponentStateChange(EnumC49088lq.f195159g, AbstractC87982b.c.f364120b);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54);
            interfaceC3048a.mo12271u(1778901694);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$vm);
            final ReviewVm reviewVm2 = this.$vm;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.bookingservicing.genericBooking.review.view.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C13085xe2ad5dde.AnonymousClass5.invoke$lambda$1$lambda$0(reviewVm2, (InformationSectionFragment) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C62619m.m194898b(null, bookingServicingAdditionalInformationInput, bookingServicingStrategyInput, null, null, null, false, interfaceC76973aM241308e, null, null, modifierM7350m, gVar, zM123810e, (Function1) objMo12199O, interfaceC3048a, 12582912, AbstractC52077e.g.f208222k << 3, 889);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C13085xe2ad5dde(BookingServicingSearchInputs bookingServicingSearchInputs, ReviewVm reviewVm, Function1<? super BookingServicingAction, Unit> function1, InterfaceC77835d interfaceC77835d, InterfaceC53426d3<? extends AbstractC87982b> interfaceC53426d3, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<UUID> interfaceC53449i12, C24064h c24064h) {
        this.$input = bookingServicingSearchInputs;
        this.$vm = reviewVm;
        this.$onAction = function1;
        this.$signalProvider = interfaceC77835d;
        this.$externalComponentState$delegate = interfaceC53426d3;
        this.$displayFlightsPriceSummary$delegate = interfaceC53449i1;
        this.$refreshKey$delegate = interfaceC53449i12;
        this.$actionHandler = c24064h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function1 function1, ReviewVm reviewVm, BookingServicingClientActionFragment action) {
        Intrinsics.checkNotNullParameter(action, "action");
        function1.invoke(reviewVm.handleAction(action));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(ReviewVm reviewVm, Function1 function1, InterfaceC77835d interfaceC77835d, InterfaceC53449i1 interfaceC53449i1) {
        if (reviewVm.getCanRetryQuery()) {
            reviewVm.onQueryRetry();
            interfaceC53449i1.setValue(UUID.randomUUID());
            interfaceC77835d.publish(new C25169c(null, AbstractC25168b.a.f90547a, 1, null));
        } else {
            function1.invoke(BookingServicingAction.BackToSearch.INSTANCE);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
        EnumC47236cr flow;
        BookingServicingStrategyType strategyType;
        BookingServicingStrategyType strategyType2;
        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1911049377, i14, -1, "com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BookingServicingReviewScreen.kt:144)");
        }
        BookingServicingSearchInputs bookingServicingSearchInputs = this.$input;
        if (bookingServicingSearchInputs == null || (strategyType2 = bookingServicingSearchInputs.getStrategyType()) == null || (flow = strategyType2.getFlow()) == null) {
            flow = EnumC47236cr.f189343h;
        }
        EnumC47236cr enumC47236cr = flow;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        BookingServicingSearchInputs bookingServicingSearchInputs2 = this.$input;
        BookingServicingStrategyInput bookingServicingStrategyInput = new BookingServicingStrategyInput(enumC47236cr, companion.m146519c((bookingServicingSearchInputs2 == null || (strategyType = bookingServicingSearchInputs2.getStrategyType()) == null) ? null : strategyType.getIntent()), null, 4, null);
        BookingServicingSearchInputs bookingServicingSearchInputs3 = this.$input;
        BookingServicingReviewQueryViewInputs bookingServicingReviewQueryViewInputs = new BookingServicingReviewQueryViewInputs(bookingServicingStrategyInput, new BookingServicingReviewInput(companion.m146519c(new BookingServicingFlightInput(null, companion.m146519c(bookingServicingSearchInputs3 != null ? bookingServicingSearchInputs3.getObid() : null), null, null, null, null, 61, null)), null, 2, null), EnumC81214a.f335355e, EnumC76865f.f311914f);
        Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
        AbstractC87982b abstractC87982bInvoke$lambda$14$lambda$10 = BookingServicingReviewScreenKt.C130831.AnonymousClass1.C894311.invoke$lambda$14$lambda$10(this.$externalComponentState$delegate);
        final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$displayFlightsPriceSummary$delegate;
        BookingServicingExtComponents bookingServicingExtComponents = new BookingServicingExtComponents(C76975c.m241308e(-1698091163, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreenKt$BookingServicingReviewScreen$1$1$1$2$2.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                    interfaceC3048a2.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1698091163, i15, -1, "com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BookingServicingReviewScreen.kt:181)");
                }
                BookingServicingReviewScreenKt.C130831.AnonymousClass1.C894311.invoke$lambda$14$lambda$9(interfaceC53449i1, true);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54), C76975c.m241308e(-216067738, true, new AnonymousClass2(this.$vm, this.$refreshKey$delegate, this.$input, this.$actionHandler), interfaceC3048a, 54), C76975c.m241308e(1265955687, true, new AnonymousClass3(this.$input, this.$onAction, this.$vm, this.$externalComponentState$delegate), interfaceC3048a, 54), C76975c.m241308e(-1546988184, true, new AnonymousClass4(this.$input, this.$vm, this.$externalComponentState$delegate), interfaceC3048a, 54), C76975c.m241308e(-64964759, true, new AnonymousClass5(this.$input, this.$vm, this.$externalComponentState$delegate), interfaceC3048a, 54));
        ReviewVm reviewVm = this.$vm;
        interfaceC3048a.mo12271u(-284633288);
        boolean zMo12268t = interfaceC3048a.mo12268t(this.$onAction) | interfaceC3048a.mo12203Q(this.$vm);
        final Function1<BookingServicingAction, Unit> function1 = this.$onAction;
        final ReviewVm reviewVm2 = this.$vm;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.bookingservicing.genericBooking.review.view.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C13085xe2ad5dde.invoke$lambda$1$lambda$0(function1, reviewVm2, (BookingServicingClientActionFragment) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function1 function12 = (Function1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-284623231);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$vm) | interfaceC3048a.mo12268t(this.$onAction) | interfaceC3048a.mo12203Q(this.$signalProvider);
        final ReviewVm reviewVm3 = this.$vm;
        final Function1<BookingServicingAction, Unit> function13 = this.$onAction;
        final InterfaceC77835d interfaceC77835d = this.$signalProvider;
        final InterfaceC53449i1<UUID> interfaceC53449i12 = this.$refreshKey$delegate;
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function0() { // from class: com.expedia.bookingservicing.genericBooking.review.view.h
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C13085xe2ad5dde.invoke$lambda$3$lambda$2(reviewVm3, function13, interfaceC77835d, interfaceC53449i12);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C1361i.m4337h(bookingServicingReviewQueryViewInputs, reviewVm, modifierM7350m, null, null, function12, null, null, bookingServicingExtComponents, abstractC87982bInvoke$lambda$14$lambda$10, (Function0) objMo12199O2, null, null, interfaceC3048a, (BookingServicingExtComponents.f210325f << 24) | (AbstractC87982b.f364117a << 27), 0, 6360);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
