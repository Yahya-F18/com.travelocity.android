package com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77834c;

/* compiled from: ThreeDotsMenu.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenuActionsSignal;", "Lvj0/c;", "", "Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenuActionsData;", "topic", "payload", "<init>", "(Ljava/lang/String;Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenuActionsData;)V", "Ljava/lang/String;", "getTopic", "()Ljava/lang/String;", "Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenuActionsData;", "getPayload", "()Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenuActionsData;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes19.dex */
public final class ThreeDotsMenuActionsSignal implements InterfaceC77834c<String, ThreeDotsMenuActionsData> {
    public static final int $stable = 8;

    @NotNull
    private final ThreeDotsMenuActionsData payload;

    @NotNull
    private final String topic;

    public ThreeDotsMenuActionsSignal(@NotNull String topic, @NotNull ThreeDotsMenuActionsData payload) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.topic = topic;
        this.payload = payload;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // vj0.InterfaceC77834c
    @NotNull
    public ThreeDotsMenuActionsData getPayload() {
        return this.payload;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    public String getTopic() {
        return this.topic;
    }

    public /* synthetic */ ThreeDotsMenuActionsSignal(String str, ThreeDotsMenuActionsData threeDotsMenuActionsData, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? ThreeDotsMenuValues.THREE_DOTS_MENU_ACTION_SIGNAL_ID : str, threeDotsMenuActionsData);
    }
}
