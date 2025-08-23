package com.expedia.bookings.interceptors;

import android.content.Context;
import aw3.InterfaceC5604i;
import bb.InterfaceC6282a;
import bb.InterfaceC6283b;
import com.expedia.bookings.androidcommon.trustwidget.EFRPayloadConfiguration;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.trustwidget.EfrBroadcastReceiver;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46467d;
import ma.C46469e;
import ma.InterfaceC46502u0;
import org.jetbrains.annotations.NotNull;
import p699wb.CommunicationCenterSendMessageMutation;
import p699wb.SubmitInquiryMutation;

/* compiled from: TrustWidgetPayloadInterceptor.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\f\"\b\b\u0000\u0010\t*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u0006\u0012\u0002\b\u00030\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0015\u001a\u00020\u0014*\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\u0013\u001a\u00020\u0010H\u0082\u0004¢\u0006\u0004\b\u0015\u0010\u0016J;\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001a0\u0019\"\b\b\u0000\u0010\t*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/interceptors/TrustWidgetPayloadInterceptor;", "Lbb/a;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Landroid/content/Context;", "context", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Landroid/content/Context;)V", "Lma/u0$a;", "D", "Lma/d;", ReqResponseLog.KEY_REQUEST, "Lma/d$a;", "handleSendMessage", "(Lma/d;)Lma/d$a;", "Lma/u0;", "Lcom/expedia/bookings/androidcommon/trustwidget/EFRPayloadConfiguration;", "clientConfiguration", "(Lma/u0;)Lcom/expedia/bookings/androidcommon/trustwidget/EFRPayloadConfiguration;", "config", "", "addTrustWidgetHeaderWith", "(Lma/d$a;Lcom/expedia/bookings/androidcommon/trustwidget/EFRPayloadConfiguration;)V", "Lbb/b;", Constants.HOTEL_FILTER_CHAIN, "Law3/i;", "Lma/e;", "intercept", "(Lma/d;Lbb/b;)Law3/i;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Landroid/content/Context;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class TrustWidgetPayloadInterceptor implements InterfaceC6282a {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public TrustWidgetPayloadInterceptor(@NotNull TnLEvaluator tnLEvaluator, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(context, "context");
        this.tnLEvaluator = tnLEvaluator;
        this.context = context;
    }

    private final void addTrustWidgetHeaderWith(C46467d.a<?> aVar, EFRPayloadConfiguration eFRPayloadConfiguration) {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        EfrBroadcastReceiver.INSTANCE.triggerSendMessageBroadcast(eFRPayloadConfiguration, this.context);
        aVar.m146384c("X-EG-TW-PAYLOAD-ID", string);
    }

    private final EFRPayloadConfiguration clientConfiguration(InterfaceC46502u0<?> interfaceC46502u0) {
        if ((interfaceC46502u0 instanceof CommunicationCenterSendMessageMutation) && TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.SendMessageWithTW, false, 2, null)) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new EFRPayloadConfiguration("VRBO_CONVERSATION", string, "Mobile,Android,AtoShield");
        }
        if (!(interfaceC46502u0 instanceof SubmitInquiryMutation)) {
            return null;
        }
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return new EFRPayloadConfiguration("INQUIRY", string2, null);
    }

    private final <D extends InterfaceC46502u0.a> C46467d.a<D> handleSendMessage(C46467d<D> request) {
        EFRPayloadConfiguration eFRPayloadConfigurationClientConfiguration = clientConfiguration(request.m146376g());
        if (eFRPayloadConfigurationClientConfiguration == null) {
            return null;
        }
        C46467d.a<D> aVarM146381l = request.m146381l();
        addTrustWidgetHeaderWith(aVarM146381l, eFRPayloadConfigurationClientConfiguration);
        return aVarM146381l;
    }

    @Override // bb.InterfaceC6282a
    @NotNull
    public <D extends InterfaceC46502u0.a> InterfaceC5604i<C46469e<D>> intercept(@NotNull C46467d<D> request, @NotNull InterfaceC6283b chain) {
        C46467d<D> c46467dM146385d;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        C46467d.a<D> aVarHandleSendMessage = handleSendMessage(request);
        if (aVarHandleSendMessage != null && (c46467dM146385d = aVarHandleSendMessage.m146385d()) != null) {
            request = c46467dM146385d;
        }
        return chain.mo27580a(request);
    }
}
