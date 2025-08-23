package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.action.StorefrontAction;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SignInPromptItem.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u0019J\t\u0010'\u001a\u00020\u0005HÆ\u0003Jb\u0010(\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020\f2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020\u0003HÖ\u0001J\t\u0010.\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u000b\u0010\u0019R\u0014\u0010\r\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0014\u0010\u001c\u001a\u00020\u001dX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/SignInPromptItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", IconElement.JSON_PROPERTY_ICON, "", "title", "", "body", "disclaimer", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "action", "Lcom/expedia/bookings/androidcommon/action/StorefrontAction;", "isBucketed", "", "id", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/androidcommon/action/StorefrontAction;Ljava/lang/Boolean;Ljava/lang/String;)V", "getIcon", "()I", "getTitle", "()Ljava/lang/String;", "getBody", "getDisclaimer", "getButtonText", "getAction", "()Lcom/expedia/bookings/androidcommon/action/StorefrontAction;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getId", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/androidcommon/action/StorefrontAction;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/expedia/bookings/androidcommon/uilistitem/SignInPromptItem;", "equals", "other", "", "hashCode", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SignInPromptItem implements StorefrontItem {
    public static final int $stable = 0;

    @NotNull
    private final StorefrontAction action;

    @NotNull
    private final BlockViewType blockViewType;

    @NotNull
    private final String body;

    @NotNull
    private final String buttonText;
    private final String disclaimer;
    private final int icon;

    @NotNull
    private final String id;
    private final Boolean isBucketed;

    @NotNull
    private final String title;

    public SignInPromptItem(int i14, @NotNull String title, @NotNull String body, String str, @NotNull String buttonText, @NotNull StorefrontAction action, Boolean bool, @NotNull String id4) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(id4, "id");
        this.icon = i14;
        this.title = title;
        this.body = body;
        this.disclaimer = str;
        this.buttonText = buttonText;
        this.action = action;
        this.isBucketed = bool;
        this.id = id4;
        this.blockViewType = BlockViewType.SIGN_IN_CARD;
    }

    public static /* synthetic */ SignInPromptItem copy$default(SignInPromptItem signInPromptItem, int i14, String str, String str2, String str3, String str4, StorefrontAction storefrontAction, Boolean bool, String str5, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = signInPromptItem.icon;
        }
        if ((i15 & 2) != 0) {
            str = signInPromptItem.title;
        }
        if ((i15 & 4) != 0) {
            str2 = signInPromptItem.body;
        }
        if ((i15 & 8) != 0) {
            str3 = signInPromptItem.disclaimer;
        }
        if ((i15 & 16) != 0) {
            str4 = signInPromptItem.buttonText;
        }
        if ((i15 & 32) != 0) {
            storefrontAction = signInPromptItem.action;
        }
        if ((i15 & 64) != 0) {
            bool = signInPromptItem.isBucketed;
        }
        if ((i15 & 128) != 0) {
            str5 = signInPromptItem.id;
        }
        Boolean bool2 = bool;
        String str6 = str5;
        String str7 = str4;
        StorefrontAction storefrontAction2 = storefrontAction;
        return signInPromptItem.copy(i14, str, str2, str3, str7, storefrontAction2, bool2, str6);
    }

    /* renamed from: component1, reason: from getter */
    public final int getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* renamed from: component4, reason: from getter */
    public final String getDisclaimer() {
        return this.disclaimer;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final StorefrontAction getAction() {
        return this.action;
    }

    /* renamed from: component7, reason: from getter */
    public final Boolean getIsBucketed() {
        return this.isBucketed;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final SignInPromptItem copy(int icon, @NotNull String title, @NotNull String body, String disclaimer, @NotNull String buttonText, @NotNull StorefrontAction action, Boolean isBucketed, @NotNull String id4) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(id4, "id");
        return new SignInPromptItem(icon, title, body, disclaimer, buttonText, action, isBucketed, id4);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignInPromptItem)) {
            return false;
        }
        SignInPromptItem signInPromptItem = (SignInPromptItem) other;
        return this.icon == signInPromptItem.icon && Intrinsics.m123810e(this.title, signInPromptItem.title) && Intrinsics.m123810e(this.body, signInPromptItem.body) && Intrinsics.m123810e(this.disclaimer, signInPromptItem.disclaimer) && Intrinsics.m123810e(this.buttonText, signInPromptItem.buttonText) && Intrinsics.m123810e(this.action, signInPromptItem.action) && Intrinsics.m123810e(this.isBucketed, signInPromptItem.isBucketed) && Intrinsics.m123810e(this.id, signInPromptItem.id);
    }

    @NotNull
    public final StorefrontAction getAction() {
        return this.action;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public BlockViewType getBlockViewType() {
        return this.blockViewType;
    }

    @NotNull
    public final String getBody() {
        return this.body;
    }

    @NotNull
    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getDisclaimer() {
        return this.disclaimer;
    }

    public final int getIcon() {
        return this.icon;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.icon) * 31) + this.title.hashCode()) * 31) + this.body.hashCode()) * 31;
        String str = this.disclaimer;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.buttonText.hashCode()) * 31) + this.action.hashCode()) * 31;
        Boolean bool = this.isBucketed;
        return ((iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 31) + this.id.hashCode();
    }

    public final Boolean isBucketed() {
        return this.isBucketed;
    }

    @NotNull
    public String toString() {
        return "SignInPromptItem(icon=" + this.icon + ", title=" + this.title + ", body=" + this.body + ", disclaimer=" + this.disclaimer + ", buttonText=" + this.buttonText + ", action=" + this.action + ", isBucketed=" + this.isBucketed + ", id=" + this.id + ")";
    }

    public /* synthetic */ SignInPromptItem(int i14, String str, String str2, String str3, String str4, StorefrontAction storefrontAction, Boolean bool, String str5, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, str, str2, (i15 & 8) != 0 ? null : str3, str4, storefrontAction, (i15 & 64) != 0 ? Boolean.FALSE : bool, (i15 & 128) != 0 ? UIListItemIds.SIGN_IN_PROMPT_CARD : str5);
    }
}
