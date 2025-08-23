package com.expedia.cars.data.details;

import com.expedia.cars.data.DataMapperUtilityKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.EnumC47048bv;
import md0.EnumC47483dz;
import md0.EnumC50775tv;
import org.jetbrains.annotations.NotNull;
import re.IconFragment;
import tl.CarAction;
import tl.CarActionableItem;
import tl.CarBreakupLineItem;
import tl.CarDetailMessagingCard;
import tl.CarDetailsCardMapMarker;
import tl.CarDetailsMapLocationCard;
import tl.CarPhrase;
import tl.CarPriceBreakupDialogLineItem;
import tl.CarRentalLocationDetail;
import tl.CarVendorLocationInfo;
import tl.CardRequirement;
import tl.CarsDialog;
import tl.CarsRichText;
import tl.PickupRequirement;

/* compiled from: CarDetailMapper.kt */
@Metadata(m122959d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0013\u0010\u001e\u001a\u00020\u001d*\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0013\u0010\"\u001a\u00020!*\u00020 H\u0002¢\u0006\u0004\b\"\u0010#\u001a\u0013\u0010&\u001a\u00020%*\u00020$H\u0002¢\u0006\u0004\b&\u0010'\u001a\u0013\u0010*\u001a\u00020)*\u00020(H\u0002¢\u0006\u0004\b*\u0010+\u001a\u0013\u0010.\u001a\u00020-*\u00020,H\u0002¢\u0006\u0004\b.\u0010/\u001a\u0011\u00102\u001a\u000201*\u000200¢\u0006\u0004\b2\u00103\u001a\u0011\u00106\u001a\u000205*\u000204¢\u0006\u0004\b6\u00107\u001a\u0011\u0010:\u001a\u000209*\u000208¢\u0006\u0004\b:\u0010;¨\u0006<"}, m122960d2 = {"Lcom/bex/graphqlmodels/egds/fragment/Icon;", "Lcom/expedia/cars/data/details/Icon;", "toIcon", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;)Lcom/expedia/cars/data/details/Icon;", "Ltl/a;", "Lcom/expedia/cars/data/details/Action;", "toAction", "(Ltl/a;)Lcom/expedia/cars/data/details/Action;", "Ltl/z;", "Lcom/expedia/cars/data/details/CarMessagingCard;", "toCarMessagingCard", "(Ltl/z;)Lcom/expedia/cars/data/details/CarMessagingCard;", "Ltl/m7;", "Lcom/expedia/cars/data/details/LocationInfo;", "toLocationInfo", "(Ltl/m7;)Lcom/expedia/cars/data/details/LocationInfo;", "Ltl/w6;", "Lcom/expedia/cars/data/details/Location;", "toLocation", "(Ltl/w6;)Lcom/expedia/cars/data/details/Location;", "Ltl/o0;", "Lcom/expedia/cars/data/details/CarDetailsMap;", "toCarDetailsMap", "(Ltl/o0;)Lcom/expedia/cars/data/details/CarDetailsMap;", "Ltl/p0;", "Lcom/expedia/cars/data/details/CarDetailsMapBounds;", "toCarDetailsMapBounds", "(Ltl/p0;)Lcom/expedia/cars/data/details/CarDetailsMapBounds;", "Lzj/n;", "Lcom/expedia/cars/data/details/Coordinates;", "toCoordinates", "(Lzj/n;)Lcom/expedia/cars/data/details/Coordinates;", "Ltl/i0;", "Lcom/expedia/cars/data/details/CarDetailsCardMapMarker;", "toCarDetailsCardMapMarker", "(Ltl/i0;)Lcom/expedia/cars/data/details/CarDetailsCardMapMarker;", "Ltl/z0;", "Lcom/expedia/cars/data/details/CarDetailsMapLocationCard;", "toCarDetailsMapLocationCard", "(Ltl/z0;)Lcom/expedia/cars/data/details/CarDetailsMapLocationCard;", "Lke/c2;", "Lcom/expedia/cars/data/details/Image;", "toImage", "(Lke/c2;)Lcom/expedia/cars/data/details/Image;", "Ltl/o;", "Lcom/expedia/cars/data/details/LineItem;", "toLineItem", "(Ltl/o;)Lcom/expedia/cars/data/details/LineItem;", "Ltl/d;", "Lcom/expedia/cars/data/details/CarActionableItem;", "toCarActionableItem", "(Ltl/d;)Lcom/expedia/cars/data/details/CarActionableItem;", "Ltl/p9;", "Lcom/expedia/cars/data/details/PickupRequirements;", "toCarsPickupRequirements", "(Ltl/p9;)Lcom/expedia/cars/data/details/PickupRequirements;", "Ltl/p7;", "Lcom/expedia/cars/data/details/CardRequirement;", "toCardRequirement", "(Ltl/p7;)Lcom/expedia/cars/data/details/CardRequirement;", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarDetailMapperKt {
    private static final Action toAction(CarAction carAction) {
        String accessibility = carAction.getAccessibility();
        EnumC47048bv actionType = carAction.getActionType();
        CarAction.Analytics analytics = carAction.getAnalytics();
        return new Action(accessibility, actionType, analytics != null ? analytics.getCarAnalytics() : null);
    }

    @NotNull
    public static final CarActionableItem toCarActionableItem(@NotNull tl.CarActionableItem carActionableItem) {
        com.bex.graphqlmodels.egds.fragment.Icon icon;
        Intrinsics.checkNotNullParameter(carActionableItem, "<this>");
        Action action = DataMapperUtilityKt.toAction(carActionableItem.getAction().getCarAction());
        CarActionableItem.Icon icon2 = carActionableItem.getIcon();
        Icon icon3 = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : DataMapperUtilityKt.toIcon(icon);
        String text = carActionableItem.getText();
        CarActionableItem.Url url = carActionableItem.getUrl();
        return new CarActionableItem(action, icon3, null, text, url != null ? new Url(url.getRelativePath(), url.getValue()) : null);
    }

    private static final CarDetailsCardMapMarker toCarDetailsCardMapMarker(tl.CarDetailsCardMapMarker carDetailsCardMapMarker) {
        com.bex.graphqlmodels.egds.fragment.Icon icon;
        String labelText = carDetailsCardMapMarker.getLabelText();
        EnumC50775tv type = carDetailsCardMapMarker.getType();
        Action action = DataMapperUtilityKt.toAction(carDetailsCardMapMarker.getAction().getCarAction());
        Coordinates coordinates = toCoordinates(carDetailsCardMapMarker.getCoordinates().getCoordinates());
        CarDetailsCardMapMarker.Icon icon2 = carDetailsCardMapMarker.getIcon();
        return new CarDetailsCardMapMarker(labelText, type, action, coordinates, (icon2 == null || (icon = icon2.getIcon()) == null) ? null : DataMapperUtilityKt.toIcon(icon), toCarDetailsMapLocationCard(carDetailsCardMapMarker.getItemCard().getCarDetailsMapLocationCard()));
    }

    private static final CarDetailsMap toCarDetailsMap(tl.CarDetailsMap carDetailsMap) {
        return new CarDetailsMap(carDetailsMap.getTitle(), carDetailsMap.getDialogAccessibility(), Integer.valueOf(carDetailsMap.getZoomLevel()), toCarDetailsMapBounds(carDetailsMap.getBounds().getCarDetailsMapBounds()), toCoordinates(carDetailsMap.getCenter().getCoordinates()), toCarActionableItem(carDetailsMap.getCloseButton().getCarActionableItem()), toCarDetailsCardMapMarker(carDetailsMap.getMarker().getCarDetailsCardMapMarker()), toCarActionableItem(carDetailsMap.getViewInMapButton().getCarActionableItem()), null, null, null, 1792, null);
    }

    private static final CarDetailsMapBounds toCarDetailsMapBounds(tl.CarDetailsMapBounds carDetailsMapBounds) {
        return new CarDetailsMapBounds(toCoordinates(carDetailsMapBounds.getNortheast().getCoordinates()), toCoordinates(carDetailsMapBounds.getSouthwest().getCoordinates()));
    }

    private static final CarDetailsMapLocationCard toCarDetailsMapLocationCard(tl.CarDetailsMapLocationCard carDetailsMapLocationCard) {
        ke.Image image;
        String addressText = carDetailsMapLocationCard.getAddressText();
        List<String> listM230765d = carDetailsMapLocationCard.m230765d();
        String vendorName = carDetailsMapLocationCard.getVendorName();
        CarDetailsMapLocationCard.VendorImage vendorImage = carDetailsMapLocationCard.getVendorImage();
        return new CarDetailsMapLocationCard(addressText, listM230765d, vendorName, (vendorImage == null || (image = vendorImage.getImage()) == null) ? null : toImage(image), toCarActionableItem(carDetailsMapLocationCard.getCloseButton().getCarActionableItem()), toCarActionableItem(carDetailsMapLocationCard.getGetDirectionButton().getCarActionableItem()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CarMessagingCard toCarMessagingCard(CarDetailMessagingCard carDetailMessagingCard) {
        CardTitle cardTitle;
        CommonDialog commonDialog;
        IconFragment iconFragment;
        CarsDialog carsDialog;
        List<CarsDialog.Body> listM230360a;
        CarsDialog.Body body;
        CarsRichText carsRichText;
        List<CarDetailMessagingCard.CardDescription> listM230740b = carDetailMessagingCard.m230740b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM230740b, 10));
        Iterator<T> it = listM230740b.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            CarPhrase.OnCarPhraseText onCarPhraseText = ((CarDetailMessagingCard.CardDescription) it.next()).getCarPhrase().getOnCarPhraseText();
            if (onCarPhraseText != null) {
                text = onCarPhraseText.getText();
            }
            arrayList.add(text);
        }
        CarDetailMessagingCard.CardTitle cardTitle2 = carDetailMessagingCard.getCardTitle();
        if (cardTitle2 == null || (carsRichText = cardTitle2.getCarsRichText()) == null) {
            cardTitle = null;
        } else {
            EnumC47483dz style = carsRichText.getStyle();
            cardTitle = new CardTitle(style != null ? style.name() : null, carsRichText.getTheme(), carsRichText.getValue());
        }
        CarDetailMessagingCard.Dialog dialog = carDetailMessagingCard.getDialog();
        if (dialog == null || (carsDialog = dialog.getCarsDialog()) == null) {
            commonDialog = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            CarsDialog.Content content = carsDialog.getContent();
            if (content != null && (listM230360a = content.m230360a()) != null && (body = (CarsDialog.Body) CollectionsKt.firstOrNull(listM230360a)) != null) {
                arrayList2.add(body.getTitle().getDialogContentCarPhrase());
                Iterator<T> it4 = body.m230357a().iterator();
                while (it4.hasNext()) {
                    arrayList2.add(((CarsDialog.Body1) it4.next()).getDialogContentCarPhrase());
                }
            }
            commonDialog = new CommonDialog(carsDialog.getButtonText(), C41063f.m123527n(), carsDialog.getTitle(), arrayList2);
        }
        CarDetailMessagingCard.Icon icon = carDetailMessagingCard.getIcon();
        Icon icon2 = (icon == null || (iconFragment = icon.getIconFragment()) == null) ? null : new Icon(iconFragment.getDescription(), iconFragment.getId(), iconFragment.getToken(), iconFragment.getSize(), iconFragment.getWithBackground());
        CarDetailMessagingCard.IllustrationURL illustrationURL = carDetailMessagingCard.getIllustrationURL();
        String value = illustrationURL != null ? illustrationURL.getValue() : null;
        List<CarDetailMessagingCard.Link> listM230745g = carDetailMessagingCard.m230745g();
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM230745g, 10));
        Iterator<T> it5 = listM230745g.iterator();
        while (it5.hasNext()) {
            arrayList3.add(toCarActionableItem(((CarDetailMessagingCard.Link) it5.next()).getCarActionableItem()));
        }
        return new CarMessagingCard(null, null, arrayList, cardTitle, commonDialog, icon2, value, null, arrayList3, null);
    }

    @NotNull
    public static final CardRequirement toCardRequirement(@NotNull tl.CardRequirement cardRequirement) {
        tl.CarActionableItem carActionableItem;
        Intrinsics.checkNotNullParameter(cardRequirement, "<this>");
        Icon icon = DataMapperUtilityKt.toIcon(cardRequirement.getIcon().getIcon());
        String text = cardRequirement.getText();
        CardRequirement.Action action = cardRequirement.getAction();
        return new CardRequirement(icon, text, (action == null || (carActionableItem = action.getCarActionableItem()) == null) ? null : toCarActionableItem(carActionableItem));
    }

    @NotNull
    public static final PickupRequirements toCarsPickupRequirements(@NotNull PickupRequirement pickupRequirement) {
        Intrinsics.checkNotNullParameter(pickupRequirement, "<this>");
        return new PickupRequirements(pickupRequirement.getTitle(), toCardRequirement(pickupRequirement.getLicenseRequirement().getCardRequirement()), toCardRequirement(pickupRequirement.getCardRequirement().getCardRequirement()), pickupRequirement.getPickUpRequirementAnalytics().getCarAnalytics());
    }

    private static final Coordinates toCoordinates(p813zj.Coordinates coordinates) {
        return new Coordinates(Double.valueOf(coordinates.getLatitude()), Double.valueOf(coordinates.getLongitude()));
    }

    private static final Icon toIcon(com.bex.graphqlmodels.egds.fragment.Icon icon) {
        return new Icon(icon.getDescription(), icon.getId(), icon.getToken(), icon.getSize(), null);
    }

    private static final Image toImage(ke.Image image) {
        return new Image(image.m120541e(), image.m120543g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineItem toLineItem(CarBreakupLineItem carBreakupLineItem) {
        DialogContent dialogContent;
        RichText richText;
        CarsRichText carsRichText;
        CarAction carAction;
        com.bex.graphqlmodels.egds.fragment.Icon icon;
        ArrayList arrayList;
        String accessibility = carBreakupLineItem.getAccessibility();
        CarBreakupLineItem.DialogContent dialogContent2 = carBreakupLineItem.getDialogContent();
        if (dialogContent2 != null) {
            List<CarBreakupLineItem.BreakupContent> listM230164a = dialogContent2.m230164a();
            if (listM230164a != null) {
                List<CarBreakupLineItem.BreakupContent> list = listM230164a;
                arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    CarPriceBreakupDialogLineItem carPriceBreakupDialogLineItem = ((CarBreakupLineItem.BreakupContent) it.next()).getCarPriceBreakupDialogLineItem();
                    arrayList.add(new LineItem(carBreakupLineItem.getAccessibility(), null, null, null, null, carPriceBreakupDialogLineItem.getSubText(), carPriceBreakupDialogLineItem.getText(), carPriceBreakupDialogLineItem.getValue(), null, null, 798, null));
                }
            } else {
                arrayList = null;
            }
            CarBreakupLineItem.CommonDialog commonDialog = dialogContent2.getCommonDialog();
            dialogContent = new DialogContent(arrayList, new CommonDialog(commonDialog.getButtonText(), commonDialog.m230162b(), commonDialog.getTitle(), null, 8, null));
        } else {
            dialogContent = null;
        }
        CarBreakupLineItem.Icon icon2 = carBreakupLineItem.getIcon();
        Icon icon3 = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : DataMapperUtilityKt.toIcon(icon);
        CarBreakupLineItem.Mark mark = carBreakupLineItem.getMark();
        Mark mark2 = mark != null ? new Mark(mark.getId(), null) : null;
        CarBreakupLineItem.OpenDialogAction openDialogAction = carBreakupLineItem.getOpenDialogAction();
        Action action = (openDialogAction == null || (carAction = openDialogAction.getCarAction()) == null) ? null : DataMapperUtilityKt.toAction(carAction);
        String subText = carBreakupLineItem.getSubText();
        String text = carBreakupLineItem.getText();
        String value = carBreakupLineItem.getValue();
        String theme = carBreakupLineItem.getTheme();
        CarBreakupLineItem.RichValue richValue = carBreakupLineItem.getRichValue();
        if (richValue == null || (carsRichText = richValue.getCarsRichText()) == null) {
            richText = null;
        } else {
            EnumC47483dz style = carsRichText.getStyle();
            richText = new RichText(style != null ? style.name() : null, carsRichText.getTheme(), carsRichText.getValue());
        }
        return new LineItem(accessibility, dialogContent, icon3, mark2, action, subText, text, value, richText, theme);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Location toLocation(CarRentalLocationDetail carRentalLocationDetail) {
        tl.CarDetailsMap carDetailsMap;
        CarVendorLocationInfo carVendorLocationInfo;
        CarVendorLocationInfo carVendorLocationInfo2;
        LocationInfo locationInfo = toLocationInfo(carRentalLocationDetail.getAddress().getCarVendorLocationInfo());
        LocationInfo locationInfo2 = toLocationInfo(carRentalLocationDetail.getDateTime().getCarVendorLocationInfo());
        CarRentalLocationDetail.HoursOfOperation hoursOfOperation = carRentalLocationDetail.getHoursOfOperation();
        CarDetailsMap carDetailsMap2 = null;
        LocationInfo locationInfo3 = (hoursOfOperation == null || (carVendorLocationInfo2 = hoursOfOperation.getCarVendorLocationInfo()) == null) ? null : toLocationInfo(carVendorLocationInfo2);
        CarRentalLocationDetail.Instruction instruction = carRentalLocationDetail.getInstruction();
        LocationInfo locationInfo4 = (instruction == null || (carVendorLocationInfo = instruction.getCarVendorLocationInfo()) == null) ? null : toLocationInfo(carVendorLocationInfo);
        String title = carRentalLocationDetail.getTitle();
        CarRentalLocationDetail.MapData mapData = carRentalLocationDetail.getMapData();
        if (mapData != null && (carDetailsMap = mapData.getCarDetailsMap()) != null) {
            carDetailsMap2 = toCarDetailsMap(carDetailsMap);
        }
        return new Location(locationInfo, locationInfo2, locationInfo3, locationInfo4, title, carDetailsMap2, null, 64, null);
    }

    private static final LocationInfo toLocationInfo(CarVendorLocationInfo carVendorLocationInfo) {
        return new LocationInfo(DataMapperUtilityKt.toIcon(carVendorLocationInfo.getIcon().getIcon()), carVendorLocationInfo.m230086b(), carVendorLocationInfo.getText());
    }
}
