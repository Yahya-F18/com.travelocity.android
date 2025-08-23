package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.launch.template.TemplateOrderingUseCase;
import kotlin.Metadata;

/* compiled from: TemplateComponentItem.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/TemplateComponentItem;", "", "<init>", "()V", "templateComponentId", "", "getTemplateComponentId", "()Ljava/lang/String;", TemplateOrderingUseCase.CONFIG_PAYLOAD_ID, "getPayloadId", "isLoading", "", "()Z", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class TemplateComponentItem {
    public static final int $stable = 0;

    public abstract String getPayloadId();

    public abstract String getTemplateComponentId();

    public abstract boolean isLoading();
}
