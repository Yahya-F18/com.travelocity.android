package com.expedia.bookings.platformfeatures.systemevent;

import com.expedia.bookings.utils.BranchConstants;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: SystemEvent.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "", "name", "", "getName", "()Ljava/lang/String;", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "getLevel", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface SystemEvent {

    /* compiled from: SystemEvent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        @NotNull
        public static String getName(@NotNull SystemEvent systemEvent) {
            String name = systemEvent.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return (String) CollectionsKt.m123304G0(StringsKt.split$default(name, new String[]{TypeaheadConstants.DOT_VALUE}, false, 0, 6, null));
        }
    }

    @NotNull
    SystemEventLogLevel getLevel();

    @NotNull
    String getName();
}
