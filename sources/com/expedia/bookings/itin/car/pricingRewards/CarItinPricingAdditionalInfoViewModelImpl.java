package com.expedia.bookings.itin.car.pricingRewards;

import androidx.view.InterfaceC4106k0;
import androidx.view.InterfaceC4149x;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.WebViewLauncher;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.helpers.GuestAndSharedHelper;
import com.expedia.bookings.itin.tripstore.ItinRepoInterface;
import com.expedia.bookings.itin.tripstore.data.CarPrice;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinCar;
import com.expedia.bookings.itin.tripstore.data.extensions.TripExtensionsKt;
import com.expedia.bookings.itin.utils.ITripTextUtil;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.ArrayList;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import zs3.InterfaceC88517g;

/* compiled from: CarItinPricingAdditionalInfoViewModelImpl.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001BO\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010!R\"\u0010\"\u001a\u00020\u001c8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R=\u0010-\u001a\u001d\u0012\u0013\u0012\u00110)¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u00170(8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00103\u001a\u00020\u001c8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b3\u0010#\u001a\u0004\b4\u0010%\"\u0004\b5\u0010'R=\u00106\u001a\u001d\u0012\u0013\u0012\u00110)¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u00170(8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b6\u0010.\u001a\u0004\b7\u00100\"\u0004\b8\u00102R\"\u00109\u001a\u00020\u001c8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b9\u0010#\u001a\u0004\b:\u0010%\"\u0004\b;\u0010'R=\u0010<\u001a\u001d\u0012\u0013\u0012\u00110)¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u00170(8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b<\u0010.\u001a\u0004\b=\u00100\"\u0004\b>\u00102R\u001a\u0010?\u001a\u00020\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u0010#\u001a\u0004\b@\u0010%R&\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00170(8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bA\u0010.\u001a\u0004\bB\u00100R\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020\u000b0C8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G¨\u0006H"}, m122960d2 = {"Lcom/expedia/bookings/itin/car/pricingRewards/CarItinPricingAdditionalInfoViewModelImpl;", "Lcom/expedia/bookings/itin/car/pricingRewards/CarItinPricingAdditionInfoViewModel;", "Landroidx/lifecycle/x;", "lifecycleOwner", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "strings", "Lcom/expedia/bookings/itin/tripstore/ItinRepoInterface;", "itinRepo", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lvt3/a;", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "itinSubject", "Lcom/expedia/bookings/androidcommon/utils/WebViewLauncher;", "webViewLauncher", "Lcom/expedia/bookings/itin/helpers/GuestAndSharedHelper;", "guestAndSharedHelper", "Lcom/expedia/bookings/itin/utils/ITripTextUtil;", "tripTextUtil", "<init>", "(Landroidx/lifecycle/x;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/itin/tripstore/ItinRepoInterface;Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;Lvt3/a;Lcom/expedia/bookings/androidcommon/utils/WebViewLauncher;Lcom/expedia/bookings/itin/helpers/GuestAndSharedHelper;Lcom/expedia/bookings/itin/utils/ITripTextUtil;)V", "Lcom/expedia/bookings/itin/tripstore/data/ItinCar;", "itinCar", "", "setLateFees", "(Lcom/expedia/bookings/itin/tripstore/data/ItinCar;)V", "setChargesForRefueling", "setAdditionalChargesOrRestrictions", "", "source", "getFormattedRuleTextAndUrl", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/itin/utils/ITripTextUtil;", "lateFeesHeaderText", "Ljava/lang/String;", "getLateFeesHeaderText", "()Ljava/lang/String;", "setLateFeesHeaderText", "(Ljava/lang/String;)V", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", TextNodeElement.JSON_PROPERTY_TEXT, "lateFeesContentTextCompletion", "Lkotlin/jvm/functions/Function1;", "getLateFeesContentTextCompletion", "()Lkotlin/jvm/functions/Function1;", "setLateFeesContentTextCompletion", "(Lkotlin/jvm/functions/Function1;)V", "chargesForRefuelingHeaderText", "getChargesForRefuelingHeaderText", "setChargesForRefuelingHeaderText", "chargesForRefuelingContentTextCompletion", "getChargesForRefuelingContentTextCompletion", "setChargesForRefuelingContentTextCompletion", "additionalChargesHeaderText", "getAdditionalChargesHeaderText", "setAdditionalChargesHeaderText", "additionalChargesHeaderContentCompletion", "getAdditionalChargesHeaderContentCompletion", "setAdditionalChargesHeaderContentCompletion", "toolbarTitle", "getToolbarTitle", "urlCompletion", "getUrlCompletion", "Landroidx/lifecycle/k0;", "itinObserver", "Landroidx/lifecycle/k0;", "getItinObserver", "()Landroidx/lifecycle/k0;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CarItinPricingAdditionalInfoViewModelImpl implements CarItinPricingAdditionInfoViewModel {
    public static final int $stable = 8;

    @NotNull
    private Function1<? super CharSequence, Unit> additionalChargesHeaderContentCompletion;

    @NotNull
    private String additionalChargesHeaderText;

    @NotNull
    private Function1<? super CharSequence, Unit> chargesForRefuelingContentTextCompletion;

    @NotNull
    private String chargesForRefuelingHeaderText;

    @NotNull
    private final InterfaceC4106k0<Itin> itinObserver;

    @NotNull
    private Function1<? super CharSequence, Unit> lateFeesContentTextCompletion;

    @NotNull
    private String lateFeesHeaderText;

    @NotNull
    private final StringSource strings;

    @NotNull
    private final String toolbarTitle;

    @NotNull
    private final ITripTextUtil tripTextUtil;

    @NotNull
    private final Function1<String, Unit> urlCompletion;

    public CarItinPricingAdditionalInfoViewModelImpl(@NotNull InterfaceC4149x lifecycleOwner, @NotNull StringSource strings, @NotNull ItinRepoInterface itinRepo, @NotNull final ItinIdentifier identifier, @NotNull final C78331a<Itin> itinSubject, @NotNull final WebViewLauncher webViewLauncher, @NotNull final GuestAndSharedHelper guestAndSharedHelper, @NotNull ITripTextUtil tripTextUtil) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(itinRepo, "itinRepo");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(itinSubject, "itinSubject");
        Intrinsics.checkNotNullParameter(webViewLauncher, "webViewLauncher");
        Intrinsics.checkNotNullParameter(guestAndSharedHelper, "guestAndSharedHelper");
        Intrinsics.checkNotNullParameter(tripTextUtil, "tripTextUtil");
        this.strings = strings;
        this.tripTextUtil = tripTextUtil;
        this.lateFeesHeaderText = strings.fetch(C9867R.string.itin_car_additional_pricing_info_late_fees_heading);
        this.lateFeesContentTextCompletion = new Function1() { // from class: com.expedia.bookings.itin.car.pricingRewards.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarItinPricingAdditionalInfoViewModelImpl.lateFeesContentTextCompletion$lambda$0((CharSequence) obj);
            }
        };
        this.chargesForRefuelingHeaderText = strings.fetch(C9867R.string.itin_car_additional_pricing_info_charges_for_refueling_heading);
        this.chargesForRefuelingContentTextCompletion = new Function1() { // from class: com.expedia.bookings.itin.car.pricingRewards.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarItinPricingAdditionalInfoViewModelImpl.chargesForRefuelingContentTextCompletion$lambda$1((CharSequence) obj);
            }
        };
        this.additionalChargesHeaderText = strings.fetch(C9867R.string.f46942x5650c628);
        this.additionalChargesHeaderContentCompletion = new Function1() { // from class: com.expedia.bookings.itin.car.pricingRewards.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarItinPricingAdditionalInfoViewModelImpl.additionalChargesHeaderContentCompletion$lambda$2((CharSequence) obj);
            }
        };
        this.toolbarTitle = strings.fetch(C9867R.string.itin_price_summary_additional_info_button_text);
        this.urlCompletion = new Function1() { // from class: com.expedia.bookings.itin.car.pricingRewards.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarItinPricingAdditionalInfoViewModelImpl.urlCompletion$lambda$3(webViewLauncher, guestAndSharedHelper, identifier, (String) obj);
            }
        };
        InterfaceC4106k0<Itin> interfaceC4106k0 = new InterfaceC4106k0() { // from class: com.expedia.bookings.itin.car.pricingRewards.h
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Object obj) {
                CarItinPricingAdditionalInfoViewModelImpl.itinObserver$lambda$5(itinSubject, (Itin) obj);
            }
        };
        this.itinObserver = interfaceC4106k0;
        itinSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.car.pricingRewards.CarItinPricingAdditionalInfoViewModelImpl.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Itin itin) {
                Intrinsics.m123812g(itin);
                ItinCar carMatchingUniqueIdOrFirstCarIfPresent = TripExtensionsKt.getCarMatchingUniqueIdOrFirstCarIfPresent(itin, identifier.getUniqueId());
                if (carMatchingUniqueIdOrFirstCarIfPresent != null) {
                    CarItinPricingAdditionalInfoViewModelImpl carItinPricingAdditionalInfoViewModelImpl = this;
                    carItinPricingAdditionalInfoViewModelImpl.setLateFees(carMatchingUniqueIdOrFirstCarIfPresent);
                    carItinPricingAdditionalInfoViewModelImpl.setChargesForRefueling(carMatchingUniqueIdOrFirstCarIfPresent);
                    carItinPricingAdditionalInfoViewModelImpl.setAdditionalChargesOrRestrictions(carMatchingUniqueIdOrFirstCarIfPresent);
                }
            }
        });
        itinRepo.getLiveDataItin().m18669j(lifecycleOwner, interfaceC4106k0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit additionalChargesHeaderContentCompletion$lambda$2(CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit chargesForRefuelingContentTextCompletion$lambda$1(CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    private final String getFormattedRuleTextAndUrl(String source) {
        return C41405k.m130407J(source, "<span class=\"icon icon-popup\" aria-hidden=\"true\"></span><span class=\"alt\">Opens in a new window</span>", "", false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void itinObserver$lambda$5(C78331a c78331a, Itin itin) {
        Intrinsics.checkNotNullParameter(itin, "itin");
        c78331a.onNext(itin);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lateFeesContentTextCompletion$lambda$0(CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0040 A[EDGE_INSN: B:84:0x0040->B:19:0x0040 BREAK  A[LOOP:0: B:5:0x0010->B:88:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[LOOP:0: B:5:0x0010->B:88:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0086 A[EDGE_INSN: B:89:0x0086->B:40:0x0086 BREAK  A[LOOP:1: B:26:0x0056->B:93:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[LOOP:1: B:26:0x0056->B:93:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setAdditionalChargesOrRestrictions(com.expedia.bookings.itin.tripstore.data.ItinCar r15) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.itin.car.pricingRewards.CarItinPricingAdditionalInfoViewModelImpl.setAdditionalChargesOrRestrictions(com.expedia.bookings.itin.tripstore.data.ItinCar):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0040 A[EDGE_INSN: B:30:0x0040->B:19:0x0040 BREAK  A[LOOP:0: B:5:0x000f->B:34:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[LOOP:0: B:5:0x000f->B:34:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setChargesForRefueling(com.expedia.bookings.itin.tripstore.data.ItinCar r8) {
        /*
            r7 = this;
            java.util.List r8 = r8.getRules()
            r0 = 1
            r1 = 0
            r2 = 0
            if (r8 == 0) goto L48
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
        Lf:
            boolean r3 = r8.hasNext()
            if (r3 == 0) goto L3f
            java.lang.Object r3 = r8.next()
            r4 = r3
            com.expedia.bookings.itin.tripstore.data.CarRule r4 = (com.expedia.bookings.itin.tripstore.data.CarRule) r4
            java.lang.String r5 = r4.getRuleName()
            java.lang.String r6 = "CONDITIONAL_CHARGES"
            boolean r5 = kotlin.jvm.internal.Intrinsics.m123810e(r5, r6)
            if (r5 == 0) goto L3b
            java.lang.String r4 = r4.getUrl()
            if (r4 == 0) goto L36
            java.lang.String r5 = "REFUELING"
            r6 = 2
            boolean r4 = kotlin.text.C41405k.m130421z(r4, r5, r2, r6, r1)
            goto L37
        L36:
            r4 = r2
        L37:
            if (r4 == 0) goto L3b
            r4 = r0
            goto L3c
        L3b:
            r4 = r2
        L3c:
            if (r4 == 0) goto Lf
            goto L40
        L3f:
            r3 = r1
        L40:
            com.expedia.bookings.itin.tripstore.data.CarRule r3 = (com.expedia.bookings.itin.tripstore.data.CarRule) r3
            if (r3 == 0) goto L48
            java.lang.String r1 = r3.getTextAndURL()
        L48:
            if (r1 == 0) goto L52
            boolean r8 = kotlin.text.StringsKt.m130339n0(r1)
            if (r8 == 0) goto L51
            goto L52
        L51:
            r0 = r2
        L52:
            if (r0 != 0) goto L69
            kotlin.jvm.functions.Function1 r8 = r7.getChargesForRefuelingContentTextCompletion()
            com.expedia.bookings.itin.utils.ITripTextUtil r0 = r7.tripTextUtil
            java.lang.String r1 = r7.getFormattedRuleTextAndUrl(r1)
            kotlin.jvm.functions.Function1 r7 = r7.getUrlCompletion()
            java.lang.CharSequence r7 = r0.getSpannableStringForClickableInlineLink(r1, r7)
            r8.invoke(r7)
        L69:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.itin.car.pricingRewards.CarItinPricingAdditionalInfoViewModelImpl.setChargesForRefueling(com.expedia.bookings.itin.tripstore.data.ItinCar):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLateFees(ItinCar itinCar) {
        String extraDayChargesFormatted;
        String extraHourChargesFormatted;
        CarPrice localPrice = itinCar.getLocalPrice();
        String extraHourChargesFormatted2 = null;
        if (localPrice == null || (extraDayChargesFormatted = localPrice.getExtraDayChargesFormatted()) == null) {
            CarPrice price = itinCar.getPrice();
            extraDayChargesFormatted = price != null ? price.getExtraDayChargesFormatted() : null;
        }
        CarPrice localPrice2 = itinCar.getLocalPrice();
        if (localPrice2 == null || (extraHourChargesFormatted = localPrice2.getExtraHourChargesFormatted()) == null) {
            CarPrice price2 = itinCar.getPrice();
            if (price2 != null) {
                extraHourChargesFormatted2 = price2.getExtraHourChargesFormatted();
            }
        } else {
            extraHourChargesFormatted2 = extraHourChargesFormatted;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.strings.fetch(C9867R.string.itin_car_additional_pricing_info_late_fees_intro));
        if (extraDayChargesFormatted != null && !StringsKt.m130339n0(extraDayChargesFormatted)) {
            arrayList.add(this.strings.fetchWithPhrase(C9867R.string.itin_car_additional_pricing_info_late_fees_extra_day_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("extra_day_charges", extraDayChargesFormatted))));
        }
        if (extraHourChargesFormatted2 != null && !StringsKt.m130339n0(extraHourChargesFormatted2)) {
            arrayList.add(this.strings.fetchWithPhrase(C9867R.string.itin_car_additional_pricing_info_late_fees_extra_hour_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("extra_hour_charges", extraHourChargesFormatted2))));
        }
        if (arrayList.size() > 1) {
            getLateFeesContentTextCompletion().invoke(this.tripTextUtil.getSpannableStringForClickableInlineLink(CollectionsKt.m123302E0(arrayList, "<br>", null, null, 0, null, null, 62, null), getUrlCompletion()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit urlCompletion$lambda$3(WebViewLauncher webViewLauncher, GuestAndSharedHelper guestAndSharedHelper, ItinIdentifier itinIdentifier, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        WebViewLauncher.DefaultImpls.launchWebViewActivity$default(webViewLauncher, C9867R.string.itin_price_summary_additional_info_button_text, url, null, false, guestAndSharedHelper.isProductGuestOrShared(itinIdentifier), false, false, 104, null);
        return Unit.f159932a;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingAdditionInfoViewModel
    @NotNull
    public Function1<CharSequence, Unit> getAdditionalChargesHeaderContentCompletion() {
        return this.additionalChargesHeaderContentCompletion;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingAdditionInfoViewModel
    @NotNull
    public String getAdditionalChargesHeaderText() {
        return this.additionalChargesHeaderText;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingAdditionInfoViewModel
    @NotNull
    public Function1<CharSequence, Unit> getChargesForRefuelingContentTextCompletion() {
        return this.chargesForRefuelingContentTextCompletion;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingAdditionInfoViewModel
    @NotNull
    public String getChargesForRefuelingHeaderText() {
        return this.chargesForRefuelingHeaderText;
    }

    @NotNull
    public final InterfaceC4106k0<Itin> getItinObserver() {
        return this.itinObserver;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingAdditionInfoViewModel
    @NotNull
    public Function1<CharSequence, Unit> getLateFeesContentTextCompletion() {
        return this.lateFeesContentTextCompletion;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingAdditionInfoViewModel
    @NotNull
    public String getLateFeesHeaderText() {
        return this.lateFeesHeaderText;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingAdditionInfoViewModel
    @NotNull
    public String getToolbarTitle() {
        return this.toolbarTitle;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingAdditionInfoViewModel
    @NotNull
    public Function1<String, Unit> getUrlCompletion() {
        return this.urlCompletion;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingAdditionInfoViewModel
    public void setAdditionalChargesHeaderContentCompletion(@NotNull Function1<? super CharSequence, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.additionalChargesHeaderContentCompletion = function1;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingAdditionInfoViewModel
    public void setAdditionalChargesHeaderText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.additionalChargesHeaderText = str;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingAdditionInfoViewModel
    public void setChargesForRefuelingContentTextCompletion(@NotNull Function1<? super CharSequence, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.chargesForRefuelingContentTextCompletion = function1;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingAdditionInfoViewModel
    public void setChargesForRefuelingHeaderText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.chargesForRefuelingHeaderText = str;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingAdditionInfoViewModel
    public void setLateFeesContentTextCompletion(@NotNull Function1<? super CharSequence, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.lateFeesContentTextCompletion = function1;
    }

    @Override // com.expedia.bookings.itin.car.pricingRewards.CarItinPricingAdditionInfoViewModel
    public void setLateFeesHeaderText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lateFeesHeaderText = str;
    }
}
