package com.expedia.cars.data.feedback;

import com.expedia.cars.data.details.Action;
import com.expedia.cars.data.details.Icon;
import com.expedia.cars.data.details.Url;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserFeedback.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003JA\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, m122960d2 = {"Lcom/expedia/cars/data/feedback/FeedbackOption;", "", "action", "Lcom/expedia/cars/data/details/Action;", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/cars/data/details/Icon;", "tel", TextNodeElement.JSON_PROPERTY_TEXT, "", "url", "Lcom/expedia/cars/data/details/Url;", "<init>", "(Lcom/expedia/cars/data/details/Action;Lcom/expedia/cars/data/details/Icon;Ljava/lang/Object;Ljava/lang/String;Lcom/expedia/cars/data/details/Url;)V", "getAction", "()Lcom/expedia/cars/data/details/Action;", "getIcon", "()Lcom/expedia/cars/data/details/Icon;", "getTel", "()Ljava/lang/Object;", "getText", "()Ljava/lang/String;", "getUrl", "()Lcom/expedia/cars/data/details/Url;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FeedbackOption {
    public static final int $stable = 8;

    @NotNull
    private final Action action;
    private final Icon icon;
    private final Object tel;

    @NotNull
    private final String text;
    private final Url url;

    public FeedbackOption(@NotNull Action action, Icon icon, Object obj, @NotNull String text, Url url) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(text, "text");
        this.action = action;
        this.icon = icon;
        this.tel = obj;
        this.text = text;
        this.url = url;
    }

    public static /* synthetic */ FeedbackOption copy$default(FeedbackOption feedbackOption, Action action, Icon icon, Object obj, String str, Url url, int i14, Object obj2) {
        if ((i14 & 1) != 0) {
            action = feedbackOption.action;
        }
        if ((i14 & 2) != 0) {
            icon = feedbackOption.icon;
        }
        if ((i14 & 4) != 0) {
            obj = feedbackOption.tel;
        }
        if ((i14 & 8) != 0) {
            str = feedbackOption.text;
        }
        if ((i14 & 16) != 0) {
            url = feedbackOption.url;
        }
        Url url2 = url;
        Object obj3 = obj;
        return feedbackOption.copy(action, icon, obj3, str, url2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    /* renamed from: component2, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: component3, reason: from getter */
    public final Object getTel() {
        return this.tel;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component5, reason: from getter */
    public final Url getUrl() {
        return this.url;
    }

    @NotNull
    public final FeedbackOption copy(@NotNull Action action, Icon icon, Object tel, @NotNull String text, Url url) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(text, "text");
        return new FeedbackOption(action, icon, tel, text, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedbackOption)) {
            return false;
        }
        FeedbackOption feedbackOption = (FeedbackOption) other;
        return Intrinsics.m123810e(this.action, feedbackOption.action) && Intrinsics.m123810e(this.icon, feedbackOption.icon) && Intrinsics.m123810e(this.tel, feedbackOption.tel) && Intrinsics.m123810e(this.text, feedbackOption.text) && Intrinsics.m123810e(this.url, feedbackOption.url);
    }

    @NotNull
    public final Action getAction() {
        return this.action;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final Object getTel() {
        return this.tel;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final Url getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = this.action.hashCode() * 31;
        Icon icon = this.icon;
        int iHashCode2 = (iHashCode + (icon == null ? 0 : icon.hashCode())) * 31;
        Object obj = this.tel;
        int iHashCode3 = (((iHashCode2 + (obj == null ? 0 : obj.hashCode())) * 31) + this.text.hashCode()) * 31;
        Url url = this.url;
        return iHashCode3 + (url != null ? url.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FeedbackOption(action=" + this.action + ", icon=" + this.icon + ", tel=" + this.tel + ", text=" + this.text + ", url=" + this.url + ")";
    }

    public /* synthetic */ FeedbackOption(Action action, Icon icon, Object obj, String str, Url url, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(action, icon, (i14 & 4) != 0 ? null : obj, str, (i14 & 16) != 0 ? null : url);
    }
}
