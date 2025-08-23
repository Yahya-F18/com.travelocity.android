package com.salesforce.marketingcloud.events;

import java.util.Map;
import kotlin.collections.C41077t;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.salesforce.marketingcloud.events.a */
/* loaded from: classes11.dex */
public final class C20123a implements Event {
    @Override // com.salesforce.marketingcloud.events.Event
    @NotNull
    public Map<String, Object> attributes() {
        return C41077t.m123590j();
    }

    @Override // com.salesforce.marketingcloud.events.Event
    @NotNull
    public String name() {
        return "$appOpen";
    }
}
