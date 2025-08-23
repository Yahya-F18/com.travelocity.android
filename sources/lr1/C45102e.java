package lr1;

import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.p063eg.shareduicomponents.common.preparecheckout.LodgingNavigateToCheckoutData;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.Date;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.CheckoutOptionInput;
import md0.DateInput;
import md0.MoneyInput;
import md0.OfferTokenInput;
import md0.PropertyNaturalKeyInput;
import md0.PropertyRoomInput;
import md0.ax1;
import md0.j00;
import org.jetbrains.annotations.NotNull;
import p755xw.PropertyNaturalKey;
import p813zj.Money;
import p815zl.AndroidLodgingPrepareCheckoutMutation;
import sy.HotelOfferNaturalKey;
import sy.LodgingForm;
import sy.LodgingPrepareCheckoutAction;
import sy.LodgingTextInput;
import sy.Offer;

/* compiled from: PrepareCheckoutViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\u000f\u001a\u00020\u000e*\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001d\u0010\u0019\u001a\u0004\u0018\u00010\u0018*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u0018*\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001b\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0000*\u00020\u0015H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u001b\u0010!\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0000*\u00020\u001bH\u0002¢\u0006\u0004\b!\u0010\"\u001a\u0017\u0010%\u001a\u00020\u00182\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&\u001a%\u0010*\u001a\u0004\u0018\u00010\u00182\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010)\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b*\u0010+\u001a!\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u0000*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0003¢\u0006\u0004\b-\u0010.\u001a\u0019\u0010/\u001a\b\u0012\u0004\u0012\u00020,0\u0000*\u00020\u001bH\u0002¢\u0006\u0004\b/\u0010\"\u001a%\u00101\u001a\b\u0012\u0004\u0012\u00020,0\u00002\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\u0002¢\u0006\u0004\b1\u00102\u001a5\u00106\u001a\b\u0012\u0004\u0012\u00020,0\u00002\u0006\u0010\u0017\u001a\u00020\u00162\b\u00103\u001a\u0004\u0018\u00010\u00042\f\u00105\u001a\b\u0012\u0004\u0012\u0002040\u0000H\u0003¢\u0006\u0004\b6\u00107\u001a\u0017\u0010:\u001a\u00020\u00042\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;\u001a\u001f\u0010<\u001a\b\u0012\u0004\u0012\u0002080\u0000*\b\u0012\u0004\u0012\u0002040\u0000H\u0002¢\u0006\u0004\b<\u00102\u001a\u0013\u0010>\u001a\u000208*\u00020=H\u0002¢\u0006\u0004\b>\u0010?¨\u0006@"}, m122960d2 = {"", "Lsy/b8$d;", "Lmd0/j00;", "type", "", "s", "(Ljava/util/List;Lmd0/j00;)Ljava/lang/String;", "Lzl/a$d;", ReqResponseLog.KEY_RESPONSE, "offerCheckoutOptions", "Lcom/eg/shareduicomponents/common/preparecheckout/LodgingNavigateToCheckoutData;", "t", "(Lzl/a$d;Ljava/util/List;)Lcom/eg/shareduicomponents/common/preparecheckout/LodgingNavigateToCheckoutData;", "Lke/z;", "Lmd0/fc0;", "w", "(Lke/z;)Lmd0/fc0;", "Lxw/y2$c;", "Lmd0/u23;", "y", "(Lxw/y2$c;)Lmd0/u23;", "Lsy/ca;", "", ShoppingDeeplinkValues.PARAMS_SHOP_WITH_POINTS, "Lmd0/uc2;", "r", "(Lsy/ca;Z)Lmd0/uc2;", "Lsy/b8;", "q", "(Lsy/b8;)Lmd0/uc2;", "Lmd0/ng2;", "p", "(Lsy/ca;)Ljava/util/List;", "o", "(Lsy/b8;)Ljava/util/List;", "Lsy/b8$g;", "totalPrice", "m", "(Lsy/b8$g;)Lmd0/uc2;", "", "amount", "currency", "n", "(Ljava/lang/Double;Ljava/lang/String;)Lmd0/uc2;", "Lmd0/i00;", "j", "(Lsy/ca;Z)Ljava/util/List;", "i", "checkoutOptions", "k", "(Ljava/util/List;)Ljava/util/List;", "fencingAttributes", "Lsy/ca$u;", "propertyNaturalKeys", "l", "(ZLjava/lang/String;Ljava/util/List;)Ljava/util/List;", "Lmd0/t13;", Element.JSON_PROPERTY_KEY, "u", "(Lmd0/t13;)Ljava/lang/String;", "x", "Lsy/p3;", Defaults.ABLY_VERSION_PARAM, "(Lsy/p3;)Lmd0/t13;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lr1.e */
/* loaded from: classes18.dex */
public final class C45102e {
    /* renamed from: i */
    public static final List<CheckoutOptionInput> m142377i(LodgingPrepareCheckoutAction lodgingPrepareCheckoutAction) {
        return m142379k(lodgingPrepareCheckoutAction.m219287d());
    }

    @Deprecated
    /* renamed from: j */
    public static final List<CheckoutOptionInput> m142378j(Offer offer, boolean z14) {
        LodgingForm lodgingForm;
        List<LodgingForm.Input> listM221275a;
        Object next;
        LodgingTextInput lodgingTextInput;
        Offer.Action1 action;
        Offer.LodgingPrepareCheckout lodgingPrepareCheckout = offer.getLodgingPrepareCheckout();
        String value = null;
        LodgingPrepareCheckoutAction lodgingPrepareCheckoutAction = (lodgingPrepareCheckout == null || (action = lodgingPrepareCheckout.getAction()) == null) ? null : action.getLodgingPrepareCheckoutAction();
        List<LodgingPrepareCheckoutAction.CheckoutOption> listM219287d = lodgingPrepareCheckoutAction != null ? lodgingPrepareCheckoutAction.m219287d() : null;
        Offer.OfferBookButton offerBookButton = offer.getOfferBookButton();
        if (offerBookButton != null && (lodgingForm = offerBookButton.getLodgingForm()) != null && (listM221275a = lodgingForm.m221275a()) != null) {
            Iterator<T> it = listM221275a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                LodgingForm.Input input = (LodgingForm.Input) next;
                if (input.getLodgingTextInput() != null) {
                    LodgingTextInput lodgingTextInput2 = input.getLodgingTextInput();
                    if (Intrinsics.m123810e(lodgingTextInput2 != null ? lodgingTextInput2.getName() : null, "fencingAttributes")) {
                        break;
                    }
                }
            }
            LodgingForm.Input input2 = (LodgingForm.Input) next;
            if (input2 != null && (lodgingTextInput = input2.getLodgingTextInput()) != null) {
                value = lodgingTextInput.getValue();
            }
        }
        List<LodgingPrepareCheckoutAction.CheckoutOption> list = listM219287d;
        return (list == null || list.isEmpty()) ? m142380l(z14, value, offer.m219436v()) : m142379k(listM219287d);
    }

    /* renamed from: k */
    public static final List<CheckoutOptionInput> m142379k(List<LodgingPrepareCheckoutAction.CheckoutOption> list) {
        j00 j00Var;
        if (list == null) {
            return C41063f.m123527n();
        }
        List<LodgingPrepareCheckoutAction.CheckoutOption> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (LodgingPrepareCheckoutAction.CheckoutOption checkoutOption : list2) {
            j00[] j00VarArrM151886c = j00.INSTANCE.m151886c();
            int length = j00VarArrM151886c.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    j00Var = null;
                    break;
                }
                j00Var = j00VarArrM151886c[i14];
                if (Intrinsics.m123810e(j00Var.getRawValue(), checkoutOption.getType())) {
                    break;
                }
                i14++;
            }
            if (j00Var == null) {
                j00Var = j00.f193266E;
            }
            arrayList.add(new CheckoutOptionInput(j00Var, checkoutOption.getValue()));
        }
        return arrayList;
    }

    @Deprecated
    /* renamed from: l */
    public static final List<CheckoutOptionInput> m142380l(boolean z14, String str, List<Offer.PropertyNaturalKey> list) {
        List<CheckoutOptionInput> listM123533t = C41063f.m123533t(new CheckoutOptionInput(j00.f193264C, String.valueOf(z14)));
        if (!list.isEmpty()) {
            listM123533t.add(new CheckoutOptionInput(j00.f193275k, m142389u(m142392x(list).get(0))));
        }
        if (str != null) {
            listM123533t.add(new CheckoutOptionInput(j00.f193273i, str));
        }
        return listM123533t;
    }

    /* renamed from: m */
    public static final MoneyInput m142381m(LodgingPrepareCheckoutAction.TotalPrice totalPrice) {
        double amount = totalPrice.getMoney().getAmount();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        Money.CurrencyInfo currencyInfo = totalPrice.getMoney().getCurrencyInfo();
        return new MoneyInput(amount, companion.m146519c(currencyInfo != null ? currencyInfo.getCode() : null));
    }

    @Deprecated
    /* renamed from: n */
    public static final MoneyInput m142382n(Double d14, String str) {
        if (d14 == null || str == null) {
            return null;
        }
        return new MoneyInput(d14.doubleValue(), AbstractC46506w0.INSTANCE.m146519c(str));
    }

    /* renamed from: o */
    public static final List<OfferTokenInput> m142383o(LodgingPrepareCheckoutAction lodgingPrepareCheckoutAction) {
        List<LodgingPrepareCheckoutAction.OfferToken> listM219289f = lodgingPrepareCheckoutAction.m219289f();
        List<LodgingPrepareCheckoutAction.OfferToken> list = listM219289f;
        if (list == null || list.isEmpty()) {
            return null;
        }
        List<LodgingPrepareCheckoutAction.OfferToken> list2 = listM219289f;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (LodgingPrepareCheckoutAction.OfferToken offerToken : list2) {
            arrayList.add(new OfferTokenInput(offerToken.getOfferToken().getLineOfBusiness(), offerToken.getOfferToken().getToken()));
        }
        return arrayList;
    }

    @Deprecated
    /* renamed from: p */
    public static final List<OfferTokenInput> m142384p(Offer offer) {
        Offer.Action1 action;
        LodgingPrepareCheckoutAction lodgingPrepareCheckoutAction;
        Offer.LodgingPrepareCheckout lodgingPrepareCheckout = offer.getLodgingPrepareCheckout();
        if (lodgingPrepareCheckout == null || (action = lodgingPrepareCheckout.getAction()) == null || (lodgingPrepareCheckoutAction = action.getLodgingPrepareCheckoutAction()) == null) {
            return null;
        }
        return m142383o(lodgingPrepareCheckoutAction);
    }

    /* renamed from: q */
    public static final MoneyInput m142385q(LodgingPrepareCheckoutAction lodgingPrepareCheckoutAction) {
        LodgingPrepareCheckoutAction.TotalPrice totalPrice = lodgingPrepareCheckoutAction.getTotalPrice();
        if (totalPrice != null) {
            return m142381m(totalPrice);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    @kotlin.Deprecated
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final md0.MoneyInput m142386r(sy.Offer r2, boolean r3) {
        /*
            sy.ca$k r0 = r2.getLodgingPrepareCheckout()
            r1 = 0
            if (r0 == 0) goto L12
            sy.ca$a r0 = r0.getAction()
            if (r0 == 0) goto L12
            sy.b8 r0 = r0.getLodgingPrepareCheckoutAction()
            goto L13
        L12:
            r0 = r1
        L13:
            if (r0 == 0) goto L1a
            sy.b8$g r0 = r0.getTotalPrice()
            goto L1b
        L1a:
            r0 = r1
        L1b:
            if (r0 == 0) goto L22
            md0.uc2 r2 = m142381m(r0)
            return r2
        L22:
            if (r3 == 0) goto L45
            sy.ca$p r3 = r2.getPriceAfterLoyaltyPointsApplied()
            if (r3 == 0) goto L2f
            sy.ca$j r3 = r3.getLead()
            goto L30
        L2f:
            r3 = r1
        L30:
            if (r3 == 0) goto L45
            sy.ca$p r3 = r2.getPriceAfterLoyaltyPointsApplied()
            if (r3 == 0) goto L43
            sy.ca$j r3 = r3.getLead()
            if (r3 == 0) goto L43
            zj.m3 r3 = r3.getMoney()
            goto L5b
        L43:
            r3 = r1
            goto L5b
        L45:
            sy.ca$o r3 = r2.getPrice()
            if (r3 == 0) goto L43
            sy.nm r3 = r3.getPropertyPrice()
            if (r3 == 0) goto L43
            sy.nm$b r3 = r3.getLead()
            if (r3 == 0) goto L43
            zj.m3 r3 = r3.getMoney()
        L5b:
            sy.ca$o r0 = r2.getPrice()
            if (r0 == 0) goto L72
            sy.nm r0 = r0.getPropertyPrice()
            if (r0 == 0) goto L72
            sy.nm$f r0 = r0.getStrikeOut()
            if (r0 == 0) goto L72
            zj.m3 r0 = r0.getMoney()
            goto L73
        L72:
            r0 = r1
        L73:
            if (r3 == 0) goto L81
            zj.m3$a r3 = r3.getCurrencyInfo()
            if (r3 == 0) goto L81
            java.lang.String r3 = r3.getCode()
            if (r3 != 0) goto L8f
        L81:
            if (r0 == 0) goto L8e
            zj.m3$a r3 = r0.getCurrencyInfo()
            if (r3 == 0) goto L8e
            java.lang.String r3 = r3.getCode()
            goto L8f
        L8e:
            r3 = r1
        L8f:
            sy.ca$o r2 = r2.getPrice()
            if (r2 == 0) goto La9
            sy.nm r2 = r2.getPropertyPrice()
            if (r2 == 0) goto La9
            sy.nm$g r2 = r2.getTotal()
            if (r2 == 0) goto La9
            double r0 = r2.getAmount()
            java.lang.Double r1 = java.lang.Double.valueOf(r0)
        La9:
            md0.uc2 r2 = m142382n(r1, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: lr1.C45102e.m142386r(sy.ca, boolean):md0.uc2");
    }

    /* renamed from: s */
    public static final String m142387s(List<LodgingPrepareCheckoutAction.CheckoutOption> list, j00 j00Var) {
        Object next;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((LodgingPrepareCheckoutAction.CheckoutOption) next).getType(), j00Var.name())) {
                break;
            }
        }
        LodgingPrepareCheckoutAction.CheckoutOption checkoutOption = (LodgingPrepareCheckoutAction.CheckoutOption) next;
        if (checkoutOption != null) {
            return checkoutOption.getValue();
        }
        return null;
    }

    /* renamed from: t */
    public static final LodgingNavigateToCheckoutData m142388t(AndroidLodgingPrepareCheckoutMutation.PrepareCheckout prepareCheckout, List<LodgingPrepareCheckoutAction.CheckoutOption> list) {
        String checkoutUrl = prepareCheckout.getCheckoutUrl();
        String tripId = prepareCheckout.getTripId();
        String checkoutSessionId = prepareCheckout.getCheckoutSessionId();
        String checkoutSessionToken = prepareCheckout.getCheckoutSessionToken();
        String checkoutErrorToken = prepareCheckout.getCheckoutErrorToken();
        String strM142387s = m142387s(list, j00.f193285u);
        Boolean boolS1 = strM142387s != null ? StringsKt.m130350s1(strM142387s) : null;
        String strM142387s2 = m142387s(list, j00.f193284t);
        Boolean boolS12 = strM142387s2 != null ? StringsKt.m130350s1(strM142387s2) : null;
        String strM142387s3 = m142387s(list, j00.f193290z);
        Boolean boolS13 = strM142387s3 != null ? StringsKt.m130350s1(strM142387s3) : null;
        String strM142387s4 = m142387s(list, j00.f193289y);
        Boolean boolS14 = strM142387s4 != null ? StringsKt.m130350s1(strM142387s4) : null;
        String strM142387s5 = m142387s(list, j00.f193286v);
        Long lQ = strM142387s5 != null ? StringsKt.m130275q(strM142387s5) : null;
        String strM142387s6 = m142387s(list, j00.f193283s);
        Long lQ2 = strM142387s6 != null ? StringsKt.m130275q(strM142387s6) : null;
        String strM142387s7 = m142387s(list, j00.f193274j);
        return new LodgingNavigateToCheckoutData(checkoutUrl, tripId, checkoutSessionId, checkoutSessionToken, checkoutErrorToken, boolS1, boolS12, boolS13, boolS14, lQ, lQ2, strM142387s7 != null ? StringsKt.m130350s1(strM142387s7) : null);
    }

    /* renamed from: u */
    public static final String m142389u(PropertyNaturalKeyInput propertyNaturalKeyInput) {
        return Intrinsics.m123810e(propertyNaturalKeyInput.getInventoryType().getRawValue(), ax1.f188156p.getRawValue()) ? "AGENCY" : propertyNaturalKeyInput.getInventoryType().getRawValue();
    }

    /* renamed from: v */
    public static final PropertyNaturalKeyInput m142390v(HotelOfferNaturalKey hotelOfferNaturalKey) {
        DateInput dateInputM142391w = m142391w(hotelOfferNaturalKey.getPropertyNaturalKey().getCheckIn().getDate());
        DateInput dateInputM142391w2 = m142391w(hotelOfferNaturalKey.getPropertyNaturalKey().getCheckOut().getDate());
        String id4 = hotelOfferNaturalKey.getPropertyNaturalKey().getId();
        ax1 inventoryType = hotelOfferNaturalKey.getPropertyNaturalKey().getInventoryType();
        AbstractC46506w0 abstractC46506w0M146519c = AbstractC46506w0.INSTANCE.m146519c(hotelOfferNaturalKey.getPropertyNaturalKey().getNoCreditCard());
        String ratePlanId = hotelOfferNaturalKey.getPropertyNaturalKey().getRatePlanId();
        String roomTypeId = hotelOfferNaturalKey.getPropertyNaturalKey().getRoomTypeId();
        List<PropertyNaturalKey.Room> listM265126j = hotelOfferNaturalKey.getPropertyNaturalKey().m265126j();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM265126j, 10));
        Iterator<T> it = listM265126j.iterator();
        while (it.hasNext()) {
            arrayList.add(m142393y((PropertyNaturalKey.Room) it.next()));
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new PropertyNaturalKeyInput(companion.m146519c(hotelOfferNaturalKey.getBusinessModelType()), dateInputM142391w, dateInputM142391w2, null, id4, inventoryType, null, null, null, abstractC46506w0M146519c, companion.m146519c(hotelOfferNaturalKey.getPropertyNaturalKey().getPetsIncluded()), ratePlanId, null, arrayList, roomTypeId, companion.m146519c(hotelOfferNaturalKey.getPropertyNaturalKey().getShoppingPath()), 4552, null);
    }

    @NotNull
    /* renamed from: w */
    public static final DateInput m142391w(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        return new DateInput(date.getDay(), date.getMonth(), date.getYear());
    }

    /* renamed from: x */
    public static final List<PropertyNaturalKeyInput> m142392x(List<Offer.PropertyNaturalKey> list) {
        List<Offer.PropertyNaturalKey> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(m142390v(((Offer.PropertyNaturalKey) it.next()).getHotelOfferNaturalKey()));
        }
        return arrayList;
    }

    /* renamed from: y */
    public static final PropertyRoomInput m142393y(PropertyNaturalKey.Room room) {
        return new PropertyRoomInput(room.m265132a(), room.getNumberOfAdults(), null, 4, null);
    }
}
