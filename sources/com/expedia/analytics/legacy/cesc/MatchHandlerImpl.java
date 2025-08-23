package com.expedia.analytics.legacy.cesc;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.MatchCodes;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;

/* compiled from: MatchHandler.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0084\u0001\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\t0\u00072B\u0010\u000b\u001a>\u0012\u0004\u0012\u00020\b\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\t0\fj\u001e\u0012\u0004\u0012\u00020\b\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\t`\r2\u001e\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\t0\u000fH\u0016J8\u0010\u0010\u001a\u00020\u00112\u001e\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\t0\u000f2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0016JH\u0010\u0014\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\t0\u000f2\u001e\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\t0\u000f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016Jl\u0010\u0017\u001a\u00020\u00112\u001e\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\t0\u000f2B\u0010\u000b\u001a>\u0012\u0004\u0012\u00020\b\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\t0\fj\u001e\u0012\u0004\u0012\u00020\b\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\t`\rH\u0016J\b\u0010\u0018\u001a\u00020\bH\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\nH\u0002J\u0010\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/analytics/legacy/cesc/MatchHandlerImpl;", "Lcom/expedia/analytics/legacy/cesc/MatchHandler;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "updateMatchCodesAppOpenManually", "", "", "Lkotlin/Pair;", "", "cescCookieData", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "dataToSave", "", "updateMatchCodes", "", "marketingCode", "value", "generateMATCHData", "dateNow", "Lorg/joda/time/DateTime;", "updateDatesMatchCodes", "getUuidString", "isSessionExpired", "", "date", "isMatchCodesExpired", "oldDate", "Companion", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MatchHandlerImpl implements MatchHandler {

    @NotNull
    private static final String DIRECT_CODE_CAMPAIGN = "DIRECT.APP";

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public MatchHandlerImpl(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
    }

    private final String getUuidString() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final boolean isMatchCodesExpired(long oldDate) {
        return System.currentTimeMillis() - oldDate >= 2592000000L;
    }

    private final boolean isSessionExpired(long date) {
        return System.currentTimeMillis() > date + ((long) 1800000);
    }

    @Override // com.expedia.analytics.legacy.cesc.MatchHandler
    @NotNull
    public Map<String, Pair<String, Long>> generateMATCHData(@NotNull Map<String, Pair<String, Long>> dataToSave, @NotNull DateTime dateNow) {
        Intrinsics.checkNotNullParameter(dataToSave, "dataToSave");
        Intrinsics.checkNotNullParameter(dateNow, "dateNow");
        long millis = dateNow.getMillis();
        String uuidString = getUuidString();
        dataToSave.put(MatchCodes.LPE.getCode(), new Pair<>(uuidString, Long.valueOf(millis)));
        dataToSave.put(MatchCodes.LMC.getCode(), new Pair<>(DIRECT_CODE_CAMPAIGN, Long.valueOf(millis)));
        dataToSave.put(MatchCodes.APE.getCode(), new Pair<>(uuidString, Long.valueOf(millis)));
        dataToSave.put(MatchCodes.AMC.getCode(), new Pair<>(DIRECT_CODE_CAMPAIGN, Long.valueOf(millis)));
        return dataToSave;
    }

    @Override // com.expedia.analytics.legacy.cesc.MatchHandler
    public void updateDatesMatchCodes(@NotNull Map<String, Pair<String, Long>> dataToSave, @NotNull HashMap<String, Pair<String, Long>> cescCookieData) {
        Intrinsics.checkNotNullParameter(dataToSave, "dataToSave");
        Intrinsics.checkNotNullParameter(cescCookieData, "cescCookieData");
        long millis = DateTime.now().getMillis();
        for (MatchCodes matchCodes : MatchCodes.values()) {
            String code = matchCodes.getCode();
            Pair<String, Long> pair = cescCookieData.get(matchCodes.getCode());
            String strM122970e = pair != null ? pair.m122970e() : null;
            if (strM122970e == null) {
                strM122970e = "";
            }
            dataToSave.put(code, new Pair<>(strM122970e, Long.valueOf(millis)));
        }
    }

    @Override // com.expedia.analytics.legacy.cesc.MatchHandler
    public void updateMatchCodes(@NotNull Map<String, Pair<String, Long>> dataToSave, @NotNull String marketingCode, @NotNull String value) {
        Intrinsics.checkNotNullParameter(dataToSave, "dataToSave");
        Intrinsics.checkNotNullParameter(marketingCode, "marketingCode");
        Intrinsics.checkNotNullParameter(value, "value");
        if (TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.MATCH_SUPPORT_CESC_COOKIE, false, 2, null)) {
            Pair<String, Long> pair = new Pair<>(getUuidString(), Long.valueOf(DateTime.now().getMillis()));
            Pair<String, Long> pair2 = new Pair<>(marketingCode + TypeaheadConstants.DOT_VALUE + value, Long.valueOf(DateTime.now().getMillis()));
            dataToSave.put("lpe", pair);
            dataToSave.put("ape", pair);
            dataToSave.put("lmc", pair2);
            dataToSave.put("amc", pair2);
        }
    }

    @Override // com.expedia.analytics.legacy.cesc.MatchHandler
    @NotNull
    public Map<String, Pair<String, Long>> updateMatchCodesAppOpenManually(@NotNull HashMap<String, Pair<String, Long>> cescCookieData, @NotNull Map<String, Pair<String, Long>> dataToSave) {
        String strM122970e;
        String strM122970e2;
        String strM122970e3;
        Long lM122971f;
        Long lM122971f2;
        Intrinsics.checkNotNullParameter(cescCookieData, "cescCookieData");
        Intrinsics.checkNotNullParameter(dataToSave, "dataToSave");
        MatchCodes matchCodes = MatchCodes.AMC;
        Pair<String, Long> pair = cescCookieData.get(matchCodes.getCode());
        if (isMatchCodesExpired((pair == null || (lM122971f2 = pair.m122971f()) == null) ? DateTime.now().getMillis() : lM122971f2.longValue())) {
            DateTime dateTimeNow = DateTime.now();
            Intrinsics.checkNotNullExpressionValue(dateTimeNow, "now(...)");
            generateMATCHData(dataToSave, dateTimeNow);
            return dataToSave;
        }
        long millis = DateTime.now().getMillis();
        String uuidString = getUuidString();
        Pair<String, Long> pair2 = cescCookieData.get(matchCodes.getCode());
        boolean zIsSessionExpired = isSessionExpired((pair2 == null || (lM122971f = pair2.m122971f()) == null) ? DateTime.now().getMillis() : lM122971f.longValue());
        dataToSave.put(MatchCodes.LPE.getCode(), new Pair<>(uuidString, Long.valueOf(millis)));
        String str = DIRECT_CODE_CAMPAIGN;
        if (zIsSessionExpired) {
            dataToSave.put(MatchCodes.LMC.getCode(), new Pair<>(DIRECT_CODE_CAMPAIGN, Long.valueOf(millis)));
            dataToSave.put(matchCodes.getCode(), new Pair<>(DIRECT_CODE_CAMPAIGN, Long.valueOf(millis)));
            dataToSave.put(MatchCodes.APE.getCode(), new Pair<>(uuidString, Long.valueOf(millis)));
            return dataToSave;
        }
        MatchCodes matchCodes2 = MatchCodes.LMC;
        String code = matchCodes2.getCode();
        Pair<String, Long> pair3 = cescCookieData.get(matchCodes2.getCode());
        if (pair3 == null || (strM122970e = pair3.m122970e()) == null) {
            strM122970e = DIRECT_CODE_CAMPAIGN;
        }
        dataToSave.put(code, new Pair<>(strM122970e, Long.valueOf(millis)));
        String code2 = matchCodes.getCode();
        Pair<String, Long> pair4 = cescCookieData.get(matchCodes.getCode());
        if (pair4 != null && (strM122970e3 = pair4.m122970e()) != null) {
            str = strM122970e3;
        }
        dataToSave.put(code2, new Pair<>(str, Long.valueOf(millis)));
        MatchCodes matchCodes3 = MatchCodes.APE;
        String code3 = matchCodes3.getCode();
        Pair<String, Long> pair5 = cescCookieData.get(matchCodes3.getCode());
        if (pair5 != null && (strM122970e2 = pair5.m122970e()) != null) {
            uuidString = strM122970e2;
        }
        dataToSave.put(code3, new Pair<>(uuidString, Long.valueOf(millis)));
        return dataToSave;
    }
}
