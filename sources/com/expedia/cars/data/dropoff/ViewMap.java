package com.expedia.cars.data.dropoff;

import com.expedia.cars.data.details.Action;
import com.expedia.cars.data.details.Url;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tl.CarAnalytics;

/* compiled from: DropOffSelection.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/cars/data/dropoff/ViewMap;", "", "action", "Lcom/expedia/cars/data/details/Action;", TextNodeElement.JSON_PROPERTY_TEXT, "", "url", "Lcom/expedia/cars/data/details/Url;", "<init>", "(Lcom/expedia/cars/data/details/Action;Ljava/lang/String;Lcom/expedia/cars/data/details/Url;)V", "getAction", "()Lcom/expedia/cars/data/details/Action;", "getText", "()Ljava/lang/String;", "getUrl", "()Lcom/expedia/cars/data/details/Url;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ViewMap {
    public static final int $stable = CarAnalytics.f294720g;

    @NotNull
    private final Action action;

    @NotNull
    private final String text;
    private final Url url;

    public ViewMap(@NotNull Action action, @NotNull String text, Url url) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(text, "text");
        this.action = action;
        this.text = text;
        this.url = url;
    }

    public static /* synthetic */ ViewMap copy$default(ViewMap viewMap, Action action, String str, Url url, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            action = viewMap.action;
        }
        if ((i14 & 2) != 0) {
            str = viewMap.text;
        }
        if ((i14 & 4) != 0) {
            url = viewMap.url;
        }
        return viewMap.copy(action, str, url);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component3, reason: from getter */
    public final Url getUrl() {
        return this.url;
    }

    @NotNull
    public final ViewMap copy(@NotNull Action action, @NotNull String text, Url url) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(text, "text");
        return new ViewMap(action, text, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewMap)) {
            return false;
        }
        ViewMap viewMap = (ViewMap) other;
        return Intrinsics.m123810e(this.action, viewMap.action) && Intrinsics.m123810e(this.text, viewMap.text) && Intrinsics.m123810e(this.url, viewMap.url);
    }

    @NotNull
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final Url getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = ((this.action.hashCode() * 31) + this.text.hashCode()) * 31;
        Url url = this.url;
        return iHashCode + (url == null ? 0 : url.hashCode());
    }

    @NotNull
    public String toString() {
        return "ViewMap(action=" + this.action + ", text=" + this.text + ", url=" + this.url + ")";
    }
}
