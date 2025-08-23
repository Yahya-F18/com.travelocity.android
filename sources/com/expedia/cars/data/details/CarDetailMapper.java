package com.expedia.cars.data.details;

import com.expedia.cars.data.DataMapperUtilityKt;
import com.expedia.cars.data.feedback.FeedbackOption;
import com.expedia.cars.data.feedback.Option;
import com.expedia.cars.domain.Mapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p579rl.CarDetailQuery;
import s30.TripsSaveItem;
import tl.CarActionableItem;
import tl.CarBreakupComponent;
import tl.CarDetailMessagingCard;
import tl.CarOfferBadge;
import tl.CarPhrase;
import tl.CarPickupRequirementDetailsForSupplier;
import tl.CarPriceInfo;
import tl.CarShareFeedbackAction;
import tl.DetailFeature;
import tl.DetailMoney;
import tl.PickUpInstructions;
import tl.PickupRequirement;
import tl.UserFeedback;
import tl.UserFeedbackOption;

/* compiled from: CarDetailMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/cars/data/details/CarDetailMapper;", "Lcom/expedia/cars/domain/Mapper;", "Lrl/a$t;", "Lcom/expedia/cars/data/details/CarDetails;", "<init>", "()V", "input", "map", "(Lrl/a$t;)Lcom/expedia/cars/data/details/CarDetails;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarDetailMapper implements Mapper<CarDetailQuery.Data, CarDetails> {
    public static final int $stable = 0;

    @Override // com.expedia.cars.domain.Mapper
    @NotNull
    public CarDetails map(@NotNull CarDetailQuery.Data input) {
        AdditionalBenefits additionalBenefits;
        ArrayList arrayList;
        String description;
        String title;
        OneKeyDetails oneKeyDetails;
        ArrayList arrayList2;
        List list;
        String str;
        InclusionDetails inclusionDetails;
        ArrayList arrayList3;
        TitleSubInfo titleSubInfo;
        TitleSubInfo titleSubInfo2;
        CarMessagingCard carMessagingCard;
        PriceDetails priceDetails;
        DiscountBadge discountBadge;
        CarDetailQuery.PriceSummary priceSummary;
        CarMessagingCard carMessagingCard2;
        DetailSummary detailSummary;
        AvailableAccessories availableAccessories;
        PriceSubInfo priceSubInfo;
        Reference reference;
        ArrayList arrayList4;
        RentalProtectionInfo rentalProtectionInfo;
        TripsSaveItemWrapper tripsSaveItemWrapper;
        RentalProtectionInfo rentalProtectionInfo2;
        ReviewsSummary reviewsSummary;
        ShareFeedbackAction shareFeedbackAction;
        TitleSubInfo titleSubInfo3;
        TitleSubInfo titleSubInfo4;
        VariantsSummary variantsSummary;
        ArrayList arrayList5;
        String strM120541e;
        ke.Image image;
        CarDetailQuery.Image image2;
        ke.Image image3;
        String strM120543g;
        CarDetailQuery.Image image4;
        ke.Image image5;
        List<CarDetailQuery.Attribute> listM205603a;
        TitleSubInfo titleSubInfo5;
        VariantsSummary variantsSummary2;
        Info info;
        CarActionableItem carActionableItem;
        DetailFeature.VehicleFeatureDialog vehicleFeatureDialog;
        DetailFeature.CarActionableItem carActionableItem2;
        tl.CarActionableItem carActionableItem3;
        com.bex.graphqlmodels.egds.fragment.Icon icon;
        com.bex.graphqlmodels.egds.fragment.Icon icon2;
        CarShareFeedbackAction carShareFeedbackAction;
        com.bex.graphqlmodels.egds.fragment.Icon icon3;
        CarDetailMessagingCard carDetailMessagingCard;
        CarDetailQuery.ReviewsSummary reviewsSummary2;
        CarReviewDialogContent carReviewDialogContent;
        ke.Image image6;
        ke.Image image7;
        tl.CarActionableItem carActionableItem4;
        com.bex.graphqlmodels.egds.fragment.Icon icon4;
        tl.CarActionableItem carActionableItem5;
        CarDetailQuery.TripsSaveItem tripsSaveItem;
        PickupRequirement pickupRequirement;
        CarPriceInfo carPriceInfo;
        CarOfferBadge carOfferBadge;
        com.bex.graphqlmodels.egds.fragment.Icon icon5;
        CarDetailQuery.Summary summary;
        ArrayList arrayList6;
        BreakupSection breakupSection;
        CarBreakupComponent carBreakupComponent;
        CarDetailMessagingCard carDetailMessagingCard2;
        Mark mark;
        com.bex.graphqlmodels.egds.fragment.Icon icon6;
        OfferBadge offerBadge;
        CarOfferBadge carOfferBadge2;
        Mark mark2;
        com.bex.graphqlmodels.egds.fragment.Icon icon7;
        CarDetailMessagingCard carDetailMessagingCard3;
        CarDetailMessagingCard carDetailMessagingCard4;
        CarDetailMessagingCard carDetailMessagingCard5;
        List<CarDetailQuery.Accessory> listM205422a;
        BenefitItem benefitItem;
        com.bex.graphqlmodels.egds.fragment.Icon icon8;
        Intrinsics.checkNotNullParameter(input, "input");
        CarDetailQuery.CarDetail carDetail = input.getCarDetail();
        List listM123527n = C41063f.m123527n();
        CarDetailQuery.AdditionalBenefits additionalBenefits2 = carDetail.getAdditionalBenefits();
        if (additionalBenefits2 != null) {
            List<CarDetailQuery.Benefit> listM205361a = additionalBenefits2.m205361a();
            ArrayList arrayList7 = new ArrayList(C41064g.m123540y(listM205361a, 10));
            Iterator<T> it = listM205361a.iterator();
            while (it.hasNext()) {
                CarPhrase.OnCarPhraseIconText onCarPhraseIconText = ((CarDetailQuery.Benefit) it.next()).getCarPhrase().getOnCarPhraseIconText();
                if (onCarPhraseIconText != null) {
                    String text = onCarPhraseIconText.getText();
                    CarPhrase.Icon icon9 = onCarPhraseIconText.getIcon();
                    benefitItem = new BenefitItem(text, (icon9 == null || (icon8 = icon9.getIcon()) == null) ? null : DataMapperUtilityKt.toIcon(icon8));
                } else {
                    benefitItem = null;
                }
                arrayList7.add(benefitItem);
            }
            additionalBenefits = new AdditionalBenefits(additionalBenefits2.getHeadingText(), CollectionsKt.m123355s0(arrayList7));
        } else {
            additionalBenefits = null;
        }
        CarDetailQuery.AvailableAccessories availableAccessories2 = carDetail.getAvailableAccessories();
        if (availableAccessories2 == null || (listM205422a = availableAccessories2.m205422a()) == null) {
            arrayList = null;
        } else {
            List<CarDetailQuery.Accessory> list2 = listM205422a;
            arrayList = new ArrayList(C41064g.m123540y(list2, 10));
            for (CarDetailQuery.Accessory accessory : list2) {
                arrayList.add(new Accessory(accessory.getAccessibility(), accessory.getAnalytics().getCarAnalytics(), accessory.getId(), accessory.getName(), accessory.getPrice(), accessory.getPricePeriod(), accessory.getSelectionState(), accessory.getToken()));
            }
        }
        CarDetailQuery.AvailableAccessories availableAccessories3 = carDetail.getAvailableAccessories();
        String str2 = "";
        if (availableAccessories3 == null || (description = availableAccessories3.getDescription()) == null) {
            description = "";
        }
        CarDetailQuery.AvailableAccessories availableAccessories4 = carDetail.getAvailableAccessories();
        if (availableAccessories4 == null || (title = availableAccessories4.getTitle()) == null) {
            title = "";
        }
        AvailableAccessories availableAccessories5 = new AvailableAccessories(arrayList, description, title);
        AdditionalBenefits additionalBenefits3 = additionalBenefits;
        String carOfferToken = carDetail.getCarOfferToken();
        CarDetailQuery.Deal deal = carDetail.getDeal();
        CarMessagingCard carMessagingCard3 = (deal == null || (carDetailMessagingCard5 = deal.getCarDetailMessagingCard()) == null) ? null : CarDetailMapperKt.toCarMessagingCard(carDetailMessagingCard5);
        DetailSummary detailSummary2 = new DetailSummary("");
        CarDetailQuery.DropOffCharge dropOffCharge = carDetail.getDropOffCharge();
        CarMessagingCard carMessagingCard4 = (dropOffCharge == null || (carDetailMessagingCard4 = dropOffCharge.getCarDetailMessagingCard()) == null) ? null : CarDetailMapperKt.toCarMessagingCard(carDetailMessagingCard4);
        CarDetailQuery.EaseCancel easeCancel = carDetail.getEaseCancel();
        CarMessagingCard carMessagingCard5 = (easeCancel == null || (carDetailMessagingCard3 = easeCancel.getCarDetailMessagingCard()) == null) ? null : CarDetailMapperKt.toCarMessagingCard(carDetailMessagingCard3);
        CarDetailQuery.ImportantInfo importantInfo = carDetail.getImportantInfo();
        List<CarDetailQuery.ImportantInfoItem> listM205574a = importantInfo.m205574a();
        ArrayList arrayList8 = new ArrayList(C41064g.m123540y(listM205574a, 10));
        for (CarDetailQuery.ImportantInfoItem importantInfoItem : listM205574a) {
            arrayList8.add(new ImportantInfoItem(importantInfoItem.getAnalytics().getCarAnalytics(), importantInfoItem.m205598b(), importantInfoItem.getName(), importantInfoItem.getSubtext()));
            carDetail = carDetail;
            additionalBenefits3 = additionalBenefits3;
        }
        CarDetailQuery.CarDetail carDetail2 = carDetail;
        AdditionalBenefits additionalBenefits4 = additionalBenefits3;
        ImportantInfo importantInfo2 = new ImportantInfo(arrayList8, importantInfo.m205575b(), CarDetailMapperKt.toCarActionableItem(importantInfo.getRulesAndRestrictions().getCarActionableItem()), carDetail2.getImportantInfo().getTitle());
        CarDetailQuery.OneKeyDetails oneKeyDetails2 = carDetail2.getOneKeyDetails();
        if (oneKeyDetails2 != null) {
            CarDetailQuery.EarnBanner earnBanner = oneKeyDetails2.getEarnBanner();
            if (earnBanner == null || (carOfferBadge2 = earnBanner.getCarOfferBadge()) == null) {
                offerBadge = null;
            } else {
                CarOfferBadge.Icon icon10 = carOfferBadge2.getIcon();
                Icon icon11 = (icon10 == null || (icon7 = icon10.getIcon()) == null) ? null : DataMapperUtilityKt.toIcon(icon7);
                CarOfferBadge.Mark mark3 = carOfferBadge2.getMark();
                if (mark3 != null) {
                    String id4 = mark3.getId();
                    CarOfferBadge.Url url = mark3.getUrl();
                    mark2 = new Mark(id4, url != null ? url.getValue() : null);
                } else {
                    mark2 = null;
                }
                offerBadge = new OfferBadge(icon11, mark2, carOfferBadge2.getText(), carOfferBadge2.getTheme());
            }
            oneKeyDetails = new OneKeyDetails(offerBadge, oneKeyDetails2.getIsOfferEligibleForBurn(), oneKeyDetails2.getIsOneKeyEnrolled());
        } else {
            oneKeyDetails = null;
        }
        List<CarDetailQuery.OfferBadge> listM205482o = carDetail2.m205482o();
        if (listM205482o != null) {
            List<CarDetailQuery.OfferBadge> list3 = listM205482o;
            ArrayList arrayList9 = new ArrayList(C41064g.m123540y(list3, 10));
            Iterator<T> it4 = list3.iterator();
            while (it4.hasNext()) {
                CarOfferBadge carOfferBadge3 = ((CarDetailQuery.OfferBadge) it4.next()).getCarOfferBadge();
                CarOfferBadge.Icon icon12 = carOfferBadge3.getIcon();
                Icon icon13 = (icon12 == null || (icon6 = icon12.getIcon()) == null) ? null : DataMapperUtilityKt.toIcon(icon6);
                CarOfferBadge.Mark mark4 = carOfferBadge3.getMark();
                if (mark4 != null) {
                    String id5 = mark4.getId();
                    CarOfferBadge.Url url2 = mark4.getUrl();
                    mark = new Mark(id5, url2 != null ? url2.getValue() : null);
                } else {
                    mark = null;
                }
                arrayList9.add(new OfferBadge(icon13, mark, carOfferBadge3.getText(), carOfferBadge3.getTheme()));
            }
            arrayList2 = arrayList9;
        } else {
            arrayList2 = null;
        }
        CarDetailQuery.InclusionsDetail inclusionsDetail = carDetail2.getInclusionsDetail();
        if (inclusionsDetail != null) {
            String title2 = inclusionsDetail.getTitle();
            String text2 = inclusionsDetail.getText();
            List<CarDetailQuery.Inclusion> listM205631a = inclusionsDetail.m205631a();
            ArrayList arrayList10 = new ArrayList(C41064g.m123540y(listM205631a, 10));
            Iterator it5 = listM205631a.iterator();
            while (it5.hasNext()) {
                CarDetailQuery.Inclusion inclusion = (CarDetailQuery.Inclusion) it5.next();
                arrayList10.add(new Inclusions(inclusion.getAnalytics().getCarAnalytics(), inclusion.getDescription(), inclusion.getSummary(), inclusion.getTitle()));
                listM123527n = listM123527n;
                it5 = it5;
                carOfferToken = carOfferToken;
            }
            list = listM123527n;
            str = carOfferToken;
            inclusionDetails = new InclusionDetails(arrayList10, text2, title2);
        } else {
            list = listM123527n;
            str = carOfferToken;
            inclusionDetails = null;
        }
        List<CarDetailQuery.LoyaltyInfo> listM205481n = carDetail2.m205481n();
        if (listM205481n != null) {
            List<CarDetailQuery.LoyaltyInfo> list4 = listM205481n;
            ArrayList arrayList11 = new ArrayList(C41064g.m123540y(list4, 10));
            for (CarDetailQuery.LoyaltyInfo loyaltyInfo : list4) {
                CarPhrase.OnCarActionableItem onCarActionableItem = loyaltyInfo.getCarPhrase().getOnCarActionableItem();
                tl.CarActionableItem carActionableItem6 = onCarActionableItem != null ? onCarActionableItem.getCarActionableItem() : null;
                CarPhrase.OnCarPhraseText onCarPhraseText = loyaltyInfo.getCarPhrase().getOnCarPhraseText();
                arrayList11.add(new CarPhrase(carActionableItem6 != null ? CarDetailMapperKt.toCarActionableItem(carActionableItem6) : null, onCarPhraseText != null ? new CarPhraseText(onCarPhraseText.getText()) : null));
            }
            arrayList3 = arrayList11;
        } else {
            arrayList3 = null;
        }
        CarDetailQuery.OnlineCheckInInfo onlineCheckInInfo = carDetail2.getOnlineCheckInInfo();
        if (onlineCheckInInfo != null) {
            String title3 = onlineCheckInInfo.getTitle();
            List<CarDetailQuery.Info> listM205448a = onlineCheckInInfo.m205448a();
            ArrayList arrayList12 = new ArrayList(C41064g.m123540y(listM205448a, 10));
            Iterator<T> it6 = listM205448a.iterator();
            while (it6.hasNext()) {
                CarPhrase.OnCarPhraseText onCarPhraseText2 = ((CarDetailQuery.Info) it6.next()).getCarPhrase().getOnCarPhraseText();
                String text3 = onCarPhraseText2 != null ? onCarPhraseText2.getText() : null;
                if (text3 == null) {
                    text3 = "";
                }
                arrayList12.add(text3);
            }
            titleSubInfo = new TitleSubInfo(title3, arrayList12);
        } else {
            titleSubInfo = null;
        }
        CarDetailQuery.PriceAlert priceAlert = carDetail2.getPriceAlert();
        CarMessagingCard carMessagingCard6 = (priceAlert == null || (carDetailMessagingCard2 = priceAlert.getCarDetailMessagingCard()) == null) ? null : CarDetailMapperKt.toCarMessagingCard(carDetailMessagingCard2);
        CarDetailQuery.PriceDetails priceDetails2 = carDetail2.getPriceDetails();
        if (priceDetails2 != null) {
            List<CarDetailQuery.BreakupSection> listM205578a = priceDetails2.m205578a();
            titleSubInfo2 = titleSubInfo;
            ArrayList arrayList13 = new ArrayList(C41064g.m123540y(listM205578a, 10));
            Iterator it7 = listM205578a.iterator();
            while (it7.hasNext()) {
                CarDetailQuery.BreakupSection breakupSection2 = (CarDetailQuery.BreakupSection) it7.next();
                String id6 = breakupSection2.getCarBreakupComponent().getId();
                Iterator it8 = it7;
                List<CarBreakupComponent.LineItem> listM230010b = breakupSection2.getCarBreakupComponent().m230010b();
                CarMessagingCard carMessagingCard7 = carMessagingCard6;
                CarDetailQuery.PriceDetails priceDetails3 = priceDetails2;
                ArrayList arrayList14 = new ArrayList(C41064g.m123540y(listM230010b, 10));
                Iterator<T> it9 = listM230010b.iterator();
                while (it9.hasNext()) {
                    arrayList14.add(CarDetailMapperKt.toLineItem(((CarBreakupComponent.LineItem) it9.next()).getCarBreakupLineItem()));
                }
                arrayList13.add(new BreakupSection(id6, arrayList14, breakupSection2.getCarBreakupComponent().getTitle()));
                priceDetails2 = priceDetails3;
                it7 = it8;
                carMessagingCard6 = carMessagingCard7;
            }
            carMessagingCard = carMessagingCard6;
            CarDetailQuery.PriceDetails priceDetails4 = priceDetails2;
            Action action = DataMapperUtilityKt.toAction(priceDetails4.getCloseAction().getCarAction());
            Icon icon14 = DataMapperUtilityKt.toIcon(priceDetails4.getCloseIcon().getIcon());
            CarActionableItem carActionableItem7 = CarDetailMapperKt.toCarActionableItem(priceDetails4.getPriceDetailsButton().getCarActionableItem());
            CarDetailQuery.Summary summary2 = priceDetails4.getSummary();
            List<CarDetailQuery.LineItem> listM205514a = summary2.m205514a();
            ArrayList arrayList15 = new ArrayList(C41064g.m123540y(listM205514a, 10));
            Iterator<T> it10 = listM205514a.iterator();
            while (it10.hasNext()) {
                arrayList15.add(CarDetailMapperKt.toLineItem(((CarDetailQuery.LineItem) it10.next()).getCarBreakupLineItem()));
            }
            CarDetailQuery.NotIncludedInTotal notIncludedInTotal = summary2.getNotIncludedInTotal();
            if (notIncludedInTotal == null || (carBreakupComponent = notIncludedInTotal.getCarBreakupComponent()) == null) {
                summary = summary2;
                arrayList6 = arrayList13;
                breakupSection = null;
            } else {
                String id7 = carBreakupComponent.getId();
                List<CarBreakupComponent.LineItem> listM230010b2 = carBreakupComponent.m230010b();
                summary = summary2;
                arrayList6 = arrayList13;
                ArrayList arrayList16 = new ArrayList(C41064g.m123540y(listM230010b2, 10));
                Iterator<T> it11 = listM230010b2.iterator();
                while (it11.hasNext()) {
                    arrayList16.add(CarDetailMapperKt.toLineItem(((CarBreakupComponent.LineItem) it11.next()).getCarBreakupLineItem()));
                }
                breakupSection = new BreakupSection(id7, arrayList16, carBreakupComponent.getTitle());
            }
            priceDetails = new PriceDetails(arrayList6, action, icon14, carActionableItem7, new Summary(arrayList15, breakupSection, summary.getTitle(), summary.getTotal()), priceDetails4.getTitle());
        } else {
            titleSubInfo2 = titleSubInfo;
            carMessagingCard = carMessagingCard6;
            priceDetails = null;
        }
        CarDetailQuery.PriceSummary priceSummary2 = carDetail2.getPriceSummary();
        String accessibility = priceSummary2.getAccessibility();
        CarDetailQuery.DiscountBadge discountBadge2 = priceSummary2.getDiscountBadge();
        if (discountBadge2 == null || (carOfferBadge = discountBadge2.getCarOfferBadge()) == null) {
            discountBadge = null;
        } else {
            CarOfferBadge.Icon icon15 = carOfferBadge.getIcon();
            discountBadge = new DiscountBadge((icon15 == null || (icon5 = icon15.getIcon()) == null) ? null : DataMapperUtilityKt.toIcon(icon5), new Mark("", null), carOfferBadge.getText(), carOfferBadge.getTheme());
        }
        CarDetailQuery.Lead lead = priceSummary2.getLead();
        if (lead == null || (carPriceInfo = lead.getCarPriceInfo()) == null) {
            priceSummary = priceSummary2;
            carMessagingCard2 = carMessagingCard3;
            detailSummary = detailSummary2;
            availableAccessories = availableAccessories5;
            priceSubInfo = null;
        } else {
            String accessibility2 = carPriceInfo.getAccessibility();
            CarDetailQuery.Lead lead2 = priceSummary2.getLead();
            Intrinsics.m123812g(lead2);
            DetailMoney detailMoney = lead2.getPrice().getDetailMoney();
            double amount = detailMoney.getAmount();
            String formatted = detailMoney.getFormatted();
            DetailMoney.CurrencyInfo currencyInfo = detailMoney.getCurrencyInfo();
            String code = currencyInfo != null ? currencyInfo.getCode() : null;
            priceSummary = priceSummary2;
            String str3 = code == null ? "" : code;
            DetailMoney.CurrencyInfo currencyInfo2 = detailMoney.getCurrencyInfo();
            String symbol = currencyInfo2 != null ? currencyInfo2.getSymbol() : null;
            carMessagingCard2 = carMessagingCard3;
            String str4 = symbol == null ? "" : symbol;
            DetailMoney.CurrencyInfo currencyInfo3 = detailMoney.getCurrencyInfo();
            String name = currencyInfo3 != null ? currencyInfo3.getName() : null;
            detailSummary = detailSummary2;
            String str5 = name == null ? "" : name;
            availableAccessories = availableAccessories5;
            priceSubInfo = new PriceSubInfo(accessibility2, new Price(amount, formatted, new CurrencyInfo(str3, str5, str4)), carPriceInfo.getQualifier());
        }
        CarDetailQuery.PaymentInfo paymentInfo = priceSummary.getPaymentInfo();
        PaymentInfo paymentInfo2 = paymentInfo != null ? new PaymentInfo(paymentInfo.m205496a(), DataMapperUtilityKt.toIcon(paymentInfo.getIcon().getIcon()), paymentInfo.getText()) : null;
        List listM123527n2 = C41063f.m123527n();
        List listM123527n3 = C41063f.m123527n();
        CarDetailQuery.Reference reference2 = priceSummary.getReference();
        if (reference2 != null) {
            String additionalInfo = reference2.getAdditionalInfo();
            DetailMoney detailMoney2 = reference2.getPrice().getDetailMoney();
            double amount2 = detailMoney2.getAmount();
            String formatted2 = detailMoney2.getFormatted();
            DetailMoney.CurrencyInfo currencyInfo4 = detailMoney2.getCurrencyInfo();
            String code2 = currencyInfo4 != null ? currencyInfo4.getCode() : null;
            if (code2 == null) {
                code2 = "";
            }
            DetailMoney.CurrencyInfo currencyInfo5 = detailMoney2.getCurrencyInfo();
            String symbol2 = currencyInfo5 != null ? currencyInfo5.getSymbol() : null;
            if (symbol2 == null) {
                symbol2 = "";
            }
            DetailMoney.CurrencyInfo currencyInfo6 = detailMoney2.getCurrencyInfo();
            String name2 = currencyInfo6 != null ? currencyInfo6.getName() : null;
            if (name2 == null) {
                name2 = "";
            }
            reference = new Reference(additionalInfo, new Price(amount2, formatted2, new CurrencyInfo(code2, name2, symbol2)));
        } else {
            reference = null;
        }
        CarPriceInfo carPriceInfo2 = priceSummary.getTotal().getCarPriceInfo();
        String accessibility3 = carPriceInfo2.getAccessibility();
        DetailMoney detailMoney3 = priceSummary.getTotal().getPrice().getDetailMoney();
        double amount3 = detailMoney3.getAmount();
        String formatted3 = detailMoney3.getFormatted();
        DetailMoney.CurrencyInfo currencyInfo7 = detailMoney3.getCurrencyInfo();
        String code3 = currencyInfo7 != null ? currencyInfo7.getCode() : null;
        if (code3 == null) {
            code3 = "";
        }
        DetailMoney.CurrencyInfo currencyInfo8 = detailMoney3.getCurrencyInfo();
        String symbol3 = currencyInfo8 != null ? currencyInfo8.getSymbol() : null;
        if (symbol3 == null) {
            symbol3 = "";
        }
        DetailMoney.CurrencyInfo currencyInfo9 = detailMoney3.getCurrencyInfo();
        String name3 = currencyInfo9 != null ? currencyInfo9.getName() : null;
        if (name3 == null) {
            name3 = "";
        }
        PriceSubInfo priceSubInfo2 = new PriceSubInfo(accessibility3, new Price(amount3, formatted3, new CurrencyInfo(code3, name3, symbol3)), carPriceInfo2.getQualifier());
        List<CarDetailQuery.PairConfidenceMessage> listM205485r = carDetail2.m205485r();
        if (listM205485r != null) {
            List<CarDetailQuery.PairConfidenceMessage> list5 = listM205485r;
            ArrayList arrayList17 = new ArrayList(C41064g.m123540y(list5, 10));
            Iterator<T> it12 = list5.iterator();
            while (it12.hasNext()) {
                arrayList17.add(((CarDetailQuery.PairConfidenceMessage) it12.next()).getCarPhrase());
            }
            arrayList4 = arrayList17;
        } else {
            arrayList4 = null;
        }
        PriceSummary priceSummary3 = new PriceSummary(accessibility, discountBadge, priceSubInfo, null, paymentInfo2, listM123527n3, listM123527n2, reference, false, priceSubInfo2, arrayList4);
        String str6 = str;
        List listM123527n4 = C41063f.m123527n();
        CarDetailQuery.RentalLocations rentalLocations = carDetail2.getRentalLocations();
        Location location = CarDetailMapperKt.toLocation(rentalLocations.getDropOffLocation().getCarRentalLocationDetail());
        boolean isLocationDataMerged = rentalLocations.getIsLocationDataMerged();
        Location location2 = CarDetailMapperKt.toLocation(rentalLocations.getPickUpLocation().getCarRentalLocationDetail());
        String title4 = rentalLocations.getTitle();
        CarDetailQuery.PickUpLocationInstructions pickUpLocationInstructions = rentalLocations.getPickUpLocationInstructions();
        PickUpInstructions pickUpInstructions = pickUpLocationInstructions != null ? pickUpLocationInstructions.getPickUpInstructions() : null;
        CarDetailQuery.PickupRequirementDetailsForSupplier pickupRequirementDetailsForSupplier = rentalLocations.getPickupRequirementDetailsForSupplier();
        CarPickupRequirementDetailsForSupplier carPickupRequirementDetailsForSupplier = pickupRequirementDetailsForSupplier != null ? pickupRequirementDetailsForSupplier.getCarPickupRequirementDetailsForSupplier() : null;
        CarDetailQuery.PickupRequirement pickupRequirement2 = carDetail2.getRentalLocations().getPickupRequirement();
        RentalLocations rentalLocations2 = new RentalLocations(location, isLocationDataMerged, location2, pickUpInstructions, carPickupRequirementDetailsForSupplier, title4, (pickupRequirement2 == null || (pickupRequirement = pickupRequirement2.getPickupRequirement()) == null) ? null : CarDetailMapperKt.toCarsPickupRequirements(pickupRequirement));
        carDetail2.getTripsSaveItemWrapper();
        CarDetailQuery.TripsSaveItemWrapper tripsSaveItemWrapper2 = carDetail2.getTripsSaveItemWrapper();
        TripsSaveItem tripsSaveItem2 = (tripsSaveItemWrapper2 == null || (tripsSaveItem = tripsSaveItemWrapper2.getTripsSaveItem()) == null) ? null : tripsSaveItem.getTripsSaveItem();
        CarDetailQuery.TripsSaveItemWrapper tripsSaveItemWrapper3 = carDetail2.getTripsSaveItemWrapper();
        TripsSaveItemWrapper tripsSaveItemWrapper4 = new TripsSaveItemWrapper(tripsSaveItem2, tripsSaveItemWrapper3 != null ? tripsSaveItemWrapper3.getVariant() : null);
        CarDetailQuery.RentalProtectionInfo rentalProtectionInfo3 = carDetail2.getRentalProtectionInfo();
        if (rentalProtectionInfo3 != null) {
            List<CarDetailQuery.RentalProtectionCard> listM205376a = rentalProtectionInfo3.m205376a();
            ArrayList arrayList18 = new ArrayList(C41064g.m123540y(listM205376a, 10));
            Iterator<T> it13 = listM205376a.iterator();
            while (it13.hasNext()) {
                tl.RentalProtectionCard rentalProtectionCard = ((CarDetailQuery.RentalProtectionCard) it13.next()).getRentalProtectionCard();
                arrayList18.add(new RentalProtectionCard(CarDetailMapperKt.toCarActionableItem(rentalProtectionCard.getClickAction().getCarActionableItem()), rentalProtectionCard.getDialog(), rentalProtectionCard.m230438c(), null, null, rentalProtectionCard.getPriceSummary(), CarDetailMapperKt.toCarActionableItem(rentalProtectionCard.getSeeDetailsAction().getCarActionableItem()), rentalProtectionCard.getSelected(), rentalProtectionCard.getTitle()));
            }
            rentalProtectionInfo = new RentalProtectionInfo(arrayList18, rentalProtectionInfo3.getTitle());
        } else {
            rentalProtectionInfo = null;
        }
        CarDetailQuery.ReviewsSummary reviewsSummary3 = carDetail2.getReviewsSummary();
        if (reviewsSummary3 != null) {
            CarDetailQuery.DialogContent dialogContent = reviewsSummary3.getDialogContent();
            if (dialogContent != null) {
                String description2 = dialogContent.getDescription();
                String disclaimerTitle = dialogContent.getDisclaimerTitle();
                List listM123518e = C41062e.m123518e(dialogContent.getDisclaimerFullDescription());
                CarDetailQuery.DisclaimerLink disclaimerLink = dialogContent.getDisclaimerLink();
                CarActionableItem carActionableItem8 = (disclaimerLink == null || (carActionableItem5 = disclaimerLink.getCarActionableItem()) == null) ? null : CarDetailMapperKt.toCarActionableItem(carActionableItem5);
                String totalRatings = dialogContent.getTotalRatings();
                List<CarDetailQuery.ReviewBreakdown> listM205592g = dialogContent.m205592g();
                ArrayList arrayList19 = new ArrayList(C41064g.m123540y(listM205592g, 10));
                for (CarDetailQuery.ReviewBreakdown reviewBreakdown : listM205592g) {
                    arrayList19.add(new ReviewBreakdown(reviewBreakdown.getDescription(), reviewBreakdown.getHeading(), reviewBreakdown.getPercentage(), reviewBreakdown.getScore()));
                    tripsSaveItemWrapper4 = tripsSaveItemWrapper4;
                    reviewsSummary3 = reviewsSummary3;
                    rentalProtectionInfo = rentalProtectionInfo;
                }
                tripsSaveItemWrapper = tripsSaveItemWrapper4;
                reviewsSummary2 = reviewsSummary3;
                rentalProtectionInfo2 = rentalProtectionInfo;
                UserFeedback userFeedback = dialogContent.getUserFeedback().getUserFeedback();
                List<UserFeedback.Option> listM229844a = userFeedback.m229844a();
                ArrayList arrayList20 = new ArrayList(C41064g.m123540y(listM229844a, 10));
                Iterator<T> it14 = listM229844a.iterator();
                while (it14.hasNext()) {
                    UserFeedbackOption userFeedbackOption = ((UserFeedback.Option) it14.next()).getUserFeedbackOption();
                    String inputHeading = userFeedbackOption.getInputHeading();
                    String inputTextPlaceholder = userFeedbackOption.getInputTextPlaceholder();
                    tl.CarActionableItem carActionableItem9 = userFeedbackOption.getOption().getCarActionableItem();
                    Action action2 = DataMapperUtilityKt.toAction(carActionableItem9.getAction().getCarAction());
                    CarActionableItem.Icon icon16 = carActionableItem9.getIcon();
                    arrayList20.add(new Option(inputHeading, inputTextPlaceholder, new FeedbackOption(action2, (icon16 == null || (icon4 = icon16.getIcon()) == null) ? null : DataMapperUtilityKt.toIcon(icon4), carActionableItem9.getTel(), carActionableItem9.getText(), null)));
                    userFeedback = userFeedback;
                }
                UserFeedback userFeedback2 = userFeedback;
                carReviewDialogContent = new CarReviewDialogContent(description2, disclaimerTitle, listM123518e, totalRatings, arrayList19, new com.expedia.cars.data.feedback.UserFeedback(arrayList20, CarDetailMapperKt.toCarActionableItem(userFeedback2.getSubmit().getCarActionableItem()), userFeedback2.getSubmitConfirmation(), userFeedback2.getUserSurveyTitle()), CarDetailMapperKt.toCarActionableItem(dialogContent.getDisclaimerTitleAction().getCarActionableItem()), carActionableItem8);
            } else {
                tripsSaveItemWrapper = tripsSaveItemWrapper4;
                reviewsSummary2 = reviewsSummary3;
                rentalProtectionInfo2 = rentalProtectionInfo;
                carReviewDialogContent = null;
            }
            CarDetailQuery.DialogTrigger dialogTrigger = reviewsSummary2.getDialogTrigger();
            CarActionableItem carActionableItem10 = (dialogTrigger == null || (carActionableItem4 = dialogTrigger.getCarActionableItem()) == null) ? null : CarDetailMapperKt.toCarActionableItem(carActionableItem4);
            String recommendedText = reviewsSummary2.getRecommendedText();
            String title5 = reviewsSummary2.getTitle();
            List<String> listM205434f = reviewsSummary2.m205434f();
            CarDetailQuery.Image1 image8 = carDetail2.getVendor().getImage();
            String strM120541e2 = (image8 == null || (image7 = image8.getImage()) == null) ? null : image7.m120541e();
            if (strM120541e2 == null) {
                strM120541e2 = "";
            }
            CarDetailQuery.Image1 image9 = carDetail2.getVendor().getImage();
            String strM120543g2 = (image9 == null || (image6 = image9.getImage()) == null) ? null : image6.m120543g();
            if (strM120543g2 == null) {
                strM120543g2 = "";
            }
            reviewsSummary = new ReviewsSummary(carReviewDialogContent, carActionableItem10, recommendedText, title5, listM205434f, new Image(strM120541e2, strM120543g2), null, 64, null);
        } else {
            tripsSaveItemWrapper = tripsSaveItemWrapper4;
            rentalProtectionInfo2 = rentalProtectionInfo;
            reviewsSummary = null;
        }
        CarDetailQuery.SaleUnlocked saleUnlocked = carDetail2.getSaleUnlocked();
        CarMessagingCard carMessagingCard8 = (saleUnlocked == null || (carDetailMessagingCard = saleUnlocked.getCarDetailMessagingCard()) == null) ? null : CarDetailMapperKt.toCarMessagingCard(carDetailMessagingCard);
        CarDetailQuery.ShareFeedbackAction shareFeedbackAction2 = carDetail2.getShareFeedbackAction();
        if (shareFeedbackAction2 == null || (carShareFeedbackAction = shareFeedbackAction2.getCarShareFeedbackAction()) == null) {
            shareFeedbackAction = null;
        } else {
            tl.CarActionableItem carActionableItem11 = carShareFeedbackAction.getButton().getCarActionableItem();
            Action action3 = DataMapperUtilityKt.toAction(carActionableItem11.getAction().getCarAction());
            CarActionableItem.Icon icon17 = carActionableItem11.getIcon();
            Icon icon18 = (icon17 == null || (icon3 = icon17.getIcon()) == null) ? null : DataMapperUtilityKt.toIcon(icon3);
            CarActionableItem.Tel tel = carActionableItem11.getTel();
            String text4 = carActionableItem11.getText();
            CarActionableItem.Url url3 = carActionableItem11.getUrl();
            shareFeedbackAction = new ShareFeedbackAction(new Button(action3, icon18, tel, text4, url3 != null ? new Url(url3.getRelativePath(), url3.getValue()) : null), carShareFeedbackAction.getText());
        }
        CarDetailQuery.SkipTheCounterInfo skipTheCounterInfo = carDetail2.getSkipTheCounterInfo();
        if (skipTheCounterInfo != null) {
            String title6 = skipTheCounterInfo.getTitle();
            List<CarDetailQuery.Info1> listM205506a = skipTheCounterInfo.m205506a();
            ArrayList arrayList21 = new ArrayList(C41064g.m123540y(listM205506a, 10));
            Iterator<T> it15 = listM205506a.iterator();
            while (it15.hasNext()) {
                CarPhrase.OnCarPhraseText onCarPhraseText3 = ((CarDetailQuery.Info1) it15.next()).getCarPhrase().getOnCarPhraseText();
                String text5 = onCarPhraseText3 != null ? onCarPhraseText3.getText() : null;
                if (text5 == null) {
                    text5 = "";
                }
                arrayList21.add(text5);
            }
            titleSubInfo3 = new TitleSubInfo(title6, arrayList21);
        } else {
            titleSubInfo3 = null;
        }
        VariantsSummary variantsSummary3 = new VariantsSummary("", C41063f.m123527n());
        CarDetailQuery.Vehicle vehicle = carDetail2.getVehicle();
        if (vehicle == null || (listM205603a = vehicle.m205603a()) == null) {
            titleSubInfo4 = titleSubInfo3;
            variantsSummary = variantsSummary3;
            arrayList5 = null;
        } else {
            List<CarDetailQuery.Attribute> list6 = listM205603a;
            ArrayList arrayList22 = new ArrayList(C41064g.m123540y(list6, 10));
            Iterator<T> it16 = list6.iterator();
            while (it16.hasNext()) {
                DetailFeature detailFeature = ((CarDetailQuery.Attribute) it16.next()).getDetailFeature();
                DetailFeature.Icon icon19 = detailFeature.getIcon();
                Icon icon20 = (icon19 == null || (icon2 = icon19.getIcon()) == null) ? null : DataMapperUtilityKt.toIcon(icon2);
                if (detailFeature.getInfo() != null) {
                    DetailFeature.Info info2 = detailFeature.getInfo();
                    if (info2 == null || (carActionableItem2 = info2.getCarActionableItem()) == null || (carActionableItem3 = carActionableItem2.getCarActionableItem()) == null) {
                        titleSubInfo5 = titleSubInfo3;
                        variantsSummary2 = variantsSummary3;
                        carActionableItem = null;
                    } else {
                        Action action4 = DataMapperUtilityKt.toAction(carActionableItem3.getAction().getCarAction());
                        CarActionableItem.Icon icon21 = carActionableItem3.getIcon();
                        Icon icon22 = (icon21 == null || (icon = icon21.getIcon()) == null) ? null : DataMapperUtilityKt.toIcon(icon);
                        String text6 = detailFeature.getText();
                        titleSubInfo5 = titleSubInfo3;
                        CarActionableItem.Url url4 = carActionableItem3.getUrl();
                        String relativePath = url4 != null ? url4.getRelativePath() : null;
                        variantsSummary2 = variantsSummary3;
                        String str7 = relativePath == null ? "" : relativePath;
                        CarActionableItem.Url url5 = carActionableItem3.getUrl();
                        String value = url5 != null ? url5.getValue() : null;
                        if (value == null) {
                            value = "";
                        }
                        carActionableItem = new CarActionableItem(action4, icon22, null, text6, new Url(str7, value));
                    }
                    DetailFeature.Info info3 = detailFeature.getInfo();
                    info = new Info(carActionableItem, (info3 == null || (vehicleFeatureDialog = info3.getVehicleFeatureDialog()) == null) ? null : new CommonDialog(vehicleFeatureDialog.getButtonText(), vehicleFeatureDialog.m229840b(), vehicleFeatureDialog.getTitle(), null, 8, null));
                } else {
                    titleSubInfo5 = titleSubInfo3;
                    variantsSummary2 = variantsSummary3;
                    info = null;
                }
                arrayList22.add(new Attribute(icon20, info, detailFeature.getText()));
                titleSubInfo3 = titleSubInfo5;
                variantsSummary3 = variantsSummary2;
            }
            titleSubInfo4 = titleSubInfo3;
            variantsSummary = variantsSummary3;
            arrayList5 = arrayList22;
        }
        CarDetailQuery.Vehicle vehicle2 = carDetail2.getVehicle();
        String category = vehicle2 != null ? vehicle2.getCategory() : null;
        CarDetailQuery.Vehicle vehicle3 = carDetail2.getVehicle();
        String description3 = vehicle3 != null ? vehicle3.getDescription() : null;
        List listM123527n5 = C41063f.m123527n();
        List listM123527n6 = C41063f.m123527n();
        CarDetailQuery.Vehicle vehicle4 = carDetail2.getVehicle();
        if (vehicle4 == null || (image4 = vehicle4.getImage()) == null || (image5 = image4.getImage()) == null || (strM120541e = image5.m120541e()) == null) {
            strM120541e = "";
        }
        CarDetailQuery.Vehicle vehicle5 = carDetail2.getVehicle();
        if (vehicle5 != null && (image2 = vehicle5.getImage()) != null && (image3 = image2.getImage()) != null && (strM120543g = image3.m120543g()) != null) {
            str2 = strM120543g;
        }
        Vehicle vehicle6 = new Vehicle(arrayList5, category, description3, listM123527n5, listM123527n6, new Image(strM120541e, str2));
        TitleSubInfo titleSubInfo6 = titleSubInfo2;
        CarDetailQuery.DirectFeedbackListing directFeedbackListing = carDetail2.getDirectFeedbackListing();
        CarDetailQuery.Image1 image10 = carDetail2.getVendor().getImage();
        return new CarDetails(list, additionalBenefits4, availableAccessories, str6, null, carMessagingCard2, detailSummary, carMessagingCard4, carMessagingCard5, null, importantInfo2, inclusionDetails, arrayList3, arrayList2, titleSubInfo6, carMessagingCard, priceDetails, priceSummary3, listM123527n4, rentalLocations2, tripsSaveItemWrapper, rentalProtectionInfo2, reviewsSummary, carMessagingCard8, shareFeedbackAction, titleSubInfo4, null, variantsSummary, vehicle6, (image10 == null || (image = image10.getImage()) == null) ? null : new Vendor(new Image(image.m120541e(), image.m120543g())), oneKeyDetails, directFeedbackListing, CarDetailMapperKt.toCarActionableItem(carDetail2.getReserveAction().getCarActionableItem()), carDetail2.getPaymentReassuranceMessage());
    }
}
