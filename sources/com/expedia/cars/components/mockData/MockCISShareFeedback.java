package com.expedia.cars.components.mockData;

import com.expedia.cars.data.details.Action;
import com.expedia.cars.data.details.Button;
import com.expedia.cars.data.details.ShareFeedbackAction;
import com.expedia.cars.data.details.Url;
import kotlin.Metadata;
import md0.EnumC47048bv;
import org.jetbrains.annotations.NotNull;
import tl.CarAnalytics;

/* compiled from: MockCISShareFeedback.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/cars/components/mockData/MockCISShareFeedback;", "", "<init>", "()V", "mockShareFeedbackAction", "Lcom/expedia/cars/data/details/ShareFeedbackAction;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class MockCISShareFeedback {
    public static final int $stable = 0;

    @NotNull
    public static final MockCISShareFeedback INSTANCE = new MockCISShareFeedback();

    private MockCISShareFeedback() {
    }

    @NotNull
    public final ShareFeedbackAction mockShareFeedbackAction() {
        return new ShareFeedbackAction(new Button(new Action("", EnumC47048bv.f188809N, new CarAnalytics("", "protect-my-car-button", "Car.Footer.Feedback.cars.details")), null, null, "Share feedback", new Url("/survey/domain=www.expedia.com/locale=en_US", "https://www.directword.io/survey/domain=www.expedia.com/locale=en_US")), "Your opinion matters. Tell us what’s missing on this page");
    }
}
