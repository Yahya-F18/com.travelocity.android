package com.p063eg.clickstream.api;

import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClickstreamEvent.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/eg/clickstream/api/UserEvent;", "Ljava/io/Serializable;", "page_name", "", "(Ljava/lang/String;)V", "getPage_name", "()Ljava/lang/String;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class UserEvent implements Serializable {

    @NotNull
    private final String page_name;

    public UserEvent(@NotNull String page_name) {
        Intrinsics.checkNotNullParameter(page_name, "page_name");
        this.page_name = page_name;
    }

    @NotNull
    public final String getPage_name() {
        return this.page_name;
    }
}
