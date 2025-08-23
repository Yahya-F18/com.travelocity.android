package com.p063eg.shareduicomponents.common.typeahead;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeaheadConstants.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/typeahead/TypeaheadConstants;", "", "<init>", "()V", "MY_LOCATION_TEXT", "", "SELECTED_ITEM_TITLE", "EMPTY_RESULTS_SECONDARY_MESSAGE", "DEVICE", "RESPONSE_FORMAT", "DOT_VALUE", "TWO_DOT_VALUE", "ITEM_SUBTEXT_SEPARATOR", "DEFAULT_DEBOUNCE", "", "DEFAULT_DATE_FORMAT", "DEFAULT_REGION_TYPE", "", "DEFAULT_RESULTS_SIZE", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final class TypeaheadConstants {
    public static final int $stable = 0;

    @NotNull
    public static final String DEFAULT_DATE_FORMAT = "MMM d";
    public static final long DEFAULT_DEBOUNCE = 0;
    public static final int DEFAULT_REGION_TYPE = 2047;
    public static final int DEFAULT_RESULTS_SIZE = 10;

    @NotNull
    public static final String DEVICE = "APP_PHONE";

    @NotNull
    public static final String DOT_VALUE = ".";

    @NotNull
    public static final String EMPTY_RESULTS_SECONDARY_MESSAGE = "";

    @NotNull
    public static final TypeaheadConstants INSTANCE = new TypeaheadConstants();

    @NotNull
    public static final String ITEM_SUBTEXT_SEPARATOR = "|";

    @NotNull
    public static final String MY_LOCATION_TEXT = "My Location";

    @NotNull
    public static final String RESPONSE_FORMAT = "json";

    @NotNull
    public static final String SELECTED_ITEM_TITLE = "Selected Destination";

    @NotNull
    public static final String TWO_DOT_VALUE = "..";

    private TypeaheadConstants() {
    }
}
