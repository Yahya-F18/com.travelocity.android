package com.expedia.bookings.universallogin.arkose;

import androidx.appcompat.app.AppCompatActivity;
import com.expedia.bookings.androidcommon.pos.IPointOfSale;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.universallogin.arkose.ArkoseServiceImpl;
import e23.AbstractC23885a;
import e23.ERROR;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import p316ib.C33975a;
import p316ib.C33976b;
import p316ib.C33977c;
import p316ib.C33979e;
import t03.C71320v;
import v03.EnumC77007m;
import v03.InterfaceC77012r;

/* compiled from: ArkoseService.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010JG\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\t2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\u00142\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/universallogin/arkose/ArkoseServiceImpl;", "Lcom/expedia/bookings/universallogin/arkose/ArkoseService;", "Lv03/r;", "telemetryProvider", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "<init>", "(Lv03/r;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;)V", "Lcom/expedia/bookings/androidcommon/pos/IPointOfSale;", "", "getLanguage", "(Lcom/expedia/bookings/androidcommon/pos/IPointOfSale;)Ljava/lang/String;", "Lt03/v;", "event", "", "logEvent", "(Lt03/v;)V", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "siteKey", "Lkotlin/Function1;", "onSuccess", "Le23/a;", "onFailure", "verifyWithCaptcha", "(Landroidx/appcompat/app/AppCompatActivity;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lv03/r;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ArkoseServiceImpl implements ArkoseService {

    @NotNull
    private static final String ARKOSE_BASE_URL = "https://expedia-api.arkoselabs.com/v2";

    @NotNull
    private static final String LocaleDelimiter = "_";

    @NotNull
    private static final String LocaleEn = "en";

    @NotNull
    private static final String UniversalLoginArkoseOnCompletedEvent = "UniversalLoginArkoseOnCompletedEvent";

    @NotNull
    private static final String UniversalLoginArkoseOnErrorEvent = "UniversalLoginArkoseOnErrorEvent";

    @NotNull
    private static final String UniversalLoginArkoseOnFailedEvent = "UniversalLoginArkoseOnFailedEvent";

    @NotNull
    private static final String UniversalLoginArkoseOnReadyEvent = "UniversalLoginArkoseOnReadyEvent";

    @NotNull
    private static final String UniversalLoginArkoseOnShownEvent = "UniversalLoginArkoseOnShownEvent";

    @NotNull
    private static final String UniversalLoginArkoseTokenParsingErrorEvent = "UniversalLoginArkoseTokenParsingErrorEvent";

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final InterfaceC77012r telemetryProvider;
    public static final int $stable = 8;

    public ArkoseServiceImpl(@NotNull InterfaceC77012r telemetryProvider, @NotNull PointOfSaleSource pointOfSaleSource) {
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        this.telemetryProvider = telemetryProvider;
        this.pointOfSaleSource = pointOfSaleSource;
    }

    private final String getLanguage(IPointOfSale iPointOfSale) {
        String localeIdentifier = iPointOfSale.getLocaleIdentifier();
        Intrinsics.checkNotNullExpressionValue(localeIdentifier, "getLocaleIdentifier(...)");
        if (!StringsKt.m130301U(localeIdentifier, LocaleDelimiter, false, 2, null)) {
            return LocaleEn;
        }
        String localeIdentifier2 = iPointOfSale.getLocaleIdentifier();
        Intrinsics.checkNotNullExpressionValue(localeIdentifier2, "getLocaleIdentifier(...)");
        return (String) StringsKt.split$default(localeIdentifier2, new String[]{LocaleDelimiter}, false, 0, 6, null).get(0);
    }

    private final void logEvent(C71320v event) {
        this.telemetryProvider.log(event, event.getData(), event.getError());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void verifyWithCaptcha$lambda$0(ArkoseServiceImpl arkoseServiceImpl) {
        arkoseServiceImpl.logEvent(new C71320v(UniversalLoginArkoseOnReadyEvent, EnumC77007m.f312773e, null, null, 12, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void verifyWithCaptcha$lambda$1(ArkoseServiceImpl arkoseServiceImpl) {
        arkoseServiceImpl.logEvent(new C71320v(UniversalLoginArkoseOnShownEvent, EnumC77007m.f312773e, null, null, 12, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void verifyWithCaptcha$lambda$2(ArkoseServiceImpl arkoseServiceImpl, Function1 function1, Function1 function12, C33976b c33976b) {
        try {
            String strOptString = c33976b.m101110a().optString("token");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            arkoseServiceImpl.logEvent(new C71320v(UniversalLoginArkoseOnCompletedEvent, EnumC77007m.f312773e, C41077t.m123595o(TuplesKt.m122991a("ARKOSE_RESPONSE", c33976b.m101110a().toString())), null, 8, null));
            function1.invoke(strOptString);
        } catch (JSONException e14) {
            arkoseServiceImpl.logEvent(new C71320v(UniversalLoginArkoseTokenParsingErrorEvent, EnumC77007m.f312775g, C41077t.m123595o(TuplesKt.m122991a("ERROR_MESSAGE", String.valueOf(e14.getMessage()))), null, 8, null));
            function12.invoke(new ERROR(e14.getMessage(), null, 2, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void verifyWithCaptcha$lambda$3(ArkoseServiceImpl arkoseServiceImpl, Function1 function1, C33976b c33976b) {
        arkoseServiceImpl.logEvent(new C71320v(UniversalLoginArkoseOnFailedEvent, EnumC77007m.f312775g, C41077t.m123595o(TuplesKt.m122991a("ERROR_RESPONSE", c33976b.m101110a().toString())), null, 8, null));
        function1.invoke(new ERROR(c33976b.m101110a().toString(), null, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void verifyWithCaptcha$lambda$4(ArkoseServiceImpl arkoseServiceImpl, Function1 function1, C33976b c33976b) {
        arkoseServiceImpl.logEvent(new C71320v(UniversalLoginArkoseOnErrorEvent, EnumC77007m.f312775g, C41077t.m123595o(TuplesKt.m122991a("ERROR_RESPONSE", c33976b.m101110a().toString())), null, 8, null));
        function1.invoke(new ERROR(c33976b.m101110a().toString(), null, 2, null));
    }

    @Override // com.expedia.bookings.universallogin.arkose.ArkoseService
    public void verifyWithCaptcha(@NotNull AppCompatActivity activity, @NotNull String siteKey, @NotNull final Function1<? super String, Unit> onSuccess, @NotNull final Function1<? super AbstractC23885a, Unit> onFailure) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(siteKey, "siteKey");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        C33977c.a aVarM101124a = new C33977c.a().m101125b(siteKey).m101124a(ARKOSE_BASE_URL);
        Boolean bool = Boolean.TRUE;
        C33977c c33977cM101126c = aVarM101124a.m101129f(bool).m101128e(getLanguage(this.pointOfSaleSource.getPointOfSale())).m101127d(bool).m101126c();
        Intrinsics.checkNotNullExpressionValue(c33977cM101126c, "build(...)");
        C33979e.m101132b(c33977cM101126c, activity.getApplication());
        C33979e.m101133c(activity).m101099f(new C33975a.e() { // from class: b73.a
            @Override // p316ib.C33975a.e
            public final void onReady() {
                ArkoseServiceImpl.verifyWithCaptcha$lambda$0(this.f32167a);
            }
        }).m101102i(new C33975a.h() { // from class: b73.b
            @Override // p316ib.C33975a.h
            public final void onShow() {
                ArkoseServiceImpl.verifyWithCaptcha$lambda$1(this.f32168a);
            }
        }).m101095b(new C33975a.a() { // from class: b73.c
            @Override // p316ib.C33975a.a
            /* renamed from: a */
            public final void mo27231a(C33976b c33976b) {
                ArkoseServiceImpl.verifyWithCaptcha$lambda$2(this.f32169a, onSuccess, onFailure, c33976b);
            }
        }).m101097d(new C33975a.c() { // from class: b73.d
            @Override // p316ib.C33975a.c
            /* renamed from: a */
            public final void mo27232a(C33976b c33976b) {
                ArkoseServiceImpl.verifyWithCaptcha$lambda$3(this.f32172a, onFailure, c33976b);
            }
        }).m101096c(new C33975a.b() { // from class: b73.e
            @Override // p316ib.C33975a.b
            /* renamed from: a */
            public final void mo27233a(C33976b c33976b) {
                ArkoseServiceImpl.verifyWithCaptcha$lambda$4(this.f32174a, onFailure, c33976b);
            }
        });
    }
}
