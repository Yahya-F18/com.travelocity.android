package com.expedia.bookings.data.pricepresentation;

import com.expedia.bookings.apollographql.type.TextTheme;
import com.expedia.bookings.apollographql.type.TextWeight;
import com.expedia.bookings.data.sdui.SDUIExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.sn3;
import md0.tn3;
import org.jetbrains.annotations.NotNull;
import p587rx.AdditionalInformationPopover;
import p587rx.PriceLineText;

/* compiled from: PriceLineTextFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PriceLineTextFactoryImpl;", "Lcom/expedia/bookings/data/pricepresentation/PriceLineTextFactory;", "Lcom/expedia/bookings/data/pricepresentation/AdditionInformationFactory;", "additionInformationFactory", "<init>", "(Lcom/expedia/bookings/data/pricepresentation/AdditionInformationFactory;)V", "Lrx/mc;", "entry", "Lcom/expedia/bookings/data/pricepresentation/PriceLineText;", "create", "(Lrx/mc;)Lcom/expedia/bookings/data/pricepresentation/PriceLineText;", "Lcom/expedia/bookings/data/pricepresentation/AdditionInformationFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PriceLineTextFactoryImpl implements PriceLineTextFactory {

    @NotNull
    private final AdditionInformationFactory additionInformationFactory;

    public PriceLineTextFactoryImpl(@NotNull AdditionInformationFactory additionInformationFactory) {
        Intrinsics.checkNotNullParameter(additionInformationFactory, "additionInformationFactory");
        this.additionInformationFactory = additionInformationFactory;
    }

    @Override // com.expedia.bookings.data.pricepresentation.PriceLineTextFactory
    @NotNull
    public PriceLineText create(@NotNull p587rx.PriceLineText entry) {
        AdditionalInformationPopover additionalInformationPopover;
        Intrinsics.checkNotNullParameter(entry, "entry");
        String primary = entry.getPrimary();
        sn3 theme = entry.getTheme();
        TextTheme textThemeType = theme != null ? PriceLineTextFactoryKt.getTextThemeType(theme) : null;
        tn3 weight = entry.getWeight();
        TextWeight textWeightType = weight != null ? PriceLineTextFactoryKt.getTextWeightType(weight) : null;
        PriceLineText.AdditionalInfo additionalInfo = entry.getAdditionalInfo();
        AdditionalInformation additionalInformationCreate = (additionalInfo == null || (additionalInformationPopover = additionalInfo.getAdditionalInformationPopover()) == null) ? null : this.additionInformationFactory.create(additionalInformationPopover);
        PriceLineText.Graphic graphic = entry.getGraphic();
        return new PriceLineText(primary, textThemeType, textWeightType, additionalInformationCreate, (PriceAdditionalInformationItem) null, graphic != null ? SDUIExtensionsKt.toSDUIGraphic(graphic) : null, 16, (DefaultConstructorMarker) null);
    }
}
