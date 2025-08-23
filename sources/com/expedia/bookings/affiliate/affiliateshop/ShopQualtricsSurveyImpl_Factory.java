package com.expedia.bookings.affiliate.affiliateshop;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.survey.QualtricsSurvey;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class ShopQualtricsSurveyImpl_Factory implements InterfaceC86007c<ShopQualtricsSurveyImpl> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<QualtricsSurvey> surveyProvider;

    public ShopQualtricsSurveyImpl_Factory(InterfaceC83974a<QualtricsSurvey> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3) {
        this.surveyProvider = interfaceC83974a;
        this.buildConfigProvider = interfaceC83974a2;
        this.pointOfSaleSourceProvider = interfaceC83974a3;
    }

    public static ShopQualtricsSurveyImpl_Factory create(InterfaceC83974a<QualtricsSurvey> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3) {
        return new ShopQualtricsSurveyImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ShopQualtricsSurveyImpl newInstance(QualtricsSurvey qualtricsSurvey, BuildConfigProvider buildConfigProvider, PointOfSaleSource pointOfSaleSource) {
        return new ShopQualtricsSurveyImpl(qualtricsSurvey, buildConfigProvider, pointOfSaleSource);
    }

    @Override // xt3.InterfaceC83974a
    public ShopQualtricsSurveyImpl get() {
        return newInstance(this.surveyProvider.get(), this.buildConfigProvider.get(), this.pointOfSaleSourceProvider.get());
    }
}
