package com.expedia.productdetails.presentation.components;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77834c;

/* compiled from: UnitCategorizationComponent.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0087\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/components/UnitCategorizationAvailableSignal;", "Lvj0/c;", "", "", "topic", "payload", "<init>", "(Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "copy", "(Ljava/lang/String;Z)Lcom/expedia/productdetails/presentation/components/UnitCategorizationAvailableSignal;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTopic", "Z", "getPayload", "()Ljava/lang/Boolean;", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class UnitCategorizationAvailableSignal implements InterfaceC77834c<String, Boolean> {
    public static final int $stable = 0;
    private final boolean payload;

    @NotNull
    private final String topic;

    public UnitCategorizationAvailableSignal(@NotNull String topic, boolean z14) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        this.topic = topic;
        this.payload = z14;
    }

    public static /* synthetic */ UnitCategorizationAvailableSignal copy$default(UnitCategorizationAvailableSignal unitCategorizationAvailableSignal, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = unitCategorizationAvailableSignal.topic;
        }
        if ((i14 & 2) != 0) {
            z14 = unitCategorizationAvailableSignal.payload;
        }
        return unitCategorizationAvailableSignal.copy(str, z14);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTopic() {
        return this.topic;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getPayload() {
        return this.payload;
    }

    @NotNull
    public final UnitCategorizationAvailableSignal copy(@NotNull String topic, boolean payload) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        return new UnitCategorizationAvailableSignal(topic, payload);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnitCategorizationAvailableSignal)) {
            return false;
        }
        UnitCategorizationAvailableSignal unitCategorizationAvailableSignal = (UnitCategorizationAvailableSignal) other;
        return Intrinsics.m123810e(this.topic, unitCategorizationAvailableSignal.topic) && this.payload == unitCategorizationAvailableSignal.payload;
    }

    public int hashCode() {
        return (this.topic.hashCode() * 31) + Boolean.hashCode(this.payload);
    }

    @NotNull
    public String toString() {
        return "UnitCategorizationAvailableSignal(topic=" + this.topic + ", payload=" + this.payload + ")";
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // vj0.InterfaceC77834c
    @NotNull
    public Boolean getPayload() {
        return Boolean.valueOf(this.payload);
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    public String getTopic() {
        return this.topic;
    }

    public /* synthetic */ UnitCategorizationAvailableSignal(String str, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "UnitCategorizationAvailableSignal" : str, z14);
    }
}
