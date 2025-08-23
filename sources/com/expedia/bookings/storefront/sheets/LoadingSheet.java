package com.expedia.bookings.storefront.sheets;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoadingSheet.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/storefront/sheets/LoadingSheet;", "Lcom/expedia/bookings/storefront/sheets/StorefrontSheetItem;", "<init>", "()V", "id", "Lcom/expedia/bookings/storefront/sheets/StorefrontSheetId;", "getId", "()Lcom/expedia/bookings/storefront/sheets/StorefrontSheetId;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LoadingSheet implements StorefrontSheetItem {
    public static final int $stable = 0;

    @NotNull
    public static final LoadingSheet INSTANCE = new LoadingSheet();

    @NotNull
    private static final StorefrontSheetId id = StorefrontSheetId.LOADING_SHEET;

    private LoadingSheet() {
    }

    @Override // com.expedia.bookings.storefront.sheets.StorefrontSheetItem
    @NotNull
    public StorefrontSheetId getId() {
        return id;
    }
}
