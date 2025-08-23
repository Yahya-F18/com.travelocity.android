package com.expedia.bookings.privacy.gdpr.tcf;

import androidx.view.InterfaceC4147w;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
import com.onetrust.otpublishers.headless.Public.OTEventListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TcfUiModule.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001:\u0001\u000bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0007H'¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/privacy/gdpr/tcf/TcfUiModule;", "", "Lcom/expedia/bookings/privacy/gdpr/tcf/TcfLifecycleObserver;", "impl", "Landroidx/lifecycle/w;", "bindsTcfLifecycleObserver", "(Lcom/expedia/bookings/privacy/gdpr/tcf/TcfLifecycleObserver;)Landroidx/lifecycle/w;", "Lcom/expedia/bookings/privacy/gdpr/tcf/TcfEventListener;", "Lcom/onetrust/otpublishers/headless/Public/OTEventListener;", "bindsTcfEventListener", "(Lcom/expedia/bookings/privacy/gdpr/tcf/TcfEventListener;)Lcom/onetrust/otpublishers/headless/Public/OTEventListener;", "TcfEventFlowModule", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface TcfUiModule {

    /* compiled from: TcfUiModule.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/privacy/gdpr/tcf/TcfUiModule$TcfEventFlowModule;", "", "<init>", "()V", "Law3/d0;", "Lcom/expedia/bookings/privacy/gdpr/tcf/TcfEvent;", "providesTcfEventMutableSharedFlow", "()Law3/d0;", "impl", "Law3/i0;", "providesTcfEventFlow", "(Law3/d0;)Law3/i0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class TcfEventFlowModule {
        public static final int $stable = 0;

        @NotNull
        public static final TcfEventFlowModule INSTANCE = new TcfEventFlowModule();

        private TcfEventFlowModule() {
        }

        @NotNull
        public final InterfaceC5605i0<TcfEvent> providesTcfEventFlow(@NotNull InterfaceC5595d0<TcfEvent> impl) {
            Intrinsics.checkNotNullParameter(impl, "impl");
            return impl;
        }

        @NotNull
        public final InterfaceC5595d0<TcfEvent> providesTcfEventMutableSharedFlow() {
            return C5609k0.m25715b(0, 0, null, 7, null);
        }
    }

    @NotNull
    OTEventListener bindsTcfEventListener(@NotNull TcfEventListener impl);

    @NotNull
    InterfaceC4147w bindsTcfLifecycleObserver(@NotNull TcfLifecycleObserver impl);
}
