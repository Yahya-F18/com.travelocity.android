package com.expedia.bookingservicing.genericBooking.review.view;

import android.content.Context;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import b52.C6041o;
import c32.EnumC7466a;
import com.expedia.bookingservicing.common.action.BookingServicingAction;
import com.expedia.bookingservicing.common.action.BookingServicingSearchInputs;
import com.expedia.bookingservicing.common.tracking.BookingServicingTracking;
import com.expedia.bookingservicing.genericBooking.review.p102vm.ReviewVm;
import com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreenKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import e52.C24064h;
import e52.C24080m0;
import e52.InterfaceC24057e1;
import gb3.C29279h;
import hz2.C33416e;
import java.util.List;
import java.util.UUID;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.EnumC49088lq;
import md0.FlightsDetailCriteriaInput;
import ml1.C52453a2;
import nd3.AbstractC54976y;
import nd3.EnumC54971t;
import nd3.EnumC54973v;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p211ej.PriceSummaryFragment;
import p587rx.PricePresentation;
import p595s4.C67895a;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p662v4.C77246a;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import p760y0.SnapshotStateMap;
import qd3.AbstractC62273b;
import rz2.C66903q;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;
import zl1.AbstractC87981a;
import zl1.AbstractC87982b;

/* compiled from: BookingServicingReviewScreen.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aA\u0010\n\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aE\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006!²\u0006\f\u0010\u0017\u001a\u00020\u00168\nX\u008a\u0084\u0002²\u0006\u0016\u0010\u000f\u001a\n \u0018*\u0004\u0018\u00010\u000e0\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001a\u001a\u0004\u0018\u00010\u00198\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001c\u001a\u00020\u001b8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u001e\u001a\u00020\u001d8\nX\u008a\u0084\u0002²\u0006\u0016\u0010\u001f\u001a\n \u0018*\u0004\u0018\u00010\u000e0\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010 \u001a\u0004\u0018\u00010\u00128\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/bookingservicing/common/action/BookingServicingSearchInputs;", "input", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lcom/expedia/bookingservicing/common/action/BookingServicingAction;", "", "onAction", "Lcom/expedia/bookingservicing/genericBooking/review/vm/ReviewVm;", "vm", "BookingServicingReviewScreen", "(Lcom/expedia/bookingservicing/common/action/BookingServicingSearchInputs;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lcom/expedia/bookingservicing/genericBooking/review/vm/ReviewVm;Landroidx/compose/runtime/a;II)V", "Le52/h;", "actionHandler", "Ljava/util/UUID;", "refreshKey", "FlightsPriceSummary", "(Le52/h;Lcom/expedia/bookingservicing/genericBooking/review/vm/ReviewVm;Lcom/expedia/bookingservicing/common/action/BookingServicingSearchInputs;Lkotlin/jvm/functions/Function1;Ljava/util/UUID;Landroidx/compose/runtime/a;I)V", "Lej/d0;", "Lke/l;", "toClientSideAnalytics", "(Lej/d0;)Lke/l;", "Lzl1/a;", "reviewQueryUiState", "kotlin.jvm.PlatformType", "", "headingTitle", "", "displayFlightsPriceSummary", "Lzl1/b;", "externalComponentState", Element.JSON_PROPERTY_KEY, "priceSummaryFragment", "BookingServicing_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class BookingServicingReviewScreenKt {
    public static final void BookingServicingReviewScreen(final BookingServicingSearchInputs bookingServicingSearchInputs, final Modifier modifier, @NotNull final Function1<? super BookingServicingAction, Unit> onAction, ReviewVm reviewVm, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final ReviewVm reviewVm2;
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-600164656);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(bookingServicingSearchInputs) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            if ((i15 & 8) == 0) {
                reviewVm2 = reviewVm;
                int i18 = interfaceC3048aMo12172C.mo12203Q(reviewVm2) ? 2048 : 1024;
                i16 |= i18;
            } else {
                reviewVm2 = reviewVm;
            }
            i16 |= i18;
        } else {
            reviewVm2 = reviewVm;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            interfaceC3048aMo12172C.mo12207S();
            if ((i14 & 1) == 0 || interfaceC3048aMo12172C.mo12259q()) {
                if (i17 != 0) {
                    modifier = Modifier.INSTANCE;
                }
                if ((i15 & 8) != 0) {
                    interfaceC3048aMo12172C.mo12197N(1890788296);
                    InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, C81550a.f337112c);
                    if (interfaceC4101i1M258235a == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    C4095g1.c cVarM213168a = C67895a.m213168a(interfaceC4101i1M258235a, interfaceC3048aMo12172C, 8);
                    interfaceC3048aMo12172C.mo12197N(1729797275);
                    AbstractC4086d1 abstractC4086d1M258241d = C81552c.m258241d(ReviewVm.class, interfaceC4101i1M258235a, null, cVarM213168a, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 36936, 0);
                    interfaceC3048aMo12172C.mo12221Z();
                    interfaceC3048aMo12172C.mo12221Z();
                    i16 &= -7169;
                    reviewVm2 = (ReviewVm) abstractC4086d1M258241d;
                }
            } else {
                interfaceC3048aMo12172C.mo12256p();
                if ((i15 & 8) != 0) {
                    i16 &= -7169;
                }
            }
            interfaceC3048aMo12172C.mo12189J();
            if (C3049b.m12463J()) {
                C3049b.m12472S(-600164656, i16, -1, "com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreen (BookingServicingReviewScreen.kt:81)");
            }
            C33416e.f126056a.m99020b(C76975c.m241308e(1721512488, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreenKt.BookingServicingReviewScreen.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i19) {
                    if ((i19 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1721512488, i19, -1, "com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreen.<anonymous> (BookingServicingReviewScreen.kt:83)");
                    }
                    BookingServicingTracking trackingWithPageId = reviewVm2.getTrackingWithPageId();
                    final Modifier modifier2 = modifier;
                    final ReviewVm reviewVm3 = reviewVm2;
                    final Function1<BookingServicingAction, Unit> function1 = onAction;
                    final BookingServicingSearchInputs bookingServicingSearchInputs2 = bookingServicingSearchInputs;
                    C66903q.m209707F(trackingWithPageId, C76975c.m241308e(-1647084780, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreenKt.BookingServicingReviewScreen.1.1

                        /* compiled from: BookingServicingReviewScreen.kt */
                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @SourceDebugExtension
                        /* renamed from: com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreenKt$BookingServicingReviewScreen$1$1$1, reason: invalid class name and collision with other inner class name */
                        public static final class C894311 implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {
                            final /* synthetic */ Context $context;
                            final /* synthetic */ BookingServicingSearchInputs $input;
                            final /* synthetic */ Function1<BookingServicingAction, Unit> $onAction;
                            final /* synthetic */ InterfaceC77835d $signalProvider;
                            final /* synthetic */ InterfaceC74591w $tracking;
                            final /* synthetic */ ReviewVm $vm;

                            /* JADX WARN: Multi-variable type inference failed */
                            public C894311(ReviewVm reviewVm, Context context, InterfaceC74591w interfaceC74591w, Function1<? super BookingServicingAction, Unit> function1, BookingServicingSearchInputs bookingServicingSearchInputs, InterfaceC77835d interfaceC77835d) {
                                this.$vm = reviewVm;
                                this.$context = context;
                                this.$tracking = interfaceC74591w;
                                this.$onAction = function1;
                                this.$input = bookingServicingSearchInputs;
                                this.$signalProvider = interfaceC77835d;
                            }

                            private static final AbstractC87981a invoke$lambda$1(InterfaceC53426d3<? extends AbstractC87981a> interfaceC53426d3) {
                                return interfaceC53426d3.getValue();
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final AbstractC87982b invoke$lambda$14$lambda$10(InterfaceC53426d3<? extends AbstractC87982b> interfaceC53426d3) {
                                return interfaceC53426d3.getValue();
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$14$lambda$13$lambda$12(Function1 function1) {
                                function1.invoke(new BookingServicingAction.NavBackAction(null));
                                return Unit.f159932a;
                            }

                            private static final boolean invoke$lambda$14$lambda$8(InterfaceC53449i1<Boolean> interfaceC53449i1) {
                                return interfaceC53449i1.getValue().booleanValue();
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final void invoke$lambda$14$lambda$9(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
                                interfaceC53449i1.setValue(Boolean.valueOf(z14));
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final UUID invoke$lambda$3(InterfaceC53449i1<UUID> interfaceC53449i1) {
                                return interfaceC53449i1.getValue();
                            }

                            private static final String invoke$lambda$6(InterfaceC53449i1<String> interfaceC53449i1) {
                                return interfaceC53449i1.getValue();
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
                                invoke(interfaceC2006f1, interfaceC3048a, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a, int i14) {
                                int i15;
                                String errorHeading;
                                Intrinsics.checkNotNullParameter(padding, "padding");
                                if ((i14 & 6) == 0) {
                                    i15 = i14 | (interfaceC3048a.mo12268t(padding) ? 4 : 2);
                                } else {
                                    i15 = i14;
                                }
                                if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                                    interfaceC3048a.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(895848982, i15, -1, "com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreen.<anonymous>.<anonymous>.<anonymous> (BookingServicingReviewScreen.kt:88)");
                                }
                                Boolean bool = Boolean.TRUE;
                                interfaceC3048a.mo12271u(-1277980284);
                                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$vm);
                                ReviewVm reviewVm = this.$vm;
                                Object objMo12199O = interfaceC3048a.mo12199O();
                                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O = new C13084xe2ad5a1c(reviewVm, null);
                                    interfaceC3048a.mo12187I(objMo12199O);
                                }
                                interfaceC3048a.mo12262r();
                                C90423g0.m167427g(bool, (Function2) objMo12199O, interfaceC3048a, 6);
                                InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(this.$vm.getUiState(), null, null, null, interfaceC3048a, 0, 7);
                                interfaceC3048a.mo12271u(-1277975687);
                                Object objMo12199O2 = interfaceC3048a.mo12199O();
                                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                                if (objMo12199O2 == companion.m12453a()) {
                                    objMo12199O2 = C53513x2.m167685f(UUID.randomUUID(), null, 2, null);
                                    interfaceC3048a.mo12187I(objMo12199O2);
                                }
                                InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
                                interfaceC3048a.mo12262r();
                                Object objInvoke$lambda$1 = invoke$lambda$1(interfaceC53426d3M242495c);
                                interfaceC3048a.mo12271u(-1277972354);
                                boolean zMo12268t = interfaceC3048a.mo12268t(objInvoke$lambda$1);
                                Object objMo12199O3 = interfaceC3048a.mo12199O();
                                if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                                    AbstractC87981a abstractC87981aInvoke$lambda$1 = invoke$lambda$1(interfaceC53426d3M242495c);
                                    if (abstractC87981aInvoke$lambda$1 instanceof AbstractC87981a.Success) {
                                        AbstractC87981a abstractC87981aInvoke$lambda$12 = invoke$lambda$1(interfaceC53426d3M242495c);
                                        Intrinsics.m123813h(abstractC87981aInvoke$lambda$12, "null cannot be cast to non-null type com.eg.shareduicomponents.bookingservicing.review.presentation.model.BookingServicingReviewUIState.Success");
                                        errorHeading = ((AbstractC87981a.Success) abstractC87981aInvoke$lambda$12).getContent().getHeader().getBookingServicingHeadingFragment().getHeading();
                                    } else if (abstractC87981aInvoke$lambda$1 instanceof AbstractC87981a.ServicingError) {
                                        AbstractC87981a abstractC87981aInvoke$lambda$13 = invoke$lambda$1(interfaceC53426d3M242495c);
                                        Intrinsics.m123813h(abstractC87981aInvoke$lambda$13, "null cannot be cast to non-null type com.eg.shareduicomponents.bookingservicing.review.presentation.model.BookingServicingReviewUIState.ServicingError");
                                        errorHeading = ((AbstractC87981a.ServicingError) abstractC87981aInvoke$lambda$13).getContent().getErrorHeading();
                                    } else {
                                        errorHeading = null;
                                    }
                                    objMo12199O3 = C53513x2.m167685f(errorHeading, null, 2, null);
                                    interfaceC3048a.mo12187I(objMo12199O3);
                                }
                                InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O3;
                                interfaceC3048a.mo12262r();
                                Modifier.Companion companion2 = Modifier.INSTANCE;
                                Modifier modifierM7347j = C1998d1.m7347j(companion2, padding);
                                ReviewVm reviewVm2 = this.$vm;
                                Context context = this.$context;
                                InterfaceC74591w interfaceC74591w = this.$tracking;
                                final Function1<BookingServicingAction, Unit> function1 = this.$onAction;
                                BookingServicingSearchInputs bookingServicingSearchInputs = this.$input;
                                InterfaceC77835d interfaceC77835d = this.$signalProvider;
                                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
                                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
                                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                                Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
                                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
                                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                                }
                                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                                C2044s c2044s = C2044s.f10280a;
                                interfaceC3048a.mo12271u(2041860204);
                                Object objMo12199O4 = interfaceC3048a.mo12199O();
                                if (objMo12199O4 == companion.m12453a()) {
                                    objMo12199O4 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                                    interfaceC3048a.mo12187I(objMo12199O4);
                                }
                                InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O4;
                                interfaceC3048a.mo12262r();
                                InterfaceC53426d3 interfaceC53426d3M242495c2 = C77246a.m242495c(reviewVm2.getExtComponentState(), null, null, null, interfaceC3048a, 0, 7);
                                interfaceC3048a.mo12271u(2041870153);
                                Object objMo12199O5 = interfaceC3048a.mo12199O();
                                if (objMo12199O5 == companion.m12453a()) {
                                    objMo12199O5 = new InterfaceC24057e1() { // from class: com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreenKt$BookingServicingReviewScreen$1$1$1$2$actionHandler$1$1
                                        @Override // e52.InterfaceC24057e1
                                        public void launchUrl(Context context2, String url, boolean openExternally, boolean openLaunchScreenOnBack) {
                                            Intrinsics.checkNotNullParameter(context2, "context");
                                            Intrinsics.checkNotNullParameter(url, "url");
                                            function1.invoke(new BookingServicingAction.UrlAction(url, null));
                                        }
                                    };
                                    interfaceC3048a.mo12187I(objMo12199O5);
                                }
                                interfaceC3048a.mo12262r();
                                C24064h c24064h = new C24064h(context, (C13087x6e188dba) objMo12199O5, interfaceC74591w.getTracking(), null);
                                Modifier modifierM15206a = C3519q2.m15206a(companion2, "BookingServicingReviewToolbar");
                                AbstractC54976y.a aVar = new AbstractC54976y.a(EnumC54973v.f217488e);
                                EnumC54971t enumC54971t = EnumC54971t.f217475e;
                                String strInvoke$lambda$6 = invoke$lambda$6(interfaceC53449i12);
                                AbstractC62273b.b bVar = AbstractC62273b.b.f247952b;
                                float fM48517z5 = C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b);
                                Modifier modifierM7546b = InterfaceC2039q.m7546b(c2044s, companion2, 1.0f, false, 2, null);
                                interfaceC3048a.mo12271u(2041911638);
                                boolean zMo12268t2 = interfaceC3048a.mo12268t(function1);
                                Object objMo12199O6 = interfaceC3048a.mo12199O();
                                if (zMo12268t2 || objMo12199O6 == companion.m12453a()) {
                                    objMo12199O6 = new Function0() { // from class: com.expedia.bookingservicing.genericBooking.review.view.f
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return BookingServicingReviewScreenKt.C130831.AnonymousClass1.C894311.invoke$lambda$14$lambda$13$lambda$12(function1);
                                        }
                                    };
                                    interfaceC3048a.mo12187I(objMo12199O6);
                                }
                                interfaceC3048a.mo12262r();
                                C29279h.m87162c(aVar, enumC54971t, (Function0) objMo12199O6, modifierM15206a, modifierM7546b, strInvoke$lambda$6, null, null, false, null, null, true, fM48517z5, bVar, null, null, null, C76975c.m241308e(-1911049377, true, new C13085xe2ad5dde(bookingServicingSearchInputs, reviewVm2, function1, interfaceC77835d, interfaceC53426d3M242495c2, interfaceC53449i13, interfaceC53449i1, c24064h), interfaceC3048a, 54), interfaceC3048a, AbstractC54976y.a.f217507d | 3120, (AbstractC62273b.b.f247953c << 9) | 12582960, 116672);
                                interfaceC3048a.mo12271u(2042392792);
                                if (invoke$lambda$14$lambda$8(interfaceC53449i13)) {
                                    UUID uuidInvoke$lambda$3 = invoke$lambda$3(interfaceC53449i1);
                                    Intrinsics.checkNotNullExpressionValue(uuidInvoke$lambda$3, "invoke$lambda$3(...)");
                                    BookingServicingReviewScreenKt.FlightsPriceSummary(c24064h, reviewVm2, bookingServicingSearchInputs, function1, uuidInvoke$lambda$3, interfaceC3048a, C24064h.f84918e);
                                }
                                interfaceC3048a.mo12262r();
                                interfaceC3048a.mo12244l();
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                            invoke(interfaceC3048a3, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a3, int i24) {
                            if ((i24 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                interfaceC3048a3.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(-1647084780, i24, -1, "com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreen.<anonymous>.<anonymous> (BookingServicingReviewScreen.kt:84)");
                            }
                            C2821u2.m11207a(C3519q2.m15206a(modifier2, "BookingServicingReview"), null, null, null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(895848982, true, new C894311(reviewVm3, (Context) interfaceC3048a3.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), (InterfaceC74591w) interfaceC3048a3.mo12231e(C66903q.m209722U()), function1, bookingServicingSearchInputs2, (InterfaceC77835d) interfaceC3048a3.mo12231e(C66903q.m209713L())), interfaceC3048a3, 54), interfaceC3048a3, 0, 12582912, 131070);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a2, 54), interfaceC3048a2, 48);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (C33416e.f126058c << 3) | 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookingservicing.genericBooking.review.view.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BookingServicingReviewScreenKt.BookingServicingReviewScreen$lambda$0(bookingServicingSearchInputs, modifier2, onAction, reviewVm2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BookingServicingReviewScreen$lambda$0(BookingServicingSearchInputs bookingServicingSearchInputs, Modifier modifier, Function1 function1, ReviewVm reviewVm, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        BookingServicingReviewScreen(bookingServicingSearchInputs, modifier, function1, reviewVm, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void FlightsPriceSummary(@NotNull final C24064h actionHandler, @NotNull final ReviewVm vm4, final BookingServicingSearchInputs bookingServicingSearchInputs, @NotNull final Function1<? super BookingServicingAction, Unit> onAction, @NotNull final UUID refreshKey, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(vm4, "vm");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(refreshKey, "refreshKey");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-476703114);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(actionHandler) : interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(vm4) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(bookingServicingSearchInputs) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(refreshKey) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-476703114, i15, -1, "com.expedia.bookingservicing.genericBooking.review.view.FlightsPriceSummary (BookingServicingReviewScreen.kt:366)");
            }
            interfaceC3048aMo12172C.mo12271u(652195484);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(vm4);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new BookingServicingReviewScreenKt$FlightsPriceSummary$1$1(vm4, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(refreshKey, (Function2) objMo12199O, interfaceC3048aMo12172C, (i15 >> 12) & 14);
            interfaceC3048aMo12172C.mo12271u(652201646);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C24080m0.f85030a.m70969b();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final SnapshotStateMap snapshotStateMap = (SnapshotStateMap) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(652204711);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            AbstractC46506w0 abstractC46506w0M146519c = AbstractC46506w0.INSTANCE.m146519c(bookingServicingSearchInputs != null ? bookingServicingSearchInputs.getObid() : null);
            String jcid = bookingServicingSearchInputs != null ? bookingServicingSearchInputs.getJcid() : null;
            if (jcid == null) {
                jcid = "";
            }
            FlightsDetailCriteriaInput flightsDetailCriteriaInput = new FlightsDetailCriteriaInput(null, null, null, null, null, jcid, null, null, abstractC46506w0M146519c, null, 735, null);
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(1415010502, true, new Function3<Throwable, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookingservicing.genericBooking.review.view.BookingServicingReviewScreenKt.FlightsPriceSummary.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(th4, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(Throwable it, InterfaceC3048a interfaceC3048a2, int i16) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1415010502, i16, -1, "com.expedia.bookingservicing.genericBooking.review.view.FlightsPriceSummary.<anonymous> (BookingServicingReviewScreen.kt:407)");
                    }
                    vm4.onExtComponentStateChange(EnumC49088lq.f195161i, AbstractC87982b.a.f364118b);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54);
            interfaceC3048aMo12172C.mo12271u(652216257);
            boolean z14 = (i15 & 7168) == 2048;
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: com.expedia.bookingservicing.genericBooking.review.view.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BookingServicingReviewScreenKt.FlightsPriceSummary$lambda$8$lambda$7(onAction, (PriceSummaryFragment.ButtonAction) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            Function1 function1 = (Function1) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(652224979);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: com.expedia.bookingservicing.genericBooking.review.view.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BookingServicingReviewScreenKt.FlightsPriceSummary$lambda$10$lambda$9(snapshotStateMap, (PriceSummaryFragment.ViewPriceSummary) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            Function1 function12 = (Function1) objMo12199O5;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(652231157);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(vm4);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function1() { // from class: com.expedia.bookingservicing.genericBooking.review.view.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BookingServicingReviewScreenKt.FlightsPriceSummary$lambda$12$lambda$11(vm4, interfaceC53449i1, (PriceSummaryFragment) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            interfaceC3048aMo12172C.mo12262r();
            C52453a2.m164898b(flightsDetailCriteriaInput, null, null, null, null, false, interfaceC76973aM241308e, null, null, function1, function12, modifierM7573h, (Function1) objMo12199O6, interfaceC3048aMo12172C, 1572864, 54, 446);
            PriceSummaryFragment priceSummaryFragmentFlightsPriceSummary$lambda$4 = FlightsPriceSummary$lambda$4(interfaceC53449i1);
            if (priceSummaryFragmentFlightsPriceSummary$lambda$4 != null) {
                PriceSummaryFragment.PricePresentation pricePresentation = priceSummaryFragmentFlightsPriceSummary$lambda$4.getPricePresentation();
                PricePresentation pricePresentation2 = pricePresentation != null ? pricePresentation.getPricePresentation() : null;
                interfaceC3048aMo12172C.mo12271u(652255041);
                if (pricePresentation2 != null) {
                    C6041o.m26850x(priceSummaryFragmentFlightsPriceSummary$lambda$4.getDismiss().getAnalytics().getFlightsAnalytics(), priceSummaryFragmentFlightsPriceSummary$lambda$4.getTitle(), snapshotStateMap, EnumC7466a.f38584e.getRawValue(), pricePresentation2, null, null, actionHandler, null, toClientSideAnalytics(priceSummaryFragmentFlightsPriceSummary$lambda$4), interfaceC3048aMo12172C, (C24064h.f84918e << 21) | 384 | ((i15 << 21) & 29360128), 352);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookingservicing.genericBooking.review.view.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BookingServicingReviewScreenKt.FlightsPriceSummary$lambda$15(actionHandler, vm4, bookingServicingSearchInputs, onAction, refreshKey, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsPriceSummary$lambda$10$lambda$9(SnapshotStateMap snapshotStateMap, PriceSummaryFragment.ViewPriceSummary it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C24080m0.f85030a.m70970c(EnumC7466a.f38584e.getRawValue(), snapshotStateMap);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsPriceSummary$lambda$12$lambda$11(ReviewVm reviewVm, InterfaceC53449i1 interfaceC53449i1, PriceSummaryFragment priceSummaryFragment) {
        interfaceC53449i1.setValue(priceSummaryFragment);
        reviewVm.onExtComponentStateChange(EnumC49088lq.f195161i, priceSummaryFragment == null ? AbstractC87982b.a.f364118b : AbstractC87982b.c.f364120b);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsPriceSummary$lambda$15(C24064h c24064h, ReviewVm reviewVm, BookingServicingSearchInputs bookingServicingSearchInputs, Function1 function1, UUID uuid, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        FlightsPriceSummary(c24064h, reviewVm, bookingServicingSearchInputs, function1, uuid, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final PriceSummaryFragment FlightsPriceSummary$lambda$4(InterfaceC53449i1<PriceSummaryFragment> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsPriceSummary$lambda$8$lambda$7(Function1 function1, PriceSummaryFragment.ButtonAction action) {
        String value;
        Intrinsics.checkNotNullParameter(action, "action");
        PriceSummaryFragment.RelativeURI1 relativeURI = action.getRelativeURI();
        if (relativeURI != null && (value = relativeURI.getValue()) != null) {
            function1.invoke(new BookingServicingAction.WebViewCKOAction(value, null));
        }
        return Unit.f159932a;
    }

    public static final ClientSideAnalytics toClientSideAnalytics(PriceSummaryFragment priceSummaryFragment) {
        List<PriceSummaryFragment.DisplayAnalytic> listM73845e;
        PriceSummaryFragment.DisplayAnalytic displayAnalytic;
        if (priceSummaryFragment == null || (listM73845e = priceSummaryFragment.m73845e()) == null || (displayAnalytic = (PriceSummaryFragment.DisplayAnalytic) CollectionsKt.firstOrNull(listM73845e)) == null) {
            return null;
        }
        return new ClientSideAnalytics(displayAnalytic.getClientSideAnalytics().getLinkName(), displayAnalytic.getClientSideAnalytics().getReferrerId(), displayAnalytic.getClientSideAnalytics().getEventType());
    }
}
