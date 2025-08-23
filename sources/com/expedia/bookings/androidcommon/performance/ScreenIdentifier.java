package com.expedia.bookings.androidcommon.performance;

import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ScreenIdentifier.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/performance/ScreenIdentifier;", "", "id", "", "getId", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_OPERATION_NAME, "getOperationName", "contentId", "getContentId", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface ScreenIdentifier {

    /* compiled from: ScreenIdentifier.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        @NotNull
        public static String getContentId(@NotNull ScreenIdentifier screenIdentifier) {
            return screenIdentifier.getId() + "_content";
        }
    }

    @NotNull
    String getContentId();

    @NotNull
    String getId();

    @NotNull
    String getOperationName();
}
