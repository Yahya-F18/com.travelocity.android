package com.p063eg.shareduicomponents.identity.common;

import c11.FormSubmitted;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import d01.FormFailed;
import f11.FormSucceeded;
import h01.FormFieldInputted;
import hc1.SignInFailed;
import java.util.Map;
import jc1.SignInSubmitted;
import kc1.SignInSucceeded;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import la1.ResendCodeFailed;
import lc1.SignUpSucceeded;
import ma1.ResendCodeSubmitted;
import na1.ResendCodeSucceeded;
import o01.FormLinkSelected;
import org.jetbrains.annotations.NotNull;
import oy0.DeleteMobileNumberClosed;
import p251fw.DeletePhoneNumberAnalyticEvent;
import p251fw.IdentityAnalyticsOutcomeEvent;
import p251fw.LoginAnalyticsImpressionEvent;
import p251fw.LoginAnalyticsInteractionEvent;
import qy0.DeleteMobileNumberFailed;
import rz0.ForgotPasswordSubmitted;
import sy0.DeleteMobileNumberPresented;
import ty0.DeleteMobileNumberSelected;
import tz0.FormCheckboxDeselected;
import v01.FormPresented;
import vc1.SwitchToOtherWaysSubmitted;
import vy0.DeleteMobileNumberSubmitted;
import wz0.FormCheckboxSelected;
import xy0.DeleteMobileNumberSucceeded;
import zz0.FormClosed;

/* compiled from: IdenityClickStreamExtensions.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0001*\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u0013\u0010\t\u001a\u0004\u0018\u00010\u0001*\u00020\b¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\f\u001a\u0004\u0018\u00010\u0001*\u00020\u000b¢\u0006\u0004\b\f\u0010\r\" \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lfw/t7;", "Lcom/eg/clickstream/schema_v5/Event;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lfw/t7;)Lcom/eg/clickstream/schema_v5/Event;", "Lfw/v7;", "d", "(Lfw/v7;)Lcom/eg/clickstream/schema_v5/Event;", "e", "Lfw/u0;", "b", "(Lfw/u0;)Lcom/eg/clickstream/schema_v5/Event;", "Lfw/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lfw/h;)Lcom/eg/clickstream/schema_v5/Event;", "", "", "Ljava/util/Map;", "eventMap", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.eg.shareduicomponents.identity.common.w0 */
/* loaded from: classes19.dex */
public final class C9314w0 {

    /* renamed from: a */
    @NotNull
    public static final Map<String, Event> f45675a = C41077t.m123594n(TuplesKt.m122991a("form.presented", new FormPresented(new v01.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("form.submitted", new FormSubmitted(new c11.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("form_field.inputted", new FormFieldInputted(new h01.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("form_link.selected", new FormLinkSelected(new o01.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("form.submitted", new FormSubmitted(new c11.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("form.succeeded", new FormSucceeded(new f11.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("resend_code.submitted", new ResendCodeSubmitted(new ma1.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("resend_code.succeeded", new ResendCodeSucceeded(new na1.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("resend_code.failed", new ResendCodeFailed(new la1.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("form.failed", new FormFailed(new d01.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("sign_in.succeeded", new SignInSucceeded(new kc1.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("sign_in.failed", new SignInFailed(new hc1.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("switch_to_other_ways.submitted", new SwitchToOtherWaysSubmitted(new vc1.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("forgot_password.submitted", new ForgotPasswordSubmitted(new rz0.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("delete_mobile_number.presented", new DeleteMobileNumberPresented(new sy0.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("delete_mobile_number.submitted", new DeleteMobileNumberSubmitted(new vy0.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("delete_mobile_number.closed", new DeleteMobileNumberClosed(new oy0.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("delete_mobile_number.selected", new DeleteMobileNumberSelected(new ty0.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("sign_in.submitted", new SignInSubmitted(new jc1.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("delete_mobile_number.succeeded", new DeleteMobileNumberSucceeded(new xy0.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("delete_mobile_number.failed", new DeleteMobileNumberFailed(new qy0.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("form_checkbox.selected 3.17.0", new FormCheckboxSelected(new wz0.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("form_checkbox.selected 4.8.0", new xz0.FormCheckboxSelected(new xz0.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("form_checkbox.deselected 3.16.0", new FormCheckboxDeselected(new tz0.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("form_checkbox.deselected 4.8.0", new uz0.FormCheckboxDeselected(new uz0.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("form.closed", new FormClosed(new zz0.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("sign_up.succeeded", new SignUpSucceeded(new lc1.Event(null, null, null, null, 15, null))));

    /* renamed from: a */
    public static final Event m36575a(@NotNull DeletePhoneNumberAnalyticEvent deletePhoneNumberAnalyticEvent) {
        Intrinsics.checkNotNullParameter(deletePhoneNumberAnalyticEvent, "<this>");
        return f45675a.get(deletePhoneNumberAnalyticEvent.getEventName());
    }

    /* renamed from: b */
    public static final Event m36576b(@NotNull IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent) {
        Intrinsics.checkNotNullParameter(identityAnalyticsOutcomeEvent, "<this>");
        return f45675a.get(identityAnalyticsOutcomeEvent.getEventName());
    }

    /* renamed from: c */
    public static final Event m36577c(@NotNull LoginAnalyticsImpressionEvent loginAnalyticsImpressionEvent) {
        Intrinsics.checkNotNullParameter(loginAnalyticsImpressionEvent, "<this>");
        return f45675a.get(loginAnalyticsImpressionEvent.getEventName());
    }

    /* renamed from: d */
    public static final Event m36578d(@NotNull LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent) {
        Intrinsics.checkNotNullParameter(loginAnalyticsInteractionEvent, "<this>");
        return f45675a.get(loginAnalyticsInteractionEvent.getEventName());
    }

    /* renamed from: e */
    public static final Event m36579e(@NotNull LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent) {
        Intrinsics.checkNotNullParameter(loginAnalyticsInteractionEvent, "<this>");
        return f45675a.get(loginAnalyticsInteractionEvent.getEventName() + " " + loginAnalyticsInteractionEvent.getEventVersion());
    }
}
