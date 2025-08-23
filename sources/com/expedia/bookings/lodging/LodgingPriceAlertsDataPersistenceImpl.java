package com.expedia.bookings.lodging;

import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPriceAlertsDataPersistence.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/lodging/LodgingPriceAlertsDataPersistenceImpl;", "Lcom/expedia/bookings/lodging/LodgingPriceAlertsDataPersistence;", "sharedPreferences", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "isHotelPriceAlertsSheetFirstTime", "", "updateHotelPriceAlertsSheetFirstTime", "", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class LodgingPriceAlertsDataPersistenceImpl implements LodgingPriceAlertsDataPersistence {

    @NotNull
    public static final String SHOULD_SHOW_BOTTOM_SHEET = "SHOULD_SHOW_BOTTOM_SHEET";

    @NotNull
    private final SharedPreferences sharedPreferences;
    public static final int $stable = 8;

    public LodgingPriceAlertsDataPersistenceImpl(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.sharedPreferences = sharedPreferences;
    }

    @Override // com.expedia.bookings.lodging.LodgingPriceAlertsDataPersistence
    public boolean isHotelPriceAlertsSheetFirstTime() {
        return this.sharedPreferences.getBoolean(SHOULD_SHOW_BOTTOM_SHEET, true);
    }

    @Override // com.expedia.bookings.lodging.LodgingPriceAlertsDataPersistence
    public void updateHotelPriceAlertsSheetFirstTime() {
        if (isHotelPriceAlertsSheetFirstTime()) {
            SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
            editorEdit.putBoolean(SHOULD_SHOW_BOTTOM_SHEET, false);
            editorEdit.apply();
        }
    }
}
