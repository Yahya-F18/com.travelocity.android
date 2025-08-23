package com.expedia.bookings.data.pricepresentation;

import com.expedia.bookings.apollographql.type.TextTheme;
import com.expedia.bookings.apollographql.type.TextWeight;
import com.expedia.bookings.data.sdui.SDUIExtensionsKt;
import com.expedia.bookings.data.sdui.SDUIGraphic;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.sn3;
import md0.tn3;
import org.jetbrains.annotations.NotNull;
import p587rx.AdditionalInformationPopover;
import p587rx.PackagePriceLineText;
import p587rx.PricePresentationAdditionalInformation;
import p587rx.PricePresentationAdditionalInformationDialog;

/* compiled from: PackagePriceLineTextFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PackagePriceLineTextFactoryImpl;", "Lcom/expedia/bookings/data/pricepresentation/PackagePriceLineTextFactory;", "Lcom/expedia/bookings/data/pricepresentation/AdditionInformationFactory;", "additionInformationFactory", "Lcom/expedia/bookings/data/pricepresentation/AdditionalInformationDialogFactory;", "additionalInformationDialogFactory", "<init>", "(Lcom/expedia/bookings/data/pricepresentation/AdditionInformationFactory;Lcom/expedia/bookings/data/pricepresentation/AdditionalInformationDialogFactory;)V", "Lrx/a9;", "entry", "Lcom/expedia/bookings/data/pricepresentation/PriceLineText;", "create", "(Lrx/a9;)Lcom/expedia/bookings/data/pricepresentation/PriceLineText;", "Lcom/expedia/bookings/data/pricepresentation/AdditionInformationFactory;", "Lcom/expedia/bookings/data/pricepresentation/AdditionalInformationDialogFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PackagePriceLineTextFactoryImpl implements PackagePriceLineTextFactory {

    @NotNull
    private final AdditionInformationFactory additionInformationFactory;

    @NotNull
    private final AdditionalInformationDialogFactory additionalInformationDialogFactory;

    public PackagePriceLineTextFactoryImpl(@NotNull AdditionInformationFactory additionInformationFactory, @NotNull AdditionalInformationDialogFactory additionalInformationDialogFactory) {
        Intrinsics.checkNotNullParameter(additionInformationFactory, "additionInformationFactory");
        Intrinsics.checkNotNullParameter(additionalInformationDialogFactory, "additionalInformationDialogFactory");
        this.additionInformationFactory = additionInformationFactory;
        this.additionalInformationDialogFactory = additionalInformationDialogFactory;
    }

    @Override // com.expedia.bookings.data.pricepresentation.PackagePriceLineTextFactory
    @NotNull
    public PriceLineText create(@NotNull PackagePriceLineText entry) {
        PricePresentationAdditionalInformation pricePresentationAdditionalInformation;
        PricePresentationAdditionalInformationDialog pricePresentationAdditionalInformationDialog;
        AdditionalInformationPopover additionalInformationPopover;
        Intrinsics.checkNotNullParameter(entry, "entry");
        String primary = entry.getPrimary();
        sn3 theme = entry.getTheme();
        PriceAdditionalInformationItem priceAdditionalInformationItemCreate = null;
        TextTheme textThemeType = theme != null ? PriceLineTextFactoryKt.getTextThemeType(theme) : null;
        tn3 weight = entry.getWeight();
        TextWeight textWeightType = weight != null ? PriceLineTextFactoryKt.getTextWeightType(weight) : null;
        PackagePriceLineText.AdditionalInfo additionalInfo = entry.getAdditionalInfo();
        AdditionalInformation additionalInformationCreate = (additionalInfo == null || (additionalInformationPopover = additionalInfo.getAdditionalInformationPopover()) == null) ? null : this.additionInformationFactory.create(additionalInformationPopover);
        PackagePriceLineText.Graphic graphic = entry.getGraphic();
        SDUIGraphic sDUIGraphic = graphic != null ? SDUIExtensionsKt.toSDUIGraphic(graphic) : null;
        PackagePriceLineText.AdditionalInformation additionalInformation = entry.getAdditionalInformation();
        if (additionalInformation != null && (pricePresentationAdditionalInformation = additionalInformation.getPricePresentationAdditionalInformation()) != null && (pricePresentationAdditionalInformationDialog = pricePresentationAdditionalInformation.getPricePresentationAdditionalInformationDialog()) != null) {
            priceAdditionalInformationItemCreate = this.additionalInformationDialogFactory.create(pricePresentationAdditionalInformationDialog);
        }
        return new PriceLineText(primary, textThemeType, textWeightType, additionalInformationCreate, priceAdditionalInformationItemCreate, sDUIGraphic);
    }
}
