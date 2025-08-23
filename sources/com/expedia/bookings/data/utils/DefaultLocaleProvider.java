package com.expedia.bookings.data.utils;

import com.expedia.bookings.platformfeatures.data.utils.LocaleProvider;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DefaultLocaleProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/utils/DefaultLocaleProvider;", "Lcom/expedia/bookings/platformfeatures/data/utils/LocaleProvider;", "<init>", "()V", C20314k.a.f69542n, "Ljava/util/Locale;", "getLocale", "()Ljava/util/Locale;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DefaultLocaleProvider implements LocaleProvider {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.platformfeatures.data.utils.LocaleProvider
    @NotNull
    public Locale getLocale() {
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        return locale;
    }
}
