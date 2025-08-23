package qs1;

import android.content.Context;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ge.EgdsButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p699wb.CommunicationCenterConversationViewQuery;
import re.CommunicationCenterButton;
import re.CommunicationCenterMessageInputFragment;

/* compiled from: SendMessageModel.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0081\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rB!\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\f\u0010\u0014B\u001b\b\u0012\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b\"\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b#\u0010'R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b\u001f\u0010,¨\u0006-"}, m122960d2 = {"Lqs1/a0;", "", "", PillElement.JSON_PROPERTY_LABEL, "placeholder", "", "minRows", "maxRows", "Lge/m1;", "sendButton", "Lqs1/r;", "fileUploadModel", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Lge/m1;Lqs1/r;)V", "Landroid/content/Context;", "context", "Lwb/h$b;", "communicationCenter", "", "isFileUploadSupported", "(Landroid/content/Context;Lwb/h$b;Z)V", "Lre/mh;", "messageInput", "(Lre/mh;Lqs1/r;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "d", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "Lge/m1;", PhoneLaunchActivity.TAG, "()Lge/m1;", "Lqs1/r;", "()Lqs1/r;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qs1.a0, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class SendMessageModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String placeholder;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int minRows;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Integer maxRows;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EgdsButton sendButton;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final FileUploadModel fileUploadModel;

    public SendMessageModel(@NotNull String label, @NotNull String placeholder, int i14, Integer num, EgdsButton egdsButton, FileUploadModel fileUploadModel) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        this.label = label;
        this.placeholder = placeholder;
        this.minRows = i14;
        this.maxRows = num;
        this.sendButton = egdsButton;
        this.fileUploadModel = fileUploadModel;
    }

    /* renamed from: a, reason: from getter */
    public final FileUploadModel getFileUploadModel() {
        return this.fileUploadModel;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: c, reason: from getter */
    public final Integer getMaxRows() {
        return this.maxRows;
    }

    /* renamed from: d, reason: from getter */
    public final int getMinRows() {
        return this.minRows;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SendMessageModel)) {
            return false;
        }
        SendMessageModel sendMessageModel = (SendMessageModel) other;
        return Intrinsics.m123810e(this.label, sendMessageModel.label) && Intrinsics.m123810e(this.placeholder, sendMessageModel.placeholder) && this.minRows == sendMessageModel.minRows && Intrinsics.m123810e(this.maxRows, sendMessageModel.maxRows) && Intrinsics.m123810e(this.sendButton, sendMessageModel.sendButton) && Intrinsics.m123810e(this.fileUploadModel, sendMessageModel.fileUploadModel);
    }

    /* renamed from: f, reason: from getter */
    public final EgdsButton getSendButton() {
        return this.sendButton;
    }

    public int hashCode() {
        int iHashCode = ((((this.label.hashCode() * 31) + this.placeholder.hashCode()) * 31) + Integer.hashCode(this.minRows)) * 31;
        Integer num = this.maxRows;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        EgdsButton egdsButton = this.sendButton;
        int iHashCode3 = (iHashCode2 + (egdsButton == null ? 0 : egdsButton.hashCode())) * 31;
        FileUploadModel fileUploadModel = this.fileUploadModel;
        return iHashCode3 + (fileUploadModel != null ? fileUploadModel.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SendMessageModel(label=" + this.label + ", placeholder=" + this.placeholder + ", minRows=" + this.minRows + ", maxRows=" + this.maxRows + ", sendButton=" + this.sendButton + ", fileUploadModel=" + this.fileUploadModel + ")";
    }

    public SendMessageModel(@NotNull Context context, @NotNull CommunicationCenterConversationViewQuery.CommunicationCenter communicationCenter, boolean z14) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(communicationCenter, "communicationCenter");
        CommunicationCenterMessageInputFragment communicationCenterMessageInputFragment = communicationCenter.getCommunicationCenterConversationView().getMessageInput().getCommunicationCenterMessageInputFragment();
        CommunicationCenterConversationViewQuery.FileUploadSection fileUploadSection = communicationCenter.getCommunicationCenterConversationView().getFileUploadSection();
        FileUploadModel fileUploadModel = null;
        if (fileUploadSection != null && z14) {
            fileUploadModel = new FileUploadModel(context, fileUploadSection);
        }
        this(communicationCenterMessageInputFragment, fileUploadModel);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SendMessageModel(CommunicationCenterMessageInputFragment communicationCenterMessageInputFragment, FileUploadModel fileUploadModel) {
        String label = communicationCenterMessageInputFragment.getInput().getEgdsTextAreaInputField().getLabel();
        String placeholder = communicationCenterMessageInputFragment.getInput().getEgdsTextAreaInputField().getPlaceholder();
        String str = placeholder == null ? "" : placeholder;
        Integer minRows = communicationCenterMessageInputFragment.getInput().getEgdsTextAreaInputField().getMinRows();
        int iIntValue = minRows != null ? minRows.intValue() : 2;
        Integer maxRows = communicationCenterMessageInputFragment.getInput().getEgdsTextAreaInputField().getMaxRows();
        CommunicationCenterButton.Button button = communicationCenterMessageInputFragment.getSendMessageButton().getCommunicationCenterButton().getButton();
        this(label, str, iIntValue, maxRows, button != null ? button.getEgdsButton() : null, fileUploadModel);
    }
}
