package com.expedia.cars.data.details;

import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/cars/data/details/ActionableConfidenceMessage;", "", "__typename", "", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/cars/data/details/Icon;", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;Lcom/expedia/cars/data/details/Icon;Ljava/lang/String;)V", "get__typename", "()Ljava/lang/String;", "getIcon", "()Lcom/expedia/cars/data/details/Icon;", "getText", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ActionableConfidenceMessage {
    public static final int $stable = 8;

    @NotNull
    private final String __typename;

    @NotNull
    private final Icon icon;

    @NotNull
    private final String text;

    public ActionableConfidenceMessage(@NotNull String __typename, @NotNull Icon icon, @NotNull String text) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(text, "text");
        this.__typename = __typename;
        this.icon = icon;
        this.text = text;
    }

    public static /* synthetic */ ActionableConfidenceMessage copy$default(ActionableConfidenceMessage actionableConfidenceMessage, String str, Icon icon, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = actionableConfidenceMessage.__typename;
        }
        if ((i14 & 2) != 0) {
            icon = actionableConfidenceMessage.icon;
        }
        if ((i14 & 4) != 0) {
            str2 = actionableConfidenceMessage.text;
        }
        return actionableConfidenceMessage.copy(str, icon, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final ActionableConfidenceMessage copy(@NotNull String __typename, @NotNull Icon icon, @NotNull String text) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(text, "text");
        return new ActionableConfidenceMessage(__typename, icon, text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionableConfidenceMessage)) {
            return false;
        }
        ActionableConfidenceMessage actionableConfidenceMessage = (ActionableConfidenceMessage) other;
        return Intrinsics.m123810e(this.__typename, actionableConfidenceMessage.__typename) && Intrinsics.m123810e(this.icon, actionableConfidenceMessage.icon) && Intrinsics.m123810e(this.text, actionableConfidenceMessage.text);
    }

    @NotNull
    public final Icon getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        return (((this.__typename.hashCode() * 31) + this.icon.hashCode()) * 31) + this.text.hashCode();
    }

    @NotNull
    public String toString() {
        return "ActionableConfidenceMessage(__typename=" + this.__typename + ", icon=" + this.icon + ", text=" + this.text + ")";
    }
}
