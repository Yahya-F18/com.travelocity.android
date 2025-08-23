package com.expedia.analytics.legacy.cesc;

import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;

/* compiled from: MatchHandler.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0084\u0001\u0010\u0002\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00050\u00032B\u0010\u0007\u001a>\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00050\bj\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005`\t2\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00050\u000bH&J8\u0010\f\u001a\u00020\r2\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00050\u000b2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H&Jl\u0010\u0010\u001a\u00020\r2\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00050\u000b2B\u0010\u0007\u001a>\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00050\bj\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005`\tH&JH\u0010\u0011\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00050\u000b2\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00050\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H&¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/analytics/legacy/cesc/MatchHandler;", "", "updateMatchCodesAppOpenManually", "", "", "Lkotlin/Pair;", "", "cescCookieData", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "dataToSave", "", "updateMatchCodes", "", "marketingCode", "value", "updateDatesMatchCodes", "generateMATCHData", "dateNow", "Lorg/joda/time/DateTime;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface MatchHandler {
    @NotNull
    Map<String, Pair<String, Long>> generateMATCHData(@NotNull Map<String, Pair<String, Long>> dataToSave, @NotNull DateTime dateNow);

    void updateDatesMatchCodes(@NotNull Map<String, Pair<String, Long>> dataToSave, @NotNull HashMap<String, Pair<String, Long>> cescCookieData);

    void updateMatchCodes(@NotNull Map<String, Pair<String, Long>> dataToSave, @NotNull String marketingCode, @NotNull String value);

    @NotNull
    Map<String, Pair<String, Long>> updateMatchCodesAppOpenManually(@NotNull HashMap<String, Pair<String, Long>> cescCookieData, @NotNull Map<String, Pair<String, Long>> dataToSave);
}
