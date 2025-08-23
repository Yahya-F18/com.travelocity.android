package com.expedia.bookings.interceptors;

import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CaptchaEvent.kt */
@Metadata(m122959d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m122960d2 = {"Lcom/expedia/bookings/interceptors/CaptchaEvent;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface CaptchaEvent extends SystemEvent {

    /* compiled from: CaptchaEvent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        @NotNull
        public static String getName(@NotNull CaptchaEvent captchaEvent) {
            return SystemEvent.DefaultImpls.getName(captchaEvent);
        }
    }
}
