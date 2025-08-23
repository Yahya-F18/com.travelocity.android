package com.salesforce.marketingcloud.events;

import com.salesforce.marketingcloud.sfmcsdk.components.events.Event;
import java.util.Map;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.salesforce.marketingcloud.events.b */
/* loaded from: classes11.dex */
public final class C20124b implements Event {

    /* renamed from: a */
    @NotNull
    private final String f68578a;

    /* renamed from: b */
    @NotNull
    private final Map<String, Object> f68579b;

    /* renamed from: c */
    @NotNull
    private final Event.Producer f68580c;

    public C20124b(@NotNull String name, @NotNull Map<String, ? extends Object> attributes, @NotNull Event.Producer producer) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(producer, "producer");
        this.f68578a = name;
        this.f68579b = attributes;
        this.f68580c = producer;
    }

    @NotNull
    /* renamed from: a */
    public final Map<String, Object> m57834a() {
        return this.f68579b;
    }

    @Override // com.salesforce.marketingcloud.events.Event
    @NotNull
    public Map<String, Object> attributes() {
        return this.f68579b;
    }

    @Override // com.salesforce.marketingcloud.events.Event
    @NotNull
    public Event.Producer getProducer() {
        return this.f68580c;
    }

    @Override // com.salesforce.marketingcloud.events.Event
    @NotNull
    public String name() {
        return this.f68578a;
    }

    public /* synthetic */ C20124b(String str, Map map, Event.Producer producer, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? C41077t.m123590j() : map, (i14 & 4) != 0 ? Event.Producer.PUSH : producer);
    }
}
