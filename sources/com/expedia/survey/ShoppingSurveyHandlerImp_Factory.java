package com.expedia.survey;

import android.content.Context;
import com.expedia.bookings.survey.QualtricsSurvey;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ShoppingSurveyHandlerImp_Factory implements InterfaceC86007c<ShoppingSurveyHandlerImp> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<QualtricsSurvey> qualtricsSurveyProvider;

    public ShoppingSurveyHandlerImp_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<QualtricsSurvey> interfaceC83974a2) {
        this.contextProvider = interfaceC83974a;
        this.qualtricsSurveyProvider = interfaceC83974a2;
    }

    public static ShoppingSurveyHandlerImp_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<QualtricsSurvey> interfaceC83974a2) {
        return new ShoppingSurveyHandlerImp_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ShoppingSurveyHandlerImp newInstance(Context context, QualtricsSurvey qualtricsSurvey) {
        return new ShoppingSurveyHandlerImp(context, qualtricsSurvey);
    }

    @Override // xt3.InterfaceC83974a
    public ShoppingSurveyHandlerImp get() {
        return newInstance(this.contextProvider.get(), this.qualtricsSurveyProvider.get());
    }
}
